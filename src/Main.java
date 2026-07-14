import com.crimsonlogic.customer.Customer;
import com.crimsonlogic.driver.Driver;
import com.crimsonlogic.payment.Card;
import com.crimsonlogic.payment.UPI;
import com.crimsonlogic.vehicles.Bike;
import com.crimsonlogic.vehicles.Cab;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("OLA1111","SUJAL","2825720572","SUJAL@CRIMSONLOGIC.COM");
        Driver driver=new Driver("captain1234","rockstar","23435394324",true);
        Cab cab=new Cab("c101","KA29BS3232","DIESEL","SUV");
        Bike bike=new Bike("b101","AP23BF3333","PETROL");
        customer.book(driver,cab);
        String cabDetails=cab.displayVehicleDetails();
        System.out.println(cabDetails);
        System.out.println("total fare for travelling 200kms in cab is :"+cab.calculate(200));
        UPI upi=new UPI();
        customer.amount(upi);
        cab.endRide();
// ===========================================================================================
        customer.book(driver,bike);
        String bikeDetails=bike.displayVehicleDetails();
        System.out.println(bikeDetails);
        System.out.println("total fare for travelling 100kms in bike is: "+bike.calculate(100));
        Card card =new Card();
        customer.amount(card);
        bike.endRide();
    }
}