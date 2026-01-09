package com.inmobi.media;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C0852d8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
/* renamed from: com.inmobi.media.d8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0852d8 {

    /* renamed from: a  reason: collision with root package name */
    public final AdConfig f22387a;

    /* renamed from: b  reason: collision with root package name */
    public final C1087t7 f22388b;

    /* renamed from: c  reason: collision with root package name */
    public final P7 f22389c;

    /* renamed from: d  reason: collision with root package name */
    public final W7 f22390d;

    /* renamed from: e  reason: collision with root package name */
    public final V7 f22391e;

    /* renamed from: f  reason: collision with root package name */
    public final InterfaceC0879f5 f22392f;

    /* renamed from: g  reason: collision with root package name */
    public final String f22393g;

    /* renamed from: h  reason: collision with root package name */
    public final Handler f22394h;

    /* renamed from: i  reason: collision with root package name */
    public final WeakReference f22395i;

    /* renamed from: j  reason: collision with root package name */
    public InterfaceC0972l8 f22396j;

    /* renamed from: k  reason: collision with root package name */
    public int f22397k;

    /* renamed from: l  reason: collision with root package name */
    public final Z0 f22398l;

    /* renamed from: m  reason: collision with root package name */
    public final C0853d9 f22399m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f22400n;

    /* renamed from: o  reason: collision with root package name */
    public Ya f22401o;

    /* renamed from: p  reason: collision with root package name */
    public X7 f22402p;

    public C0852d8(Context context, AdConfig adConfig, C1087t7 nativeAdContainer, P7 dataModel, W7 viewEventListener, V7 clickEventListener, X7 timerFinishListener, InterfaceC0879f5 interfaceC0879f5) {
        C0853d9 c0853d9;
        C0853d9 c0853d92;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        kotlin.jvm.internal.r.g(nativeAdContainer, "nativeAdContainer");
        kotlin.jvm.internal.r.g(dataModel, "dataModel");
        kotlin.jvm.internal.r.g(viewEventListener, "viewEventListener");
        kotlin.jvm.internal.r.g(clickEventListener, "clickEventListener");
        kotlin.jvm.internal.r.g(timerFinishListener, "timerFinishListener");
        this.f22387a = adConfig;
        this.f22388b = nativeAdContainer;
        this.f22389c = dataModel;
        this.f22390d = viewEventListener;
        this.f22391e = clickEventListener;
        this.f22392f = interfaceC0879f5;
        this.f22393g = C0852d8.class.getSimpleName();
        this.f22394h = new Handler(Looper.getMainLooper());
        this.f22395i = new WeakReference(context);
        this.f22398l = new Z0();
        HashMap hashMap = C0853d9.f22403c;
        kotlin.jvm.internal.r.g(context, "context");
        WeakReference weakReference = C0853d9.f22404d;
        if (weakReference != null) {
            c0853d9 = (C0853d9) weakReference.get();
        } else {
            c0853d9 = null;
        }
        if (c0853d9 == null) {
            synchronized (C0853d9.class) {
                WeakReference weakReference2 = C0853d9.f22404d;
                if (weakReference2 == null || (c0853d92 = (C0853d9) weakReference2.get()) == null) {
                    c0853d92 = new C0853d9(context);
                    C0853d9.f22404d = new WeakReference(c0853d92);
                }
                kotlin.jvm.internal.r.d(c0853d92);
            }
            c0853d9 = c0853d92;
        }
        this.f22399m = c0853d9;
        this.f22402p = timerFinishListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.ViewGroup a(android.view.ViewGroup r4, com.inmobi.media.H7 r5) {
        /*
            r3 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.r.g(r4, r0)
            java.lang.String r0 = "root"
            kotlin.jvm.internal.r.g(r5, r0)
            java.lang.ref.WeakReference r0 = r3.f22395i
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L23
            com.inmobi.media.d9 r1 = r3.f22399m
            com.inmobi.commons.core.configs.AdConfig r2 = r3.f22387a
            android.view.View r0 = r1.a(r0, r5, r2)
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L23
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L24
        L23:
            r0 = 0
        L24:
            if (r0 != 0) goto L27
            goto L30
        L27:
            java.util.HashMap r1 = com.inmobi.media.C0853d9.f22403c
            android.view.ViewGroup$LayoutParams r4 = com.inmobi.media.N8.a(r5, r4)
            r0.setLayoutParams(r4)
        L30:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0852d8.a(android.view.ViewGroup, com.inmobi.media.H7):android.view.ViewGroup");
    }

    public final void b(View view, final D7 d72) {
        if (d72.f21390f) {
            view.setOnClickListener(new View.OnClickListener() { // from class: af.e5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C0852d8.a(C0852d8.this, d72, view2);
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0132, code lost:
        if (kotlin.jvm.internal.r.b("UNKNOWN", r0.f22456y) != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0142, code lost:
        if (r12.f21389e == null) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015f  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.ViewGroup b(android.view.ViewGroup r24, com.inmobi.media.H7 r25) {
        /*
            Method dump skipped, instructions count: 1123
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0852d8.b(android.view.ViewGroup, com.inmobi.media.H7):android.view.ViewGroup");
    }

    public final C0942j8 a(C0942j8 c0942j8, final ViewGroup parent, Ya ya2) {
        kotlin.jvm.internal.r.g(parent, "parent");
        this.f22401o = ya2;
        final C0942j8 a10 = a(c0942j8, parent);
        this.f22394h.post(new Runnable() { // from class: af.f5
            @Override // java.lang.Runnable
            public final void run() {
                C0852d8.a(C0852d8.this, a10, parent);
            }
        });
        return a10;
    }

    public static final void a(C0852d8 this$0, C0942j8 container, ViewGroup parent) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(parent, "$parent");
        if (this$0.f22400n) {
            return;
        }
        H7 root = this$0.f22389c.f21831e;
        if (container == null || root == null) {
            return;
        }
        kotlin.jvm.internal.r.g(container, "container");
        kotlin.jvm.internal.r.g(parent, "parent");
        kotlin.jvm.internal.r.g(root, "root");
        this$0.b((ViewGroup) container, root);
    }

    public final C0942j8 a(C0942j8 c0942j8, ViewGroup viewGroup) {
        C0942j8 viewGroup2;
        H7 h72 = this.f22389c.f21831e;
        if (c0942j8 == null) {
            Context context = (Context) this.f22395i.get();
            if (context != null && h72 != null) {
                View a10 = this.f22399m.a(context, h72, this.f22387a);
                if (a10 instanceof C0942j8) {
                    viewGroup2 = (C0942j8) a10;
                }
            }
            viewGroup2 = null;
        } else {
            viewGroup2 = c0942j8;
        }
        if (viewGroup2 != null && c0942j8 != null) {
            ViewParent parent = viewGroup2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(viewGroup2);
            }
            C0853d9 c0853d9 = this.f22399m;
            c0853d9.getClass();
            kotlin.jvm.internal.r.g(viewGroup2, "viewGroup");
            int childCount = viewGroup2.getChildCount();
            while (true) {
                childCount--;
                if (-1 >= childCount) {
                    break;
                }
                View childAt = viewGroup2.getChildAt(childCount);
                viewGroup2.removeViewAt(childCount);
                kotlin.jvm.internal.r.d(childAt);
                c0853d9.a(childAt);
            }
            if (h72 != null) {
                HashMap hashMap = C0853d9.f22403c;
                N8.a(viewGroup2, h72.f21388d);
            }
        }
        if (h72 != null) {
            C0853d9 c0853d92 = this.f22399m;
            int i10 = h72.f21388d.f21440a.x;
            c0853d92.getClass();
            C0853d9.f22407g = i10;
        }
        if (viewGroup2 != null && h72 != null) {
            HashMap hashMap2 = C0853d9.f22403c;
            viewGroup2.setLayoutParams(N8.a(h72, viewGroup));
        }
        return viewGroup2;
    }

    public final void a(View view, D7 nativeAsset) {
        Z0 z02 = this.f22398l;
        z02.getClass();
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(nativeAsset, "nativeAsset");
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        try {
            HashMap hashMap = C0853d9.f22403c;
            float a10 = N8.a(nativeAsset.f21388d.f21442c.x);
            float a11 = N8.a(nativeAsset.f21388d.f21443d.x);
            if (a10 != a11) {
                arrayList.add(Z0.a(Z0.a(view, a10, a11), nativeAsset));
            }
            float a12 = N8.a(nativeAsset.f21388d.f21442c.y);
            float a13 = N8.a(nativeAsset.f21388d.f21443d.y);
            if (a12 != a13) {
                arrayList.add(Z0.a(Z0.b(view, a12, a13), nativeAsset));
            }
            float a14 = N8.a(nativeAsset.f21388d.f21440a.x);
            float a15 = N8.a(nativeAsset.f21388d.f21441b.x);
            if (a14 != a15) {
                view.setPivotX(0.0f);
                view.setPivotY(0.0f);
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", a15 / a14);
                kotlin.jvm.internal.r.f(ofFloat, "ofFloat(...)");
                arrayList.add(Z0.a(ofFloat, nativeAsset));
            }
            float a16 = N8.a(nativeAsset.f21388d.f21440a.y);
            float a17 = N8.a(nativeAsset.f21388d.f21441b.y);
            if (a16 != a17) {
                view.setPivotX(0.0f);
                view.setPivotY(0.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", a17 / a16);
                kotlin.jvm.internal.r.f(ofFloat2, "ofFloat(...)");
                arrayList.add(Z0.a(ofFloat2, nativeAsset));
            }
        } catch (Exception unused) {
            String TAG = z02.f22178a;
            kotlin.jvm.internal.r.f(TAG, "TAG");
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        kotlin.jvm.internal.r.g("creativeView", "eventType");
        Iterator it2 = nativeAsset.f21403s.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z10 = false;
                break;
            } else if (kotlin.jvm.internal.r.b("creativeView", ((C1102u8) it2.next()).f23028b)) {
                break;
            }
        }
        if (arrayList != null || z10) {
            view.addOnAttachStateChangeListener(new Y7(this, arrayList, nativeAsset));
        }
    }

    public static final void a(WeakReference childViewRef) {
        kotlin.jvm.internal.r.g(childViewRef, "$childViewRef");
        View view = (View) childViewRef.get();
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public static final void a(C0852d8 this$0, D7 asset, View view) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(asset, "$asset");
        V7 v72 = this$0.f22391e;
        kotlin.jvm.internal.r.d(view);
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(asset, "asset");
        X7 x72 = v72.f22022a;
        if (x72.f22073a) {
            return;
        }
        x72.f22074b.a(view, asset);
        v72.f22022a.f22074b.a(asset, false);
    }

    public static final void b(WeakReference childViewRef) {
        kotlin.jvm.internal.r.g(childViewRef, "$childViewRef");
        View view = (View) childViewRef.get();
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
