package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.impl.a0;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.n;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import f2.b;
import i2.m;
import i2.u;
import j2.e0;
import j2.y;
import java.util.concurrent.Executor;
import sk.d0;
import sk.o1;
/* compiled from: DelayMetCommandHandler.java */
/* loaded from: classes.dex */
public class f implements f2.d, e0.a {

    /* renamed from: o */
    private static final String f7070o = n.i("DelayMetCommandHandler");

    /* renamed from: a */
    private final Context f7071a;

    /* renamed from: b */
    private final int f7072b;

    /* renamed from: c */
    private final m f7073c;

    /* renamed from: d */
    private final g f7074d;

    /* renamed from: e */
    private final f2.e f7075e;

    /* renamed from: f */
    private final Object f7076f;

    /* renamed from: g */
    private int f7077g;

    /* renamed from: h */
    private final Executor f7078h;

    /* renamed from: i */
    private final Executor f7079i;

    /* renamed from: j */
    private PowerManager.WakeLock f7080j;

    /* renamed from: k */
    private boolean f7081k;

    /* renamed from: l */
    private final a0 f7082l;

    /* renamed from: m */
    private final d0 f7083m;

    /* renamed from: n */
    private volatile o1 f7084n;

    public f(Context context, int i10, g gVar, a0 a0Var) {
        this.f7071a = context;
        this.f7072b = i10;
        this.f7074d = gVar;
        this.f7073c = a0Var.a();
        this.f7082l = a0Var;
        h2.n t10 = gVar.g().t();
        this.f7078h = gVar.f().c();
        this.f7079i = gVar.f().a();
        this.f7083m = gVar.f().b();
        this.f7075e = new f2.e(t10);
        this.f7081k = false;
        this.f7077g = 0;
        this.f7076f = new Object();
    }

    private void d() {
        synchronized (this.f7076f) {
            if (this.f7084n != null) {
                this.f7084n.b(null);
            }
            this.f7074d.h().b(this.f7073c);
            PowerManager.WakeLock wakeLock = this.f7080j;
            if (wakeLock != null && wakeLock.isHeld()) {
                n e10 = n.e();
                String str = f7070o;
                e10.a(str, "Releasing wakelock " + this.f7080j + "for WorkSpec " + this.f7073c);
                this.f7080j.release();
            }
        }
    }

    public void h() {
        if (this.f7077g == 0) {
            this.f7077g = 1;
            n e10 = n.e();
            String str = f7070o;
            e10.a(str, "onAllConstraintsMet for " + this.f7073c);
            if (this.f7074d.e().r(this.f7082l)) {
                this.f7074d.h().a(this.f7073c, TTAdConstant.AD_MAX_EVENT_TIME, this);
                return;
            } else {
                d();
                return;
            }
        }
        n e11 = n.e();
        String str2 = f7070o;
        e11.a(str2, "Already started work for " + this.f7073c);
    }

    public void i() {
        String b10 = this.f7073c.b();
        if (this.f7077g < 2) {
            this.f7077g = 2;
            n e10 = n.e();
            String str = f7070o;
            e10.a(str, "Stopping work for WorkSpec " + b10);
            this.f7079i.execute(new g.b(this.f7074d, b.f(this.f7071a, this.f7073c), this.f7072b));
            if (this.f7074d.e().k(this.f7073c.b())) {
                n e11 = n.e();
                e11.a(str, "WorkSpec " + b10 + " needs to be rescheduled");
                this.f7079i.execute(new g.b(this.f7074d, b.e(this.f7071a, this.f7073c), this.f7072b));
                return;
            }
            n e12 = n.e();
            e12.a(str, "Processor does not have WorkSpec " + b10 + ". No need to reschedule");
            return;
        }
        n e13 = n.e();
        String str2 = f7070o;
        e13.a(str2, "Already stopped work for " + b10);
    }

    @Override // j2.e0.a
    public void a(m mVar) {
        n e10 = n.e();
        String str = f7070o;
        e10.a(str, "Exceeded time limits on execution for " + mVar);
        this.f7078h.execute(new d(this));
    }

    @Override // f2.d
    public void e(u uVar, f2.b bVar) {
        if (bVar instanceof b.a) {
            this.f7078h.execute(new e(this));
        } else {
            this.f7078h.execute(new d(this));
        }
    }

    public void f() {
        String b10 = this.f7073c.b();
        Context context = this.f7071a;
        this.f7080j = y.b(context, b10 + " (" + this.f7072b + ")");
        n e10 = n.e();
        String str = f7070o;
        e10.a(str, "Acquiring wakelock " + this.f7080j + "for WorkSpec " + b10);
        this.f7080j.acquire();
        u g10 = this.f7074d.g().u().J().g(b10);
        if (g10 == null) {
            this.f7078h.execute(new d(this));
            return;
        }
        boolean k10 = g10.k();
        this.f7081k = k10;
        if (!k10) {
            n e11 = n.e();
            e11.a(str, "No constraints for " + b10);
            this.f7078h.execute(new e(this));
            return;
        }
        this.f7084n = f2.f.b(this.f7075e, g10, this.f7083m, this);
    }

    public void g(boolean z10) {
        n e10 = n.e();
        String str = f7070o;
        e10.a(str, "onExecuted " + this.f7073c + ", " + z10);
        d();
        if (z10) {
            this.f7079i.execute(new g.b(this.f7074d, b.e(this.f7071a, this.f7073c), this.f7072b));
        }
        if (this.f7081k) {
            this.f7079i.execute(new g.b(this.f7074d, b.a(this.f7071a), this.f7072b));
        }
    }
}
