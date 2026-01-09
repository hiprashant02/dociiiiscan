package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
/* compiled from: GammaScriptP.java */
/* loaded from: classes2.dex */
abstract class n0 extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55793m;

    /* renamed from: n  reason: collision with root package name */
    private int f55794n;

    public n0() {
        super(new c7.e(w4.D("YXR0cmlidXRlIHZlYzQgYV9Qb3M7DQphdHRyaWJ1dGUgdmVjNCBhX3RDb29yZDsNCg0KdmFyeWluZyBtZWRpdW1wIHZlYzIgdkNvb3JkOw0KDQp2b2lkIG1haW4oKSB7DQogICAgZ2xfUG9zaXRpb24gPSBhX1BvczsNCiAgICB2Q29vcmQgPSBhX3RDb29yZC54eTsNCn0NCg==")), new c7.c(w4.D("cHJlY2lzaW9uIGhpZ2hwIGZsb2F0Ow0KDQp2YXJ5aW5nIG1lZGl1bXAgdmVjMiB2Q29vcmQ7DQp1bmlmb3JtIHNhbXBsZXIyRCBtSW1nOw0KdW5pZm9ybSBsb3dwIGZsb2F0IGdhbW1hOw0KDQp2b2lkIG1haW4oKQ0Kew0KICAgIGxvd3AgdmVjNCB0ZXh0dXJlQ29sb3IgPSB0ZXh0dXJlMkQobUltZywgdkNvb3JkKTsNCiAgICBnbF9GcmFnQ29sb3IgPSB2ZWM0KHBvdyh0ZXh0dXJlQ29sb3IucmdiLCB2ZWMzKGdhbW1hKSksIHRleHR1cmVDb2xvci53KTsNCn0=")));
        this.f55793m = -1;
        this.f55794n = -1;
    }

    public void q(float f10) {
        if (this.f55794n == -1) {
            this.f55794n = k("gamma");
        }
        GLES20.glUniform1f(this.f55794n, f10);
    }

    public void r(x6.a aVar) {
        if (this.f55793m == -1) {
            this.f55793m = k("mImg");
        }
        aVar.h(this.f55793m, 33984);
    }
}
