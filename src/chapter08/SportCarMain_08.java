package chapter08;

public class SportCarMain_08 extends Car{
	
	@Override
	public void speedUp() {
		speed +=10;
		System.out.println("speed: "+speed);
	}
	/*
	@Override
	public void stop() {
		System.out.println("스포트카가 멈춥니다.");
		speed=0;	
	}
	*/

	public static void main(String[] args) {
		
		SportCarMain_08 ac=new SportCarMain_08();
		ac.speedUp();
		ac.stop(); //부모클래스 메서드
	}

}
