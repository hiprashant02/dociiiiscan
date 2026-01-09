package io.grpc.okhttp;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.common.base.o;
import java.io.IOException;
import okhttp3.internal.http2.Settings;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OutboundFlowController.java */
/* loaded from: classes5.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final f f46484a;

    /* renamed from: b  reason: collision with root package name */
    private final mj.b f46485b;

    /* renamed from: c  reason: collision with root package name */
    private int f46486c = Settings.DEFAULT_INITIAL_WINDOW_SIZE;

    /* renamed from: d  reason: collision with root package name */
    private final b f46487d = new b(0, (int) Settings.DEFAULT_INITIAL_WINDOW_SIZE);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OutboundFlowController.java */
    /* loaded from: classes5.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        int f46495a;

        private c() {
        }

        boolean a() {
            if (this.f46495a > 0) {
                return true;
            }
            return false;
        }

        void b() {
            this.f46495a++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(f fVar, mj.b bVar) {
        this.f46484a = (f) o.o(fVar, "transport");
        this.f46485b = (mj.b) o.o(bVar, "frameWriter");
    }

    private b f(e eVar) {
        b bVar = (b) eVar.N();
        if (bVar == null) {
            b bVar2 = new b(this, eVar, this.f46486c);
            eVar.Q(bVar2);
            return bVar2;
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(boolean z10, int i10, okio.e eVar, boolean z11) {
        o.o(eVar, BoxEvent.FIELD_SOURCE);
        e Z = this.f46484a.Z(i10);
        if (Z == null) {
            return;
        }
        b f10 = f(Z);
        int j10 = f10.j();
        boolean e10 = f10.e();
        int C0 = (int) eVar.C0();
        if (!e10 && j10 >= C0) {
            f10.k(eVar, C0, z10);
        } else {
            if (!e10 && j10 > 0) {
                f10.k(eVar, j10, false);
            }
            f10.d(eVar, (int) eVar.C0(), z10);
        }
        if (z11) {
            d();
        }
    }

    void d() {
        try {
            this.f46485b.flush();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e(int i10) {
        e[] U;
        if (i10 >= 0) {
            int i11 = i10 - this.f46486c;
            this.f46486c = i10;
            for (e eVar : this.f46484a.U()) {
                b bVar = (b) eVar.N();
                if (bVar == null) {
                    eVar.Q(new b(this, eVar, this.f46486c));
                } else {
                    bVar.f(i11);
                }
            }
            if (i11 <= 0) {
                return false;
            }
            return true;
        }
        throw new IllegalArgumentException("Invalid initial window size: " + i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g(e eVar, int i10) {
        if (eVar == null) {
            int f10 = this.f46487d.f(i10);
            h();
            return f10;
        }
        b f11 = f(eVar);
        int f12 = f11.f(i10);
        c cVar = new c();
        f11.l(f11.j(), cVar);
        if (cVar.a()) {
            d();
        }
        return f12;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        int i10;
        e[] U = this.f46484a.U();
        int i11 = this.f46487d.i();
        int length = U.length;
        while (true) {
            i10 = 0;
            if (length <= 0 || i11 <= 0) {
                break;
            }
            int ceil = (int) Math.ceil(i11 / length);
            for (int i12 = 0; i12 < length && i11 > 0; i12++) {
                e eVar = U[i12];
                b f10 = f(eVar);
                int min = Math.min(i11, Math.min(f10.h(), ceil));
                if (min > 0) {
                    f10.a(min);
                    i11 -= min;
                }
                if (f10.h() > 0) {
                    U[i10] = eVar;
                    i10++;
                }
            }
            length = i10;
        }
        c cVar = new c();
        e[] U2 = this.f46484a.U();
        int length2 = U2.length;
        while (i10 < length2) {
            b f11 = f(U2[i10]);
            f11.l(f11.b(), cVar);
            f11.c();
            i10++;
        }
        if (cVar.a()) {
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OutboundFlowController.java */
    /* loaded from: classes5.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        final okio.e f46488a;

        /* renamed from: b  reason: collision with root package name */
        final int f46489b;

        /* renamed from: c  reason: collision with root package name */
        int f46490c;

        /* renamed from: d  reason: collision with root package name */
        int f46491d;

        /* renamed from: e  reason: collision with root package name */
        e f46492e;

        /* renamed from: f  reason: collision with root package name */
        boolean f46493f;

        b(int i10, int i11) {
            this.f46493f = false;
            this.f46489b = i10;
            this.f46490c = i11;
            this.f46488a = new okio.e();
        }

        void a(int i10) {
            this.f46491d += i10;
        }

        int b() {
            return this.f46491d;
        }

        void c() {
            this.f46491d = 0;
        }

        void d(okio.e eVar, int i10, boolean z10) {
            this.f46488a.write(eVar, i10);
            this.f46493f |= z10;
        }

        boolean e() {
            if (this.f46488a.C0() > 0) {
                return true;
            }
            return false;
        }

        int f(int i10) {
            if (i10 > 0 && Integer.MAX_VALUE - i10 < this.f46490c) {
                throw new IllegalArgumentException("Window size overflow for stream: " + this.f46489b);
            }
            int i11 = this.f46490c + i10;
            this.f46490c = i11;
            return i11;
        }

        int g() {
            return Math.max(0, Math.min(this.f46490c, (int) this.f46488a.C0()));
        }

        int h() {
            return g() - this.f46491d;
        }

        int i() {
            return this.f46490c;
        }

        int j() {
            return Math.min(this.f46490c, m.this.f46487d.i());
        }

        void k(okio.e eVar, int i10, boolean z10) {
            boolean z11;
            do {
                int min = Math.min(i10, m.this.f46485b.maxDataLength());
                int i11 = -min;
                m.this.f46487d.f(i11);
                f(i11);
                try {
                    if (eVar.C0() == min && z10) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    m.this.f46485b.data(z11, this.f46489b, eVar, min);
                    this.f46492e.y().q(min);
                    i10 -= min;
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            } while (i10 > 0);
        }

        int l(int i10, c cVar) {
            int min = Math.min(i10, j());
            int i11 = 0;
            while (e() && min > 0) {
                if (min >= this.f46488a.C0()) {
                    i11 += (int) this.f46488a.C0();
                    okio.e eVar = this.f46488a;
                    k(eVar, (int) eVar.C0(), this.f46493f);
                } else {
                    i11 += min;
                    k(this.f46488a, min, false);
                }
                cVar.b();
                min = Math.min(i10 - i11, j());
            }
            return i11;
        }

        b(m mVar, e eVar, int i10) {
            this(eVar.P(), i10);
            this.f46492e = eVar;
        }
    }
}
