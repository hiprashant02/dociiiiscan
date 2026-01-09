package eb;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
/* compiled from: ExpandableWidgetHelper.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final View f42002a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f42003b = false;

    /* renamed from: c  reason: collision with root package name */
    private int f42004c = 0;

    public b(a aVar) {
        this.f42002a = (View) aVar;
    }

    private void a() {
        ViewParent parent = this.f42002a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).f(this.f42002a);
        }
    }

    public int b() {
        return this.f42004c;
    }

    public boolean c() {
        return this.f42003b;
    }

    public void d(Bundle bundle) {
        this.f42003b = bundle.getBoolean("expanded", false);
        this.f42004c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f42003b) {
            a();
        }
    }

    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f42003b);
        bundle.putInt("expandedComponentIdHint", this.f42004c);
        return bundle;
    }

    public void f(int i10) {
        this.f42004c = i10;
    }
}
