package com.bykv.vk.openvk.Ry.Ry.tU.LbE;

import com.bykv.vk.openvk.Ry.Ry.tU.LbE.e;
/* loaded from: classes.dex */
public abstract class b implements e {

    /* renamed from: a  reason: collision with root package name */
    private e.d f10044a;

    /* renamed from: b  reason: collision with root package name */
    private e.f f10045b;

    /* renamed from: c  reason: collision with root package name */
    private e.InterfaceC0165e f10046c;

    /* renamed from: d  reason: collision with root package name */
    private e.b f10047d;

    /* renamed from: e  reason: collision with root package name */
    private e.a f10048e;

    /* renamed from: f  reason: collision with root package name */
    private e.g f10049f;

    /* renamed from: g  reason: collision with root package name */
    private e.c f10050g;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f10051h = false;

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void Ry(boolean z10) {
        this.f10051h = z10;
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public final void a(e.InterfaceC0165e interfaceC0165e) {
        this.f10046c = interfaceC0165e;
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public final void c(e.d dVar) {
        this.f10044a = dVar;
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public final void e(e.a aVar) {
        this.f10048e = aVar;
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public final void f(e.f fVar) {
        this.f10045b = fVar;
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public final void g(e.b bVar) {
        this.f10047d = bVar;
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public final void h(e.c cVar) {
        this.f10050g = cVar;
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public final void i(e.g gVar) {
        this.f10049f = gVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void k() {
        try {
            e.b bVar = this.f10047d;
            if (bVar != null) {
                bVar.zJ(this);
            }
        } catch (Throwable unused) {
        }
    }

    public void l() {
        this.f10044a = null;
        this.f10046c = null;
        this.f10045b = null;
        this.f10047d = null;
        this.f10048e = null;
        this.f10049f = null;
        this.f10050g = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void m(int i10) {
        try {
            e.InterfaceC0165e interfaceC0165e = this.f10046c;
            if (interfaceC0165e != null) {
                interfaceC0165e.Ry(this, i10);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void n(int i10, int i11, int i12, int i13) {
        try {
            e.a aVar = this.f10048e;
            if (aVar != null) {
                aVar.Ry(this, i10, i11, i12, i13);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean o(int i10, int i11) {
        try {
            e.g gVar = this.f10049f;
            if (gVar != null) {
                if (gVar.Ry(this, i10, i11)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void p() {
        try {
            e.d dVar = this.f10044a;
            if (dVar != null) {
                dVar.tU(this);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean q(int i10, int i11) {
        try {
            e.c cVar = this.f10050g;
            if (cVar != null) {
                if (cVar.tU(this, i10, i11)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void r() {
        try {
            e.f fVar = this.f10045b;
            if (fVar != null) {
                fVar.Ry(this);
            }
        } catch (Throwable unused) {
        }
    }
}
