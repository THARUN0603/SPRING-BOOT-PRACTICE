package in.main.model;

public class Employee {

	private int id;
    private String hi;

    public Employee(int id, String hi) {
        this.id = id;
        this.hi = hi;
    }
	public int getId() {
		return id;
	}
	public String getHi() {
		return hi;
	}
}
