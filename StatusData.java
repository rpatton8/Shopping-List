package ryan.android.shopping;

import android.content.Context;
import java.util.HashMap;

class StatusData {

    private Context context;
    private HashMap<String, Status> statusMap;

    StatusData (Context context) {
        setContext(context);
        setStatusMap(new HashMap<>());
    }

    private StatusData getThis() {
        return this;
    }

    private Context getContext() {
        return getThis().context;
    }

    private void setContext(Context context) {
        getThis().context = context;
    }

    HashMap<String, Status> getStatusMap() {
        return getThis().statusMap;
    }
    
    private void setStatusMap(HashMap<String, Status> statusMap) {
        getThis().statusMap = statusMap;
    }

    void readStatus(String itemName, String status, String checked) {
        if (getStatusMap().containsKey(itemName)) {
            Status thisStatus = getStatusMap().get(itemName);
            if (getContext().getString(R.string.instock).equals(status)) {
                thisStatus.setAsInStock();
            } else if (getContext().getString(R.string.needed).equals(status)) {
                thisStatus.setAsNeeded();
            } else if (getContext().getString(R.string.paused).equals(status)) {
                thisStatus.setAsPaused();
            }
            if (getContext().getString(R.string.checked).equals(checked)) {
                thisStatus.setAsChecked();
            } else if (getContext().getString(R.string.unchecked).equals(checked)) {
                thisStatus.setAsUnchecked();
            }
        } else {
            Status newStatus = new Status(itemName, status, checked, context);
            getStatusMap().put(itemName, newStatus);
        }
    }
}