package domain;

public class User {
	
	private String id;
	private String pw;
	private String email;
	private String phone;
	private String regdate;
	private String lastlogin;

	public User() {}
	
	
	public User(String id, String pw) {
		this.id = id;
		this.pw = pw;
	}

	
	public User(String id, String pw, String email, String phone, String regdate, String lastlogin) {
		this.id = id;
		this.pw = pw;
		this.email = email;
		this.phone = phone;
		this.regdate = regdate;
		this.lastlogin = lastlogin;
	}


	public User(String id, String pw, String email, String phone) {
		this.id = id;
		this.pw = pw;
		this.email = email;
		this.phone = phone;
	}


	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	

	public String getPw() {
		return pw;
	}

	public void setPw(String pw) {
		this.pw = pw;
	}
	

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	
	public String getRegdate() {
		return regdate;
	}

	public void setRegdate(String regdate) {
		this.regdate = regdate;
	}

	
	public String getLastlogin() {
		return lastlogin;
	}

	public void setLastlogin(String lastlogin) {
		this.lastlogin = lastlogin;
	}
	

	@Override
	public String toString() {
		return "User [id=" + id + ", pw=" + pw + ", email=" + email + ", phone=" + phone + ", regdate=" + regdate
				+ ", lastlogin=" + lastlogin + "]";
	}
}
