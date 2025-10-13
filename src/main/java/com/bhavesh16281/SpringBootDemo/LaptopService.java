package com.bhavesh16281.SpringBootDemo;

import java.util.List;

public interface LaptopService {
	
	List<Laptop> findAllLaptops();
	Laptop getLaptopById(int id);
	void deleteAllLaptops();

}
