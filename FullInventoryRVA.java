package ryan.android.shopping;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

class FullInventoryRVA extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private View view;
    private Context context;
    private Shopping shopping;
    private ItemData itemData;
    private CategoryData categoryData;
    private StoreData storeData;
    private DBStatusHelper dbStatusHelper;
    private DBCategoryHelper dbCategoryHelper;
    private DBStoreHelper dbStoreHelper;

    FullInventoryRVA(View view, Context context, Shopping shopping, ItemData itemData, CategoryData categoryData,
                     StoreData storeData, DBStatusHelper dbStatus, DBCategoryHelper dbCategory, DBStoreHelper dbStore) {
        setView(view);
        setContext(context);
        setShopping(shopping);
        setItemData(itemData);
        setCategoryData(categoryData);
        setStoreData(storeData);
        setDbStatusHelper(dbStatus);
        setDbCategoryHelper(dbCategory);
        setDbStoreHelper(dbStore);
    }

    private FullInventoryRVA getThis() {
        return this;
    }

    private Context getContext() {
        return getThis().context;
    }

    private void setContext(Context context) {
        getThis().context = context;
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

    private DBStatusHelper getDbStatusHelper() {
        return getThis().dbStatusHelper;
    }

    private void setDbStatusHelper(DBStatusHelper dbStatusHelper) {
        getThis().dbStatusHelper = dbStatusHelper;
    }

    private DBCategoryHelper getDbCategoryHelper() {
        return getThis().dbCategoryHelper;
    }

    private void setDbCategoryHelper(DBCategoryHelper dbCategoryHelper) {
        getThis().dbCategoryHelper = dbCategoryHelper;
    }

    private DBStoreHelper getDbStoreHelper() {
        return getThis().dbStoreHelper;
    }

    private void setDbStoreHelper(DBStoreHelper dbStoreHelper) {
        getThis().dbStoreHelper = dbStoreHelper;
    }

    public int getItemViewType(int position) {

        if (getShopping().getInventorySortBy().equals(Shopping.SORT_BY_CATEGORY)) {
            if (position == 0) return R.layout.sort_by_category_rv_title;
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
                if (position == index) return R.layout.sort_by_category_rv_title;
            }
            return R.layout.sort_by_category_rv_item;

        } else if (getShopping().getInventorySortBy().equals(Shopping.SORT_BY_STORE)) {

            if (position == 0) return R.layout.sort_by_store_rv_title;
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
                if (position == index) return R.layout.sort_by_store_rv_title;
            }
            return R.layout.sort_by_store_rv_item;

        } else if (getShopping().getInventorySortBy().equals(Shopping.SORT_ALPHABETICAL)) {

            return R.layout.sort_alphabetical_rv_item;

        } else return -1;

    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        setView(LayoutInflater.from(parent.getContext()).inflate(viewType, parent, false));

        if (getShopping().getInventorySortBy().equals(Shopping.SORT_BY_CATEGORY)) {

            if (viewType == R.layout.sort_by_category_rv_title) {
                return new SortByCategoryTitleRVH(getView(), getShopping(), getThis(), getItemData());
            } else if (viewType == R.layout.sort_by_category_rv_item) {
                return new SortByCategoryItemRVH(getView(), getContext(), getShopping(), getThis(), getItemData(), getCategoryData(), getDbStatusHelper(), getDbCategoryHelper());
            } else if (viewType == R.layout.sort_by_category_rv_no_items) {
                return new SortByCategoryNoItemsRVH(getView(), getContext(), getShopping(), getThis());
            } else return new RecyclerView.ViewHolder(getView()) {};


        } else if (getShopping().getInventorySortBy().equals(Shopping.SORT_BY_STORE)) {

            if (viewType == R.layout.sort_by_store_rv_title) {
                return new SortByStoreTitleRVH(getView(), getShopping(), getThis(), getItemData());
            } else if (viewType == R.layout.sort_by_store_rv_item) {
                return new SortByStoreItemRVH(getView(), getContext(), getShopping(), getThis(), getItemData(), getStoreData(), getDbStatusHelper(), getDbStoreHelper());
            } else if (viewType == R.layout.sort_by_store_rv_no_items) {
                return new SortByStoreNoItemsRVH(getView(), getContext(), getShopping(), getThis());
            } else return new RecyclerView.ViewHolder(getView()) {};

        } else if (getShopping().getInventorySortBy().equals(Shopping.SORT_ALPHABETICAL)) {

            if (viewType == R.layout.sort_alphabetical_rv_item) {
                return new SortAlphabeticalItemRVH(getView(), getContext(), getShopping(), getThis(), getItemData(), getDbStatusHelper());
            } else return new RecyclerView.ViewHolder(getView()) {};

        } else return new RecyclerView.ViewHolder(getView()) {};

    }

    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {

        if (getShopping().getInventorySortBy().equals(Shopping.SORT_BY_CATEGORY)) {
            onBindViewHolderByCategory(holder, position);
        } else if (getShopping().getInventorySortBy().equals(Shopping.SORT_BY_STORE)) {
            onBindViewHolderByStore(holder, position);
        } else if (getShopping().getInventorySortBy().equals(Shopping.SORT_ALPHABETICAL)) {
            onBindViewHolderAlphabetical(holder, position);
        }

    }

//-----------------------------------Sort By Category-----------------------------------------------

    private void onBindViewHolderByCategory(RecyclerView.ViewHolder holder, int position) {

        Item thisItem = null;
        String category = null;
        boolean isTitle = false;
        int adjustedPosition;

        if (position < 0) return;
        if (position == 0) {
            isTitle = true;
            category = getCategoryData().getCategoryList().get(0);
        } else {
            int index = 0;
            adjustedPosition = position;
            for (int i = 0; i < getCategoryData().getCategoryList().size(); i++) {
                category = getCategoryData().getCategoryList().get(i);
                int numItemsInCategory;
                if (getItemData().getCategoryMap().get(category) == null) {
                    numItemsInCategory = 0;
                } else {
                    numItemsInCategory = getItemData().getCategoryMap().get(category).getCategoryItemsList().size();
                }
                index += numItemsInCategory;
                adjustedPosition--;
                if (index == adjustedPosition) {
                    isTitle = true;
                    if (i + 1 < getCategoryData().getCategoryList().size()) {
                        category = getCategoryData().getCategoryList().get(i + 1);
                    }
                    break;
                } else if (index >= adjustedPosition) {
                    isTitle = false;
                    thisItem = getItemData().getCategoryMap().get(category).getCategoryItemsList().get(numItemsInCategory - index + adjustedPosition);
                    break;
                }
            }
        }

        if (isTitle) { // titles

            SortByCategoryTitleRVH categoryTitleHolder = (SortByCategoryTitleRVH) holder;
            categoryTitleHolder.setCategory(category);
            categoryTitleHolder.getCategoryTitleText().setText(category);
            //Category thisCategory = getItemData().getCategoryMap().get(category);

            categoryTitleHolder.getSortByCategoryRvLayout().setVisibility(View.VISIBLE);
            categoryTitleHolder.getNoItems().setVisibility(View.GONE);

            int numViewAllCategory = getCategoryData().getCategoryViewAllMap().get(category);
            int numViewInStockCategory = getCategoryData().getCategoryViewInStockMap().get(category);
            int numViewNeededCategory = getCategoryData().getCategoryViewNeededMap().get(category);
            int numViewPausedCategory = getCategoryData().getCategoryViewPausedMap().get(category);

            if (getShopping().getInventoryView().equals(Shopping.VIEW_ALL) && numViewAllCategory == 0) {
                categoryTitleHolder.getNoItems().setVisibility(View.VISIBLE);
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_INSTOCK) && numViewInStockCategory == 0) {
                categoryTitleHolder.getSortByCategoryRvLayout().setVisibility(View.GONE);
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_NEEDED) && numViewNeededCategory == 0) {
                categoryTitleHolder.getSortByCategoryRvLayout().setVisibility(View.GONE);
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_PAUSED) && numViewPausedCategory == 0) {
                categoryTitleHolder.getSortByCategoryRvLayout().setVisibility(View.GONE);
            }

        } else {  // item data

            SortByCategoryItemRVH categoryItemHolder = (SortByCategoryItemRVH) holder;

            if (thisItem == null || thisItem.getStatus() == null) return;

            if (thisItem.getCategory().categoryIsContracted()) {
                categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                return;
            }

            if (thisItem.getStatus().isExpandedInInventory()) {
                categoryItemHolder.getItemSmallName().setText(thisItem.getItemName());
                categoryItemHolder.getItemLargeName().setText(thisItem.getItemName());
                categoryItemHolder.getItemLargeBrand().setText(thisItem.getBrandType());
                categoryItemHolder.getItemLargeCategory().setText(thisItem.getCategory().toString());
                categoryItemHolder.getItemLargeStore().setText(thisItem.getStore().toString());
                categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                categoryItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
                categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                categoryItemHolder.getItemLarge().setVisibility(View.VISIBLE);
            } else if (thisItem.getStatus().isContractedInInventory()) {
                categoryItemHolder.getItemSmallName().setText(thisItem.getItemName());
                categoryItemHolder.getItemLargeName().setText(thisItem.getItemName());
                categoryItemHolder.getItemLargeBrand().setText(thisItem.getBrandType());
                categoryItemHolder.getItemLargeCategory().setText(thisItem.getCategory().toString());
                categoryItemHolder.getItemLargeStore().setText(thisItem.getStore().toString());
                categoryItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                categoryItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                categoryItemHolder.getItemLarge().setVisibility(View.GONE);
            }

            if (thisItem.getStatus().isInStock()) {
                categoryItemHolder.getItemSmallPaused().setVisibility(View.GONE);
                categoryItemHolder.getItemLargePaused().setVisibility(View.GONE);
                categoryItemHolder.getItemSmallNeeded().setVisibility(View.GONE);
                categoryItemHolder.getItemLargeNeeded().setVisibility(View.GONE);
                categoryItemHolder.getItemSmallInStock().setVisibility(View.VISIBLE);
                categoryItemHolder.getItemLargeInStock().setVisibility(View.VISIBLE);
            } else if (thisItem.getStatus().isNeeded()) {
                categoryItemHolder.getItemSmallInStock().setVisibility(View.GONE);
                categoryItemHolder.getItemLargeInStock().setVisibility(View.GONE);
                categoryItemHolder.getItemSmallPaused().setVisibility(View.GONE);
                categoryItemHolder.getItemLargePaused().setVisibility(View.GONE);
                categoryItemHolder.getItemSmallNeeded().setVisibility(View.VISIBLE);
                categoryItemHolder.getItemLargeNeeded().setVisibility(View.VISIBLE);
            } else if (thisItem.getStatus().isPaused()) {
                categoryItemHolder.getItemSmallNeeded().setVisibility(View.GONE);
                categoryItemHolder.getItemLargeNeeded().setVisibility(View.GONE);
                categoryItemHolder.getItemSmallInStock().setVisibility(View.GONE);
                categoryItemHolder.getItemLargeInStock().setVisibility(View.GONE);
                categoryItemHolder.getItemSmallPaused().setVisibility(View.VISIBLE);
                categoryItemHolder.getItemLargePaused().setVisibility(View.VISIBLE);
            }

            if (thisItem.getStatus().isSelectedInInventory()) {
                categoryItemHolder.getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
                categoryItemHolder.getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);

            } else {
                if (getShopping().itemIsSelectedInInventory() && getShopping().getSelectedItemPositionInInventory() == position) {
                    categoryItemHolder.getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
                    categoryItemHolder.getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);
                } else {
                    categoryItemHolder.getItemSmall().setBackgroundResource(R.drawable.list_outline_unselected);
                    categoryItemHolder.getItemLarge().setBackgroundResource(R.drawable.list_outline_unselected);
                }
            }
            //--------------------------------By Category - All---------------------------------
            if (getShopping().getInventoryView().equals(Shopping.VIEW_ALL)) {
                if (thisItem.getStatus().isExpandedInInventory()) {
                    categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                    categoryItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                    categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                    categoryItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
                } else if (thisItem.getStatus().isContractedInInventory()) {
                    categoryItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                    categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                    categoryItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                    categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                }
            //--------------------------------By Category - In Stock----------------------------
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_INSTOCK)) {
                if (thisItem.getStatus().isInStock()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isNeeded()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isPaused()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                }
            //--------------------------------By Category - Needed------------------------------
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_NEEDED)) {
                if (thisItem.getStatus().isInStock()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isNeeded()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.VISIBLE);

                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isPaused()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                }
            //--------------------------------By Category - Paused------------------------------
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_PAUSED)) {
                if (thisItem.getStatus().isInStock()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isNeeded()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isPaused()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.GONE);
                        categoryItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        categoryItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                        categoryItemHolder.getItemLarge().setVisibility(View.GONE);
                        categoryItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                        categoryItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                }
            }
        }
    }

//------------------------------------------Sort By Store-------------------------------------------

    private void onBindViewHolderByStore(RecyclerView.ViewHolder holder, int position) {

        Item thisItem = null;
        String store = null;
        boolean isTitle = false;
        int adjustedPosition;

        if (position < 0) return;
        if (position == 0) {
            isTitle = true;
            store = getStoreData().getStoreList().get(0);
        } else {
            int index = 0;
            adjustedPosition = position;
            for (int i = 0; i < getStoreData().getStoreList().size(); i++) {
                store = getStoreData().getStoreList().get(i);
                int numItemsInStore;
                if (getItemData().getStoreMap().get(store) == null) {
                    numItemsInStore = 0;
                } else {
                    numItemsInStore = getItemData().getStoreMap().get(store).getStoreItemsList().size();
                }
                index += numItemsInStore;
                adjustedPosition--;
                if (index == adjustedPosition) {
                    isTitle = true;
                    if (i + 1 < getStoreData().getStoreList().size()) {
                        store = getStoreData().getStoreList().get(i + 1);
                    }
                    break;
                } else if (index >= adjustedPosition) {
                    isTitle = false;
                    thisItem = getItemData().getStoreMap().get(store).getStoreItemsList().get(numItemsInStore - index + adjustedPosition);
                    break;
                }
            }
        }

        if (isTitle) { // titles

            SortByStoreTitleRVH storeTitleHolder = (SortByStoreTitleRVH) holder;
            storeTitleHolder.setStore(store);
            storeTitleHolder.getStoreTitleText().setText(store);
            //Store thisStore = getItemData().getStoreMap().get(store);

            storeTitleHolder.getSortByStoreRvLayout().setVisibility(View.VISIBLE);
            storeTitleHolder.getNoItems().setVisibility(View.GONE);

            int numViewAllStore = getStoreData().getStoreViewAllMap().get(store);
            int numViewInStockStore = getStoreData().getStoreViewInStockMap().get(store);
            int numViewNeededStore = getStoreData().getStoreViewNeededMap().get(store);
            int numViewPausedStore = getStoreData().getStoreViewPausedMap().get(store);

            if (getShopping().getInventoryView().equals(Shopping.VIEW_ALL) && numViewAllStore == 0) {
                storeTitleHolder.getNoItems().setVisibility(View.VISIBLE);
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_INSTOCK) && numViewInStockStore == 0) {
                storeTitleHolder.getSortByStoreRvLayout().setVisibility(View.GONE);
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_NEEDED) && numViewNeededStore == 0) {
                storeTitleHolder.getSortByStoreRvLayout().setVisibility(View.GONE);
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_PAUSED) && numViewPausedStore == 0) {
                storeTitleHolder.getSortByStoreRvLayout().setVisibility(View.GONE);
            }

        } else {  // item data

            SortByStoreItemRVH storeItemHolder = (SortByStoreItemRVH) holder;

            if (thisItem == null || thisItem.getStatus() == null) return;

            if (thisItem.getStore().storeIsContracted()) {
                storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                storeItemHolder.getItemSmall().setVisibility(View.GONE);
                storeItemHolder.getItemLarge().setVisibility(View.GONE);
                return;
            }

            if (thisItem.getStatus().isExpandedInInventory()) {
                storeItemHolder.getItemSmallName().setText(thisItem.getItemName());
                storeItemHolder.getItemLargeName().setText(thisItem.getItemName());
                storeItemHolder.getItemLargeBrand().setText(thisItem.getBrandType());
                storeItemHolder.getItemLargeCategory().setText(thisItem.getCategory().toString());
                storeItemHolder.getItemLargeStore().setText(thisItem.getStore().toString());
                storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                storeItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
                storeItemHolder.getItemSmall().setVisibility(View.GONE);
                storeItemHolder.getItemLarge().setVisibility(View.VISIBLE);
            } else if (thisItem.getStatus().isContractedInInventory()) {
                storeItemHolder.getItemSmallName().setText(thisItem.getItemName());
                storeItemHolder.getItemLargeName().setText(thisItem.getItemName());
                storeItemHolder.getItemLargeBrand().setText(thisItem.getBrandType());
                storeItemHolder.getItemLargeCategory().setText(thisItem.getCategory().toString());
                storeItemHolder.getItemLargeStore().setText(thisItem.getStore().toString());
                storeItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                storeItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                storeItemHolder.getItemLarge().setVisibility(View.GONE);
            }

            if (thisItem.getStatus().isInStock()) {
                storeItemHolder.getItemSmallPaused().setVisibility(View.GONE);
                storeItemHolder.getItemLargePaused().setVisibility(View.GONE);
                storeItemHolder.getItemSmallNeeded().setVisibility(View.GONE);
                storeItemHolder.getItemLargeNeeded().setVisibility(View.GONE);
                storeItemHolder.getItemSmallInStock().setVisibility(View.VISIBLE);
                storeItemHolder.getItemLargeInStock().setVisibility(View.VISIBLE);
            } else if (thisItem.getStatus().isNeeded()) {
                storeItemHolder.getItemSmallInStock().setVisibility(View.GONE);
                storeItemHolder.getItemLargeInStock().setVisibility(View.GONE);
                storeItemHolder.getItemSmallPaused().setVisibility(View.GONE);
                storeItemHolder.getItemLargePaused().setVisibility(View.GONE);
                storeItemHolder.getItemSmallNeeded().setVisibility(View.VISIBLE);
                storeItemHolder.getItemLargeNeeded().setVisibility(View.VISIBLE);
            } else if (thisItem.getStatus().isPaused()) {
                storeItemHolder.getItemSmallNeeded().setVisibility(View.GONE);
                storeItemHolder.getItemLargeNeeded().setVisibility(View.GONE);
                storeItemHolder.getItemSmallInStock().setVisibility(View.GONE);
                storeItemHolder.getItemLargeInStock().setVisibility(View.GONE);
                storeItemHolder.getItemSmallPaused().setVisibility(View.VISIBLE);
                storeItemHolder.getItemLargePaused().setVisibility(View.VISIBLE);
            }
            if (thisItem.getStatus().isSelectedInInventory()) {
                storeItemHolder.getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
                storeItemHolder.getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);

            } else {
                if (getShopping().itemIsSelectedInInventory() && getShopping().getSelectedItemPositionInInventory() == position) {
                    storeItemHolder.getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
                    storeItemHolder.getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);
                } else {
                    storeItemHolder.getItemSmall().setBackgroundResource(R.drawable.list_outline_unselected);
                    storeItemHolder.getItemLarge().setBackgroundResource(R.drawable.list_outline_unselected);
                }
            }
            //--------------------------------By Store - All------------------------------------
            if (getShopping().getInventoryView().equals(Shopping.VIEW_ALL)) {
                if (thisItem.getStatus().isExpandedInInventory()) {
                    storeItemHolder.getItemSmall().setVisibility(View.GONE);
                    storeItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                    storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                    storeItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
                } else if (thisItem.getStatus().isContractedInInventory()) {
                    storeItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                    storeItemHolder.getItemLarge().setVisibility(View.GONE);
                    storeItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                    storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                }
            //--------------------------------By Store - In Stock-------------------------------
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_INSTOCK)) {
                if (thisItem.getStatus().isInStock()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isNeeded()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isPaused()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                }
            //--------------------------------By Store - Needed---------------------------------
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_NEEDED)) {
                if (thisItem.getStatus().isInStock()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isNeeded()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.VISIBLE);

                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isPaused()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                }
            //--------------------------------By Store - Paused---------------------------------
            } else if (getShopping().getInventoryView().equals(Shopping.VIEW_PAUSED)) {
                if (thisItem.getStatus().isInStock()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isNeeded()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                } else if (thisItem.getStatus().isPaused()) {
                    if (thisItem.getStatus().isExpandedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.GONE);
                        storeItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                        storeItemHolder.getTriangleRight().setVisibility(View.GONE);
                        storeItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
                    } else if (thisItem.getStatus().isContractedInInventory()) {
                        storeItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                        storeItemHolder.getItemLarge().setVisibility(View.GONE);
                        storeItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                        storeItemHolder.getTriangleDown().setVisibility(View.GONE);
                    }
                }
            }
        }
    }

//------------------------------------------Alphabetical--------------------------------------------

    private void onBindViewHolderAlphabetical(RecyclerView.ViewHolder holder, int position) {

        if (position < 0 || position >= getItemData().getItemListAZ().size()) return;
        Item thisItem = getItemData().getItemListAZ().get(position);

        if (thisItem == null || thisItem.getStatus() == null) return;

        SortAlphabeticalItemRVH alphabeticalItemHolder = (SortAlphabeticalItemRVH) holder;

        if (thisItem.getStatus().isExpandedInInventory()) {
            alphabeticalItemHolder.getItemSmallName().setText(thisItem.getItemName());
            alphabeticalItemHolder.getItemLargeName().setText(thisItem.getItemName());
            alphabeticalItemHolder.getItemLargeBrand().setText(thisItem.getBrandType());
            alphabeticalItemHolder.getItemLargeCategory().setText(thisItem.getCategory().toString());
            alphabeticalItemHolder.getItemLargeStore().setText(thisItem.getStore().toString());
            alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
            alphabeticalItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
            alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemLarge().setVisibility(View.VISIBLE);
        } else if (thisItem.getStatus().isContractedInInventory()) {
            alphabeticalItemHolder.getItemSmallName().setText(thisItem.getItemName());
            alphabeticalItemHolder.getItemLargeName().setText(thisItem.getItemName());
            alphabeticalItemHolder.getItemLargeBrand().setText(thisItem.getBrandType());
            alphabeticalItemHolder.getItemLargeCategory().setText(thisItem.getCategory().toString());
            alphabeticalItemHolder.getItemLargeStore().setText(thisItem.getStore().toString());
            alphabeticalItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
            alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemSmall().setVisibility(View.VISIBLE);
            alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
        }

        if (thisItem.getStatus().isInStock()) {
            alphabeticalItemHolder.getItemSmallPaused().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemLargePaused().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemSmallNeeded().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemLargeNeeded().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemSmallInStock().setVisibility(View.VISIBLE);
            alphabeticalItemHolder.getItemLargeInStock().setVisibility(View.VISIBLE);
        } else if (thisItem.getStatus().isNeeded()) {
            alphabeticalItemHolder.getItemSmallInStock().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemLargeInStock().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemSmallPaused().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemLargePaused().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemSmallNeeded().setVisibility(View.VISIBLE);
            alphabeticalItemHolder.getItemLargeNeeded().setVisibility(View.VISIBLE);
        } else if (thisItem.getStatus().isPaused()) {
            alphabeticalItemHolder.getItemSmallNeeded().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemLargeNeeded().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemSmallInStock().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemLargeInStock().setVisibility(View.GONE);
            alphabeticalItemHolder.getItemSmallPaused().setVisibility(View.VISIBLE);
            alphabeticalItemHolder.getItemLargePaused().setVisibility(View.VISIBLE);
        }

        if (thisItem.getStatus().isSelectedInInventory()) {
            alphabeticalItemHolder.getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
            alphabeticalItemHolder.getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);

        } else {
            if (getShopping().itemIsSelectedInInventory() && getShopping().getSelectedItemPositionInInventory() == position) {
                alphabeticalItemHolder.getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
                alphabeticalItemHolder.getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);
            } else {
                alphabeticalItemHolder.getItemSmall().setBackgroundResource(R.drawable.list_outline_unselected);
                alphabeticalItemHolder.getItemLarge().setBackgroundResource(R.drawable.list_outline_unselected);
            }
        }
        //--------------------------------Alphabetical - All------------------------------------
        if (getShopping().getInventoryView().equals(Shopping.VIEW_ALL)) {
            if (thisItem.getStatus().isExpandedInInventory()) {
                alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                alphabeticalItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                alphabeticalItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
            } else if (thisItem.getStatus().isContractedInInventory()) {
                alphabeticalItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                alphabeticalItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
            }
        //--------------------------------Alphabetical - In Stock-------------------------------
        } else if (getShopping().getInventoryView().equals(Shopping.VIEW_INSTOCK)) {
            if (thisItem.getStatus().isInStock()) {
                if (thisItem.getStatus().isExpandedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
                } else if (thisItem.getStatus().isContractedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                }
            } else if (thisItem.getStatus().isNeeded()) {
                if (thisItem.getStatus().isExpandedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                } else if (thisItem.getStatus().isContractedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                }
            } else if (thisItem.getStatus().isPaused()) {
                if (thisItem.getStatus().isExpandedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                } else if (thisItem.getStatus().isContractedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                }
            }
        //--------------------------------Alphabetical - Needed---------------------------------
        } else if (getShopping().getInventoryView().equals(Shopping.VIEW_NEEDED)) {
            if (thisItem.getStatus().isInStock()) {
                if (thisItem.getStatus().isExpandedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                } else if (thisItem.getStatus().isContractedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                }
            } else if (thisItem.getStatus().isNeeded()) {
                if (thisItem.getStatus().isExpandedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.VISIBLE);

                } else if (thisItem.getStatus().isContractedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                }
            } else if (thisItem.getStatus().isPaused()) {
                if (thisItem.getStatus().isExpandedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                } else if (thisItem.getStatus().isContractedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                }
            }
        //--------------------------------Alphabetical - Paused---------------------------------
        } else if (getShopping().getInventoryView().equals(Shopping.VIEW_PAUSED)) {
            if (thisItem.getStatus().isInStock()) {
                if (thisItem.getStatus().isExpandedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                } else if (thisItem.getStatus().isContractedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                }
            } else if (thisItem.getStatus().isNeeded()) {
                if (thisItem.getStatus().isExpandedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                } else if (thisItem.getStatus().isContractedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                }
            } else if (thisItem.getStatus().isPaused()) {
                if (thisItem.getStatus().isExpandedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.GONE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.VISIBLE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.VISIBLE);
                } else if (thisItem.getStatus().isContractedInInventory()) {
                    alphabeticalItemHolder.getItemSmall().setVisibility(View.VISIBLE);
                    alphabeticalItemHolder.getItemLarge().setVisibility(View.GONE);
                    alphabeticalItemHolder.getTriangleRight().setVisibility(View.VISIBLE);
                    alphabeticalItemHolder.getTriangleDown().setVisibility(View.GONE);
                }
            }
        }
    }

    public int getItemCount() {
        if (getShopping().getInventorySortBy().equals(Shopping.SORT_BY_CATEGORY)) {
            return (getItemData().getItemListByCategory().size() + getCategoryData().getCategoryList().size());
        } else if (getShopping().getInventorySortBy().equals(Shopping.SORT_BY_STORE)) {
            return (getItemData().getItemListByStore().size() + getStoreData().getStoreList().size());
        } else if (getShopping().getInventorySortBy().equals(Shopping.SORT_ALPHABETICAL)) {
            return (getItemData().getItemListAZ().size());
        } else return -1;
    }

    //---------------------------------------Category Titles----------------------------------------

    private static class SortByCategoryTitleRVH extends RecyclerView.ViewHolder implements View.OnClickListener {

        private View view;
        private Shopping shopping;
        private FullInventoryRVA adapter;
        private ItemData itemData;
        private String category;
        private LinearLayout sortByCategoryRvLayout;
        private TextView categoryTitleText;
        private ImageView minusIconLeft;
        private ImageView plusIconLeft;
        private ImageView minusIconRight;
        private ImageView plusIconRight;
        private TextView noItems;

        private SortByCategoryTitleRVH(View view, Shopping shopping, FullInventoryRVA adapter, ItemData itemData) {

            super(view);
            setView(view);
            setShopping(shopping);
            setAdapter(adapter);
            setItemData(itemData);

            setSortByCategoryRvLayout(getView().findViewById(R.id.sortByCategoryRvLayout));
            setCategoryTitleText(getView().findViewById(R.id.categoryTitleText));
            setMinusIconLeft(getView().findViewById(R.id.minusIconLeft));
            setMinusIconRight(getView().findViewById(R.id.minusIconRight));
            setPlusIconLeft(getView().findViewById(R.id.plusIconLeft));
            setPlusIconRight(getView().findViewById(R.id.plusIconRight));
            setNoItems(getView().findViewById(R.id.noItems));

            getSortByCategoryRvLayout().setOnClickListener(getThis());
            getCategoryTitleText().setOnClickListener(getThis());
            getMinusIconLeft().setOnClickListener(getThis());
            getMinusIconRight().setOnClickListener(getThis());
            getPlusIconLeft().setOnClickListener(getThis());
            getPlusIconRight().setOnClickListener(getThis());
            getNoItems().setOnClickListener(getThis());

        }

        private SortByCategoryTitleRVH getThis() {
            return this;
        }

        private View getView() {
            return getThis().view;
        }

        public void setView(View view) {
            getThis().view = view;
        }

        private Shopping getShopping() {
            return getThis().shopping;
        }

        private void setShopping(Shopping shopping) {
            getThis().shopping = shopping;
        }

        private FullInventoryRVA getAdapter() {
            return getThis().adapter;
        }

        private void setAdapter(FullInventoryRVA adapter) {
            getThis().adapter = adapter;
        }

        private ItemData getItemData() {
            return getThis().itemData;
        }

        private void setItemData(ItemData itemData) {
            getThis().itemData = itemData;
        }

        private LinearLayout getSortByCategoryRvLayout() {
            return getThis().sortByCategoryRvLayout;
        }

        private void setSortByCategoryRvLayout(LinearLayout sortByCategoryRvLayout) {
            getThis().sortByCategoryRvLayout = sortByCategoryRvLayout;
        }

        private TextView getCategoryTitleText() {
            return getThis().categoryTitleText;
        }

        private void setCategoryTitleText(TextView categoryTitleText) {
            getThis().categoryTitleText = categoryTitleText;
        }

        private ImageView getMinusIconLeft() {
            return getThis().minusIconLeft;
        }

        private void setMinusIconLeft(ImageView minusIconLeft) {
            getThis().minusIconLeft = minusIconLeft;
        }

        private ImageView getPlusIconLeft() {
            return getThis().plusIconLeft;
        }

        private void setPlusIconLeft(ImageView plusIconLeft) {
            getThis().plusIconLeft = plusIconLeft;
        }

        private ImageView getMinusIconRight() {
            return getThis().minusIconRight;
        }

        private void setMinusIconRight(ImageView minusIconRight) {
            getThis().minusIconRight = minusIconRight;
        }

        private ImageView getPlusIconRight() {
            return getThis().plusIconRight;
        }

        private void setPlusIconRight(ImageView plusIconRight) {
            getThis().plusIconRight = plusIconRight;
        }

        public TextView getNoItems() {
            return getThis().noItems;
        }

        private void setNoItems(TextView noItems) {
            getThis().noItems = noItems;
        }

        public String getCategory() {
            return getThis().category;
        }

        public void setCategory(String category) {
            getThis().category = category;
        }

        public void onClick(View v) {

            int id = v.getId();
            if (getCategory() == null) return;
            Category thisCategory = getItemData().getCategoryMap().get(getCategory());
            if (thisCategory == null) return;

            if (thisCategory.getCategoryItemsList().isEmpty()) {
                System.out.println("Category List is Empty");
                getNoItems().setVisibility(View.VISIBLE);
            } else {
                System.out.println("Category List is NOT Empty");
                getNoItems().setVisibility(View.GONE);
            }

            if (id == getCategoryTitleText().getId() || id == getSortByCategoryRvLayout().getId()) {
                System.out.println("Category is " + thisCategory);
                if (thisCategory.categoryIsExpanded()) {
                    contractTitle();
                    thisCategory.setCategoryAsContracted();
                    //getNoItems().setVisibility(View.GONE);
                } else if (thisCategory.categoryIsContracted()) {
                    expandTitle();
                    thisCategory.setCategoryAsExpanded();
                    /*if (thisCategory.getCategoryItemsList().isEmpty()) {
                        getNoItems().setVisibility(View.VISIBLE);
                    } else {
                        getNoItems().setVisibility(View.GONE);
                    }*/
                    if (getShopping().getCategoryData().getCategoryViewAllMap().get(getCategory()).equals(0)) {
                        getNoItems().setVisibility(View.VISIBLE);
                    } else {
                        getNoItems().setVisibility(View.GONE);
                    }
                }
            } else if (id == getMinusIconLeft().getId() || id == getMinusIconRight().getId()) {
                contractTitle();
                thisCategory.setCategoryAsContracted();
                //getNoItems().setVisibility(View.GONE);
            } else if (id == getPlusIconLeft().getId() || id == getPlusIconRight().getId()) {
                expandTitle();
                thisCategory.setCategoryAsExpanded();
                /*if (thisCategory.getCategoryItemsList().isEmpty()) {
                    getNoItems().setVisibility(View.VISIBLE);
                } else {
                    getNoItems().setVisibility(View.GONE);
                }*/
                if (getShopping().getCategoryData().getCategoryViewAllMap().get(getCategory()).equals(0)) {
                    getNoItems().setVisibility(View.VISIBLE);
                } else {
                    getNoItems().setVisibility(View.GONE);
                }
            }

            getAdapter().notifyDataSetChanged();
        }

        private void expandTitle() {
            System.out.println("Expand Title");
            getMinusIconLeft().setVisibility(View.VISIBLE);
            getMinusIconRight().setVisibility(View.VISIBLE);
            getPlusIconLeft().setVisibility(View.GONE);
            getPlusIconRight().setVisibility(View.GONE);
            //getNoItems().setVisibility(View.VISIBLE);
        }

        private void contractTitle() {
            System.out.println("Contract Title");
            getMinusIconLeft().setVisibility(View.GONE);
            getMinusIconRight().setVisibility(View.GONE);
            getPlusIconLeft().setVisibility(View.VISIBLE);
            getPlusIconRight().setVisibility(View.VISIBLE);
            //getNoItems().setVisibility(View.GONE);
        }
    }

//-----------------------------------------Category Items-------------------------------------------

    private static class SortByCategoryItemRVH extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {

        private View view;
        private Context context;
        private Shopping shopping;
        private FullInventoryRVA adapter;
        private ItemData itemData;
        private CategoryData categoryData;
        private DBStatusHelper dbStatusHelper;
        private DBCategoryHelper dbCategoryHelper;

        private Button triangleRight;
        private Button triangleDown;
        private LinearLayout itemSmall;
        private LinearLayout itemLarge;
        private TextView itemSmallName;
        private TextView itemLargeName;
        private TextView itemSmallInStock;
        private TextView itemSmallNeeded;
        private TextView itemSmallPaused;
        private TextView itemLargeInStock;
        private TextView itemLargeNeeded;
        private TextView itemLargePaused;
        private TextView itemLargeBrand;
        private TextView itemLargeBrandLabel;
        private TextView itemLargeCategory;
        private TextView itemLargeCategoryLabel;
        private TextView itemLargeStore;
        private TextView itemLargeStoreLabel;

        private final long doubleClickTimeout = 350;
        private long lastClickTime = 0;

        private SortByCategoryItemRVH(View view, Context context, Shopping shopping, FullInventoryRVA adapter,  ItemData itemData,
                                      CategoryData categoryData, DBStatusHelper dbStatus, DBCategoryHelper dbCategory) {

            super(view);
            setView(view);
            setContext(context);
            setShopping(shopping);
            setAdapter(adapter);
            setItemData(itemData);
            setCategoryData(categoryData);
            setDbStatusHelper(dbStatus);
            setDbCategoryHelper(dbCategory);

            setTriangleRight(getView().findViewById(R.id.triangleButtonRight));
            setTriangleDown(getView().findViewById(R.id.triangleButtonDown));
            setItemSmall(getView().findViewById(R.id.itemSmall));
            setItemLarge(getView().findViewById(R.id.itemLarge));
            setItemSmallName(getView().findViewById(R.id.itemSmallName));
            setItemLargeName(getView().findViewById(R.id.itemLargeName));
            setItemSmallInStock(getView().findViewById(R.id.itemSmallInStock));
            setItemSmallNeeded(getView().findViewById(R.id.itemSmallNeeded));
            setItemSmallPaused(getView().findViewById(R.id.itemSmallPaused));
            setItemLargeInStock(getView().findViewById(R.id.itemLargeInStock));
            setItemLargeNeeded(getView().findViewById(R.id.itemLargeNeeded));
            setItemLargePaused(getView().findViewById(R.id.itemLargePaused));
            setItemLargeBrand(getView().findViewById(R.id.itemLargeBrand));
            setItemLargeBrandLabel(getView().findViewById(R.id.itemLargeBrandLabel));
            setItemLargeCategory(getView().findViewById(R.id.itemLargeCategory));
            setItemLargeCategoryLabel(getView().findViewById(R.id.itemLargeCategoryLabel));
            setItemLargeStore(getView().findViewById(R.id.itemLargeStore));
            setItemLargeStoreLabel(getView().findViewById(R.id.itemLargeStoreLabel));

            getTriangleRight().setOnClickListener(getThis());
            getTriangleDown().setOnClickListener(getThis());
            getItemSmall().setOnClickListener(getThis());
            getItemLarge().setOnClickListener(getThis());
            getItemSmallName().setOnClickListener(getThis());
            getItemLargeName().setOnClickListener(getThis());
            getItemSmallInStock().setOnClickListener(getThis());
            getItemSmallNeeded().setOnClickListener(getThis());
            getItemSmallPaused().setOnClickListener(getThis());
            getItemLargeInStock().setOnClickListener(getThis());
            getItemLargeNeeded().setOnClickListener(getThis());
            getItemLargePaused().setOnClickListener(getThis());
            getItemLargeBrand().setOnClickListener(getThis());
            getItemLargeBrandLabel().setOnClickListener(getThis());
            getItemLargeCategory().setOnClickListener(getThis());
            getItemLargeCategoryLabel().setOnClickListener(getThis());
            getItemLargeStore().setOnClickListener(getThis());
            getItemLargeStoreLabel().setOnClickListener(getThis());

            getTriangleRight().setOnLongClickListener(getThis());
            getTriangleDown().setOnLongClickListener(getThis());
            getItemSmall().setOnLongClickListener(getThis());
            getItemLarge().setOnLongClickListener(getThis());
            getItemSmallName().setOnLongClickListener(getThis());
            getItemLargeName().setOnLongClickListener(getThis());
            getItemSmallInStock().setOnLongClickListener(getThis());
            getItemSmallNeeded().setOnLongClickListener(getThis());
            getItemSmallPaused().setOnLongClickListener(getThis());
            getItemLargeInStock().setOnLongClickListener(getThis());
            getItemLargeNeeded().setOnLongClickListener(getThis());
            getItemLargePaused().setOnLongClickListener(getThis());
            getItemLargeBrand().setOnLongClickListener(getThis());
            getItemLargeBrandLabel().setOnLongClickListener(getThis());
            getItemLargeCategory().setOnLongClickListener(getThis());
            getItemLargeCategoryLabel().setOnLongClickListener(getThis());
            getItemLargeStore().setOnLongClickListener(getThis());
            getItemLargeStoreLabel().setOnLongClickListener(getThis());
        }

        private SortByCategoryItemRVH getThis() {
            return this;
        }

        private View getView() {
            return getThis().view;
        }

        public void setView(View view) {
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

        private FullInventoryRVA getAdapter() {
            return getThis().adapter;
        }

        private void setAdapter(FullInventoryRVA adapter) {
            getThis().adapter = adapter;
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

        private DBStatusHelper getDbStatusHelper() {
            return getThis().dbStatusHelper;
        }

        private void setDbStatusHelper(DBStatusHelper dbStatusHelper) {
            getThis().dbStatusHelper = dbStatusHelper;
        }

        private DBCategoryHelper getDbCategoryHelper() {
            return getThis().dbCategoryHelper;
        }

        private void setDbCategoryHelper(DBCategoryHelper dbCategoryHelper) {
            getThis().dbCategoryHelper = dbCategoryHelper;
        }

        private Button getTriangleRight() {
            return getThis().triangleRight;
        }

        private void setTriangleRight(Button triangleRight) {
            getThis().triangleRight = triangleRight;
        }

        private Button getTriangleDown() {
            return getThis().triangleDown;
        }

        private void setTriangleDown(Button triangleDown) {
            getThis().triangleDown = triangleDown;
        }

        private LinearLayout getItemSmall() {
            return getThis().itemSmall;
        }

        private void setItemSmall(LinearLayout itemSmall) {
            getThis().itemSmall = itemSmall;
        }

        private LinearLayout getItemLarge() {
            return getThis().itemLarge;
        }

        private void setItemLarge(LinearLayout itemLarge) {
            getThis().itemLarge = itemLarge;
        }

        private TextView getItemSmallName() {
            return getThis().itemSmallName;
        }

        private void setItemSmallName(TextView itemSmallName) {
            getThis().itemSmallName = itemSmallName;
        }

        private TextView getItemLargeName() {
            return getThis().itemLargeName;
        }

        private void setItemLargeName(TextView itemLargeName) {
            getThis().itemLargeName = itemLargeName;
        }

        private TextView getItemSmallInStock() {
            return getThis().itemSmallInStock;
        }

        private void setItemSmallInStock(TextView itemSmallInStock) {
            getThis().itemSmallInStock = itemSmallInStock;
        }

        private TextView getItemSmallNeeded() {
            return getThis().itemSmallNeeded;
        }

        private void setItemSmallNeeded(TextView itemSmallNeeded) {
            getThis().itemSmallNeeded = itemSmallNeeded;
        }

        private TextView getItemSmallPaused() {
            return getThis().itemSmallPaused;
        }

        private void setItemSmallPaused(TextView itemSmallPaused) {
            getThis().itemSmallPaused = itemSmallPaused;
        }

        private TextView getItemLargeInStock() {
            return getThis().itemLargeInStock;
        }

        private void setItemLargeInStock(TextView itemLargeInStock) {
            getThis().itemLargeInStock = itemLargeInStock;
        }

        private TextView getItemLargeNeeded() {
            return getThis().itemLargeNeeded;
        }

        private void setItemLargeNeeded(TextView itemLargeNeeded) {
            getThis().itemLargeNeeded = itemLargeNeeded;
        }

        private TextView getItemLargePaused() {
            return getThis().itemLargePaused;
        }

        private void setItemLargePaused(TextView itemLargePaused) {
            getThis().itemLargePaused = itemLargePaused;
        }

        private TextView getItemLargeBrand() {
            return getThis().itemLargeBrand;
        }

        private void setItemLargeBrand(TextView itemLargeBrand) {
            getThis().itemLargeBrand = itemLargeBrand;
        }

        private TextView getItemLargeBrandLabel() {
            return getThis().itemLargeBrandLabel;
        }

        private void setItemLargeBrandLabel(TextView itemLargeBrandLabel) {
            getThis().itemLargeBrandLabel = itemLargeBrandLabel;
        }

        private TextView getItemLargeCategory() {
            return getThis().itemLargeCategory;
        }

        private void setItemLargeCategory(TextView itemLargeCategory) {
            getThis().itemLargeCategory = itemLargeCategory;
        }

        private TextView getItemLargeCategoryLabel() {
            return getThis().itemLargeCategoryLabel;
        }

        private void setItemLargeCategoryLabel(TextView itemLargeCategoryLabel) {
            getThis().itemLargeCategoryLabel = itemLargeCategoryLabel;
        }

        private TextView getItemLargeStore() {
            return getThis().itemLargeStore;
        }

        private void setItemLargeStore(TextView itemLargeStore) {
            getThis().itemLargeStore = itemLargeStore;
        }

        private TextView getItemLargeStoreLabel() {
            return getThis().itemLargeStoreLabel;
        }

        private void setItemLargeStoreLabel(TextView itemLargeStoreLabel) {
            getThis().itemLargeStoreLabel = itemLargeStoreLabel;
        }

        private long getDoubleClickTimeout() {
            return getThis().doubleClickTimeout;
        }

        private long getLastClickTime() {
            return getThis().lastClickTime;
        }

        private void setLastClickTime(long lastClickTime) {
            getThis().lastClickTime = lastClickTime;
        }

        private void selectOrUnselectItem(int position) {

            String category;
            Item thisItem = null;
            boolean isTitle = false;
            int adjustedPosition;

            if (position < 0) return;
            if (position == 0) {
                isTitle = true;
            } else {
                int index = 0;
                adjustedPosition = position;
                for (int i = 0; i < getCategoryData().getCategoryList().size(); i++) {
                    category = getCategoryData().getCategoryList().get(i);
                    int numItemsInCategory;
                    if (getItemData().getCategoryMap().get(category) == null) {
                        numItemsInCategory = 0;
                    } else {
                        numItemsInCategory = getItemData().getCategoryMap().get(category).getCategoryItemsList().size();
                    }
                    index += numItemsInCategory;
                    adjustedPosition--;
                    if (index == adjustedPosition) {
                        isTitle = true;
                        break;
                    } else if (index >= adjustedPosition) {
                        isTitle = false;
                        thisItem = getItemData().getCategoryMap().get(category).getCategoryItemsList().get(numItemsInCategory - index + adjustedPosition);
                        break;
                    }
                }
            }

            if (!isTitle) {

                if (thisItem == null || thisItem.getStatus() == null) return;

                if (thisItem.getStatus().isSelectedInInventory() || thisItem == getShopping().getSelectedItemInInventory()) {
                    // selected item is this item
                    thisItem.getStatus().setAsUnselectedInInventory();
                    getItemSmall().setBackgroundResource(R.drawable.list_outline_unselected);
                    getItemLarge().setBackgroundResource(R.drawable.list_outline_unselected);

                    getShopping().setItemIsSelectedInInventory(false);
                    getShopping().setSelectedItemInInventory(null);
                } else {
                    if (getShopping().itemIsSelectedInInventory()) {
                        // selected item is another item
                        int currentlySelected = getShopping().getSelectedItemPositionInInventory();
                        thisItem.getStatus().setAsSelectedInInventory();
                        getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
                        getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);

                        getShopping().setSelectedItemPositionInInventory(position);
                        getShopping().setItemIsSelectedInInventory(true);
                        getShopping().setSelectedItemInInventory(thisItem);

                        Item lastItem = getItemWithCategories(currentlySelected);
                        lastItem.getStatus().setAsUnselectedInInventory();
                        getAdapter().notifyItemChanged(currentlySelected);

                    } else {
                        // nothing is selected
                        thisItem.getStatus().setAsSelectedInInventory();
                        getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
                        getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);

                        getShopping().setSelectedItemPositionInInventory(position);
                        getShopping().setItemIsSelectedInInventory(true);
                        getShopping().setSelectedItemInInventory(thisItem);
                    }
                }
            }
        }

        private Item getItemWithCategories(int position) {

            String category;
            Item thisItem = null;
            int adjustedPosition;

            int index = 0;
            adjustedPosition = position;
            for (int i = 0; i < getCategoryData().getCategoryList().size(); i++) {
                category = getCategoryData().getCategoryList().get(i);
                int numItemsInCategory;
                if (getItemData().getCategoryMap().get(category) == null) {
                    numItemsInCategory = 0;
                } else {
                    numItemsInCategory = getItemData().getCategoryMap().get(category).getCategoryItemsList().size();
                }
                index += numItemsInCategory;
                adjustedPosition--;
                if (index == adjustedPosition) {
                    break;
                } else if (index >= adjustedPosition && adjustedPosition >= 0) {
                    thisItem = getItemData().getCategoryMap().get(category).getCategoryItemsList().get(numItemsInCategory - index + adjustedPosition);
                    break;
                }
            }
            return thisItem;
        }

        public boolean onLongClick(View v) {
            onDoubleClick(v);
            return true;
        }

        public void onClick(View v) {
            long clickTime = SystemClock.uptimeMillis();
            if (clickTime - getLastClickTime() < getDoubleClickTimeout()) {
                int id = v.getId();
                if (id == getItemSmallInStock().getId() || id == getItemLargeInStock().getId() ||
                        id == getItemSmallNeeded().getId() || id == getItemLargeNeeded().getId() ||
                        id == getItemSmallPaused().getId() || id == getItemLargePaused().getId()) {
                    return;
                }
                onDoubleClick(v);
            } else {
                onSingleClick(v);
            }
            setLastClickTime(clickTime);
        }

        private void onDoubleClick(View v) {

            int position = getBindingAdapterPosition();
            if (position == RecyclerView.NO_POSITION) return;
            if (position == 0) return;

            String category;
            Item thisItem = null;
            int adjustedPosition;

            int index = 0;
            adjustedPosition = position;
            for (int i = 0; i < getCategoryData().getCategoryList().size(); i++) {
                category = getCategoryData().getCategoryList().get(i);
                int numItemsInCategory;
                if (getItemData().getCategoryMap().get(category) == null) {
                    numItemsInCategory = 0;
                } else {
                    numItemsInCategory = getItemData().getCategoryMap().get(category).getCategoryItemsList().size();
                }
                index += numItemsInCategory;
                adjustedPosition--;
                if (index == adjustedPosition) {
                    break;
                } else if (index >= adjustedPosition && adjustedPosition >= 0) {
                    thisItem = getItemData().getCategoryMap().get(category).getCategoryItemsList().get(numItemsInCategory - index + adjustedPosition);
                    break;
                }
            }
            getShopping().setPictureDialogInInventory(true);
            getShopping().setPictureDialogInSearchResults(false);
            getShopping().setPictureDialogInIndividualCategories(false);
            getShopping().setPictureDialogInIndividualStores(false);
            getShopping().setPictureDialogInShoppingList(false);
            if (thisItem != null) getShopping().showPictureDialog(thisItem);
        }

        private void onSingleClick(View v) {

            int id = v.getId();
            int position = getBindingAdapterPosition();
            if (position == RecyclerView.NO_POSITION) return;

            String category;
            Item thisItem = null;
            boolean isTitle = false;
            int adjustedPosition;

            if (position == 0) {
                isTitle = true;
            } else {
                int index = 0;
                adjustedPosition = position;
                for (int i = 0; i < getCategoryData().getCategoryList().size(); i++) {
                    category = getCategoryData().getCategoryList().get(i);
                    int numItemsInCategory;
                    if (getItemData().getCategoryMap().get(category) == null) {
                        numItemsInCategory = 0;
                    } else {
                        numItemsInCategory = getItemData().getCategoryMap().get(category).getCategoryItemsList().size();
                    }
                    index += numItemsInCategory;
                    adjustedPosition--;
                    if (index == adjustedPosition) {
                        isTitle = true;
                        break;
                    } else if (index >= adjustedPosition && adjustedPosition >= 0) {
                        isTitle = false;
                        thisItem = getItemData().getCategoryMap().get(category).getCategoryItemsList().get(numItemsInCategory - index + adjustedPosition);
                        break;
                    }
                }
            }

            if (!isTitle && thisItem != null) {

                if (id == getItemSmallName().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getItemLargeName().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getItemLargeBrandLabel().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getItemLargeBrand().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getItemLargeStoreLabel().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getItemLargeStore().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getTriangleRight().getId()) {
                    if (getTriangleRight().getVisibility() == View.VISIBLE && getTriangleDown().getVisibility() == View.GONE) {
                        getTriangleRight().setVisibility(View.GONE);
                        getTriangleDown().setVisibility(View.VISIBLE);
                        getItemSmall().setVisibility(View.GONE);
                        getItemLarge().setVisibility(View.VISIBLE);
                        thisItem.getStatus().setAsExpandedInInventory();
                    }
                } else if (id == getTriangleDown().getId()) {
                    if (getTriangleDown().getVisibility() == View.VISIBLE && getTriangleRight().getVisibility() == View.GONE) {
                        getTriangleDown().setVisibility(View.GONE);
                        getTriangleRight().setVisibility(View.VISIBLE);
                        getItemLarge().setVisibility(View.GONE);
                        getItemSmall().setVisibility(View.VISIBLE);
                        thisItem.getStatus().setAsContractedInInventory();
                    }
                } else if (id == getItemSmallInStock().getId()) {
                    if (getItemSmallInStock().getVisibility() == View.VISIBLE) {
                        getItemSmallInStock().setVisibility(View.GONE);
                        getItemLargeInStock().setVisibility(View.GONE);
                        getItemSmallPaused().setVisibility(View.GONE);
                        getItemLargePaused().setVisibility(View.GONE);
                        getItemSmallNeeded().setVisibility(View.VISIBLE);
                        getItemLargeNeeded().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsNeeded();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.needed), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisCategory = thisItem.getCategory().toString();
                        int numItemsInStock = getShopping().getCategoryData().getCategoryViewInStockMap().get(thisCategory);
                        int numItemsNeeded = getShopping().getCategoryData().getCategoryViewNeededMap().get(thisCategory);
                        int numItemsPaused = getShopping().getCategoryData().getCategoryViewPausedMap().get(thisCategory);
                        int numItemsViewAll = getShopping().getCategoryData().getCategoryViewAllMap().get(thisCategory);
                        getDbCategoryHelper().setCategoryViews(thisCategory, numItemsViewAll, (numItemsInStock - 1), (numItemsNeeded + 1), numItemsPaused);
                        getShopping().updateCategoryData();
                    }
                } else if (id == getItemSmallNeeded().getId()) {
                    if (getItemSmallNeeded().getVisibility() == View.VISIBLE) {
                        getItemSmallNeeded().setVisibility(View.GONE);
                        getItemLargeNeeded().setVisibility(View.GONE);
                        getItemSmallInStock().setVisibility(View.GONE);
                        getItemLargeInStock().setVisibility(View.GONE);
                        getItemSmallPaused().setVisibility(View.VISIBLE);
                        getItemLargePaused().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsPaused();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.paused), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisCategory = thisItem.getCategory().toString();
                        int numItemsInStock = getShopping().getCategoryData().getCategoryViewInStockMap().get(thisCategory);
                        int numItemsNeeded = getShopping().getCategoryData().getCategoryViewNeededMap().get(thisCategory);
                        int numItemsPaused = getShopping().getCategoryData().getCategoryViewPausedMap().get(thisCategory);
                        int numItemsViewAll = getShopping().getCategoryData().getCategoryViewAllMap().get(thisCategory);
                        getDbCategoryHelper().setCategoryViews(thisCategory, numItemsViewAll, numItemsInStock, (numItemsNeeded - 1), (numItemsPaused + 1));
                        getShopping().updateCategoryData();
                    }
                } else if (id == getItemSmallPaused().getId()) {
                    if (getItemSmallPaused().getVisibility() == View.VISIBLE) {
                        getItemSmallPaused().setVisibility(View.GONE);
                        getItemLargePaused().setVisibility(View.GONE);
                        getItemSmallNeeded().setVisibility(View.GONE);
                        getItemLargeNeeded().setVisibility(View.GONE);
                        getItemSmallInStock().setVisibility(View.VISIBLE);
                        getItemLargeInStock().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsInStock();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.instock), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisCategory = thisItem.getCategory().toString();
                        int numItemsInStock = getShopping().getCategoryData().getCategoryViewInStockMap().get(thisCategory);
                        int numItemsNeeded = getShopping().getCategoryData().getCategoryViewNeededMap().get(thisCategory);
                        int numItemsPaused = getShopping().getCategoryData().getCategoryViewPausedMap().get(thisCategory);
                        int numItemsViewAll = getShopping().getCategoryData().getCategoryViewAllMap().get(thisCategory);
                        getDbCategoryHelper().setCategoryViews(thisCategory, numItemsViewAll, (numItemsInStock + 1), numItemsNeeded, (numItemsPaused - 1));
                        getShopping().updateCategoryData();
                    }
                } else if (id == getItemLargeInStock().getId()) {
                    if (getItemLargeInStock().getVisibility() == View.VISIBLE) {
                        getItemLargeInStock().setVisibility(View.GONE);
                        getItemSmallInStock().setVisibility(View.GONE);
                        getItemLargePaused().setVisibility(View.GONE);
                        getItemSmallPaused().setVisibility(View.GONE);
                        getItemLargeNeeded().setVisibility(View.VISIBLE);
                        getItemSmallNeeded().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsNeeded();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.needed), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisCategory = thisItem.getCategory().toString();
                        int numItemsInStock = getShopping().getCategoryData().getCategoryViewInStockMap().get(thisCategory);
                        int numItemsNeeded = getShopping().getCategoryData().getCategoryViewNeededMap().get(thisCategory);
                        int numItemsPaused = getShopping().getCategoryData().getCategoryViewPausedMap().get(thisCategory);
                        int numItemsViewAll = getShopping().getCategoryData().getCategoryViewAllMap().get(thisCategory);
                        getDbCategoryHelper().setCategoryViews(thisCategory, numItemsViewAll, (numItemsInStock - 1), (numItemsNeeded + 1), numItemsPaused);
                        getShopping().updateCategoryData();
                    }
                } else if (id == getItemLargeNeeded().getId()) {
                    if (getItemLargeNeeded().getVisibility() == View.VISIBLE) {
                        getItemLargeNeeded().setVisibility(View.GONE);
                        getItemSmallNeeded().setVisibility(View.GONE);
                        getItemLargeInStock().setVisibility(View.GONE);
                        getItemSmallInStock().setVisibility(View.GONE);
                        getItemLargePaused().setVisibility(View.VISIBLE);
                        getItemSmallPaused().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsPaused();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.paused), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisCategory = thisItem.getCategory().toString();
                        int numItemsInStock = getShopping().getCategoryData().getCategoryViewInStockMap().get(thisCategory);
                        int numItemsNeeded = getShopping().getCategoryData().getCategoryViewNeededMap().get(thisCategory);
                        int numItemsPaused = getShopping().getCategoryData().getCategoryViewPausedMap().get(thisCategory);
                        int numItemsViewAll = getShopping().getCategoryData().getCategoryViewAllMap().get(thisCategory);
                        getDbCategoryHelper().setCategoryViews(thisCategory, numItemsViewAll, numItemsInStock, (numItemsNeeded - 1), (numItemsPaused + 1));
                        getShopping().updateCategoryData();
                    }
                } else if (id == getItemLargePaused().getId()) {
                    if (getItemLargePaused().getVisibility() == View.VISIBLE) {
                        getItemLargePaused().setVisibility(View.GONE);
                        getItemSmallPaused().setVisibility(View.GONE);
                        getItemLargeNeeded().setVisibility(View.GONE);
                        getItemSmallNeeded().setVisibility(View.GONE);
                        getItemLargeInStock().setVisibility(View.VISIBLE);
                        getItemSmallInStock().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsInStock();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.instock), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisCategory = thisItem.getCategory().toString();
                        int numItemsInStock = getShopping().getCategoryData().getCategoryViewInStockMap().get(thisCategory);
                        int numItemsNeeded = getShopping().getCategoryData().getCategoryViewNeededMap().get(thisCategory);
                        int numItemsPaused = getShopping().getCategoryData().getCategoryViewPausedMap().get(thisCategory);
                        int numItemsViewAll = getShopping().getCategoryData().getCategoryViewAllMap().get(thisCategory);
                        getDbCategoryHelper().setCategoryViews(thisCategory, numItemsViewAll, (numItemsInStock + 1), numItemsNeeded, (numItemsPaused - 1));
                        getShopping().updateCategoryData();
                    }
                }
            }
        }
    }

//--------------------------------------No Items (category)-----------------------------------------

    private static class SortByCategoryNoItemsRVH extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {

        private View view;
        private Context context;
        private Shopping shopping;

//------------------------------------------Store Titles--------------------------------------------

    private static class SortByStoreTitleRVH extends RecyclerView.ViewHolder implements View.OnClickListener {

        private View view;
        private Shopping shopping;
        private FullInventoryRVA adapter;
        private ItemData itemData;
        private String store;
        private LinearLayout sortByStoreRvLayout;
        private TextView storeTitleText;
        private ImageView minusIconLeft;
        private ImageView plusIconLeft;
        private ImageView minusIconRight;
        private ImageView plusIconRight;
        private TextView noItems;

        private SortByStoreTitleRVH(View view, Shopping shopping, FullInventoryRVA adapter, ItemData itemData) {

            super(view);
            setView(view);
            setShopping(shopping);
            setAdapter(adapter);
            setItemData(itemData);

            setSortByStoreRvLayout(getView().findViewById(R.id.sortByStoreRvLayout));
            setStoreTitleText(getView().findViewById(R.id.storeTitleText));
            setMinusIconLeft(getView().findViewById(R.id.minusIconLeft));
            setMinusIconRight(getView().findViewById(R.id.minusIconRight));
            setPlusIconLeft(getView().findViewById(R.id.plusIconLeft));
            setPlusIconRight(getView().findViewById(R.id.plusIconRight));
            setNoItems(getView().findViewById(R.id.noItems));

            getSortByStoreRvLayout().setOnClickListener(getThis());
            getStoreTitleText().setOnClickListener(getThis());
            getMinusIconLeft().setOnClickListener(getThis());
            getMinusIconRight().setOnClickListener(getThis());
            getPlusIconLeft().setOnClickListener(getThis());
            getPlusIconRight().setOnClickListener(getThis());
            getNoItems().setOnClickListener(getThis());

        }

        private SortByStoreTitleRVH getThis() {
            return this;
        }

        private View getView() {
            return view;
        }

        public void setView(View view) {
            getThis().view = view;
        }

        private Shopping getShopping() {
            return shopping;
        }

        private void setShopping(Shopping shopping) {
            getThis().shopping = shopping;
        }

        private FullInventoryRVA getAdapter() {
            return adapter;
        }

        private void setAdapter(FullInventoryRVA adapter) {
            getThis().adapter = adapter;
        }

        private ItemData getItemData() {
            return itemData;
        }

        private void setItemData(ItemData itemData) {
            getThis().itemData = itemData;
        }

        private LinearLayout getSortByStoreRvLayout() {
            return sortByStoreRvLayout;
        }

        private void setSortByStoreRvLayout(LinearLayout sortByStoreRvLayout) {
            getThis().sortByStoreRvLayout = sortByStoreRvLayout;
        }

        private TextView getStoreTitleText() {
            return storeTitleText;
        }

        private void setStoreTitleText(TextView storeTitleText) {
            getThis().storeTitleText = storeTitleText;
        }

        private ImageView getMinusIconLeft() {
            return getThis().minusIconLeft;
        }

        private void setMinusIconLeft(ImageView minusIconLeft) {
            getThis().minusIconLeft = minusIconLeft;
        }

        private ImageView getPlusIconLeft() {
            return getThis().plusIconLeft;
        }

        private void setPlusIconLeft(ImageView plusIconLeft) {
            getThis().plusIconLeft = plusIconLeft;
        }

        private ImageView getMinusIconRight() {
            return getThis().minusIconRight;
        }

        private void setMinusIconRight(ImageView minusIconRight) {
            getThis().minusIconRight = minusIconRight;
        }

        private ImageView getPlusIconRight() {
            return getThis().plusIconRight;
        }

        private void setPlusIconRight(ImageView plusIconRight) {
            getThis().plusIconRight = plusIconRight;
        }

        public TextView getNoItems() {
            return getThis().noItems;
        }

        private void setNoItems(TextView noItems) {
            getThis().noItems = noItems;
        }

        public String getStore() {
            return store;
        }

        public void setStore(String store) {
            getThis().store = store;
        }

        public void onClick(View v) {

            int id = v.getId();
            if (getStore() == null) return;
            Store thisStore = getItemData().getStoreMap().get(getStore());
            if (thisStore == null) return;

            if (id == getStoreTitleText().getId() || id == getSortByStoreRvLayout().getId()) {
                if (thisStore.storeIsExpanded()) {
                    contractTitle();
                    thisStore.setStoreAsContracted();
                } else if (thisStore.storeIsContracted()) {
                    expandTitle();
                    thisStore.setStoreAsExpanded();
                }
            } else if (id == getMinusIconLeft().getId() || id == getMinusIconRight().getId()) {
                contractTitle();
                thisStore.setStoreAsContracted();
            } else if (id == getPlusIconLeft().getId() || id == getPlusIconRight().getId()) {
                expandTitle();
                thisStore.setStoreAsExpanded();
            }
            getAdapter().notifyDataSetChanged();

        }

        private void expandTitle() {
            getMinusIconLeft().setVisibility(View.VISIBLE);
            getMinusIconRight().setVisibility(View.VISIBLE);
            getPlusIconLeft().setVisibility(View.GONE);
            getPlusIconRight().setVisibility(View.GONE);
        }

        private void contractTitle() {
            getMinusIconLeft().setVisibility(View.GONE);
            getMinusIconRight().setVisibility(View.GONE);
            getPlusIconLeft().setVisibility(View.VISIBLE);
            getPlusIconRight().setVisibility(View.VISIBLE);
        }
    }

//-------------------------------------------Store Items--------------------------------------------

    private static class SortByStoreItemRVH extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {

        private View view;
        private Context context;
        private Shopping shopping;
        private FullInventoryRVA adapter;
        private ItemData itemData;
        private StoreData storeData;
        private DBStatusHelper dbStatusHelper;
        private DBStoreHelper dbStoreHelper;

        private Button triangleRight;
        private Button triangleDown;
        private LinearLayout itemSmall;
        private LinearLayout itemLarge;
        private TextView itemSmallName;
        private TextView itemLargeName;
        private TextView itemSmallInStock;
        private TextView itemSmallNeeded;
        private TextView itemSmallPaused;
        private TextView itemLargeInStock;
        private TextView itemLargeNeeded;
        private TextView itemLargePaused;
        private TextView itemLargeBrand;
        private TextView itemLargeBrandLabel;
        private TextView itemLargeCategory;
        private TextView itemLargeCategoryLabel;
        private TextView itemLargeStore;
        private TextView itemLargeStoreLabel;

        private final long doubleClickTimeout = 350;
        private long lastClickTime = 0;

        private SortByStoreItemRVH(View view, Context context, Shopping shopping, FullInventoryRVA adapter,
                                  ItemData itemData, StoreData storeData, DBStatusHelper dbStatus, DBStoreHelper dbStore) {

            super(view);
            setView(view);
            setContext(context);
            setShopping(shopping);
            setAdapter(adapter);
            setItemData(itemData);
            setStoreData(storeData);
            setDbStatusHelper(dbStatus);
            setDbStoreHelper(dbStore);

            setTriangleRight(getView().findViewById(R.id.triangleButtonRight));
            setTriangleDown(getView().findViewById(R.id.triangleButtonDown));
            setItemSmall(getView().findViewById(R.id.itemSmall));
            setItemLarge(getView().findViewById(R.id.itemLarge));
            setItemSmallName(getView().findViewById(R.id.itemSmallName));
            setItemLargeName(getView().findViewById(R.id.itemLargeName));
            setItemSmallInStock(getView().findViewById(R.id.itemSmallInStock));
            setItemSmallNeeded(getView().findViewById(R.id.itemSmallNeeded));
            setItemSmallPaused(getView().findViewById(R.id.itemSmallPaused));
            setItemLargeInStock(getView().findViewById(R.id.itemLargeInStock));
            setItemLargeNeeded(getView().findViewById(R.id.itemLargeNeeded));
            setItemLargePaused(getView().findViewById(R.id.itemLargePaused));
            setItemLargeBrand(getView().findViewById(R.id.itemLargeBrand));
            setItemLargeBrandLabel(getView().findViewById(R.id.itemLargeBrandLabel));
            setItemLargeCategory(getView().findViewById(R.id.itemLargeCategory));
            setItemLargeCategoryLabel(getView().findViewById(R.id.itemLargeCategoryLabel));
            setItemLargeStore(getView().findViewById(R.id.itemLargeStore));
            setItemLargeStoreLabel(getView().findViewById(R.id.itemLargeStoreLabel));

            getTriangleRight().setOnClickListener(getThis());
            getTriangleDown().setOnClickListener(getThis());
            getItemSmall().setOnClickListener(getThis());
            getItemLarge().setOnClickListener(getThis());
            getItemSmallName().setOnClickListener(getThis());
            getItemLargeName().setOnClickListener(getThis());
            getItemSmallInStock().setOnClickListener(getThis());
            getItemSmallNeeded().setOnClickListener(getThis());
            getItemSmallPaused().setOnClickListener(getThis());
            getItemLargeInStock().setOnClickListener(getThis());
            getItemLargeNeeded().setOnClickListener(getThis());
            getItemLargePaused().setOnClickListener(getThis());
            getItemLargeBrand().setOnClickListener(getThis());
            getItemLargeBrandLabel().setOnClickListener(getThis());
            getItemLargeCategory().setOnClickListener(getThis());
            getItemLargeCategoryLabel().setOnClickListener(getThis());
            getItemLargeStore().setOnClickListener(getThis());
            getItemLargeStoreLabel().setOnClickListener(getThis());

            getTriangleRight().setOnLongClickListener(getThis());
            getTriangleDown().setOnLongClickListener(getThis());
            getItemSmall().setOnLongClickListener(getThis());
            getItemLarge().setOnLongClickListener(getThis());
            getItemSmallName().setOnLongClickListener(getThis());
            getItemLargeName().setOnLongClickListener(getThis());
            getItemSmallInStock().setOnLongClickListener(getThis());
            getItemSmallNeeded().setOnLongClickListener(getThis());
            getItemSmallPaused().setOnLongClickListener(getThis());
            getItemLargeInStock().setOnLongClickListener(getThis());
            getItemLargeNeeded().setOnLongClickListener(getThis());
            getItemLargePaused().setOnLongClickListener(getThis());
            getItemLargeBrand().setOnLongClickListener(getThis());
            getItemLargeBrandLabel().setOnLongClickListener(getThis());
            getItemLargeCategory().setOnLongClickListener(getThis());
            getItemLargeCategoryLabel().setOnLongClickListener(getThis());
            getItemLargeStore().setOnLongClickListener(getThis());
            getItemLargeStoreLabel().setOnLongClickListener(getThis());
        }

        private SortByStoreItemRVH getThis() {
            return this;
        }

        private View getView() {
            return view;
        }

        public void setView(View view) {
            getThis().view = view;
        }

        private Context getContext() {
            return context;
        }

        private void setContext(Context context) {
            getThis().context = context;
        }

        private Shopping getShopping() {
            return shopping;
        }

        private void setShopping(Shopping shopping) {
            getThis().shopping = shopping;
        }

        private FullInventoryRVA getAdapter() {
            return adapter;
        }

        private void setAdapter(FullInventoryRVA adapter) {
            getThis().adapter = adapter;
        }

        private ItemData getItemData() {
            return itemData;
        }

        private void setItemData(ItemData itemData) {
            getThis().itemData = itemData;
        }

        private StoreData getStoreData() {
            return storeData;
        }

        private void setStoreData(StoreData storeData) {
            getThis().storeData = storeData;
        }

        private DBStatusHelper getDbStatusHelper() {
            return dbStatusHelper;
        }

        private void setDbStatusHelper(DBStatusHelper dbStatusHelper) {
            getThis().dbStatusHelper = dbStatusHelper;
        }

        private DBStoreHelper getDbStoreHelper() {
            return dbStoreHelper;
        }

        private void setDbStoreHelper(DBStoreHelper dbStoreHelper) {
            getThis().dbStoreHelper = dbStoreHelper;
        }

        private Button getTriangleRight() {
            return triangleRight;
        }

        private void setTriangleRight(Button triangleRight) {
            getThis().triangleRight = triangleRight;
        }

        private Button getTriangleDown() {
            return triangleDown;
        }

        private void setTriangleDown(Button triangleDown) {
            getThis().triangleDown = triangleDown;
        }

        private LinearLayout getItemSmall() {
            return itemSmall;
        }

        private void setItemSmall(LinearLayout itemSmall) {
            getThis().itemSmall = itemSmall;
        }

        private LinearLayout getItemLarge() {
            return itemLarge;
        }

        private void setItemLarge(LinearLayout itemLarge) {
            getThis().itemLarge = itemLarge;
        }

        private TextView getItemSmallName() {
            return itemSmallName;
        }

        private void setItemSmallName(TextView itemSmallName) {
            getThis().itemSmallName = itemSmallName;
        }

        private TextView getItemLargeName() {
            return itemLargeName;
        }

        private void setItemLargeName(TextView itemLargeName) {
            getThis().itemLargeName = itemLargeName;
        }

        private TextView getItemSmallInStock() {
            return itemSmallInStock;
        }

        private void setItemSmallInStock(TextView itemSmallInStock) {
            getThis().itemSmallInStock = itemSmallInStock;
        }

        private TextView getItemSmallNeeded() {
            return itemSmallNeeded;
        }

        private void setItemSmallNeeded(TextView itemSmallNeeded) {
            getThis().itemSmallNeeded = itemSmallNeeded;
        }

        private TextView getItemSmallPaused() {
            return itemSmallPaused;
        }

        private void setItemSmallPaused(TextView itemSmallPaused) {
            getThis().itemSmallPaused = itemSmallPaused;
        }

        private TextView getItemLargeInStock() {
            return itemLargeInStock;
        }

        private void setItemLargeInStock(TextView itemLargeInStock) {
            getThis().itemLargeInStock = itemLargeInStock;
        }

        private TextView getItemLargeNeeded() {
            return itemLargeNeeded;
        }

        private void setItemLargeNeeded(TextView itemLargeNeeded) {
            getThis().itemLargeNeeded = itemLargeNeeded;
        }

        private TextView getItemLargePaused() {
            return itemLargePaused;
        }

        private void setItemLargePaused(TextView itemLargePaused) {
            getThis().itemLargePaused = itemLargePaused;
        }

        private TextView getItemLargeBrand() {
            return itemLargeBrand;
        }

        private void setItemLargeBrand(TextView itemLargeBrand) {
            getThis().itemLargeBrand = itemLargeBrand;
        }

        private TextView getItemLargeBrandLabel() {
            return itemLargeBrandLabel;
        }

        private void setItemLargeBrandLabel(TextView itemLargeBrandLabel) {
            getThis().itemLargeBrandLabel = itemLargeBrandLabel;
        }

        private TextView getItemLargeCategory() {
            return itemLargeCategory;
        }

        private void setItemLargeCategory(TextView itemLargeCategory) {
            getThis().itemLargeCategory = itemLargeCategory;
        }

        private TextView getItemLargeCategoryLabel() {
            return itemLargeCategoryLabel;
        }

        private void setItemLargeCategoryLabel(TextView itemLargeCategoryLabel) {
            getThis().itemLargeCategoryLabel = itemLargeCategoryLabel;
        }

        private TextView getItemLargeStore() {
            return itemLargeStore;
        }

        private void setItemLargeStore(TextView itemLargeStore) {
            getThis().itemLargeStore = itemLargeStore;
        }

        private TextView getItemLargeStoreLabel() {
            return itemLargeStoreLabel;
        }

        private void setItemLargeStoreLabel(TextView itemLargeStoreLabel) {
            getThis().itemLargeStoreLabel = itemLargeStoreLabel;
        }

        private long getDoubleClickTimeout() {
            return doubleClickTimeout;
        }

        private long getLastClickTime() {
            return lastClickTime;
        }

        private void setLastClickTime(long lastClickTime) {
            getThis().lastClickTime = lastClickTime;
        }

        private void selectOrUnselectItem(int position) {

            String store;
            Item thisItem = null;
            boolean isTitle = false;
            int adjustedPosition;

            if (position < 0) return;
            if (position == 0) {
                isTitle = true;
            } else {
                int index = 0;
                adjustedPosition = position;
                for (int i = 0; i < getStoreData().getStoreList().size(); i++) {
                    store = getStoreData().getStoreList().get(i);
                    int numItemsInStore;
                    if (getItemData().getStoreMap().get(store) == null) {
                        numItemsInStore = 0;
                    } else {
                        numItemsInStore = getItemData().getStoreMap().get(store).getStoreItemsList().size();
                    }
                    index += numItemsInStore;
                    adjustedPosition--;
                    if (index == adjustedPosition) {
                        isTitle = true;
                        break;
                    } else if (index >= adjustedPosition) {
                        isTitle = false;
                        thisItem = getItemData().getStoreMap().get(store).getStoreItemsList().get(numItemsInStore - index + adjustedPosition);
                        break;
                    }
                }
            }

            if (!isTitle) {

                if (thisItem == null || thisItem.getStatus() == null) return;

                if (thisItem.getStatus().isSelectedInInventory() || thisItem == getShopping().getSelectedItemInInventory()) {
                    // selected item is this item
                    thisItem.getStatus().setAsUnselectedInInventory();
                    getItemSmall().setBackgroundResource(R.drawable.list_outline_unselected);
                    getItemLarge().setBackgroundResource(R.drawable.list_outline_unselected);

                    getShopping().setItemIsSelectedInInventory(false);
                    getShopping().setSelectedItemInInventory(null);
                } else {
                    if (getShopping().itemIsSelectedInInventory()) {
                        // selected item is another item
                        int currentlySelected = getShopping().getSelectedItemPositionInInventory();
                        thisItem.getStatus().setAsSelectedInInventory();
                        getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
                        getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);

                        getShopping().setSelectedItemPositionInInventory(position);
                        getShopping().setItemIsSelectedInInventory(true);
                        getShopping().setSelectedItemInInventory(thisItem);

                        Item lastItem = getItemWithStores(currentlySelected);
                        lastItem.getStatus().setAsUnselectedInInventory();
                        getAdapter().notifyItemChanged(currentlySelected);

                    } else {
                        // nothing is selected
                        thisItem.getStatus().setAsSelectedInInventory();
                        getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
                        getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);

                        getShopping().setSelectedItemPositionInInventory(position);
                        getShopping().setItemIsSelectedInInventory(true);
                        getShopping().setSelectedItemInInventory(thisItem);
                    }
                }
            }
        }

        private Item getItemWithStores(int position) {

            String store;
            Item thisItem = null;
            int adjustedPosition;

            int index = 0;
            adjustedPosition = position;
            for (int i = 0; i < getStoreData().getStoreList().size(); i++) {
                store = getStoreData().getStoreList().get(i);
                int numItemsInStore;
                if (getItemData().getStoreMap().get(store) == null) {
                    numItemsInStore = 0;
                } else {
                    numItemsInStore = getItemData().getStoreMap().get(store).getStoreItemsList().size();
                }
                index += numItemsInStore;
                adjustedPosition--;
                if (index == adjustedPosition) {
                    break;
                } else if (index >= adjustedPosition && adjustedPosition >= 0) {
                    thisItem = getItemData().getStoreMap().get(store).getStoreItemsList().get(numItemsInStore - index + adjustedPosition);
                    break;
                }
            }
            return thisItem;
        }

        public boolean onLongClick(View v) {
            onDoubleClick(v);
            return true;
        }

        public void onClick(View v) {
            long clickTime = SystemClock.uptimeMillis();
            if (clickTime - getLastClickTime() < getDoubleClickTimeout()) {
                int id = v.getId();
                if (id == getItemSmallInStock().getId() || id == getItemLargeInStock().getId() ||
                        id == getItemSmallNeeded().getId() || id == getItemLargeNeeded().getId() ||
                        id == getItemSmallPaused().getId() || id == getItemLargePaused().getId()) {
                    return;
                }
                onDoubleClick(v);
            } else {
                onSingleClick(v);
            }
            setLastClickTime(clickTime);
        }

        private void onDoubleClick(View v) {

            int position = getBindingAdapterPosition();
            if (position == RecyclerView.NO_POSITION) return;
            if (position == 0) return;

            String store;
            Item thisItem = null;
            int adjustedPosition;

            int index = 0;
            adjustedPosition = position;
            for (int i = 0; i < getStoreData().getStoreList().size(); i++) {
                store = getStoreData().getStoreList().get(i);
                int numItemsInStore;
                if (getItemData().getStoreMap().get(store) == null) {
                    numItemsInStore = 0;
                } else {
                    numItemsInStore = getItemData().getStoreMap().get(store).getStoreItemsList().size();
                }
                index += numItemsInStore;
                adjustedPosition--;
                if (index == adjustedPosition) {
                    break;
                } else if (index >= adjustedPosition && adjustedPosition >= 0) {
                    thisItem = getItemData().getStoreMap().get(store).getStoreItemsList().get(numItemsInStore - index + adjustedPosition);
                    break;
                }
            }
            getShopping().setPictureDialogInInventory(true);
            getShopping().setPictureDialogInSearchResults(false);
            getShopping().setPictureDialogInIndividualCategories(false);
            getShopping().setPictureDialogInIndividualStores(false);
            getShopping().setPictureDialogInShoppingList(false);
            if (thisItem != null) getShopping().showPictureDialog(thisItem);
        }

        private void onSingleClick(View v) {

            int id = v.getId();
            int position = getBindingAdapterPosition();
            if (position == RecyclerView.NO_POSITION) return;

            String store;
            Item thisItem = null;
            boolean isTitle = false;
            int adjustedPosition;

            if (position == 0) {
                isTitle = true;
            } else {
                int index = 0;
                adjustedPosition = position;
                for (int i = 0; i < getStoreData().getStoreList().size(); i++) {
                    store = getStoreData().getStoreList().get(i);
                    int numItemsInStore;
                    if (getItemData().getStoreMap().get(store) == null) {
                        numItemsInStore = 0;
                    } else {
                        numItemsInStore = getItemData().getStoreMap().get(store).getStoreItemsList().size();
                    }
                    index += numItemsInStore;
                    adjustedPosition--;
                    if (index == adjustedPosition) {
                        isTitle = true;
                        break;
                    } else if (index >= adjustedPosition && adjustedPosition >= 0) {
                        isTitle = false;
                        thisItem = getItemData().getStoreMap().get(store).getStoreItemsList().get(numItemsInStore - index + adjustedPosition);
                        break;
                    }
                }
            }

            if (!isTitle && thisItem != null) {

                if (id == getItemSmallName().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getItemLargeName().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getItemLargeBrandLabel().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getItemLargeBrand().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getItemLargeCategoryLabel().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getItemLargeCategory().getId()) {
                    selectOrUnselectItem(position);
                } else if (id == getTriangleRight().getId()) {
                    if (getTriangleRight().getVisibility() == View.VISIBLE && getTriangleDown().getVisibility() == View.GONE) {
                        getTriangleRight().setVisibility(View.GONE);
                        getTriangleDown().setVisibility(View.VISIBLE);
                        getItemSmall().setVisibility(View.GONE);
                        getItemLarge().setVisibility(View.VISIBLE);
                        thisItem.getStatus().setAsExpandedInShoppingList();
                    }
                } else if (id == getTriangleDown().getId()) {
                    if (getTriangleDown().getVisibility() == View.VISIBLE && getTriangleRight().getVisibility() == View.GONE) {
                        getTriangleDown().setVisibility(View.GONE);
                        getTriangleRight().setVisibility(View.VISIBLE);
                        getItemLarge().setVisibility(View.GONE);
                        getItemSmall().setVisibility(View.VISIBLE);
                        thisItem.getStatus().setAsContractedInShoppingList();
                    }

                } else if (id == getItemSmallInStock().getId()) {
                    if (getItemSmallInStock().getVisibility() == View.VISIBLE) {
                        getItemSmallInStock().setVisibility(View.GONE);
                        getItemLargeInStock().setVisibility(View.GONE);
                        getItemSmallPaused().setVisibility(View.GONE);
                        getItemLargePaused().setVisibility(View.GONE);
                        getItemSmallNeeded().setVisibility(View.VISIBLE);
                        getItemLargeNeeded().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsNeeded();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.needed), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisStore = thisItem.getStore().toString();
                        int numItemsInStock = getShopping().getStoreData().getStoreViewInStockMap().get(thisStore);
                        int numItemsNeeded = getShopping().getStoreData().getStoreViewNeededMap().get(thisStore);
                        int numItemsPaused = getShopping().getStoreData().getStoreViewPausedMap().get(thisStore);
                        int numItemsViewAll = getShopping().getStoreData().getStoreViewAllMap().get(thisStore);
                        getDbStoreHelper().setStoreViews(thisStore, numItemsViewAll, (numItemsInStock - 1), (numItemsNeeded + 1), numItemsPaused);
                        getShopping().updateStoreData();
                    }
                } else if (id == getItemSmallNeeded().getId()) {
                    if (getItemSmallNeeded().getVisibility() == View.VISIBLE) {
                        getItemSmallNeeded().setVisibility(View.GONE);
                        getItemLargeNeeded().setVisibility(View.GONE);
                        getItemSmallInStock().setVisibility(View.GONE);
                        getItemLargeInStock().setVisibility(View.GONE);
                        getItemSmallPaused().setVisibility(View.VISIBLE);
                        getItemLargePaused().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsPaused();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.paused), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisStore = thisItem.getStore().toString();
                        int numItemsInStock = getShopping().getStoreData().getStoreViewInStockMap().get(thisStore);
                        int numItemsNeeded = getShopping().getStoreData().getStoreViewNeededMap().get(thisStore);
                        int numItemsPaused = getShopping().getStoreData().getStoreViewPausedMap().get(thisStore);
                        int numItemsViewAll = getShopping().getStoreData().getStoreViewAllMap().get(thisStore);
                        getDbStoreHelper().setStoreViews(thisStore, numItemsViewAll, numItemsInStock, (numItemsNeeded - 1), (numItemsPaused + 1));
                        getShopping().updateStoreData();
                    }
                } else if (id == getItemSmallPaused().getId()) {
                    if (getItemSmallPaused().getVisibility() == View.VISIBLE) {
                        getItemSmallPaused().setVisibility(View.GONE);
                        getItemLargePaused().setVisibility(View.GONE);
                        getItemSmallNeeded().setVisibility(View.GONE);
                        getItemLargeNeeded().setVisibility(View.GONE);
                        getItemSmallInStock().setVisibility(View.VISIBLE);
                        getItemLargeInStock().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsInStock();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.instock), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisStore = thisItem.getStore().toString();
                        int numItemsInStock = getShopping().getStoreData().getStoreViewInStockMap().get(thisStore);
                        int numItemsNeeded = getShopping().getStoreData().getStoreViewNeededMap().get(thisStore);
                        int numItemsPaused = getShopping().getStoreData().getStoreViewPausedMap().get(thisStore);
                        int numItemsViewAll = getShopping().getStoreData().getStoreViewAllMap().get(thisStore);
                        getDbStoreHelper().setStoreViews(thisStore, numItemsViewAll, (numItemsInStock + 1), numItemsNeeded, (numItemsPaused - 1));
                        getShopping().updateStoreData();
                    }
                } else if (id == getItemLargeInStock().getId()) {
                    if (getItemLargeInStock().getVisibility() == View.VISIBLE) {
                        getItemLargeInStock().setVisibility(View.GONE);
                        getItemSmallInStock().setVisibility(View.GONE);
                        getItemLargePaused().setVisibility(View.GONE);
                        getItemSmallPaused().setVisibility(View.GONE);
                        getItemLargeNeeded().setVisibility(View.VISIBLE);
                        getItemSmallNeeded().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsNeeded();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.needed), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisStore = thisItem.getStore().toString();
                        int numItemsInStock = getShopping().getStoreData().getStoreViewInStockMap().get(thisStore);
                        int numItemsNeeded = getShopping().getStoreData().getStoreViewNeededMap().get(thisStore);
                        int numItemsPaused = getShopping().getStoreData().getStoreViewPausedMap().get(thisStore);
                        int numItemsViewAll = getShopping().getStoreData().getStoreViewAllMap().get(thisStore);
                        getDbStoreHelper().setStoreViews(thisStore, numItemsViewAll, (numItemsInStock - 1), (numItemsNeeded + 1), numItemsPaused);
                        getShopping().updateStoreData();
                    }
                } else if (id == getItemLargeNeeded().getId()) {
                    if (getItemLargeNeeded().getVisibility() == View.VISIBLE) {
                        getItemLargeNeeded().setVisibility(View.GONE);
                        getItemSmallNeeded().setVisibility(View.GONE);
                        getItemLargeInStock().setVisibility(View.GONE);
                        getItemSmallInStock().setVisibility(View.GONE);
                        getItemLargePaused().setVisibility(View.VISIBLE);
                        getItemSmallPaused().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsPaused();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.paused), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisStore = thisItem.getStore().toString();
                        int numItemsInStock = getShopping().getStoreData().getStoreViewInStockMap().get(thisStore);
                        int numItemsNeeded = getShopping().getStoreData().getStoreViewNeededMap().get(thisStore);
                        int numItemsPaused = getShopping().getStoreData().getStoreViewPausedMap().get(thisStore);
                        int numItemsViewAll = getShopping().getStoreData().getStoreViewAllMap().get(thisStore);
                        getDbStoreHelper().setStoreViews(thisStore, numItemsViewAll, numItemsInStock, (numItemsNeeded - 1), (numItemsPaused + 1));
                        getShopping().updateStoreData();
                    }
                } else if (id == getItemLargePaused().getId()) {
                    if (getItemLargePaused().getVisibility() == View.VISIBLE) {
                        getItemLargePaused().setVisibility(View.GONE);
                        getItemSmallPaused().setVisibility(View.GONE);
                        getItemLargeNeeded().setVisibility(View.GONE);
                        getItemSmallNeeded().setVisibility(View.GONE);
                        getItemLargeInStock().setVisibility(View.VISIBLE);
                        getItemSmallInStock().setVisibility(View.VISIBLE);

                        thisItem.getStatus().setAsInStock();
                        getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.instock), getContext().getString(R.string.unchecked));
                        getShopping().updateStatusData();

                        String thisStore = thisItem.getStore().toString();
                        int numItemsInStock = getShopping().getStoreData().getStoreViewInStockMap().get(thisStore);
                        int numItemsNeeded = getShopping().getStoreData().getStoreViewNeededMap().get(thisStore);
                        int numItemsPaused = getShopping().getStoreData().getStoreViewPausedMap().get(thisStore);
                        int numItemsViewAll = getShopping().getStoreData().getStoreViewAllMap().get(thisStore);
                        getDbStoreHelper().setStoreViews(thisStore, numItemsViewAll, numItemsInStock + 1, numItemsNeeded, numItemsPaused - 1);
                        getShopping().updateStoreData();
                    }
                }
            }
        }
    }

//--------------------------------------No Items (store)-----------------------------------------

    private static class SortByStoreNoItemsRVH extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {

        private View view;
        private Context context;
        private Shopping shopping;

//---------------------------------------Alphabetical Items-----------------------------------------

    private static class SortAlphabeticalItemRVH extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {

        private View view;
        private Context context;
        private Shopping shopping;
        private FullInventoryRVA adapter;
        private ItemData itemData;
        private DBStatusHelper dbStatusHelper;

        private Button triangleRight;
        private Button triangleDown;
        private LinearLayout itemSmall;
        private LinearLayout itemLarge;
        private TextView itemSmallName;
        private TextView itemLargeName;
        private TextView itemSmallInStock;
        private TextView itemSmallNeeded;
        private TextView itemSmallPaused;
        private TextView itemLargeInStock;
        private TextView itemLargeNeeded;
        private TextView itemLargePaused;
        private TextView itemLargeBrand;
        private TextView itemLargeBrandLabel;
        private TextView itemLargeCategory;
        private TextView itemLargeCategoryLabel;
        private TextView itemLargeStore;
        private TextView itemLargeStoreLabel;

        private final long doubleClickTimeout = 350;
        private long lastClickTime = 0;

        private SortAlphabeticalItemRVH(View view, Context context, Shopping shopping, FullInventoryRVA adapter, ItemData itemData, DBStatusHelper dbStatus) {

            super(view);
            setView(view);
            setShopping(shopping);
            setContext(context);
            setAdapter(adapter);
            setItemData(itemData);
            setDbStatusHelper(dbStatus);

            setTriangleRight(getView().findViewById(R.id.triangleButtonRight));
            setTriangleDown(getView().findViewById(R.id.triangleButtonDown));
            setItemSmall(getView().findViewById(R.id.itemSmall));
            setItemLarge(getView().findViewById(R.id.itemLarge));
            setItemSmallName(getView().findViewById(R.id.itemSmallName));
            setItemLargeName(getView().findViewById(R.id.itemLargeName));
            setItemSmallInStock(getView().findViewById(R.id.itemSmallInStock));
            setItemSmallNeeded(getView().findViewById(R.id.itemSmallNeeded));
            setItemSmallPaused(getView().findViewById(R.id.itemSmallPaused));
            setItemLargeInStock(getView().findViewById(R.id.itemLargeInStock));
            setItemLargeNeeded(getView().findViewById(R.id.itemLargeNeeded));
            setItemLargePaused(getView().findViewById(R.id.itemLargePaused));
            setItemLargeBrand(getView().findViewById(R.id.itemLargeBrand));
            setItemLargeBrandLabel(getView().findViewById(R.id.itemLargeBrandLabel));
            setItemLargeCategory(getView().findViewById(R.id.itemLargeCategory));
            setItemLargeCategoryLabel(getView().findViewById(R.id.itemLargeCategoryLabel));
            setItemLargeStore(getView().findViewById(R.id.itemLargeStore));
            setItemLargeStoreLabel(getView().findViewById(R.id.itemLargeStoreLabel));

            getTriangleRight().setOnClickListener(getThis());
            getTriangleDown().setOnClickListener(getThis());
            getItemSmall().setOnClickListener(getThis());
            getItemLarge().setOnClickListener(getThis());
            getItemSmallName().setOnClickListener(getThis());
            getItemLargeName().setOnClickListener(getThis());
            getItemSmallInStock().setOnClickListener(getThis());
            getItemSmallNeeded().setOnClickListener(getThis());
            getItemSmallPaused().setOnClickListener(getThis());
            getItemLargeInStock().setOnClickListener(getThis());
            getItemLargeNeeded().setOnClickListener(getThis());
            getItemLargePaused().setOnClickListener(getThis());
            getItemLargeBrand().setOnClickListener(getThis());
            getItemLargeBrandLabel().setOnClickListener(getThis());
            getItemLargeCategory().setOnClickListener(getThis());
            getItemLargeCategoryLabel().setOnClickListener(getThis());
            getItemLargeStore().setOnClickListener(getThis());
            getItemLargeStoreLabel().setOnClickListener(getThis());

            getTriangleRight().setOnLongClickListener(getThis());
            getTriangleDown().setOnLongClickListener(getThis());
            getItemSmall().setOnLongClickListener(getThis());
            getItemLarge().setOnLongClickListener(getThis());
            getItemSmallName().setOnLongClickListener(getThis());
            getItemLargeName().setOnLongClickListener(getThis());
            getItemSmallInStock().setOnLongClickListener(getThis());
            getItemSmallNeeded().setOnLongClickListener(getThis());
            getItemSmallPaused().setOnLongClickListener(getThis());
            getItemLargeInStock().setOnLongClickListener(getThis());
            getItemLargeNeeded().setOnLongClickListener(getThis());
            getItemLargePaused().setOnLongClickListener(getThis());
            getItemLargeBrand().setOnLongClickListener(getThis());
            getItemLargeBrandLabel().setOnLongClickListener(getThis());
            getItemLargeCategory().setOnLongClickListener(getThis());
            getItemLargeCategoryLabel().setOnLongClickListener(getThis());
            getItemLargeStore().setOnLongClickListener(getThis());
            getItemLargeStoreLabel().setOnLongClickListener(getThis());
        }

        private SortAlphabeticalItemRVH getThis() {
            return this;
        }

        private View getView() {
            return view;
        }

        public void setView(View view) {
            getThis().view = view;
        }

        private Context getContext() {
            return context;
        }

        private void setContext(Context context) {
            getThis().context = context;
        }

        private Shopping getShopping() {
            return shopping;
        }

        private void setShopping(Shopping shopping) {
            getThis().shopping = shopping;
        }

        private FullInventoryRVA getAdapter() {
            return adapter;
        }

        private void setAdapter(FullInventoryRVA adapter) {
            getThis().adapter = adapter;
        }

        private ItemData getItemData() {
            return itemData;
        }

        private void setItemData(ItemData itemData) {
            getThis().itemData = itemData;
        }

        private DBStatusHelper getDbStatusHelper() {
            return dbStatusHelper;
        }

        private void setDbStatusHelper(DBStatusHelper dbStatusHelper) {
            getThis().dbStatusHelper = dbStatusHelper;
        }

        private Button getTriangleRight() {
            return triangleRight;
        }

        private void setTriangleRight(Button triangleRight) {
            getThis().triangleRight = triangleRight;
        }

        private Button getTriangleDown() {
            return triangleDown;
        }

        private void setTriangleDown(Button triangleDown) {
            getThis().triangleDown = triangleDown;
        }

        private LinearLayout getItemSmall() {
            return itemSmall;
        }

        private void setItemSmall(LinearLayout itemSmall) {
            getThis().itemSmall = itemSmall;
        }

        private LinearLayout getItemLarge() {
            return itemLarge;
        }

        private void setItemLarge(LinearLayout itemLarge) {
            getThis().itemLarge = itemLarge;
        }

        private TextView getItemSmallName() {
            return itemSmallName;
        }

        private void setItemSmallName(TextView itemSmallName) {
            getThis().itemSmallName = itemSmallName;
        }

        private TextView getItemLargeName() {
            return itemLargeName;
        }

        private void setItemLargeName(TextView itemLargeName) {
            getThis().itemLargeName = itemLargeName;
        }

        private TextView getItemSmallInStock() {
            return itemSmallInStock;
        }

        private void setItemSmallInStock(TextView itemSmallInStock) {
            getThis().itemSmallInStock = itemSmallInStock;
        }

        private TextView getItemSmallNeeded() {
            return itemSmallNeeded;
        }

        private void setItemSmallNeeded(TextView itemSmallNeeded) {
            getThis().itemSmallNeeded = itemSmallNeeded;
        }

        private TextView getItemSmallPaused() {
            return itemSmallPaused;
        }

        private void setItemSmallPaused(TextView itemSmallPaused) {
            getThis().itemSmallPaused = itemSmallPaused;
        }

        private TextView getItemLargeInStock() {
            return itemLargeInStock;
        }

        private void setItemLargeInStock(TextView itemLargeInStock) {
            getThis().itemLargeInStock = itemLargeInStock;
        }

        private TextView getItemLargeNeeded() {
            return itemLargeNeeded;
        }

        private void setItemLargeNeeded(TextView itemLargeNeeded) {
            getThis().itemLargeNeeded = itemLargeNeeded;
        }

        private TextView getItemLargePaused() {
            return itemLargePaused;
        }

        private void setItemLargePaused(TextView itemLargePaused) {
            getThis().itemLargePaused = itemLargePaused;
        }

        private TextView getItemLargeBrand() {
            return itemLargeBrand;
        }

        private void setItemLargeBrand(TextView itemLargeBrand) {
            getThis().itemLargeBrand = itemLargeBrand;
        }

        private TextView getItemLargeBrandLabel() {
            return itemLargeBrandLabel;
        }

        private void setItemLargeBrandLabel(TextView itemLargeBrandLabel) {
            getThis().itemLargeBrandLabel = itemLargeBrandLabel;
        }

        private TextView getItemLargeCategory() {
            return itemLargeCategory;
        }

        private void setItemLargeCategory(TextView itemLargeCategory) {
            getThis().itemLargeCategory = itemLargeCategory;
        }

        private TextView getItemLargeCategoryLabel() {
            return itemLargeCategoryLabel;
        }

        private void setItemLargeCategoryLabel(TextView itemLargeCategoryLabel) {
            getThis().itemLargeCategoryLabel = itemLargeCategoryLabel;
        }

        private TextView getItemLargeStore() {
            return itemLargeStore;
        }

        private void setItemLargeStore(TextView itemLargeStore) {
            getThis().itemLargeStore = itemLargeStore;
        }

        private TextView getItemLargeStoreLabel() {
            return itemLargeStoreLabel;
        }

        private void setItemLargeStoreLabel(TextView itemLargeStoreLabel) {
            getThis().itemLargeStoreLabel = itemLargeStoreLabel;
        }

        private long getDoubleClickTimeout() {
            return getThis().doubleClickTimeout;
        }

        private long getLastClickTime() {
            return lastClickTime;
        }

        private void setLastClickTime(long lastClickTime) {
            getThis().lastClickTime = lastClickTime;
        }

        private void selectOrUnselectItem(int position) {

            if (position < 0 || position >= getItemData().getItemListAZ().size()) return;
            Item thisItem = getItemData().getItemListAZ().get(position);

            if (thisItem == null || thisItem.getStatus() == null) return;

            if (thisItem.getStatus().isSelectedInInventory() || thisItem == getShopping().getSelectedItemInInventory()) {
                // selected item is this item
                thisItem.getStatus().setAsUnselectedInInventory();
                getItemSmall().setBackgroundResource(R.drawable.list_outline_unselected);
                getItemLarge().setBackgroundResource(R.drawable.list_outline_unselected);

                getShopping().setItemIsSelectedInInventory(false);
                getShopping().setSelectedItemInInventory(null);
            } else {
                if (getShopping().itemIsSelectedInInventory()) {
                    // selected item is another item
                    int currentlySelected = getShopping().getSelectedItemPositionInInventory();
                    thisItem.getStatus().setAsSelectedInInventory();
                    getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
                    getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);

                    getShopping().setSelectedItemPositionInInventory(position);
                    getShopping().setItemIsSelectedInInventory(true);
                    getShopping().setSelectedItemInInventory(thisItem);

                    if (currentlySelected >= 0 && currentlySelected < getItemData().getItemListAZ().size()) {
                        Item lastItem = getItemData().getItemListAZ().get(currentlySelected);
                        lastItem.getStatus().setAsUnselectedInInventory();
                        getAdapter().notifyItemChanged(currentlySelected);
                    }

                } else {
                    // nothing is selected
                    thisItem.getStatus().setAsSelectedInInventory();
                    getItemSmall().setBackgroundResource(R.drawable.list_outline_selected);
                    getItemLarge().setBackgroundResource(R.drawable.list_outline_selected);

                    getShopping().setSelectedItemPositionInInventory(position);
                    getShopping().setItemIsSelectedInInventory(true);
                    getShopping().setSelectedItemInInventory(thisItem);
                }
            }
        }

        public boolean onLongClick(View v) {
            onDoubleClick(v);
            return true;
        }

        public void onClick(View v) {
            long clickTime = SystemClock.uptimeMillis();
            if (clickTime - getLastClickTime() < getDoubleClickTimeout()) {
                int id = v.getId();
                if (id == getItemSmallInStock().getId() || id == getItemLargeInStock().getId() ||
                        id == getItemSmallNeeded().getId() || id == getItemLargeNeeded().getId() ||
                        id == getItemSmallPaused().getId() || id == getItemLargePaused().getId()) {
                    return;
                }
                onDoubleClick(v);
            } else {
                onSingleClick(v);
            }
            setLastClickTime(clickTime);
        }

        private void onDoubleClick(View v) {

            int position = getBindingAdapterPosition();
            if (position == RecyclerView.NO_POSITION) return;
            if (position >= getItemData().getItemListAZ().size()) return;

            Item thisItem = getItemData().getItemListAZ().get(position);

            getShopping().setPictureDialogInInventory(true);
            getShopping().setPictureDialogInSearchResults(false);
            getShopping().setPictureDialogInIndividualCategories(false);
            getShopping().setPictureDialogInIndividualStores(false);
            getShopping().setPictureDialogInShoppingList(false);
            if (thisItem != null) getShopping().showPictureDialog(thisItem);

        }

        private void onSingleClick(View v) {

            int id = v.getId();
            int position = getBindingAdapterPosition();
            if (position == RecyclerView.NO_POSITION) return;
            if (position >= getItemData().getItemListAZ().size()) return;

            Item thisItem = getItemData().getItemListAZ().get(position);

            if (id == getItemSmallName().getId()) {
                selectOrUnselectItem(position);
            } else if (id == getItemLargeName().getId()) {
                selectOrUnselectItem(position);
            } else if (id == getItemLargeBrandLabel().getId()) {
                selectOrUnselectItem(position);
            } else if (id == getItemLargeBrand().getId()) {
                selectOrUnselectItem(position);
            } else if (id == getItemLargeCategoryLabel().getId()) {
                selectOrUnselectItem(position);
            } else if (id == getItemLargeCategory().getId()) {
                selectOrUnselectItem(position);
            } else if (id == getItemLargeStoreLabel().getId()) {
                selectOrUnselectItem(position);
            } else if (id == getItemLargeStore().getId()) {
                selectOrUnselectItem(position);
            } else if (id == getTriangleRight().getId()) {
                if (getTriangleRight().getVisibility() == View.VISIBLE && getTriangleDown().getVisibility() == View.GONE) {
                    getTriangleRight().setVisibility(View.GONE);
                    getTriangleDown().setVisibility(View.VISIBLE);
                    getItemSmall().setVisibility(View.GONE);
                    getItemLarge().setVisibility(View.VISIBLE);

                    thisItem.getStatus().setAsExpandedInShoppingList();
                }
            } else if (id == getTriangleDown().getId()) {
                if (getTriangleDown().getVisibility() == View.VISIBLE && getTriangleRight().getVisibility() == View.GONE) {
                    getTriangleDown().setVisibility(View.GONE);
                    getTriangleRight().setVisibility(View.VISIBLE);
                    getItemLarge().setVisibility(View.GONE);
                    getItemSmall().setVisibility(View.VISIBLE);

                    thisItem.getStatus().setAsContractedInShoppingList();
                }
            } else if (id == getItemSmallInStock().getId()) {
                if (getItemSmallInStock().getVisibility() == View.VISIBLE) {
                    getItemSmallInStock().setVisibility(View.GONE);
                    getItemLargeInStock().setVisibility(View.GONE);
                    getItemSmallPaused().setVisibility(View.GONE);
                    getItemLargePaused().setVisibility(View.GONE);
                    getItemSmallNeeded().setVisibility(View.VISIBLE);
                    getItemLargeNeeded().setVisibility(View.VISIBLE);

                    thisItem.getStatus().setAsNeeded();
                    getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.needed), getContext().getString(R.string.unchecked));
                }
            } else if (id == getItemSmallNeeded().getId()) {
                if (getItemSmallNeeded().getVisibility() == View.VISIBLE) {
                    getItemSmallNeeded().setVisibility(View.GONE);
                    getItemLargeNeeded().setVisibility(View.GONE);
                    getItemSmallInStock().setVisibility(View.GONE);
                    getItemLargeInStock().setVisibility(View.GONE);
                    getItemSmallPaused().setVisibility(View.VISIBLE);
                    getItemLargePaused().setVisibility(View.VISIBLE);

                    thisItem.getStatus().setAsPaused();
                    getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.paused), getContext().getString(R.string.unchecked));
                }
            } else if (id == getItemSmallPaused().getId()) {
                if (getItemSmallPaused().getVisibility() == View.VISIBLE) {
                    getItemSmallPaused().setVisibility(View.GONE);
                    getItemLargePaused().setVisibility(View.GONE);
                    getItemSmallNeeded().setVisibility(View.GONE);
                    getItemLargeNeeded().setVisibility(View.GONE);
                    getItemSmallInStock().setVisibility(View.VISIBLE);
                    getItemLargeInStock().setVisibility(View.VISIBLE);

                    thisItem.getStatus().setAsInStock();
                    getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.instock), getContext().getString(R.string.unchecked));
                }
            } else if (id == getItemLargeInStock().getId()) {
                if (getItemLargeInStock().getVisibility() == View.VISIBLE) {
                    getItemLargeInStock().setVisibility(View.GONE);
                    getItemSmallInStock().setVisibility(View.GONE);
                    getItemLargePaused().setVisibility(View.GONE);
                    getItemSmallPaused().setVisibility(View.GONE);
                    getItemLargeNeeded().setVisibility(View.VISIBLE);
                    getItemSmallNeeded().setVisibility(View.VISIBLE);

                    thisItem.getStatus().setAsNeeded();
                    getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.needed), getContext().getString(R.string.unchecked));
                }
            } else if (id == getItemLargeNeeded().getId()) {
                if (getItemLargeNeeded().getVisibility() == View.VISIBLE) {
                    getItemLargeNeeded().setVisibility(View.GONE);
                    getItemSmallNeeded().setVisibility(View.GONE);
                    getItemLargeInStock().setVisibility(View.GONE);
                    getItemSmallInStock().setVisibility(View.GONE);
                    getItemLargePaused().setVisibility(View.VISIBLE);
                    getItemSmallPaused().setVisibility(View.VISIBLE);

                    thisItem.getStatus().setAsPaused();
                    getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.paused), getContext().getString(R.string.unchecked));
                }
            } else if (id == getItemLargePaused().getId()) {
                if (getItemLargePaused().getVisibility() == View.VISIBLE) {
                    getItemLargePaused().setVisibility(View.GONE);
                    getItemSmallPaused().setVisibility(View.GONE);
                    getItemLargeNeeded().setVisibility(View.GONE);
                    getItemSmallNeeded().setVisibility(View.GONE);
                    getItemLargeInStock().setVisibility(View.VISIBLE);
                    getItemSmallInStock().setVisibility(View.VISIBLE);

                    thisItem.getStatus().setAsInStock();
                    getDbStatusHelper().changeStatus(thisItem.getItemName(), getContext().getString(R.string.instock), getContext().getString(R.string.unchecked));
                }
            }
        }
    }
}