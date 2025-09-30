package edu.training.news_portal.service.impl;

import edu.training.news_portal.beans.User;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.UserSecurity;

public class NewsPortalUserSecurity implements UserSecurity {

	@Override
	public User singIn(String login, String password) throws ServiceException {
		if("user@mail.ru".equals(login) && "123".equals(password)) {
			
			return new User("Yauhen");  
		}
		return null;
	} 

}
