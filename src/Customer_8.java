public class Customer_8 {
    private int id;
    private Fullname_8 name;
    private String tel;

    public void setId(int id) { this.id = id; }
    public int getId() { return id; }
    public void setName(Fullname_8 name) { this.name = name; }
    public Fullname_8 getName() { return name; }
    public void setTel(String t) { this.tel = t; }
    public String getTel() { return tel; }

    public void display() {
        System.out.print(id + " ");
        name.display();
        System.out.println(" " + tel);
    }
}