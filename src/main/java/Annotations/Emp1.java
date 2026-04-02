package Annotations;

import SpringAutowire.Address;
import org.springframework.beans.factory.annotation.Autowired;

public class Emp1 {
    @Autowired
    private Address address;

    public Address getAddress() {
        return address;
    }

    public void setAddress(SpringAutowire.Address address) {
        System.out.println("Inside constructor");
        this.address = address;
    }

    public Emp1() {
        super();
    }

    public Emp1(Address address) {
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


