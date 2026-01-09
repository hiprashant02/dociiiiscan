package com.inmobi.ads;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import com.inmobi.media.AbstractC0834c5;
import com.inmobi.media.AbstractC0912h8;
import com.inmobi.media.AbstractC1101u7;
import com.inmobi.media.C0894g5;
import com.inmobi.media.C1064rc;
import com.inmobi.media.C1115v7;
import com.inmobi.media.C1116v8;
import com.inmobi.media.C1127w5;
import com.inmobi.media.C7;
import com.inmobi.media.I6;
import com.inmobi.media.InterfaceC0879f5;
import com.inmobi.media.Kb;
import com.inmobi.media.Lb;
import com.inmobi.media.N3;
import com.inmobi.media.Y9;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class InMobiNative {
    public static final Companion Companion = new Companion(null);

    /* renamed from: j  reason: collision with root package name */
    public static final String f21251j = "InMobiNative";

    /* renamed from: a  reason: collision with root package name */
    public final C1116v8 f21252a;

    /* renamed from: b  reason: collision with root package name */
    public final NativeCallbacks f21253b;

    /* renamed from: c  reason: collision with root package name */
    public AbstractC1101u7 f21254c;

    /* renamed from: d  reason: collision with root package name */
    public VideoEventListener f21255d;

    /* renamed from: e  reason: collision with root package name */
    public WeakReference f21256e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f21257f;

    /* renamed from: g  reason: collision with root package name */
    public final Y9 f21258g;

    /* renamed from: h  reason: collision with root package name */
    public WeakReference f21259h;

    /* renamed from: i  reason: collision with root package name */
    public LockScreenListener f21260i;

    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion(j jVar) {
        }
    }

    /* loaded from: classes2.dex */
    public interface LockScreenListener {
        void onActionRequired(InMobiNative inMobiNative);
    }

    /* loaded from: classes2.dex */
    public static final class NativeCallbacks extends AbstractC0912h8 {

        /* renamed from: b  reason: collision with root package name */
        private boolean f21261b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NativeCallbacks(InMobiNative inMobiNative) {
            super(inMobiNative);
            r.g(inMobiNative, "inMobiNative");
            this.f21261b = true;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public byte getType() {
            return (byte) 0;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdClicked(Map<Object, ? extends Object> params) {
            r.g(params, "params");
            InMobiNative ad2 = getNativeRef().get();
            if (ad2 == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            AbstractC1101u7 mPubListener = ad2.getMPubListener();
            if (mPubListener != null) {
                r.g(ad2, "ad");
                ((C1115v7) mPubListener).f23050a.onAdClicked(ad2);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdDismissed() {
            InMobiNative ad2 = getNativeRef().get();
            if (ad2 == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            AbstractC1101u7 mPubListener = ad2.getMPubListener();
            if (mPubListener != null) {
                r.g(ad2, "ad");
                ((C1115v7) mPubListener).f23050a.onAdFullScreenDismissed(ad2);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdDisplayed(AdMetaInfo info) {
            r.g(info, "info");
            InMobiNative ad2 = getNativeRef().get();
            if (ad2 == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            AbstractC1101u7 mPubListener = ad2.getMPubListener();
            if (mPubListener != null) {
                r.g(ad2, "ad");
                ((C1115v7) mPubListener).f23050a.onAdFullScreenDisplayed(ad2);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchFailed(InMobiAdRequestStatus status) {
            r.g(status, "status");
            onAdLoadFailed(status);
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchSuccessful(AdMetaInfo info) {
            r.g(info, "info");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            AbstractC1101u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                mPubListener.a(inMobiNative, info);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdImpressed() {
            InMobiNative ad2 = getNativeRef().get();
            if (ad2 == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            AbstractC1101u7 mPubListener = ad2.getMPubListener();
            if (mPubListener != null) {
                r.g(ad2, "ad");
                ((C1115v7) mPubListener).f23050a.onAdImpressed(ad2);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdImpression(C1064rc c1064rc) {
            AbstractC1101u7 abstractC1101u7;
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative != null) {
                abstractC1101u7 = inMobiNative.getMPubListener();
            } else {
                abstractC1101u7 = null;
            }
            if (abstractC1101u7 == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                if (c1064rc != null) {
                    c1064rc.c();
                    return;
                }
                return;
            }
            abstractC1101u7.a(inMobiNative);
            if (c1064rc != null) {
                c1064rc.d();
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdLoadFailed(InMobiAdRequestStatus status) {
            r.g(status, "status");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else if (!this.f21261b) {
                this.f21261b = true;
                AbstractC1101u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    mPubListener.a(inMobiNative, status);
                }
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdLoadSucceeded(AdMetaInfo info) {
            r.g(info, "info");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
            } else if (!this.f21261b) {
                this.f21261b = true;
                AbstractC1101u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    mPubListener.b(inMobiNative, info);
                }
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdWillDisplay() {
            InMobiNative ad2 = getNativeRef().get();
            if (ad2 == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            LockScreenListener lockScreenListener = ad2.f21260i;
            if (lockScreenListener != null) {
                lockScreenListener.onActionRequired(ad2);
            }
            AbstractC1101u7 mPubListener = ad2.getMPubListener();
            if (mPubListener != null) {
                r.g(ad2, "ad");
                ((C1115v7) mPubListener).f23050a.onAdFullScreenWillDisplay(ad2);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAudioStateChanged(boolean z10) {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            VideoEventListener videoEventListener = inMobiNative.f21255d;
            if (videoEventListener != null) {
                videoEventListener.onAudioStateChanged(inMobiNative, z10);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onRequestPayloadCreated(byte[] request) {
            r.g(request, "request");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            AbstractC1101u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                ((C1115v7) mPubListener).f23050a.onRequestPayloadCreated(request);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onRequestPayloadCreationFailed(InMobiAdRequestStatus status) {
            r.g(status, "reason");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            AbstractC1101u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                r.g(status, "status");
                ((C1115v7) mPubListener).f23050a.onRequestPayloadCreationFailed(status);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onUserLeftApplication() {
            InMobiNative ad2 = getNativeRef().get();
            if (ad2 == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            LockScreenListener lockScreenListener = ad2.f21260i;
            if (lockScreenListener != null) {
                lockScreenListener.onActionRequired(ad2);
            }
            AbstractC1101u7 mPubListener = ad2.getMPubListener();
            if (mPubListener != null) {
                r.g(ad2, "ad");
                ((C1115v7) mPubListener).f23050a.onUserWillLeaveApplication(ad2);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onVideoCompleted() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            VideoEventListener videoEventListener = inMobiNative.f21255d;
            if (videoEventListener != null) {
                videoEventListener.onVideoCompleted(inMobiNative);
            }
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onVideoSkipped() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String str = InMobiNative.f21251j;
                r.f(str, "access$getTAG$cp(...)");
                I6.a((byte) 1, str, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            VideoEventListener videoEventListener = inMobiNative.f21255d;
            if (videoEventListener != null) {
                videoEventListener.onVideoSkipped(inMobiNative);
            }
        }

        public final void resetHasGivenCallbackFlag() {
            this.f21261b = false;
        }
    }

    public InMobiNative(Context context, long j10, NativeAdEventListener listener) {
        r.g(context, "context");
        r.g(listener, "listener");
        Y9 y92 = new Y9();
        this.f21258g = y92;
        if (Kb.q()) {
            y92.f22116a = j10;
            this.f21259h = new WeakReference(context);
            this.f21254c = new C1115v7(listener);
            NativeCallbacks nativeCallbacks = new NativeCallbacks(this);
            this.f21253b = nativeCallbacks;
            this.f21252a = new C1116v8(nativeCallbacks);
            return;
        }
        String TAG = f21251j;
        r.f(TAG, "TAG");
        throw new SdkNotInitializedException(TAG);
    }

    public final boolean a(boolean z10) {
        if (!z10 && this.f21254c == null) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Listener supplied is null, your call is ignored.");
            return false;
        } else if (this.f21259h.get() != null) {
            return true;
        } else {
            String TAG2 = f21251j;
            r.f(TAG2, "TAG");
            I6.a((byte) 1, TAG2, "Context supplied is null, your call is ignored.");
            return false;
        }
    }

    public final void destroy() {
        View view;
        try {
            WeakReference weakReference = this.f21256e;
            if (weakReference == null) {
                view = null;
            } else {
                r.d(weakReference);
                view = (View) weakReference.get();
            }
            if (view != null) {
                ((ViewGroup) view).removeAllViews();
            }
            this.f21252a.x();
            this.f21254c = null;
            this.f21255d = null;
            this.f21257f = false;
        } catch (Exception e10) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Failed to destroy ad; SDK encountered an unexpected error");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public final String getAdCtaText() {
        try {
            return this.f21252a.y();
        } catch (Exception e10) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Could not get the ctaText; SDK encountered unexpected error");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return null;
        }
    }

    public final String getAdDescription() {
        try {
            return this.f21252a.z();
        } catch (Exception e10) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Could not get the description; SDK encountered unexpected error");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return null;
        }
    }

    public final String getAdIconUrl() {
        try {
            return this.f21252a.A();
        } catch (Exception e10) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Could not get the iconUrl; SDK encountered unexpected error");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return null;
        }
    }

    public final String getAdLandingPageUrl() {
        try {
            return this.f21252a.B();
        } catch (Exception e10) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Could not get the adLandingPageUrl; SDK encountered unexpected error");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return null;
        }
    }

    public final float getAdRating() {
        try {
            return this.f21252a.C();
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            I6.a((byte) 1, "InMobi", "Could not get rating; SDK encountered an unexpected error");
            String TAG = f21251j;
            r.f(TAG, "TAG");
            return 0.0f;
        }
    }

    public final String getAdTitle() {
        try {
            return this.f21252a.D();
        } catch (Exception e10) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Could not get the ad title; SDK encountered unexpected error");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return null;
        }
    }

    public final JSONObject getCustomAdContent() {
        try {
            return this.f21252a.E();
        } catch (Exception e10) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Could not get the ad customJson ; SDK encountered unexpected error");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return null;
        }
    }

    public final AbstractC1101u7 getMPubListener() {
        return this.f21254c;
    }

    public final View getPrimaryViewOfWidth(Context context, View view, ViewGroup viewGroup, int i10) {
        C7 c72;
        try {
            if (context == null) {
                String TAG = f21251j;
                r.f(TAG, "TAG");
                I6.a((byte) 1, TAG, "View can not be rendered using null context");
                return null;
            }
            if (this.f21252a.j() == null) {
                c72 = null;
            } else {
                c72 = (C7) this.f21252a.j();
            }
            if (c72 == null) {
                String TAG2 = f21251j;
                r.f(TAG2, "TAG");
                I6.a((byte) 1, TAG2, "InMobiNative is not initialized. Ignoring InMobiNative.getPrimaryView()");
                return null;
            }
            this.f21259h = new WeakReference(context);
            c72.a(context);
            r.d(viewGroup);
            WeakReference weakReference = new WeakReference(c72.a(view, viewGroup, i10));
            this.f21256e = weakReference;
            View view2 = (View) weakReference.get();
            if (view2 == null) {
                String TAG3 = f21251j;
                r.f(TAG3, "TAG");
                return null;
            }
            this.f21257f = true;
            return view2;
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            I6.a((byte) 1, "InMobi", "Could not pause ad; SDK encountered an unexpected error");
            String TAG4 = f21251j;
            r.f(TAG4, "TAG");
            return null;
        }
    }

    public final void getSignals() {
        if (a(false)) {
            this.f21253b.resetHasGivenCallbackFlag();
            Context context = (Context) this.f21259h.get();
            if (context != null) {
                this.f21252a.a(this.f21258g, context, false, "getToken");
            }
            this.f21252a.a(this.f21253b);
        }
    }

    public final boolean isAppDownload() {
        try {
            return this.f21252a.G();
        } catch (Exception e10) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Could not get isAppDownload; SDK encountered unexpected error");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return false;
        }
    }

    public final boolean isReady() {
        return this.f21252a.F();
    }

    public final Boolean isVideo() {
        try {
            return this.f21252a.I();
        } catch (Exception e10) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Could not get isVideo; SDK encountered unexpected error");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return null;
        }
    }

    public final void load(byte[] bArr) {
        if (a(false)) {
            if (Build.VERSION.SDK_INT >= 29) {
                N3.b((Context) this.f21259h.get());
            }
            this.f21258g.f22120e = "AB";
            Context context = (Context) this.f21259h.get();
            if (context != null) {
                this.f21252a.a(this.f21258g, context, true, "native");
            }
            this.f21253b.resetHasGivenCallbackFlag();
            this.f21252a.a(bArr, this.f21253b);
        }
    }

    public final void pause() {
        try {
            this.f21252a.K();
        } catch (Exception unused) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Could not pause ad; SDK encountered an unexpected error");
            r.f(TAG, "TAG");
        }
    }

    public final void reportAdClickAndOpenLandingPage() {
        try {
            this.f21252a.L();
        } catch (Exception e10) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "reportAdClickAndOpenLandingPage failed; SDK encountered unexpected error");
            r.f(TAG, "TAG");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public final void resume() {
        try {
            this.f21252a.M();
        } catch (Exception unused) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "Could not resume ad; SDK encountered an unexpected error");
            r.f(TAG, "TAG");
        }
    }

    public final void setContentUrl(String str) {
        this.f21258g.f22121f = str;
    }

    public final void setExtras(Map<String, String> map) {
        if (map != null) {
            Lb.a(map.get("tp"));
            Lb.b(map.get("tp-v"));
        }
        this.f21258g.f22118c = map;
    }

    public final void setKeywords(String str) {
        this.f21258g.f22117b = str;
    }

    public final void setListener(NativeAdEventListener listener) {
        r.g(listener, "listener");
        this.f21254c = new C1115v7(listener);
    }

    public final void setMPubListener(AbstractC1101u7 abstractC1101u7) {
        this.f21254c = abstractC1101u7;
    }

    public final void setPrimaryViewReturned(boolean z10) {
        this.f21257f = z10;
    }

    public final void setVideoEventListener(VideoEventListener listener) {
        r.g(listener, "listener");
        this.f21255d = listener;
    }

    public final void showOnLockScreen(LockScreenListener lockScreenListener) {
        r.g(lockScreenListener, "lockScreenListener");
        if (this.f21259h.get() == null) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "InMobiNative is not initialized. Provided context is null. Ignoring showOnLockScreen");
            return;
        }
        try {
            C1116v8 c1116v8 = this.f21252a;
            Y9 y92 = this.f21258g;
            Object obj = this.f21259h.get();
            r.d(obj);
            c1116v8.a(y92, (Context) obj);
            this.f21260i = lockScreenListener;
        } catch (Exception unused) {
            String TAG2 = f21251j;
            r.f(TAG2, "TAG");
            I6.a((byte) 1, TAG2, "SDK encountered unexpected error in showOnLockScreen");
        }
    }

    public final void takeAction() {
        try {
            this.f21252a.N();
        } catch (Exception unused) {
            String TAG = f21251j;
            r.f(TAG, "TAG");
            I6.a((byte) 1, TAG, "SDK encountered unexpected error in takeAction");
        }
    }

    public final void load() {
        try {
            if (a(true)) {
                this.f21253b.resetHasGivenCallbackFlag();
                if (this.f21257f) {
                    C1116v8 c1116v8 = this.f21252a;
                    c1116v8.a(c1116v8.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
                    String TAG = f21251j;
                    r.f(TAG, "TAG");
                    I6.a((byte) 1, TAG, "You can call load() on an instance of InMobiNative only once if the ad request has been successful. Ignoring InMobiNative.load()");
                    return;
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    N3.b((Context) this.f21259h.get());
                }
                this.f21258g.f22120e = "NonAB";
                Context context = (Context) this.f21259h.get();
                if (context != null) {
                    this.f21252a.a(this.f21258g, context, true, "native");
                }
                this.f21252a.J();
            }
        } catch (Exception e10) {
            this.f21252a.a((short) 2192);
            AbstractC1101u7 abstractC1101u7 = this.f21254c;
            if (abstractC1101u7 != null) {
                abstractC1101u7.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            InterfaceC0879f5 p10 = this.f21252a.p();
            if (p10 != null) {
                String TAG2 = f21251j;
                r.f(TAG2, "TAG");
                ((C0894g5) p10).a(TAG2, "Load failed with unexpected error: ", e10);
            }
        }
    }

    public final void load(Context context) {
        r.g(context, "context");
        if (a(true)) {
            this.f21259h = new WeakReference(context);
            load();
        }
    }
}
