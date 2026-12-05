
public class Student extends Person
{

    private int id;
    private String course;

    public Student(int id, String name, int age, String course) 
    {
        super(name, age);
        this.id = id;
        this.course = course;
    }

    public int getId() 
    {
        return id;
    }
    public String getCourse() 
    {
        return course;
    }
    public void setCourse(String course) 
    {
        this.course = course;
    }
    @Override
    public String toString() 
    {
        return "ID: " + id +" | Name: " + getName() +" | Age: " + getAge() +" | Course: " + course;
    }
}
