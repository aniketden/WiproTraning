package DayFour;

public class Patient {
	    private int id;
	    private String n;
	    private int a;
	    private String illness;

	    public Patient(int id, String name, int age, String illness) {
	        this.id = id;
	        this.n = name;
	        this.a = age;
	        this.illness = illness;
	    }
	    public int getId() {
	        return id;
	    }

	    public String getName() {
	        return n;
	    }

	    public int getAge() {
	        return a;
	    }

	    public String getIllness() {
	        return illness;
	    }
	}


