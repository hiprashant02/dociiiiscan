package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.inmobi.media.Q7;
/* loaded from: classes4.dex */
public final class Q7 extends androidx.viewpager.widget.a implements InterfaceC0972l8 {

    /* renamed from: a  reason: collision with root package name */
    public final P7 f21906a;

    /* renamed from: b  reason: collision with root package name */
    public final C0852d8 f21907b;

    /* renamed from: c  reason: collision with root package name */
    public final String f21908c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21909d;

    /* renamed from: e  reason: collision with root package name */
    public final Handler f21910e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f21911f;

    /* renamed from: g  reason: collision with root package name */
    public final SparseArray f21912g;

    public Q7(P7 mNativeDataModel, C0852d8 mNativeLayoutInflater) {
        kotlin.jvm.internal.r.g(mNativeDataModel, "mNativeDataModel");
        kotlin.jvm.internal.r.g(mNativeLayoutInflater, "mNativeLayoutInflater");
        this.f21906a = mNativeDataModel;
        this.f21907b = mNativeLayoutInflater;
        this.f21908c = Q7.class.getSimpleName();
        this.f21909d = 50;
        this.f21910e = new Handler(Looper.getMainLooper());
        this.f21912g = new SparseArray();
    }

    public static final void a(Object item, Q7 this$0) {
        kotlin.jvm.internal.r.g(item, "$item");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (item instanceof View) {
            C0852d8 c0852d8 = this$0.f21907b;
            View view = (View) item;
            c0852d8.getClass();
            kotlin.jvm.internal.r.g(view, "view");
            c0852d8.f22399m.a(view);
        }
    }

    @Override // com.inmobi.media.InterfaceC0972l8
    public final void destroy() {
        this.f21911f = true;
        int size = this.f21912g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f21910e.removeCallbacks((Runnable) this.f21912g.get(this.f21912g.keyAt(i10)));
        }
        this.f21912g.clear();
    }

    @Override // androidx.viewpager.widget.a
    public final void destroyItem(ViewGroup container, int i10, final Object item) {
        kotlin.jvm.internal.r.g(container, "container");
        kotlin.jvm.internal.r.g(item, "item");
        if (item instanceof View) {
            container.removeView((View) item);
        }
        Runnable runnable = (Runnable) this.f21912g.get(i10);
        if (runnable != null) {
            this.f21910e.removeCallbacks(runnable);
            String TAG = this.f21908c;
            kotlin.jvm.internal.r.f(TAG, "TAG");
        }
        this.f21910e.post(new Runnable() { // from class: af.y2
            @Override // java.lang.Runnable
            public final void run() {
                Q7.a(item, this);
            }
        });
    }

    @Override // androidx.viewpager.widget.a
    public final int getCount() {
        return this.f21906a.d();
    }

    @Override // androidx.viewpager.widget.a
    public final int getItemPosition(Object item) {
        View view;
        kotlin.jvm.internal.r.g(item, "item");
        Object obj = null;
        if (item instanceof View) {
            view = (View) item;
        } else {
            view = null;
        }
        if (view != null) {
            obj = view.getTag();
        }
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public final Object instantiateItem(ViewGroup container, int i10) {
        View relativeLayout;
        kotlin.jvm.internal.r.g(container, "container");
        String TAG = this.f21908c;
        kotlin.jvm.internal.r.f(TAG, "TAG");
        H7 b10 = this.f21906a.b(i10);
        if (b10 == null || (relativeLayout = a(i10, container, b10)) == null) {
            relativeLayout = new RelativeLayout(container.getContext());
        }
        relativeLayout.setTag(Integer.valueOf(i10));
        container.addView(relativeLayout);
        return relativeLayout;
    }

    @Override // androidx.viewpager.widget.a
    public final boolean isViewFromObject(View view, Object obj) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(obj, "obj");
        return kotlin.jvm.internal.r.b(view, obj);
    }

    public final ViewGroup a(final int i10, final ViewGroup parent, final H7 pageContainerAsset) {
        kotlin.jvm.internal.r.g(parent, "parent");
        kotlin.jvm.internal.r.g(pageContainerAsset, "pageContainerAsset");
        final ViewGroup a10 = this.f21907b.a(parent, pageContainerAsset);
        if (a10 != null) {
            int abs = Math.abs(this.f21907b.f22397k - i10);
            Runnable runnable = new Runnable() { // from class: af.x2
                @Override // java.lang.Runnable
                public final void run() {
                    Q7.a(Q7.this, i10, a10, parent, pageContainerAsset);
                }
            };
            this.f21912g.put(i10, runnable);
            this.f21910e.postDelayed(runnable, abs * this.f21909d);
        }
        return a10;
    }

    public static final void a(Q7 this$0, int i10, ViewGroup container, ViewGroup parent, H7 root) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(container, "$it");
        kotlin.jvm.internal.r.g(parent, "$parent");
        kotlin.jvm.internal.r.g(root, "$pageContainerAsset");
        if (this$0.f21911f) {
            return;
        }
        this$0.f21912g.remove(i10);
        C0852d8 c0852d8 = this$0.f21907b;
        c0852d8.getClass();
        kotlin.jvm.internal.r.g(container, "container");
        kotlin.jvm.internal.r.g(parent, "parent");
        kotlin.jvm.internal.r.g(root, "root");
        c0852d8.b(container, root);
    }
}
