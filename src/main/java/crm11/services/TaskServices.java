package crm11.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import crm11.entity.JobsEntity;
import crm11.entity.StatusEntity;
import crm11.entity.TaskByJobEntity;
import crm11.entity.TaskByStatusEntity;
import crm11.entity.TaskEntity;
import crm11.entity.UserEntity;
import crm11.repository.JobsRepository;
import crm11.repository.StatusRepository;
import crm11.repository.TaskRepository;
import crm11.repository.UserRepository;

public class TaskServices {
	private TaskRepository taskRepository = new TaskRepository();
	private JobsRepository jobsRepository = new JobsRepository();
	private UserRepository userRepository = new UserRepository();
	private StatusRepository statusRepository = new StatusRepository();
	public List<TaskEntity> getAllTask() {
		return taskRepository.findAllTask();
	}
	public List<JobsEntity> getAllJob(){
		return jobsRepository.findAll();
	}
	public List<UserEntity> getAllUser(){
		return userRepository.findAll();
	}
	public List<StatusEntity> getAllStatus(){
		return statusRepository.findAllStatus();
	}
	public String createTask(TaskEntity task) {
		String message = "";
		if(task.getTask_name().isEmpty()) {
			return message = "Tên công việc không được để trống";
		}
		if(task.getUser() == null ) {
			return message = "Người thực hiện không được để trống";
		}
		if(task.getJob() == null) {
			return message = "Dự án không được để trống";
		}
		if(task.getStart_task_date() == null) {
			return message = "Ngày bắt đầu công việc không được để trống";
		}
		if(task.getEnd_task_date() == null) {
			return message = "Ngày kết thúc dự án không được để trống";
		}
		taskRepository.saveTask(task);
		return message;
	}
	public String deleteTask(int task_id, UserEntity usermain) {
		String message = "";
		if(!"ROLE_ADMIN".equals(usermain.getRole().getName())) {
			return message = "Bạn không có quyền xóa";
		}
		taskRepository.deleteTask(task_id);
		return message;
	}
	public boolean editTask(TaskEntity task) { 
			
		
		return taskRepository.updateTask(task) > 0;
	}
	public TaskEntity getTaskById(int task_id) {
		return taskRepository.findTaskById(task_id);
	}
	public List<TaskByJobEntity> getTaskByJob(){
		List<TaskByJobEntity> listTaskByJob = new ArrayList<TaskByJobEntity>();
		List<TaskEntity> listAllTask = taskRepository.findAllTask();
		Map<Integer, List<TaskEntity>> mapJob = listAllTask.stream().collect(Collectors.groupingBy(t -> t.getJob().getId()));
		mapJob.forEach((jobId, tasksOfJob) ->{
			TaskByJobEntity jobEntity = new TaskByJobEntity();
			jobEntity.setNameJob(tasksOfJob.get(0).getJob().getJobname());
			Map<Integer, List<TaskEntity>> mapStatus = tasksOfJob.stream().collect(Collectors.groupingBy(t -> t.getStatus().getStatus_id()));
			List<TaskByStatusEntity> listTaskByStatus = new ArrayList<TaskByStatusEntity>();
			mapStatus.forEach((statusId,tasks) -> {
				TaskByStatusEntity statusEntity = new TaskByStatusEntity();
				statusEntity.setNameStatus(tasks.get(0).getStatus().getName_status());	
				statusEntity.setListTaskByStatus(tasks);
				listTaskByStatus.add(statusEntity);
			});
			
		jobEntity.setListTaskByJob(listTaskByStatus);
		listTaskByJob.add(jobEntity);
	});
		
		return listTaskByJob;
	}
	
	public UserEntity userMain(HttpServletRequest req) {
		UserEntity usermain = new UserEntity();
		Cookie[] cookies = req.getCookies();
		String usermainId = "";
		if(cookies == null) return null;
		if(cookies != null && cookies.length > 0) {
			for(Cookie cookie: cookies ) {
				String nameCookie = cookie.getName();
				String valueCookie = cookie.getValue();
				if(nameCookie.equals("user_id")) {
					usermainId = valueCookie;
				}
			}
		}
		usermain = userRepository.findById(Integer.parseInt(usermainId));
		return usermain;
	}
	
		}
