package t;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import androidx.camera.camera2.internal.t0;
import androidx.concurrent.futures.c;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
/* compiled from: RequestMonitor.java */
/* loaded from: classes.dex */
public class t {

    /* renamed from: a */
    private final boolean f52763a;

    /* renamed from: b */
    private final List<com.google.common.util.concurrent.f<Void>> f52764b = Collections.synchronizedList(new ArrayList());

    /* compiled from: RequestMonitor.java */
    /* loaded from: classes.dex */
    public static class a extends CameraCaptureSession.CaptureCallback {

        /* renamed from: a */
        final com.google.common.util.concurrent.f<Void> f52765a = androidx.concurrent.futures.c.a(new s(this));

        /* renamed from: b */
        c.a<Void> f52766b;

        a() {
        }

        private void b() {
            c.a<Void> aVar = this.f52766b;
            if (aVar != null) {
                aVar.c(null);
                this.f52766b = null;
            }
        }

        public /* synthetic */ Object c(c.a aVar) {
            this.f52766b = aVar;
            return "RequestCompleteListener[" + this + b9.i.f23668e;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            b();
        }
    }

    public t(boolean z10) {
        this.f52763a = z10;
    }

    private CameraCaptureSession.CaptureCallback c() {
        a aVar = new a();
        com.google.common.util.concurrent.f<Void> fVar = aVar.f52765a;
        this.f52764b.add(fVar);
        Log.d("RequestMonitor", "RequestListener " + aVar + " monitoring " + this);
        fVar.addListener(new q(this, aVar, fVar), androidx.camera.core.impl.utils.executor.a.a());
        return aVar;
    }

    public /* synthetic */ void f(a aVar, com.google.common.util.concurrent.f fVar) {
        Log.d("RequestMonitor", "RequestListener " + aVar + " done " + this);
        this.f52764b.remove(fVar);
    }

    public static /* synthetic */ Void g(List list) {
        return null;
    }

    public CameraCaptureSession.CaptureCallback d(CameraCaptureSession.CaptureCallback captureCallback) {
        if (h()) {
            return t0.b(c(), captureCallback);
        }
        return captureCallback;
    }

    public com.google.common.util.concurrent.f<Void> e() {
        if (this.f52764b.isEmpty()) {
            return z.n.p(null);
        }
        return z.n.B(z.n.G(z.n.F(new ArrayList(this.f52764b)), new r(), androidx.camera.core.impl.utils.executor.a.a()));
    }

    public boolean h() {
        return this.f52763a;
    }

    public void i() {
        LinkedList linkedList = new LinkedList(this.f52764b);
        while (!linkedList.isEmpty()) {
            com.google.common.util.concurrent.f fVar = (com.google.common.util.concurrent.f) linkedList.poll();
            Objects.requireNonNull(fVar);
            fVar.cancel(true);
        }
    }
}
