public class student{
    private int id;
    private String name;
    private String department;
    private int year;
    private String email;

    public student(int id,String name,String department,int year,String email){
        this.id = id;
        this.name=name;
        this.department=department;
        this.year=year;
        this.email=email;

    }

    public int getId(){
        return id;
    }

    public void setName(String name){
        this.name=name;

    }

    public void setDepartment(String department){
        this.department=department;

    }

    public void setYear(int year){
        this.year=year;


    }

    public void setEmail(String email){
        this.email=email;

    }

    @Override
    public String toString(){
         return id + " | " + name + " | " + department + " | " + year + " | " + email;
    }
}
