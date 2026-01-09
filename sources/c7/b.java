package c7;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.cv.lufick.editor.helper.Native;
/* compiled from: GDLCropScissor.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: e  reason: collision with root package name */
    private static RectF f7946e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    private static Matrix f7947f = new Matrix();

    /* renamed from: g  reason: collision with root package name */
    private static b f7948g = new b();

    /* renamed from: d  reason: collision with root package name */
    private b f7952d = null;

    /* renamed from: a  reason: collision with root package name */
    private g7.c f7949a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f7950b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f7951c = 0;

    public void a() {
        b bVar = this.f7952d;
        if (bVar != null) {
            bVar.b();
        }
    }

    public void b() {
        this.f7952d = f7948g;
        if (this.f7949a == null) {
            Native.G();
        } else {
            d7.b.e();
            f7946e.set(this.f7949a);
            f7947f.reset();
            f7947f.setScale(1.0f, -1.0f, this.f7950b / 2.0f, this.f7951c / 2.0f);
            f7947f.mapRect(f7946e);
            RectF rectF = f7946e;
            float f10 = rectF.top;
            float f11 = 0.0f;
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            rectF.top = f10;
            float f12 = rectF.left;
            if (f12 >= 0.0f) {
                f11 = f12;
            }
            rectF.left = f11;
            float f13 = rectF.right;
            int i10 = this.f7950b;
            if (f13 > i10) {
                f13 = i10;
            }
            rectF.right = f13;
            float f14 = rectF.bottom;
            int i11 = this.f7951c;
            if (f14 > i11) {
                f14 = i11;
            }
            rectF.bottom = f14;
            Native.u(Math.round(f11), Math.round(f7946e.top), Math.round(f7946e.width()), Math.round(f7946e.height()));
        }
        f7948g = this;
    }

    public void c(g7.c cVar, int i10, int i11) {
        this.f7949a = cVar;
        this.f7950b = i10;
        this.f7951c = i11;
    }
}
