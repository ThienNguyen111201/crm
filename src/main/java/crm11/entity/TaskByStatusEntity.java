package crm11.entity;

import java.util.List;

public class TaskByStatusEntity {
	private String nameStatus;
	private List<TaskEntity> listTaskByStatus;
	public String getNameStatus() {
		return nameStatus;
	}
	public void setNameStatus(String nameStatus) {
		this.nameStatus = nameStatus;
	}
	public List<TaskEntity> getListTaskByStatus() {
		return listTaskByStatus;
	}
	public void setListTaskByStatus(List<TaskEntity> listTaskByStatus) {
		this.listTaskByStatus = listTaskByStatus;
	}
	
}
