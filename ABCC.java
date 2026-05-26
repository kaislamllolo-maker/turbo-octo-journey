class ABCC{
    int number = 10;
    void increment(){number= number+1;}
    public static void main(String[]args){ABCC obj1 = new ABCC();
        ABCC obj2 = new ABCC();
        ABCC obj3 = new ABCC();
        System.out.println("Object 1: "+obj1.number);
        System.out.println("Object 2: "+obj2.number);
        System.out.println("Object 3: "+obj3.number);
        obj1.increment();
        System.out.println("After incrementing Object 1:");
        System.out.println("Object 1: "+obj1.number);
        System.out.println("Object 2: "+obj2.number);
        System.out.println("Object 3: "+obj3.number);
    }
}