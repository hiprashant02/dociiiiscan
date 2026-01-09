package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
/* compiled from: ContraScriptP.java */
/* loaded from: classes2.dex */
abstract class j extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55771m;

    /* renamed from: n  reason: collision with root package name */
    private int f55772n;

    public j() {
        super(new c7.e(w4.D("YXR0cmlidXRlIHZlYzQgYV9Qb3M7DQphdHRyaWJ1dGUgdmVjNCBhX3RDb29yZDsNCg0KdmFyeWluZyBtZWRpdW1wIHZlYzIgdkNvb3JkOw0KDQp2b2lkIG1haW4oKSB7DQogICAgZ2xfUG9zaXRpb24gPSBhX1BvczsNCiAgICB2Q29vcmQgPSBhX3RDb29yZC54eTsNCn0NCg==")), new c7.c(w4.D("cHJlY2lzaW9uIGhpZ2hwIGZsb2F0Ow0KDQp2YXJ5aW5nIG1lZGl1bXAgdmVjMiB2Q29vcmQ7DQp1bmlmb3JtIHNhbXBsZXIyRCBtSW1nOw0KdW5pZm9ybSBsb3dwIGZsb2F0IGNvbnRyYXN0Ow0KDQp2b2lkIG1haW4oKQ0Kew0KICAgIGxvd3AgdmVjNCB0ZXh0dXJlQ29sb3IgPSB0ZXh0dXJlMkQobUltZywgdkNvb3JkKTsNCg0KICAgIGdsX0ZyYWdDb2xvciA9IHZlYzQoKCh0ZXh0dXJlQ29sb3IucmdiIC0gdmVjMygwLjUpKSAqIGNvbnRyYXN0ICsgdmVjMygwLjUpKSwgdGV4dHVyZUNvbG9yLncpOw0KfQ==")));
        this.f55771m = -1;
        this.f55772n = -1;
    }

    public void q(float f10) {
        if (this.f55771m == -1) {
            this.f55771m = k("contrast");
        }
        GLES20.glUniform1f(this.f55771m, f10);
    }

    public void r(x6.a aVar) {
        if (this.f55772n == -1) {
            this.f55772n = k("mImg");
        }
        aVar.h(this.f55772n, 33984);
    }
}
