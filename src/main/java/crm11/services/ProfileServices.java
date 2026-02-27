package crm11.services;

import java.util.List;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import crm11.entity.JobsEntity;
import crm11.entity.StatusEntity;
import crm11.entity.TaskEntity;
import crm11.entity.UserEntity;
import crm11.repository.JobsRepository;
import crm11.repository.StatusRepository;
import crm11.repository.TaskRepository;
import crm11.repository.UserRepository;

public class ProfileServices {
	private TaskRepository taskRepository = new TaskRepository();
	private UserRepository userRepository = new UserRepository();
	private JobsRepository jobRepository = new JobsRepository();
	private StatusRepository statusRepository = new StatusRepository();
	public List<TaskEntity> getTaskByUserId(int userId){
		return taskRepository.findTaskByUserId(userId);
	}
	public UserEntity getUserById(int userId) {
		return userRepository.findById(userId);
	}
	public UserEntity userMain(HttpServletRequest req) {
		UserEntity usermain = new UserEntity();
		Cookie[] cookies = req.getCookies();
		String id = "";
		if(cookies == null) return null;
		if(cookies != null && cookies.length > 0) {
			for(Cookie cookie: cookies ) {
				String nameCookie = cookie.getName();
				String valueCookie = cookie.getValue();
				if(nameCookie.equals("user_id")) {
					id = valueCookie;
				}
			}
		}
		usermain = userRepository.findById(Integer.parseInt(id));
		return usermain;
	}
	public TaskEntity getTaskById(int taskId) {
		return taskRepository.findTaskById(taskId);
	}
	public boolean updateTaskById(TaskEntity task) {
		return taskRepository.updateTask(task) > 0;
	}
	public List<UserEntity> getAllUser(){
		return userRepository.findAll();
	}
	public List<JobsEntity> getAllJob(){
		return jobRepository.findAll();
	}
	public List<StatusEntity> getAllStatus(){
		return statusRepository.findAllStatus();
	}
}
