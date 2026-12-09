package ryan.android.shopping;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ReorderCategories extends Fragment {

    private View view;
    private Shopping shopping;
    private ItemData itemData;
    private CategoryData categoryData;
    private DBCategoryHelper dbCategoryHelper;

    private ImageView reorderCategoriesButton;
    private boolean reorderOptionsVisible;
    private Button dragAndDrop;
    private Button UpAndDownArrows;
    private Button withNumbers;

    private RecyclerView recyclerView;
    private ReorderCategoriesRVA rvAdapter;
    private Button finishReorderingButton;
    private Button cancelButton;

    public ReorderCategories() {}

    private ReorderCategories getThis() {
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

    private DBCategoryHelper getDbCategoryHelper() {
        return getThis().dbCategoryHelper;
    }

    private void setDbCategoryHelper(DBCategoryHelper dbCategoryHelper) {
        getThis().dbCategoryHelper = dbCategoryHelper;
    }

    private ImageView getReorderCategoriesButton() {
        return getThis().reorderCategoriesButton;
    }

    private void setReorderCategoriesButton(ImageView reorderCategoriesButton) {
        getThis().reorderCategoriesButton = reorderCategoriesButton;
    }

    public boolean reorderOptionsVisible() {
        return getThis().reorderOptionsVisible;
    }

    public void setReorderOptionsVisible(boolean reorderOptionsVisible) {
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

    private ReorderCategoriesRVA getRvAdapter() {
        return getThis().rvAdapter;
    }

    private void setRvAdapter(ReorderCategoriesRVA rvAdapter) {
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

        setView(inflater.inflate(R.layout.reorder_categories, container, false));

        setShopping((Shopping) getActivity());
        setItemData(getShopping().getItemData());
        setCategoryData(getShopping().getCategoryData());
        setDbCategoryHelper(new DBCategoryHelper(getActivity()));

        setReorderOptionsVisible(false);
        setReorderCategoriesButton(getView().findViewById(R.id.reorderCategoriesButton));
        setDragAndDrop(getView().findViewById(R.id.dragAndDrop));
        setUpAndDownArrows(getView().findViewById(R.id.upAndDownArrows));
        setWithNumbers(getView().findViewById(R.id.withNumbers));

        getReorderCategoriesButton().setOnClickListener(new View.OnClickListener() {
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
                getShopping().setReorderCategoryMethod(Shopping.DRAG_AND_DROP);
                getDragAndDrop().setVisibility(View.GONE);
                getUpAndDownArrows().setVisibility(View.GONE);
                getWithNumbers().setVisibility(View.GONE);
                setReorderOptionsVisible(false);
                getRvAdapter().notifyDataSetChanged();
            }
        });

        getUpAndDownArrows().setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                getShopping().setReorderCategoryMethod(Shopping.UP_AND_DOWN_ARROWS);
                getDragAndDrop().setVisibility(View.GONE);
                getUpAndDownArrows().setVisibility(View.GONE);
                getWithNumbers().setVisibility(View.GONE);
                setReorderOptionsVisible(false);
                getRvAdapter().notifyDataSetChanged();
            }
        });

        getWithNumbers().setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                getShopping().setReorderCategoryMethod(Shopping.WITH_NUMBERS);
                getDragAndDrop().setVisibility(View.GONE);
                getUpAndDownArrows().setVisibility(View.GONE);
                getWithNumbers().setVisibility(View.GONE);
                setReorderOptionsVisible(false);
                getRvAdapter().notifyDataSetChanged();
            }
        });

        setRecyclerView(getView().findViewById(R.id.reorderCategoriesRecyclerView));
        getRecyclerView().setHasFixedSize(false);
        getRecyclerView().setLayoutManager(new LinearLayoutManager(getView().getContext()));
        setRvAdapter(new ReorderCategoriesRVA(getView(), getShopping(), getRecyclerView(), getItemData(), getCategoryData(), getDbCategoryHelper()));
        getRecyclerView().setAdapter(getRvAdapter());
        getRecyclerView().getLayoutManager().onRestoreInstanceState(getShopping().getReorderCategoriesViewState());

        getRecyclerView().addItemDecoration(new RecyclerView.ItemDecoration() {
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.top += getResources().getDimensionPixelSize(R.dimen.padding_standard);
                }
            }
        });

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