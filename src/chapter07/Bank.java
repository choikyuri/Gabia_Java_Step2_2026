package chapter07;

import chapter08.A_03;

public class Bank  {

	private String point; // 지점명
	private String tel; // 전화번호
	static float interest; // 은행이자
	

	// 생성자(지점명, 전화번호)
	public Bank(String point, String tel) {
		this.point = point;
		this.tel = tel;
		
	}

	// 결과 출력 메서드
	public void getBank() {
		System.out.println("지점: " + point + "\n" + "전화번호: " + tel + "\n은행이자: " + interest);
	}

}
