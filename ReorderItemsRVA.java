package ryan.android.shopping;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

class ReorderItemsRVA extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private View view;
    private Context context;
    private Shopping shopping;
    private ItemData itemData;
    private CategoryData categoryData;
    private StoreData storeData;
    private DBItemHelper dbItemHelper;
    private RecyclerView recyclerView;

    private String reorderBy;
    static final String REORDER_BY_CATEGORY = ShoppingApp.getStringRes(R.string.cvReorderByCategory);
    static final String REORDER_BY_STORE = ShoppingApp.getStringRes(R.string.cvReorderByStore);

    private String category;
    private String store;

    ReorderItemsRVA(View view, Shopping shopping, Context context, RecyclerView recyclerView,
                    ItemData itemData, CategoryData categoryData, StoreData storeData, DBItemHelper dbItemHelper) {

        setView(view);
        setContext(context);
        setShopping(shopping);
        setItemData(itemData);
        setCategoryData(categoryData);
        setStoreData(storeData) ;
        setDbItemHelper(dbItemHelper);
        setRecyclerView(recyclerView);
        setCategory(getShopping().getReorderItemsCategory());
        setStore(getShopping().getReorderItemsStore());
        setReorderBy(REORDER_BY_CATEGORY);
    }

    private ReorderItemsRVA getThis() {
        return this;
    }

    private View getView() {
        return getThis().view;
    }

    private void setView(View view) {
        getThis().view = view;
    }

    private Context getContext() {
        return getThis().context;
    }

    private void setContext(Context context) {
        getThis().context = context;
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

    private CategoryData getCategoryData() {
        return getThis().categoryData;
    }

    private void setCategoryData(CategoryData categoryData) {
        getThis().categoryData = categoryData;
    }

    private StoreData getStoreData() {
        return getThis().storeData;
    }

    private void setStoreData(StoreData storeData) {
        getThis().storeData = storeData;
    }

    private DBItemHelper getDbItemHelper() {
        return getThis().dbItemHelper;
    }

    private void setDbItemHelper(DBItemHelper dbItemHelper) {
        getThis().dbItemHelper = dbItemHelper;
    }

    private RecyclerView getRecyclerView() {
        return getThis().recyclerView;
    }

    private void setRecyclerView(RecyclerView recyclerView) {
        getThis().recyclerView = recyclerView;
    }

    private String getReorderBy() {
        return getThis().reorderBy;
    }

    void setReorderBy(String reorderBy) {
        getThis().reorderBy = reorderBy;
    }

    private String getCategory() {
        return getThis().category;
    }

    private void setCategory(String category) {
        getThis().category = category;
    }

    private String getStore() {
        return getThis().store;
    }

    private void setStore(String store) {
        getThis().store = store;
    }

    public int getItemViewType(int position) {
        if (position == 0) return R.layout.reorder_items_header_rv;
        else return R.layout.reorder_items_rv;
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        setView(LayoutInflater.from(parent.getContext()).inflate(viewType, parent, false));
        if (viewType == R.layout.reorder_items_header_rv) {
            return new ReorderItemsHeaderRVH(getView(), getShopping(), getThis(), getItemData(), getCategoryData(), getStoreData());
        } else if (viewType == R.layout.reorder_items_rv) {
            return new ReorderItemsRVH(getView(), getShopping(), getThis(), getRecyclerView(), getItemData(), getCategoryData(), getStoreData());
        } else return new RecyclerView.ViewHolder(getView()) {};
    }

    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ReorderItemsHeaderRVH) {
            ReorderItemsHeaderRVH itemHolder = (ReorderItemsHeaderRVH) holder;
            // to do

        } else if (holder instanceof ReorderItemsRVH) {
            ReorderItemsRVH itemHolder = (ReorderItemsRVH) holder;
            int itemIndex = position - 1;

            if (getReorderBy().equals(REORDER_BY_CATEGORY)) {

                if (!getCategory().equals(getContext().getString(R.string.emptyString))) {
                    if (getItemData().getCategoryMap().get(getCategory()) != null) {
                        ArrayList<Item> categoryList = getItemData().getCategoryMap().get(getCategory()).getCategoryItemsList();
                        if (itemIndex >= 0 && itemIndex < categoryList.size()) {
                            itemHolder.getItemName().setText(categoryList.get(itemIndex).getItemName());
                        }
                    }
                }

            } else if (getReorderBy().equals(REORDER_BY_STORE)) {

                if (!getStore().equals(getContext().getString(R.string.emptyString))) {
                    if (getItemData().getStoreMap().get(getStore()) != null) {
                        ArrayList<Item> storeList = getItemData().getStoreMap().get(getStore()).getStoreItemsList();
                        if (itemIndex >= 0 && itemIndex < storeList.size()) {
                            itemHolder.getItemName().setText(storeList.get(itemIndex).getItemName());
                        }
                    }
                }
            }
        }
    }

    public int getItemCount() {
        if (getReorderBy().equals(REORDER_BY_CATEGORY)) {
            if (getCategory().equals(getContext().getString(R.string.emptyString)) || getItemData().getCategoryMap().get(getCategory()) == null) {
                return 1;
            }
            return getItemData().getCategoryMap().get(getCategory()).getCategoryItemsList().size() + 1;
        } else if (getReorderBy().equals(REORDER_BY_STORE)) {
            if (getStore().equals(getContext().getString(R.string.emptyString)) || getItemData().getStoreMap().get(getStore()) == null) {
                return 1;
            }
            return getItemData().getStoreMap().get(getStore()).getStoreItemsList().size() + 1;
        } else return 0;
    }

    void changeCategory(String category) {
        setCategory(category);
        getShopping().setReorderItemsCategory(category);
    }

    void changeStore(String store) {
        setStore(store);
        getShopping().setReorderItemsStore(store);
    }

    private List<Item> getCategoryList() {
        if (getItemData().getCategoryMap().get(getCategory()) == null) return new ArrayList<>();
        return getItemData().getCategoryMap().get(getCategory()).getCategoryItemsList();
    }

    private List<Item> getStoreList() {
        if (getItemData().getStoreMap().get(getStore()) == null) return new ArrayList<>();
        return getItemData().getStoreMap().get(getStore()).getStoreItemsList();
    }

    private void swapOrderByCategory(int order1, int order2) {
        getDbItemHelper().swapOrderByCategory(getCategory(), order1, order2);
    }

    private void swapOrderByStore(int order1, int order2) {
        getDbItemHelper().swapOrderByStore(getStore(), order1, order2);
    }

    //----------------------------------Reorder Items Header----------------------------------------

    static class ReorderItemsHeaderRVH extends RecyclerView.ViewHolder implements View.OnClickListener {

        private View view;
        private Context context;
        private Shopping shopping;
        private DBItemHelper dbItemHelper;
        private ItemData itemData;
        private CategoryData categoryData;
        private StoreData storeData;
        private ReorderItemsRVA rvAdapter;
        private LinearLayout categoryLayout;
        private RadioButton categoryRadioButton;
        private Spinner categorySpinner;
        private ArrayList<String> categorySpinnerData;
        private ArrayAdapter<String> categorySpinnerAdapter;
        private LinearLayout storeLayout;
        private RadioButton storeRadioButton;
        private Spinner storeSpinner;
        private ArrayList<String> storeSpinnerData;
        private ArrayAdapter<String> storeSpinnerAdapter;

        ReorderItemsHeaderRVH(View itemView, Shopping shopping, ReorderItemsRVA rvAdapter, ItemData itemData, CategoryData categoryData, StoreData storeData) {

            super(itemView);
            setView(itemView);
            setContext(itemView.getContext());
            setShopping(shopping);
            setRvAdapter(rvAdapter);
            setItemData(itemData);
            setCategoryData(categoryData);
            setStoreData(storeData);

            setCategoryLayout(getView().findViewById(R.id.categoryLayout));
            setCategoryRadioButton(getView().findViewById(R.id.categoryRadioButton));
            setCategorySpinner(getView().findViewById(R.id.categorySpinner));

            setStoreLayout(getView().findViewById(R.id.storeLayout));
            setStoreRadioButton(getView().findViewById(R.id.storeRadioButton));
            setStoreSpinner(getView().findViewById(R.id.storeSpinner));

            getCategoryRadioButton().setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    getRvAdapter().setReorderBy(ReorderItemsRVA.REORDER_BY_CATEGORY);
                    getCategoryLayout().setVisibility(View.VISIBLE);
                    getStoreLayout().setVisibility(View.GONE);
                    getRvAdapter().notifyDataSetChanged();
                }
            });

            getStoreRadioButton().setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    getRvAdapter().setReorderBy(ReorderItemsRVA.REORDER_BY_STORE);
                    getStoreLayout().setVisibility(View.VISIBLE);
                    getCategoryLayout().setVisibility(View.GONE);
                    getRvAdapter().notifyDataSetChanged();
                }
            });

            setCategorySpinnerData(getCategoryData().getCategoryListWithBlank());
            setCategorySpinner(getView().findViewById(R.id.categorySpinner));
            setCategorySpinnerAdapter(new ArrayAdapter<>(getContext(), R.layout.spinner_outer_item_centered, getCategorySpinnerData()));
            getCategorySpinnerAdapter().setDropDownViewResource(R.layout.spinner_inner_items_1);
            getCategorySpinner().setAdapter(getCategorySpinnerAdapter());
            int categorySpinnerPosition = getCategorySpinnerAdapter().getPosition(getShopping().getReorderItemsCategory());
            getCategorySpinner().setSelection(categorySpinnerPosition);

            setStoreSpinnerData(getStoreData().getStoreListWithBlank());
            setStoreSpinner(getView().findViewById(R.id.storeSpinner));
            setStoreSpinnerAdapter(new ArrayAdapter<>(getShopping(), R.layout.spinner_outer_item_centered, getStoreSpinnerData()));
            getStoreSpinnerAdapter().setDropDownViewResource(R.layout.spinner_inner_items_1);
            getStoreSpinner().setAdapter(getStoreSpinnerAdapter());
            int storeSpinnerPosition = getStoreSpinnerAdapter().getPosition(getShopping().getReorderItemsStore());
            getStoreSpinner().setSelection(storeSpinnerPosition);

            getCategorySpinner().setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

                public void onItemSelected(AdapterView adapter, View view, int i, long l) {
                    String selectedItem = adapter.getItemAtPosition(i).toString();
                    getRvAdapter().changeCategory(selectedItem);
                    getRvAdapter().notifyDataSetChanged();
                }

                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });

            getStoreSpinner().setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

                public void onItemSelected(AdapterView adapter, View view, int i, long l) {
                    String selectedItem = adapter.getItemAtPosition(i).toString();
                    getRvAdapter().changeStore(selectedItem);
                    getRvAdapter().notifyDataSetChanged();
                }

                public void onNothingSelected(AdapterView<?> adapterView) {}

            });
        }

        private ReorderItemsHeaderRVH getThis() {
            return this;
        }

        private View getView() {
            return getThis().view;
        }

        private void setView(View view) {
            getThis().view = view;
        }

        private Context getContext() {
            return getThis().context;
        }

        private void setContext(Context context) {
            getThis().context = context;
        }

        private Shopping getShopping() {
            return getThis().shopping;
        }

        private void setShopping(Shopping shopping) {
            getThis().shopping = shopping;
        }

        private ReorderItemsRVA getRvAdapter() {
            return getThis().rvAdapter;
        }

        private void setRvAdapter(ReorderItemsRVA rvAdapter) {
            getThis().rvAdapter = rvAdapter;
        }

        private ItemData getItemData() {
            return getThis().itemData;
        }

        private void setItemData(ItemData itemData) {
            getThis().itemData = itemData;
        }

        private DBItemHelper getDbItemHelper() {
            return getThis().dbItemHelper;
        }

        private void setDbItemHelper(DBItemHelper dbItemHelper) {
            getThis().dbItemHelper = dbItemHelper;
        }

        private CategoryData getCategoryData() {
            return getThis().categoryData;
        }

        private void setCategoryData(CategoryData categoryData) {
            getThis().categoryData = categoryData;
        }

        private StoreData getStoreData() {
            return getThis().storeData;
        }

        private void setStoreData(StoreData storeData) {
            getThis().storeData = storeData;
        }

        private LinearLayout getCategoryLayout() {
            return getThis().categoryLayout;
        }

        private void setCategoryLayout(LinearLayout categoryLayout) {
            getThis().categoryLayout = categoryLayout;
        }

        private RadioButton getCategoryRadioButton() {
            return getThis().categoryRadioButton;
        }

        private void setCategoryRadioButton(RadioButton categoryRadioButton) {
            getThis().categoryRadioButton = categoryRadioButton;
        }

        private Spinner getCategorySpinner() {
            return getThis().categorySpinner;
        }

        private void setCategorySpinner(Spinner categorySpinner) {
            getThis().categorySpinner = categorySpinner;
        }

        private ArrayList<String> getCategorySpinnerData() {
            return getThis().categorySpinnerData;
        }

        private void setCategorySpinnerData(ArrayList<String> categorySpinnerData) {
            getThis().categorySpinnerData = categorySpinnerData;
        }

        private ArrayAdapter<String> getCategorySpinnerAdapter() {
            return getThis().categorySpinnerAdapter;
        }

        private void setCategorySpinnerAdapter(ArrayAdapter<String> categorySpinnerAdapter) {
            getThis().categorySpinnerAdapter = categorySpinnerAdapter;
        }

        private LinearLayout getStoreLayout() {
            return getThis().storeLayout;
        }

        private void setStoreLayout(LinearLayout storeLayout) {
            getThis().storeLayout = storeLayout;
        }

        private RadioButton getStoreRadioButton() {
            return getThis().storeRadioButton;
        }

        private void setStoreRadioButton(RadioButton storeRadioButton) {
            getThis().storeRadioButton = storeRadioButton;
        }

        private Spinner getStoreSpinner() {
            return getThis().storeSpinner;
        }

        private void setStoreSpinner(Spinner storeSpinner) {
            getThis().storeSpinner = storeSpinner;
        }

        private ArrayList<String> getStoreSpinnerData() {
            return getThis().storeSpinnerData;
        }

        private void setStoreSpinnerData(ArrayList<String> storeSpinnerData) {
            getThis().storeSpinnerData = storeSpinnerData;
        }

        private ArrayAdapter<String> getStoreSpinnerAdapter() {
            return getThis().storeSpinnerAdapter;
        }

        private void setStoreSpinnerAdapter(ArrayAdapter<String> storeSpinnerAdapter) {
            getThis().storeSpinnerAdapter = storeSpinnerAdapter;
        }

        public void onClick(View v) {
            int id = v.getId();
            int position = getBindingAdapterPosition();

        }
    }

    //-------------------------------------Reorder Items--------------------------------------------

    static class ReorderItemsRVH extends RecyclerView.ViewHolder implements View.OnClickListener {

        private Shopping shopping;
        private ReorderItemsRVA adapter;
        private RecyclerView recyclerView;
        private ItemData itemData;
        private CategoryData categoryData;
        private StoreData storeData;

        private TextView itemName;
        private ImageView triangleDown;
        private ImageView triangleUp;
        private TextView dragAndDropEmoji;
        private EditText withNumbersEditText;
        private ImageView withNumbersRefreshButton;

        ReorderItemsRVH(View itemView, Shopping shopping, ReorderItemsRVA adapter, RecyclerView recyclerView,
                        ItemData itemData, CategoryData categoryData, StoreData storeData) {

            super(itemView);
            setShopping(shopping);
            setAdapter(adapter);
            setItemData(itemData);
            setCategoryData(categoryData);
            setStoreData(storeData);
            setRecyclerView(recyclerView);

            setItemName(itemView.findViewById(R.id.itemName));
            setTriangleDown(itemView.findViewById(R.id.triangleDown));
            setTriangleUp(itemView.findViewById(R.id.triangleUp));
            setDragAndDropEmoji(itemView.findViewById(R.id.dragAndDropEmoji));
            setWithNumbersEditText(itemView.findViewById(R.id.withNumbersEditText));
            setWithNumbersRefreshButton(itemView.findViewById(R.id.withNumbersRefreshButton));

            getTriangleDown().setOnClickListener(getThis());
            getTriangleUp().setOnClickListener(getThis());
        }

        private ReorderItemsRVH getThis() {
            return this;
        }

        private Shopping getShopping() {
            return getThis().shopping;
        }

        private void setShopping(Shopping shopping) {
            getThis().shopping = shopping;
        }

        private ReorderItemsRVA getAdapter() {
            return getThis().adapter;
        }

        private void setAdapter(ReorderItemsRVA adapter) {
            getThis().adapter = adapter;
        }

        private RecyclerView getRecyclerView() {
            return getThis().recyclerView;
        }

        private void setRecyclerView(RecyclerView recyclerView) {
            getThis().recyclerView = recyclerView;
        }

        private ItemData getItemData() {
            return getThis().itemData;
        }

        private void setItemData(ItemData itemData) {
            getThis().itemData = itemData;
        }

        private CategoryData getCategoryData() {
            return getThis().categoryData;
        }

        private void setCategoryData(CategoryData categoryData) {
            getThis().categoryData = categoryData;
        }

        private StoreData getStoreData() {
            return getThis().storeData;
        }

        private void setStoreData(StoreData storeData) {
            getThis().storeData = storeData;
        }

        private TextView getItemName() {
            return getThis().itemName;
        }

        private void setItemName(TextView itemName) {
            getThis().itemName = itemName;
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

        private boolean categoryContains(int categoryPosition, int itemPosition) {
            int index = 0;
            for (int i = 0; i < getCategoryData().getCategoryList().size(); i++) {
                String category = getCategoryData().getCategoryList().get(i);
                int numItemsInCategory;
                if (getItemData().getCategoryMap().get(category) == null) {
                    numItemsInCategory = 0;
                } else {
                    numItemsInCategory = getItemData().getCategoryMap().get(category).getCategoryItemsList().size();
                }
                index += numItemsInCategory + 1;
                if (itemPosition == index) return false;
                if (index > itemPosition) {
                    return categoryPosition == i;
                }
            }
            return false;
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
            int itemIndex = position - 1;

            if (getShopping().getDefaultReorderingMethod().equals(Shopping.DRAG_AND_DROP)) {

                if (id == getDragAndDropEmoji().getId()) {

                }

            } else if (getShopping().getDefaultReorderingMethod().equals(Shopping.UP_AND_DOWN_ARROWS)) {

                if (getAdapter().getReorderBy().equals(REORDER_BY_CATEGORY)) {
                    if (id == getTriangleDown().getId()) {
                        if (itemIndex >= getAdapter().getCategoryList().size() - 1) {
                            // Down arrow on last item
                            return;
                        }
                        getAdapter().swapOrderByCategory(itemIndex, itemIndex + 1);
                        getShopping().updateItemData();
                        getShopping().setReorderItemsRecyclerViewState(getRecyclerView().getLayoutManager().onSaveInstanceState());
                        getShopping().loadFragment(new ReorderItems());

                    } else if (id == getTriangleUp().getId()) {
                        if (itemIndex <= 0) {
                            // Up Arrow on first item
                            return;
                        }
                        getAdapter().swapOrderByCategory(itemIndex - 1, itemIndex);
                        getShopping().updateItemData();
                        getShopping().setReorderItemsRecyclerViewState(getRecyclerView().getLayoutManager().onSaveInstanceState());
                        getShopping().loadFragment(new ReorderItems());
                    }
                } else if (getAdapter().getReorderBy().equals(REORDER_BY_STORE)) {
                    if (id == getTriangleDown().getId()) {
                        if (itemIndex >= getAdapter().getStoreList().size() - 1) {
                            // Down arrow on last item
                            return;
                        }
                        getAdapter().swapOrderByStore(itemIndex, itemIndex + 1);
                        getShopping().updateItemData();
                        getShopping().setReorderItemsRecyclerViewState(getRecyclerView().getLayoutManager().onSaveInstanceState());
                        getShopping().loadFragment(new ReorderItems());

                    } else if (id == getTriangleUp().getId()) {
                        if (itemIndex <= 0) {
                            // Up Arrow on first item
                            return;
                        }
                        getAdapter().swapOrderByStore(itemIndex - 1, itemIndex);
                        getShopping().updateItemData();
                        getShopping().setReorderItemsRecyclerViewState(getRecyclerView().getLayoutManager().onSaveInstanceState());
                        getShopping().loadFragment(new ReorderItems());
                    }
                }

            } else if (getShopping().getDefaultReorderingMethod().equals(Shopping.WITH_NUMBERS)) {

                if (id == getWithNumbersEditText().getId()) {

                } else if (id == getWithNumbersRefreshButton().getId()) {

                }

            }
        }
    }
}
