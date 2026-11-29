package ryan.android.shopping;

public class Optional {

    private String quantity;
    private String price;
    private String location;
    private String note;

    Optional(String quantity, String price, String location, String note) {
        getThis().quantity = quantity;
        getThis().price = price;
        getThis().location = location;
        getThis().note = note;
    }

    private Optional getThis() {
        return this;
    }


}
