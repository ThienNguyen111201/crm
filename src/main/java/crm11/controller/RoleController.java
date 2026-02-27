package crm11.controller;



import java.io.IOException;
import java.net.CookieHandler;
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
import crm11.services.RoleServices;
@WebServlet (name = "RoleController" , urlPatterns = {"/roles", "/role_add","/delete_role","/edit_role"})
public class RoleController extends HttpServlet {
	private RoleServices roleServices = new RoleServices();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		switch (url) {
		case "/roles":
			uiRole(req,resp);
			break;
		case "/role_add":
			doGetAddRole(req, resp);
			break;
		case "/edit_role":
			doGetEditRole(req, resp);
			break;
		}
		
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		switch (url) {
		case "/role":
			
			break;

		case "/role_add":
			doPostAddRole(req, resp);
			break;
		case "/delete_role":
			doPostDeleteRole(req, resp);
			break;
		case "/edit_role":
			doPostEditRole(req, resp);
			break;
		}
	}
	private void uiRole(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity usermain = roleServices.getUserMain(req);
		req.setAttribute("usermain", usermain);
		List<RoleEntity> listrole = roleServices.getAllRole();
		req.setAttribute("listrole", listrole);
		req.getRequestDispatcher("roles.jsp").forward(req, resp);
	}
	private void doGetAddRole(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity usermain = roleServices.getUserMain(req);
		req.setAttribute("usermain", usermain);
		req.getRequestDispatcher("role_add.jsp").forward(req, resp);
	}
	private void doPostAddRole(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		RoleEntity role = new RoleEntity();
		role.setName(req.getParameter("role_name"));
		role.setDescription(req.getParameter("description"));
		String message = roleServices.createRole(role);
		if(!message.isEmpty()) {
			req.setAttribute("message", message);
			req.getRequestDispatcher("role_add.jsp").forward(req, resp);
		}else {
			
			resp.sendRedirect(req.getContextPath()+"/roles");
		}
	}
	private void doPostDeleteRole(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		int roleid = Integer.parseInt(req.getParameter("role_id"));
		UserEntity usermain = roleServices.getUserMain(req);
		String message = roleServices.deleteRole(roleid, usermain);
		if(!message.isEmpty()) {
			req.setAttribute("message", message);
			req.setAttribute("url", "roles");
			req.getRequestDispatcher("404.jsp").forward(req, resp);
		}else {
		resp.sendRedirect(req.getContextPath() + "/roles");
		}
	}
	private void loadEditRole(HttpServletRequest req) {
		req.setAttribute("usermain", roleServices.getUserMain(req));
		int roleId = Integer.parseInt(req.getParameter("role_id"));	
		RoleEntity role = roleServices.getRoleById(roleId);
		req.setAttribute("role", role);
	}
	private void doGetEditRole(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		loadEditRole(req);
		req.getRequestDispatcher("edit_role.jsp").forward(req, resp);
	}
	private void doPostEditRole (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RoleEntity role = new RoleEntity();
		role.setId(Integer.parseInt(req.getParameter("role_id")));
		role.setName(req.getParameter("role_name"));
		role.setDescription(req.getParameter("description"));
		String message = roleServices.updateRole(role);
		if(!message.isEmpty()) {
			req.setAttribute("message", message);
			loadEditRole(req);
			req.getRequestDispatcher("edit_role.jsp").forward(req, resp);
			
		}else {
			roleServices.updateRole(role);
			resp.sendRedirect(req.getContextPath() + "/roles");
		}
	}

	
}
