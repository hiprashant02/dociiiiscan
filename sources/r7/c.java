package r7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLES20;
import com.cv.docscanner.R;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.k;
import com.cv.lufick.common.helper.q1;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.ExportModeEnum;
import com.cv.lufick.editor.docscannereditor.ext.external.executor.platform.newscrt.scrt.GDLShapeScript;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.DocColorState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
import java.io.File;
import java.lang.ref.SoftReference;
import l7.i;
import u6.e0;
import u6.g;
import w7.e;
import z7.f;
/* compiled from: SourceImgLoadProcess.java */
/* loaded from: classes2.dex */
public class c extends s7.a implements w7.a {
    private static int J = i.c("GlLoadOperationLoadPreview");
    private n C;
    private l D;
    private DocColorState E;
    private ColorOptionEnum G;

    /* renamed from: t  reason: collision with root package name */
    private y6.c f51831t;

    /* renamed from: u  reason: collision with root package name */
    private y6.b f51832u;

    /* renamed from: v  reason: collision with root package name */
    private c7.d f51833v;

    /* renamed from: w  reason: collision with root package name */
    private GDLShapeScript f51834w;
    private float H = 0.0f;

    /* renamed from: x  reason: collision with root package name */
    private int f51835x = 0;

    /* renamed from: y  reason: collision with root package name */
    public boolean f51836y = false;

    /* renamed from: z  reason: collision with root package name */
    public boolean f51837z = false;
    private SoftReference<Bitmap> A = new SoftReference<>(q1.f13564a);
    private Rect B = null;
    s7.b F = new s7.b();
    boolean I = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SourceImgLoadProcess.java */
    /* loaded from: classes2.dex */
    public class a extends i.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f51838a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ n f51839b;

        a(l lVar, n nVar) {
            this.f51838a = lVar;
            this.f51839b = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.A != null && c.this.A.get() != null) {
                ((Bitmap) c.this.A.get()).recycle();
            }
            c cVar = c.this;
            cVar.A = cVar.I(this.f51838a, this.f51839b);
            c.this.B = this.f51839b.A();
            c cVar2 = c.this;
            cVar2.f51836y = true;
            cVar2.f51837z = false;
            l.N((Bitmap) cVar2.A.get(), c.this.f51835x);
            c.this.h();
        }
    }

    private y6.b E(y6.b bVar, y6.c cVar) {
        bVar.F();
        this.f51833v.j(this.f51834w);
        this.f51834w.q(cVar);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51833v.i();
        bVar.I();
        return bVar;
    }

    private Bitmap G(ExportModeEnum exportModeEnum) {
        Bitmap z10;
        k().m(new e.b(R.string.loading_image, 0));
        String m10 = l.m();
        if (m10 != null) {
            z10 = k.d(m10, exportModeEnum);
        } else {
            z10 = this.D.z();
        }
        if (z10 != null && z10.getWidth() > 0) {
            M(z10);
            return z10;
        }
        throw DSException.C("Unable to decode Image, Got bitmap null or empty \nFile path :" + m10 + "\nFile exist :" + new File(m10).exists());
    }

    private y6.c J() {
        SoftReference<Bitmap> softReference = this.A;
        if (softReference == null || softReference.get() == null || this.A.get().isRecycled()) {
            this.A = I(this.D, this.C);
        }
        this.f51831t.A(this.A.get());
        return this.f51831t;
    }

    private boolean K() {
        float intensity = this.E.getIntensity() + this.E.getIntensity2() + this.E.getIntensity3();
        if (this.G == null || this.E.getCurrentMode() != this.G) {
            return true;
        }
        if (this.E.getCurrentMode() == this.G && this.E.getCurrentMode().isBitmapFilter() && intensity != this.H) {
            return true;
        }
        return false;
    }

    private void M(Bitmap bitmap) {
        double radians = Math.toRadians(this.f51835x);
        double abs = Math.abs(Math.cos(radians));
        double abs2 = Math.abs(Math.sin(radians));
        double width = bitmap.getWidth();
        double height = bitmap.getHeight();
        int i10 = (int) ((width * abs) + (height * abs2));
        int i11 = (int) ((width * abs2) + (height * abs));
        this.D.K(i10);
        this.D.J(i11);
        super.x(i10);
        super.v(i11);
    }

    public Bitmap F(Bitmap bitmap, int i10) {
        int i11;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (Math.max(width, height) - i10 > 400) {
            float f10 = width / height;
            float f11 = i10;
            if (f11 / f11 > f10) {
                i11 = i10;
                i10 = (int) (f11 * f10);
            } else {
                i11 = (int) (f11 / f10);
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
            bitmap.recycle();
            return createScaledBitmap;
        }
        return bitmap;
    }

    public x6.a H(ExportModeEnum exportModeEnum) {
        long currentTimeMillis = System.currentTimeMillis();
        Bitmap G = G(exportModeEnum);
        w4.v("SrcImgLoadProcess: Generating Export Bitmap:Width: " + G.getWidth() + " Height: " + G.getHeight());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Decode bitmap time:");
        sb2.append(System.currentTimeMillis() - currentTimeMillis);
        r2.o("gulshan", sb2.toString());
        long currentTimeMillis2 = System.currentTimeMillis();
        Bitmap a10 = f.a(G, this.E, true);
        r2.o("gulshan", "ApplyBitmap Filter time:" + (System.currentTimeMillis() - currentTimeMillis2));
        long currentTimeMillis3 = System.currentTimeMillis();
        this.f51831t.A(a10);
        r2.o("gulshan", "Load bitmap to texture time:" + (System.currentTimeMillis() - currentTimeMillis3));
        G.recycle();
        a10.recycle();
        this.f51832u.A(this.f51831t.n(), this.f51831t.l());
        E(this.f51832u, this.f51831t);
        this.f51831t.d();
        SoftReference<Bitmap> softReference = this.A;
        if (softReference != null && softReference.get() != null) {
            this.A.get().recycle();
        }
        return this.f51832u;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.ref.SoftReference<android.graphics.Bitmap> I(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l r5, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n r6) {
        /*
            r4 = this;
            android.graphics.Rect r6 = r6.A()
            int r0 = r6.width()
            int r6 = r6.height()
            int r6 = java.lang.Math.max(r0, r6)
            boolean r0 = r5.F()
            r1 = -65536(0xffffffffffff0000, float:NaN)
            r2 = 500(0x1f4, float:7.0E-43)
            if (r0 != 0) goto L43
            java.lang.String r0 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l.m()
            if (r0 == 0) goto L3e
            int r5 = r5.j()
            r4.f51835x = r5
            r5 = 0
            r3 = 1
            android.graphics.Bitmap r5 = com.cv.lufick.common.helper.q1.c(r0, r6, r5, r3)     // Catch: java.lang.Throwable -> L38
            if (r5 == 0) goto L32
            android.graphics.Bitmap r5 = r4.F(r5, r6)     // Catch: java.lang.Throwable -> L36
        L32:
            i7.e.g()     // Catch: java.lang.Throwable -> L36
            goto L4b
        L36:
            r6 = move-exception
            goto L3a
        L38:
            r6 = move-exception
            r5 = 0
        L3a:
            o6.a.h(r6)
            goto L4b
        L3e:
            android.graphics.Bitmap r5 = r5.z()
            goto L4b
        L43:
            com.mikepenz.community_material_typeface_library.CommunityMaterial$Icon2 r5 = com.mikepenz.community_material_typeface_library.CommunityMaterial.Icon2.cmd_image_broken_variant
            r6 = 200(0xc8, float:2.8E-43)
            android.graphics.Bitmap r5 = z7.d.H1(r5, r2, r6, r1)
        L4b:
            if (r5 != 0) goto L55
            com.mikepenz.community_material_typeface_library.CommunityMaterial$Icon2 r5 = com.mikepenz.community_material_typeface_library.CommunityMaterial.Icon2.cmd_image_broken_variant
            r6 = 100
            android.graphics.Bitmap r5 = z7.d.H1(r5, r2, r6, r1)
        L55:
            java.lang.ref.SoftReference r6 = new java.lang.ref.SoftReference
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: r7.c.I(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n):java.lang.ref.SoftReference");
    }

    protected void L(l lVar, n nVar, boolean z10) {
        this.f51836y = false;
        i.e().b(J, new a(lVar, nVar));
    }

    @Override // s7.a, d7.b
    public void c() {
        super.c();
        y6.c cVar = this.f51831t;
        if (cVar != null) {
            cVar.d();
        }
        SoftReference<Bitmap> softReference = this.A;
        if (softReference != null && softReference.get() != null) {
            this.A.get().recycle();
            this.A = null;
        }
        y6.b bVar = this.f51832u;
        if (bVar != null) {
            bVar.d();
            this.f51832u = null;
        }
    }

    @Override // s7.a
    public void g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        this.C = (n) bVar.g(n.class);
        this.D = (l) bVar.e(l.class);
        this.E = (DocColorState) bVar.e(DocColorState.class);
    }

    @Override // s7.a
    protected void j() {
        y6.b c10 = l().c(this.f51832u, this.f52286e, this.f52287f);
        this.f51832u = c10;
        c10.H(true, false);
        this.f51832u.I();
        y6.c cVar = new y6.c();
        this.f51831t = cVar;
        cVar.t(9729, 33071);
        this.f51833v = new c7.d(c7.d.f7958o, false);
        this.f51834w = new GDLShapeScript();
    }

    @to.l(sticky = true)
    public void onMassageEvent(e0 e0Var) {
        L((l) this.C.getStateModel(l.class), (n) this.C.getStateModel(n.class), false);
    }

    @Override // s7.a
    public x6.a p(x6.a aVar) {
        if (this.f52295n) {
            return aVar;
        }
        boolean E = this.f51832u.E();
        if (this.f51832u.A(this.f52286e, this.f52287f) || E || this.I) {
            this.f51832u.H(true, false);
            this.f51832u.I();
            this.I = false;
        }
        if (K()) {
            this.f51837z = false;
            this.G = this.E.getCurrentMode();
            this.H = this.E.getIntensity() + this.E.getIntensity2() + this.E.getIntensity3();
        }
        if (!this.f51837z && this.f51836y) {
            SoftReference<Bitmap> softReference = this.A;
            if (softReference == null || softReference.get() == null || this.A.get().isRecycled()) {
                this.A = I(this.D, this.C);
            }
            if (l.A()) {
                l.N(this.A.get(), this.f51835x);
            }
            this.f51831t.A(f.a(this.A.get(), this.E, false));
            E(this.f51832u, this.f51831t);
            this.f51837z = true;
            h();
        }
        if (o() && this.B != null) {
            r();
        }
        if (this.f52296o) {
            return J();
        }
        return this.f51832u;
    }

    @to.l
    public void onMassageEvent(g gVar) {
        L((l) this.C.getStateModel(l.class), (n) this.C.getStateModel(n.class), gVar.f53438a);
    }

    @to.l
    public void onMassageEvent(u6.e eVar) {
        this.I = true;
        h();
    }
}
