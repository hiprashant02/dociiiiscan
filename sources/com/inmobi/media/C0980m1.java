package com.inmobi.media;

import android.os.Message;
import com.inmobi.commons.core.configs.AdConfig;
/* renamed from: com.inmobi.media.m1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0980m1 implements InterfaceC0965l1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HandlerC0995n1 f22697a;

    public C0980m1(HandlerC0995n1 handlerC0995n1) {
        this.f22697a = handlerC0995n1;
    }

    @Override // com.inmobi.media.InterfaceC0965l1
    public final void a(C0988m9 response, String locationOnDisk, C0933j asset) {
        kotlin.jvm.internal.r.g(response, "response");
        kotlin.jvm.internal.r.g(locationOnDisk, "locationOnDisk");
        kotlin.jvm.internal.r.g(asset, "asset");
        C1053r1 c1053r1 = (C1053r1) this.f22697a.f22755a.get();
        AdConfig.AssetCacheConfig assetCacheConfig = c1053r1 != null ? C1053r1.f22866c : null;
        if (assetCacheConfig != null) {
            C1053r1 c1053r12 = C1053r1.f22864a;
            kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
            C0918i a10 = new C0918i().a(asset.f22591b, locationOnDisk, response, assetCacheConfig.getMaxRetries(), assetCacheConfig.getTimeToLive());
            int i10 = a10.f22543a;
            String str = a10.f22545c;
            if (str == null) {
                str = "";
            }
            C0933j c0933j = new C0933j(i10, str, a10.f22546d, a10.f22544b, a10.f22547e, a10.f22548f, a10.f22549g, a10.f22550h);
            Db.a().a(c0933j);
            c0933j.f22599j = asset.f22599j;
            c0933j.f22600k = asset.f22600k;
            c1053r1.a(c0933j, (byte) -1);
            HandlerC0995n1 handlerC0995n1 = this.f22697a;
            handlerC0995n1.getClass();
            try {
                handlerC0995n1.sendEmptyMessage(3);
                return;
            } catch (Exception unused) {
                C1053r1 c1053r13 = C1053r1.f22864a;
                kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
                return;
            }
        }
        C1053r1 c1053r14 = C1053r1.f22864a;
        kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
    }

    @Override // com.inmobi.media.InterfaceC0965l1
    public final void a(C0933j asset) {
        kotlin.jvm.internal.r.g(asset, "asset");
        C1053r1 c1053r1 = (C1053r1) this.f22697a.f22755a.get();
        if (c1053r1 != null) {
            C1053r1 c1053r12 = C1053r1.f22864a;
            kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
            C1053r1.f22874k.remove(asset.f22591b);
            int i10 = asset.f22593d;
            if (i10 > 0) {
                asset.f22593d = i10 - 1;
                asset.f22594e = System.currentTimeMillis();
                Db.a().a(asset);
                this.f22697a.a();
                return;
            }
            c1053r1.a(asset, asset.f22601l);
            HandlerC0995n1 handlerC0995n1 = this.f22697a;
            handlerC0995n1.getClass();
            try {
                Message obtain = Message.obtain();
                obtain.what = 4;
                obtain.obj = asset;
                handlerC0995n1.sendMessage(obtain);
                return;
            } catch (Exception unused) {
                C1053r1 c1053r13 = C1053r1.f22864a;
                kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
                return;
            }
        }
        C1053r1 c1053r14 = C1053r1.f22864a;
        kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
    }
}
