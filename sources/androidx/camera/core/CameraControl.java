package androidx.camera.core;
/* loaded from: classes.dex */
public interface CameraControl {

    /* loaded from: classes.dex */
    public static final class OperationCanceledException extends Exception {
        public OperationCanceledException(String str) {
            super(str);
        }
    }

    com.google.common.util.concurrent.f<Void> c();

    com.google.common.util.concurrent.f<Void> f(boolean z10);

    com.google.common.util.concurrent.f<e0> h(d0 d0Var);
}
