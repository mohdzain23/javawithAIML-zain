package com.Inheritence;

class Vehicle {
		String name;
		String brand;
		public Vehicle(String name, String brand) {
			super();
			this.name = name;
			this.brand = brand;
		}
		public void display() {
			System.out.println("Name :"+name);
			System.out.println("Brand :"+brand);
		}
	}
	class Car extends Vehicle{
		int noWheels;

		public Car(String name, String brand, int noWheels) {
			super(name, brand);
			this.noWheels = noWheels;
		}
		// method overriding
		public void display() {
			super.display();
			System.out.println("noWheels:"+noWheels);
		}
	}
	public class Inheritence1 {
		public static void main(String[] args) {
			Car c = new Car("tesla","modelx",4);
			c.display();
			
		}

	}


