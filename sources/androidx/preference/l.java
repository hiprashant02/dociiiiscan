package androidx.preference;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.accessibility.y;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;
/* compiled from: PreferenceRecyclerViewAccessibilityDelegate.java */
@Deprecated
/* loaded from: classes.dex */
public class l extends w {

    /* renamed from: f  reason: collision with root package name */
    final RecyclerView f5973f;

    /* renamed from: g  reason: collision with root package name */
    final androidx.core.view.a f5974g;

    /* renamed from: h  reason: collision with root package name */
    final androidx.core.view.a f5975h;

    /* compiled from: PreferenceRecyclerViewAccessibilityDelegate.java */
    /* loaded from: classes.dex */
    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void g(View view, y yVar) {
            Preference m10;
            l.this.f5974g.g(view, yVar);
            int i02 = l.this.f5973f.i0(view);
            RecyclerView.Adapter adapter = l.this.f5973f.getAdapter();
            if (!(adapter instanceof i) || (m10 = ((i) adapter).m(i02)) == null) {
                return;
            }
            m10.X(yVar);
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i10, Bundle bundle) {
            return l.this.f5974g.j(view, i10, bundle);
        }
    }

    public l(RecyclerView recyclerView) {
        super(recyclerView);
        this.f5974g = super.n();
        this.f5975h = new a();
        this.f5973f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.w
    public androidx.core.view.a n() {
        return this.f5975h;
    }
}
