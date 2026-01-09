package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.g1;
import java.util.Map;
import java.util.WeakHashMap;
/* compiled from: RecyclerViewAccessibilityDelegate.java */
/* loaded from: classes.dex */
public class w extends androidx.core.view.a {

    /* renamed from: d  reason: collision with root package name */
    final RecyclerView f6514d;

    /* renamed from: e  reason: collision with root package name */
    private final a f6515e;

    /* compiled from: RecyclerViewAccessibilityDelegate.java */
    /* loaded from: classes.dex */
    public static class a extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        final w f6516d;

        /* renamed from: e  reason: collision with root package name */
        private Map<View, androidx.core.view.a> f6517e = new WeakHashMap();

        public a(w wVar) {
            this.f6516d = wVar;
        }

        @Override // androidx.core.view.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f6517e.get(view);
            if (aVar != null) {
                return aVar.a(view, accessibilityEvent);
            }
            return super.a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public androidx.core.view.accessibility.z b(View view) {
            androidx.core.view.a aVar = this.f6517e.get(view);
            if (aVar != null) {
                return aVar.b(view);
            }
            return super.b(view);
        }

        @Override // androidx.core.view.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f6517e.get(view);
            if (aVar != null) {
                aVar.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public void g(View view, androidx.core.view.accessibility.y yVar) {
            if (!this.f6516d.o() && this.f6516d.f6514d.getLayoutManager() != null) {
                this.f6516d.f6514d.getLayoutManager().W0(view, yVar);
                androidx.core.view.a aVar = this.f6517e.get(view);
                if (aVar != null) {
                    aVar.g(view, yVar);
                    return;
                } else {
                    super.g(view, yVar);
                    return;
                }
            }
            super.g(view, yVar);
        }

        @Override // androidx.core.view.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f6517e.get(view);
            if (aVar != null) {
                aVar.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f6517e.get(viewGroup);
            if (aVar != null) {
                return aVar.i(viewGroup, view, accessibilityEvent);
            }
            return super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (!this.f6516d.o() && this.f6516d.f6514d.getLayoutManager() != null) {
                androidx.core.view.a aVar = this.f6517e.get(view);
                if (aVar != null) {
                    if (aVar.j(view, i10, bundle)) {
                        return true;
                    }
                } else if (super.j(view, i10, bundle)) {
                    return true;
                }
                return this.f6516d.f6514d.getLayoutManager().q1(view, i10, bundle);
            }
            return super.j(view, i10, bundle);
        }

        @Override // androidx.core.view.a
        public void l(View view, int i10) {
            androidx.core.view.a aVar = this.f6517e.get(view);
            if (aVar != null) {
                aVar.l(view, i10);
            } else {
                super.l(view, i10);
            }
        }

        @Override // androidx.core.view.a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f6517e.get(view);
            if (aVar != null) {
                aVar.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public androidx.core.view.a n(View view) {
            return this.f6517e.remove(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void o(View view) {
            androidx.core.view.a l10 = g1.l(view);
            if (l10 != null && l10 != this) {
                this.f6517e.put(view, l10);
            }
        }
    }

    public w(RecyclerView recyclerView) {
        this.f6514d = recyclerView;
        androidx.core.view.a n10 = n();
        if (n10 != null && (n10 instanceof a)) {
            this.f6515e = (a) n10;
        } else {
            this.f6515e = new a(this);
        }
    }

    @Override // androidx.core.view.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !o()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().S0(accessibilityEvent);
            }
        }
    }

    @Override // androidx.core.view.a
    public void g(View view, androidx.core.view.accessibility.y yVar) {
        super.g(view, yVar);
        if (!o() && this.f6514d.getLayoutManager() != null) {
            this.f6514d.getLayoutManager().U0(yVar);
        }
    }

    @Override // androidx.core.view.a
    public boolean j(View view, int i10, Bundle bundle) {
        if (super.j(view, i10, bundle)) {
            return true;
        }
        if (!o() && this.f6514d.getLayoutManager() != null) {
            return this.f6514d.getLayoutManager().o1(i10, bundle);
        }
        return false;
    }

    public androidx.core.view.a n() {
        return this.f6515e;
    }

    boolean o() {
        return this.f6514d.t0();
    }
}
