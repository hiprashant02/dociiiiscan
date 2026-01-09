package sf;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
/* compiled from: Vector.java */
/* loaded from: classes4.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    private final float[] f52449a;

    public q(float f10, float f11, float f12) {
        float[] fArr = {0.0f, 0.0f, 0.0f};
        this.f52449a = fArr;
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
    }

    public q a(e eVar) {
        return new q((this.f52449a[0] * eVar.a(0)) + (this.f52449a[1] * eVar.a(3)) + (this.f52449a[2] * eVar.a(6)), (this.f52449a[0] * eVar.a(1)) + (this.f52449a[1] * eVar.a(4)) + (this.f52449a[2] * eVar.a(7)), (this.f52449a[0] * eVar.a(2)) + (this.f52449a[1] * eVar.a(5)) + (this.f52449a[2] * eVar.a(8)));
    }

    public q b(q qVar) {
        float[] fArr = this.f52449a;
        float f10 = fArr[1];
        float[] fArr2 = qVar.f52449a;
        float f11 = fArr2[2];
        float f12 = fArr[2];
        float f13 = fArr2[1];
        float f14 = fArr2[0];
        float f15 = fArr[0];
        return new q((f10 * f11) - (f12 * f13), (f12 * f14) - (f11 * f15), (f15 * f13) - (f10 * f14));
    }

    public float c(int i10) {
        return this.f52449a[i10];
    }

    public float d() {
        return (float) Math.sqrt(e());
    }

    public float e() {
        float[] fArr = this.f52449a;
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        return (f10 * f10) + (f11 * f11) + (f12 * f12);
    }

    public q f(q qVar) {
        float[] fArr = this.f52449a;
        float f10 = fArr[0];
        float[] fArr2 = qVar.f52449a;
        return new q(f10 - fArr2[0], fArr[1] - fArr2[1], fArr[2] - fArr2[2]);
    }

    public String toString() {
        return this.f52449a[0] + SchemaConstants.SEPARATOR_COMMA + this.f52449a[1] + SchemaConstants.SEPARATOR_COMMA + this.f52449a[2];
    }
}
