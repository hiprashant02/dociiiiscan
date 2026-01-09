package zendesk.support.guide;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import zendesk.support.guide.HelpRecyclerViewAdapter;
/* loaded from: classes5.dex */
class SeparatorDecoration extends RecyclerView.n {
    private Drawable divider;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SeparatorDecoration(Drawable drawable) {
        this.divider = drawable;
    }

    private boolean isItemACategory(RecyclerView.e0 e0Var) {
        return e0Var instanceof HelpRecyclerViewAdapter.CategoryViewHolder;
    }

    private boolean isItemAnExpandedCategory(RecyclerView.e0 e0Var) {
        if ((e0Var instanceof HelpRecyclerViewAdapter.CategoryViewHolder) && ((HelpRecyclerViewAdapter.CategoryViewHolder) e0Var).isExpanded()) {
            return true;
        }
        return false;
    }

    private boolean isItemAnUnexpandedCategory(RecyclerView.e0 e0Var) {
        if ((e0Var instanceof HelpRecyclerViewAdapter.CategoryViewHolder) && !((HelpRecyclerViewAdapter.CategoryViewHolder) e0Var).isExpanded()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        super.onDraw(canvas, recyclerView, a0Var);
        if (recyclerView.getItemAnimator() != null && recyclerView.getItemAnimator().isRunning()) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            if (shouldShowTopSeparator(recyclerView, i10)) {
                int paddingLeft = recyclerView.getPaddingLeft();
                int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                int top = childAt.getTop() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) childAt.getLayoutParams())).topMargin;
                this.divider.setBounds(paddingLeft, top, width, this.divider.getIntrinsicHeight() + top);
                this.divider.draw(canvas);
            }
        }
    }

    boolean shouldShowTopSeparator(RecyclerView recyclerView, int i10) {
        boolean z10;
        boolean isItemACategory = isItemACategory(recyclerView.k0(recyclerView.getChildAt(i10)));
        boolean isItemAnExpandedCategory = isItemAnExpandedCategory(recyclerView.k0(recyclerView.getChildAt(i10)));
        if (i10 > 0 && isItemAnUnexpandedCategory(recyclerView.k0(recyclerView.getChildAt(i10 - 1)))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!isItemACategory) {
            return false;
        }
        if (!isItemAnExpandedCategory && z10) {
            return false;
        }
        return true;
    }
}
