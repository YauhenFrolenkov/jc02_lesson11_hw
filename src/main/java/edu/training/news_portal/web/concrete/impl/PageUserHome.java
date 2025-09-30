package edu.training.news_portal.web.concrete.impl;

import java.io.IOException;

import edu.training.news_portal.beans.User;
import edu.training.news_portal.web.concrete.Command;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class PageUserHome implements Command{
	
	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession (false);
		
		if(session == null) {
			response.sendRedirect("NewsPortalController?command=page_auth&message=need_auth");
			return;
		}
		
		User user = (User)session.getAttribute("auth");
		
		if(user == null) {
			response.sendRedirect("NewsPortalController?command=page_auth&message=need_auth");
			return;
		}
		
		//logic 
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/userHome.jsp");
		dispatcher.forward(request, response);
		
	}

}
