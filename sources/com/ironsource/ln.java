package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public final class ln {

    /* renamed from: e  reason: collision with root package name */
    public static final a f25202e = new a(null);

    /* renamed from: f  reason: collision with root package name */
    private static volatile ln f25203f;

    /* renamed from: a  reason: collision with root package name */
    private dq f25204a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f25205b;

    /* renamed from: c  reason: collision with root package name */
    private String f25206c;

    /* renamed from: d  reason: collision with root package name */
    private s8 f25207d;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final e3 a(IronSource.AD_UNIT adFormat) {
            kotlin.jvm.internal.r.g(adFormat, "adFormat");
            ln lnVar = ln.f25203f;
            s8 b10 = lnVar != null ? lnVar.b() : null;
            ln lnVar2 = ln.f25203f;
            dq e10 = lnVar2 != null ? lnVar2.e() : null;
            return (b10 == null || e10 == null) ? new kb() : new r7(b10, e10, adFormat);
        }

        public final ln a() {
            ln lnVar = ln.f25203f;
            if (lnVar == null) {
                synchronized (this) {
                    lnVar = ln.f25203f;
                    if (lnVar == null) {
                        lnVar = new ln(null);
                        ln.f25203f = lnVar;
                    }
                }
            }
            return lnVar;
        }
    }

    private ln() {
        this.f25205b = new AtomicBoolean(false);
        this.f25206c = "";
    }

    public static final ln d() {
        return f25202e.a();
    }

    public final s8 b() {
        return this.f25207d;
    }

    public final AtomicBoolean c() {
        return this.f25205b;
    }

    public final dq e() {
        return this.f25204a;
    }

    public final String f() {
        return this.f25206c;
    }

    public final void g() {
        this.f25205b.set(true);
    }

    public /* synthetic */ ln(kotlin.jvm.internal.j jVar) {
        this();
    }

    public final void a(dq dqVar) {
        this.f25204a = dqVar;
    }

    public final void a(s8 s8Var) {
        this.f25207d = s8Var;
    }

    public final void a(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f25206c = str;
    }
}
