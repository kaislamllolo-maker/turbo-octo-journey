class AAA{
    int empno;
    String name;
    float salary;
    AAA(){System.out.println("*******");
        empno = 666;
        name = "Lebron James";
        salary = 666.666f;
    }
    void display(){
        System.out.println("Empno: "+empno);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
    }
}
class BBB{
    public static void main(String[] args){
        AAA emp1 = new AAA();
        emp1.display();
        AAA emp2 = new AAA();
        emp2.display();
        AAA emp3 = new AAA();
        emp3.display();
        
    }
}