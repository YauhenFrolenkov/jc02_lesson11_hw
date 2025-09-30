package edu.training.news_portal.dao.impl;

import edu.training.news_portal.beans.User;
import edu.training.news_portal.dao.DaoException;
import edu.training.news_portal.dao.UserDao;

public class DBUserDao implements UserDao{

	@Override
	public User checkControl(String login, String password) throws DaoException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean registration() throws DaoException {
		// TODO Auto-generated method stub
		return false;
	}

}
