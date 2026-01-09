package com.inmobi.ads.viewsv2;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobi.media.C0852d8;
import com.inmobi.media.C0927i8;
import com.inmobi.media.H7;
import com.inmobi.media.InterfaceC0972l8;
import com.inmobi.media.P7;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.r;
/* loaded from: classes2.dex */
public final class NativeRecyclerViewAdapter extends RecyclerView.Adapter<C0927i8> implements InterfaceC0972l8 {

    /* renamed from: a  reason: collision with root package name */
    public P7 f21283a;

    /* renamed from: b  reason: collision with root package name */
    public C0852d8 f21284b;

    /* renamed from: c  reason: collision with root package name */
    public final SparseArray f21285c;

    public NativeRecyclerViewAdapter(P7 nativeDataModel, C0852d8 nativeLayoutInflater) {
        r.g(nativeDataModel, "nativeDataModel");
        r.g(nativeLayoutInflater, "nativeLayoutInflater");
        this.f21283a = nativeDataModel;
        this.f21284b = nativeLayoutInflater;
        this.f21285c = new SparseArray();
    }

    public ViewGroup buildScrollableView(int i10, ViewGroup parent, H7 root) {
        ViewGroup container;
        C0852d8 c0852d8;
        r.g(parent, "parent");
        r.g(root, "pageContainerAsset");
        C0852d8 c0852d82 = this.f21284b;
        if (c0852d82 != null) {
            container = c0852d82.a(parent, root);
        } else {
            container = null;
        }
        if (container != null && (c0852d8 = this.f21284b) != null) {
            r.g(container, "container");
            r.g(parent, "parent");
            r.g(root, "root");
            c0852d8.b(container, root);
        }
        return container;
    }

    @Override // com.inmobi.media.InterfaceC0972l8
    public void destroy() {
        P7 p72 = this.f21283a;
        if (p72 != null) {
            p72.f21838l = null;
            p72.f21833g = null;
        }
        this.f21283a = null;
        this.f21284b = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        P7 p72 = this.f21283a;
        if (p72 != null) {
            return p72.d();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(C0927i8 holder, int i10) {
        View buildScrollableView;
        r.g(holder, "holder");
        P7 p72 = this.f21283a;
        H7 b10 = p72 != null ? p72.b(i10) : null;
        WeakReference weakReference = (WeakReference) this.f21285c.get(i10);
        if (b10 != null) {
            if (weakReference == null || (buildScrollableView = (View) weakReference.get()) == null) {
                buildScrollableView = buildScrollableView(i10, holder.f22566a, b10);
            }
            if (buildScrollableView != null) {
                if (i10 != getItemCount() - 1) {
                    holder.f22566a.setPadding(0, 0, 16, 0);
                }
                holder.f22566a.addView(buildScrollableView);
                this.f21285c.put(i10, new WeakReference(buildScrollableView));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public C0927i8 onCreateViewHolder(ViewGroup parent, int i10) {
        r.g(parent, "parent");
        return new C0927i8(new FrameLayout(parent.getContext()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(C0927i8 holder) {
        r.g(holder, "holder");
        holder.f22566a.removeAllViews();
        super.onViewRecycled((NativeRecyclerViewAdapter) holder);
    }
}
