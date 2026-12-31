package Collections.foodordermanagementsystem;

import java.util.Objects;

public class EqualsAndHashcodeContract
{
    public static void main(String[] args) {
        Student s1 = new Student(101,"arun");
        Student s2 = new Student(101,"arun");

        System.out.println(s1.equals(s2));
        System.out.println(s1.hashCode() == s2.hashCode());
    }
}

class Student {
    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Student))
            return false;

        Student s = (Student) obj;

        return this.id == s.id &&
                Objects.equals(this.name, s.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
