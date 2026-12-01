package ryan.android.shopping;

import android.content.Context;
import java.util.HashMap;

class OptionalData {

    private Context context;
    private HashMap<String, Optional> optionalMap;

    OptionalData(Context context) {
        setContext(context);
        setOptionalMap(new HashMap<>());
    }

    private OptionalData getThis() {
        return this;
    }

    private Context getContext() {
        return getThis().context;
    }

    private void setContext(Context context) {
        getThis().context = context;
    }

    public HashMap<String, Optional> getOptionalMap() {
        return getThis().optionalMap;
    }

    public void setOptionalMap(HashMap<String, Optional> optionalMap) {
        getThis().optionalMap = optionalMap;
    }

    void readOptionalData(String itemName, String quantity, String price, String location, String note)  {
        Optional optional = new Optional(itemName, quantity, price, location, note);
        getOptionalMap().put(itemName, optional);
    }

}