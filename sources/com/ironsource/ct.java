package com.ironsource;
/* loaded from: classes4.dex */
public final class ct implements mm<ws, v> {
    @Override // com.ironsource.mm
    public v a(ws input) {
        jg jgVar;
        String g10;
        String i10;
        String h10;
        kotlin.jvm.internal.r.g(input, "input");
        dt b10 = input.b();
        o0 a10 = input.a();
        String str = (a10 == null || (h10 = a10.h()) == null) ? "0" : h10;
        o0 a11 = input.a();
        String str2 = (a11 == null || (i10 = a11.i()) == null) ? "0" : i10;
        o0 a12 = input.a();
        String str3 = (a12 == null || (g10 = a12.g()) == null) ? "0" : g10;
        o0 a13 = input.a();
        if (a13 == null || (jgVar = a13.e()) == null) {
            jgVar = jg.UnknownProvider;
        }
        jg jgVar2 = jgVar;
        o0 a14 = input.a();
        return new v(b10, str, str2, str3, jgVar2, (a14 == null || (r9 = a14.c()) == null) ? "0" : "0");
    }
}
