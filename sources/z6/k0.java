package z6;

import android.graphics.ColorMatrix;
/* compiled from: GDLTuneScript.java */
/* loaded from: classes2.dex */
public class k0 extends l0 {

    /* renamed from: s  reason: collision with root package name */
    private float[] f55779s = new float[16];

    @Override // z6.l0
    public /* bridge */ /* synthetic */ void q(x6.a aVar) {
        super.q(aVar);
    }

    @Override // z6.l0
    public /* bridge */ /* synthetic */ void r(float f10) {
        super.r(f10);
    }

    @Override // z6.l0
    public /* bridge */ /* synthetic */ void s(float f10) {
        super.s(f10);
    }

    @Override // z6.l0
    public /* bridge */ /* synthetic */ void t(float f10, float f11, float f12, float f13) {
        super.t(f10, f11, f12, f13);
    }

    @Override // z6.l0
    public /* bridge */ /* synthetic */ void u(float[] fArr) {
        super.u(fArr);
    }

    @Override // z6.l0
    public /* bridge */ /* synthetic */ void v(float f10) {
        super.v(f10);
    }

    public void w(ColorMatrix colorMatrix) {
        float[] array = colorMatrix.getArray();
        System.arraycopy(array, 0, this.f55779s, 0, 4);
        System.arraycopy(array, 5, this.f55779s, 4, 4);
        System.arraycopy(array, 10, this.f55779s, 8, 4);
        System.arraycopy(array, 15, this.f55779s, 12, 4);
        u(this.f55779s);
        t(array[4] / 255.0f, array[9] / 255.0f, array[14] / 255.0f, array[19] / 255.0f);
    }
}
