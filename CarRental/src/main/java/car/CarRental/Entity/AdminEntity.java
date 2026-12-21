package car.CarRental.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "admin_table")
public class AdminEntity {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int Serialno;
    private String adminid;
    private String role;
    private String password;

    public AdminEntity() {
    }

    public AdminEntity(String adminid, String role, String password) {
        this.adminid = adminid;
        this.role = role;
        this.password = password;
    }

    public AdminEntity(int serialno, String adminid, String role, String password) {
        Serialno = serialno;
        this.adminid = adminid;
        this.role = role;
        this.password = password;
    }

    public int getSerialno() {
        return Serialno;
    }

    public void setSerialno(int serialno) {
        Serialno = serialno;
    }

    public String getAdminid() {
        return adminid;
    }

    public void setAdminid(String adminid) {
        this.adminid = adminid;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
