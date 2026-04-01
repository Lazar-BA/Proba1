package vujovic.net.Proba1.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="Name", nullable = false)
    private String firstName;

    @Column(name="Surname", nullable = false)
    private String lastName;

    @Column(name="Year", nullable = false)
    private int birthYear;

    @Column(name="Month", nullable = false)
    private int birthMonth;

    @Column(name="Day", nullable = false)
    private int birthDay;

    @Column(name="Phone_number", nullable = false)
    private String phoneNum;

    @Column(name="Personal_status", nullable = false)
    private String status;//Legal entity, Individual

    @Column(name="Home_address", nullable = false)
    private String address;//Country name, city/town name


}
