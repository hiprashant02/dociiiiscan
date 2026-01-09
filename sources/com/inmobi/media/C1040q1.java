package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.commons.core.configs.AdConfig;
/* renamed from: com.inmobi.media.q1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1040q1 implements InterfaceC0965l1 {
    @Override // com.inmobi.media.InterfaceC0965l1
    public final void a(C0988m9 response, String locationOnDisk, C0933j asset) {
        Object obj;
        String str;
        kotlin.jvm.internal.r.g(response, "response");
        kotlin.jvm.internal.r.g(locationOnDisk, "locationOnDisk");
        kotlin.jvm.internal.r.g(asset, "asset");
        C1053r1 c1053r1 = C1053r1.f22864a;
        kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
        AdConfig.AssetCacheConfig assetCacheConfig = C1053r1.f22866c;
        if (assetCacheConfig != null) {
            C0918i a10 = new C0918i().a(asset.f22591b, locationOnDisk, response, assetCacheConfig.getMaxRetries(), assetCacheConfig.getTimeToLive());
            int i10 = a10.f22543a;
            String str2 = a10.f22545c;
            if (str2 == null) {
                str2 = "";
            }
            str = "access$getTAG$p(...)";
            obj = "r1";
            C0933j c0933j = new C0933j(i10, str2, a10.f22546d, a10.f22544b, a10.f22547e, a10.f22548f, a10.f22549g, a10.f22550h);
            Db.a().a(c0933j);
            c0933j.f22599j = asset.f22599j;
            c0933j.f22600k = asset.f22600k;
            C1053r1.f22864a.a(c0933j, (byte) -1);
        } else {
            obj = "r1";
            str = "access$getTAG$p(...)";
        }
        try {
            C1053r1 c1053r12 = C1053r1.f22864a;
            if (C1053r1.f22873j.get()) {
                return;
            }
            c1053r12.c();
        } catch (Exception e10) {
            C1053r1 c1053r13 = C1053r1.f22864a;
            kotlin.jvm.internal.r.f(obj, str);
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    @Override // com.inmobi.media.InterfaceC0965l1
    public final void a(C0933j asset) {
        kotlin.jvm.internal.r.g(asset, "asset");
        C1053r1 c1053r1 = C1053r1.f22864a;
        kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
        String str = asset.f22591b;
        C1053r1 c1053r12 = C1053r1.f22864a;
        C1053r1.f22874k.remove(str);
        if (asset.f22593d <= 0) {
            kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
            c1053r12.a(asset, asset.f22601l);
            C0950k1 a10 = Db.a();
            a10.getClass();
            kotlin.jvm.internal.r.g(asset, "asset");
            a10.a("id = ?", new String[]{String.valueOf(asset.f22590a)});
        } else {
            kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
            asset.f22594e = System.currentTimeMillis();
            Db.a().a(asset);
            if (C1033p9.a(false) != null) {
                c1053r12.a(asset, asset.f22601l);
            }
        }
        try {
            if (C1053r1.f22873j.get()) {
                return;
            }
            c1053r12.c();
        } catch (Exception e10) {
            C1053r1 c1053r13 = C1053r1.f22864a;
            kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }
}
