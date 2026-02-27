package crm11.services;

import java.net.http.HttpRequest;
import java.util.List;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import crm11.entity.JobsEntity;
import crm11.entity.UserEntity;
import crm11.repository.JobsRepository;
import crm11.repository.UserRepository;

public class JobsServices {
	private JobsRepository jobRepository = new JobsRepository();
	private UserRepository userRepository = new UserRepository();
	public List<JobsEntity> getAll(){
		return jobRepository.findAll();
	}
	public String createJob(JobsEntity job) {
		String message = "";
		if(jobRepository.findJobByName(job.getJobname())!= null) {
			return message = "Dự án đã tồn tại";
		}
		if(job.getStart_date() == null ) {
			return message = "Ngày bắt đầu không được để trống";
		}
		if(job.getEnd_date() == null) {
			return message = "Ngày kết thúc không được để trống";
		}
		jobRepository.saveJob(job);
		return message;
	}
	public JobsEntity getJobById(int id) {
		return jobRepository.findJobById(id);
	}
	public String updateJob(JobsEntity job) {
		String message = "";
		JobsEntity jobCheck = jobRepository.findJobByName(job.getJobname());
		if(jobCheck != null && jobCheck.getId() != job.getId() ) {
			return message = "Dự án đã tồn tại";
		}
		jobRepository.updateJob(job);
		return message;
	}
	public String deleteJob(int id, UserEntity usermain) {
		String message = "";
		if(!"ROLE_ADMIN".equals(usermain.getRole().getName())) {
			return message = "Bạn không có quyền xóa";
		}
		return message;
	}
	public UserEntity getUserMain(HttpServletRequest req) {
		UserEntity usermain = new UserEntity();
		Cookie[] cookies = req.getCookies();
		String id = "";
		if(cookies == null) return null;
		if(cookies != null && cookies.length > 0) {
			for(Cookie cookie: cookies) {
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
}
