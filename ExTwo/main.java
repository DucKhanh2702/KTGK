import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

class Student {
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
        return "ID: " + id + ", Name: " + name + ", GPA: " + gpa;
    }
}


class StudentManager<T> {
      private List<T> data;

public StudentManager() {
    data = new ArrayList<>();
}
public void add(T item) {
    data.add(item);
}
public List<T>getAll() {
    return data;
}
}
public class main {
    
    public static double calculateAverageGpa(List<Student> students) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Loi: gia lap do tre", e);
        }
        
        if (students == null || students.isEmpty()) {
            return 0.0;
        }
        
        double totalGpa = 0;
        for (Student student : students) {
            totalGpa += student.getGpa();
        }
        
        return totalGpa / students.size();
    }
    public static void main(String[] args) {
        StudentManager<Student> manager = new StudentManager<>();

        manager.add(new Student("SV001", "Pham Thanh Hai", 2.3));
        manager.add(new Student("SV002", "Ha Van Vo Quyen", 3.6));
        manager.add(new Student("SV003", "Do Dang Viet Hoang", 3.0));

        List<Student> students = manager.getAll();

        for (Student student : students) {
            System.out.println(student.toString());
        }

        CompletableFuture.supplyAsync(() -> calculateAverageGpa(students))
                .thenAccept(average -> {
                    System.out.println("Diem TB cua he thong: " + average);
                })
                .exceptionally(ex -> {
                    System.out.println(" xay ra loi: " + ex.getMessage());
                    return null;
                });

        System.out.println("khong bi chan, tiep tuc chay");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}