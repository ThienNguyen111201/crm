package crm11.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import crm11.config.MysqlConfig;
import crm11.entity.RoleEntity;

public class RoleRepository {
	private static final String INSERT_ROLE_SQL = "INSERT INTO roles (name, description ) VALUES (?,?)";
	private static final String UPDATE_ROLE_SQL = "UPDATE roles SET name = ?, description = ? WHERE id = ?";
	public RoleEntity findById(int id) {
		RoleEntity roleEntity = null;
		String query = "SELECT * FROM roles WHERE id = ?";
		Connection connection = MysqlConfig.getConnection();
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setInt(1, id);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				roleEntity = new RoleEntity();
				roleEntity.setId(resultSet.getInt("id"));
				roleEntity.setName(resultSet.getString("name"));
				roleEntity.setDescription(resultSet.getString("description"));
			}
		} catch (Exception e) {
			System.out.println("Error findById: " + e.getMessage());
		}
		return roleEntity;
	}
	public List<RoleEntity> findAll(){
		List<RoleEntity> listRole = new ArrayList<RoleEntity>();
		RoleEntity roleEntity = null;
		String query = "SELECT * FROM roles";
		Connection connection = MysqlConfig.getConnection();
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				roleEntity = new RoleEntity();
				roleEntity.setId(resultSet.getInt("id"));
				roleEntity.setName(resultSet.getString("name"));
				roleEntity.setDescription(resultSet.getString("description"));
				listRole.add(roleEntity);
			}
		} catch (Exception e) {
			System.out.println("Error findAll: " + e.getMessage());
		}
		return listRole;
	}
	public int saveRole(RoleEntity role) {
		int count = 0;
		try(
				Connection connection = MysqlConfig.getConnection();
				PreparedStatement statement = connection.prepareStatement(INSERT_ROLE_SQL);
				) {
			statement.setString(1, role.getName());
			statement.setString(2, role.getDescription());
			count = statement.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
	}
	public int deleteRole(int id) {
		int count = 0;
		String query = "DELETE FROM roles WHERE id=  ?";
		try (
				Connection connection = MysqlConfig.getConnection();
				PreparedStatement statement = connection.prepareStatement(query);
				){
			statement.setInt(1, id);
			count = statement.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
	}
	public RoleEntity findRoleByName(String roleName) {
		RoleEntity role = null;
		String query = "SELECT *\r\n"
				+ "FROM roles\r\n"
				+ "WHERE name = ?";
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
				){
			statement.setString(1, roleName);
			ResultSet result = statement.executeQuery();
			while(result.next()) {
				role = new RoleEntity();
				role.setId(result.getInt("id"));
				role.setName(result.getString("name"));
				role.setDescription(result.getString("description"));
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return role;
	}
	public int updateRoleById(RoleEntity role) {
		int count = 0;
		try(
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(UPDATE_ROLE_SQL);
				){
			statement.setString(1, role.getName());
			statement.setString(2, role.getDescription());
			statement.setInt(3, role.getId());
			count = statement.executeUpdate();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return count;
	}
}
