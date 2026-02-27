package crm11.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import crm11.config.MysqlConfig;
import crm11.entity.RoleEntity;
import crm11.entity.UserEntity;
import crm11.utils.SHA256Util;

public class UserRepository {
	private static final String UPDATE_USER_SQL = "UPDATE users SET first_name = ?, last_name = ?, fullname = ? , email = ?, role_id = ?, phone_no = ?, password = ? WHERE id = ? ";
	private static final String INSERT_USER_SQL = "INSERT INTO users(email, first_name ,last_name ,password,fullname ,avatar,phone_no,role_id ) VALUES (?,?,?,?,?,?,?,?)";
	public List<UserEntity> findAll (){
		List<UserEntity> listUsers = new ArrayList<UserEntity>();
		String query = "SELECT * FROM users u JOIN roles r ON u.role_id = r.id ";
		
		try (
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet resultSet = statement.executeQuery();
				)
			{while(resultSet.next()) {
				UserEntity user = new UserEntity();
				user.setId(resultSet.getInt("id"));
				user.setFirstname(resultSet.getString("first_name"));
				user.setLastname(resultSet.getString("last_name"));
				user.setFullname(resultSet.getString("fullname"));
				user.setEmail(resultSet.getString("email"));
				
				RoleEntity roleEntity = new RoleEntity();
				roleEntity.setName(resultSet.getString("name"));
				user.setRole(roleEntity);
				listUsers.add(user);
			}
		} 
		catch (Exception e) {
			e.printStackTrace();

		}
		
		return listUsers;
	}
	public int deleteUserById(int id) {
		int count = 0;
	    String sql = "DELETE FROM users WHERE id = ?";

	    try (
	        Connection conn = MysqlConfig.getConnection();
	        PreparedStatement ps = conn.prepareStatement(sql)
	    ) {
	        ps.setInt(1, id);
	        count = ps.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return count;
	}
	public UserEntity findById(int id) {
		UserEntity user = new UserEntity();
		String sql = "SELECT * FROM users u JOIN roles r ON u.role_id = r.id WHERE u.id = ? ";
		try (
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(sql)){
			statement.setInt(1, id);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				user.setId(resultSet.getInt("id"));
				user.setFirstname(resultSet.getString("first_name"));
				user.setLastname(resultSet.getString("last_name"));
				user.setFullname(resultSet.getString("fullname"));
				user.setEmail(resultSet.getString("email"));
				RoleEntity roleEntity = new RoleEntity();
				roleEntity.setName(resultSet.getString("name"));
				user.setRole(roleEntity);
				
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}	
		return user;
		}
	 public int updateUser(UserEntity user) {
		  int updated = 0;
		 
		 try(
				 Connection connection = MysqlConfig.getConnection();
				 PreparedStatement statement = connection.prepareStatement(UPDATE_USER_SQL)){
			 statement.setString(1, user.getFirstname());
			 statement.setString(2, user.getLastname());
			 statement.setString(3, user.getFullname());
			 statement.setString(4, user.getEmail());
			 statement.setInt(5, user.getRole().getId());
			 statement.setString(6, user.getPhone());
			 statement.setString(7, user.getPassword());
			 statement.setInt(8, user.getId());
			 updated = statement.executeUpdate();
			 
		 }
		 catch(Exception e){
			 e.printStackTrace();
		 }
		 return updated;
		 }
	 
	public List<UserEntity> findByEmailAndPassword(String email, String password){
		List<UserEntity> listUser = new ArrayList<UserEntity>();
		String query = "SELECT * FROM users WHERE email = ? AND password = ?";
		Connection connection = MysqlConfig.getConnection();
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1, email);
			statement.setString(2, password);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				UserEntity userEntity = new UserEntity();
				userEntity.setId(resultSet.getInt("id"));
				userEntity.setEmail(resultSet.getString("email"));
				
				RoleEntity roleEntity = new RoleEntity();
				roleEntity.setId(resultSet.getInt("role_id"));
				userEntity.setRole(roleEntity);
				
				listUser.add(userEntity);
			}
		} 
		 catch (Exception e) {
			 System.out.println("Error query" + e.getMessage());
	}
		return listUser;
	}
	public int saveUser(UserEntity user){
		int count = 0;
		try(
				Connection connection = MysqlConfig.getConnection();
				PreparedStatement statement = connection.prepareStatement(INSERT_USER_SQL);
				
				){
			
			statement.setString(1, user.getEmail());
			statement.setString(2, user.getFirstname());
			statement.setString(3, user.getLastname());
			statement.setString(4, user.getPassword());
			statement.setString(5, user.getFullname());
			statement.setString(6, user.getAvatar());
			statement.setString(7, user.getPhone());	
			statement.setInt(8, user.getRole().getId());
			count = statement.executeUpdate();
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return count;
	}
	public UserEntity findByEmail(UserEntity user){
		UserEntity userCheck = null;
		String query = "SELECT * \r\n"
				+ "FROM users\r\n"
				+ "WHERE email =?"; 
				
		try(
				Connection connection = MysqlConfig.getConnection();
				PreparedStatement statement = connection.prepareStatement(query)){
				statement.setString(1, user.getEmail());
				ResultSet result = statement.executeQuery();
		
			while(result.next()) {
				userCheck = new UserEntity();
				userCheck.setId(Integer.parseInt(result.getString("id")));
				userCheck.setEmail(result.getString("email"));
				return userCheck;
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return userCheck;
	}
}

