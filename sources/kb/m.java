package kb;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
/* compiled from: ShapePath.java */
/* loaded from: classes3.dex */
public class m {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public float f47693a;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public float f47694b;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public float f47695c;
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    public float f47696d;
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    public float f47697e;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public float f47698f;

    /* renamed from: g  reason: collision with root package name */
    private final List<f> f47699g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final List<g> f47700h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private boolean f47701i;

    /* compiled from: ShapePath.java */
    /* loaded from: classes3.dex */
    class a extends g {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f47702c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Matrix f47703d;

        a(List list, Matrix matrix) {
            this.f47702c = list;
            this.f47703d = matrix;
        }

        @Override // kb.m.g
        public void a(Matrix matrix, jb.a aVar, int i10, Canvas canvas) {
            for (g gVar : this.f47702c) {
                gVar.a(this.f47703d, aVar, i10, canvas);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShapePath.java */
    /* loaded from: classes3.dex */
    public static class b extends g {

        /* renamed from: c  reason: collision with root package name */
        private final d f47705c;

        public b(d dVar) {
            this.f47705c = dVar;
        }

        @Override // kb.m.g
        public void a(Matrix matrix, jb.a aVar, int i10, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f47705c.k(), this.f47705c.o(), this.f47705c.l(), this.f47705c.j()), i10, this.f47705c.m(), this.f47705c.n());
        }
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes3.dex */
    static class c extends g {

        /* renamed from: c  reason: collision with root package name */
        private final e f47706c;

        /* renamed from: d  reason: collision with root package name */
        private final float f47707d;

        /* renamed from: e  reason: collision with root package name */
        private final float f47708e;

        public c(e eVar, float f10, float f11) {
            this.f47706c = eVar;
            this.f47707d = f10;
            this.f47708e = f11;
        }

        @Override // kb.m.g
        public void a(Matrix matrix, jb.a aVar, int i10, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f47706c.f47717c - this.f47708e, this.f47706c.f47716b - this.f47707d), 0.0f);
            this.f47720a.set(matrix);
            this.f47720a.preTranslate(this.f47707d, this.f47708e);
            this.f47720a.preRotate(c());
            aVar.b(canvas, this.f47720a, rectF, i10);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f47706c.f47717c - this.f47708e) / (this.f47706c.f47716b - this.f47707d)));
        }
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes3.dex */
    public static class d extends f {

        /* renamed from: h  reason: collision with root package name */
        private static final RectF f47709h = new RectF();
        @Deprecated

        /* renamed from: b  reason: collision with root package name */
        public float f47710b;
        @Deprecated

        /* renamed from: c  reason: collision with root package name */
        public float f47711c;
        @Deprecated

        /* renamed from: d  reason: collision with root package name */
        public float f47712d;
        @Deprecated

        /* renamed from: e  reason: collision with root package name */
        public float f47713e;
        @Deprecated

        /* renamed from: f  reason: collision with root package name */
        public float f47714f;
        @Deprecated

        /* renamed from: g  reason: collision with root package name */
        public float f47715g;

        public d(float f10, float f11, float f12, float f13) {
            q(f10);
            u(f11);
            r(f12);
            p(f13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f47713e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f47710b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f47712d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f47714f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f47715g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f47711c;
        }

        private void p(float f10) {
            this.f47713e = f10;
        }

        private void q(float f10) {
            this.f47710b = f10;
        }

        private void r(float f10) {
            this.f47712d = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f10) {
            this.f47714f = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f10) {
            this.f47715g = f10;
        }

        private void u(float f10) {
            this.f47711c = f10;
        }

        @Override // kb.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f47718a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f47709h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes3.dex */
    public static class e extends f {

        /* renamed from: b  reason: collision with root package name */
        private float f47716b;

        /* renamed from: c  reason: collision with root package name */
        private float f47717c;

        @Override // kb.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f47718a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f47716b, this.f47717c);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* loaded from: classes3.dex */
    public static abstract class f {

        /* renamed from: a  reason: collision with root package name */
        protected final Matrix f47718a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShapePath.java */
    /* loaded from: classes3.dex */
    public static abstract class g {

        /* renamed from: b  reason: collision with root package name */
        static final Matrix f47719b = new Matrix();

        /* renamed from: a  reason: collision with root package name */
        final Matrix f47720a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, jb.a aVar, int i10, Canvas canvas);

        public final void b(jb.a aVar, int i10, Canvas canvas) {
            a(f47719b, aVar, i10, canvas);
        }
    }

    public m() {
        n(0.0f, 0.0f);
    }

    private void b(float f10) {
        if (g() == f10) {
            return;
        }
        float g10 = ((f10 - g()) + 360.0f) % 360.0f;
        if (g10 > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(g10);
        this.f47700h.add(new b(dVar));
        p(f10);
    }

    private void c(g gVar, float f10, float f11) {
        b(f10);
        this.f47700h.add(gVar);
        p(f11);
    }

    private float g() {
        return this.f47697e;
    }

    private float h() {
        return this.f47698f;
    }

    private void p(float f10) {
        this.f47697e = f10;
    }

    private void q(float f10) {
        this.f47698f = f10;
    }

    private void r(float f10) {
        this.f47695c = f10;
    }

    private void s(float f10) {
        this.f47696d = f10;
    }

    private void t(float f10) {
        this.f47693a = f10;
    }

    private void u(float f10) {
        this.f47694b = f10;
    }

    public void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        boolean z10;
        float f16;
        d dVar = new d(f10, f11, f12, f13);
        dVar.s(f14);
        dVar.t(f15);
        this.f47699g.add(dVar);
        b bVar = new b(dVar);
        float f17 = f14 + f15;
        if (f15 < 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        if (z10) {
            f16 = (180.0f + f17) % 360.0f;
        } else {
            f16 = f17;
        }
        c(bVar, f14, f16);
        double d10 = f17;
        r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f47699g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f47699g.get(i10).a(matrix, path);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.f47701i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f47700h), new Matrix(matrix));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float i() {
        return this.f47695c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float j() {
        return this.f47696d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float k() {
        return this.f47693a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float l() {
        return this.f47694b;
    }

    public void m(float f10, float f11) {
        e eVar = new e();
        eVar.f47716b = f10;
        eVar.f47717c = f11;
        this.f47699g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f10);
        s(f11);
    }

    public void n(float f10, float f11) {
        o(f10, f11, 270.0f, 0.0f);
    }

    public void o(float f10, float f11, float f12, float f13) {
        t(f10);
        u(f11);
        r(f10);
        s(f11);
        p(f12);
        q((f12 + f13) % 360.0f);
        this.f47699g.clear();
        this.f47700h.clear();
        this.f47701i = false;
    }
}
