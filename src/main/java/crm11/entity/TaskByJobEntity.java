package crm11.entity;

import java.util.List;

public class TaskByJobEntity {
	private String nameJob;
	private List<TaskByStatusEntity> listTaskByJob;
	public String getNameJob() {
		return nameJob;
	}
	public void setNameJob(String nameJob) {
		this.nameJob = nameJob;
	}
	public List<TaskByStatusEntity> getListTaskByJob() {
		return listTaskByJob;
	}
	public void setListTaskByJob(List<TaskByStatusEntity> listTaskByJob) {
		this.listTaskByJob = listTaskByJob;
	}

}
