package com.facebook.jni;

import com.facebook.jni.a;
import com.facebook.jni.annotations.DoNotStrip;
@DoNotStrip
/* loaded from: classes2.dex */
public class HybridData {
    @DoNotStrip
    private Destructor mDestructor = new Destructor(this);

    /* loaded from: classes2.dex */
    public static class Destructor extends a.b {
        @DoNotStrip
        private long mNativePointer;

        Destructor(Object obj) {
            super(obj);
        }

        static native void deleteNative(long j10);

        @Override // com.facebook.jni.a.b
        void e() {
            deleteNative(this.mNativePointer);
            this.mNativePointer = 0L;
        }
    }

    static {
        b.a("spectrumfbjni");
    }

    public boolean a() {
        if (this.mDestructor.mNativePointer != 0) {
            return true;
        }
        return false;
    }
}
