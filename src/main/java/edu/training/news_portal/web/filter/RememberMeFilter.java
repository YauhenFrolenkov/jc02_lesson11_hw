package edu.training.news_portal.web.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@WebFilter("/NewsPortalController") 
public class RememberMeFilter extends HttpFilter implements Filter {

	public RememberMeFilter() {
		super();
	}

	public void destroy() {
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpSession session = ((HttpServletRequest) request).getSession(false);  

		if (session == null || session.getAttribute("user") == null) {  
			Cookie[] cookies = ((HttpServletRequest) request).getCookies();

			for (Cookie c : cookies) {
				if (c.getName().equals("remember-me")) {
					int userID = Integer.parseInt(c.getValue());
					// мозговой штурм
				}
			}
		}// мозговой штурм
		System.out.println("CharacterEncodingFilter before");
		chain.doFilter(request, response);
		System.out.println("CharacterEncodingFilter after");
	}

	public void init(FilterConfig fConfig) throws ServletException {

	}

}



