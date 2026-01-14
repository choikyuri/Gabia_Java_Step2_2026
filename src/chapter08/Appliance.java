package chapter08;

public class Appliance {
	
	String brand;
	
    //오버라이딩
	public Appliance(String brand) {
		this.brand = brand;
	}
	
	void turnOn() {
		System.out.println(brand + " 전원을 켭니다.");
	}

	void turnOff() {
		System.out.println(brand + " 전원을 끕니다.");
	}

}
