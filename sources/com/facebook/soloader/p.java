package com.facebook.soloader;
/* compiled from: NativeLoaderToSoLoaderDelegate.java */
/* loaded from: classes2.dex */
public class p implements f9.b {
    @Override // f9.b
    public boolean a(String str, int i10) {
        int i11;
        if ((i10 & 1) != 0) {
            i11 = 16;
        } else {
            i11 = 0;
        }
        return t.u(str, i11 | 0);
    }
}
