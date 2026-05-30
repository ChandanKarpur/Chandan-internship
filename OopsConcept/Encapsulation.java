package code.java.OopsConcept;

class Student{
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
public class Encapsulation {
    static void main(String[] args) {
        Student st=new Student();
        st.setName("chandan");
        st.setAge(21);
        System.out.println("name is :"+st.getName()+"\n"+"age is :"+st.getAge());
    }
}
