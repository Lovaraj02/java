class Mother{
    void color(){
        System.out.println("brown");
    }
    void blood_group(){
        System.out.println("B+ve");
    }
}

class Son extends Mother{
    void colour(){System.out.println("iam also brown color");};

}

public class Inheritance {
    public static void main(String[] args) {
        System.out.println("hello this is basic main class");
        Son s = new Son();
        s.color();
        s.blood_group();
        s.colour();
        
    }
}
