package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
/* compiled from: GDLChunkDrawScriptP.java */
/* loaded from: classes2.dex */
abstract class z extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55821m;

    /* renamed from: n  reason: collision with root package name */
    private int f55822n;

    public z() {
        super(new c7.e(w4.D("YXR0cmlidXRlIHZlYzQgYV9Qb3M7DQphdHRyaWJ1dGUgdmVjNCBhX3RDb29yZDsNCg0KdmFyeWluZyBtZWRpdW1wIHZlYzIgdkNvb3JkOw0KDQp2b2lkIG1haW4oKSB7DQogICAgZ2xfUG9zaXRpb24gPSBhX1BvczsNCiAgICB2Q29vcmQgPSBhX3RDb29yZC54eTsNCn0NCg==")), new c7.c(w4.D("cHJlY2lzaW9uIG1lZGl1bXAgZmxvYXQ7DQoNCnZhcnlpbmcgbWVkaXVtcCB2ZWMyIHZDb29yZDsNCnVuaWZvcm0gbWVkaXVtcCBfSU1HMkQgbUltZzsNCnVuaWZvcm0gZmxvYXQgb3BhY2l0eTsNCg0Kdm9pZCBtYWluKCkgew0KICAgIHZlYzQgY29sb3IgPSB0ZXh0dXJlMkQobUltZywgdkNvb3JkKTsNCiAgICBjb2xvciAqPSBvcGFjaXR5Ow0KICAgIGdsX0ZyYWdDb2xvciA9IGNvbG9yOw0KfQ==")));
        this.f55821m = -1;
        this.f55822n = -1;
    }

    public void q(x6.a aVar) {
        if (this.f55821m == -1) {
            this.f55821m = k("mImg");
        }
        aVar.h(this.f55821m, 33984);
    }

    public void r(float f10) {
        if (this.f55822n == -1) {
            this.f55822n = k("opacity");
        }
        GLES20.glUniform1f(this.f55822n, f10);
    }
}
