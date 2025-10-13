package com.bhavesh16281.SpringBootDemo;

import org.springframework.stereotype.Component;


public class Laptop {
	
	private int id;
	private String name;
	private double price;
	private int ram;
	private int rom;
	
	
	public Laptop(int id,String name, double price, int ram, int rom) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.ram = ram;
		this.rom = rom;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	public int getRom() {
		return rom;
	}
	public void setRom(int rom) {
		this.rom = rom;
	}
	
	
}
