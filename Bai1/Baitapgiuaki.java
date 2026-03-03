
public class Baitapgiuaki {
    public class Student {
    private String id;
    private String name;
    private double gpa;

    
    public Student(String id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

   
    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}



public class StudentManager<T> {

    private List<T> data;

    
    public StudentManager() {
        data = new ArrayList<>();
    }

 
    public void add(T item) {
        data.add(item);
    }

  
    public List<T> getAll() {
        return data;
    }
}
public class Main {
    public static void main(String[] args) {

        
        StudentManager<Student> manager = new StudentManager<>();


        manager.add(new Student("SV01", "Nguyen Van A", 8.5));
        manager.add(new Student("SV02", "Tran Thi B", 7.8));
        manager.add(new Student("SV03", "Le Van C", 9.2));

    
        for (Student s : manager.getAll()) {
            System.out.println(s);
        }
    }
}


}

