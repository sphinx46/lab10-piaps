public abstract class Employee {
    private final String socialSecurityNumber;
    private String name;
    private String email;

    protected Employee(String socialSecurityNumber, String name, String email) {
        this.socialSecurityNumber = socialSecurityNumber;
        updateContact(name, email);
    }

    public String getSocialSecurityNumber() {
        return socialSecurityNumber;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void updateContact(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
