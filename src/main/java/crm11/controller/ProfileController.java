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
import crm11.repository.TaskRepository;
import crm11.services.ProfileServices;
import crm11.services.TaskServices;
import crm11.services.UserServices;
@WebServlet(name = "ProfileController" , urlPatterns = {"/profile","/edit_profile"})
public class ProfileController extends HttpServlet {
	private ProfileServices profileServices = new ProfileServices();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		switch (url) {
		case "/profile":
			uiProfile(req,resp);
			break;
		case "/edit_profile":
			doGetEditProfile(req, resp);
			break;

		}
		}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		switch (url) {
		case "/profile":
			doPostProfile(req,resp);
			break;
		case "/edit_profile":
			doPostEditProfile(req, resp);
			break;
		}
	}
	private void uiProfile(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		req.setAttribute("usermain", profileServices.userMain(req));
		UserEntity user = profileServices.getUserById(Integer.parseInt(req.getParameter("id")));
		List<TaskEntity> listTask = profileServices.getTaskByUserId(Integer.parseInt(req.getParameter("id")));
		req.setAttribute("listTask", listTask);
		req.setAttribute("user", user);
		req.getRequestDispatcher("profile.jsp").forward(req, resp);
	}
		
	private void doPostProfile(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id = req.getParameter("id");
		UserEntity user = profileServices.getUserById(Integer.parseInt(req.getParameter("id")));
		List<TaskEntity> listTask = profileServices.getTaskByUserId(Integer.parseInt("id"));
		req.setAttribute("listTask", listTask);
		req.setAttribute("user", user);
		req.getRequestDispatcher("profile.jsp").forward(req, resp);
		
	}
	private void loadEditProfile(HttpServletRequest req, HttpServletResponse resp) {
		int taskId = Integer.parseInt(req.getParameter("task_id"));
		req.setAttribute("listUser", profileServices.getAllUser());
		req.setAttribute("listJob", profileServices.getAllJob());
		req.setAttribute("listStatus", profileServices.getAllStatus());
		req.setAttribute("task", profileServices.getTaskById(taskId));
	}
	
	private void doGetEditProfile(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		loadEditProfile(req, resp);
		req.getRequestDispatcher("/profile_edit.jsp").forward(req, resp);
	}
	private void doPostEditProfile(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		TaskEntity task = new TaskEntity();
		task.setTask_id(Integer.parseInt(req.getParameter("task_id")));
		task.setTask_name(req.getParameter("task_name"));
		task.setStart_task_date(LocalDate.parse(req.getParameter("start_task_date")));
		task.setEnd_task_date(LocalDate.parse(req.getParameter("end_task_date")));
		UserEntity user = new UserEntity();
		user.setId(Integer.parseInt(req.getParameter("user_id")));
		task.setUser(user);
		JobsEntity job = new JobsEntity();
		job.setId(Integer.parseInt(req.getParameter("job_id")));
		task.setJob(job);
		StatusEntity status = new StatusEntity();
		status.setStatus_id(Integer.parseInt(req.getParameter("status_id")));
		task.setStatus(status);
		boolean success = profileServices.updateTaskById(task);
		if(success) {
			resp.sendRedirect(req.getContextPath() + "/profile?id=" + req.getParameter("user_id"));
		}else {
			loadEditProfile(req, resp);
			req.getRequestDispatcher("profile_edit.jsp").forward(req, resp);
		}
	}
	
}
