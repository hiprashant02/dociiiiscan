package com.ironsource;

import com.ironsource.mediationsdk.model.Placement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class zq {

    /* renamed from: o  reason: collision with root package name */
    private static final int f28674o = 0;

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<Placement> f28675a;

    /* renamed from: b  reason: collision with root package name */
    private h4 f28676b;

    /* renamed from: c  reason: collision with root package name */
    private int f28677c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f28678d;

    /* renamed from: e  reason: collision with root package name */
    private int f28679e;

    /* renamed from: f  reason: collision with root package name */
    private int f28680f;

    /* renamed from: g  reason: collision with root package name */
    private int f28681g;

    /* renamed from: h  reason: collision with root package name */
    private long f28682h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f28683i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f28684j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f28685k;

    /* renamed from: l  reason: collision with root package name */
    private Placement f28686l;

    /* renamed from: m  reason: collision with root package name */
    private o5 f28687m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f28688n;

    public zq() {
        this.f28675a = new ArrayList<>();
        this.f28676b = new h4();
    }

    public Placement a() {
        Iterator<Placement> it2 = this.f28675a.iterator();
        while (it2.hasNext()) {
            Placement next = it2.next();
            if (next.isDefault()) {
                return next;
            }
        }
        return this.f28686l;
    }

    public int b() {
        return this.f28681g;
    }

    public int c() {
        return this.f28680f;
    }

    public boolean d() {
        return this.f28688n;
    }

    public ArrayList<Placement> e() {
        return this.f28675a;
    }

    public boolean f() {
        return this.f28683i;
    }

    public int g() {
        return this.f28677c;
    }

    public int h() {
        return this.f28679e;
    }

    public long i() {
        return TimeUnit.SECONDS.toMillis(this.f28679e);
    }

    public boolean j() {
        return this.f28678d;
    }

    public o5 k() {
        return this.f28687m;
    }

    public long l() {
        return this.f28682h;
    }

    public h4 m() {
        return this.f28676b;
    }

    public boolean n() {
        return this.f28685k;
    }

    public boolean o() {
        return this.f28684j;
    }

    public String toString() {
        return "RewardedVideoConfigurations{parallelLoad=" + this.f28677c + ", bidderExclusive=" + this.f28678d + '}';
    }

    public zq(int i10, boolean z10, int i11, int i12, h4 h4Var, o5 o5Var, int i13, boolean z11, long j10, boolean z12, boolean z13, boolean z14) {
        this.f28675a = new ArrayList<>();
        this.f28677c = i10;
        this.f28678d = z10;
        this.f28679e = i11;
        this.f28676b = h4Var;
        this.f28680f = i12;
        this.f28687m = o5Var;
        this.f28681g = i13;
        this.f28688n = z11;
        this.f28682h = j10;
        this.f28683i = z12;
        this.f28684j = z13;
        this.f28685k = z14;
    }

    public Placement a(String str) {
        Iterator<Placement> it2 = this.f28675a.iterator();
        while (it2.hasNext()) {
            Placement next = it2.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void a(Placement placement) {
        if (placement != null) {
            this.f28675a.add(placement);
            if (this.f28686l == null || placement.isPlacementId(0)) {
                this.f28686l = placement;
            }
        }
    }
}
