package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
/* renamed from: com.inmobi.media.y  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1149y {

    /* renamed from: a  reason: collision with root package name */
    public final AdEvents f23115a;

    /* renamed from: b  reason: collision with root package name */
    public final MediaEvents f23116b;

    public C1149y(AdSession adSession, String str) {
        kotlin.jvm.internal.r.g(adSession, "adSession");
        if (kotlin.jvm.internal.r.b(str, "native_video_ad")) {
            this.f23116b = MediaEvents.createMediaEvents(adSession);
            this.f23115a = AdEvents.createAdEvents(adSession);
            return;
        }
        this.f23115a = AdEvents.createAdEvents(adSession);
    }
}
