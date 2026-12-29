package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

//@Data
//@AllArgsConstructor
//@ToString

public class CustomerModel {
    private String CustID;
    private String CustTitle;
    private String CustName;
    private Date DOB;
    private double salary;
    private String CustAddress;
    private String City;
    private String Province;
    private int PostalCode;

    public CustomerModel(String CustID, String CustTitle, String CustName, Date DOB, double salary, String CustAddress, String City, String Province, int PostalCode) {
        this.CustID = CustID;
        this.CustTitle = CustTitle;
        this.CustName = CustName;
        this.DOB = DOB;
        this.salary = salary;
        this.CustAddress = CustAddress;
        this.City = City;
        this.Province = Province;
        this.PostalCode = PostalCode;
    }

    public void setCustID(String CustID){
        this.CustID = CustID;
    }

    public String getCustID(){
        return CustID;
    }

    public void setCustTitle(String CustTitle){
        this.CustTitle = CustTitle;
    }

    public String getCustTitle(){
        return CustTitle;
    }

    public void setCustName(String CustName){
        this.CustName = CustName;
    }

    public String getCustName(){
        return CustName;
    }

    public void setDOB(Date DOB){
        this.DOB = DOB;
    }

    public Date getDOB(){
        return DOB;
    }

    public void setCustSalary(double salary){
        this.salary = salary;
    }

    public double getSalary(){
        return salary;
    }

    public void setCustAddress(String CustAddress){
        this.CustAddress = CustAddress;
    }

    public String getCustAddress(){
        return CustAddress;
    }

    public void setCity(String City){
        this.City = City;
    }

    public String getCity(){
        return City ;
    }

    public void setProvince(String Province){
        this.Province = Province;
    }

    public String getProvince(){
        return Province;
    }

    public void setPostalCode(int PostalCode){
        this.PostalCode = PostalCode;
    }

    public int getPostalCode(){
        return PostalCode;
    }
}
