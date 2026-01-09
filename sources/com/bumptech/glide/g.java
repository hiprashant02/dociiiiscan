package com.bumptech.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import com.bumptech.glide.request.j;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import t3.k;
import t3.l;
/* compiled from: RequestBuilder.java */
/* loaded from: classes.dex */
public class g<TranscodeType> extends com.bumptech.glide.request.a<g<TranscodeType>> {
    protected static final com.bumptech.glide.request.h O = new com.bumptech.glide.request.h().g(com.bumptech.glide.load.engine.i.f9682c).f0(Priority.LOW).o0(true);
    private final Context A;
    private final h B;
    private final Class<TranscodeType> C;
    private final b D;
    private final d E;
    private i<?, ? super TranscodeType> F;
    private Object G;
    private List<com.bumptech.glide.request.g<TranscodeType>> H;
    private g<TranscodeType> I;
    private g<TranscodeType> J;
    private Float K;
    private boolean L = true;
    private boolean M;
    private boolean N;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestBuilder.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9516a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f9517b;

        static {
            int[] iArr = new int[Priority.values().length];
            f9517b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9517b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9517b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9517b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f9516a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9516a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9516a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9516a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9516a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9516a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9516a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9516a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g(b bVar, h hVar, Class<TranscodeType> cls, Context context) {
        this.D = bVar;
        this.B = hVar;
        this.C = cls;
        this.A = context;
        this.F = hVar.p(cls);
        this.E = bVar.i();
        D0(hVar.n());
        a(hVar.o());
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.bumptech.glide.request.a] */
    private com.bumptech.glide.request.e A0(Object obj, q3.h<TranscodeType> hVar, com.bumptech.glide.request.g<TranscodeType> gVar, RequestCoordinator requestCoordinator, i<?, ? super TranscodeType> iVar, Priority priority, int i10, int i11, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        i<?, ? super TranscodeType> iVar2;
        Priority C0;
        g<TranscodeType> gVar2 = this.I;
        if (gVar2 != null) {
            if (!this.N) {
                i<?, ? super TranscodeType> iVar3 = gVar2.F;
                if (gVar2.L) {
                    iVar2 = iVar;
                } else {
                    iVar2 = iVar3;
                }
                if (gVar2.N()) {
                    C0 = this.I.C();
                } else {
                    C0 = C0(priority);
                }
                Priority priority2 = C0;
                int z10 = this.I.z();
                int y10 = this.I.y();
                if (l.u(i10, i11) && !this.I.U()) {
                    z10 = aVar.z();
                    y10 = aVar.y();
                }
                j jVar = new j(obj, requestCoordinator);
                com.bumptech.glide.request.e T0 = T0(obj, hVar, gVar, aVar, jVar, iVar, priority, i10, i11, executor);
                this.N = true;
                g<TranscodeType> gVar3 = this.I;
                com.bumptech.glide.request.e z02 = gVar3.z0(obj, hVar, gVar, jVar, iVar2, priority2, z10, y10, gVar3, executor);
                this.N = false;
                jVar.n(T0, z02);
                return jVar;
            }
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        } else if (this.K != null) {
            j jVar2 = new j(obj, requestCoordinator);
            jVar2.n(T0(obj, hVar, gVar, aVar, jVar2, iVar, priority, i10, i11, executor), T0(obj, hVar, gVar, aVar.clone().n0(this.K.floatValue()), jVar2, iVar, C0(priority), i10, i11, executor));
            return jVar2;
        } else {
            return T0(obj, hVar, gVar, aVar, requestCoordinator, iVar, priority, i10, i11, executor);
        }
    }

    private Priority C0(Priority priority) {
        int i10 = a.f9517b[priority.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3 && i10 != 4) {
                    throw new IllegalArgumentException("unknown priority: " + C());
                }
                return Priority.IMMEDIATE;
            }
            return Priority.HIGH;
        }
        return Priority.NORMAL;
    }

    private void D0(List<com.bumptech.glide.request.g<Object>> list) {
        for (com.bumptech.glide.request.g<Object> gVar : list) {
            v0(gVar);
        }
    }

    private <Y extends q3.h<TranscodeType>> Y G0(Y y10, com.bumptech.glide.request.g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        k.d(y10);
        if (this.M) {
            com.bumptech.glide.request.e y02 = y0(y10, gVar, aVar, executor);
            com.bumptech.glide.request.e e10 = y10.e();
            if (y02.h(e10) && !J0(aVar, e10)) {
                if (!((com.bumptech.glide.request.e) k.d(e10)).isRunning()) {
                    e10.i();
                }
                return y10;
            }
            this.B.l(y10);
            y10.h(y02);
            this.B.A(y10, y02);
            return y10;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    private boolean J0(com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.e eVar) {
        if (!aVar.M() && eVar.b()) {
            return true;
        }
        return false;
    }

    private g<TranscodeType> R0(Object obj) {
        if (K()) {
            return d().R0(obj);
        }
        this.G = obj;
        this.M = true;
        return k0();
    }

    private g<TranscodeType> S0(Uri uri, g<TranscodeType> gVar) {
        if (uri != null && "android.resource".equals(uri.getScheme())) {
            return x0(gVar);
        }
        return gVar;
    }

    private com.bumptech.glide.request.e T0(Object obj, q3.h<TranscodeType> hVar, com.bumptech.glide.request.g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, RequestCoordinator requestCoordinator, i<?, ? super TranscodeType> iVar, Priority priority, int i10, int i11, Executor executor) {
        Context context = this.A;
        d dVar = this.E;
        return SingleRequest.y(context, dVar, obj, this.G, this.C, aVar, i10, i11, priority, hVar, gVar, this.H, requestCoordinator, dVar.f(), iVar.b(), executor);
    }

    private g<TranscodeType> x0(g<TranscodeType> gVar) {
        return gVar.p0(this.A.getTheme()).m0(s3.a.c(this.A));
    }

    private com.bumptech.glide.request.e y0(q3.h<TranscodeType> hVar, com.bumptech.glide.request.g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return z0(new Object(), hVar, gVar, null, this.F, aVar.C(), aVar.z(), aVar.y(), aVar, executor);
    }

    private com.bumptech.glide.request.e z0(Object obj, q3.h<TranscodeType> hVar, com.bumptech.glide.request.g<TranscodeType> gVar, RequestCoordinator requestCoordinator, i<?, ? super TranscodeType> iVar, Priority priority, int i10, int i11, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        com.bumptech.glide.request.b bVar;
        com.bumptech.glide.request.b bVar2;
        if (this.J != null) {
            bVar2 = new com.bumptech.glide.request.b(obj, requestCoordinator);
            bVar = bVar2;
        } else {
            bVar = null;
            bVar2 = requestCoordinator;
        }
        com.bumptech.glide.request.e A0 = A0(obj, hVar, gVar, bVar2, iVar, priority, i10, i11, aVar, executor);
        if (bVar == null) {
            return A0;
        }
        int z10 = this.J.z();
        int y10 = this.J.y();
        if (l.u(i10, i11) && !this.J.U()) {
            z10 = aVar.z();
            y10 = aVar.y();
        }
        g<TranscodeType> gVar2 = this.J;
        com.bumptech.glide.request.b bVar3 = bVar;
        bVar3.o(A0, gVar2.z0(obj, hVar, gVar, bVar3, gVar2.F, gVar2.C(), z10, y10, this.J, executor));
        return bVar3;
    }

    @Override // com.bumptech.glide.request.a
    /* renamed from: B0 */
    public g<TranscodeType> d() {
        g<TranscodeType> gVar = (g) super.clone();
        gVar.F = (i<?, ? super TranscodeType>) gVar.F.clone();
        if (gVar.H != null) {
            gVar.H = new ArrayList(gVar.H);
        }
        g<TranscodeType> gVar2 = gVar.I;
        if (gVar2 != null) {
            gVar.I = gVar2.d();
        }
        g<TranscodeType> gVar3 = gVar.J;
        if (gVar3 != null) {
            gVar.J = gVar3.d();
        }
        return gVar;
    }

    @Deprecated
    public com.bumptech.glide.request.d<TranscodeType> E0(int i10, int i11) {
        return U0(i10, i11);
    }

    public <Y extends q3.h<TranscodeType>> Y F0(Y y10) {
        return (Y) H0(y10, null, t3.e.b());
    }

    <Y extends q3.h<TranscodeType>> Y H0(Y y10, com.bumptech.glide.request.g<TranscodeType> gVar, Executor executor) {
        return (Y) G0(y10, gVar, this, executor);
    }

    public q3.i<ImageView, TranscodeType> I0(ImageView imageView) {
        g<TranscodeType> gVar;
        l.b();
        k.d(imageView);
        if (!T() && R() && imageView.getScaleType() != null) {
            switch (a.f9516a[imageView.getScaleType().ordinal()]) {
                case 1:
                    gVar = clone().W();
                    break;
                case 2:
                    gVar = clone().X();
                    break;
                case 3:
                case 4:
                case 5:
                    gVar = clone().Y();
                    break;
                case 6:
                    gVar = clone().X();
                    break;
            }
            return (q3.i) G0(this.E.a(imageView, this.C), null, gVar, t3.e.b());
        }
        gVar = this;
        return (q3.i) G0(this.E.a(imageView, this.C), null, gVar, t3.e.b());
    }

    public g<TranscodeType> K0(com.bumptech.glide.request.g<TranscodeType> gVar) {
        if (K()) {
            return d().K0(gVar);
        }
        this.H = null;
        return v0(gVar);
    }

    public g<TranscodeType> L0(Bitmap bitmap) {
        return R0(bitmap).a(com.bumptech.glide.request.h.w0(com.bumptech.glide.load.engine.i.f9681b));
    }

    public g<TranscodeType> M0(Uri uri) {
        return S0(uri, R0(uri));
    }

    public g<TranscodeType> N0(File file) {
        return R0(file);
    }

    public g<TranscodeType> O0(Integer num) {
        return x0(R0(num));
    }

    public g<TranscodeType> P0(Object obj) {
        return R0(obj);
    }

    public g<TranscodeType> Q0(String str) {
        return R0(str);
    }

    public com.bumptech.glide.request.d<TranscodeType> U0(int i10, int i11) {
        com.bumptech.glide.request.f fVar = new com.bumptech.glide.request.f(i10, i11);
        return (com.bumptech.glide.request.d) H0(fVar, fVar, t3.e.a());
    }

    @Deprecated
    public g<TranscodeType> V0(float f10) {
        if (K()) {
            return d().V0(f10);
        }
        if (f10 >= 0.0f && f10 <= 1.0f) {
            this.K = Float.valueOf(f10);
            return k0();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    public g<TranscodeType> W0(i<?, ? super TranscodeType> iVar) {
        if (K()) {
            return d().W0(iVar);
        }
        this.F = (i) k.d(iVar);
        this.L = false;
        return k0();
    }

    @Override // com.bumptech.glide.request.a
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (!super.equals(gVar) || !Objects.equals(this.C, gVar.C) || !this.F.equals(gVar.F) || !Objects.equals(this.G, gVar.G) || !Objects.equals(this.H, gVar.H) || !Objects.equals(this.I, gVar.I) || !Objects.equals(this.J, gVar.J) || !Objects.equals(this.K, gVar.K) || this.L != gVar.L || this.M != gVar.M) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.a
    public int hashCode() {
        return l.q(this.M, l.q(this.L, l.p(this.K, l.p(this.J, l.p(this.I, l.p(this.H, l.p(this.G, l.p(this.F, l.p(this.C, super.hashCode())))))))));
    }

    public g<TranscodeType> v0(com.bumptech.glide.request.g<TranscodeType> gVar) {
        if (K()) {
            return d().v0(gVar);
        }
        if (gVar != null) {
            if (this.H == null) {
                this.H = new ArrayList();
            }
            this.H.add(gVar);
        }
        return k0();
    }

    @Override // com.bumptech.glide.request.a
    /* renamed from: w0 */
    public g<TranscodeType> a(com.bumptech.glide.request.a<?> aVar) {
        k.d(aVar);
        return (g) super.a(aVar);
    }
}
