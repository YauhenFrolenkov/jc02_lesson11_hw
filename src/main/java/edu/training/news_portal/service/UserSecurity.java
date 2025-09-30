package edu.training.news_portal.service;

import edu.training.news_portal.beans.User;

public interface UserSecurity {
	
	abstract User singIn(String login, String password) throws ServiceException;

}
