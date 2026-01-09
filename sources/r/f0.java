package r;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import q.k0;
/* compiled from: SessionConfigurationCompat.java */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    private final c f51251a;

    /* compiled from: SessionConfigurationCompat.java */
    /* loaded from: classes.dex */
    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final List<k> f51254a;

        /* renamed from: b  reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f51255b;

        /* renamed from: c  reason: collision with root package name */
        private final Executor f51256c;

        /* renamed from: d  reason: collision with root package name */
        private final int f51257d;

        /* renamed from: e  reason: collision with root package name */
        private j f51258e = null;

        /* renamed from: f  reason: collision with root package name */
        private CaptureRequest f51259f = null;

        b(int i10, List<k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f51257d = i10;
            this.f51254a = Collections.unmodifiableList(new ArrayList(list));
            this.f51255b = stateCallback;
            this.f51256c = executor;
        }

        @Override // r.f0.c
        public Executor a() {
            return this.f51256c;
        }

        @Override // r.f0.c
        public j b() {
            return this.f51258e;
        }

        @Override // r.f0.c
        public void c(j jVar) {
            if (this.f51257d != 1) {
                this.f51258e = jVar;
                return;
            }
            throw new UnsupportedOperationException("Method not supported for high speed session types");
        }

        @Override // r.f0.c
        public CameraCaptureSession.StateCallback d() {
            return this.f51255b;
        }

        @Override // r.f0.c
        public List<k> e() {
            return this.f51254a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.f51258e, bVar.f51258e) && this.f51257d == bVar.f51257d && this.f51254a.size() == bVar.f51254a.size()) {
                    for (int i10 = 0; i10 < this.f51254a.size(); i10++) {
                        if (!this.f51254a.get(i10).equals(bVar.f51254a.get(i10))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // r.f0.c
        public Object f() {
            return null;
        }

        @Override // r.f0.c
        public int g() {
            return this.f51257d;
        }

        @Override // r.f0.c
        public void h(CaptureRequest captureRequest) {
            this.f51259f = captureRequest;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2 = this.f51254a.hashCode() ^ 31;
            int i10 = (hashCode2 << 5) - hashCode2;
            j jVar = this.f51258e;
            if (jVar == null) {
                hashCode = 0;
            } else {
                hashCode = jVar.hashCode();
            }
            int i11 = hashCode ^ i10;
            return this.f51257d ^ ((i11 << 5) - i11);
        }
    }

    /* compiled from: SessionConfigurationCompat.java */
    /* loaded from: classes.dex */
    private interface c {
        Executor a();

        j b();

        void c(j jVar);

        CameraCaptureSession.StateCallback d();

        List<k> e();

        Object f();

        int g();

        void h(CaptureRequest captureRequest);
    }

    public f0(int i10, List<k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f51251a = new b(i10, list, executor, stateCallback);
        } else {
            this.f51251a = new a(i10, list, executor, stateCallback);
        }
    }

    public static List<OutputConfiguration> h(List<k> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (k kVar : list) {
            arrayList.add((OutputConfiguration) kVar.i());
        }
        return arrayList;
    }

    static List<k> i(List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (OutputConfiguration outputConfiguration : list) {
            arrayList.add(k.j(outputConfiguration));
        }
        return arrayList;
    }

    public Executor a() {
        return this.f51251a.a();
    }

    public j b() {
        return this.f51251a.b();
    }

    public List<k> c() {
        return this.f51251a.e();
    }

    public int d() {
        return this.f51251a.g();
    }

    public CameraCaptureSession.StateCallback e() {
        return this.f51251a.d();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f0)) {
            return false;
        }
        return this.f51251a.equals(((f0) obj).f51251a);
    }

    public void f(j jVar) {
        this.f51251a.c(jVar);
    }

    public void g(CaptureRequest captureRequest) {
        this.f51251a.h(captureRequest);
    }

    public int hashCode() {
        return this.f51251a.hashCode();
    }

    public Object j() {
        return this.f51251a.f();
    }

    /* compiled from: SessionConfigurationCompat.java */
    /* loaded from: classes.dex */
    private static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final SessionConfiguration f51252a;

        /* renamed from: b  reason: collision with root package name */
        private final List<k> f51253b;

        a(Object obj) {
            List outputConfigurations;
            this.f51252a = k0.a(obj);
            outputConfigurations = k0.a(obj).getOutputConfigurations();
            this.f51253b = Collections.unmodifiableList(f0.i(outputConfigurations));
        }

        @Override // r.f0.c
        public Executor a() {
            Executor executor;
            executor = this.f51252a.getExecutor();
            return executor;
        }

        @Override // r.f0.c
        public j b() {
            InputConfiguration inputConfiguration;
            inputConfiguration = this.f51252a.getInputConfiguration();
            return j.b(inputConfiguration);
        }

        @Override // r.f0.c
        public void c(j jVar) {
            this.f51252a.setInputConfiguration((InputConfiguration) jVar.a());
        }

        @Override // r.f0.c
        public CameraCaptureSession.StateCallback d() {
            CameraCaptureSession.StateCallback stateCallback;
            stateCallback = this.f51252a.getStateCallback();
            return stateCallback;
        }

        @Override // r.f0.c
        public List<k> e() {
            return this.f51253b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            return Objects.equals(this.f51252a, ((a) obj).f51252a);
        }

        @Override // r.f0.c
        public Object f() {
            return this.f51252a;
        }

        @Override // r.f0.c
        public int g() {
            int sessionType;
            sessionType = this.f51252a.getSessionType();
            return sessionType;
        }

        @Override // r.f0.c
        public void h(CaptureRequest captureRequest) {
            this.f51252a.setSessionParameters(captureRequest);
        }

        public int hashCode() {
            int hashCode;
            hashCode = this.f51252a.hashCode();
            return hashCode;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        a(int i10, List<k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(z.a(i10, f0.h(list), executor, stateCallback));
            a0.a();
        }
    }
}
