package ng.OurChemo.data.models;

import ng.OurChemo.data.repositories.UserRepository;

public class User {
    private String password;
    private String userName;
    private String fullName;
    private int id;

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName.toLowerCase();
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {this.id = id;}

}
