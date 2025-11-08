public class Staff {
    private String name;
    private String address;
    private String school;
    private double salary;

    public Staff(String name, String address, String school, double salary) {
        this.name = name;
        this.address = address;
        this.school = school;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Staff[name=" + name + 
               ", address=" + address + 
               ", school=" + school + 
               ", salary=" + salary + "]";
    }
}

public class Student {
    private String name;
    private String address;
    private String program;
    private int year;
    private double fee;

    public Student(String name, String address, String program, int year, double fee) {
        this.name = name;
        this.address = address;
        this.program = program;
        this.year = year;
        this.fee = fee;
    }

    @Override
    public String toString() {
        return "Student[name=" + name + 
               ", address=" + address + 
               ", program=" + program + 
               ", year=" + year + 
               ", fee=" + fee + "]";
    }
}

public class TestRun {
    public static void main(String[] args) {
        System.out.println("Staff ");    
        Staff ck = new Staff("Chanakarn Kingkaew", "85/1 PIM Nonthaburi", "PIM", 1_000_000);
        System.out.println(ck);
    
        System.out.println("Student # 1");
        Student cv = new Student("Katarina Blu", "85/1 PIM Nonthaburi", "CAI", 2558, 50000);
        System.out.println(cv);
    } 
}
