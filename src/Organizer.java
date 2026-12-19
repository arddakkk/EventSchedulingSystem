
public class Organizer {
    private String name;
    private String organization;
    private String phone;

    public Organizer(String name, String organization, String phone) {
        this.name = name;
        this.organization = organization;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void displayInfo() {
        System.out.println("Organizer: " + name);
        System.out.println("Organization: " + organization);
        System.out.println("Phone: " + phone);
    }
}
