package androidx.camera.camera2.internal;

import androidx.camera.core.CameraState;
import androidx.camera.core.impl.CameraInternal;
import androidx.lifecycle.LiveData;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CameraStateMachine.java */
/* loaded from: classes.dex */
public class p2 {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.d0 f2416a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.lifecycle.t<CameraState> f2417b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraStateMachine.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2418a;

        static {
            int[] iArr = new int[CameraInternal.State.values().length];
            f2418a = iArr;
            try {
                iArr[CameraInternal.State.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2418a[CameraInternal.State.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2418a[CameraInternal.State.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2418a[CameraInternal.State.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2418a[CameraInternal.State.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2418a[CameraInternal.State.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2418a[CameraInternal.State.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2418a[CameraInternal.State.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p2(androidx.camera.core.impl.d0 d0Var) {
        this.f2416a = d0Var;
        androidx.lifecycle.t<CameraState> tVar = new androidx.lifecycle.t<>();
        this.f2417b = tVar;
        tVar.m(CameraState.a(CameraState.Type.CLOSED));
    }

    private CameraState b() {
        if (this.f2416a.c()) {
            return CameraState.a(CameraState.Type.OPENING);
        }
        return CameraState.a(CameraState.Type.PENDING_OPEN);
    }

    public LiveData<CameraState> a() {
        return this.f2417b;
    }

    public void c(CameraInternal.State state, CameraState.a aVar) {
        CameraState b10;
        switch (a.f2418a[state.ordinal()]) {
            case 1:
                b10 = b();
                break;
            case 2:
                b10 = CameraState.b(CameraState.Type.OPENING, aVar);
                break;
            case 3:
            case 4:
                b10 = CameraState.b(CameraState.Type.OPEN, aVar);
                break;
            case 5:
            case 6:
                b10 = CameraState.b(CameraState.Type.CLOSING, aVar);
                break;
            case 7:
            case 8:
                b10 = CameraState.b(CameraState.Type.CLOSED, aVar);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + state);
        }
        androidx.camera.core.n1.a("CameraStateMachine", "New public camera state " + b10 + " from " + state + " and " + aVar);
        if (!Objects.equals(this.f2417b.f(), b10)) {
            androidx.camera.core.n1.a("CameraStateMachine", "Publishing new public camera state " + b10);
            this.f2417b.m(b10);
        }
    }
}
