package springStereotype;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("ob")
@Scope("prototype")
public class student {
    @Value("Sonu")
    private String studentName;

    @Value("Pune")
    private String city;

    @Value("#{temp}")
    private List<String> address;
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<String> getAddress() {
        return address;
    }

    public void setAddress(List<String> address) {
        this.address = address;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return "Student1{" +
                "studentName='" + studentName + '\'' +
                ", city='" + city + '\'' +
                '}';
    }




}
