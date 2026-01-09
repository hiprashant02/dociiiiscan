package com.inmobi.media;

import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
/* renamed from: com.inmobi.media.a6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0805a6 extends C0973l9 {

    /* renamed from: y  reason: collision with root package name */
    public final AdQualityResult f22226y;

    /* renamed from: z  reason: collision with root package name */
    public final AdConfig.AdQualityConfig f22227z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0805a6(AdQualityResult result, Kc uidMap, AdConfig.AdQualityConfig config) {
        super("POST", result.getBeaconUrl(), uidMap, false, (InterfaceC0879f5) null, "application/json", 64);
        kotlin.jvm.internal.r.g(result, "result");
        kotlin.jvm.internal.r.g(uidMap, "uidMap");
        kotlin.jvm.internal.r.g(config, "config");
        this.f22226y = result;
        this.f22227z = config;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(13:3|4|5|(1:7)|8|(1:36)|11|12|13|(4:15|(1:19)|21|(2:23|(2:25|26)(1:28))(2:29|30))|31|21|(0)(0))|40|11|12|13|(0)|31|21|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ba, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bb, code lost:
        kotlin.jvm.internal.r.g("JsonBeaconRequest", "tag");
        kotlin.jvm.internal.r.g("error while adding extras", "message");
        android.util.Log.e("JsonBeaconRequest", "error while adding extras", r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2 A[Catch: JSONException -> 0x00ba, TryCatch #1 {JSONException -> 0x00ba, blocks: (B:19:0x0096, B:21:0x00a2, B:23:0x00aa, B:25:0x00ae), top: B:39:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f7  */
    @Override // com.inmobi.media.C0973l9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0805a6.f():void");
    }
}
