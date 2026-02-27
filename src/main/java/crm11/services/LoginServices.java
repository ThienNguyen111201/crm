package crm11.services;

import java.util.List;

import crm11.entity.RoleEntity;
import crm11.entity.UserEntity;
import crm11.repository.RoleRepository;
import crm11.repository.UserRepository;

public class LoginServices {
		private UserRepository userRepository = new UserRepository();
		private RoleRepository roleRepository = new RoleRepository();
	public RoleEntity checkLogin(String email, String password) {
		
		List<UserEntity> listUser = userRepository.findByEmailAndPassword(email, password);
		RoleEntity entity = null;
		for(UserEntity item: listUser) {
			
			entity = roleRepository.findById(item.getRole().getId());
		}
		return entity;
		
	}
	public UserEntity getUserByEmailPassword(String email,String password) {
		List<UserEntity> listUser = userRepository.findByEmailAndPassword(email, password);
		UserEntity user = new UserEntity();
		for(UserEntity item: listUser) {
			user = item;
		}
		return user;
	}
	
}
