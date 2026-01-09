package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
/* compiled from: GDLStickerScriptP.java */
/* loaded from: classes2.dex */
abstract class j0 extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55773m;

    /* renamed from: n  reason: collision with root package name */
    private int f55774n;

    /* renamed from: o  reason: collision with root package name */
    private int f55775o;

    /* renamed from: p  reason: collision with root package name */
    private int f55776p;

    /* renamed from: q  reason: collision with root package name */
    private int f55777q;

    /* renamed from: r  reason: collision with root package name */
    private int f55778r;

    public j0() {
        super(new c7.e(w4.D("YXR0cmlidXRlIHZlYzQgYV9Qb3M7DQphdHRyaWJ1dGUgdmVjNCBhX3RDb29yZDsNCmF0dHJpYnV0ZSB2ZWM0IGFfYmdUQ29vcmQ7DQoNCnZhcnlpbmcgdmVjMiB2Q29vcmQ7DQp2YXJ5aW5nIHZlYzIgdkJnQ29vcmQ7DQoNCnZvaWQgbWFpbigpIHsNCiAgICBnbF9Qb3NpdGlvbiA9IGFfUG9zOw0KICAgIHZDb29yZCA9IGFfdENvb3JkLnh5Ow0KICAgIHZCZ0Nvb3JkID0gYV9iZ1RDb29yZC54eTsNCn0=")), new c7.c(w4.D("cHJlY2lzaW9uIG1lZGl1bXAgZmxvYXQ7dW5pZm9ybSBtZWRpdW1wIF9JTUcyRCBiZ0ltZzt1bmlmb3JtIG1hdDQgY2xyTXRyO3VuaWZvcm0gdmVjNCBjbHJJbmQ7dW5pZm9ybSB2ZWM0IG91dENscjt1bmlmb3JtIHZlYzQgb3V0Um5nUmN0O3VuaWZvcm0gZmxvYXQgb3V0TG5SY3Q7dmFyeWluZyB2ZWMyIHZDb29yZDt2YXJ5aW5nIHZlYzIgdkJnQ29vcmQ7Y29uc3QgdmVjMyBkPXZlYzMoLjAxMjUsLjAyNSwuMDA2MjUpO3ZvaWQgbWFpbigpe3ZlYzQgYT10ZXh0dXJlMkQoYmdJbWcsdkNvb3JkKTthLnJnYi89YS5hO2E9Y2xhbXAoYSpjbHJNdHIrY2xySW5kLDAuLDEuKTthLnJnYio9YS5hO3ZlYzIgYj12QmdDb29yZC54eSpvdXRSbmdSY3Quencrb3V0Um5nUmN0Lnh5O2Jvb2wgYz0xLjU+bW9kKDUwLiooYi54Km91dExuUmN0K2IueSksMi4pO2dsX0ZyYWdDb2xvcj1taXgoYSxtaXgodmVjNCgwLiwwLiwwLiwwLiksY2xhbXAob3V0Q2xyLnl4encqYS5hLDAuLDEuKSxmbG9hdChjKSksZmxvYXQodkJnQ29vcmQueDwwLnx8dkJnQ29vcmQueTwwLnx8dkJnQ29vcmQueD4xLnx8dkJnQ29vcmQueT4xLikpO30=")));
        this.f55773m = -1;
        this.f55774n = -1;
        this.f55775o = -1;
        this.f55776p = -1;
        this.f55777q = -1;
        this.f55778r = -1;
    }

    public void q(x6.a aVar) {
        if (this.f55774n == -1) {
            this.f55774n = k("bgImg");
        }
        aVar.h(this.f55774n, 33984);
    }

    public void r(float f10, float f11, float f12, float f13) {
        if (this.f55778r == -1) {
            this.f55778r = k("clrInd");
        }
        GLES20.glUniform4f(this.f55778r, f11, f10, f12, f13);
    }

    public void s(float[] fArr) {
        if (this.f55775o == -1) {
            this.f55775o = k("clrMtr");
        }
        GLES20.glUniformMatrix4fv(this.f55775o, 1, false, fArr, 0);
    }
}
