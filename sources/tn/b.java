package tn;

import no.h;
import no.i;
import no.k;
/* loaded from: classes5.dex */
public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    private int f53143c;

    /* renamed from: d  reason: collision with root package name */
    private int f53144d;

    /* renamed from: e  reason: collision with root package name */
    private no.b f53145e;

    /* renamed from: f  reason: collision with root package name */
    private i f53146f;

    /* renamed from: g  reason: collision with root package name */
    private h f53147g;

    /* renamed from: h  reason: collision with root package name */
    private no.a f53148h;

    /* renamed from: i  reason: collision with root package name */
    private i[] f53149i;

    public b(int i10, int i11, no.b bVar, i iVar, no.a aVar, h hVar, String str) {
        super(true, str);
        this.f53143c = i10;
        this.f53144d = i11;
        this.f53145e = bVar;
        this.f53146f = iVar;
        this.f53148h = aVar;
        this.f53147g = hVar;
        this.f53149i = new k(bVar, iVar).c();
    }

    public no.b b() {
        return this.f53145e;
    }

    public i c() {
        return this.f53146f;
    }

    public no.a d() {
        return this.f53148h;
    }

    public int e() {
        return this.f53144d;
    }

    public int f() {
        return this.f53143c;
    }

    public h g() {
        return this.f53147g;
    }

    public b(int i10, int i11, no.b bVar, i iVar, h hVar, String str) {
        this(i10, i11, bVar, iVar, no.c.a(bVar, iVar), hVar, str);
    }
}
