package com.facebook.soloader;

import android.os.StrictMode;
import com.ironsource.b9;
/* compiled from: SystemLoadWrapperSoSource.java */
/* loaded from: classes2.dex */
public class a0 extends z {
    @Override // com.facebook.soloader.z
    public String c() {
        return "SystemLoadWrapperSoSource";
    }

    @Override // com.facebook.soloader.z
    public int d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        try {
            System.loadLibrary(str.substring(3, str.length() - 3));
            return 1;
        } catch (Exception e10) {
            l.c("SoLoader", "Error loading library: " + str, e10);
            return 0;
        }
    }

    @Override // com.facebook.soloader.z
    public String toString() {
        return c() + b9.i.f23666d + SysUtil.getClassLoaderLdLoadLibrary() + b9.i.f23668e;
    }
}
