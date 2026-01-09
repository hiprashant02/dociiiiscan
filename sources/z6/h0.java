package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
/* compiled from: GDLStampScriptP.java */
/* loaded from: classes2.dex */
abstract class h0 extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55767m;

    /* renamed from: n  reason: collision with root package name */
    private int f55768n;

    /* renamed from: o  reason: collision with root package name */
    private int f55769o;

    public h0() {
        super(new c7.e(w4.D("dW5pZm9ybSBmbG9hdCB1X2JydXNoU2l6ZTsNCg0KYXR0cmlidXRlIHZlYzQgYV9Qb3M7DQoNCnZvaWQgbWFpbigpIHsNCiAgICBnbF9Qb3NpdGlvbiA9IHZlYzQoYV9Qb3MueHksIDAuMCwgMS4wKTsNCiAgICBnbF9Qb2ludFNpemUgPSB1X2JydXNoU2l6ZTsNCn0NCg==")), new c7.c(w4.D("cHJlY2lzaW9uIG1lZGl1bXAgZmxvYXQ7DQoNCnVuaWZvcm0gbWVkaXVtcCBfSU1HMkQgbUltZzsNCnVuaWZvcm0gdmVjNCBjbHI7DQoNCnZvaWQgbWFpbigpIHsNCg0KICAgIHZlYzQgY29sb3IgPSB0ZXh0dXJlMkQobUltZywgZ2xfUG9pbnRDb29yZCk7DQogICAgaWYoY2xyLmEgPT0gMi4wKXsNCiAgICAgICAgY29sb3IuYSA9IDAuNTsvL2Nsci5hOw0KICAgIH0NCiAgICBnbF9GcmFnQ29sb3IgPSBjb2xvcjsNCn0=")));
        this.f55767m = -1;
        this.f55768n = -1;
        this.f55769o = -1;
    }

    public void q(float f10, float f11, float f12, float f13) {
        if (this.f55768n == -1) {
            this.f55768n = k("clr");
        }
        GLES20.glUniform4f(this.f55768n, f11, f10, f12, f13);
    }

    public void r(x6.a aVar) {
        if (this.f55769o == -1) {
            this.f55769o = k("mImg");
        }
        aVar.h(this.f55769o, 33984);
    }

    public void s(float f10) {
        if (this.f55767m == -1) {
            this.f55767m = k("u_brushSize");
        }
        GLES20.glUniform1f(this.f55767m, f10);
    }
}
