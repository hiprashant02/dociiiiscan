package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;
/* compiled from: CancellationSignalProvider.java */
/* loaded from: classes.dex */
class x {

    /* renamed from: a  reason: collision with root package name */
    private final c f1942a = new a();

    /* renamed from: b  reason: collision with root package name */
    private CancellationSignal f1943b;

    /* renamed from: c  reason: collision with root package name */
    private androidx.core.os.e f1944c;

    /* compiled from: CancellationSignalProvider.java */
    /* loaded from: classes.dex */
    class a implements c {
        a() {
        }

        @Override // androidx.biometric.x.c
        public androidx.core.os.e a() {
            return new androidx.core.os.e();
        }

        @Override // androidx.biometric.x.c
        public CancellationSignal b() {
            return b.b();
        }
    }

    /* compiled from: CancellationSignalProvider.java */
    /* loaded from: classes.dex */
    private static class b {
        static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    /* compiled from: CancellationSignalProvider.java */
    /* loaded from: classes.dex */
    interface c {
        androidx.core.os.e a();

        CancellationSignal b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        CancellationSignal cancellationSignal = this.f1943b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException e10) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e10);
            }
            this.f1943b = null;
        }
        androidx.core.os.e eVar = this.f1944c;
        if (eVar != null) {
            try {
                eVar.a();
            } catch (NullPointerException e11) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e11);
            }
            this.f1944c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CancellationSignal b() {
        if (this.f1943b == null) {
            this.f1943b = this.f1942a.b();
        }
        return this.f1943b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.core.os.e c() {
        if (this.f1944c == null) {
            this.f1944c = this.f1942a.a();
        }
        return this.f1944c;
    }
}
