package SpringLifecycle;

public class Mango {
    private double price;

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public  Mango(){
        super();
    }

    @Override
    public String toString() {
        return "Mango{" +
                "price=" + price +
                '}';
    }

    public void hey(){
        System.out.println("Inside init method: hey how are you?");
    }
//    public void init() {
//        System.out.println("Init method called");
//    }

    public void destroy(){
        System.out.println("Inside destroy method");
    }

    public void bye(){
        System.out.println("Inside destory method: bye bye i am going to die");
    }
}
