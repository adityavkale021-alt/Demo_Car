package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Car;
import com.example.demo.repository.CarRepository;

@Service
public class CarServiceImpl implements CarService {

	@Autowired
	private CarRepository sr;
	
	@Override
	public void add(Car s) {
		// TODO Auto-generated method stub
      sr.save(s);
	}

	@Override
	public List<Car> disaply() {
		// TODO Auto-generated method stub
		return sr.findAll();
	}

}
