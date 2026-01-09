package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;
/* compiled from: ListMenuPresenter.java */
/* loaded from: classes.dex */
public class e implements m, AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    Context f1146a;

    /* renamed from: b  reason: collision with root package name */
    LayoutInflater f1147b;

    /* renamed from: c  reason: collision with root package name */
    g f1148c;

    /* renamed from: d  reason: collision with root package name */
    ExpandedMenuView f1149d;

    /* renamed from: e  reason: collision with root package name */
    int f1150e;

    /* renamed from: f  reason: collision with root package name */
    int f1151f;

    /* renamed from: g  reason: collision with root package name */
    int f1152g;

    /* renamed from: h  reason: collision with root package name */
    private m.a f1153h;

    /* renamed from: i  reason: collision with root package name */
    a f1154i;

    /* renamed from: j  reason: collision with root package name */
    private int f1155j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListMenuPresenter.java */
    /* loaded from: classes.dex */
    public class a extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        private int f1156a = -1;

        public a() {
            a();
        }

        void a() {
            i x10 = e.this.f1148c.x();
            if (x10 != null) {
                ArrayList<i> B = e.this.f1148c.B();
                int size = B.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (B.get(i10) == x10) {
                        this.f1156a = i10;
                        return;
                    }
                }
            }
            this.f1156a = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b */
        public i getItem(int i10) {
            ArrayList<i> B = e.this.f1148c.B();
            int i11 = i10 + e.this.f1150e;
            int i12 = this.f1156a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return B.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = e.this.f1148c.B().size() - e.this.f1150e;
            if (this.f1156a < 0) {
                return size;
            }
            return size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                e eVar = e.this;
                view = eVar.f1147b.inflate(eVar.f1152g, viewGroup, false);
            }
            ((n.a) view).c(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(Context context, int i10) {
        this(i10, 0);
        this.f1146a = context;
        this.f1147b = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f1154i == null) {
            this.f1154i = new a();
        }
        return this.f1154i;
    }

    public n b(ViewGroup viewGroup) {
        if (this.f1149d == null) {
            this.f1149d = (ExpandedMenuView) this.f1147b.inflate(R$layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f1154i == null) {
                this.f1154i = new a();
            }
            this.f1149d.setAdapter((ListAdapter) this.f1154i);
            this.f1149d.setOnItemClickListener(this);
        }
        return this.f1149d;
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(g gVar, boolean z10) {
        m.a aVar = this.f1153h;
        if (aVar != null) {
            aVar.c(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f1153h = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void f(Parcelable parcelable) {
        m((Bundle) parcelable);
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean g(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new h(rVar).b(null);
        m.a aVar = this.f1153h;
        if (aVar != null) {
            aVar.d(rVar);
            return true;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public int getId() {
        return this.f1155j;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable h() {
        if (this.f1149d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        n(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.m
    public void i(boolean z10) {
        a aVar = this.f1154i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean k(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void l(Context context, g gVar) {
        if (this.f1151f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f1151f);
            this.f1146a = contextThemeWrapper;
            this.f1147b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f1146a != null) {
            this.f1146a = context;
            if (this.f1147b == null) {
                this.f1147b = LayoutInflater.from(context);
            }
        }
        this.f1148c = gVar;
        a aVar = this.f1154i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public void m(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f1149d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public void n(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f1149d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f1148c.O(this.f1154i.getItem(i10), this, 0);
    }

    public e(int i10, int i11) {
        this.f1152g = i10;
        this.f1151f = i11;
    }
}
