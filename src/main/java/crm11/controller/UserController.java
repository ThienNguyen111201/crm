package crm11.controller;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import crm11.entity.RoleEntity;
import crm11.entity.UserEntity;
import crm11.repository.UserRepository;
import crm11.services.UserServices;
import crm11.utils.SHA256Util;
@WebServlet (name = "UserController" , urlPatterns = {"/users","/user_add","/edit_user","/delete_user"})
public class UserController extends HttpServlet {
	private UserServices userServices = new UserServices();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		switch (url) {
		case "/users":
			uiLoadUser(req,resp);
			break;
		case "/user_add":
			doGetUserAdd(req,resp);
			break;
		case "/edit_user":
			doGetEditUser(req,resp);
			break;
		}
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	   String url = req.getServletPath();
	   switch(url) {
	   	case "/edit_user":
			 doPostEditUser(req,resp);
			 break;
	   	case "/user_add":
	   		doPostAddUser(req, resp);
	   		break;
	   	case "/delete_user":
	   		doPostDeleteUser(req, resp);
	   		break;
	   }
	}
	private void uiLoadUser(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		List<UserEntity> users = userServices.getAllUser();
		req.setAttribute("users", users);
		req.setAttribute("usermain", userServices.userMain(req));
		req.getRequestDispatcher("users_table.jsp").forward(req, resp);
	}
	private void doGetEditUser(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		loadEditUser(req);
		req.getRequestDispatcher("edit_user.jsp").forward(req, resp);
	}
	private void doPostEditUser(HttpServletRequest req, HttpServletResponse resp) throws ServletException,IOException {
		
		UserEntity user = new UserEntity();
		user.setId(Integer.parseInt(req.getParameter("id")));
		user.setFullname(req.getParameter("full_name"));
		user.setEmail( req.getParameter("email"));
		user.setPhone(req.getParameter("phone_no"));
		user.setPassword(SHA256Util.sha256(req.getParameter("password")));
		RoleEntity roleEntity = new RoleEntity();
		roleEntity.setId(Integer.parseInt(req.getParameter("role_id")));
		user.setRole(roleEntity);
		String message = userServices.updateUser(user);
		if(message != null && !message.isEmpty()) {
			req.setAttribute("message",message);
			loadEditUser(req);
			req.getRequestDispatcher("edit_user.jsp").forward(req, resp);
			
		}else
		{
			resp.sendRedirect(req.getContextPath() +"/users");
			}
	}
	private void doGetUserAdd(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException   {
		loadUserAdd(req);
		req.getRequestDispatcher("user_add.jsp").forward(req, resp);
	}
	private void doPostAddUser(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		UserEntity user = new UserEntity();
		user.setFullname(req.getParameter("full_name"));
		user.setFirstname("");
		user.setLastname("");
		user.setEmail(req.getParameter("email"));
		user.setPhone(req.getParameter("phone_no"));
		user.setPassword(req.getParameter("password"));
		int roleid = Integer.parseInt(req.getParameter("role_id"));
		RoleEntity role = new RoleEntity();
		role.setId(roleid);
		user.setRole(role);
		String message = userServices.createUser(user);
		if(!message.isEmpty()) {
			req.setAttribute("message", message);
			loadUserAdd(req);
			req.getRequestDispatcher("user_add.jsp").forward(req, resp);
		
		}else {
			resp.sendRedirect(req.getContextPath() + "/users");
		}
	}
	
	private void doPostDeleteUser(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		int id = Integer.parseInt(req.getParameter("id"));
		UserEntity usermain = userServices.userMain(req);
		String message = userServices.deleteUserById(id, usermain);
		if(message != null && !message.isEmpty()) {
			req.setAttribute("url", "users");
			req.setAttribute("message", message);
			req.getRequestDispatcher("404.jsp").forward(req, resp);
		}else {
		resp.sendRedirect(req.getContextPath() + "/users");
		}
	}
	private void loadUserAdd(HttpServletRequest req) {
		List<RoleEntity> listRole = userServices.getAllRole();
		UserEntity usermain = userServices.userMain(req);
		req.setAttribute("usermain", usermain);
		req.setAttribute("listRole", listRole);
	}
	private void loadEditUser(HttpServletRequest req) {
		int id = Integer.parseInt(req.getParameter("id"));
		req.setAttribute("usermain", userServices.userMain(req));
	    req.setAttribute("user", userServices.getUserById(id));
	    req.setAttribute("listRole", userServices.getAllRole());
	}
	
}
