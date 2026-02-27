package crm11.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import crm11.config.MysqlConfig;
import crm11.entity.StatusEntity;

public class StatusRepository {
	public List<StatusEntity> findAllStatus(){
		List<StatusEntity> listStatus = new ArrayList<StatusEntity>();
		String query = "SELECT *\r\n"
				+ "FROM status ";
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
				
				){
			ResultSet result = statement.executeQuery();
			while(result.next()) {
				StatusEntity status = new StatusEntity();
				status.setStatus_id(result.getInt("id"));
				status.setName_status(result.getString("name"));
				listStatus.add(status);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return listStatus;
 	}
	public StatusEntity findStatusById(int id) {
		StatusEntity status = new StatusEntity();
		String query = "SELECT * FROM status WHERE id =?";
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
				
				){
			statement.setInt(1, id);
			ResultSet result = statement.executeQuery();
			while(result.next()) {
				status.setStatus_id(result.getInt("id"));
				status.setName_status(result.getString("name"));
			}
			
		}catch(Exception e) {
			
		}
		return status;
	}
}
