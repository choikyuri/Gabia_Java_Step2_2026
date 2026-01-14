package chapter08;

import java.util.Scanner;

public class CalculatorMain_Ex {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.print("정수 A를 입력하세요: ");
		int a = s.nextInt();
		System.out.print("정수 B를 입력하세요: ");
		int b = s.nextInt();
		
		Example_01[] calculators = { new CalPlus(), new CalMinus() };
		/*
		Example calculators1 = new CalPlus();
		Example calculators2 = new CalMinus();
		 */
		/*
		calculators1.getResult(a, b);
		calculators2.getResult(a, b);
		*/
		
		// 방법1
		for (Example_01 ca : calculators) {
			System.out.println(ca.getClass().getSimpleName() + ": " + ca.getResult(a, b));
		}
		System.out.println();
		
		//방법2: 메서스 활용
		int plus=calc(new CalPlus(),a,b);
		System.out.println("두 수의 합: " + plus);
		int minus=calc(new CalMinus(),a,b);
		System.out.println("두 수의 차: " + minus);
		
		System.out.println();
		//방법2: 메서스 활용
		System.out.println("두 수의 합: " + calc(new CalPlus(),a,b));
		System.out.println("두 수의 차: " + calc(new CalMinus(),a,b));
		
		
	}//main
	
	public static int calc(Example_01 c1, int a, int b) {
		
		return c1.getResult(a, b);
	}

}
