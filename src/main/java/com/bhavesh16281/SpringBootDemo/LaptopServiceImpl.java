package com.bhavesh16281.SpringBootDemo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class LaptopServiceImpl implements LaptopService {
	
	private List<Laptop> laptopList = new ArrayList<Laptop>();
	
	public LaptopServiceImpl() {
		laptopList.add(new Laptop(1, "Lenovo", 52000, 8, 512));
		laptopList.add(new Laptop(2, "Hp", 99000, 32, 512));
		laptopList.add(new Laptop(3, "Dell", 60000, 16, 256));
		laptopList.add(new Laptop(4, "Asus", 35000, 8, 512));
	}
	@Override
	public List<Laptop> findAllLaptops() {
		return laptopList;
	}

	@Override
	public Laptop getLaptopById(int id) {
		return laptopList.get(id);
	}

	@Override
	public void deleteAllLaptops() {
		laptopList.clear();
	}

}
