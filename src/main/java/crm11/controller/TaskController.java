package crm11.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm11.entity.JobsEntity;
import crm11.entity.StatusEntity;
import crm11.entity.TaskEntity;
import crm11.entity.UserEntity;
import crm11.services.TaskServices;
@WebServlet (name = "TaskController" , urlPatterns = {"/tasks","/add_task","/delete_task","/edit_task","/task_detail"})
public class TaskController extends HttpServlet {
	private TaskServices taskServices = new TaskServices();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		switch (url) {
		case "/tasks":
			uiTask(req, resp);
			break;
		case "/add_task":
			doGetAddTask(req, resp);
			break;
		case "/edit_task":
			doGetEditTask(req, resp);
			break;
		case "/task_detail":
			doGetTaskDetail(req, resp);
			break;
		}
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		switch (url) {
		case "/add_task":
			doPostAddTask(req, resp);
			break;
		case "/delete_task":
			doPostDeleteTask(req, resp);
			break;
		case "/edit_task":
			doPostEditTask(req, resp);
			break;
		}
	}
	private void uiTask(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity usermain = taskServices.userMain(req);
		req.setAttribute("usermain", usermain);
		List<TaskEntity> listTask = taskServices.getAllTask();
		req.setAttribute("listtask", listTask);
		req.getRequestDispatcher("tasks.jsp").forward(req, resp);
	}
	private void loadAddTask(HttpServletRequest req, HttpServletResponse resp) {
		UserEntity usermain = taskServices.userMain(req);
		req.setAttribute("usermain", usermain);
		List<UserEntity> listUser = taskServices.getAllUser();
		req.setAttribute("listUser", listUser);
		List<JobsEntity> listJob = taskServices.getAllJob();
		req.setAttribute("listJob", listJob);
		List<StatusEntity> listStatus = taskServices.getAllStatus();
		req.setAttribute("listStatus", listStatus);
	}
	private void doGetAddTask(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		loadAddTask(req, resp);
		req.getRequestDispatcher("add_task.jsp").forward(req, resp);
		
	}
	private void doPostAddTask(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		TaskEntity task = new TaskEntity();
		task.setTask_name(req.getParameter("task_name"));
		JobsEntity job = new JobsEntity();
		job.setId(Integer.parseInt(req.getParameter("job_id")));
		task.setJob(job);
		UserEntity user = new UserEntity();
		user.setId(Integer.parseInt(req.getParameter("user_id")));
		task.setUser(user);
		task.setStart_task_date(LocalDate.parse(req.getParameter("start_date")));
		task.setEnd_task_date(LocalDate.parse(req.getParameter("end_date")));
		StatusEntity status = new StatusEntity();
		status.setStatus_id(Integer.parseInt(req.getParameter("status_id")));
		task.setStatus(status);
		String message = taskServices.createTask(task);
		if(!message.isEmpty()) {
			req.setAttribute("message", message);
			loadAddTask(req, resp);
			req.getRequestDispatcher("add_task.jsp").forward(req, resp);
		}else{
			resp.sendRedirect(req.getContextPath() + "/tasks");
		}
	}
	private void doPostDeleteTask(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int task_id = Integer.parseInt(req.getParameter("task_id"));
		UserEntity usermain = taskServices.userMain(req);
		String message = taskServices.deleteTask(task_id, usermain );
		if(!message.isEmpty()) {
			req.setAttribute("url", "tasks");
			req.setAttribute("message", message);
			req.getRequestDispatcher("404.jsp").forward(req, resp);
		}else {
			resp.sendRedirect(req.getContextPath() + "/tasks");
		}
	}
	private void loadEditTask(HttpServletRequest req) {
		UserEntity usermain = taskServices.userMain(req);
		req.setAttribute("usermain", usermain);
		List<UserEntity> listUser = taskServices.getAllUser();
		req.setAttribute("listUser", listUser);
		List<StatusEntity> listStatus = taskServices.getAllStatus();
		req.setAttribute("listStatus", listStatus);
		List<JobsEntity> listJob = taskServices.getAllJob();
		req.setAttribute("listJob", listJob);
 		int task_id = Integer.parseInt(req.getParameter("task_id"));
		TaskEntity task = taskServices.getTaskById(task_id);
		req.setAttribute("task", task);
	}
	private void doGetEditTask(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		loadEditTask(req);
		req.getRequestDispatcher("edit_task.jsp").forward(req, resp);
 	}
	private void doPostEditTask(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		TaskEntity task = new TaskEntity();
		task.setTask_id(Integer.parseInt(req.getParameter("task_id")));
		task.setTask_name(req.getParameter("task_name"));
		UserEntity user = new UserEntity();
		user.setId(Integer.parseInt(req.getParameter("user_id")));
		task.setUser(user);
		JobsEntity job = new JobsEntity();
		job.setId(Integer.parseInt(req.getParameter("job_id")));
		task.setJob(job);
		StatusEntity status = new StatusEntity();
		status.setStatus_id(Integer.parseInt(req.getParameter("status_id")));
		task.setStatus(status);
		task.setStart_task_date(LocalDate.parse(req.getParameter("start_task_date")));
		task.setEnd_task_date(LocalDate.parse(req.getParameter("end_task_date")));
		boolean success = taskServices.editTask(task);
		if(success) {
			taskServices.editTask(task);
			resp.sendRedirect(req.getContextPath() + "/tasks");
		}else {
			loadEditTask(req);
			req.getRequestDispatcher("edit_task.jsp").forward(req, resp);
		}
		
	}
	private void doGetTaskDetail(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setAttribute("listTask", taskServices.getTaskByJob());
		req.getRequestDispatcher("task_details.jsp").forward(req, resp);
	}
	
}
