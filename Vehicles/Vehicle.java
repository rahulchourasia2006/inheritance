public class Vehicle{
    public int id;
    public String name;
    public int noOfWheels;

    Vehicle(){
        System.out.println("Welcome to BMW Automobiles");
    }
    //function overloading
    Vehicle(int id, String name, int wheels){
        this.id=id;
        this.name=name;
        this.noOfWheels=wheels;
    }

    void show_id(){
        System.out.println("Id of this vehicle is "+ id + "\n");
    }

    void show_name(){
        System.out.println("Name of this vehicle is BMW "+ name + "\n");
    }

    void show_Wheels(){
        System.out.printf("This vehicle has %d wheels ",noOfWheels + "\n");
    }

    void showAll(){
        System.out.printf("Name of this Vehicle is BMW %s \n This vehicle has %d wheels \n Id of this vehicle is %d \n\n",name,noOfWheels,id);
    }


}