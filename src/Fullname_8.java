public class Fullname_8 {
    private String firstname;
    private String lastname;

    public void setFirstname(String f) { this.firstname = f; }
    public String getFirstname() { return firstname; }
    public void setLastname(String l) { this.lastname = l; }
    public String getLastname() { return lastname; }

    public void display() {
        System.out.print(firstname + " " + lastname);
    }
}