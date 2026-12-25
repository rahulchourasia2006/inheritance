public class Bike extends Vehicle{

    public String handleBarStyle;

    Bike(int id,String name,String handle){
        super(id,name,2);
        this.handleBarStyle=handle;

    }

    void show_handle(){
        System.out.printf("Handle type is %d \n",handleBarStyle);
    }
    //function override
    void showAll(){
        System.out.printf("Name of this Vehicle is BMW %s \n Handle Type is %s \n This Bike has %d wheels \n Id of this vehicle is %d \n\n",name,handleBarStyle,noOfWheels,id);
    }

}
