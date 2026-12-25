public class Car extends Vehicle {
    public int noOfSeat;
    public int noOfDoors;

    Car(int id,String name,int noOfSeat,int doors){
        super(id,name,4);
        this.noOfSeat=noOfSeat;
        this.noOfDoors=doors;
    }

    void numberOfSeats(){
        System.out.printf("This Car has %d Seats",noOfSeat);
    }

    void numberOfDoors(){
        System.out.printf("This Car Has %d Doors",noOfDoors);
    }

    void showAll(){
        System.out.printf("Name of this Vehicle is BMW %s \n This vehicle has %d seats \n This vehicle has %d Doors \n This vehicle has %d wheels \n Id of this vehicle is %d \n\n",name,noOfSeat,noOfDoors,noOfWheels,id);
    }
}
