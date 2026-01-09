package rn;

import org.bouncycastle.crypto.h;
/* loaded from: classes5.dex */
class a {

    /* renamed from: a  reason: collision with root package name */
    private final int f52085a;

    /* renamed from: b  reason: collision with root package name */
    private final int f52086b;

    /* renamed from: c  reason: collision with root package name */
    private final int f52087c;

    /* renamed from: d  reason: collision with root package name */
    private final int f52088d;

    /* renamed from: e  reason: collision with root package name */
    private final int f52089e;

    /* renamed from: f  reason: collision with root package name */
    private final int f52090f;

    /* renamed from: g  reason: collision with root package name */
    private final int f52091g;

    /* renamed from: h  reason: collision with root package name */
    private final short[] f52092h;

    /* renamed from: i  reason: collision with root package name */
    private final int f52093i;

    /* renamed from: j  reason: collision with root package name */
    private final int f52094j;

    /* renamed from: k  reason: collision with root package name */
    private final int f52095k;

    /* renamed from: l  reason: collision with root package name */
    private final int f52096l;

    /* renamed from: m  reason: collision with root package name */
    private final int f52097m;

    /* renamed from: n  reason: collision with root package name */
    private final int f52098n;

    /* renamed from: o  reason: collision with root package name */
    private final int f52099o;

    /* renamed from: p  reason: collision with root package name */
    private final int f52100p;

    /* renamed from: q  reason: collision with root package name */
    private final int f52101q;

    /* renamed from: r  reason: collision with root package name */
    private final int f52102r;

    /* renamed from: s  reason: collision with root package name */
    private final int f52103s;

    /* renamed from: t  reason: collision with root package name */
    private final int f52104t;

    /* renamed from: u  reason: collision with root package name */
    private final h f52105u;

    /* renamed from: v  reason: collision with root package name */
    private final c f52106v;

    public a(int i10, int i11, int i12, short[] sArr, h hVar, c cVar) {
        this.f52087c = i10;
        this.f52085a = i11;
        this.f52086b = 1 << i11;
        this.f52088d = i12;
        int i13 = i12 * 8 * 8;
        this.f52093i = i13;
        this.f52094j = i13;
        this.f52095k = i13;
        this.f52096l = i13;
        this.f52097m = i13;
        this.f52098n = i13;
        this.f52099o = i13 / 8;
        this.f52100p = i13 / 8;
        int i14 = i13 / 8;
        this.f52101q = i14;
        this.f52102r = i13 / 8;
        int i15 = i13 / 8;
        this.f52103s = i15;
        this.f52104t = i13 / 8;
        int i16 = ((i11 * i10) * 8) / 8;
        this.f52091g = (((i11 * 8) * 8) / 8) + i16;
        int i17 = i16 + 16;
        this.f52090f = i17;
        this.f52089e = i14 + i17 + (i10 * 2 * 8) + i15;
        this.f52092h = sArr;
        this.f52105u = hVar;
        this.f52106v = cVar;
    }
}
