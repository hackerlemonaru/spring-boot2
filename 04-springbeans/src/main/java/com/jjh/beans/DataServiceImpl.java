package com.jjh.beans;

import java.util.Random;

public class DataServiceImpl implements DataService {
	
	private Random random;
	
	public DataServiceImpl() {
		random = new Random();
	}

	@Override
