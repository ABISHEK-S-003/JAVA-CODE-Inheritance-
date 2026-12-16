class Institution {
    String name, location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution created");
    }

    void cleanup() {
        System.out.println("Institution cleaned up");
    }
}

class College extends Institution {
    String university;
    int departments;

    College(String name, String location, String university, int departments) {
        super(name, location);
        this.university = university;
        this.departments = departments;
        System.out.println("College created");
    }

    void cleanup() {
        System.out.println("College cleaned up");
        super.cleanup();
    }
}

class Department extends College {
    String deptName, hod;

    Department(String name, String location, String university,
               int departments, String deptName, String hod) {
        super(name, location, university, departments);
        this.deptName = deptName;
        this.hod = hod;
        System.out.println("Department created");
    }

    void cleanup() {
        System.out.println("Department cleaned up");
        super.cleanup();
    }
}

class Inheritance6 {
    public static void main(String[] args) {
        Department d = new Department(
            "HICET", "Coimbatore", "Anna University",
            8, "AI & ML", "Dr. Kumar");

        System.out.println("\nCleaning up:");
        d.cleanup();

        // Construction happens from parent to child.
        // Cleanup happens from child to parent.
        // Java does not automatically guarantee object destruction order.
        // Here cleanup is explicitly called in reverse order.
    }
}