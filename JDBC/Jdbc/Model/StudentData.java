package Jdbc.Model;

public class StudentData {

	private int stid;
	private String name;
	private int marks;
	private long moblie;

	public int getStid() {
		return stid;
	}

	public void setStid(int stid) {
		this.stid = stid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	public long getMoblie() {
		return moblie;
	}

	public void setMoblie(long monblie) {
		this.moblie = monblie;
	}

	public String toString() {
		return stid + ":" + name + ":" + marks + ":" + moblie;
	}

}
