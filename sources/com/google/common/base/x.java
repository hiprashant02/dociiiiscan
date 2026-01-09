package com.google.common.base;
/* compiled from: Verify.java */
/* loaded from: classes3.dex */
public final class x {
    public static void a(boolean z10, String str, Object obj) {
        if (z10) {
            return;
        }
        throw new VerifyException(t.b(str, obj));
    }
}
