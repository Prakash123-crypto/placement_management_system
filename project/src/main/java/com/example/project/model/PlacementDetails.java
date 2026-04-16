package com.example.project.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="placementdetails")
public class PlacementDetails 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "stud_name")
    private String stud_name;
    @Column(name = "reg_no")
    private String reg_no;
    @Column(name = "mailid")
    private String mailid;
    @Column(name = "mobilenumber")
    private long mobilenumber;
    @Column(name = "companyname")
    private String companyname;
    @Column(name = "ctc")
    private double ctc;

    public PlacementDetails()
    {}

    public PlacementDetails(int id, String stud_name, String reg_no, String mailid, long mobilenumber,
            String companyname, double ctc) {
        this.id = id;
        this.stud_name = stud_name;
        this.reg_no = reg_no;
        this.mailid = mailid;
        this.mobilenumber = mobilenumber;
        this.companyname = companyname;
        this.ctc = ctc;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getStud_name() {
        return stud_name;
    }
    public void setStud_name(String stud_name) {
        this.stud_name = stud_name;
    }
    public String getReg_no() {
        return reg_no;
    }
    public void setReg_no(String reg_no) {
        this.reg_no = reg_no;
    }
    public String getMailid() {
        return mailid;
    }
    public void setMailid(String mailid) {
        this.mailid = mailid;
    }
    public long getMobilenumber() {
        return mobilenumber;
    }
    public void setMobilenumber(long mobilenumber) {
        this.mobilenumber = mobilenumber;
    }
    public String getCompanyname() {
        return companyname;
    }
    public void setCompanyname(String companyname) {
        this.companyname = companyname;
    }
    public double getCtc() {
        return ctc;
    }
    public void setCtc(double ctc) {
        this.ctc = ctc;
    }

    @Override
    public String toString() {
        return "PlacementDetails [id=" + id + ", stud_name=" + stud_name + ", reg_no=" + reg_no + ", mailid=" + mailid
                + ", mobilenumber=" + mobilenumber + ", companyname=" + companyname + ", ctc=" + ctc + "]";
    }
}
