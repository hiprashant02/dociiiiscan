package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.box.androidsdk.content.models.BoxEvent;
import com.iab.omid.library.inmobi.adsession.media.Position;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.A8;
import com.inmobi.media.C8;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public final class A8 extends C1087t7 {
    public final String U;
    public final String V;
    public final InterfaceC0879f5 W;
    public final String X;
    public final String Y;
    public WeakReference Z;

    /* renamed from: a0  reason: collision with root package name */
    public final C1172z8 f21306a0;

    /* renamed from: b0  reason: collision with root package name */
    public final C1158y8 f21307b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A8(Context context, byte b10, P7 dataModel, String impressionId, Set set, AdConfig adConfig, long j10, boolean z10, String creativeId, Z2 z22, C1100u6 c1100u6, InterfaceC0879f5 interfaceC0879f5) {
        super(context, b10, dataModel, impressionId, set, adConfig, j10, z10, creativeId, z22, c1100u6, interfaceC0879f5);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(dataModel, "dataModel");
        kotlin.jvm.internal.r.g(impressionId, "impressionId");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        kotlin.jvm.internal.r.g(creativeId, "creativeId");
        this.U = impressionId;
        this.V = creativeId;
        this.W = interfaceC0879f5;
        this.X = A8.class.getSimpleName();
        this.Y = "InMobi";
        this.f21306a0 = new C1172z8(this);
        this.f21307b0 = new C1158y8(this);
    }

    public final void a(View view, final boolean z10) {
        final L8 l82 = (L8) view.findViewById(Integer.MAX_VALUE);
        if (l82 != null) {
            Object tag = l82.getTag();
            final C8 c82 = tag instanceof C8 ? (C8) tag : null;
            if (c82 != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: af.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        A8.a(C8.this, z10, this, l82);
                    }
                });
            }
        }
    }

    @Override // com.inmobi.media.C1087t7
    public final void b(View view) {
        boolean K;
        if (this.f22958r || this.f22960t || !(view instanceof L8)) {
            return;
        }
        this.f22958r = true;
        Z2 z22 = this.f22948h;
        if (z22 != null) {
            z22.a();
        }
        Object tag = ((L8) view).getTag();
        if (tag instanceof C8) {
            String TAG = this.X;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            C8 c82 = (C8) tag;
            Object obj = c82.f21404t.get("didImpressionFire");
            if (kotlin.jvm.internal.r.b(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
                return;
            }
            ArrayList arrayList = c82.f21403s;
            HashMap j10 = j(c82);
            Iterator it2 = arrayList.iterator();
            List<String> list = null;
            while (it2.hasNext()) {
                C1102u8 c1102u8 = (C1102u8) it2.next();
                if (kotlin.jvm.internal.r.b("VideoImpression", c1102u8.f23028b)) {
                    K = kotlin.text.u.K(c1102u8.f23030d, "http", false, 2, null);
                    if (K) {
                        D7.a(c1102u8, j10, (C0971l7) null, this.W);
                    }
                    HashMap hashMap = c1102u8.f23031e;
                    Object obj2 = hashMap != null ? hashMap.get("referencedEvents") : null;
                    list = obj2 instanceof List ? (List) obj2 : null;
                    if (list != null) {
                        for (String str : list) {
                            c82.a(str, j10, (C0971l7) null, this.W);
                        }
                    }
                }
            }
            if (list == null || list.isEmpty()) {
                c82.a("start", j10, (C0971l7) null, this.W);
                c82.a("Impression", j10, this.O, this.W);
            }
            H7 h72 = this.f22942b.f21831e;
            if (h72 != null) {
                h72.a("Impression", j(c82), this.O, this.W);
            }
            c82.f21404t.put("didImpressionFire", Boolean.TRUE);
            AbstractC0977ld abstractC0977ld = this.f22956p;
            if (abstractC0977ld != null) {
                abstractC0977ld.a((byte) 0);
            }
            O0 o02 = this.f22963w;
            if (o02 != null) {
                o02.f();
            }
        }
    }

    @Override // com.inmobi.media.C1087t7
    public final void c(D7 asset) {
        kotlin.jvm.internal.r.g(asset, "asset");
        byte b10 = asset.f21395k;
        if (b10 != 0) {
            if (b10 == 2) {
                try {
                    if (1 == this.f22941a) {
                        super.c(asset);
                        if (!kotlin.jvm.internal.r.b("VIDEO", asset.f21387c)) {
                            InterfaceC0879f5 interfaceC0879f5 = this.W;
                            if (interfaceC0879f5 != null) {
                                String TAG = this.X;
                                kotlin.jvm.internal.r.f(TAG, "TAG");
                                ((C0894g5) interfaceC0879f5).b(TAG, "Action 2 not valid for asset of type: " + asset.f21387c);
                                return;
                            }
                            return;
                        }
                        View videoContainerView = getVideoContainerView();
                        M8 m82 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                        if (m82 != null) {
                            m82.getVideoView().c();
                            m82.getVideoView().j();
                        }
                        r();
                        return;
                    }
                    O0 o02 = this.f22963w;
                    if (o02 != null) {
                        o02.h();
                    }
                    r();
                } catch (Exception e10) {
                    InterfaceC0879f5 interfaceC0879f52 = this.W;
                    if (interfaceC0879f52 != null) {
                        String str = this.X;
                        StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "Action 2 not valid for asset of type: ");
                        a10.append(asset.f21387c);
                        ((C0894g5) interfaceC0879f52).b(str, a10.toString());
                    }
                    C1127w5 c1127w5 = C1127w5.f23075a;
                    C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                }
            } else if (b10 == 3) {
                try {
                    if (!kotlin.jvm.internal.r.b("VIDEO", asset.f21387c)) {
                        InterfaceC0879f5 interfaceC0879f53 = this.W;
                        if (interfaceC0879f53 != null) {
                            String TAG2 = this.X;
                            kotlin.jvm.internal.r.f(TAG2, "TAG");
                            ((C0894g5) interfaceC0879f53).b(TAG2, "Action 3 not valid for asset of type: " + asset.f21387c);
                            return;
                        }
                        return;
                    }
                    Ya ya2 = this.H;
                    if (ya2 != null) {
                        InterfaceC0879f5 interfaceC0879f54 = ya2.f22137i;
                        if (interfaceC0879f54 != null) {
                            String TAG3 = Ya.P0;
                            kotlin.jvm.internal.r.f(TAG3, "TAG");
                            ((C0894g5) interfaceC0879f54).a(TAG3, "replayToInterActive");
                        }
                        ya2.b("window.imraid.broadcastEvent('replay');");
                    }
                    View g10 = g();
                    if (g10 != null) {
                        C1088t8 a11 = C1087t7.a(g10);
                        if (a11 != null) {
                            a11.d();
                        }
                        ViewParent parent = g10.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup != null) {
                            viewGroup.removeView(g10);
                        }
                    }
                    View videoContainerView2 = getVideoContainerView();
                    M8 m83 = videoContainerView2 instanceof M8 ? (M8) videoContainerView2 : null;
                    if (m83 != null) {
                        m83.getVideoView().k();
                        m83.getVideoView().start();
                    }
                } catch (Exception e11) {
                    InterfaceC0879f5 interfaceC0879f55 = this.W;
                    if (interfaceC0879f55 != null) {
                        String str2 = this.X;
                        ((C0894g5) interfaceC0879f55).b(str2, Ed.a(e11, AbstractC0940j6.a(str2, "TAG", "Encountered unexpected error in handling replay action on video: ")));
                    }
                    I6.a((byte) 2, this.Y, "SDK encountered unexpected error in replaying video");
                    C1127w5 c1127w52 = C1127w5.f23075a;
                    C1127w5.f23078d.a(AbstractC0834c5.a(e11, BoxEvent.TYPE));
                }
            } else if (b10 == 1) {
                super.c(asset);
            } else if (b10 == 4) {
                try {
                    if (this.f22941a == 0) {
                        View videoContainerView3 = getVideoContainerView();
                        M8 m84 = videoContainerView3 instanceof M8 ? (M8) videoContainerView3 : null;
                        if (m84 != null) {
                            L8 videoView = m84.getVideoView();
                            Object tag = videoView.getTag();
                            C8 c82 = tag instanceof C8 ? (C8) tag : null;
                            if (videoView.getState() == 1 || c82 == null) {
                                return;
                            }
                            try {
                                a(c82, videoView);
                                return;
                            } catch (Exception e12) {
                                InterfaceC0879f5 interfaceC0879f56 = this.W;
                                if (interfaceC0879f56 != null) {
                                    String TAG4 = this.X;
                                    kotlin.jvm.internal.r.f(TAG4, "TAG");
                                    ((C0894g5) interfaceC0879f56).b(TAG4, "SDK encountered unexpected error in handling the onVideoRequestedFullScreen event; " + e12.getMessage());
                                }
                                C1127w5 c1127w53 = C1127w5.f23075a;
                                C0846d2 event = new C0846d2(e12);
                                kotlin.jvm.internal.r.g(event, "event");
                                C1127w5.f23078d.a(event);
                                return;
                            }
                        }
                        return;
                    }
                    InterfaceC0879f5 interfaceC0879f57 = this.W;
                    if (interfaceC0879f57 != null) {
                        String TAG5 = this.X;
                        kotlin.jvm.internal.r.f(TAG5, "TAG");
                        ((C0894g5) interfaceC0879f57).b(TAG5, "Invalid action! Online inline videos can be expanded to fullscreen!");
                    }
                } catch (Exception e13) {
                    InterfaceC0879f5 interfaceC0879f58 = this.W;
                    if (interfaceC0879f58 != null) {
                        String str3 = this.X;
                        ((C0894g5) interfaceC0879f58).b(str3, Ed.a(e13, AbstractC0940j6.a(str3, "TAG", "Encountered unexpected error in handling fullscreen action on video: ")));
                    }
                    I6.a((byte) 2, this.Y, "SDK encountered unexpected error in expanding video to fullscreen");
                    C1127w5 c1127w54 = C1127w5.f23075a;
                    C1127w5.f23078d.a(AbstractC0834c5.a(e13, BoxEvent.TYPE));
                }
            } else if (b10 == 5) {
                try {
                    View videoContainerView4 = getVideoContainerView();
                    M8 m85 = videoContainerView4 instanceof M8 ? (M8) videoContainerView4 : null;
                    if (m85 != null) {
                        Object tag2 = m85.getVideoView().getTag();
                        C8 c83 = tag2 instanceof C8 ? (C8) tag2 : null;
                        if (c83 != null) {
                            HashMap hashMap = c83.f21404t;
                            Boolean bool = Boolean.TRUE;
                            hashMap.put("shouldAutoPlay", bool);
                            D7 d72 = c83.f21407w;
                            if (d72 != null) {
                                d72.f21404t.put("shouldAutoPlay", bool);
                            }
                        }
                        m85.getVideoView().start();
                    }
                } catch (Exception e14) {
                    InterfaceC0879f5 interfaceC0879f59 = this.W;
                    if (interfaceC0879f59 != null) {
                        String str4 = this.X;
                        ((C0894g5) interfaceC0879f59).b(str4, Ed.a(e14, AbstractC0940j6.a(str4, "TAG", "Encountered unexpected error in handling play action on video: ")));
                    }
                    I6.a((byte) 2, this.Y, "SDK encountered unexpected error in playing video");
                    C1127w5 c1127w55 = C1127w5.f23075a;
                    C1127w5.f23078d.a(AbstractC0834c5.a(e14, BoxEvent.TYPE));
                }
            } else {
                try {
                    if (1 == this.f22941a) {
                        super.c(asset);
                        if (!kotlin.jvm.internal.r.b("VIDEO", asset.f21387c)) {
                            InterfaceC0879f5 interfaceC0879f510 = this.W;
                            if (interfaceC0879f510 != null) {
                                String TAG6 = this.X;
                                kotlin.jvm.internal.r.f(TAG6, "TAG");
                                ((C0894g5) interfaceC0879f510).b(TAG6, "Action 2 not valid for asset of type: " + asset.f21387c);
                                return;
                            }
                            return;
                        }
                        View videoContainerView5 = getVideoContainerView();
                        M8 m86 = videoContainerView5 instanceof M8 ? (M8) videoContainerView5 : null;
                        if (m86 != null) {
                            m86.getVideoView().c();
                            m86.getVideoView().j();
                        }
                        r();
                        return;
                    }
                    O0 o03 = this.f22963w;
                    if (o03 != null) {
                        o03.h();
                    }
                    r();
                } catch (Exception e15) {
                    InterfaceC0879f5 interfaceC0879f511 = this.W;
                    if (interfaceC0879f511 != null) {
                        String str5 = this.X;
                        StringBuilder a12 = AbstractC0940j6.a(str5, "TAG", "Action 2 not valid for asset of type: ");
                        a12.append(asset.f21387c);
                        ((C0894g5) interfaceC0879f511).b(str5, a12.toString());
                    }
                    C1127w5 c1127w56 = C1127w5.f23075a;
                    C1127w5.f23078d.a(AbstractC0834c5.a(e15, BoxEvent.TYPE));
                }
            }
        }
    }

    public final void d(C8 videoAsset) {
        kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
        InterfaceC0879f5 interfaceC0879f5 = this.W;
        if (interfaceC0879f5 != null) {
            String str = this.X;
            StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "Firing Q4 beacons for completion at ");
            a10.append(videoAsset.D);
            ((C0894g5) interfaceC0879f5).c(str, a10.toString());
        }
        videoAsset.f21404t.put("didQ4Fire", Boolean.TRUE);
        videoAsset.a("complete", j(videoAsset), (C0971l7) null, this.W);
        AbstractC0977ld abstractC0977ld = this.f22956p;
        if (abstractC0977ld != null) {
            abstractC0977ld.a((byte) 12);
        }
        InterfaceC0879f5 interfaceC0879f52 = this.W;
        if (interfaceC0879f52 != null) {
            String TAG = this.X;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f52).c(TAG, "onVideoQuartileEvent(Q4)");
        }
    }

    public final void e(C8 videoAsset) {
        kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
        if (this.f22960t) {
            return;
        }
        videoAsset.f21404t.put("lastMediaVolume", 0);
        videoAsset.a("mute", j(videoAsset), (C0971l7) null, this.W);
        InterfaceC0879f5 interfaceC0879f5 = this.W;
        if (interfaceC0879f5 != null) {
            String TAG = this.X;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onVideoMuted");
        }
        AbstractC0977ld abstractC0977ld = this.f22956p;
        if (abstractC0977ld != null) {
            abstractC0977ld.a((byte) 13);
        }
    }

    public final void f(C8 videoAsset) {
        kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
        if (this.f22960t) {
            return;
        }
        C1088t8 a10 = C1087t7.a(g());
        if (a10 != null) {
            a10.b();
        }
        videoAsset.a("pause", j(videoAsset), (C0971l7) null, this.W);
        InterfaceC0879f5 interfaceC0879f5 = this.W;
        if (interfaceC0879f5 != null) {
            String TAG = this.X;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onVideoPaused");
        }
        AbstractC0977ld abstractC0977ld = this.f22956p;
        if (abstractC0977ld != null) {
            abstractC0977ld.a((byte) 7);
        }
    }

    public final void g(C8 videoAsset) {
        Integer num;
        int i10;
        Integer num2;
        int i11;
        Integer num3;
        int i12;
        Integer num4;
        kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
        if (this.f22960t) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f5 = this.W;
        if (interfaceC0879f5 != null) {
            String TAG = this.X;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onVideoPlayed");
        }
        Boolean bool = null;
        if (this.f22941a == 0) {
            Object obj = videoAsset.f21404t.get("currentMediaVolume");
            if (obj instanceof Integer) {
                num = (Integer) obj;
            } else {
                num = null;
            }
            int i13 = 0;
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            Object obj2 = videoAsset.f21404t.get("lastMediaVolume");
            if (obj2 instanceof Integer) {
                num2 = (Integer) obj2;
            } else {
                num2 = null;
            }
            if (num2 != null) {
                i11 = num2.intValue();
            } else {
                i11 = 0;
            }
            if (i10 > 0 && i11 == 0) {
                i(videoAsset);
            }
            Object obj3 = videoAsset.f21404t.get("currentMediaVolume");
            if (obj3 instanceof Integer) {
                num3 = (Integer) obj3;
            } else {
                num3 = null;
            }
            if (num3 != null) {
                i12 = num3.intValue();
            } else {
                i12 = 0;
            }
            Object obj4 = videoAsset.f21404t.get("lastMediaVolume");
            if (obj4 instanceof Integer) {
                num4 = (Integer) obj4;
            } else {
                num4 = null;
            }
            if (num4 != null) {
                i13 = num4.intValue();
            }
            if (i12 == 0 && i13 > 0) {
                e(videoAsset);
            }
        }
        Object obj5 = videoAsset.f21404t.get("didStartPlaying");
        if (obj5 instanceof Boolean) {
            bool = (Boolean) obj5;
        }
        if (kotlin.jvm.internal.r.b(bool, Boolean.FALSE)) {
            videoAsset.f21404t.put("didStartPlaying", Boolean.TRUE);
            AbstractC0992md viewableAd = getViewableAd();
            if (viewableAd != null) {
                viewableAd.a((byte) 6);
            }
        }
    }

    @Override // com.inmobi.media.C1087t7, com.inmobi.media.InterfaceC1135x
    public final String getCreativeId() {
        return this.V;
    }

    @Override // com.inmobi.media.C1087t7, com.inmobi.media.InterfaceC1135x
    public final InterfaceC1121w getFullScreenEventsListener() {
        return this.f21306a0;
    }

    @Override // com.inmobi.media.C1087t7, com.inmobi.media.InterfaceC1135x
    public final String getImpressionId() {
        return this.U;
    }

    @Override // com.inmobi.media.C1087t7, com.inmobi.media.InterfaceC1135x
    public final View getVideoContainerView() {
        WeakReference weakReference = this.Z;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // com.inmobi.media.C1087t7, com.inmobi.media.InterfaceC1135x
    public final AbstractC0992md getViewableAd() {
        C1173z9 c1173z9;
        Boolean bool;
        boolean z10;
        Boolean bool2;
        boolean z11;
        VastProperties createVastPropertiesForNonSkippableMedia;
        Context j10 = j();
        if (this.f22956p == null && j10 != null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22950j;
            if (interfaceC0879f5 != null) {
                String TAG = this.f22953m;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).c(TAG, "fireLoadedAndServedBeacons");
            }
            H7 h72 = this.f22942b.f21831e;
            if (h72 != null) {
                HashMap a10 = a(h72);
                a((byte) 1, a10);
                a((byte) 2, a10);
            }
            this.f22956p = new C1071s5(this, new C1037pd(this, this.W), this.W);
            Set<Hc> set = this.f22944d;
            if (set != null) {
                for (Hc hc2 : set) {
                    try {
                        if (hc2.f21543a == 3) {
                            Object obj = hc2.f21544b.get("omidAdSession");
                            Integer num = null;
                            if (obj instanceof C1173z9) {
                                c1173z9 = (C1173z9) obj;
                            } else {
                                c1173z9 = null;
                            }
                            Object obj2 = hc2.f21544b.get("videoAutoPlay");
                            if (obj2 instanceof Boolean) {
                                bool = (Boolean) obj2;
                            } else {
                                bool = null;
                            }
                            int i10 = 0;
                            if (bool != null) {
                                z10 = bool.booleanValue();
                            } else {
                                z10 = false;
                            }
                            Object obj3 = hc2.f21544b.get("videoSkippable");
                            if (obj3 instanceof Boolean) {
                                bool2 = (Boolean) obj3;
                            } else {
                                bool2 = null;
                            }
                            if (bool2 != null) {
                                z11 = bool2.booleanValue();
                            } else {
                                z11 = false;
                            }
                            Object obj4 = hc2.f21544b.get("videoSkipOffset");
                            if (obj4 instanceof Integer) {
                                num = (Integer) obj4;
                            }
                            if (num != null) {
                                i10 = num.intValue();
                            }
                            if (z11) {
                                createVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForSkippableMedia(i10, z10, Position.STANDALONE);
                            } else {
                                createVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(z10, Position.STANDALONE);
                            }
                            VastProperties vastProperties = createVastPropertiesForNonSkippableMedia;
                            AbstractC0977ld abstractC0977ld = this.f22956p;
                            if (c1173z9 != null && abstractC0977ld != null) {
                                kotlin.jvm.internal.r.d(vastProperties);
                                this.f22956p = new F9(j10, abstractC0977ld, this, c1173z9, vastProperties, this.W);
                            } else {
                                InterfaceC0879f5 interfaceC0879f52 = this.W;
                                if (interfaceC0879f52 != null) {
                                    String TAG2 = this.X;
                                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                                    ((C0894g5) interfaceC0879f52).b(TAG2, "Did not find a OMID video ad session; the OMID decorator will not be applied.");
                                }
                            }
                        }
                    } catch (Exception e10) {
                        InterfaceC0879f5 interfaceC0879f53 = this.W;
                        if (interfaceC0879f53 != null) {
                            String str = this.X;
                            ((C0894g5) interfaceC0879f53).b(str, Ed.a(e10, AbstractC0940j6.a(str, "TAG", "Exception occurred while creating the video viewable ad : ")));
                        }
                        C1127w5 c1127w5 = C1127w5.f23075a;
                        C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                    }
                }
            }
        }
        return this.f22956p;
    }

    public final void h(C8 videoAsset) {
        kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
        if (this.f22960t) {
            return;
        }
        C1088t8 a10 = C1087t7.a(g());
        if (a10 != null) {
            a10.c();
        }
        videoAsset.a("resume", j(videoAsset), (C0971l7) null, this.W);
        InterfaceC0879f5 interfaceC0879f5 = this.W;
        if (interfaceC0879f5 != null) {
            String TAG = this.X;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onVideoResumed");
        }
        AbstractC0977ld abstractC0977ld = this.f22956p;
        if (abstractC0977ld != null) {
            abstractC0977ld.a((byte) 8);
        }
    }

    @Override // com.inmobi.media.C1087t7
    public final rd i() {
        return this.f21307b0;
    }

    public final HashMap j(C8 c82) {
        View view;
        M8 m82;
        int i10;
        String b10;
        L8 videoView;
        int a10;
        H7 h72 = c82.f21402r;
        Integer num = null;
        if (!(h72 instanceof H7)) {
            h72 = null;
        }
        HashMap hashMap = new HashMap();
        WeakReference weakReference = this.Z;
        if (weakReference != null) {
            view = (View) weakReference.get();
        } else {
            view = null;
        }
        if (view instanceof M8) {
            m82 = (M8) view;
        } else {
            m82 = null;
        }
        if (m82 != null && (videoView = m82.getVideoView()) != null) {
            a10 = lk.c.a((videoView.getDuration() * 1.0d) / 1000);
            String str = (String) hashMap.put("$MD", String.valueOf(a10));
        }
        hashMap.put("[ERRORCODE]", "405");
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 == 0) {
            i11 = (secureRandom.nextInt() & Integer.MAX_VALUE) % 10;
        }
        sb2.append(i11);
        for (int i12 = 1; i12 < 8; i12++) {
            sb2.append((secureRandom.nextInt() & Integer.MAX_VALUE) % 10);
        }
        String sb3 = sb2.toString();
        kotlin.jvm.internal.r.f(sb3, "toString(...)");
        hashMap.put("[CACHEBUSTING]", sb3);
        InterfaceC0962kd d10 = c82.d();
        if (d10 != null && (b10 = ((C0947jd) d10).b()) != null) {
            String str2 = (String) hashMap.put("[ASSETURI]", b10);
        }
        hashMap.put("$TS", String.valueOf(System.currentTimeMillis()));
        Object obj = c82.f21404t.get("seekPosition");
        if (obj instanceof Integer) {
            num = (Integer) obj;
        }
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.j0.f48060a;
        Locale locale = Locale.US;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j10 = i10;
        String format = String.format(locale, "%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j10)), Long.valueOf(timeUnit.toMinutes(j10) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(j10))), Long.valueOf(timeUnit.toSeconds(j10) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j10))), Long.valueOf(j10 - (timeUnit.toSeconds(j10) * 1000))}, 4));
        kotlin.jvm.internal.r.f(format, "format(locale, format, *args)");
        hashMap.put("[CONTENTPLAYHEAD]", format);
        if (h72 != null) {
            String str3 = (String) hashMap.put("$STS", String.valueOf(h72.f21538y));
        }
        Object obj2 = this.f22942b.f21846t;
        if (obj2 == null) {
            obj2 = new HashMap();
        }
        hashMap.putAll(obj2);
        return hashMap;
    }

    @Override // com.inmobi.media.C1087t7
    public final boolean k() {
        if (this.f22941a == 0 && f() != null) {
            return true;
        }
        return false;
    }

    @Override // com.inmobi.media.C1087t7
    public final void l() {
        M8 m82;
        super.l();
        View videoContainerView = getVideoContainerView();
        if (videoContainerView instanceof M8) {
            m82 = (M8) videoContainerView;
        } else {
            m82 = null;
        }
        if (m82 != null) {
            L8 videoView = m82.getVideoView();
            if (this.f22941a == 0 && !k() && videoView.getVideoVolume() > 0) {
                videoView.setLastVolume(-2);
                a(true);
            }
            videoView.pause();
        }
    }

    @Override // com.inmobi.media.C1087t7
    public final boolean n() {
        return !this.A;
    }

    public final void r() {
        Z2 z22 = this.f22948h;
        if (z22 != null) {
            if (!z22.f22187g.get()) {
                z22.f22184d.f22370h = 1;
                kotlin.jvm.internal.r.d(z22.f22183c);
            }
            this.f22948h.b();
        }
        AbstractC0977ld abstractC0977ld = this.f22956p;
        if (abstractC0977ld != null) {
            abstractC0977ld.a((byte) 15);
        }
    }

    public final void i(C8 videoAsset) {
        kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
        if (this.f22960t) {
            return;
        }
        videoAsset.f21404t.put("lastMediaVolume", 15);
        videoAsset.a("unmute", j(videoAsset), (C0971l7) null, this.W);
        InterfaceC0879f5 interfaceC0879f5 = this.W;
        if (interfaceC0879f5 != null) {
            String TAG = this.X;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onVideoUnMuted");
        }
        AbstractC0977ld abstractC0977ld = this.f22956p;
        if (abstractC0977ld != null) {
            abstractC0977ld.a((byte) 14);
        }
    }

    public static final void a(C8 c82, boolean z10, A8 this$0, L8 l82) {
        int videoVolume;
        int lastVolume;
        int videoVolume2;
        int lastVolume2;
        int videoVolume3;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        c82.f21404t.put("visible", Boolean.valueOf(z10));
        if (z10 && !this$0.f22961u) {
            c82.f21404t.put("lastVisibleTimestamp", Long.valueOf(SystemClock.uptimeMillis()));
            if (l82.getPauseScheduled() && l82.getMediaPlayer() != null) {
                if (c82.c()) {
                    l82.k();
                } else {
                    l82.c();
                }
            }
            Handler handler = l82.f21679s;
            if (handler != null) {
                handler.removeMessages(0);
            }
            l82.f21680t = false;
            kotlin.jvm.internal.r.d(l82);
            if (this$0.f22941a == 0 && !this$0.k() && (videoVolume3 = l82.getVideoVolume()) != l82.getLastVolume() && l82.isPlaying()) {
                this$0.a(videoVolume3 <= 0);
                l82.setLastVolume(videoVolume3);
            }
            if (this$0.f22941a == 0 && !this$0.k() && !c82.B && !l82.isPlaying() && l82.getState() == 5 && (videoVolume2 = l82.getVideoVolume()) != (lastVolume2 = l82.getLastVolume()) && lastVolume2 > 0) {
                this$0.a(true);
                l82.setLastVolume(videoVolume2);
            }
            if (1 == l82.getState()) {
                C0897g8 mediaPlayer = l82.getMediaPlayer();
                if (mediaPlayer == null) {
                    return;
                }
                mediaPlayer.f22495b = 3;
                return;
            } else if (2 == l82.getState() || 4 == l82.getState() || (5 == l82.getState() && c82.B)) {
                l82.start();
                return;
            } else {
                return;
            }
        }
        kotlin.jvm.internal.r.d(l82);
        if (this$0.f22941a == 0 && !this$0.k() && !this$0.f22961u && (videoVolume = l82.getVideoVolume()) != (lastVolume = l82.getLastVolume()) && lastVolume > 0) {
            this$0.a(true);
            l82.setLastVolume(videoVolume);
        }
        l82.a(c82.E);
    }

    public final void b(C8 videoAsset, L8 videoView) {
        kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
        kotlin.jvm.internal.r.g(videoView, "videoView");
        InterfaceC0879f5 interfaceC0879f5 = this.W;
        if (interfaceC0879f5 != null) {
            String TAG = this.X;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onVideoViewCreated");
        }
        videoView.setIsLockScreen(this.D);
        ViewParent parent = videoView.getParent();
        M8 m82 = parent instanceof M8 ? (M8) parent : null;
        if (m82 != null) {
            this.Z = new WeakReference(m82);
            E8 mediaController = m82.getVideoView().getMediaController();
            if (mediaController != null) {
                mediaController.setVideoAd(this);
            }
        }
    }

    @Override // com.inmobi.media.C1087t7, com.inmobi.media.InterfaceC1135x
    public final void b() {
        L8 videoView;
        if (this.f22960t) {
            return;
        }
        View videoContainerView = getVideoContainerView();
        M8 m82 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
        if (m82 != null && (videoView = m82.getVideoView()) != null) {
            videoView.g();
        }
        super.b();
    }

    public final void a(boolean z10) {
        O0 o02;
        if (this.f22941a != 0 || k() || (o02 = this.f22963w) == null) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f5 = o02.f21777a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).a(e10, "onAudioStateChanged");
        }
        if (o02.f21777a.Z()) {
            return;
        }
        E0 e02 = (E0) o02.f21778b.get();
        if (e02 != null) {
            e02.a(z10);
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = o02.f21777a.f21876j;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).b("InMobi", "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void b(C8 videoAsset) {
        HashMap hashMap;
        kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
        if (this.f22960t) {
            return;
        }
        Object obj = videoAsset.f21404t.get("didRequestFullScreen");
        if (kotlin.jvm.internal.r.b(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
            HashMap hashMap2 = videoAsset.f21404t;
            Boolean bool = Boolean.FALSE;
            hashMap2.put("didRequestFullScreen", bool);
            D7 d72 = videoAsset.f21407w;
            if (d72 != null && (hashMap = d72.f21404t) != null) {
                hashMap.put("didRequestFullScreen", bool);
            }
            a();
            videoAsset.f21404t.put("isFullScreen", bool);
        }
    }

    public final void a(C8 videoAsset, int i10) {
        kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
        if (this.f22960t) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f5 = this.W;
        if (interfaceC0879f5 != null) {
            String str = this.X;
            ((C0894g5) interfaceC0879f5).a(str, AbstractC1144x8.a(str, "TAG", "Moat onVideoError + ", i10));
        }
        videoAsset.a("error", j(videoAsset), (C0971l7) null, this.W);
        InterfaceC0879f5 interfaceC0879f52 = this.W;
        if (interfaceC0879f52 != null) {
            String TAG = this.X;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f52).c(TAG, "onVideoError");
        }
        AbstractC0977ld abstractC0977ld = this.f22956p;
        if (abstractC0977ld != null) {
            abstractC0977ld.a((byte) 17);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
        if (r0.isPlaying() == true) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.inmobi.media.C8 r7, com.inmobi.media.L8 r8) {
        /*
            r6 = this;
            boolean r0 = r6.f22960t
            if (r0 != 0) goto Lc1
            java.lang.ref.WeakReference r0 = r6.f22964x
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto Le
            goto Lc1
        Le:
            java.util.HashMap r0 = r7.f21404t
            java.lang.String r1 = "didRequestFullScreen"
            java.lang.Object r0 = r0.get(r1)
            boolean r2 = r0 instanceof java.lang.Boolean
            if (r2 == 0) goto L1d
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L1e
        L1d:
            r0 = 0
        L1e:
            r2 = 0
            if (r0 == 0) goto L26
            boolean r0 = r0.booleanValue()
            goto L27
        L26:
            r0 = r2
        L27:
            if (r0 != 0) goto Lc1
            java.util.HashMap r0 = r7.f21404t
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r0.put(r1, r3)
            int r1 = r8.getCurrentPosition()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r4 = "seekPosition"
            r0.put(r4, r1)
            int r1 = r8.getVolume()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r5 = "lastMediaVolume"
            r0.put(r5, r1)
            com.inmobi.media.g8 r0 = r8.getMediaPlayer()
            if (r0 == 0) goto L59
            boolean r0 = r0.isPlaying()
            r1 = 1
            if (r0 != r1) goto L59
            goto L5a
        L59:
            r1 = r2
        L5a:
            if (r1 == 0) goto L6c
            com.inmobi.media.g8 r0 = r8.getMediaPlayer()
            if (r0 == 0) goto L65
            r0.pause()
        L65:
            com.inmobi.media.F7 r0 = r8.getAudioFocusManager$media_release()
            r0.a()
        L6c:
            com.inmobi.media.g8 r0 = r8.getMediaPlayer()
            if (r0 != 0) goto L73
            goto L76
        L73:
            r1 = 4
            r0.f22494a = r1
        L76:
            java.util.HashMap r0 = r7.f21404t
            java.lang.String r1 = "isFullScreen"
            r0.put(r1, r3)
            java.util.HashMap r7 = r7.f21404t
            com.inmobi.media.g8 r8 = r8.getMediaPlayer()
            if (r8 == 0) goto L89
            int r2 = r8.getCurrentPosition()
        L89:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            r7.put(r4, r8)
            com.inmobi.media.f5 r7 = r6.f22950j
            if (r7 == 0) goto La2
            java.lang.String r8 = r6.f22953m
            java.lang.String r0 = "TAG"
            kotlin.jvm.internal.r.f(r8, r0)
            com.inmobi.media.g5 r7 = (com.inmobi.media.C0894g5) r7
            java.lang.String r0 = "launchFullscreen"
            r7.c(r8, r0)
        La2:
            com.inmobi.media.t7 r7 = com.inmobi.media.C1087t7.c(r6)
            if (r7 != 0) goto La9
            goto Lc1
        La9:
            com.inmobi.media.O0 r8 = r7.f22963w
            if (r8 == 0) goto Lb0
            r8.e()
        Lb0:
            com.inmobi.media.A r8 = r6.M
            int r0 = r6.hashCode()
            com.inmobi.media.m7 r1 = new com.inmobi.media.m7
            r1.<init>(r6, r7)
            r8.getClass()
            com.inmobi.media.A.a(r0, r1)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.A8.a(com.inmobi.media.C8, com.inmobi.media.L8):void");
    }

    public final void c(C8 videoAsset) {
        kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
        InterfaceC0879f5 interfaceC0879f5 = this.W;
        if (interfaceC0879f5 != null) {
            String TAG = this.X;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "Video completed; rewards, if any, will be unlocked and end-card displayed");
        }
        Object obj = videoAsset.f21404t.get("didSignalVideoCompleted");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        Z2 z22 = this.f22948h;
        if (z22 != null) {
            if (!z22.f22187g.get()) {
                z22.f22184d.f22371i = 1;
                kotlin.jvm.internal.r.d(z22.f22183c);
            }
            this.f22948h.b();
        }
        if (kotlin.jvm.internal.r.b(bool, Boolean.TRUE)) {
            InterfaceC0879f5 interfaceC0879f52 = this.W;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.X;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).c(TAG2, "Ignoring callback onAdRewardsUnlocked(), as it is only fired after first time video is played.");
            }
        } else {
            q();
            O0 o02 = this.f22963w;
            if (o02 != null) {
                InterfaceC0879f5 interfaceC0879f53 = o02.f21777a.f21876j;
                if (interfaceC0879f53 != null) {
                    String e10 = Q0.e();
                    kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f53).a(e10, "onMediaPlaybackComplete");
                }
                if (!o02.f21777a.Z()) {
                    E0 e02 = (E0) o02.f21778b.get();
                    if (e02 != null) {
                        e02.f();
                    } else {
                        InterfaceC0879f5 interfaceC0879f54 = o02.f21777a.f21876j;
                        if (interfaceC0879f54 != null) {
                            ((C0894g5) interfaceC0879f54).b("InMobi", "Listener was garbage collected.Unable to give callback");
                        }
                    }
                }
            }
        }
        if (1 == this.f22941a) {
            b((D7) videoAsset);
        }
    }
}
