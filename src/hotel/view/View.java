package hotel.view;

import java.util.Scanner;

import hotel.controller.Controller;

public class View {
	private Scanner sc;
	private Controller controller;

	
	public View() {
	 sc = new Scanner(System.in);
	 controller = new Controller();
	}
	
	public void work() {
		while(true) {
			System.out.println("==== KH 호텔 ====");
			System.out.println("1.체크인");
			System.out.println("2.체크아웃");
			System.out.println("3.저장");
			System.out.println("4.종료");
	
			System.out.print("번호 입력: ");
			int num = sc.nextInt();
			sc.nextLine();
		
		switch (num) {
		case 1:
			System.out.print("이름 : ");
			String name = sc.nextLine();

			System.out.print("전화번호 : ");
			String phone = sc.nextLine();
			
			System.out.print("객실번호 : ");
			int roomNo = sc.nextInt();
			
			controller.checkIn(name,phone,roomNo);
			
			System.out.println("체크인 완료입니다.");
			break;
		case 2:
			System.out.print("이름 : ");
			String name1 = sc.nextLine();

			System.out.print("전화번호 : ");
			String phone1 = sc.nextLine();
			
			controller.checkOut(name1,phone1);
			
			System.out.print("체크아웃 완료입니다.");
			break;
		case 3:
			System.out.println("저장이 완료되었습니다.");
			break;
		case 4:
			System.out.println("프로그램이 종료됩니다.");
			return;
		default :
			System.out.println("잘못 입력하였습니다.");
			break;
		}
		}
	}
}
