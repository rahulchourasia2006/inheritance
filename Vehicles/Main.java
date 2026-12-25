public class Main {
    public static void main(String args[]){
        Vehicle ob=new Vehicle();
        ob.id=1;
        ob.name="M4";
        ob.noOfWheels=4;
        ob.show_name();

        Bike ob1=new Bike(2,"B4 Mountain bike","Velvet red");
        ob1.showAll();

        Car ob2=new Car(3,"M4 Limited Edition",7,5);
        ob2.showAll();
    }

    
    

}
