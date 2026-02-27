package crm11.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm11.controller.UserController;
@WebFilter (filterName = "AuthenticationFilter", urlPatterns = {"/user_add","/edit_user","/role_add","/edit_role","/add_job","/edit_job","/add_task","/edit_task"})
public class AuthenticationFilter implements Filter  {
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;
		
		String role = "";
		Cookie[] cookies = req.getCookies();
		for(Cookie cookie : cookies) {
			String name = cookie.getName();
			String value = cookie.getValue();
			if(name.equals("role")) {
				role = value;
			}
		}
		String url = req.getServletPath();
		if (role == null || role.isEmpty()) {
		    resp.sendRedirect(req.getContextPath() + "/login");
		    return;
		}

		if (url.equals("/edit_user") || url.equals("/user_add")) {
		    if (!role.equals("ROLE_ADMIN")) {
		    	req.setAttribute("message","Bạn không có quyền truy cập!" );
		    	req.setAttribute("url", "users");
		        req.getRequestDispatcher("404.jsp").forward(request, response);
		        return;
		    }
		}
		if(url.equals("/role_add") || url.equals("/edit_role")) {
			if(!role.equals("ROLE_ADMIN")) {
				req.setAttribute("messaage", "Bạn không có quyền truy cập!");
				req.setAttribute("url", "roles");
				req.getRequestDispatcher("404.jsp").forward(request, response);
				return;
			}
		}
		
		if(url.equals("/add_job") || url.equals("/edit_job")) {
			if(!role.equals("ROLE_ADMIN")) {
				req.setAttribute("messaage", "Bạn không có quyền truy cập!");
				req.setAttribute("url", "jobs");
				req.getRequestDispatcher("404.jsp").forward(request, response);
				return;
			}
		}
		if(url.equals("/add_task") || url.equals("/edit_task")) {
			if(!role.equals("ROLE_ADMIN")) {
				req.setAttribute("messaage", "Bạn không có quyền truy cập!");
				req.setAttribute("url", "tasks");
				req.getRequestDispatcher("404.jsp").forward(request, response);
				return;
			}
		}

		chain.doFilter(request, response);
				
	}
	
}
