package ryan.android.shopping;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ReorderItems extends Fragment {

    private View view;
    private Shopping shopping;
    private DBItemHelper dbItemHelper;
    private ItemData itemData;
    private CategoryData categoryData;
    private StoreData storeData;

    private ImageView reorderItemsButton;
    private boolean reorderOptionsVisible;
    private Button dragAndDrop;
    private Button UpAndDownArrows;
    private Button withNumbers;

    private RecyclerView recyclerView;
    private ReorderItemsRVA rvAdapter;
    private Button finishReorderingButton;
    private Button cancelButton;

    public ReorderItems() {}

    private ReorderItems getThis() {
        return this;
    }

    public View getView() {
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

    private DBItemHelper getDbItemHelper() {
        return getThis().dbItemHelper;
    }

    private void setDbItemHelper(DBItemHelper dbItemHelper) {
        getThis().dbItemHelper = dbItemHelper;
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

    private ImageView getReorderItemsButton() {
        return getThis().reorderItemsButton;
    }

    private void setReorderItemsButton(ImageView reorderItemsButton) {
        getThis().reorderItemsButton = reorderItemsButton;
    }

    private boolean reorderOptionsVisible() {
        return getThis().reorderOptionsVisible;
    }

    private void setReorderOptionsVisible(boolean reorderOptionsVisible) {
        getThis().reorderOptionsVisible = reorderOptionsVisible;
    }

    private Button getDragAndDrop() {
        return getThis().dragAndDrop;
    }

    private void setDragAndDrop(Button dragAndDrop) {
        getThis().dragAndDrop = dragAndDrop;
    }

    private Button getUpAndDownArrows() {
        return getThis().UpAndDownArrows;
    }

    private void setUpAndDownArrows(Button upAndDownArrows) {
        getThis().UpAndDownArrows = upAndDownArrows;
    }

    private Button getWithNumbers() {
        return getThis().withNumbers;
    }

    private void setWithNumbers(Button withNumbers) {
        getThis().withNumbers = withNumbers;
    }

    private RecyclerView getRecyclerView() {
        return getThis().recyclerView;
    }

    private void setRecyclerView(RecyclerView recyclerView) {
        getThis().recyclerView = recyclerView;
    }

    private ReorderItemsRVA getRvAdapter() {
        return getThis().rvAdapter;
    }

    private void setRvAdapter(ReorderItemsRVA rvAdapter) {
        getThis().rvAdapter = rvAdapter;
    }

    private Button getFinishReorderingButton() {
        return getThis().finishReorderingButton;
    }

    private void setFinishReorderingButton(Button finishReorderingButton) {
        getThis().finishReorderingButton = finishReorderingButton;
    }

    private Button getCancelButton() {
        return getThis().cancelButton;
    }

    private void setCancelButton(Button cancelButton) {
        getThis().cancelButton = cancelButton;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        setView(inflater.inflate(R.layout.reorder_items, container, false));

        setShopping((Shopping) getActivity());
        setItemData(getShopping().getItemData());
        setCategoryData(getShopping().getCategoryData());
        setStoreData(getShopping().getStoreData());
        setDbItemHelper(new DBItemHelper(getActivity()));

        setReorderOptionsVisible(false);
        setReorderItemsButton(getView().findViewById(R.id.reorderItemsButton));
        setDragAndDrop(getView().findViewById(R.id.dragAndDrop));
        setUpAndDownArrows(getView().findViewById(R.id.upAndDownArrows));
        setWithNumbers(getView().findViewById(R.id.withNumbers));

        getReorderItemsButton().setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (reorderOptionsVisible()) {
                    setReorderOptionsVisible(false);
                    getDragAndDrop().setVisibility(View.GONE);
                    getUpAndDownArrows().setVisibility(View.GONE);
                    getWithNumbers().setVisibility(View.GONE);
                } else {
                    setReorderOptionsVisible(true);
                    getDragAndDrop().setVisibility(View.VISIBLE);
                    getUpAndDownArrows().setVisibility(View.VISIBLE);
                    getWithNumbers().setVisibility(View.VISIBLE);
                }
            }
        });

        getDragAndDrop().setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                getShopping().setReorderStoreMethod(Shopping.DRAG_AND_DROP);
                getDragAndDrop().setVisibility(View.GONE);
                getUpAndDownArrows().setVisibility(View.GONE);
                getWithNumbers().setVisibility(View.GONE);
                setReorderOptionsVisible(false);
                getRvAdapter().notifyDataSetChanged();
            }
        });

        getUpAndDownArrows().setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                getShopping().setReorderStoreMethod(Shopping.UP_AND_DOWN_ARROWS);
                getDragAndDrop().setVisibility(View.GONE);
                getUpAndDownArrows().setVisibility(View.GONE);
                getWithNumbers().setVisibility(View.GONE);
                setReorderOptionsVisible(false);
                getRvAdapter().notifyDataSetChanged();
            }
        });

        getWithNumbers().setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                getShopping().setReorderStoreMethod(Shopping.WITH_NUMBERS);
                getDragAndDrop().setVisibility(View.GONE);
                getUpAndDownArrows().setVisibility(View.GONE);
                getWithNumbers().setVisibility(View.GONE);
                setReorderOptionsVisible(false);
                getRvAdapter().notifyDataSetChanged();
            }
        });

        setRecyclerView(getView().findViewById(R.id.reorderItemsRecyclerView));
        getRecyclerView().setHasFixedSize(false);
        getRecyclerView().setLayoutManager(new LinearLayoutManager(getView().getContext()));
        setRvAdapter(new ReorderItemsRVA(getView(), getShopping(), getContext(), getRecyclerView(), getItemData(), getCategoryData(), getStoreData(), getDbItemHelper()));
        getRecyclerView().setAdapter(getRvAdapter());
        getRecyclerView().getLayoutManager().onRestoreInstanceState(getShopping().getReorderItemsRecyclerViewState());

        setFinishReorderingButton(getView().findViewById(R.id.finishReorderingButton));
        setCancelButton(getView().findViewById(R.id.cancelButton));

        getFinishReorderingButton().setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                getShopping().loadFragment(new FullInventory());
            }
        });

        getCancelButton().setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                getShopping().loadFragment(new FullInventory());
            }
        });

        return getView();
    }

    public void onDestroyView() {
        getRecyclerView().setAdapter(null);
        super.onDestroyView();
    }
}