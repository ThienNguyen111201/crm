package crm11.entity;

import java.time.LocalDate;

public class TaskEntity {
	private int task_id;
	private String task_name;
	private LocalDate start_task_date;
	private LocalDate end_task_date;
	private JobsEntity job;
	private UserEntity user;
	private StatusEntity status;
	public int getTask_id() {
		return task_id;
	}
	public void setTask_id(int task_id) {
		this.task_id = task_id;
	}
	public String getTask_name() {
		return task_name;
	}
	public void setTask_name(String task_name) {
		this.task_name = task_name;
	}
	public JobsEntity getJob() {
		return job;
	}
	public void setJob(JobsEntity job) {
		this.job = job;
	}
	public UserEntity getUser() {
		return user;
	}
	public void setUser(UserEntity user) {
		this.user = user;
	}
	public StatusEntity getStatus() {
		return status;
	}
	public void setStatus(StatusEntity status) {
		this.status = status;
	}
	public LocalDate getStart_task_date() {
		return start_task_date;
	}
	public void setStart_task_date(LocalDate start_task_date) {
		this.start_task_date = start_task_date;
	}
	public LocalDate getEnd_task_date() {
		return end_task_date;
	}
	public void setEnd_task_date(LocalDate end_task_date) {
		this.end_task_date = end_task_date;
	}
	
	
}
