package user;

public class NormalUser extends Person {
	public NormalUser(String username) {
		super(username);
	}
	public void role() {
		System.out.println("welcome User: "+ username);
	}

}
