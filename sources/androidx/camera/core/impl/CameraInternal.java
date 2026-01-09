package androidx.camera.core.impl;

import androidx.camera.core.CameraControl;
import androidx.camera.core.UseCase;
import java.util.Collection;
/* loaded from: classes.dex */
public interface CameraInternal extends androidx.camera.core.n, UseCase.a {

    /* loaded from: classes.dex */
    public enum State {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);
        
        private final boolean mHoldsCameraSlot;

        State(boolean z10) {
            this.mHoldsCameraSlot = z10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean holdsCameraSlot() {
            return this.mHoldsCameraSlot;
        }
    }

    @Override // androidx.camera.core.n
    default CameraControl b() {
        return e();
    }

    @Override // androidx.camera.core.n
    default androidx.camera.core.s c() {
        return j();
    }

    CameraControlInternal e();

    default q f() {
        return t.a();
    }

    void h(Collection<UseCase> collection);

    void i(Collection<UseCase> collection);

    w j();

    default boolean k() {
        if (c().d() == 0) {
            return true;
        }
        return false;
    }

    k1<State> n();

    default boolean o() {
        return true;
    }

    default void g(boolean z10) {
    }

    default void m(q qVar) {
    }

    default void p(boolean z10) {
    }
}
