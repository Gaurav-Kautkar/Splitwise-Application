class student
{
    private int sid;
    private String sname;
    private float GPA;

}

void setdata(int sid,String sname,float GPA)
{
    sid=sid;
    sname=sname;
    GPA=GPA;
}

void display()
{
    System.out.println(sid);
    System.out.println(sname);
    System.out.println(GPA);
}


class demo
{
    public static void main(String args[])
    {
        student s=new student();
        s.setdata(1,"krushna",9.15);
        s.display();
    }
}