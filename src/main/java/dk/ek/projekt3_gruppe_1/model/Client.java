package dk.ek.projekt3_gruppe_1.model;

public class Client {
    private int clientId;
    private String mail;
    private String firstName;
    private String lastName;
    private String address;
    private String phoneNo;
    private String cprNo;

    public Client() {}

    public Client(String mail, String firstName, String lastName, String address, String phoneNo, String cprNo) {
        this.mail = mail;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.phoneNo = phoneNo;
        this.cprNo = cprNo;
    }

    public Client(int clientId, String mail, String firstName, String lastName, String address, String phoneNo, String cprNo) {
        this.clientId = clientId;
        this.mail = mail;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.phoneNo = phoneNo;
        this.cprNo = cprNo;
    }

    // Getters
    public int getClientId() {
        return clientId;
    }

    public String getMail() {
        return mail;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public String getCprNo() {
        return cprNo;
    }


    // Setters
    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public void setCprNo(String cprNo) {
        this.cprNo = cprNo;
    }
}
