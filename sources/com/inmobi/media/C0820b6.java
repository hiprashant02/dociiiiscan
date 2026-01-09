package com.inmobi.media;

import android.app.Activity;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.widget.RelativeLayout;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C0820b6;
import java.lang.ref.WeakReference;
import java.util.HashMap;
/* renamed from: com.inmobi.media.b6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0820b6 extends P {

    /* renamed from: e  reason: collision with root package name */
    public final WeakReference f22265e;

    /* renamed from: f  reason: collision with root package name */
    public final InterfaceC1135x f22266f;

    /* renamed from: g  reason: collision with root package name */
    public final RelativeLayout f22267g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f22268h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f22269i;

    /* renamed from: j  reason: collision with root package name */
    public L8 f22270j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0820b6(WeakReference activityRef, InterfaceC1135x adContainer, RelativeLayout adBackgroundView) {
        super(adBackgroundView);
        kotlin.jvm.internal.r.g(activityRef, "activityRef");
        kotlin.jvm.internal.r.g(adContainer, "adContainer");
        kotlin.jvm.internal.r.g(adBackgroundView, "adBackgroundView");
        this.f22265e = activityRef;
        this.f22266f = adContainer;
        this.f22267g = adBackgroundView;
    }

    public static final void a(C0820b6 this$0, C8 c82) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (this$0.f22266f.getPlacementType() == 1) {
            Object obj = c82.f21404t.get("didCompleteQ4");
            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj).booleanValue()) {
                return;
            }
        }
        L8 l82 = this$0.f22270j;
        if (l82 != null) {
            l82.start();
        }
    }

    @Override // com.inmobi.media.P
    public final void b() {
        boolean z10;
        Object obj;
        L8 l82;
        Activity activity = (Activity) this.f22265e.get();
        if (!(activity instanceof InMobiAdActivity)) {
            z10 = false;
        } else {
            z10 = ((InMobiAdActivity) activity).f21277e;
        }
        C8 c82 = null;
        M8 m82 = null;
        if (z10) {
            InterfaceC1135x interfaceC1135x = this.f22266f;
            if (interfaceC1135x instanceof A8) {
                View videoContainerView = ((A8) interfaceC1135x).getVideoContainerView();
                if (videoContainerView instanceof M8) {
                    m82 = (M8) videoContainerView;
                }
                if (m82 != null) {
                    Object tag = m82.getVideoView().getTag();
                    kotlin.jvm.internal.r.e(tag, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                    a((C8) tag);
                }
            } else if (interfaceC1135x instanceof C1087t7) {
                a((C8) null);
            }
        } else {
            InterfaceC1135x interfaceC1135x2 = this.f22266f;
            if (interfaceC1135x2 instanceof A8) {
                L8 l83 = this.f22270j;
                if (l83 != null) {
                    obj = l83.getTag();
                } else {
                    obj = null;
                }
                if (obj instanceof C8) {
                    c82 = obj;
                }
                if (c82 != null) {
                    if (1 == ((C1087t7) interfaceC1135x2).f22941a && (l82 = this.f22270j) != null) {
                        l82.f();
                    }
                    a(c82);
                }
            } else if (interfaceC1135x2 instanceof C1087t7) {
                a((C8) null);
            }
            SparseArray sparseArray = InMobiAdActivity.f21270k;
            InterfaceC1135x container = this.f22266f;
            kotlin.jvm.internal.r.g(container, "container");
            InMobiAdActivity.f21270k.remove(container.hashCode());
        }
        this.f22266f.b();
    }

    @Override // com.inmobi.media.P
    public final void c() {
        Object obj;
        InterfaceC1135x interfaceC1135x = this.f22266f;
        final C8 c82 = null;
        if (interfaceC1135x instanceof A8) {
            L8 l82 = this.f22270j;
            if (l82 != null) {
                obj = l82.getTag();
            } else {
                obj = null;
            }
            if (obj instanceof C8) {
                c82 = obj;
            }
            if (c82 != null && this.f22268h) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: af.z4
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0820b6.a(C0820b6.this, c82);
                    }
                }, 50L);
            }
            try {
                if (!this.f22269i) {
                    this.f22269i = true;
                    InterfaceC1121w fullScreenEventsListener = this.f22266f.getFullScreenEventsListener();
                    if (fullScreenEventsListener != null) {
                        fullScreenEventsListener.a(c82);
                    }
                }
            } catch (Exception e10) {
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            }
        } else if (interfaceC1135x instanceof C1087t7) {
            try {
                if (!this.f22269i) {
                    this.f22269i = true;
                    InterfaceC1121w fullScreenEventsListener2 = interfaceC1135x.getFullScreenEventsListener();
                    if (fullScreenEventsListener2 != null) {
                        fullScreenEventsListener2.a(null);
                    }
                }
            } catch (Exception e11) {
                C1127w5 c1127w52 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e11, BoxEvent.TYPE));
            }
        }
        this.f22268h = false;
    }

    @Override // com.inmobi.media.P
    public final void d() {
        this.f22268h = true;
        L8 l82 = this.f22270j;
        if (l82 != null) {
            l82.pause();
        }
    }

    @Override // com.inmobi.media.P
    public final void f() {
        P7 p72;
        Point point;
        View view;
        M8 m82;
        Object obj;
        H7 h72;
        E7 e72;
        byte placementType = this.f22266f.getPlacementType();
        this.f22267g.setBackgroundColor(-16777216);
        Object dataModel = this.f22266f.getDataModel();
        R4 r42 = null;
        if (dataModel instanceof P7) {
            p72 = (P7) dataModel;
        } else {
            p72 = null;
        }
        if (p72 != null && (h72 = p72.f21831e) != null && (e72 = h72.f21388d) != null) {
            point = e72.f21440a;
        } else {
            point = null;
        }
        AbstractC0992md viewableAd = this.f22266f.getViewableAd();
        int i10 = 0;
        if (viewableAd != null) {
            view = viewableAd.a(null, this.f22267g, false);
        } else {
            view = null;
        }
        InterfaceC1135x interfaceC1135x = this.f22266f;
        if (interfaceC1135x instanceof A8) {
            View videoContainerView = ((A8) interfaceC1135x).getVideoContainerView();
            if (videoContainerView instanceof M8) {
                m82 = (M8) videoContainerView;
            } else {
                m82 = null;
            }
            if (m82 != null) {
                L8 videoView = m82.getVideoView();
                this.f22270j = videoView;
                if (videoView != null) {
                    videoView.requestFocus();
                }
                L8 l82 = this.f22270j;
                if (l82 != null) {
                    obj = l82.getTag();
                } else {
                    obj = null;
                }
                kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                C8 c82 = (C8) obj;
                D7 d72 = c82.f21407w;
                if (d72 != null) {
                    kotlin.jvm.internal.r.e(d72, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                    c82.a((C8) d72);
                }
                if (placementType == 0) {
                    c82.f21404t.put("placementType", (byte) 0);
                } else {
                    c82.f21404t.put("placementType", (byte) 1);
                }
            }
        }
        if (view != null) {
            kotlin.jvm.internal.r.d(point);
            this.f22267g.addView(view, new RelativeLayout.LayoutParams(point.x, point.y));
        }
        Activity activity = (Activity) this.f22265e.get();
        if (activity != null && p72 != null) {
            byte b10 = p72.f21828b;
            if (b10 == 1) {
                i10 = 1;
            } else if (b10 != 2) {
                i10 = activity.getRequestedOrientation();
            }
            if (activity instanceof InMobiAdActivity) {
                R4 r43 = ((InMobiAdActivity) activity).f21273a;
                if (r43 == null) {
                    kotlin.jvm.internal.r.x("orientationHandler");
                } else {
                    r42 = r43;
                }
                r42.f21925a.setRequestedOrientation(i10);
            }
        }
    }

    @Override // com.inmobi.media.P
    public final void g() {
        View view;
        Object obj;
        C8 c82;
        Object obj2;
        try {
            AdConfig adConfig = this.f22266f.getAdConfig();
            AbstractC0992md viewableAd = this.f22266f.getViewableAd();
            if (viewableAd != null) {
                view = viewableAd.b();
            } else {
                view = null;
            }
            if (view != null) {
                InterfaceC1135x interfaceC1135x = this.f22266f;
                if (interfaceC1135x instanceof A8) {
                    L8 l82 = this.f22270j;
                    if (l82 != null) {
                        obj = l82.getTag();
                    } else {
                        obj = null;
                    }
                    if (obj instanceof C8) {
                        c82 = (C8) obj;
                    } else {
                        c82 = null;
                    }
                    if (c82 != null) {
                        AdConfig.ViewabilityConfig viewability = adConfig.getViewability();
                        int videoImpressionMinTimeViewed = viewability.getVideoImpressionMinTimeViewed();
                        HashMap hashMap = c82.F;
                        if (hashMap != null) {
                            obj2 = hashMap.get("time");
                        } else {
                            obj2 = null;
                        }
                        if (obj2 instanceof Integer) {
                            videoImpressionMinTimeViewed = ((Number) obj2).intValue();
                        }
                        viewability.setVideoImpressionMinTimeViewed(videoImpressionMinTimeViewed);
                        viewableAd.a((HashMap) null);
                    }
                } else if (interfaceC1135x instanceof C1087t7) {
                    try {
                        viewableAd.a((HashMap) null);
                    } catch (Exception unused) {
                        InterfaceC1121w fullScreenEventsListener = this.f22266f.getFullScreenEventsListener();
                        if (fullScreenEventsListener != null) {
                            fullScreenEventsListener.a();
                        }
                    }
                }
            }
        } catch (Exception e10) {
            InterfaceC1121w fullScreenEventsListener2 = this.f22266f.getFullScreenEventsListener();
            if (fullScreenEventsListener2 != null) {
                fullScreenEventsListener2.a();
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    @Override // com.inmobi.media.P
    public final void a() {
        if (this.f22266f.c()) {
            return;
        }
        InterfaceC1135x interfaceC1135x = this.f22266f;
        if (interfaceC1135x instanceof A8) {
            if (((A8) interfaceC1135x).f22942b.f21829c) {
                return;
            }
            Activity activity = (Activity) this.f22265e.get();
            if (activity instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity).f21277e = true;
            }
            L8 l82 = this.f22270j;
            if (l82 == null) {
                Activity activity2 = (Activity) this.f22265e.get();
                if (activity2 == null) {
                    return;
                }
                activity2.finish();
                return;
            }
            Object tag = l82.getTag();
            C8 c82 = tag instanceof C8 ? (C8) tag : null;
            if (c82 != null) {
                if (1 == ((C1087t7) interfaceC1135x).f22941a) {
                    l82.f();
                }
                try {
                    Object obj = c82.f21404t.get("isFullScreen");
                    kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) obj).booleanValue()) {
                        c82.f21404t.put("seekPosition", Integer.valueOf(l82.getCurrentPosition()));
                        ((A8) interfaceC1135x).b(c82);
                    }
                } catch (Exception e10) {
                    I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in closing video");
                    C1127w5 c1127w5 = C1127w5.f23075a;
                    C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                }
            }
        } else if (interfaceC1135x instanceof C1087t7) {
            C1087t7 c1087t7 = (C1087t7) interfaceC1135x;
            if (c1087t7.f22942b.f21829c) {
                return;
            }
            c1087t7.a();
        } else {
            Activity activity3 = (Activity) this.f22265e.get();
            if (activity3 == null) {
                return;
            }
            activity3.finish();
        }
    }

    public final void a(C8 c82) {
        try {
            InterfaceC1121w fullScreenEventsListener = this.f22266f.getFullScreenEventsListener();
            if (fullScreenEventsListener != null) {
                fullScreenEventsListener.b(c82);
            }
        } catch (Exception e10) {
            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }
}
