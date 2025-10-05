package Day_05.event;

public class Faculty extends Participant {
	private String department;

	public Faculty(String name, String email, String phone, String department) {
		super(name, email, phone);
		this.department = department;
	}

	@Override
	public String toString() {
		return String.format("Faculty[%s, Department: %s]",
				super.toString(), department);
	}
}