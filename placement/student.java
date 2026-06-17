class student{
    String name;
    float cgpa;
    int rollnumber;
    String gender;

    public student(String name,float cgpa,int  rollnumber,String gender){
        this.name=name;
        this.cgpa=cgpa;
        this.rollnumber=rollnumber;
        this.gender=gender;
    }
    public void marks(){
        System.out.println(cgpa+ "marks");
    }




}