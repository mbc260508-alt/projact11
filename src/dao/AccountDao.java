package dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import dto.AccountDto;

public class AccountDao {

	Scanner scanner = new Scanner(System.in);
	
	
	private List<AccountDto> list = new ArrayList<AccountDto>();

	
	public AccountDao() {
		
	    list.add(new AccountDto("26/06/07", "인형뽑기", "지출", 25000, "짱구그네"));
		list.add(new AccountDto("26/06/05", "국민취업지원", "수입", 600000, "수당"));
		list.add(new AccountDto("26/06/09", "내일내움", "수입", 300000, "수당"));
		list.add(new AccountDto("26/06/08", "소득세", "수입", 300000, "소득세"));
	}
	
	
	
	public void usage() {
		System.out.print("용도를 입력해주세요 > ");
		String usage = scanner.next();

		int index = searchMethod(usage);
		
		if(index == -1) 
			System.out.println("해당하는 데이터를 찾을 수 없습니다.");
		select();
	} 


	public int searchMethod(String usage) {
		int index = -1;
		for (int i = 0; i < list.size(); i++) {
			if(usage.equals(list.get(i).getUse())) {
				index = i;
				System.out.println(list.get(index));
				break;
			} 
		} 
		return index;
	}
	
	
	public void select() {
		System.out.println("\n1. 년월별 결산\n2. 수입/지출별\n3. 용도별\n4. 종료");
		System.out.print("\n검색 기준을 선택해주세요 > ");
		int menu = scanner.nextInt();
		
		switch(menu) {
			case 1: select();
				break;
			case 2:
				break;
			case 3: usage();
				break;
			case 4: return;
		} 
			
	} 


	public void insert() {
		System.out.println("가계부 기입을 시작합니다.\n.\n.\n");
		
		System.out.print("날짜를 입력해주세요 > ");
		String date = scanner.next();
		
		System.out.print("용도를 입력해주세요 > ");
		String use = scanner.next();
		
		System.out.print("수입ㆍ지출을 구분해주세요 > ");
		String classify = scanner.next();
		
		System.out.print("금액을 입력해주세요 > ");
		int money = scanner.nextInt();
		
		System.out.print("내용을 입력해주세요 > ");
		String memo = scanner.next();
		
		System.out.println("\n기입이 완료되었습니다!");
		
		AccountDto dto = new AccountDto(date, use, classify, money, memo);
		list.add(dto);
	}
	

	public void update() {
		System.out.print("수정할 데이터의 용도를 입력해주세요 > ");
		String usage = scanner.next();
		
		int index = searchMethod(usage);
		System.out.println("\n변경할 항목을 골라주세요.\n\n1. 날짜\n2. 용도\n3. 수입/지출\n4. 금액\n5. 메모");
		int num = scanner.nextInt();
		
		switch(num) {
			case 1: 
				System.out.print("날짜를 수정해주세요 > ");
				String date = scanner.next();
				list.get(index).setDate(date);
				System.out.println(".\n.\n.\n날짜가 성공적으로 변경되었습니다.");
				break;
			case 2:
				System.out.print("용도를 수정해주세요 > ");
				String use = scanner.next();
				list.get(index).setUse(use);
				System.out.println(".\n.\n.\n용도가 성공적으로 변경되었습니다.");
				break;
			case 3:
				System.out.print("수입/지출을 수정해주세요 > ");
				String classify = scanner.next();
				list.get(index).setClassify(classify);
				System.out.println(".\n.\n.\n수입/지출이 성공적으로 변경되었습니다.");
				break;
			case 4:
				System.out.print("금액을 수정해주세요 > ");
				int money = scanner.nextInt();
				list.get(index).setMoney(money);
				System.out.println(".\n.\n.\n금액이 성공적으로 변경되었습니다.");
				break;
			case 5:
				System.out.print("내용을 수정해주세요 > ");
				String memo = scanner.next();
				list.get(index).setMemo(memo);
				System.out.println(".\n.\n.\n내용이 성공적으로 변경되었습니다.");
				break;
			default:
				System.out.println("잘못 입력하셨습니다.");
				break;
		}
	}
	

	public void delete() {
		System.out.print("삭제할 데이터의 용도를 입력해주세요 > ");
		String usage = scanner.next();
		
		int index = searchMethod(usage);
		System.out.print("위의 데이터를 삭제하시겠습니까?(Y/N) ");
		String answer = scanner.next();
		if(answer.equalsIgnoreCase("Y")) {
			list.remove(index);
			System.out.println(".\n.\n.\n데이터가 성공적으로 삭제되었습니다.");
		} else if(answer.equalsIgnoreCase("N")) {
			delete();
		} else System.out.println("잘못 입력하셨습니다.");
		
		if(index == -1) {
			System.out.println("해당하는 데이터를 찾을 수 없습니다.");
		}
		
	} 
	
}