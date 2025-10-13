package com.bhavesh16281.SpringBootDemo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class ApiController {
	
	@Autowired
	private LaptopService laptopService;
	
	@GetMapping("/findLaptop")
	 public List<Laptop> findAllLaptops() {
        return laptopService.findAllLaptops();
    }
	@GetMapping("/")
	public String welocme() {
		return "Welome to Laptop Service API";
	}
	@GetMapping("/findById/{id}")
	public Laptop findById(@PathVariable int id){
		return laptopService.getLaptopById(id-1);
	}
	@DeleteMapping("delete")
	public String deleteAll() {
		laptopService.deleteAllLaptops();
		return "All Books have been Deleted";
	}
	

}
