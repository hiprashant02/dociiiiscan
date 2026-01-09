package com.cv.lufick.editor.activity;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.CameraCropOptionItems;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.k;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.i;
import com.cv.lufick.common.model.EDITING_MODE;
import com.cv.lufick.common.model.o;
import com.cv.lufick.common.model.p;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.DocColorState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import g5.h5;
import i7.g;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import m2.e;
import m7.f;
import t6.d;
import t6.h;
import t6.j;
import t6.m;
import v6.c;
/* compiled from: MultiDocsHelper.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: e */
    public static EDITING_MODE f14048e = EDITING_MODE.DEFAULT_PHOTO_EDITING;

    /* renamed from: a */
    private PESEditActivity f14049a;

    /* renamed from: b */
    public o f14050b;

    /* renamed from: c */
    private int f14051c = 0;

    /* renamed from: d */
    private View f14052d;

    public a(PESEditActivity pESEditActivity) {
        this.f14049a = pESEditActivity;
        F();
    }

    public /* synthetic */ Object A(e eVar) {
        I(f.class);
        return null;
    }

    public /* synthetic */ boolean B(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        H(i10);
        return true;
    }

    public /* synthetic */ void C(int i10, DialogInterface dialogInterface) {
        H(i10);
    }

    private void F() {
        Object parcelableExtra;
        if (Build.VERSION.SDK_INT >= 33) {
            parcelableExtra = this.f14049a.getIntent().getParcelableExtra("SOURCE_IMAGE_SETTINGS", o.class);
            this.f14050b = (o) parcelableExtra;
        } else {
            this.f14050b = (o) this.f14049a.getIntent().getParcelableExtra("SOURCE_IMAGE_SETTINGS");
        }
        if (q()) {
            this.f14049a.finish();
            return;
        }
        f14048e = this.f14050b.f13913e;
        w4.v("MultiDocsHelper: Editing Mode:" + f14048e + "| size:" + this.f14050b.a().size());
        o oVar = this.f14050b;
        EDITING_MODE editing_mode = oVar.f13913e;
        boolean z10 = false;
        if (editing_mode == EDITING_MODE.PASSPORT_PHOTO_EDITING) {
            if (o()) {
                M();
                O();
                return;
            }
            com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e eVar = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e) this.f14049a.w().e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class);
            if (this.f14050b.getWidth() != -1 && this.f14050b.getHeight() != -1) {
                g gVar = new g(121321, this.f14050b.getWidth(), this.f14050b.getHeight());
                g gVar2 = new g(121322, this.f14050b.getHeight(), this.f14050b.getWidth());
                ArrayList<g> e10 = ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.f) this.f14049a.w().e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.f.class)).e();
                e10.add(gVar);
                e10.add(gVar2);
                eVar.G(gVar);
            } else {
                eVar.G(new g());
            }
            J();
            D(false).g(new t6.e(this), e.f48664k);
        } else if (editing_mode == EDITING_MODE.DOCUMENT_PHOTO_EDITING) {
            CameraCropOptionItems cameraCropOptionItems = oVar.f13921m;
            CameraCropOptionItems cameraCropOptionItems2 = CameraCropOptionItems.DO_NOT;
            if (cameraCropOptionItems == cameraCropOptionItems2) {
                oVar.f13920l = ColorOptionEnum.ORIGINAL;
            }
            if (oVar.f13920l != null) {
                DocColorState docColorState = (DocColorState) this.f14049a.w().g(DocColorState.class);
                docColorState.setFilter(this.f14050b.f13920l);
                docColorState.saveInitState();
            }
            CameraCropOptionItems cameraCropOptionItems3 = this.f14050b.f13921m;
            if (cameraCropOptionItems3 != cameraCropOptionItems2 && cameraCropOptionItems3 != CameraCropOptionItems.BACKGROUND_FILTER_ONLY) {
                z10 = true;
            }
            D(z10);
        } else if (oVar.a().size() > 1) {
            c.f53884a = true;
            P();
            D(false).g(new t6.f(this), e.f48664k);
        } else {
            c.f53884a = false;
            if (this.f14050b.f13917i) {
                M().g(new t6.g(this), e.f48664k);
            } else if (o()) {
                M();
                O();
            } else {
                P();
                D(false).g(new h(this), e.f48664k);
            }
        }
    }

    private void J() {
        DocColorState docColorState = (DocColorState) this.f14049a.w().g(DocColorState.class);
        docColorState.setCurrentMode(ColorOptionEnum.ORIGINAL);
        docColorState.saveInitState();
        docColorState.callPreviewDirty();
    }

    private void N() {
        if (this.f14050b.f13913e == EDITING_MODE.PASSPORT_PHOTO_EDITING) {
            com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e eVar = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e) this.f14049a.w().e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class);
            eVar.G(new g(this.f14050b.getWidth() + this.f14050b.getHeight(), this.f14050b.getWidth(), this.f14050b.getHeight()));
            eVar.saveInitState();
            eVar.callPreviewDirty();
        }
    }

    private void P() {
        try {
            if (this.f14052d == null) {
                this.f14052d = this.f14049a.findViewById(R.id.extra_tool_loading);
            }
            View view = this.f14052d;
            if (view != null) {
                view.setVisibility(0);
            }
        } catch (Exception unused) {
        }
    }

    private String l(String str, p pVar) {
        Map<Integer, PointF> c10;
        int width;
        int height;
        try {
            w4.v("MultiDocsHelper: AutoCropImage-src:" + str);
            Bitmap d10 = k.d(str, i.b());
            if (!TextUtils.isEmpty(pVar.l())) {
                c10 = h5.a(pVar.l());
                width = d10.getWidth();
                height = d10.getHeight();
            } else {
                c10 = z7.a.c(d10);
                width = d10.getWidth();
                height = d10.getHeight();
            }
            Bitmap g10 = z7.a.g(d10, c10, width, height);
            if (pVar.m() > 0.0f) {
                g10 = k.g(g10, pVar.m());
            }
            e0.T(d10);
            String e10 = k.e(new File(str).getName() + "_crop", g10, 80);
            e0.T(g10);
            w4.v("MultiDocsHelper: AutoCropImage-Dest:" + e10);
            return e10;
        } catch (Throwable th2) {
            o6.a.h(th2);
            return str;
        }
    }

    public /* synthetic */ Object s(MaterialDialog materialDialog, e eVar) {
        w4.k(materialDialog);
        if (!eVar.m() && eVar.j() != null) {
            this.f14049a.s().m(new u6.e());
            p pVar = this.f14050b.a().get(this.f14051c);
            l lVar = (l) this.f14049a.w().g(l.class);
            lVar.M((String) eVar.j());
            w4.v("MultiDocsHelper: Loading src img:" + e0.h((String) eVar.j()));
            lVar.f14703n = pVar.z();
            lVar.f14704o = pVar.B();
            lVar.f14705p = pVar;
            lVar.f14706q = (String) eVar.j();
            this.f14049a.s().p(new u6.o());
            this.f14049a.s().p(new u6.p());
            return null;
        }
        String h10 = o6.a.h(eVar.i());
        PESEditActivity pESEditActivity = this.f14049a;
        Toast.makeText(pESEditActivity, q3.e(R.string.unable_to_process_request) + "\n" + h10, 1).show();
        return null;
    }

    public static /* synthetic */ Object t() {
        return null;
    }

    public /* synthetic */ String u(String str, boolean z10, p pVar) {
        if (new File(str).exists()) {
            if (z10) {
                return l(str, pVar);
            }
            return str;
        }
        throw new DSException(q3.e(R.string.file_not_found) + "\n" + str, true);
    }

    public /* synthetic */ Object v(e eVar) {
        I(m7.e.class);
        return null;
    }

    public /* synthetic */ Object w(e eVar) {
        I(f.class);
        return null;
    }

    public /* synthetic */ Object x(e eVar) {
        I(f.class);
        return null;
    }

    public /* synthetic */ Object y(e eVar) {
        I(f.class);
        return null;
    }

    public /* synthetic */ Object z(e eVar) {
        I(m7.e.class);
        return null;
    }

    e<Object> D(boolean z10) {
        p pVar = this.f14050b.a().get(this.f14051c);
        return E(pVar.N().getPath(), z10, pVar);
    }

    public e<Object> E(String str, boolean z10, p pVar) {
        MaterialDialog materialDialog;
        if (!w4.S0(this.f14050b.a(), this.f14051c)) {
            return e.d(new m());
        }
        if (z10) {
            materialDialog = w4.B1(this.f14049a);
        } else {
            materialDialog = null;
        }
        return e.d(new t6.c(this, str, z10, pVar)).g(new d(this, materialDialog), e.f48664k);
    }

    public void G() {
        w4.v("MultiDocsHelper: loadNext");
        this.f14051c++;
        if (this.f14050b.f13913e == EDITING_MODE.PASSPORT_PHOTO_EDITING) {
            D(false).g(new t6.i(this), e.f48664k);
        } else {
            P();
            D(false).g(new j(this), e.f48664k);
        }
        K();
    }

    void H(int i10) {
        if (i10 == 0) {
            M();
        } else if (i10 == 1) {
            L();
        } else {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), q3.e(R.string.choose_option), 0).show();
        }
    }

    public void I(Class<? extends n7.a> cls) {
        try {
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k) this.f14049a.w().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k.class)).A(cls);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void K() {
        DocColorState docColorState = (DocColorState) this.f14049a.w().g(DocColorState.class);
        float intensity = docColorState.getIntensity();
        float intensity2 = docColorState.getIntensity2();
        float intensity3 = docColorState.getIntensity3();
        float f10 = docColorState.glslIntensity1;
        float f11 = docColorState.glslIntensity2;
        float f12 = docColorState.glslIntensity3;
        ColorOptionEnum currentMode = docColorState.getCurrentMode();
        ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j) this.f14049a.w().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j.class)).z();
        N();
        docColorState.setIntensity(intensity);
        docColorState.setIntensity2(intensity2);
        docColorState.setIntensity3(intensity3);
        docColorState.glslIntensity1 = f10;
        docColorState.glslIntensity2 = f11;
        docColorState.glslIntensity3 = f12;
        docColorState.setCurrentMode(currentMode);
        docColorState.saveInitState();
        docColorState.callPreviewDirty();
    }

    public void L() {
        p pVar = this.f14050b.a().get(this.f14051c);
        File Q = pVar.Q();
        if (!Q.exists()) {
            return;
        }
        E(Q.getPath(), false, pVar);
        ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j) this.f14049a.w().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j.class)).z();
        J();
    }

    public e<Object> M() {
        p pVar = this.f14050b.a().get(this.f14051c);
        e<Object> E = E(pVar.N().getPath(), false, pVar);
        ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j) this.f14049a.w().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j.class)).z();
        DocColorState docColorState = (DocColorState) this.f14049a.w().g(DocColorState.class);
        docColorState.setCurrentMode(ColorOptionEnum.ORIGINAL);
        docColorState.saveInitState();
        docColorState.callPreviewDirty();
        return E;
    }

    public void O() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(q3.e(R.string.original_document));
        if (o()) {
            arrayList.add(q3.e(R.string.edited_doc));
        }
        EDITING_MODE editing_mode = EDITING_MODE.DEFAULT_PHOTO_EDITING;
        int size = arrayList.size() - 1;
        new MaterialDialog.e(this.f14049a).S(R.string.do_you_want_to_edit).y(arrayList).g(true).C(size, new t6.k(this)).e(new t6.l(this, size)).P();
    }

    public p m() {
        return this.f14050b.a().get(this.f14051c);
    }

    public int n() {
        return this.f14051c;
    }

    public boolean o() {
        p pVar = this.f14050b.a().get(this.f14051c);
        if (pVar.O().exists() && pVar.M().exists()) {
            return true;
        }
        return false;
    }

    public boolean p() {
        o oVar = this.f14050b;
        if (oVar == null) {
            return false;
        }
        return w4.S0(oVar.a(), this.f14051c + 1);
    }

    public boolean q() {
        o oVar = this.f14050b;
        if (oVar != null && oVar.a() != null && this.f14050b.a().size() != 0 && this.f14050b.a().get(0) != null) {
            return false;
        }
        return true;
    }

    public void r() {
        try {
            if (this.f14052d == null) {
                this.f14052d = this.f14049a.findViewById(R.id.extra_tool_loading);
            }
            View view = this.f14052d;
            if (view != null) {
                view.setVisibility(8);
            }
        } catch (Exception unused) {
        }
    }
}
