package com.inmobi.media;

import android.content.Context;
import com.ironsource.b9;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.b5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0819b5 extends Q1 {

    /* renamed from: c  reason: collision with root package name */
    public static final C0819b5 f22263c = new C0819b5();

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicBoolean f22264d = new AtomicBoolean(true);

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        AtomicBoolean atomicBoolean = f22264d;
        jSONObject.put("a-audioBannerEnabled", String.valueOf(atomicBoolean.get()));
        if (!atomicBoolean.get()) {
            return jSONObject;
        }
        long j10 = this.f21893a / 1000;
        if (j10 != 0) {
            jSONObject.put("a-lastAudioBannerPlayedTs", String.valueOf(j10));
        }
        int i10 = this.f21894b;
        if (i10 > 0) {
            jSONObject.put("a-audioBannerFreq", String.valueOf(i10));
        }
        Context d10 = Kb.d();
        if (d10 != null) {
            ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
            C0865e6 a10 = AbstractC0850d6.a(d10, "banner_audio_pref_file");
            kotlin.jvm.internal.r.g("user_mute_count", b9.h.W);
            int i11 = a10.f22432a.getInt("user_mute_count", -1);
            if (i11 > 0) {
                jSONObject.put("a-b-umc", String.valueOf(i11));
            }
        }
        return jSONObject;
    }
}
