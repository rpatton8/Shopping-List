package ryan.android.shopping;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

class ReorderStoresRVA extends RecyclerView.Adapter<ReorderStoresRVA.ReorderStoresRVH> {

    private View view;
    private Shopping shopping;
    private ItemData itemData;
    private StoreData storeData;
    private DBStoreHelper dbStoreHelper;
    private RecyclerView recyclerView;

    ReorderStoresRVA(View view, Shopping shopping, RecyclerView recyclerView, ItemData itemData, StoreData storeData, DBStoreHelper dbStore) {
        setView(view);
        setShopping(shopping);
        setItemData(itemData) ;
        setStoreData(storeData);
        setDbStoreHelper(dbStore);
        setRecyclerView(recyclerView);
    }

    private ReorderStoresRVA getThis() {
        return this;
    }

    private View getView() {
        return getThis().view;
    }

    private void setView(View view) {
        getThis().view = view;
    }

    private Shopping getShopping() {
        return getThis().shopping;
    }

    private void setShopping(Shopping shopping) {
        getThis().shopping = shopping;
    }

    private ItemData getItemData() {
        return getThis().itemData;
    }

    private void setItemData(ItemData itemData) {
        getThis().itemData = itemData;
    }

    private StoreData getStoreData() {
        return getThis().storeData;
    }

    private void setStoreData(StoreData storeData) {
        getThis().storeData = storeData;
    }

    private DBStoreHelper getDbStoreHelper() {
        return getThis().dbStoreHelper;
    }

    private void setDbStoreHelper(DBStoreHelper dbStoreHelper) {
        getThis().dbStoreHelper = dbStoreHelper;
    }

    private RecyclerView getRecyclerView() {
        return getThis().recyclerView;
    }

    private void setRecyclerView(RecyclerView recyclerView) {
        getThis().recyclerView = recyclerView;
    }

    public int getItemViewType(int position) {
        return R.layout.reorder_stores_rv;
    }

    public ReorderStoresRVH onCreateViewHolder(ViewGroup parent, int viewType) {
        setView(LayoutInflater.from(parent.getContext()).inflate(viewType, parent, false));
        return new ReorderStoresRVH(getView(), getShopping(), getRecyclerView(), getItemData(), getStoreData(), getDbStoreHelper());
    }

    public void onBindViewHolder(ReorderStoresRVH holder, int position) {
        ArrayList<String> storeList = getStoreData().getStoreList();
        if (position >= 0 && position < storeList.size()) {
            holder.getStoreName().setText(storeList.get(position));
        }
    }

    public int getItemCount() {
        return getStoreData().getStoreList().size();
    }

    static class ReorderStoresRVH extends RecyclerView.ViewHolder implements View.OnClickListener {

        private Shopping shopping;
        private ItemData itemData;
        private StoreData storeData;
        private DBStoreHelper dbStoreHelper;
        private RecyclerView recyclerView;

        private TextView storeName;
        private ImageView triangleDown;
        private ImageView triangleUp;
        private TextView dragAndDropEmoji;
        private EditText withNumbersEditText;
        private ImageView withNumbersRefreshButton;

        ReorderStoresRVH(View itemView, Shopping shopping, RecyclerView recyclerView,
                         ItemData itemData, StoreData storeData, DBStoreHelper dbStore) {

            super(itemView);
            setShopping(shopping);
            setItemData(itemData);
            setStoreData(storeData);
            setDbStoreHelper(dbStore);
            setRecyclerView(recyclerView);

            setStoreName(itemView.findViewById(R.id.storeName));
            setTriangleDown(itemView.findViewById(R.id.triangleDown));
            setTriangleUp(itemView.findViewById(R.id.triangleUp));
            setDragAndDropEmoji(itemView.findViewById(R.id.dragAndDropEmoji));
            setWithNumbersEditText(itemView.findViewById(R.id.withNumbersEditText));
            setWithNumbersRefreshButton(itemView.findViewById(R.id.withNumbersRefreshButton));

            getTriangleDown().setOnClickListener(getThis());
            getTriangleUp().setOnClickListener(getThis());
            getDragAndDropEmoji().setOnClickListener(getThis());
            getWithNumbersEditText().setOnClickListener(getThis());
            getWithNumbersRefreshButton().setOnClickListener(getThis());

            if (getShopping().getReorderStoreMethod().equals(Shopping.UP_AND_DOWN_ARROWS)) {

                getTriangleDown().setVisibility(View.VISIBLE);
                getTriangleUp().setVisibility(View.VISIBLE);
                getDragAndDropEmoji().setVisibility(View.GONE);
                getWithNumbersEditText().setVisibility(View.GONE);
                getWithNumbersRefreshButton().setVisibility(View.GONE);

            } else if (getShopping().getReorderStoreMethod().equals(Shopping.DRAG_AND_DROP)) {

                getTriangleDown().setVisibility(View.GONE);
                getTriangleUp().setVisibility(View.GONE);
                getDragAndDropEmoji().setVisibility(View.VISIBLE);
                getWithNumbersEditText().setVisibility(View.GONE);
                getWithNumbersRefreshButton().setVisibility(View.GONE);

            } else if (getShopping().getReorderStoreMethod().equals(Shopping.WITH_NUMBERS)) {

                getTriangleDown().setVisibility(View.GONE);
                getTriangleUp().setVisibility(View.GONE);
                getDragAndDropEmoji().setVisibility(View.GONE);
                getWithNumbersEditText().setVisibility(View.VISIBLE);
                getWithNumbersRefreshButton().setVisibility(View.VISIBLE);

            }
        }

        private ReorderStoresRVH getThis() {
            return this;
        }

        private Shopping getShopping() {
            return getThis().shopping;
        }

        private void setShopping(Shopping shopping) {
            getThis().shopping = shopping;
        }

        private ItemData getItemData() {
            return getThis().itemData;
        }

        private void setItemData(ItemData itemData) {
            getThis().itemData = itemData;
        }

        private StoreData getStoreData() {
            return getThis().storeData;
        }

        private void setStoreData(StoreData storeData) {
            getThis().storeData = storeData;
        }

        private DBStoreHelper getDbStoreHelper() {
            return getThis().dbStoreHelper;
        }

        private void setDbStoreHelper(DBStoreHelper dbStoreHelper) {
            getThis().dbStoreHelper = dbStoreHelper;
        }

        private RecyclerView getRecyclerView() {
            return getThis().recyclerView;
        }

        private void setRecyclerView(RecyclerView recyclerView) {
            getThis().recyclerView = recyclerView;
        }

        private TextView getStoreName() {
            return getThis().storeName;
        }

        private void setStoreName(TextView storeName) {
            getThis().storeName = storeName;
        }

        private ImageView getTriangleDown() {
            return getThis().triangleDown;
        }

        private void setTriangleDown(ImageView triangleDown) {
            getThis().triangleDown = triangleDown;
        }

        private ImageView getTriangleUp() {
            return getThis().triangleUp;
        }

        private void setTriangleUp(ImageView triangleUp) {
            getThis().triangleUp = triangleUp;
        }

        private TextView getDragAndDropEmoji() {
            return getThis().dragAndDropEmoji;
        }

        private void setDragAndDropEmoji(TextView dragAndDropEmoji) {
            getThis().dragAndDropEmoji = dragAndDropEmoji;
        }

        private EditText getWithNumbersEditText() {
            return getThis().withNumbersEditText;
        }

        private void setWithNumbersEditText(EditText withNumbersEditText) {
            getThis().withNumbersEditText = withNumbersEditText;
        }

        private ImageView getWithNumbersRefreshButton() {
            return getThis().withNumbersRefreshButton;
        }

        private void setWithNumbersRefreshButton(ImageView withNumbersRefreshButton) {
            getThis().withNumbersRefreshButton = withNumbersRefreshButton;
        }

        private boolean storeContains(int storePosition, int itemPosition) {
            int index = 0;
            for (int i = 0; i < getStoreData().getStoreList().size(); i++) {
                String store = getStoreData().getStoreList().get(i);
                int numItemsInStore;
                if (getItemData().getStoreMap().get(store) == null) {
                    numItemsInStore = 0;
                } else {
                    numItemsInStore = getItemData().getStoreMap().get(store).getStoreItemsList().size();
                }
                index += numItemsInStore + 1;
                if (itemPosition == index) return false;
                if (index > itemPosition) {
                    return storePosition == i;
                }
            }
            return false;
        }

        public void onClick(View v) {
            int id = v.getId();
            int position = getBindingAdapterPosition();

            if (getShopping().getReorderStoreMethod().equals(Shopping.UP_AND_DOWN_ARROWS)) {

                System.out.println("UP_AND_DOWN_ARROWS reordering");

                if (id == getTriangleDown().getId()) {
                    if (position == getStoreData().getStoreList().size() - 1) {
                        // Down arrow on last store
                        return;
                    }
                    getDbStoreHelper().swapOrder(position, position + 1);
                    getShopping().updateStoreData();

                    // Check if selected item is in one of the stores being moved and shift it
                    if (getShopping().getSelectedItemPositionInInventory() != 0) {

                        if (storeContains(position, getShopping().getSelectedItemPositionInInventory())) {

                            String store = getStoreData().getStoreList().get(position + 1);
                            int offset = getItemData().getStoreMap().get(store).getStoreItemsList().size();
                            getShopping().setSelectedItemPositionInInventory(getShopping().getSelectedItemPositionInInventory() + offset + 1);

                        } else if (storeContains(position + 1, getShopping().getSelectedItemPositionInInventory())) {

                            String store = getStoreData().getStoreList().get(position);
                            int offset = getItemData().getStoreMap().get(store).getStoreItemsList().size();
                            getShopping().setSelectedItemPositionInInventory(getShopping().getSelectedItemPositionInInventory() - offset + 1);

                        }
                    }
                    getShopping().setReorderStoresViewState(getRecyclerView().getLayoutManager().onSaveInstanceState());
                    getShopping().loadFragment(new ReorderStores());

                } else if (id == getTriangleUp().getId()) {
                    if (position == 0) {
                        // Up arrow on first item
                        return;
                    }
                    getDbStoreHelper().swapOrder(position - 1, position);
                    getShopping().updateStoreData();

                    // Check if selected item is in one of the stores being moved and shift it
                    if (getShopping().getSelectedItemPositionInInventory() != 0) {

                        if (storeContains(position, getShopping().getSelectedItemPositionInInventory())) {

                            String store = getStoreData().getStoreList().get(position - 1);
                            int offset = getItemData().getStoreMap().get(store).getStoreItemsList().size();
                            getShopping().setSelectedItemPositionInInventory(getShopping().getSelectedItemPositionInInventory() - offset + 1);

                        } else if (storeContains(position - 1, getShopping().getSelectedItemPositionInInventory())) {

                            String store = getStoreData().getStoreList().get(position);
                            int offset = getItemData().getStoreMap().get(store).getStoreItemsList().size();
                            getShopping().setSelectedItemPositionInInventory(getShopping().getSelectedItemPositionInInventory() + offset + 1);
                        }
                    }
                    getShopping().setReorderStoresViewState(getRecyclerView().getLayoutManager().onSaveInstanceState());
                    getShopping().loadFragment(new ReorderStores());
                }

            } else if (getShopping().getReorderStoreMethod().equals(Shopping.DRAG_AND_DROP)) {

                System.out.println("DRAG_AND_DROP reordering");

            } else if (getShopping().getReorderStoreMethod().equals(Shopping.WITH_NUMBERS)) {

                System.out.println("WITH_NUMBERS reordering");

                if (id == getWithNumbersEditText().getId()) {

                } else if (id == getWithNumbersRefreshButton().getId()) {

                }

            }
        }
    }
}