package crm11.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm11.entity.JobsEntity;
import crm11.entity.UserEntity;
import crm11.services.JobsServices;
@WebServlet(name = "JobsController" , urlPatterns = {"/jobs","/add_job","/edit_job","/delete_job"})
public class JobsController extends HttpServlet {
	JobsServices jobsServices = new JobsServices();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		switch (url) {
		case "/jobs":
			uiJobs(req,resp);
			break;
		case "/add_job":
			doGetAddJob(req, resp);
			break;
		case "/edit_job":
			doGetEditJob(req, resp);
			break;
		}
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		switch (url) {
		case "/add_job":
			doPostAddJob(req, resp);
			break;
		case "/edit_job":
			doPostEditJob(req, resp);
			break;
		case "/delete_job":
			doPostDeleteJob(req, resp);
			break;
		}
	}
	
	
	private void uiJobs(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setAttribute("usermain", jobsServices.getUserMain(req));
		List<JobsEntity> listJob = jobsServices.getAll();		
		req.setAttribute("listjob", listJob);
		req.getRequestDispatcher("jobs.jsp").forward(req, resp);
	}
	
	private void doGetAddJob(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setAttribute("usermain", jobsServices.getUserMain(req));
		req.getRequestDispatcher("add_job.jsp").forward(req, resp);
	}
	private void doPostAddJob(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		JobsEntity job = new JobsEntity();
		String message = "";
		job.setJobname(req.getParameter("job_name"));
		String start_date = req.getParameter("start_date");
		String end_date = req.getParameter("end_date");
		if(start_date.isEmpty()) {
			job.setStart_date(null);
		}else {
		job.setStart_date(LocalDate.parse(req.getParameter("start_date")));
		}if(end_date.isEmpty()) {
			job.setEnd_date(null);
		}else {
		job.setEnd_date(LocalDate.parse(req.getParameter("end_date")));
		}
		message = jobsServices.createJob(job);
		if(!message.isEmpty()) {
			req.setAttribute("usermain", jobsServices.getUserMain(req));
			req.setAttribute("message", message);
			req.getRequestDispatcher("add_job.jsp").forward(req, resp);
		}else {
			resp.sendRedirect(req.getContextPath() + "/jobs");
		}
	}
	private void loadEditJob(HttpServletRequest req, HttpServletResponse resp) {
		req.setAttribute("usermain", jobsServices.getUserMain(req));
		int id = Integer.parseInt(req.getParameter("job_id"));
		JobsEntity job = jobsServices.getJobById(id);
		req.setAttribute("job", job);
	}
	private void doGetEditJob(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		loadEditJob(req, resp);
		req.getRequestDispatcher("edit_job.jsp").forward(req, resp);
	}
	private void doPostEditJob(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		JobsEntity job = new JobsEntity();
		job.setId(Integer.parseInt(req.getParameter("job_id")));
		job.setJobname(req.getParameter("job_name"));
		job.setStart_date(LocalDate.parse(req.getParameter("start_date")));
		job.setEnd_date(LocalDate.parse(req.getParameter("end_date")));
		String message = jobsServices.updateJob(job);
		if(!message.isEmpty()) {
			req.setAttribute("message", message);
			loadEditJob(req, resp);
			req.getRequestDispatcher("edit_job.jsp").forward(req, resp);
		}else {
			resp.sendRedirect(req.getContextPath() + "/jobs");
		}
	}
	private void doPostDeleteJob(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		req.setAttribute("usermain", jobsServices.getUserMain(req));
		int id = Integer.parseInt(req.getParameter("job_id"));
		String message = jobsServices.deleteJob(id, jobsServices.getUserMain(req));
		if(!message.isEmpty()) {
			req.setAttribute("message", message);
			req.setAttribute("url", "jobs");
			req.getRequestDispatcher("404.jsp").forward(req, resp);
		}else {
			resp.sendRedirect(req.getContextPath() + "/jobs");
		}
	}
			
	}

