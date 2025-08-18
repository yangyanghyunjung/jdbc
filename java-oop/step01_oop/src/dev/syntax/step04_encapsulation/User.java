package dev.syntax.step04_encapsulation;


/*
 * 요구사항
	
	User 클래스 캡슐화하기
	
	User 클래스는 회원 객체를 모델링한 클래스이다.
	
	필드 summary
	- username - 회원 아이디 
	- password - 비밀번호
	
	메서드 summary
	- setPassword(String oldPassword, String newPassword) - 비밀번호 변경
	- login(String inputPassword) - 로그인
	
	클래스 요구사항
	1. username 값은 외부에서 어디든지 접근하여 조회할 수 있어야 함
	2. username과 password는 객체를 생성할 때만 초기화할 수 있음
	3. 회원 객체 생성 이후 username은 절대 변경 불가 
	3. 비밀번호는 변경할 수 있는데, 비밀번호를 변경하려면 기존 패스워드와 새로운 패스워드를 전달받아야 함
	- 전달받은 패스워드가 기존 패스워드와 일치하면 새로운 패스워드로 비밀번호가 변경됨
	
	4. 회원은 비밀번호를 입력받아 로그인을 수행할 수 있음
	로그인 검증 과정 역시 전달받은 패스워드와 기존 패스워드가 일치하면 true를 반환하며 로그인이 성공함
 * 
 * */


public class User {
	private String userName;
	private String password;
	
	public User(String userName, String password) {
		this.userName = userName;
		this.password = password;
	}
	
	public String getUserName() {
		return userName;
	}
	
	public void changePassword(String oldPassword, String newPassword) {
		if (this.password.equals(oldPassword)) {
			this.password = newPassword;
			System.out.println("비밀번호 변경 성공");
		} else {
			System.out.println("기존 비밀번호가 일치하지 않습니다.");
		}
	}
	
	public void login(String userName, String password) {
		if (userName.equals(this.userName) && password.equals(this.password)) {
			System.out.println("로그인 성공");
		} else {
			
			System.out.println("똑바로 입력해");
		}
	}
	
}
