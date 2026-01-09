package z6;

import android.graphics.ColorMatrix;
/* compiled from: GDLStickerScript.java */
/* loaded from: classes2.dex */
public class i0 extends j0 {

    /* renamed from: s  reason: collision with root package name */
    private float[] f55770s = new float[16];

    @Override // z6.j0
    public /* bridge */ /* synthetic */ void q(x6.a aVar) {
        super.q(aVar);
    }

    @Override // z6.j0
    public /* bridge */ /* synthetic */ void r(float f10, float f11, float f12, float f13) {
        super.r(f10, f11, f12, f13);
    }

    @Override // z6.j0
    public /* bridge */ /* synthetic */ void s(float[] fArr) {
        super.s(fArr);
    }

    public void t(ColorMatrix colorMatrix) {
        float[] array = colorMatrix.getArray();
        System.arraycopy(array, 0, this.f55770s, 0, 4);
        System.arraycopy(array, 5, this.f55770s, 4, 4);
        System.arraycopy(array, 10, this.f55770s, 8, 4);
        System.arraycopy(array, 15, this.f55770s, 12, 4);
        s(this.f55770s);
        r(array[4] / 255.0f, array[9] / 255.0f, array[14] / 255.0f, array[19] / 255.0f);
    }
}
