package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
/* compiled from: GDLSketch3CrayonScriptP.java */
/* loaded from: classes2.dex */
abstract class f0 extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55762m;

    /* renamed from: n  reason: collision with root package name */
    private int f55763n;

    /* renamed from: o  reason: collision with root package name */
    private int f55764o;

    public f0() {
        super(new c7.e(w4.D("YXR0cmlidXRlIHZlYzQgYV9Qb3M7DQphdHRyaWJ1dGUgdmVjNCBhX3RDb29yZDsNCg0KdmFyeWluZyBtZWRpdW1wIHZlYzIgdkNvb3JkOw0KDQp2b2lkIG1haW4oKSB7DQogICAgZ2xfUG9zaXRpb24gPSBhX1BvczsNCiAgICB2Q29vcmQgPSBhX3RDb29yZC54eTsNCn0NCg==")), new c7.c(w4.D("cHJlY2lzaW9uIGhpZ2hwIGZsb2F0Ow0KDQp2YXJ5aW5nIGhpZ2hwIHZlYzIgdkNvb3JkOw0KdW5pZm9ybSBzYW1wbGVyMkQgbUltZzsNCnVuaWZvcm0gdmVjMiBzaW5nbGVTdGVwT2Zmc2V0Ow0KdW5pZm9ybSBmbG9hdCBzdHJlbmd0aDsNCg0KY29uc3QgaGlnaHAgdmVjMyBXID0gdmVjMygwLjI5OSwwLjU4NywwLjExNCk7DQoNCmNvbnN0IG1hdDMgcmdiMnlpcU1hdHJpeCA9IG1hdDMoDQoJCTAuMjk5LCAwLjU4NywgMC4xMTQsDQoJCTAuNTk2LC0wLjI3NSwtMC4zMjEsDQoJCTAuMjEyLC0wLjUyMywgMC4zMTEpOw0KDQpjb25zdCBtYXQzIHlpcTJyZ2JNYXRyaXggPSBtYXQzKA0KCQkxLjAsIDAuOTU2LCAwLjYyMSwNCgkJMS4wLC0wLjI3MiwtMS43MDMsDQoJCTEuMCwtMS4xMDYsIDAuMCk7DQoNCg0Kdm9pZCBtYWluKCkNCnsNCgl2ZWM0IG9yYWxDb2xvciA9IHRleHR1cmUyRChtSW1nLCB2Q29vcmQpOw0KDQoJdmVjMyBtYXhWYWx1ZSA9IHZlYzMoMC4sMC4sMC4pOw0KDQoJZm9yKGludCBpID0gLTI7IGk8PTI7IGkrKykNCgl7DQoJCWZvcihpbnQgaiA9IC0yOyBqPD0yOyBqKyspDQoJCXsNCgkJCXZlYzQgdGVtcENvbG9yID0gdGV4dHVyZTJEKG1JbWcsIHZDb29yZCtzaW5nbGVTdGVwT2Zmc2V0KnZlYzIoaSxqKSk7DQoJCQltYXhWYWx1ZS5yID0gbWF4KG1heFZhbHVlLnIsdGVtcENvbG9yLnIpOw0KCQkJbWF4VmFsdWUuZyA9IG1heChtYXhWYWx1ZS5nLHRlbXBDb2xvci5nKTsNCgkJCW1heFZhbHVlLmIgPSBtYXgobWF4VmFsdWUuYix0ZW1wQ29sb3IuYik7DQoJCX0NCgl9DQoNCgl2ZWMzIHRleHR1cmVDb2xvciA9IG9yYWxDb2xvci5yZ2IgLyBtYXhWYWx1ZTsNCg0KCWZsb2F0IGdyYXkgPSBkb3QodGV4dHVyZUNvbG9yLCBXKTsNCglmbG9hdCBrID0gMC4yMjM1Mjk7DQoJZmxvYXQgYWxwaGEgPSBtaW4oZ3JheSxrKS9rOw0KDQoJdGV4dHVyZUNvbG9yID0gdGV4dHVyZUNvbG9yICogYWxwaGEgKyAoMS4tYWxwaGEpKm9yYWxDb2xvci5yZ2I7DQoNCgl2ZWMzIHlpcUNvbG9yID0gdGV4dHVyZUNvbG9yICogcmdiMnlpcU1hdHJpeDsNCg0KCXlpcUNvbG9yLnIgPSBtYXgoMC4wLG1pbigxLjAscG93KGdyYXksc3RyZW5ndGgpKSk7DQoNCgl0ZXh0dXJlQ29sb3IgPSB5aXFDb2xvciAqIHlpcTJyZ2JNYXRyaXg7DQoNCglnbF9GcmFnQ29sb3IgPSB2ZWM0KHRleHR1cmVDb2xvciwgb3JhbENvbG9yLncpOw0KfQ==")));
        this.f55762m = -1;
        this.f55763n = -1;
        this.f55764o = -1;
    }

    public void q(x6.a aVar) {
        if (this.f55763n == -1) {
            this.f55763n = k("mImg");
        }
        aVar.h(this.f55763n, 33984);
    }

    public void r(float f10, float f11) {
        if (this.f55764o == -1) {
            this.f55764o = k("singleStepOffset");
        }
        GLES20.glUniform2f(this.f55764o, f10, f11);
    }

    public void s(float f10) {
        if (this.f55762m == -1) {
            this.f55762m = k("strength");
        }
        GLES20.glUniform1f(this.f55762m, f10);
    }
}
