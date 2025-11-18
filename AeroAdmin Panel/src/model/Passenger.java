package model;

public class Passenger {
    private int passengerId;
    private String name;
    private String gender;
    private int age;
    private String contact;
    private String email;

    public Passenger() {}

    public Passenger(int passengerId, String name, String gender, int age, String contact, String email) {
        this.passengerId = passengerId;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.contact = contact;
        this.email = email;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(int passengerId) {
        this.passengerId = passengerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "\n========= Passenger Details =========" +
               "\nPassenger ID : " + passengerId +
               "\nName         : " + name +
               "\nGender       : " + gender +
               "\nAge          : " + age +
               "\nContact No.  : " + contact +
               "\nEmail        : " + email +
               "\n====================================";
    }

}
