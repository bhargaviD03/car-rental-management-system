package car.CarRental.Entity;

import jakarta.persistence.*;

@Entity
public class CarrentalEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int carrentalid;
    private String carname;
    private double carrentalprice;
    private String distance;
    private String location;
    private String seatsize;
    private String consumername;
    private long phoneno;
    private String personalid;

    public CarrentalEntity() {
    }

    public CarrentalEntity(String carname, double carrentalprice, String distance, String location, String seatsize, String consumername, long phoneno, String personalid) {
        this.carname = carname;
        this.carrentalprice = carrentalprice;
        this.distance = distance;
        this.location = location;
        this.seatsize = seatsize;
        this.consumername = consumername;
        this.phoneno = phoneno;
        this.personalid = personalid;
    }

    public CarrentalEntity(int carrentalid, String carname, double carrentalprice, String distance, String location, String seatsize, String consumername, long phoneno, String personalid) {
        this.carrentalid = carrentalid;
        this.carname = carname;
        this.carrentalprice = carrentalprice;
        this.distance = distance;
        this.location = location;
        this.seatsize = seatsize;
        this.consumername = consumername;
        this.phoneno = phoneno;
        this.personalid = personalid;
    }

    public int getCarrentalid() {
        return carrentalid;
    }

    public void setCarrentalid(int carrentalid) {
        this.carrentalid = carrentalid;
    }

    public String getCarname() {
        return carname;
    }

    public void setCarname(String carname) {
        this.carname = carname;
    }

    public double getCarrentalprice() {
        return carrentalprice;
    }

    public void setCarrentalprice(double carrentalprice) {
        this.carrentalprice = carrentalprice;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSeatsize() {
        return seatsize;
    }

    public void setSeatsize(String seatsize) {
        this.seatsize = seatsize;
    }

    public String getConsumername() {
        return consumername;
    }

    public void setConsumername(String consumername) {
        this.consumername = consumername;
    }

    public long getPhoneno() {
        return phoneno;
    }

    public void setPhoneno(long phoneno) {
        this.phoneno = phoneno;
    }

    public String getPersonalid() {
        return personalid;
    }

    public void setPersonalid(String personalid) {
        this.personalid = personalid;
    }
}
