package com.inmobi.media;

import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
/* renamed from: com.inmobi.media.h8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0912h8 extends PublisherCallbacks {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<InMobiNative> f22535a;

    public AbstractC0912h8(InMobiNative inMobiNative) {
        kotlin.jvm.internal.r.g(inMobiNative, "inMobiNative");
        this.f22535a = new WeakReference<>(inMobiNative);
    }

    public final WeakReference<InMobiNative> getNativeRef() {
        return this.f22535a;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onImraidLog(String log) {
        AbstractC1101u7 mPubListener;
        kotlin.jvm.internal.r.g(log, "log");
        InMobiNative inMobiNative = this.f22535a.get();
        if (inMobiNative == null || (mPubListener = inMobiNative.getMPubListener()) == null) {
            return;
        }
        mPubListener.a(inMobiNative, log);
    }

    public final void setNativeRef(WeakReference<InMobiNative> weakReference) {
        kotlin.jvm.internal.r.g(weakReference, "<set-?>");
        this.f22535a = weakReference;
    }
}
