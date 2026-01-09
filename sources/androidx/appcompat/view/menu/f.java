package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;
/* compiled from: MenuAdapter.java */
/* loaded from: classes.dex */
public class f extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    g f1158a;

    /* renamed from: b  reason: collision with root package name */
    private int f1159b = -1;

    /* renamed from: c  reason: collision with root package name */
    private boolean f1160c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f1161d;

    /* renamed from: e  reason: collision with root package name */
    private final LayoutInflater f1162e;

    /* renamed from: f  reason: collision with root package name */
    private final int f1163f;

    public f(g gVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f1161d = z10;
        this.f1162e = layoutInflater;
        this.f1158a = gVar;
        this.f1163f = i10;
        a();
    }

    void a() {
        i x10 = this.f1158a.x();
        if (x10 != null) {
            ArrayList<i> B = this.f1158a.B();
            int size = B.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (B.get(i10) == x10) {
                    this.f1159b = i10;
                    return;
                }
            }
        }
        this.f1159b = -1;
    }

    public g b() {
        return this.f1158a;
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public i getItem(int i10) {
        ArrayList<i> G;
        if (this.f1161d) {
            G = this.f1158a.B();
        } else {
            G = this.f1158a.G();
        }
        int i11 = this.f1159b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return G.get(i10);
    }

    public void d(boolean z10) {
        this.f1160c = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<i> G;
        if (this.f1161d) {
            G = this.f1158a.B();
        } else {
            G = this.f1158a.G();
        }
        if (this.f1159b < 0) {
            return G.size();
        }
        return G.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        boolean z10;
        if (view == null) {
            view = this.f1162e.inflate(this.f1163f, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i12 = i10 - 1;
        if (i12 >= 0) {
            i11 = getItem(i12).getGroupId();
        } else {
            i11 = groupId;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f1158a.H() && groupId != i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        listMenuItemView.setGroupDividerEnabled(z10);
        n.a aVar = (n.a) view;
        if (this.f1160c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
