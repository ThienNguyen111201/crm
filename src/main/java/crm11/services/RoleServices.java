package crm11.services;

import java.util.List;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import crm11.entity.RoleEntity;
import crm11.entity.UserEntity;
import crm11.repository.RoleRepository;
import crm11.repository.UserRepository;

public class RoleServices {
	private RoleRepository roleRepository = new RoleRepository();
	private UserRepository userRepository = new UserRepository();
	public List<RoleEntity> getAllRole(){
		return roleRepository.findAll();
	}
	public String createRole(RoleEntity role) {
		String message = "";
		RoleEntity roleCheck = roleRepository.findRoleByName(role.getName());
		if(roleCheck != null) {
			return message = "Role đã tồn tại!";
		}
		roleRepository.saveRole(role);
		return message;
	}
	public String updateRole(RoleEntity role) {
		String message = "";
		RoleEntity roleCheck = roleRepository.findRoleByName(role.getName());
		if(roleCheck != null && roleCheck.getId() != role.getId()) {
			return message = "Role đã tồn tại";
		}
		roleRepository.updateRoleById(role);
		return message;
		
	}
	public String deleteRole(int roleid , UserEntity usermain) {
		String message = "";
		if(!"ROLE_ADMIN".equals(usermain.getRole().getName())) {
			return message = "Bạn không có quyền xóa";
		}
		roleRepository.deleteRole(roleid);
		return message;
	}
	public RoleEntity getRoleById(int roleId) {
		return roleRepository.findById(roleId);
	}
	public UserEntity getUserById(int usermainId) {
		return userRepository.findById(usermainId);
	}
	public UserEntity getUserMain(HttpServletRequest req) {
		UserEntity usermain = new UserEntity();
		Cookie[] cookies = req.getCookies();
		String usermainId = "";
		if(cookies == null) return null;
		if(cookies != null && cookies.length > 0) {
			for(Cookie cookie: cookies) {
				String nameCookie = cookie.getName();
				String valueCookie = cookie.getValue();
				if(nameCookie.equals("user_id")) {
					usermainId = valueCookie;
				}
			}
		}
		usermain = userRepository.findById(Integer.parseInt(usermainId));
		return usermain;
	}
}
