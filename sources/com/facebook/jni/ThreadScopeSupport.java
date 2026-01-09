package com.facebook.jni;

import com.facebook.jni.annotations.DoNotStrip;
@DoNotStrip
/* loaded from: classes2.dex */
public class ThreadScopeSupport {
    static {
        b.a("spectrumfbjni");
    }

    @DoNotStrip
    private static void runStdFunction(long j10) {
        runStdFunctionImpl(j10);
    }

    private static native void runStdFunctionImpl(long j10);
}
