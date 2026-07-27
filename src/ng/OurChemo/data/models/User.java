package ng.OurChemo.data.models;

import ng.OurChemo.data.repositories.UserRepository;

public class User {
    private String password;
    private String userName;
    private String fullName;
    private int id;
    private boolean isLogegdIn;

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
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

    public void setIsLogegdIn(boolean isLogegdIn) {
        this.isLogegdIn = isLogegdIn;
    }

    public boolean isLogegdIn() {
        return isLogegdIn;
    }

}
