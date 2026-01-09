package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes4.dex */
public class u6 {

    /* renamed from: p  reason: collision with root package name */
    private static final int f27913p = 0;

    /* renamed from: a  reason: collision with root package name */
    private h4 f27914a;

    /* renamed from: b  reason: collision with root package name */
    private int f27915b;

    /* renamed from: c  reason: collision with root package name */
    private long f27916c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f27917d;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<h7> f27918e;

    /* renamed from: f  reason: collision with root package name */
    private h7 f27919f;

    /* renamed from: g  reason: collision with root package name */
    private int f27920g;

    /* renamed from: h  reason: collision with root package name */
    private int f27921h;

    /* renamed from: i  reason: collision with root package name */
    private o5 f27922i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f27923j;

    /* renamed from: k  reason: collision with root package name */
    private long f27924k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f27925l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f27926m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f27927n;

    /* renamed from: o  reason: collision with root package name */
    private long f27928o;

    public u6() {
        this.f27914a = new h4();
        this.f27918e = new ArrayList<>();
    }

    public int a() {
        return this.f27915b;
    }

    public long b() {
        return this.f27916c;
    }

    public boolean c() {
        return this.f27917d;
    }

    public o5 d() {
        return this.f27922i;
    }

    public long e() {
        return this.f27924k;
    }

    public int f() {
        return this.f27921h;
    }

    public h4 g() {
        return this.f27914a;
    }

    public int h() {
        return this.f27920g;
    }

    public h7 i() {
        Iterator<h7> it2 = this.f27918e.iterator();
        while (it2.hasNext()) {
            h7 next = it2.next();
            if (next.isDefault()) {
                return next;
            }
        }
        h7 h7Var = this.f27919f;
        if (h7Var != null) {
            return h7Var;
        }
        return new lb();
    }

    public long j() {
        return this.f27928o;
    }

    public boolean k() {
        return this.f27923j;
    }

    public boolean l() {
        return this.f27925l;
    }

    public boolean m() {
        return this.f27927n;
    }

    public boolean n() {
        return this.f27926m;
    }

    public String toString() {
        return "BannerConfigurations{parallelLoad=" + this.f27915b + ", bidderExclusive=" + this.f27917d + '}';
    }

    public u6(int i10, long j10, boolean z10, h4 h4Var, int i11, o5 o5Var, int i12, boolean z11, long j11, boolean z12, boolean z13, boolean z14, long j12) {
        this.f27918e = new ArrayList<>();
        this.f27915b = i10;
        this.f27916c = j10;
        this.f27917d = z10;
        this.f27914a = h4Var;
        this.f27920g = i11;
        this.f27921h = i12;
        this.f27922i = o5Var;
        this.f27923j = z11;
        this.f27924k = j11;
        this.f27925l = z12;
        this.f27926m = z13;
        this.f27927n = z14;
        this.f27928o = j12;
    }

    public h7 a(String str) {
        Iterator<h7> it2 = this.f27918e.iterator();
        while (it2.hasNext()) {
            h7 next = it2.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void a(h7 h7Var) {
        if (h7Var != null) {
            this.f27918e.add(h7Var);
            if (this.f27919f == null || h7Var.isPlacementId(0)) {
                this.f27919f = h7Var;
            }
        }
    }
}
