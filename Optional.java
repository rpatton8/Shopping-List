package ryan.android.shopping;

public class Optional {

    private String itemName;
    private String quantity;
    private String price;
    private String location;
    private String note;

    Optional(String itemName, String quantity, String price, String location, String note) {
        setItemName(itemName);
        setQuantity(quantity);
        setPrice(price);
        setLocation(location);
        setNote(note);
    }

    private Optional getThis() {
        return this;
    }

    public String getItemName() {
        return getThis().itemName;
    }

    public void setItemName(String itemName) {
        getThis().itemName = itemName;
    }

    public String getQuantity() {
        return getThis().quantity;
    }

    public void setQuantity(String quantity) {
        getThis().quantity = quantity;
    }

    public String getPrice() {
        return getThis().price;
    }

    public void setPrice(String price) {
        getThis().price = price;
    }

    public String getLocation() {
        return getThis().location;
    }

    public void setLocation(String location) {
        getThis().location = location;
    }

    public String getNote() {
        return getThis().note;
    }

    public void setNote(String note) {
        getThis().note = note;
    }
}