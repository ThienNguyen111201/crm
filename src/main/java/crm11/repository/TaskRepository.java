package crm11.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import crm11.config.MysqlConfig;
import crm11.entity.JobsEntity;
import crm11.entity.StatusEntity;
import crm11.entity.TaskByJobEntity;
import crm11.entity.TaskEntity;
import crm11.entity.UserEntity;

public class TaskRepository {
	private static final String INSERT_TASK_SQL = "INSERT INTO tasks(name ,start_date ,end_date ,user_id ,job_id ,status_id ) VALUES (?,?,?,?,?,?)";
	private static final String UPDATE_TASK_SQL = "UPDATE tasks SET name = ?, start_date = ?, end_date = ?, user_id = ?, job_id = ?, status_id = ? WHERE id= ?";
	public List<TaskEntity> findAllTask(){
		List<TaskEntity> listTask = new ArrayList<TaskEntity>();
		String query = "SELECT t.id AS task_id , t.name AS task_name , t.start_date AS start_task_date ,t.end_date AS end_task_date ,\r\n"
				+ "		j.id AS job_id, j.name AS job_name, u.id AS user_id, u.fullname AS user_name, s.id AS status_id, s.name AS status_name\r\n"
				+ "FROM tasks t \r\n"
				+ "JOIN users u ON u.id = t.user_id\r\n"
				+ "JOIN jobs j ON j.id  = t.job_id \r\n"
				+ "JOIN status s ON s.id  = t.status_id";
				
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet result = statement.executeQuery();
				){
			
			while(result.next()) {
				TaskEntity task = new TaskEntity();
				task.setTask_id(result.getInt("task_id"));
				task.setTask_name(result.getString("task_name"));
				task.setStart_task_date(result.getDate("start_task_date").toLocalDate());
				task.setEnd_task_date(result.getDate("end_task_date").toLocalDate());
				UserEntity user = new UserEntity();
				user.setId(result.getInt("user_id"));
				user.setFullname(result.getString("user_name"));
				task.setUser(user);
				JobsEntity job = new JobsEntity();
				job.setId(result.getInt("job_id"));
				job.setJobname(result.getString("job_name"));
				task.setJob(job);
				StatusEntity status = new StatusEntity();
				status.setStatus_id(result.getInt("status_id"));
				status.setName_status(result.getString("status_name"));
				task.setStatus(status);
				listTask.add(task);
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return listTask;
	}
	public int saveTask(TaskEntity task) {
		int count = 0;
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(INSERT_TASK_SQL);
				){
			statement.setString(1, task.getTask_name());
			statement.setObject(2, task.getStart_task_date());
			statement.setObject(3, task.getEnd_task_date());
			statement.setInt(4, task.getUser().getId());
			statement.setInt(5, task.getJob().getId());
			statement.setInt(6, task.getStatus().getStatus_id());
			count = statement.executeUpdate();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return count;
	}
	public int deleteTask(int task_id) {
		int count = 0;
		String query = "DELETE FROM tasks WHERE id =?";
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
				){
			statement.setInt(1, task_id);
			count = statement.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();	
			
		}
		return count;
	}
	public TaskEntity findTaskById(int task_id) {
		TaskEntity task = null;
		String query = "SELECT t.id AS task_id , t.name AS task_name , t.start_date AS start_task_date ,t.end_date AS end_task_date ,\r\n"
				+ "		j.id AS job_id, j.name AS job_name, u.id AS user_id, u.fullname AS user_name, s.id AS status_id, s.name AS status_name\r\n"
				+ "FROM tasks t \r\n"
				+ "JOIN users u ON u.id = t.user_id\r\n"
				+ "JOIN jobs j ON j.id  = t.job_id \r\n"
				+ "JOIN status s ON s.id  = t.status_id \r\n"
				+ "WHERE t.id = ?";
				
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
				){
			statement.setInt(1, task_id);
			ResultSet result = statement.executeQuery();
			while(result.next()) {
				task = new TaskEntity();
				task.setTask_id(result.getInt("task_id"));
				task.setTask_name(result.getString("task_name"));
				task.setStart_task_date(result.getDate("start_task_date").toLocalDate());
				task.setEnd_task_date(result.getDate("end_task_date").toLocalDate());
				UserEntity user = new UserEntity();
				user.setId(result.getInt("user_id"));
				user.setFullname(result.getString("user_name"));
				task.setUser(user);
				JobsEntity job = new JobsEntity();
				job.setId(result.getInt("job_id"));
				job.setJobname(result.getString("job_name"));
				task.setJob(job);
				StatusEntity status = new StatusEntity();
				status.setStatus_id(result.getInt("status_id"));
				status.setName_status(result.getString("status_name"));
				task.setStatus(status);
				
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return task;
	}
	public int updateTask(TaskEntity task) {
		int count = 0;
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(UPDATE_TASK_SQL);
				
				){
			statement.setString(1, task.getTask_name());
			statement.setObject(2, task.getStart_task_date());
			statement.setObject(3, task.getEnd_task_date());
			statement.setInt(4, task.getUser().getId());
			statement.setInt(5, task.getJob().getId());
			statement.setInt(6, task.getStatus().getStatus_id());
			statement.setInt(7, task.getTask_id());
			count = statement.executeUpdate();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return count;
	}
	public List<TaskEntity> findTaskByUserId(int userId) {
		List<TaskEntity> listTask = new ArrayList<TaskEntity>();
		
		String query = "SELECT t.id AS task_id , t.name AS task_name , t.start_date AS start_task_date ,t.end_date AS end_task_date ,\r\n"
				+ "		j.id AS job_id, j.name AS job_name, u.id AS user_id, u.fullname AS user_name, s.id AS status_id, s.name AS status_name\r\n"
				+ "FROM tasks t \r\n"
				+ "JOIN users u ON u.id = t.user_id\r\n"
				+ "JOIN jobs j ON j.id  = t.job_id \r\n"
				+ "JOIN status s ON s.id  = t.status_id \r\n"
				+ "WHERE t.user_id = ?";
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
				){
			statement.setInt(1, userId);
			ResultSet result = statement.executeQuery();
			while(result.next()) {
				TaskEntity task = new TaskEntity();
				task.setTask_id(result.getInt("task_id"));
				task.setTask_name(result.getString("task_name"));
				task.setStart_task_date(result.getDate("start_task_date").toLocalDate());
				task.setEnd_task_date(result.getDate("end_task_date").toLocalDate());
				JobsEntity job = new JobsEntity();
				job.setId(result.getInt("job_id"));
				job.setJobname(result.getString("job_name"));
				task.setJob(job);
				UserEntity user = new UserEntity();
				user.setId(result.getInt("user_id"));
				user.setFullname(result.getString("user_name"));
				task.setUser(user);
				StatusEntity status = new StatusEntity();
				status.setStatus_id(result.getInt("status_id"));
				status.setName_status(result.getString("status_name"));
				task.setStatus(status);
				listTask.add(task);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return listTask;
	}

	
}
