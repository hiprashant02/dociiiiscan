package g5;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.activity.NewBatchEditorActivity;
import com.cv.docscanner.model.BEditorCropData;
import com.cv.docscanner.model.CropFilterComputerModel;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.DocColorState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
/* compiled from: NewBatchEditHelper.java */
/* loaded from: classes2.dex */
public class p7 {

    /* renamed from: a */
    NewBatchEditorActivity f43308a;

    /* renamed from: b */
    public boolean f43309b = false;

    /* compiled from: NewBatchEditHelper.java */
    /* loaded from: classes2.dex */
    public class a extends com.google.gson.reflect.a<ArrayList<g2>> {
        a() {
            p7.this = r1;
        }
    }

    public p7(NewBatchEditorActivity newBatchEditorActivity) {
        this.f43308a = newBatchEditorActivity;
    }

    private void A(int i10, boolean z10) {
        this.f43308a.runOnUiThread(new o7(this, i10, z10));
    }

    private void C(long j10) {
        if (this.f43308a.f11269o.size() == 1) {
            this.f43308a.f11269o.clear();
            return;
        }
        for (int i10 = 0; i10 < this.f43308a.f11269o.size(); i10++) {
            if (this.f43308a.f11269o.get(i10).f43344c.B() == j10) {
                this.f43308a.f11269o.remove(i10);
                return;
            }
        }
    }

    public static File G(Bitmap bitmap, String str) {
        FileOutputStream fileOutputStream;
        File file = new File(str);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            com.cv.lufick.common.helper.i0.d(bitmap, com.facebook.spectrum.a.c(fileOutputStream));
            fileOutputStream.flush();
            com.cv.lufick.common.helper.w4.q(fileOutputStream);
        } catch (Exception e11) {
            e = e11;
            fileOutputStream2 = fileOutputStream;
            o6.a.h(e);
            com.cv.lufick.common.helper.w4.q(fileOutputStream2);
            return file;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            com.cv.lufick.common.helper.w4.q(fileOutputStream2);
            throw th;
        }
        return file;
    }

    public static Bitmap h(Bitmap bitmap, ColorOptionEnum colorOptionEnum, float f10, float f11) {
        DocColorState docColorState = new DocColorState();
        docColorState.setCurrentMode(colorOptionEnum);
        docColorState.setIntensity(f10);
        docColorState.setIntensity2(f11);
        docColorState.setIntensity3(colorOptionEnum.getDefaultIntensity3());
        docColorState.glslIntensity1 = colorOptionEnum.getGlslIntensity1();
        docColorState.glslIntensity2 = colorOptionEnum.getGlslIntensity2();
        docColorState.glslIntensity3 = colorOptionEnum.getGlslIntensity3();
        return z7.f.a(bitmap, docColorState, true);
    }

    private boolean i(Map<Integer, PointF> map, Map<Integer, PointF> map2) {
        if (map != null && map2 != null) {
            return map.equals(map2);
        }
        return false;
    }

    private void k(boolean z10) {
        this.f43309b = z10;
    }

    public static Object l(String str, Type type) {
        return new Gson().p(str, type);
    }

    private void p(q7 q7Var, CropFilterComputerModel cropFilterComputerModel, int i10) {
        Bitmap bitmap;
        Map<Integer, PointF> map;
        String path = q7Var.f43344c.N().getPath();
        if (cropFilterComputerModel.detectEdge) {
            bitmap = com.cv.lufick.common.helper.k.d(path, com.cv.lufick.common.misc.i.b());
            cropFilterComputerModel.detectionPoints = z7.a.c(bitmap);
        } else {
            bitmap = null;
        }
        if (cropFilterComputerModel.applyCropping && (map = cropFilterComputerModel.detectionPoints) != null && map.size() == 4) {
            if (bitmap == null) {
                bitmap = com.cv.lufick.common.helper.k.d(path, com.cv.lufick.common.misc.i.b());
            }
            Bitmap g10 = z7.a.g(bitmap, cropFilterComputerModel.detectionPoints, bitmap.getWidth(), bitmap.getHeight());
            com.cv.lufick.common.helper.w4.w1(g10, q7Var.h(), false);
            if (g10 != bitmap) {
                com.cv.lufick.common.helper.e0.T(bitmap);
            }
            bitmap = g10;
        }
        if (bitmap == null && new File(q7Var.f43342a).exists()) {
            bitmap = com.cv.lufick.common.helper.k.d(q7Var.f43342a, com.cv.lufick.common.misc.i.b());
        } else if (bitmap == null) {
            bitmap = com.cv.lufick.common.helper.k.d(path, com.cv.lufick.common.misc.i.b());
        }
        int i11 = cropFilterComputerModel.rotation;
        if (i11 > 0) {
            Bitmap g11 = com.cv.lufick.common.helper.k.g(bitmap, i11);
            if (g11 != bitmap) {
                com.cv.lufick.common.helper.e0.T(bitmap);
            }
            bitmap = g11;
        }
        Bitmap h10 = h(bitmap, q7Var.f43346e, q7Var.c(), q7Var.g());
        if (h10 != bitmap) {
            com.cv.lufick.common.helper.e0.T(bitmap);
        }
        G(h10, q7Var.j());
        com.cv.lufick.common.helper.e0.T(h10);
        Map<Integer, PointF> map2 = cropFilterComputerModel.detectionPoints;
        if (map2 != null && map2.size() == 4) {
            q7Var.f43355n.setPreviewPoints(cropFilterComputerModel.detectionPoints);
            q7Var.f43356o.setPreviewPoints(cropFilterComputerModel.detectionPoints);
        }
        q7Var.f43355n.setPreviewRotation(cropFilterComputerModel.rotation);
        q7Var.f43356o.setPreviewRotation(cropFilterComputerModel.rotation);
        q7Var.f43348g = false;
        z(i10);
    }

    public /* synthetic */ void q(int i10, boolean z10) {
        this.f43308a.f11268n.d(i10, z10);
    }

    public /* synthetic */ Object r() {
        try {
            Iterator<q7> it2 = this.f43308a.f11269o.iterator();
            while (it2.hasNext()) {
                q7 next = it2.next();
                if (this.f43308a.f11277w) {
                    com.cv.lufick.common.model.p pVar = next.f43344c;
                    String l10 = next.l();
                    if (!TextUtils.equals(l10, pVar.O().getPath())) {
                        com.cv.lufick.common.helper.w4.u(new File(l10), pVar.O());
                        if (pVar.O().exists()) {
                            String c10 = h5.c(next.f43355n.map);
                            if (!TextUtils.isEmpty(c10)) {
                                pVar.d0(c10);
                            }
                            ColorOptionEnum colorOptionEnum = next.f43346e;
                            if (colorOptionEnum != null) {
                                pVar.f0(colorOptionEnum.name());
                            }
                            pVar.e0(next.f43355n.rotation);
                            CVDatabaseHandler.c2().l3(pVar);
                        }
                    }
                } else {
                    return null;
                }
            }
            return null;
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            return th2;
        }
    }

    public /* synthetic */ Object s(m2.e eVar) {
        if (this.f43308a.f11277w) {
            k(false);
            this.f43308a.f0();
            if (!eVar.m()) {
                B();
                this.f43308a.finish();
                return null;
            }
            Toast.makeText(this.f43308a, o6.a.h(eVar.i()), 1).show();
            return null;
        }
        return null;
    }

    public /* synthetic */ Throwable t(ArrayList arrayList) {
        for (int i10 = 0; i10 < arrayList.size() && this.f43308a.f11277w; i10++) {
            try {
                q7 q7Var = (q7) arrayList.get(i10);
                Map<Integer, PointF> map = q7Var.f43356o.map;
                if (map == null) {
                    CropFilterComputerModel cropFilterComputerModel = new CropFilterComputerModel();
                    NewBatchEditorActivity newBatchEditorActivity = this.f43308a;
                    if (newBatchEditorActivity.f11273s) {
                        newBatchEditorActivity.C0(true, i10 + 1, arrayList.size());
                        cropFilterComputerModel.detectEdge = true;
                        cropFilterComputerModel.applyCropping = true;
                        q7Var.f43348g = true;
                        z(q7Var.f43352k);
                        p(q7Var, cropFilterComputerModel, q7Var.f43352k);
                    } else if (q7Var.f43355n.rotation != q7Var.f43356o.rotation) {
                        newBatchEditorActivity.C0(true, i10 + 1, arrayList.size());
                        cropFilterComputerModel.detectEdge = false;
                        cropFilterComputerModel.applyCropping = false;
                        cropFilterComputerModel.rotation = q7Var.f43356o.rotation;
                        q7Var.f43348g = true;
                        z(q7Var.f43352k);
                        p(q7Var, cropFilterComputerModel, q7Var.f43352k);
                    }
                } else if (!i(q7Var.f43355n.map, map) || q7Var.f43355n.rotation != q7Var.f43356o.rotation) {
                    this.f43308a.C0(true, i10 + 1, arrayList.size());
                    CropFilterComputerModel cropFilterComputerModel2 = new CropFilterComputerModel();
                    cropFilterComputerModel2.detectEdge = false;
                    cropFilterComputerModel2.applyCropping = true;
                    BEditorCropData bEditorCropData = q7Var.f43356o;
                    cropFilterComputerModel2.detectionPoints = bEditorCropData.map;
                    cropFilterComputerModel2.rotation = bEditorCropData.rotation;
                    q7Var.f43348g = true;
                    z(q7Var.f43352k);
                    p(q7Var, cropFilterComputerModel2, q7Var.f43352k);
                }
            } catch (Exception e10) {
                throw e10;
            } catch (Throwable th2) {
                return th2;
            }
        }
        return null;
    }

    public /* synthetic */ Object u(m2.e eVar) {
        if (this.f43308a.f11277w) {
            k(false);
            this.f43308a.f0();
            if (eVar.m()) {
                Toast.makeText(this.f43308a, o6.a.h(eVar.i()), 1).show();
                return null;
            }
            return null;
        }
        return null;
    }

    public /* synthetic */ Throwable v(boolean z10) {
        try {
            ArrayList arrayList = new ArrayList();
            NewBatchEditorActivity newBatchEditorActivity = this.f43308a;
            q7 q7Var = newBatchEditorActivity.f11269o.get(newBatchEditorActivity.f11256b.getCurrentItem());
            if (z10) {
                for (int i10 = 0; i10 < this.f43308a.f11269o.size(); i10++) {
                    q7 q7Var2 = this.f43308a.f11269o.get(i10);
                    if (q7Var2.n(q7Var)) {
                        if (!this.f43308a.f11277w) {
                            break;
                        }
                        q7Var2.s(q7Var.f43346e);
                        q7Var2.q(q7Var.c());
                        q7Var2.t(q7Var.g());
                        arrayList.add(q7Var2);
                    }
                }
            } else {
                arrayList.add(q7Var);
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            int i11 = 0;
            while (i11 < arrayList.size()) {
                NewBatchEditorActivity newBatchEditorActivity2 = this.f43308a;
                if (!newBatchEditorActivity2.f11277w) {
                    break;
                }
                int i12 = i11 + 1;
                newBatchEditorActivity2.C0(true, i12, arrayList.size());
                q7 q7Var3 = (q7) arrayList.get(i11);
                q7Var3.f43348g = true;
                A(q7Var3.f43352k, false);
                CropFilterComputerModel cropFilterComputerModel = new CropFilterComputerModel();
                cropFilterComputerModel.detectEdge = false;
                if (new File(q7Var3.h()).exists()) {
                    cropFilterComputerModel.applyCropping = false;
                } else {
                    Map<Integer, PointF> map = q7Var3.f43355n.map;
                    if (map != null) {
                        cropFilterComputerModel.applyCropping = true;
                        cropFilterComputerModel.detectionPoints = map;
                    } else {
                        cropFilterComputerModel.applyCropping = false;
                    }
                }
                cropFilterComputerModel.rotation = q7Var3.f43355n.rotation;
                p(q7Var3, cropFilterComputerModel, q7Var3.f43352k);
                i11 = i12;
            }
            return null;
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            return th2;
        }
    }

    public /* synthetic */ Object w(f8 f8Var, m2.e eVar) {
        if (this.f43308a.f11277w) {
            k(false);
            this.f43308a.f0();
            if (f8Var != null) {
                f8Var.a();
            }
            if (eVar.m()) {
                Toast.makeText(this.f43308a, o6.a.h(eVar.i()), 1).show();
                return null;
            }
            return null;
        }
        return null;
    }

    private void z(int i10) {
        A(i10, true);
    }

    public void B() {
        com.cv.lufick.common.helper.a1.c(o(), this.f43308a);
        to.c.d().p(new com.cv.lufick.common.misc.y0());
        to.c.d().p(new com.cv.lufick.common.misc.r0());
    }

    public void D() {
        k(true);
        this.f43308a.A0();
        m2.e.d(new i7(this)).g(new j7(this), m2.e.f48664k);
    }

    public void E(ArrayList<q7> arrayList) {
        k(true);
        this.f43308a.A0();
        m2.e.d(new m7(this, arrayList)).g(new n7(this), m2.e.f48664k);
    }

    public void F(boolean z10, f8 f8Var) {
        k(true);
        this.f43308a.A0();
        m2.e.d(new k7(this, z10)).g(new l7(this, f8Var), m2.e.f48664k);
    }

    public void j() {
        NewBatchEditorActivity newBatchEditorActivity = this.f43308a;
        q7 q7Var = newBatchEditorActivity.f11269o.get(newBatchEditorActivity.f11256b.getCurrentItem());
        try {
            try {
                this.f43308a.A0();
                if (com.cv.lufick.common.helper.w4.G0().c(AppMainActivity.N)) {
                    CVDatabaseHandler.c2().y2(q7Var.f43344c);
                } else {
                    com.cv.lufick.common.helper.m0.e(q7Var.f43344c);
                }
                C(q7Var.f43344c.B());
                for (int i10 = 0; i10 < this.f43308a.f11269o.size(); i10++) {
                    this.f43308a.f11269o.get(i10).f43352k = i10;
                }
                NewBatchEditorActivity newBatchEditorActivity2 = this.f43308a;
                newBatchEditorActivity2.f11276v = newBatchEditorActivity2.f11256b.getCurrentItem();
                if (this.f43308a.f11256b.getCurrentItem() >= this.f43308a.f11269o.size()) {
                    NewBatchEditorActivity newBatchEditorActivity3 = this.f43308a;
                    newBatchEditorActivity3.f11276v = newBatchEditorActivity3.f11256b.getCurrentItem() - 1;
                }
                this.f43308a.u0();
                this.f43308a.f0();
                B();
                if (!this.f43308a.f11269o.isEmpty()) {
                    return;
                }
            } catch (Exception e10) {
                o6.a.h(e10);
                this.f43308a.f0();
                B();
                if (!this.f43308a.f11269o.isEmpty()) {
                    return;
                }
            }
            this.f43308a.finish();
        } catch (Throwable th2) {
            this.f43308a.f0();
            B();
            if (this.f43308a.f11269o.isEmpty()) {
                this.f43308a.finish();
            }
            throw th2;
        }
    }

    public ArrayList<g2> m() {
        ArrayList<g2> arrayList = new ArrayList<>();
        Iterator<q7> it2 = this.f43308a.f11269o.iterator();
        while (it2.hasNext()) {
            q7 next = it2.next();
            g2 g2Var = new g2();
            g2Var.f43035a = next.f43342a;
            g2Var.f43036b = next.f43343b;
            g2Var.f43045k = next.f43344c;
            g2Var.f43038d = next.f43347f;
            g2Var.f43039e = next.f43348g;
            g2Var.f43041g = next.f43350i;
            g2Var.f43042h = next.f43351j;
            g2Var.f43043i = next.f43353l;
            g2Var.f43044j = next.f43354m;
            g2Var.f43046l = next.f43355n;
            g2Var.f43047m = next.f43356o;
            g2Var.f43037c = next.f43346e.name();
            g2Var.f43040f = next.f43352k;
            arrayList.add(g2Var);
        }
        return arrayList;
    }

    public void n(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                Iterator it2 = ((ArrayList) l(str, new a().getType())).iterator();
                while (it2.hasNext()) {
                    NewBatchEditorActivity newBatchEditorActivity = this.f43308a;
                    newBatchEditorActivity.f11269o.add(q7.b((g2) it2.next(), newBatchEditorActivity.f11273s));
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public ArrayList<com.cv.lufick.common.model.p> o() {
        ArrayList<com.cv.lufick.common.model.p> arrayList = new ArrayList<>();
        Iterator<q7> it2 = this.f43308a.f11269o.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().f43344c);
        }
        return arrayList;
    }

    public void x(Bundle bundle) {
        this.f43308a.f11276v = bundle.getInt("BATCH_CURRENT_VIEWPAGER_POS", 0);
        long j10 = bundle.getLong("BATCH_FOLDER_ID", 0L);
        this.f43308a.f11270p = CVDatabaseHandler.c2().S1(j10);
        this.f43308a.f11274t = bundle.getBoolean("BATCH_CROP_DIALOG_IS_ON", false);
        this.f43308a.f11273s = bundle.getBoolean("BATCH_MODE_AUTO_CROP", false);
        n(bundle.getString("BATCH_MODAL_AL_JSON"));
    }

    public void y(Bundle bundle) {
        try {
            com.cv.lufick.common.model.q qVar = this.f43308a.f11270p;
            if (qVar != null) {
                bundle.putLong("BATCH_FOLDER_ID", qVar.A());
            }
            bundle.putInt("BATCH_CURRENT_VIEWPAGER_POS", this.f43308a.f11256b.getCurrentItem());
            bundle.putBoolean("BATCH_CROP_DIALOG_IS_ON", this.f43308a.f11274t);
            bundle.putBoolean("BATCH_MODE_AUTO_CROP", this.f43308a.f11273s);
            bundle.putString("BATCH_MODAL_AL_JSON", new Gson().x(m()));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
