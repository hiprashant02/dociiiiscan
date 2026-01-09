package v;

import androidx.camera.camera2.internal.v;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import p.a;
import z.n;
/* compiled from: Camera2CameraControl.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: c */
    private final v f53841c;

    /* renamed from: d */
    final Executor f53842d;

    /* renamed from: g */
    c.a<Void> f53845g;

    /* renamed from: a */
    private boolean f53839a = false;

    /* renamed from: b */
    private boolean f53840b = false;

    /* renamed from: e */
    final Object f53843e = new Object();

    /* renamed from: f */
    private a.C0657a f53844f = new a.C0657a();

    public g(v vVar, Executor executor) {
        this.f53841c = vVar;
        this.f53842d = executor;
    }

    private void h(j jVar) {
        synchronized (this.f53843e) {
            this.f53844f.c(jVar);
        }
    }

    private void k() {
        synchronized (this.f53843e) {
            this.f53844f = new a.C0657a();
        }
    }

    public void l() {
        c.a<Void> aVar = this.f53845g;
        if (aVar != null) {
            aVar.c(null);
            this.f53845g = null;
        }
    }

    private void m(Exception exc) {
        c.a<Void> aVar = this.f53845g;
        if (aVar != null) {
            if (exc == null) {
                exc = new Exception("Camera2CameraControl failed with unknown error.");
            }
            aVar.f(exc);
            this.f53845g = null;
        }
    }

    public /* synthetic */ Object p(c.a aVar) {
        this.f53842d.execute(new b(this, aVar));
        return "addCaptureRequestOptions";
    }

    public /* synthetic */ Object r(c.a aVar) {
        this.f53842d.execute(new a(this, aVar));
        return "clearCaptureRequestOptions";
    }

    /* renamed from: u */
    public void s(boolean z10) {
        if (this.f53839a == z10) {
            return;
        }
        this.f53839a = z10;
        if (z10) {
            if (this.f53840b) {
                w();
                return;
            }
            return;
        }
        m(new CameraControl.OperationCanceledException("The camera control has became inactive."));
    }

    /* renamed from: v */
    public void q(c.a<Void> aVar) {
        this.f53840b = true;
        m(new CameraControl.OperationCanceledException("Camera2CameraControl was updated with new options."));
        this.f53845g = aVar;
        if (this.f53839a) {
            w();
        }
    }

    private void w() {
        this.f53841c.p0().addListener(new c(this), this.f53842d);
        this.f53840b = false;
    }

    public com.google.common.util.concurrent.f<Void> g(j jVar) {
        h(jVar);
        return n.B(androidx.concurrent.futures.c.a(new f(this)));
    }

    public void i(a.C0657a c0657a) {
        synchronized (this.f53843e) {
            c0657a.e(this.f53844f.a(), Config.OptionPriority.ALWAYS_OVERRIDE);
        }
    }

    public com.google.common.util.concurrent.f<Void> j() {
        k();
        return n.B(androidx.concurrent.futures.c.a(new e(this)));
    }

    public p.a n() {
        p.a b10;
        synchronized (this.f53843e) {
            b10 = this.f53844f.b();
        }
        return b10;
    }

    public void t(boolean z10) {
        this.f53842d.execute(new d(this, z10));
    }
}
