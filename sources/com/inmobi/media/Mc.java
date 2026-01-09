package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.Mc;
import com.inmobi.media.Q0;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class Mc extends E0 {

    /* renamed from: h  reason: collision with root package name */
    public static final Lc f21719h = new Lc();

    /* renamed from: i  reason: collision with root package name */
    private static final String f21720i = "Mc";

    /* renamed from: j  reason: collision with root package name */
    public static final String f21721j = "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ";

    /* renamed from: k  reason: collision with root package name */
    public static final String f21722k = "Ad show is already called. Please wait for the the ad to be shown.";

    /* renamed from: l  reason: collision with root package name */
    public static final String f21723l = "preload() and load() cannot be called on the same instance, please use a different instance.";

    /* renamed from: m  reason: collision with root package name */
    public static final String f21724m = "Please make an ad request first in order to start loading the ad.";

    /* renamed from: n  reason: collision with root package name */
    public static final String f21725n = "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ";

    /* renamed from: a  reason: collision with root package name */
    private byte f21726a;

    /* renamed from: b  reason: collision with root package name */
    private Boolean f21727b;

    /* renamed from: c  reason: collision with root package name */
    private PublisherCallbacks f21728c;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f21729d = new Handler(Looper.getMainLooper());

    /* renamed from: e  reason: collision with root package name */
    private AdMetaInfo f21730e;

    /* renamed from: f  reason: collision with root package name */
    private InterfaceC0879f5 f21731f;

    /* renamed from: g  reason: collision with root package name */
    private WatermarkData f21732g;

    public final void a(byte b10) {
        this.f21726a = b10;
    }

    public final void b(PublisherCallbacks publisherCallbacks) {
        this.f21728c = publisherCallbacks;
    }

    @Override // com.inmobi.media.E0
    public void c(AdMetaInfo info) {
        kotlin.jvm.internal.r.g(info, "info");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onAdLoadSucceeded " + this);
        }
        this.f21730e = info;
        Q0 j10 = j();
        if (j10 != null) {
            j10.b((byte) 1);
        }
    }

    public final void d(AdMetaInfo adMetaInfo) {
        this.f21730e = adMetaInfo;
    }

    @Override // com.inmobi.media.E0
    public void e() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onAdWillShow " + this);
        }
        byte b10 = this.f21726a;
        if (b10 != 4 && b10 != 5) {
            this.f21729d.post(new Runnable() { // from class: af.j1
                @Override // java.lang.Runnable
                public final void run() {
                    Mc.b(Mc.this);
                }
            });
            InterfaceC0879f5 interfaceC0879f52 = this.f21731f;
            if (interfaceC0879f52 != null) {
                String TAG2 = f21720i;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).d(TAG2, "AdManager state - WILL_DISPLAY");
            }
            this.f21726a = (byte) 4;
        }
    }

    @Override // com.inmobi.media.E0
    public void h() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onUserLeftApplication " + this);
        }
        this.f21729d.post(new Runnable() { // from class: af.i1
            @Override // java.lang.Runnable
            public final void run() {
                Mc.c(Mc.this);
            }
        });
    }

    public abstract Q0 j();

    public final JSONObject k() {
        JSONObject bidInfo;
        AdMetaInfo adMetaInfo = this.f21730e;
        if (adMetaInfo == null || (bidInfo = adMetaInfo.getBidInfo()) == null) {
            return new JSONObject();
        }
        return bidInfo;
    }

    public final PublisherCallbacks l() {
        return this.f21728c;
    }

    public final String m() {
        String creativeID;
        AdMetaInfo adMetaInfo = this.f21730e;
        if (adMetaInfo == null || (creativeID = adMetaInfo.getCreativeID()) == null) {
            return "";
        }
        return creativeID;
    }

    public final AdMetaInfo n() {
        return this.f21730e;
    }

    public final byte o() {
        if (v()) {
            return (byte) 2;
        }
        return (byte) 1;
    }

    public final InterfaceC0879f5 p() {
        return this.f21731f;
    }

    public final byte q() {
        return this.f21726a;
    }

    public final Handler s() {
        return this.f21729d;
    }

    public final WatermarkData t() {
        return this.f21732g;
    }

    public final Boolean u() {
        return this.f21727b;
    }

    public final boolean v() {
        PublisherCallbacks publisherCallbacks = this.f21728c;
        if (publisherCallbacks != null && publisherCallbacks.getType() == 1) {
            return true;
        }
        return false;
    }

    public void w() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "submitAdLoadCalled " + this);
        }
        Q0 j10 = j();
        if (j10 != null) {
            j10.t0();
        }
    }

    public final void a(Boolean bool) {
        this.f21727b = bool;
    }

    public final void b(WatermarkData watermarkData) {
        this.f21732g = watermarkData;
    }

    public final void a(InterfaceC0879f5 interfaceC0879f5) {
        this.f21731f = interfaceC0879f5;
    }

    public final void b(final Q0 q02, final InMobiAdRequestStatus status) {
        kotlin.jvm.internal.r.g(status, "status");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onLoadFailure " + this);
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21731f;
        if (interfaceC0879f52 != null) {
            String TAG2 = f21720i;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f52).d(TAG2, "AdManager state - LOAD_FAILED");
        }
        this.f21726a = (byte) 3;
        this.f21729d.post(new Runnable() { // from class: af.r1
            @Override // java.lang.Runnable
            public final void run() {
                Mc.a(Q0.this, this, status);
            }
        });
    }

    public static final void a(Q0 q02, Mc this$0, InMobiAdRequestStatus status) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(status, "$status");
        if (q02 != null) {
            q02.b((byte) 1);
        }
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "callback - onAdLoadFailed");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdLoadFailed(status);
        }
        InterfaceC0879f5 interfaceC0879f52 = this$0.f21731f;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a();
        }
    }

    public static final void c(Mc this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "callback - onUserLeftApplication");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onUserLeftApplication();
        }
    }

    @Override // com.inmobi.media.E0
    public void b(AdMetaInfo info) {
        Q0 j10;
        kotlin.jvm.internal.r.g(info, "info");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onAdFetchSuccess " + this);
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21731f;
        if (interfaceC0879f52 != null) {
            String TAG2 = f21720i;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f52).d(TAG2, "AdManager state - FETCHED");
        }
        this.f21726a = (byte) 7;
        if (!v() || (j10 = j()) == null) {
            return;
        }
        j10.b((byte) 2);
    }

    @Override // com.inmobi.media.E0
    public void a(final InMobiAdRequestStatus status) {
        kotlin.jvm.internal.r.g(status, "status");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onAdFetchFailed " + this);
        }
        this.f21726a = (byte) 3;
        this.f21729d.post(new Runnable() { // from class: af.m1
            @Override // java.lang.Runnable
            public final void run() {
                Mc.a(Mc.this, status);
            }
        });
    }

    public static final void a(Mc this$0, InMobiAdRequestStatus status) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(status, "$status");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "callback - onAdFetchFailed");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdFetchFailed(status);
        }
        InterfaceC0879f5 interfaceC0879f52 = this$0.f21731f;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a();
        }
    }

    public static final void b(Mc this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "callback - onAdWillShow");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdWillDisplay();
        }
    }

    @Override // com.inmobi.media.E0
    public void a(final AdMetaInfo info) {
        kotlin.jvm.internal.r.g(info, "info");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onAdDisplayed " + this);
        }
        if (this.f21726a != 5) {
            this.f21730e = info;
            this.f21729d.post(new Runnable() { // from class: af.p1
                @Override // java.lang.Runnable
                public final void run() {
                    Mc.a(Mc.this, info);
                }
            });
            InterfaceC0879f5 interfaceC0879f52 = this.f21731f;
            if (interfaceC0879f52 != null) {
                String TAG2 = f21720i;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).d(TAG2, "AdManager state - DISPLAYED");
            }
            this.f21726a = (byte) 5;
        }
    }

    @Override // com.inmobi.media.E0
    public void b(final Map<Object, ? extends Object> rewards) {
        kotlin.jvm.internal.r.g(rewards, "rewards");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onAdRewardActionCompleted " + this);
        }
        this.f21729d.post(new Runnable() { // from class: af.n1
            @Override // java.lang.Runnable
            public final void run() {
                Mc.b(Mc.this, rewards);
            }
        });
    }

    public static final void b(Mc this$0, Map rewards) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(rewards, "$rewards");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "callback - onRewardsUnlocked");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRewardsUnlocked(rewards);
        }
    }

    @Override // com.inmobi.media.E0
    public void b(final InMobiAdRequestStatus reason) {
        kotlin.jvm.internal.r.g(reason, "reason");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onRequestCreationFailed " + this);
        }
        this.f21729d.post(new Runnable() { // from class: af.l1
            @Override // java.lang.Runnable
            public final void run() {
                Mc.b(Mc.this, reason);
            }
        });
    }

    public static final void a(Mc this$0, AdMetaInfo info) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(info, "$info");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "callback - onAdDisplayed");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayed(info);
        }
    }

    public static final void b(Mc this$0, InMobiAdRequestStatus reason) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(reason, "$reason");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "callback - onRequestPayloadCreationFailed");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRequestPayloadCreationFailed(reason);
        }
        InterfaceC0879f5 interfaceC0879f52 = this$0.f21731f;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a();
        }
    }

    public static /* synthetic */ void r() {
    }

    @Override // com.inmobi.media.E0
    public void a(Q0 q02, InMobiAdRequestStatus status) {
        kotlin.jvm.internal.r.g(status, "status");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onAdLoadFailed " + this);
        }
        b(q02, status);
    }

    @Override // com.inmobi.media.E0
    public void b() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onAdDismissed " + this);
        }
        this.f21729d.post(new Runnable() { // from class: af.o1
            @Override // java.lang.Runnable
            public final void run() {
                Mc.a(Mc.this);
            }
        });
        InterfaceC0879f5 interfaceC0879f52 = this.f21731f;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a();
        }
    }

    @Override // com.inmobi.media.E0
    public void a(final Map<Object, ? extends Object> params) {
        kotlin.jvm.internal.r.g(params, "params");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onAdInteraction " + this);
        }
        this.f21729d.post(new Runnable() { // from class: af.h1
            @Override // java.lang.Runnable
            public final void run() {
                Mc.a(Mc.this, params);
            }
        });
    }

    public static final void a(Mc this$0, Map params) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(params, "$params");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "callback - onAdClicked");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdClicked(params);
        }
    }

    public final void a(PublisherCallbacks callbacks) {
        kotlin.jvm.internal.r.g(callbacks, "callbacks");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "getSignals " + this);
        }
        if (j() != null) {
            Q0 j10 = j();
            if (j10 != null) {
                j10.y0();
            }
            this.f21728c = callbacks;
            Q0 j11 = j();
            if (j11 != null) {
                j11.P();
            }
        }
    }

    public void a(byte[] bArr, PublisherCallbacks callbacks) {
        Q0 j10;
        Q0 j11;
        kotlin.jvm.internal.r.g(callbacks, "callbacks");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "load " + this);
        }
        if (kotlin.jvm.internal.r.b(this.f21727b, Boolean.TRUE)) {
            I6.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
            InterfaceC0879f5 interfaceC0879f52 = this.f21731f;
            if (interfaceC0879f52 != null) {
                String TAG2 = f21720i;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).a(TAG2, "Cannot call load(byte[]) API after load() API is called");
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            Q0 j12 = j();
            if (j12 != null) {
                j12.a((short) 2140);
                return;
            }
            return;
        }
        this.f21727b = Boolean.FALSE;
        this.f21726a = (byte) 1;
        InterfaceC0879f5 interfaceC0879f53 = this.f21731f;
        if (interfaceC0879f53 != null && (j11 = j()) != null) {
            j11.a(interfaceC0879f53);
        }
        if (j() == null || (j10 = j()) == null || !j10.e((byte) 1)) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f21731f;
        if (interfaceC0879f54 != null) {
            String TAG3 = f21720i;
            kotlin.jvm.internal.r.f(TAG3, "TAG");
            ((C0894g5) interfaceC0879f54).a(TAG3, "load starting. Started INTERNAL_LOAD_TIMER");
        }
        this.f21728c = callbacks;
        Q0 j13 = j();
        if (j13 != null) {
            j13.a(bArr);
        }
    }

    @Override // com.inmobi.media.E0
    public void a(final byte[] request) {
        kotlin.jvm.internal.r.g(request, "request");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onRequestCreated " + this);
        }
        this.f21729d.post(new Runnable() { // from class: af.q1
            @Override // java.lang.Runnable
            public final void run() {
                Mc.a(Mc.this, request);
            }
        });
    }

    public static final void a(Mc this$0, byte[] request) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(request, "$request");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "callback - onRequestPayloadCreated");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRequestPayloadCreated(request);
        }
        InterfaceC0879f5 interfaceC0879f52 = this$0.f21731f;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a();
        }
    }

    public void a(WatermarkData watermarkData) {
        kotlin.jvm.internal.r.g(watermarkData, "watermarkData");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String str = f21720i;
            StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "setWatermark - ");
            a10.append(watermarkData.getWatermarkBase64EncodedString());
            ((C0894g5) interfaceC0879f5).c(str, a10.toString());
        }
        this.f21732g = watermarkData;
    }

    public final boolean a(String tag, String placementString, PublisherCallbacks publisherCallbacks) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(placementString, "placementString");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c(tag, "canProceedToLoad " + this);
        }
        PublisherCallbacks publisherCallbacks2 = this.f21728c;
        if (publisherCallbacks2 != null && publisherCallbacks != null && publisherCallbacks2.getType() != publisherCallbacks.getType()) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, f21723l);
            InterfaceC0879f5 interfaceC0879f52 = this.f21731f;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b(tag, f21723l);
            }
            Q0 j10 = j();
            if (j10 != null) {
                j10.a((short) 2005);
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            return false;
        }
        byte b10 = this.f21726a;
        if (b10 == 8) {
            I6.a((byte) 1, tag, f21725n + placementString);
            InterfaceC0879f5 interfaceC0879f53 = this.f21731f;
            if (interfaceC0879f53 != null) {
                ((C0894g5) interfaceC0879f53).b(tag, AbstractC0889g0.a(f21725n, placementString));
            }
            Q0 j11 = j();
            if (j11 != null) {
                j11.a((short) 2002);
                return false;
            }
            return false;
        } else if (b10 == 1) {
            I6.a((byte) 1, tag, f21725n + placementString);
            InterfaceC0879f5 interfaceC0879f54 = this.f21731f;
            if (interfaceC0879f54 != null) {
                ((C0894g5) interfaceC0879f54).b(tag, AbstractC0889g0.a(f21725n, placementString));
            }
            Q0 j12 = j();
            if (j12 != null) {
                j12.a((short) 2001);
                return false;
            }
            return false;
        } else if (b10 != 5) {
            if (b10 != 0) {
            }
            return true;
        } else {
            I6.a((byte) 1, tag, f21721j + placementString);
            InterfaceC0879f5 interfaceC0879f55 = this.f21731f;
            if (interfaceC0879f55 != null) {
                ((C0894g5) interfaceC0879f55).b(tag, AbstractC0889g0.a(f21721j, placementString));
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
            Q0 j13 = j();
            if (j13 != null) {
                j13.b((short) 2003);
                return false;
            }
            return false;
        }
    }

    public final boolean a(String tag, String placementString) {
        kotlin.jvm.internal.r.g(tag, "tag");
        kotlin.jvm.internal.r.g(placementString, "placementString");
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "canRender " + this);
        }
        byte b10 = this.f21726a;
        if (b10 == 1) {
            I6.a((byte) 1, tag, f21725n + placementString);
            InterfaceC0879f5 interfaceC0879f52 = this.f21731f;
            if (interfaceC0879f52 != null) {
                String TAG2 = f21720i;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).b(TAG2, "adload in progress");
            }
            Q0 j10 = j();
            if (j10 != null) {
                j10.b((short) 2129);
                return false;
            }
            return false;
        } else if (b10 == 8) {
            I6.a((byte) 1, tag, f21725n + placementString);
            InterfaceC0879f5 interfaceC0879f53 = this.f21731f;
            if (interfaceC0879f53 != null) {
                String TAG3 = f21720i;
                kotlin.jvm.internal.r.f(TAG3, "TAG");
                ((C0894g5) interfaceC0879f53).b(TAG3, "ad loading into view is in progress");
            }
            Q0 j11 = j();
            if (j11 != null) {
                j11.b((short) 2164);
                return false;
            }
            return false;
        } else if (b10 != 5) {
            if (b10 == 7) {
                return true;
            }
            InterfaceC0879f5 interfaceC0879f54 = this.f21731f;
            if (interfaceC0879f54 != null) {
                String TAG4 = f21720i;
                kotlin.jvm.internal.r.f(TAG4, "TAG");
                ((C0894g5) interfaceC0879f54).b(TAG4, "ad in illegal state");
            }
            Q0 j12 = j();
            if (j12 != null) {
                j12.b((short) 2165);
            }
            Q0 j13 = j();
            if (j13 != null) {
                j13.m0();
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            throw new IllegalStateException(f21724m);
        } else {
            I6.a((byte) 1, tag, f21721j + placementString);
            InterfaceC0879f5 interfaceC0879f55 = this.f21731f;
            if (interfaceC0879f55 != null) {
                String TAG5 = f21720i;
                kotlin.jvm.internal.r.f(TAG5, "TAG");
                ((C0894g5) interfaceC0879f55).b(TAG5, "ad active before renderAd");
            }
            Q0 j14 = j();
            if (j14 != null) {
                j14.b((short) 2130);
            }
            Q0 j15 = j();
            if (j15 != null) {
                j15.m0();
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
            return false;
        }
    }

    public static final void a(Mc this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "callback - onAdDismissed");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDismissed();
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this$0.f21731f;
        if (interfaceC0879f52 != null) {
            String TAG2 = f21720i;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f52).b(TAG2, "callback is null");
        }
    }

    @Override // com.inmobi.media.E0
    public void a(final C1064rc c1064rc) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onAdImpression " + this);
        }
        this.f21729d.post(new Runnable() { // from class: af.s1
            @Override // java.lang.Runnable
            public final void run() {
                Mc.a(Mc.this, c1064rc);
            }
        });
    }

    public static final void a(Mc this$0, C1064rc c1064rc) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (this$0.f21728c == null) {
            InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
            if (interfaceC0879f5 != null) {
                String TAG = f21720i;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).b(TAG, "callback is null");
            }
            if (c1064rc != null) {
                c1064rc.c();
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this$0.f21731f;
        if (interfaceC0879f52 != null) {
            String TAG2 = f21720i;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG2, "callback - onAdImpression");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdImpression(c1064rc);
        }
    }

    @Override // com.inmobi.media.E0
    public void a(final B1 audioStatusInternal) {
        kotlin.jvm.internal.r.g(audioStatusInternal, "audioStatusInternal");
        this.f21729d.post(new Runnable() { // from class: af.k1
            @Override // java.lang.Runnable
            public final void run() {
                Mc.a(Mc.this, audioStatusInternal);
            }
        });
    }

    public static final void a(Mc this$0, B1 audioStatusInternal) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(audioStatusInternal, "$audioStatusInternal");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String str = f21720i;
            StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "callback - onAudioStatusChanged - ");
            a10.append(audioStatusInternal.f21320a);
            ((C0894g5) interfaceC0879f5).a(str, a10.toString());
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAudioStatusChanged(audioStatusInternal);
        }
    }

    @Override // com.inmobi.media.E0
    public void a(final String log) {
        kotlin.jvm.internal.r.g(log, "log");
        this.f21729d.post(new Runnable() { // from class: af.g1
            @Override // java.lang.Runnable
            public final void run() {
                Mc.a(Mc.this, log);
            }
        });
    }

    public static final void a(Mc this$0, String log) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(log, "$log");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "callback - onImraidLog");
        }
        PublisherCallbacks publisherCallbacks = this$0.f21728c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onImraidLog(log);
        }
    }

    public void a(short s10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21731f;
        if (interfaceC0879f5 != null) {
            String TAG = f21720i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "submitAdLoadDroppedAtSDK " + this);
        }
        Q0 j10 = j();
        if (j10 != null) {
            j10.a(s10);
        }
    }
}
