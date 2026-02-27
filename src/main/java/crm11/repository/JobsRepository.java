package crm11.repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import crm11.config.MysqlConfig;
import crm11.entity.JobsEntity;

public class JobsRepository {
	private static final String INSERT_JOB_SQL = "INSERT INTO jobs(name,start_date ,end_date) VALUES (?,?,?)";
	private static final String UPDATE_JOB_SQL = "UPDATE jobs SET name =? , start_date = ?, end_date =? WHERE id =?";
	public List<JobsEntity> findAll(){
		List<JobsEntity> listJob = new ArrayList<JobsEntity>();
		String query = "SELECT *\r\n"
				+ "FROM jobs";
		try(
				Connection connection = MysqlConfig.getConnection();
				PreparedStatement statement = connection.prepareStatement(query);
				ResultSet result = statement.executeQuery();
				){
			while(result.next()) {
				JobsEntity job = new JobsEntity();
				job.setId(result.getInt("id"));
				job.setJobname(result.getString("name"));
				job.setStart_date(result.getDate("start_date").toLocalDate());
				job.setEnd_date(result.getDate("end_date").toLocalDate());
				listJob.add(job);
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return listJob;
	}
	public int saveJob(JobsEntity job) {
		int count = 0;
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(INSERT_JOB_SQL);
				){
			statement.setString(1, job.getJobname());
			statement.setObject(2, job.getStart_date());
			statement.setObject(3, job.getEnd_date());
			count = statement.executeUpdate();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return count;
	}
	public JobsEntity findJobById(int id) {
		JobsEntity job = new JobsEntity();
		String query = "SELECT *\r\n"
				+ "FROM jobs\r\n"
				+ "WHERE id =?";
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
				){
			statement.setInt(1, id);
			ResultSet result = statement.executeQuery();
			while(result.next()) {
			job.setId(result.getInt("id"));
			job.setJobname(result.getString("name"));
			job.setStart_date(result.getDate("start_date").toLocalDate());
			job.setEnd_date(result.getDate("end_date").toLocalDate());
			
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return job;
	}
	public int updateJob(JobsEntity job) {
		int count = 0;
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(UPDATE_JOB_SQL);
				){
			statement.setString(1, job.getJobname());
			statement.setObject(2, job.getStart_date());
			statement.setObject(3, job.getEnd_date());
			statement.setInt(4, job.getId());
			count = statement.executeUpdate();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return count;
		}
	public int deleteJob(int id)  {
		int count = 0;
		String query = "DELETE FROM jobs WHERE id =?";
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			
				){
			statement.setInt(1, id);
			count = statement.executeUpdate();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return count;
		
	}
	public JobsEntity findJobByName(String jobname) {
		JobsEntity job = null;
		String query = "SELECT * FROM jobs WHERE name = ?";
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
				
				){
			statement.setString(1, jobname);
			ResultSet result = statement.executeQuery();
			while(result.next()) {
				job = new JobsEntity();
				job.setId(result.getInt("id"));
				job.setJobname(result.getString("name"));
				job.setStart_date(result.getDate("start_date").toLocalDate());
				job.setEnd_date(result.getDate("end_date").toLocalDate());
				
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return job;
	}
}
