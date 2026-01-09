package com.ironsource;

import com.ironsource.mediationsdk.model.InterstitialPlacement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class nj {

    /* renamed from: n  reason: collision with root package name */
    private static final int f26336n = 0;

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<InterstitialPlacement> f26337a;

    /* renamed from: b  reason: collision with root package name */
    private h4 f26338b;

    /* renamed from: c  reason: collision with root package name */
    private int f26339c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f26340d;

    /* renamed from: e  reason: collision with root package name */
    private int f26341e;

    /* renamed from: f  reason: collision with root package name */
    private int f26342f;

    /* renamed from: g  reason: collision with root package name */
    private o5 f26343g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f26344h;

    /* renamed from: i  reason: collision with root package name */
    private long f26345i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f26346j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f26347k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f26348l;

    /* renamed from: m  reason: collision with root package name */
    private InterstitialPlacement f26349m;

    public nj() {
        this.f26337a = new ArrayList<>();
        this.f26338b = new h4();
        this.f26343g = new o5();
    }

    public InterstitialPlacement a() {
        Iterator<InterstitialPlacement> it2 = this.f26337a.iterator();
        while (it2.hasNext()) {
            InterstitialPlacement next = it2.next();
            if (next.isDefault()) {
                return next;
            }
        }
        return this.f26349m;
    }

    public int b() {
        return this.f26342f;
    }

    public int c() {
        return this.f26339c;
    }

    public int d() {
        return this.f26341e;
    }

    public long e() {
        return TimeUnit.SECONDS.toMillis(this.f26341e);
    }

    public boolean f() {
        return this.f26340d;
    }

    public o5 g() {
        return this.f26343g;
    }

    public long h() {
        return this.f26345i;
    }

    public h4 i() {
        return this.f26338b;
    }

    public boolean j() {
        return this.f26344h;
    }

    public boolean k() {
        return this.f26346j;
    }

    public boolean l() {
        return this.f26348l;
    }

    public boolean m() {
        return this.f26347k;
    }

    public String toString() {
        return "InterstitialConfigurations{parallelLoad=" + this.f26339c + ", bidderExclusive=" + this.f26340d + '}';
    }

    public nj(int i10, boolean z10, int i11, h4 h4Var, o5 o5Var, int i12, boolean z11, long j10, boolean z12, boolean z13, boolean z14) {
        this.f26337a = new ArrayList<>();
        this.f26339c = i10;
        this.f26340d = z10;
        this.f26341e = i11;
        this.f26338b = h4Var;
        this.f26343g = o5Var;
        this.f26346j = z12;
        this.f26347k = z13;
        this.f26342f = i12;
        this.f26344h = z11;
        this.f26345i = j10;
        this.f26348l = z14;
    }

    public InterstitialPlacement a(String str) {
        Iterator<InterstitialPlacement> it2 = this.f26337a.iterator();
        while (it2.hasNext()) {
            InterstitialPlacement next = it2.next();
            if (next.getPlacementName().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void a(InterstitialPlacement interstitialPlacement) {
        if (interstitialPlacement != null) {
            this.f26337a.add(interstitialPlacement);
            if (this.f26349m == null || interstitialPlacement.isPlacementId(0)) {
                this.f26349m = interstitialPlacement;
            }
        }
    }
}
