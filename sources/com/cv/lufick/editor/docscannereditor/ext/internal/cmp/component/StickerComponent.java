package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component;

import android.view.View;
import android.view.ViewGroup;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.StickerOpenMode;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.StickerModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.inter.StickerConfigInterface;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.j0;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.TextDrawModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ImageBlendModesEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import dh.c;
import m7.o;
import m7.p;
import n7.a;
import org.opencv.android.LoaderCallbackInterface;
import t7.f;
import t7.i;
import t7.j;
/* loaded from: classes2.dex */
public class StickerComponent extends a {

    /* renamed from: i  reason: collision with root package name */
    int f14130i;

    /* renamed from: j  reason: collision with root package name */
    m f14131j;

    /* renamed from: k  reason: collision with root package name */
    protected m.e f14132k;

    /* loaded from: classes2.dex */
    public enum COLOR_TYPE {
        INK,
        TINT
    }

    public StickerComponent(int i10, c cVar) {
        super(i10, cVar, j0.class);
        this.f14130i = 0;
        this.f14132k = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n7.a
    public void M() {
        if (getClass() != StickerComponent.class) {
            super.M();
        }
    }

    public void N(StickerModel stickerModel) {
        g0().z(new o(stickerModel, StickerOpenMode.ADD_STICKER));
    }

    public void O(TextDrawModel textDrawModel) {
        g0().z(new p(textDrawModel));
    }

    public void P(StickerModel stickerModel) {
        f fVar = new f(stickerModel);
        fVar.setEventBus(B().c());
        f0().h(fVar);
        f0().B(fVar);
        F();
    }

    public void Q(TextDrawModel textDrawModel) {
        j jVar = new j(textDrawModel);
        jVar.setEventBus(B().c());
        f0().h(jVar);
        f0().B(jVar);
        F();
    }

    public void R() {
        i d02 = d0();
        if (d02 != null) {
            f0().i(d02);
            F();
        }
    }

    public void S() {
        i d02 = d0();
        if (d02 != null) {
            f0().A(d02);
            G();
        }
    }

    public void U(boolean z10) {
        i d02 = d0();
        if (d02 != null) {
            if (z10) {
                d02.t();
            } else {
                d02.v();
            }
        }
        F();
    }

    public ImageBlendModesEnum W() {
        f b02 = b0();
        if (b02 != null) {
            return b02.h();
        }
        return ImageBlendModesEnum.NONE;
    }

    public int X() {
        return this.f14130i;
    }

    public int Y() {
        f b02 = b0();
        if (b02 != null) {
            return b02.i();
        }
        return -1;
    }

    public StickerModel Z() {
        i d02 = d0();
        if (d02 != null) {
            StickerConfigInterface u02 = d02.u0();
            if (u02 instanceof StickerModel) {
                return (StickerModel) u02;
            }
            return null;
        }
        return null;
    }

    public f b0() {
        m.e z10 = f0().z();
        if (z10 instanceof f) {
            return (f) z10;
        }
        return null;
    }

    public i d0() {
        m.e z10 = f0().z();
        if (z10 instanceof i) {
            return (i) z10;
        }
        return null;
    }

    public float e0() {
        f b02 = b0();
        if (b02 != null) {
            return b02.j();
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public m f0() {
        if (this.f14131j == null) {
            b B = B();
            if (B == null) {
                return null;
            }
            this.f14131j = (m) B.g(m.class);
        }
        return this.f14131j;
    }

    protected k g0() {
        return (k) B().g(k.class);
    }

    public int h0() {
        f b02 = b0();
        if (b02 != null) {
            return b02.l();
        }
        return LoaderCallbackInterface.INIT_FAILED;
    }

    public float j0() {
        f b02 = b0();
        if (b02 != null) {
            return b02.m();
        }
        return Float.POSITIVE_INFINITY;
    }

    public StickerModel k0() {
        f b02 = b0();
        if (b02 != null && b02.u0() != null && (b02.u0() instanceof StickerModel)) {
            return (StickerModel) b02.u0();
        }
        return null;
    }

    public StickerOpenMode l0() {
        f b02 = b0();
        if (b02 != null) {
            return b02.f52911z;
        }
        return null;
    }

    @Override // n7.a
    public View m(ViewGroup viewGroup, b bVar) {
        View m10 = super.m(viewGroup, bVar);
        this.f14132k = f0().z();
        bVar.j(this);
        return m10;
    }

    public void m0() {
        ((k) g0().getStateModel(k.class)).z(new StickerComponent(R.string.shapes, k2.i(CommunityMaterial.Icon3.cmd_sticker_emoji)));
    }

    @Override // n7.a
    public void n(boolean z10) {
        b B = B();
        if (B != null) {
            B.l(this);
        }
        super.n(z10);
        m f02 = f0();
        if (f02 != null && m7.m.class.equals(g0().e().getClass())) {
            f02.B(null);
        }
    }

    public void n0(ImageBlendModesEnum imageBlendModesEnum) {
        f b02 = b0();
        if (b02 != null) {
            b02.B(imageBlendModesEnum);
        }
    }

    public int o0() {
        i d02 = d0();
        if (d02 != null) {
            return d02.o0();
        }
        return -1;
    }

    @Override // n7.a
    protected int p() {
        return 1;
    }

    public void p0(float f10) {
        f b02 = b0();
        if (b02 != null) {
            b02.C(f10);
        }
    }

    public void r0(int i10) {
        f b02 = b0();
        if (b02 != null) {
            b02.D(i10);
        }
    }

    public void t0(float f10) {
        f b02 = b0();
        if (b02 != null) {
            b02.E(f10);
        }
    }

    public void v0(int i10) {
        f b02 = b0();
        if (b02 != null) {
            b02.F(i10);
        }
    }

    public void w0(float f10) {
        f b02 = b0();
        if (b02 != null) {
            b02.H(f10);
        }
    }

    public void x0(StickerOpenMode stickerOpenMode) {
        f b02 = b0();
        if (b02 != null) {
            b02.f52911z = stickerOpenMode;
        }
    }

    public void y0() {
        i d02 = d0();
        if (d02 != null) {
            d02.T(-((e) B().e(e.class)).B());
        }
        F();
    }

    @Override // n7.a
    protected Class<? extends d>[] z() {
        return new Class[]{m.class};
    }

    public StickerComponent(int i10, c cVar, Class<? extends n7.b> cls) {
        super(i10, cVar, cls);
        this.f14130i = 0;
        this.f14132k = null;
    }
}
