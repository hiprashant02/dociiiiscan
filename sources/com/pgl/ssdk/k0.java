package com.pgl.ssdk;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk$SDKError;
/* loaded from: classes3.dex */
public class k0 extends m0 {

    /* renamed from: p  reason: collision with root package name */
    private Context f40526p;

    public k0(Context context, String str) {
        super(context, str);
        this.f40526p = context;
        this.f40533a = l0.a() + b();
    }

    @Override // com.pgl.ssdk.m0
    public boolean a(int i10, byte[] bArr) {
        if (i10 == 200 && bArr != null) {
            try {
                if (bArr.length > 0) {
                    if (((Integer) com.pgl.ssdk.ces.a.meta(Sdk$SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, null, bArr)).intValue() == 0) {
                        com.pgl.ssdk.ces.b.f40469a = true;
                    } else {
                        com.pgl.ssdk.ces.b.f40469a = false;
                    }
                }
            } catch (Throwable unused) {
                com.pgl.ssdk.ces.b.f40469a = false;
            }
        }
        return true;
    }

    public String b() {
        return ((("?os=0&ver=6.5.0.0.overseas-rc.1&mode=1&app_ver=" + String.valueOf(z.g(this.f40526p))) + "&region=" + b0.a()) + "&did=" + com.pgl.ssdk.ces.b.e()) + "&aid=" + com.pgl.ssdk.ces.b.d();
    }
}
