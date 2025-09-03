public class Customer {
    // private for Encapsulation
    private String id; //customer id
    private String name;//customer name

    // Constructor
    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }
    // public for methods

    //  Id Getters
    public String getId() {
        return id;
    }

    //Name Getters
    public String getName() {
        return name;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }
}
