package user;

public class Admin  extends Person{
	public Admin(String username) {
		super(username);
	}
	public void role() {
		System.out.println("welcome to Admin: "+ username);
	}

}
