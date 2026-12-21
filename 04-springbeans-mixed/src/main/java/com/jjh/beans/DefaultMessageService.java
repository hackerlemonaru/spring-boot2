package com.jjh.beans;

public class DefaultMessageService implements MessageService {
	
	private String message;
	
	public DefaultMessageService() {
		this("Welcome");
	}
