package edu.training.news_portal.web.concrete;

import java.util.HashMap;
import java.util.Map;

import edu.training.news_portal.web.concrete.impl.DoAuth;
import edu.training.news_portal.web.concrete.impl.PageAuth;
import edu.training.news_portal.web.concrete.impl.PageMain;
import edu.training.news_portal.web.concrete.impl.PageRegistration;
import edu.training.news_portal.web.concrete.impl.PageUserHome;

public class CommandProvider {
	
	private final Map<RequestPath, Command> commands = new HashMap<>();
	
	public CommandProvider() {
		commands.put(RequestPath.PAGE_AUTH, new PageAuth());
		commands.put(RequestPath.PAGE_MAIN, new PageMain());
		commands.put(RequestPath.PAGE_REGISTRATION, new PageRegistration());
		commands.put(RequestPath.DO_AUTH, new DoAuth());
		commands.put(RequestPath.PAGE_USER_HOME, new PageUserHome());
		
	}
	
	public Command take(String path) {
		Command command;
		try {
			RequestPath pathName = RequestPath.valueOf(path.toUpperCase());
			return commands.get(pathName);
		} catch(IllegalArgumentException | NullPointerException e) {
			return null; // stub
			
		}
	}

}
