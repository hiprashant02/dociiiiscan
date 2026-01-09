package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
/* loaded from: classes3.dex */
public class c1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final d1 f40467a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f40468b;

    public c1(Context context, d1 d1Var) {
        this.f40467a = d1Var;
        this.f40468b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArr;
        String b10 = l0.b();
        try {
            bArr = (byte[]) com.pgl.ssdk.ces.a.meta(301, this.f40468b, null);
        } catch (Throwable unused) {
            b1.f40455a = 501;
        }
        if (bArr != null && bArr.length > 0) {
            if (TextUtils.isEmpty(b10)) {
                return;
            }
            new e1(this.f40468b, null).a(1, 2, bArr);
            d1 d1Var = this.f40467a;
            if (d1Var != null) {
                d1Var.a(b1.a());
                return;
            }
            return;
        }
        b1.f40455a = 501;
    }
}
