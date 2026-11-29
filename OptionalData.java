package ryan.android.shopping;

import android.content.Context;
import java.util.HashMap;

class OptionalData {

    private Context context;
    HashMap<String, OptionalData> optionalDataMap;

    OptionalData(Context context) {
        setContext(context);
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

    public HashMap<String, OptionalData> getOptionalDataMap() {
        return getThis().optionalDataMap;
    }

    public void setOptionalDataMap(HashMap<String, OptionalData> optionalDataMap) {
        getThis().optionalDataMap = optionalDataMap;
    }

    void readOptionalData(String itemName, String quantity, String price, String location, String note)  {

        //get item with itemName and store function variables in the item objevt


    }

}
