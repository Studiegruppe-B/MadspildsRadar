import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Store {
    private String name;
    private String id;
    private String city;
    private String street;
    private int zip;
    private Map<String, Product> products;



    public Store(String name, String id, String city, String street, int zip){
        this.name = name;
        this.id = id;
        this.city = city;
        this.street = street;
        this.zip = zip;
    }

    public Store(String name, String id, String city, String street, int zip, List<Product> products){
        this(name,id,city,street,zip);
        for (Product p : products){
            this.addProduct(p);
        }
    }

    public void addProduct(Product product){
        this.products.put(product.getEAN(),product);
    }

    //Smider et product i Store Map for hvert product i List. Er træt, men kan pt ikke lige se hvorfor det er smart.

    public Product getProduct(String EAN){
        return products.get(EAN);
    }

    public List<Product> getProducts(){
        return new ArrayList<>(this.products.values());
    }

    public boolean hasProduct(String EAN){
        return this.products.containsKey(EAN);
    }

    public String getAdresse(){
        return this.city + "," + this.street;
    }

    public String getName(){
        return this.name;
    }

    public String getId(){
        return this.id;
    }

    public String getCity(){
        return this.city;
    }

    public String getStreet(){
        return this.street;
    }

    public int getZip(){
        return this.zip;
    }









}
