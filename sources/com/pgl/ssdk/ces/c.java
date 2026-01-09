package com.pgl.ssdk.ces;

import android.content.Context;
import android.text.TextUtils;
import com.pgl.ssdk.k0;
import com.pgl.ssdk.l0;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Map;
/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private Context f40488a;

    /* renamed from: b  reason: collision with root package name */
    private String f40489b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, Object> f40490c;

    public c(Context context, String str, Map<String, Object> map) {
        this.f40488a = context;
        this.f40489b = str;
        this.f40490c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            byte[] bArr = (byte[]) a.meta(Sdk$SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, this.f40488a, new Object[]{this.f40489b, this.f40490c});
            if (bArr == null || bArr.length <= 0 || TextUtils.isEmpty(l0.a())) {
                return;
            }
            new k0(this.f40488a, null).a(1, 2, bArr);
        } catch (Throwable unused) {
        }
    }
}
