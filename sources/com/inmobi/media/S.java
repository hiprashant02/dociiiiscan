package com.inmobi.media;

import android.content.Context;
import com.google.api.client.http.UrlEncodedParser;
import com.ironsource.b9;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class S extends C0973l9 {
    public String A;
    public String B;
    public String C;
    public Map D;

    /* renamed from: y  reason: collision with root package name */
    public final Y f21941y;

    /* renamed from: z  reason: collision with root package name */
    public final C1061r9 f21942z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(String str, Kc kc2, String str2, Y adPlacement, C1061r9 c1061r9, InterfaceC0879f5 interfaceC0879f5, boolean z10) {
        super("POST", str, kc2, false, interfaceC0879f5, UrlEncodedParser.CONTENT_TYPE, z10);
        kotlin.jvm.internal.r.g(adPlacement, "adPlacement");
        this.f21941y = adPlacement;
        this.f21942z = c1061r9;
        this.A = "json";
        this.f22673m = Kb.b();
        HashMap hashMap = this.f22671k;
        if (hashMap != null) {
            hashMap.putAll(N3.c());
            String str3 = C0830c1.f22294b;
            if (str3 != null) {
                String str4 = (String) hashMap.put("u-appIS", str3);
            }
            hashMap.put("client-request-id", adPlacement.d());
            if (str2 != null) {
                hashMap.put("u-appcache", str2);
            }
            hashMap.put("sdk-flavor", "row");
        }
    }

    public static JSONObject a(String adType) {
        kotlin.jvm.internal.r.g(adType, "adType");
        if (kotlin.jvm.internal.r.b(adType, "banner")) {
            return C0819b5.f22263c.a();
        }
        if (kotlin.jvm.internal.r.b("audio", adType)) {
            X4 x42 = X4.f22068c;
            JSONObject jSONObject = new JSONObject();
            long j10 = x42.f21893a / 1000;
            if (j10 != 0) {
                jSONObject.put("a-lastAudioPlayedTs", String.valueOf(j10));
            }
            int i10 = x42.f21894b;
            if (i10 > 0) {
                jSONObject.put("a-audioFreq", String.valueOf(i10));
            }
            Context d10 = Kb.d();
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6 a10 = AbstractC0850d6.a(d10, "audio_pref_file");
                kotlin.jvm.internal.r.g("user_mute_count", b9.h.W);
                int i11 = a10.f22432a.getInt("user_mute_count", -1);
                if (i11 > 0) {
                    jSONObject.put("a-umc", String.valueOf(i11));
                }
            }
            return jSONObject;
        }
        return new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x023f  */
    @Override // com.inmobi.media.C0973l9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f() {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.S.f():void");
    }
}
