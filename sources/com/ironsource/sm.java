package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes4.dex */
public final class sm {

    /* renamed from: m  reason: collision with root package name */
    public static final a f27627m = new a(null);

    /* renamed from: n  reason: collision with root package name */
    private static final int f27628n = 0;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f27629a;

    /* renamed from: b  reason: collision with root package name */
    private h4 f27630b;

    /* renamed from: c  reason: collision with root package name */
    private int f27631c;

    /* renamed from: d  reason: collision with root package name */
    private long f27632d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f27633e;

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<dn> f27634f;

    /* renamed from: g  reason: collision with root package name */
    private dn f27635g;

    /* renamed from: h  reason: collision with root package name */
    private int f27636h;

    /* renamed from: i  reason: collision with root package name */
    private o5 f27637i;

    /* renamed from: j  reason: collision with root package name */
    private long f27638j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f27639k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f27640l;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public sm(int i10, long j10, boolean z10, h4 events, o5 auctionSettings, int i11, long j11, boolean z11, boolean z12, boolean z13) {
        kotlin.jvm.internal.r.g(events, "events");
        kotlin.jvm.internal.r.g(auctionSettings, "auctionSettings");
        this.f27629a = z13;
        this.f27634f = new ArrayList<>();
        this.f27631c = i10;
        this.f27632d = j10;
        this.f27633e = z10;
        this.f27630b = events;
        this.f27636h = i11;
        this.f27637i = auctionSettings;
        this.f27638j = j11;
        this.f27639k = z11;
        this.f27640l = z12;
    }

    public final dn a(String placementName) {
        kotlin.jvm.internal.r.g(placementName, "placementName");
        Iterator<dn> it2 = this.f27634f.iterator();
        while (it2.hasNext()) {
            dn next = it2.next();
            if (kotlin.jvm.internal.r.b(next.getPlacementName(), placementName)) {
                return next;
            }
        }
        return null;
    }

    public final int b() {
        return this.f27631c;
    }

    public final long c() {
        return this.f27632d;
    }

    public final o5 d() {
        return this.f27637i;
    }

    public final dn e() {
        Iterator<dn> it2 = this.f27634f.iterator();
        while (it2.hasNext()) {
            dn next = it2.next();
            if (next.isDefault()) {
                return next;
            }
        }
        return this.f27635g;
    }

    public final int f() {
        return this.f27636h;
    }

    public final h4 g() {
        return this.f27630b;
    }

    public final long h() {
        return this.f27638j;
    }

    public final boolean i() {
        return this.f27639k;
    }

    public final boolean j() {
        return this.f27629a;
    }

    public final boolean k() {
        return this.f27640l;
    }

    public String toString() {
        return "NativeAdConfigurations{parallelLoad=" + this.f27631c + ", bidderExclusive=" + this.f27633e + '}';
    }

    public final void a(int i10) {
        this.f27631c = i10;
    }

    public final void b(int i10) {
        this.f27636h = i10;
    }

    public final void c(boolean z10) {
        this.f27640l = z10;
    }

    public final void a(long j10) {
        this.f27632d = j10;
    }

    public final void b(long j10) {
        this.f27638j = j10;
    }

    public final void a(dn dnVar) {
        if (dnVar != null) {
            this.f27634f.add(dnVar);
            if (this.f27635g == null || dnVar.getPlacementId() == 0) {
                this.f27635g = dnVar;
            }
        }
    }

    public final void b(boolean z10) {
        this.f27639k = z10;
    }

    public final void a(h4 h4Var) {
        kotlin.jvm.internal.r.g(h4Var, "<set-?>");
        this.f27630b = h4Var;
    }

    public final void a(o5 o5Var) {
        kotlin.jvm.internal.r.g(o5Var, "<set-?>");
        this.f27637i = o5Var;
    }

    public final void a(boolean z10) {
        this.f27633e = z10;
    }

    public final boolean a() {
        return this.f27633e;
    }
}
