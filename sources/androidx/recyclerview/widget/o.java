package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: LayoutState.java */
/* loaded from: classes.dex */
class o {

    /* renamed from: b  reason: collision with root package name */
    int f6494b;

    /* renamed from: c  reason: collision with root package name */
    int f6495c;

    /* renamed from: d  reason: collision with root package name */
    int f6496d;

    /* renamed from: e  reason: collision with root package name */
    int f6497e;

    /* renamed from: h  reason: collision with root package name */
    boolean f6500h;

    /* renamed from: i  reason: collision with root package name */
    boolean f6501i;

    /* renamed from: a  reason: collision with root package name */
    boolean f6493a = true;

    /* renamed from: f  reason: collision with root package name */
    int f6498f = 0;

    /* renamed from: g  reason: collision with root package name */
    int f6499g = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(RecyclerView.a0 a0Var) {
        int i10 = this.f6495c;
        if (i10 >= 0 && i10 < a0Var.b()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View b(RecyclerView.v vVar) {
        View o10 = vVar.o(this.f6495c);
        this.f6495c += this.f6496d;
        return o10;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f6494b + ", mCurrentPosition=" + this.f6495c + ", mItemDirection=" + this.f6496d + ", mLayoutDirection=" + this.f6497e + ", mStartLine=" + this.f6498f + ", mEndLine=" + this.f6499g + '}';
    }
}
