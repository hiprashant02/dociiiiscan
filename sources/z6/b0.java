package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
/* compiled from: GDLColorEffectScriptP.java */
/* loaded from: classes2.dex */
abstract class b0 extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55749m;

    /* renamed from: n  reason: collision with root package name */
    private int f55750n;

    /* renamed from: o  reason: collision with root package name */
    private int f55751o;

    /* renamed from: p  reason: collision with root package name */
    private int f55752p;

    /* renamed from: q  reason: collision with root package name */
    private int f55753q;

    /* renamed from: r  reason: collision with root package name */
    private int f55754r;

    public b0() {
        super(new c7.e(w4.D("YXR0cmlidXRlIHZlYzQgYV9Qb3M7DQphdHRyaWJ1dGUgdmVjNCBhX3RDb29yZDsNCg0KdmFyeWluZyBtZWRpdW1wIHZlYzIgdkNvb3JkOw0KDQp2b2lkIG1haW4oKSB7DQogICAgZ2xfUG9zaXRpb24gPSBhX1BvczsNCiAgICB2Q29vcmQgPSBhX3RDb29yZC54eTsNCn0NCg==")), new c7.c(w4.D("cHJlY2lzaW9uIGhpZ2hwIGZsb2F0O3VuaWZvcm0gX0lNRzJEIGJnSW1hZ2U7dW5pZm9ybSBzYW1wbGVyMkQgY29sb3JJbWc7dW5pZm9ybSBmbG9hdCBpbWdSZXM7dW5pZm9ybSBmbG9hdCByb3dDdWJlczsNCnVuaWZvcm0gZmxvYXQgY29sQ3ViZXM7dW5pZm9ybSBmbG9hdCBvcGFjaXR5O3ZhcnlpbmcgdmVjMiB2Q29vcmQ7dmVjMyBkKGludCBhLGludCBiKXtyZXR1cm4gdGV4dHVyZTJEKGNvbG9ySW1nLC41L2ltZ1Jlcyt2ZWMyKGZsb2F0KGEpLGZsb2F0KGIpKS9pbWdSZXMpLnJnYjt9dmVjMyBuKHZlYzMgYix2ZWMzIGMsdmVjMyBlLHZlYzMgZyxmbG9hdCBhLGZsb2F0IGYpe3JldHVybiBtaXgobWl4KGIsZSxhKSxtaXgoYyxnLGEpLGYpO312b2lkIG1haW4oKXt2ZWM0IGU9Y2xhbXAodGV4dHVyZTJEKGJnSW1hZ2UsdkNvb3JkKSwwLiwxLik7dmVjMyBjPXZlYzMoZS5yZ2IvbWF4KGUuYSwyZS02KSk7ZmxvYXQgaz1mbG9vcihpbWdSZXMvcm93Q3ViZXMtMS4pO2Zsb2F0IGk9Zmxvb3IoaW1nUmVzL2NvbEN1YmVzLTEuKTtmbG9hdCBsPWZsb29yKHJvd0N1YmVzKnJvd0N1YmVzLTEuKTtpbnQgZj1pbnQoYy5yKmspO2ludCBqPWludChjLmcqaSk7aW50IHA9aW50KGMuYipsKTtpbnQgZz1pbnQoY2VpbChjLnIqaykpO2ludCBoPWludChjZWlsKGMuZyppKSk7aW50IG89aW50KGNlaWwoYy5iKmwpKTtpdmVjMiBiO2IueT1wL2ludChyb3dDdWJlcyk7Yi54PXAtYi55KmludChyb3dDdWJlcyk7aXZlYzIgYTthLnk9by9pbnQocm93Q3ViZXMpO2EueD1vLWEueSppbnQocm93Q3ViZXMpO2IqPWludChpbWdSZXMvcm93Q3ViZXMpO2EqPWludChpbWdSZXMvY29sQ3ViZXMpO3ZlYzMgcj1uKGQoYi54K2YsYi55K2opLGQoYi54K2YsYi55K2gpLGQoYi54K2csYi55K2opLGQoYi54K2csYi55K2gpLGZyYWN0KGMuciprKSxmcmFjdChjLmcqaSkpO3ZlYzMgcT1uKGQoYS54K2YsYS55K2opLGQoYS54K2YsYS55K2gpLGQoYS54K2csYS55K2opLGQoYS54K2csYS55K2gpLGZyYWN0KGMuciprKSxmcmFjdChjLmcqaSkpO3ZlYzMgbT1taXgocixxLGZyYWN0KGMuYipsKSk7bT1jbGFtcChmbG9vcihtKjI1NS4rLjUpLzI1NS4sMC4sMS4pO2dsX0ZyYWdDb2xvcj1taXgoZSx2ZWM0KG0ucmdiKmUuYSxlLmEpLG9wYWNpdHkpO30=")));
        this.f55749m = -1;
        this.f55750n = -1;
        this.f55751o = -1;
        this.f55752p = -1;
        this.f55753q = -1;
        this.f55754r = -1;
    }

    public void q(x6.a aVar) {
        if (this.f55749m == -1) {
            this.f55749m = k("bgImage");
        }
        aVar.h(this.f55749m, 33984);
    }

    public void r(float f10) {
        if (this.f55752p == -1) {
            this.f55752p = k("colCubes");
        }
        GLES20.glUniform1f(this.f55752p, f10);
    }

    public void s(x6.a aVar) {
        if (this.f55750n == -1) {
            this.f55750n = k("colorImg");
        }
        aVar.h(this.f55750n, 33985);
    }

    public void t(float f10) {
        if (this.f55751o == -1) {
            this.f55751o = k("imgRes");
        }
        GLES20.glUniform1f(this.f55751o, f10);
    }

    public void u(float f10) {
        if (this.f55754r == -1) {
            this.f55754r = k("opacity");
        }
        GLES20.glUniform1f(this.f55754r, f10);
    }

    public void v(float f10) {
        if (this.f55753q == -1) {
            this.f55753q = k("rowCubes");
        }
        GLES20.glUniform1f(this.f55753q, f10);
    }
}
