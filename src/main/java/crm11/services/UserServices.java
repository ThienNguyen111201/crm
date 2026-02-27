package crm11.services;

import java.util.List;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import crm11.entity.RoleEntity;
import crm11.entity.UserEntity;
import crm11.repository.RoleRepository;
import crm11.repository.UserRepository;
import crm11.utils.SHA256Util;

public class UserServices {
		private UserRepository userRepository = new UserRepository();
		private RoleRepository roleRepository = new RoleRepository();
	public List<UserEntity> getAllUser(){
		return userRepository.findAll();
	}
	public String deleteUserById(int id, UserEntity usermain) {
		String message = "";
		if (usermain == null) {
	       return message= "Phiên đăng nhập hết hạn. Vui lòng đăng nhập lại!";
	    }
		if(id == usermain.getId()) {
			return message = "Bạn không thể xóa chính mình!";
		}
		if(!"ROLE_ADMIN".equals(usermain.getRole().getName())) {
			return message = "Bạn không có quyền xóa!";
		}
		userRepository.deleteUserById(id);
		return message;
	}
	public UserEntity getUserById(int id) {
        if (id <= 0) {
            return null;
        }
        return userRepository.findById(id);
    }

	public String updateUser(UserEntity user) {
		String message = "";
		if(userRepository.findByEmail(user)!= null && user.getId()!= userRepository.findByEmail(user).getId()) {
			return message = "Email đã tồn tại";
		}
		
		int index = user.getFullname().lastIndexOf(" ");
		if(index == -1) {
			user.setLastname(user.getFullname());
		}else {
			user.setLastname(user.getFullname().substring(index +1));
			user.setFirstname(user.getFullname().substring(0, index));
		}
		
		
		userRepository.updateUser(user);
		
		return message;
	}
	public String createUser(UserEntity user) {
		String message = "";
		UserEntity userCheck = userRepository.findByEmail(user);
		
		if(user.getFullname().isEmpty()) {
			return message = "Tên user không được để trống" ;
		}
		if(user.getEmail().isEmpty()) {
			return message = "Email không được để trống";
		}
		if(userCheck != null) {
			return message = "Email đã tồn tại";
		}
		if(user.getPassword().isEmpty()) {
			return message = "Password không được để trống";
		}
		int index = user.getFullname().lastIndexOf(" ");
		if(index == -1) {
			user.setLastname(user.getFullname());
		}else {
			user.setLastname(user.getFullname().substring(index +1));
			user.setFirstname(user.getFullname().substring(0, index));
		}
		String password = SHA256Util.sha256(user.getPassword());
		user.setPassword(password);
		
		userRepository.saveUser(user);
		return message;
	}
	public List<RoleEntity> getAllRole(){
		return roleRepository.findAll();
	}
	public UserEntity userMain(HttpServletRequest req) {
		UserEntity usermain = new UserEntity();
		Cookie[] cookies = req.getCookies();
		String id = "";
		if(cookies == null) return null;
		if(cookies != null && cookies.length > 0) {
			for(Cookie cookie: cookies ) {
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
