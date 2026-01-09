package com.inmobi.media;

import android.net.Uri;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* renamed from: com.inmobi.media.y0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1150y0 implements InterfaceC1067s1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ A0 f23117a;

    public C1150y0(A0 a02) {
        this.f23117a = a02;
    }

    @Override // com.inmobi.media.InterfaceC1067s1
    public final void a(C0948k assetBatch, byte b10) {
        kotlin.jvm.internal.r.g(assetBatch, "assetBatch");
        A0 a02 = this.f23117a;
        InterfaceC0879f5 interfaceC0879f5 = a02.f21296f;
        if (interfaceC0879f5 != null) {
            String str = a02.f21294d;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).b(str, "onAssetsFetchFailure of batch " + assetBatch);
        }
    }

    @Override // com.inmobi.media.InterfaceC1067s1
    public final void a(C0948k assetBatch) {
        String str;
        Map<String, Object> k10;
        kotlin.jvm.internal.r.g(assetBatch, "assetBatch");
        A0 a02 = this.f23117a;
        InterfaceC0879f5 interfaceC0879f5 = a02.f21296f;
        if (interfaceC0879f5 != null) {
            String str2 = a02.f21294d;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str2, "onAssetsFetchSuccess of batch " + assetBatch);
        }
        Set set = assetBatch.f22637h;
        Iterator it2 = assetBatch.f22636g.iterator();
        while (it2.hasNext()) {
            C0933j c0933j = (C0933j) it2.next();
            if (!c0933j.f22598i) {
                this.f23117a.getClass();
                Iterator it3 = set.iterator();
                while (true) {
                    str = "";
                    if (!it3.hasNext()) {
                        break;
                    }
                    C1174za c1174za = (C1174za) it3.next();
                    if (kotlin.jvm.internal.r.b(c1174za.f23180b, c0933j.f22591b)) {
                        byte b10 = c1174za.f23179a;
                        if (b10 == 2) {
                            str = "image";
                        } else if (b10 == 1) {
                            str = "gif";
                        } else if (b10 == 0) {
                            str = "video";
                        }
                    }
                }
                xj.o a10 = xj.u.a("latency", Long.valueOf(c0933j.f22600k));
                long j10 = 0;
                try {
                    String path = Uri.parse(c0933j.f22592c).getPath();
                    if (path != null) {
                        File file = new File(path);
                        if (file.exists()) {
                            j10 = file.length();
                        }
                    }
                } catch (Exception unused) {
                    kotlin.jvm.internal.r.f("s4", "TAG");
                }
                k10 = yj.m0.k(a10, xj.u.a("size", Float.valueOf((((float) j10) * 1.0f) / 1024)), xj.u.a("assetType", str), xj.u.a("networkType", E3.q()));
                String b11 = this.f23117a.f21293c.b();
                if (b11 != null) {
                    k10.put("adType", b11);
                }
                this.f23117a.f21292b.b("AssetDownloaded", k10);
            }
        }
        A0 a03 = this.f23117a;
        InterfaceC0879f5 interfaceC0879f52 = a03.f21296f;
        if (interfaceC0879f52 != null) {
            String str3 = a03.f21294d;
            StringBuilder a11 = AbstractC0940j6.a(str3, "access$getTAG$p(...)", "Notifying ad unit with placement ID (");
            a11.append(this.f23117a.f21293c);
            a11.append(')');
            ((C0894g5) interfaceC0879f52).a(str3, a11.toString());
        }
    }
}
