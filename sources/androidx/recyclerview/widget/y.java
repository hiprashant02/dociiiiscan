package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: SimpleItemAnimator.java */
/* loaded from: classes.dex */
public abstract class y extends RecyclerView.l {
    private static final boolean DEBUG = false;
    private static final String TAG = "SimpleItemAnimator";
    boolean mSupportsChangeAnimations = true;

    public abstract boolean animateAdd(RecyclerView.e0 e0Var);

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean animateAppearance(RecyclerView.e0 e0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i10;
        int i11;
        if (cVar != null && ((i10 = cVar.f6164a) != (i11 = cVar2.f6164a) || cVar.f6165b != cVar2.f6165b)) {
            return animateMove(e0Var, i10, cVar.f6165b, i11, cVar2.f6165b);
        }
        return animateAdd(e0Var);
    }

    public abstract boolean animateChange(RecyclerView.e0 e0Var, RecyclerView.e0 e0Var2, int i10, int i11, int i12, int i13);

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean animateChange(RecyclerView.e0 e0Var, RecyclerView.e0 e0Var2, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i10;
        int i11;
        int i12 = cVar.f6164a;
        int i13 = cVar.f6165b;
        if (e0Var2.shouldIgnore()) {
            int i14 = cVar.f6164a;
            i11 = cVar.f6165b;
            i10 = i14;
        } else {
            i10 = cVar2.f6164a;
            i11 = cVar2.f6165b;
        }
        return animateChange(e0Var, e0Var2, i12, i13, i10, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean animateDisappearance(RecyclerView.e0 e0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i10;
        int i11;
        int i12 = cVar.f6164a;
        int i13 = cVar.f6165b;
        View view = e0Var.itemView;
        if (cVar2 == null) {
            i10 = view.getLeft();
        } else {
            i10 = cVar2.f6164a;
        }
        int i14 = i10;
        if (cVar2 == null) {
            i11 = view.getTop();
        } else {
            i11 = cVar2.f6165b;
        }
        int i15 = i11;
        if (!e0Var.isRemoved() && (i12 != i14 || i13 != i15)) {
            view.layout(i14, i15, view.getWidth() + i14, view.getHeight() + i15);
            return animateMove(e0Var, i12, i13, i14, i15);
        }
        return animateRemove(e0Var);
    }

    public abstract boolean animateMove(RecyclerView.e0 e0Var, int i10, int i11, int i12, int i13);

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean animatePersistence(RecyclerView.e0 e0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i10 = cVar.f6164a;
        int i11 = cVar2.f6164a;
        if (i10 == i11 && cVar.f6165b == cVar2.f6165b) {
            dispatchMoveFinished(e0Var);
            return false;
        }
        return animateMove(e0Var, i10, cVar.f6165b, i11, cVar2.f6165b);
    }

    public abstract boolean animateRemove(RecyclerView.e0 e0Var);

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean canReuseUpdatedViewHolder(RecyclerView.e0 e0Var) {
        if (this.mSupportsChangeAnimations && !e0Var.isInvalid()) {
            return false;
        }
        return true;
    }

    public final void dispatchAddFinished(RecyclerView.e0 e0Var) {
        onAddFinished(e0Var);
        dispatchAnimationFinished(e0Var);
    }

    public final void dispatchAddStarting(RecyclerView.e0 e0Var) {
        onAddStarting(e0Var);
    }

    public final void dispatchChangeFinished(RecyclerView.e0 e0Var, boolean z10) {
        onChangeFinished(e0Var, z10);
        dispatchAnimationFinished(e0Var);
    }

    public final void dispatchChangeStarting(RecyclerView.e0 e0Var, boolean z10) {
        onChangeStarting(e0Var, z10);
    }

    public final void dispatchMoveFinished(RecyclerView.e0 e0Var) {
        onMoveFinished(e0Var);
        dispatchAnimationFinished(e0Var);
    }

    public final void dispatchMoveStarting(RecyclerView.e0 e0Var) {
        onMoveStarting(e0Var);
    }

    public final void dispatchRemoveFinished(RecyclerView.e0 e0Var) {
        onRemoveFinished(e0Var);
        dispatchAnimationFinished(e0Var);
    }

    public final void dispatchRemoveStarting(RecyclerView.e0 e0Var) {
        onRemoveStarting(e0Var);
    }

    public boolean getSupportsChangeAnimations() {
        return this.mSupportsChangeAnimations;
    }

    public void setSupportsChangeAnimations(boolean z10) {
        this.mSupportsChangeAnimations = z10;
    }

    public void onAddFinished(RecyclerView.e0 e0Var) {
    }

    public void onAddStarting(RecyclerView.e0 e0Var) {
    }

    public void onMoveFinished(RecyclerView.e0 e0Var) {
    }

    public void onMoveStarting(RecyclerView.e0 e0Var) {
    }

    public void onRemoveFinished(RecyclerView.e0 e0Var) {
    }

    public void onRemoveStarting(RecyclerView.e0 e0Var) {
    }

    public void onChangeFinished(RecyclerView.e0 e0Var, boolean z10) {
    }

    public void onChangeStarting(RecyclerView.e0 e0Var, boolean z10) {
    }
}
