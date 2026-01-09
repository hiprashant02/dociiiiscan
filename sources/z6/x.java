package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
/* compiled from: GDLBrushScriptP.java */
/* loaded from: classes2.dex */
abstract class x extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55818m;

    /* renamed from: n  reason: collision with root package name */
    private int f55819n;

    /* renamed from: o  reason: collision with root package name */
    private int f55820o;

    public x() {
        super(new c7.e(w4.D("dW5pZm9ybSBmbG9hdCB1X2JydXNoU2l6ZTsNCg0KYXR0cmlidXRlIHZlYzQgYV9Qb3M7DQoNCnZvaWQgbWFpbigpIHsNCiAgICBnbF9Qb3NpdGlvbiA9IHZlYzQoYV9Qb3MueHksIDAuMCwgMS4wKTsNCiAgICBnbF9Qb2ludFNpemUgPSB1X2JydXNoU2l6ZTsNCn0NCg==")), new c7.c(w4.D("cHJlY2lzaW9uIG1lZGl1bXAgZmxvYXQ7DQoNCnVuaWZvcm0gbWVkaXVtcCBfSU1HMkQgbUltZzsNCnVuaWZvcm0gdmVjNCBjbHI7DQoNCnZvaWQgbWFpbigpIHsNCiAgICB2ZWM0IGNvbG9yOw0KICAgIGNvbG9yLmEgPSB0ZXh0dXJlMkQobUltZywgZ2xfUG9pbnRDb29yZCkuciAqIGNsci53Ow0KICAgIGNvbG9yLnJnYiA9IGNsci55eHogKiBjb2xvci5hOw0KICAgIGdsX0ZyYWdDb2xvciA9IGNvbG9yOw0KfQ==")));
        this.f55818m = -1;
        this.f55819n = -1;
        this.f55820o = -1;
    }

    public void q(float f10, float f11, float f12, float f13) {
        if (this.f55819n == -1) {
            this.f55819n = k("clr");
        }
        GLES20.glUniform4f(this.f55819n, f11, f10, f12, f13);
    }

    public void r(x6.a aVar) {
        if (this.f55820o == -1) {
            this.f55820o = k("mImg");
        }
        aVar.h(this.f55820o, 33984);
    }

    public void s(float f10) {
        if (this.f55818m == -1) {
            this.f55818m = k("u_brushSize");
        }
        GLES20.glUniform1f(this.f55818m, f10);
    }
}
