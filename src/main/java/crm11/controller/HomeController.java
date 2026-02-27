package crm11.controller;


import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm11.entity.UserEntity;
import crm11.services.UserServices;
@WebServlet (name = "HomeController" , urlPatterns = {"/Home"})
public class HomeController extends HttpServlet{
	private UserServices userServices = new UserServices();  
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Cookie[] cookies = req.getCookies();
		String id = "";
		if(cookies != null && cookies.length > 0) {
			for(Cookie cookie: cookies ) {
				String nameCookie = cookie.getName();
				String valueCookie = cookie.getValue();
				if(nameCookie.equals("user_id")) {
					id = valueCookie;
				}
			}
		}
		UserEntity user = userServices.getUserById(Integer.parseInt(id));
		req.setAttribute("user", user);
		req.getRequestDispatcher("home.jsp").forward(req, resp);
	}
	
}
