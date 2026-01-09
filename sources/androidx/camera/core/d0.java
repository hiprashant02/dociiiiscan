package androidx.camera.core;

import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: FocusMeteringAction.java */
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a  reason: collision with root package name */
    private final List<r1> f2742a;

    /* renamed from: b  reason: collision with root package name */
    private final List<r1> f2743b;

    /* renamed from: c  reason: collision with root package name */
    private final List<r1> f2744c;

    /* renamed from: d  reason: collision with root package name */
    private final long f2745d;

    d0(a aVar) {
        this.f2742a = Collections.unmodifiableList(aVar.f2746a);
        this.f2743b = Collections.unmodifiableList(aVar.f2747b);
        this.f2744c = Collections.unmodifiableList(aVar.f2748c);
        this.f2745d = aVar.f2749d;
    }

    public long a() {
        return this.f2745d;
    }

    public List<r1> b() {
        return this.f2743b;
    }

    public List<r1> c() {
        return this.f2742a;
    }

    public List<r1> d() {
        return this.f2744c;
    }

    public boolean e() {
        if (this.f2745d > 0) {
            return true;
        }
        return false;
    }

    /* compiled from: FocusMeteringAction.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final List<r1> f2746a;

        /* renamed from: b  reason: collision with root package name */
        final List<r1> f2747b;

        /* renamed from: c  reason: collision with root package name */
        final List<r1> f2748c;

        /* renamed from: d  reason: collision with root package name */
        long f2749d;

        public a(r1 r1Var, int i10) {
            this.f2746a = new ArrayList();
            this.f2747b = new ArrayList();
            this.f2748c = new ArrayList();
            this.f2749d = TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL;
            a(r1Var, i10);
        }

        public a a(r1 r1Var, int i10) {
            boolean z10;
            boolean z11 = false;
            if (r1Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.b(z10, "Point cannot be null.");
            if (i10 >= 1 && i10 <= 7) {
                z11 = true;
            }
            androidx.core.util.i.b(z11, "Invalid metering mode " + i10);
            if ((i10 & 1) != 0) {
                this.f2746a.add(r1Var);
            }
            if ((i10 & 2) != 0) {
                this.f2747b.add(r1Var);
            }
            if ((i10 & 4) != 0) {
                this.f2748c.add(r1Var);
            }
            return this;
        }

        public d0 b() {
            return new d0(this);
        }

        public a c() {
            this.f2749d = 0L;
            return this;
        }

        public a d(int i10) {
            if ((i10 & 1) != 0) {
                this.f2746a.clear();
            }
            if ((i10 & 2) != 0) {
                this.f2747b.clear();
            }
            if ((i10 & 4) != 0) {
                this.f2748c.clear();
            }
            return this;
        }

        public a(d0 d0Var) {
            ArrayList arrayList = new ArrayList();
            this.f2746a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f2747b = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            this.f2748c = arrayList3;
            this.f2749d = TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL;
            arrayList.addAll(d0Var.c());
            arrayList2.addAll(d0Var.b());
            arrayList3.addAll(d0Var.d());
            this.f2749d = d0Var.a();
        }
    }
}
