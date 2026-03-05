package com.jpahibernate.example.hospital_management_feb2026.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jdk.jfr.Enabled;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity //it represents that this class is entity or model class which is directly creating the database table or schema
@Table(name="Doctor") //it will create a table inside database
//    @Data //it will automatically add getters and setters
//    @AllArgsConstructor //parameterized constructor
//    @NoArgsConstructor //default constructor


public class Doctor {

    @Id //it is a primary key of the table - it will be unique and it is not null
    @Column(name="id")
    private int id;

    @Column(name="doctor-name", nullable = false) //nullable=false-it cannot contain null values
    private String name;

    @Column(name="email", nullable = false, unique = true)
    private String email;

    @Column(name="specialisation", nullable = false)
    private String specialisation;

    @Column(name="dob", nullable = false)
    private String dob;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSpecialisation() {
        return specialisation;
    }

    public void setSpecialisation(String specialisation) {
        this.specialisation = specialisation;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }


}
