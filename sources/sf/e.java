package sf;

import java.util.Arrays;
/* compiled from: Matrix.java */
/* loaded from: classes4.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final float[] f52414a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e() {
        this.f52414a = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public float a(int i10) {
        return this.f52414a[i10];
    }

    public e b(e eVar) {
        e eVar2 = new e();
        float[] fArr = this.f52414a;
        float[] fArr2 = eVar.f52414a;
        float[] fArr3 = eVar2.f52414a;
        float f10 = fArr[1];
        float f11 = fArr2[3];
        float f12 = fArr[2];
        float f13 = fArr2[6];
        fArr3[0] = (fArr[0] * fArr2[0]) + (f10 * f11) + (f12 * f13);
        float f14 = fArr[0];
        float f15 = fArr2[4];
        float f16 = fArr2[7];
        fArr3[1] = (fArr2[1] * f14) + (f10 * f15) + (f12 * f16);
        float f17 = f14 * fArr2[2];
        float f18 = fArr[1];
        float f19 = fArr2[5];
        float f20 = fArr2[8];
        fArr3[2] = f17 + (f18 * f19) + (f12 * f20);
        float f21 = fArr[3];
        float f22 = fArr2[0];
        float f23 = fArr[4];
        float f24 = (f21 * f22) + (f11 * f23);
        float f25 = fArr[5];
        fArr3[3] = f24 + (f25 * f13);
        float f26 = fArr[3];
        float f27 = fArr2[1];
        fArr3[4] = (f26 * f27) + (f23 * f15) + (f25 * f16);
        float f28 = fArr2[2];
        fArr3[5] = (f26 * f28) + (fArr[4] * f19) + (f25 * f20);
        float f29 = fArr[6] * f22;
        float f30 = fArr[7];
        float f31 = f29 + (fArr2[3] * f30);
        float f32 = fArr[8];
        fArr3[6] = f31 + (f13 * f32);
        float f33 = fArr[6];
        fArr3[7] = (f27 * f33) + (f30 * fArr2[4]) + (f16 * f32);
        fArr3[8] = (f33 * f28) + (fArr[7] * fArr2[5]) + (f32 * f20);
        return eVar2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        return Arrays.equals(this.f52414a, ((e) obj).f52414a);
    }

    public int hashCode() {
        int i10 = 1;
        for (float f10 : this.f52414a) {
            i10 = (i10 * 31) + Float.floatToIntBits(f10);
        }
        return i10;
    }

    public String toString() {
        return this.f52414a[0] + "\t" + this.f52414a[1] + "\t" + this.f52414a[2] + "\n" + this.f52414a[3] + "\t" + this.f52414a[4] + "\t" + this.f52414a[2] + "\n" + this.f52414a[6] + "\t" + this.f52414a[7] + "\t" + this.f52414a[8];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(float f10, float f11) {
        float[] fArr = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f52414a = fArr;
        fArr[6] = f10;
        fArr[7] = f11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(float f10, float f11, float f12, float f13, float f14, float f15) {
        float[] fArr = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f52414a = fArr;
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = 0.0f;
        fArr[3] = f12;
        fArr[4] = f13;
        fArr[5] = 0.0f;
        fArr[6] = f14;
        fArr[7] = f15;
        fArr[8] = 1.0f;
    }
}
