package com.pgl.ssdk;

import android.content.Context;
/* loaded from: classes3.dex */
public class e1 extends m0 {

    /* renamed from: p  reason: collision with root package name */
    private Context f40510p;

    public e1(Context context, String str) {
        super(context, str);
        this.f40510p = context;
        this.f40533a = l0.b() + b();
    }

    @Override // com.pgl.ssdk.m0
    public boolean a(int i10, byte[] bArr) {
        Object a10;
        try {
            a10 = b1.a(bArr);
        } catch (Throwable unused) {
        }
        if ((a10 instanceof Integer) && ((Integer) a10).intValue() == 0) {
            b1.f40455a = 200;
            return true;
        }
        if (a10 instanceof String) {
            b1.f40457c = (String) a10;
            b1.f40455a = 200;
            return true;
        }
        return false;
    }

    public String b() {
        return "?os=android&app_id=" + b1.f40456b + "&did=" + com.pgl.ssdk.ces.b.e() + "&app_ver=" + z.g(this.f40510p) + "&platform=android&ver=6.5.0.0.overseas-rc.1&mode=1";
    }
}
