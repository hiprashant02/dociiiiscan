package g5;

import android.graphics.PointF;
import android.text.TextUtils;
import com.cv.docscanner.model.BEditorCropData;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import java.io.File;
import java.util.Map;
/* compiled from: NewBatchEditModal.java */
/* loaded from: classes2.dex */
public class q7 {

    /* renamed from: a  reason: collision with root package name */
    public String f43342a;

    /* renamed from: b  reason: collision with root package name */
    public String f43343b;

    /* renamed from: c  reason: collision with root package name */
    public com.cv.lufick.common.model.p f43344c;

    /* renamed from: d  reason: collision with root package name */
    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.f0 f43345d;

    /* renamed from: e  reason: collision with root package name */
    public ColorOptionEnum f43346e;

    /* renamed from: h  reason: collision with root package name */
    public boolean f43349h;

    /* renamed from: l  reason: collision with root package name */
    public float f43353l;

    /* renamed from: m  reason: collision with root package name */
    public float f43354m;

    /* renamed from: n  reason: collision with root package name */
    public BEditorCropData f43355n;

    /* renamed from: o  reason: collision with root package name */
    public BEditorCropData f43356o;

    /* renamed from: p  reason: collision with root package name */
    String f43357p;

    /* renamed from: f  reason: collision with root package name */
    public boolean f43347f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f43348g = false;

    /* renamed from: i  reason: collision with root package name */
    public float f43350i = 0.0f;

    /* renamed from: j  reason: collision with root package name */
    public float f43351j = 0.0f;

    /* renamed from: k  reason: collision with root package name */
    public int f43352k = 0;

    public q7(com.cv.lufick.common.model.p pVar, boolean z10) {
        this.f43344c = pVar;
        this.f43349h = z10;
        Map<Integer, PointF> a10 = h5.a(pVar.l());
        Map<Integer, PointF> a11 = h5.a(pVar.l());
        this.f43355n = new BEditorCropData(a10, i());
        this.f43356o = new BEditorCropData(a11, i());
        if (!this.f43349h && TextUtils.isEmpty(pVar.p())) {
            s(ColorOptionEnum.ORIGINAL);
        } else {
            s(d());
        }
    }

    public static q7 b(g2 g2Var, boolean z10) {
        q7 q7Var = new q7(g2Var.f43045k, z10);
        q7Var.f43342a = g2Var.f43035a;
        q7Var.f43343b = g2Var.f43036b;
        q7Var.f43346e = e(g2Var.f43037c);
        q7Var.f43347f = g2Var.f43038d;
        q7Var.f43350i = g2Var.f43041g;
        q7Var.f43351j = g2Var.f43042h;
        q7Var.f43352k = g2Var.f43040f;
        q7Var.f43353l = g2Var.f43043i;
        q7Var.f43354m = g2Var.f43044j;
        q7Var.f43355n = g2Var.f43046l;
        q7Var.f43356o = g2Var.f43047m;
        return q7Var;
    }

    private ColorOptionEnum d() {
        try {
            return ColorOptionEnum.valueOf(this.f43344c.p());
        } catch (Exception unused) {
            return z7.f.b(null);
        }
    }

    private static ColorOptionEnum e(String str) {
        try {
            return ColorOptionEnum.valueOf(str);
        } catch (Exception unused) {
            return ColorOptionEnum.NATIVE_COLOR_FILTER;
        }
    }

    public void a() {
        this.f43356o.setPreviewPoints(this.f43355n.map);
        this.f43356o.setPreviewRotation(this.f43355n.rotation);
    }

    public float c() {
        float f10 = this.f43350i;
        if (f10 == 0.0f) {
            return this.f43353l;
        }
        return f10;
    }

    public String f() {
        File file = new File(h());
        if (file.exists() && file.length() > 0) {
            return h();
        }
        return this.f43344c.N().getPath();
    }

    public float g() {
        float f10 = this.f43351j;
        if (f10 == 0.0f) {
            return this.f43354m;
        }
        return f10;
    }

    public String h() {
        if (TextUtils.isEmpty(this.f43342a)) {
            this.f43342a = new File(com.cv.lufick.common.helper.x3.w(com.cv.lufick.common.helper.c.d()), "crop_temp_" + this.f43344c.B() + ".jpg").getPath();
        }
        return this.f43342a;
    }

    public int i() {
        int m10 = (int) this.f43344c.m();
        if (m10 < 0) {
            return 0;
        }
        return m10;
    }

    public String j() {
        if (TextUtils.isEmpty(this.f43343b)) {
            this.f43343b = new File(com.cv.lufick.common.helper.x3.w(com.cv.lufick.common.helper.c.d()), "filtered_temp_" + this.f43344c.B() + ".jpg").getPath();
        }
        return this.f43343b;
    }

    public String k() {
        if (new File(h()).exists()) {
            return h();
        }
        return this.f43344c.N().getPath();
    }

    public String l() {
        if (new File(j()).exists()) {
            return j();
        }
        if (new File(h()).exists()) {
            return h();
        }
        return this.f43344c.Q().getPath();
    }

    public boolean m() {
        File file = new File(h());
        File file2 = new File(j());
        if (!file.exists() && !file2.exists()) {
            return false;
        }
        return true;
    }

    public boolean n(q7 q7Var) {
        if (this.f43346e == null || q7Var == null || q7Var.f43346e == null || q7Var.c() != c() || q7Var.g() != g() || q7Var.d() != d()) {
            return true;
        }
        return false;
    }

    public void o(Map<Integer, PointF> map) {
        this.f43356o.setPreviewPoints(map);
        this.f43356o.setPreviewRotation((int) this.f43345d.f14299l);
    }

    public void p() {
        this.f43356o.setPreviewPoints(this.f43345d.f14291d.getPoints());
        this.f43356o.setPreviewRotation((int) this.f43345d.f14299l);
    }

    public void q(float f10) {
        this.f43350i = f10;
    }

    public void r(float f10, float f11) {
        this.f43350i = f10;
        this.f43351j = f11;
    }

    public void s(ColorOptionEnum colorOptionEnum) {
        this.f43357p = colorOptionEnum.name();
        this.f43346e = colorOptionEnum;
        this.f43353l = colorOptionEnum.getDefaultIntensity();
        this.f43354m = this.f43346e.getDefaultIntensity2();
    }

    public void t(float f10) {
        this.f43351j = f10;
    }

    public void u(int i10) {
        this.f43352k = i10;
    }
}
