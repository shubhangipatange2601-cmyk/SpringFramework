package SpringAutowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Emp1 {

    @Autowired
    @Qualifier("temp3")
    private Address address;

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        System.out.println("Inside constructor");
        this.address = address;
    }

public Emp1(){
        super();
}

public Emp1(Address address){
        super();
        this.address = address;
    System.out.println("inside constructor");
}

    @Override
    public String toString() {
        return "Emp1{" +
                "address=" + address +
                '}';
    }


}

