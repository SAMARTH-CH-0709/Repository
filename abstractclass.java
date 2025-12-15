//develop a java program to create a abstract class vehicle with abstract methods calculate the  speed and velocit. create sub classes car and bike that extends vehicle claass and impliment respctive methids to calculate the speed and velocity of each vehicle.
abstract class vehicle{
    abstract double speed();
    abstract double velocity();
}
class car extends vehicle{
    private double d,t,ds;
    
    car(double d,double t,double ds){
        this.d=d;
        this.t=t;
        this.ds=ds;
    }

    double speed(){
        return d/t;
    }
    double velocity(){
        return ds/t;
    }
}
class bike extends vehicle{
    private  double d,ds,t;
    bike(double d,double t,double ds){
        this.d=d;
        this.t=t;
        this.ds=ds;
    }
    double speed(){
        return d/t;
    }
    double velocity(){
        return  ds/t;
    }
}
public class demo{
    public static  void main(String[] args){
        vehicle  car=new car(10,20,30);
        vehicle bike=new bike(30,40,50);
        System.out.println("car  speed:"+car.speed());
        System.out.println("car  velocity:"+car.velocity());
        System.out.println("bike  speed:"+bike.speed());
        System.out.println("car  velocity:"+bike.velocity());
    }
}
