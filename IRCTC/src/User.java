public class User {
    private String userName;
    private String password;
    private String fullName;
    private String phone;

    public User(String userName, String password, String fullName, String phone) {
        this.userName = userName;
        this.password = password;
        this.fullName = fullName;

        this.phone = phone;
    }


    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }


    public String getPhone() {
        return phone;
    }

    public void setUserName(String userName) {
        userName = userName;
    }

    public void setPassword(String password) {
        password = password;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }



    public void setPhone(String phone) {
        this.phone = phone;
    }


    @Override
    public String toString() {
        return fullName + " ("+userName+")";
    }
}
