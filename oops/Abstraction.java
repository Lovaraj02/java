public class Abstraction {
    public static void main(String[] args){
        Car c = new Tesla();
        c.start();
        c.stop();
    }
}

abstract class Car{
    abstract void start();
    void stop(){
        System.out.println("car stopped");
    }
}

class Tesla extends Car{
    @Override
    void start(){
        System.out.println("Tesla starts automatically");
    }
}