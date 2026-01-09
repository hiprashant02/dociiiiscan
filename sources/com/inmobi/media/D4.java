package com.inmobi.media;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class D4 extends P {

    /* renamed from: e  reason: collision with root package name */
    public final WeakReference f21377e;

    /* renamed from: f  reason: collision with root package name */
    public final InterfaceC1135x f21378f;

    /* renamed from: g  reason: collision with root package name */
    public final RelativeLayout f21379g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f21380h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D4(WeakReference activityRef, InterfaceC1135x adContainer, RelativeLayout adBackgroundView) {
        super(adBackgroundView);
        kotlin.jvm.internal.r.g(activityRef, "activityRef");
        kotlin.jvm.internal.r.g(adContainer, "adContainer");
        kotlin.jvm.internal.r.g(adBackgroundView, "adBackgroundView");
        this.f21377e = activityRef;
        this.f21378f = adContainer;
        this.f21379g = adBackgroundView;
    }

    @Override // com.inmobi.media.P
    public final void a(I9 orientation) {
        kotlin.jvm.internal.r.g(orientation, "orientation");
        kotlin.jvm.internal.r.g(orientation, "orientation");
        this.f21798b = orientation;
        InterfaceC1135x interfaceC1135x = this.f21378f;
        kotlin.jvm.internal.r.e(interfaceC1135x, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
        Ya ya2 = (Ya) interfaceC1135x;
        int a10 = J9.a(orientation);
        InterfaceC0879f5 interfaceC0879f5 = ya2.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = Ya.P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "fireOrientationChange " + ya2 + ' ' + a10);
        }
        ya2.b("window.imraid.broadcastEvent('orientationChange','" + a10 + "');");
    }

    @Override // com.inmobi.media.P
    public final void b() {
        boolean z10;
        Activity activity = (Activity) this.f21377e.get();
        if (!(activity instanceof InMobiAdActivity)) {
            z10 = false;
        } else {
            z10 = ((InMobiAdActivity) activity).f21277e;
        }
        if (z10) {
            try {
                InterfaceC1121w fullScreenEventsListener = this.f21378f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    fullScreenEventsListener.b(null);
                }
            } catch (Exception unused) {
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
            }
        } else {
            InterfaceC1135x interfaceC1135x = this.f21378f;
            kotlin.jvm.internal.r.e(interfaceC1135x, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
            Ya ya2 = (Ya) interfaceC1135x;
            ya2.setFullScreenActivityContext(null);
            try {
                ya2.a();
            } catch (Exception unused2) {
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
            }
            SparseArray sparseArray = InMobiAdActivity.f21270k;
            InterfaceC1135x container = this.f21378f;
            kotlin.jvm.internal.r.g(container, "container");
            InMobiAdActivity.f21270k.remove(container.hashCode());
        }
        this.f21378f.b();
    }

    @Override // com.inmobi.media.P
    public final void c() {
        if (this.f21380h) {
            return;
        }
        try {
            this.f21380h = true;
            InterfaceC1121w fullScreenEventsListener = this.f21378f.getFullScreenEventsListener();
            if (fullScreenEventsListener != null) {
                fullScreenEventsListener.a(null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.inmobi.media.P
    public final void f() {
        View view;
        this.f21379g.setBackgroundColor(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        AbstractC0992md viewableAd = this.f21378f.getViewableAd();
        ViewGroup viewGroup = null;
        if (viewableAd != null) {
            view = viewableAd.d();
        } else {
            view = null;
        }
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            }
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            this.f21379g.addView(view, layoutParams);
        }
    }

    @Override // com.inmobi.media.P
    public final void g() {
        if (1 == this.f21378f.getPlacementType()) {
            try {
                HashMap hashMap = new HashMap();
                AbstractC0992md viewableAd = this.f21378f.getViewableAd();
                if (viewableAd != null) {
                    viewableAd.a(hashMap);
                }
            } catch (Exception unused) {
                InterfaceC1121w fullScreenEventsListener = this.f21378f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    fullScreenEventsListener.a();
                }
            }
        }
    }

    @Override // com.inmobi.media.P
    public final void a() {
        InterfaceC1135x interfaceC1135x = this.f21378f;
        Ya ya2 = interfaceC1135x instanceof Ya ? (Ya) interfaceC1135x : null;
        if (ya2 == null) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f5 = ya2.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(ya2, str, "TAG", "fireBackButtonPressedEvent "));
        }
        String str2 = ya2.C;
        if (str2 != null) {
            ya2.a(str2, "broadcastEvent('backButtonPressed')");
        }
        if (ya2.B) {
            return;
        }
        try {
            ya2.a();
        } catch (Exception unused) {
            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        }
    }

    @Override // com.inmobi.media.P
    public final void d() {
    }
}
