package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
/* compiled from: GDLTuneScriptP.java */
/* loaded from: classes2.dex */
abstract class l0 extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55784m;

    /* renamed from: n  reason: collision with root package name */
    private int f55785n;

    /* renamed from: o  reason: collision with root package name */
    private int f55786o;

    /* renamed from: p  reason: collision with root package name */
    private int f55787p;

    /* renamed from: q  reason: collision with root package name */
    private int f55788q;

    /* renamed from: r  reason: collision with root package name */
    private int f55789r;

    public l0() {
        super(new c7.e(w4.D("YXR0cmlidXRlIHZlYzQgYV9Qb3M7DQphdHRyaWJ1dGUgdmVjNCBhX3RDb29yZDsNCg0KdmFyeWluZyBtZWRpdW1wIHZlYzIgdkNvb3JkOw0KDQp2b2lkIG1haW4oKSB7DQogICAgZ2xfUG9zaXRpb24gPSBhX1BvczsNCiAgICB2Q29vcmQgPSBhX3RDb29yZC54eTsNCn0NCg==")), new c7.c(w4.D("cHJlY2lzaW9uIGhpZ2hwIGZsb2F0O3ZhcnlpbmcgdmVjMiB2Q29vcmQ7dW5pZm9ybSBfSU1HMkQgYmdJbWc7dW5pZm9ybSBmbG9hdCBnbTt1bmlmb3JtIGZsb2F0IGJsYWtpc2g7dW5pZm9ybSBmbG9hdCBicmlnaHQ7dW5pZm9ybSBtYXQ0IGNsck10cng7dW5pZm9ybSB2ZWM0IGNsckluZHg7ZmxvYXQgZih2ZWMzIGEpe3ZlYzQgYz1taXgodmVjNChhLmdiLDAuLC0xLi8zLiksdmVjNChhLmJnLC0xLiwyLi8zLiksdmVjNChhLmc8YS5iKSk7dmVjNCBiPW1peCh2ZWM0KGEucixjLnl6eCksdmVjNChjLnh5dyxhLnIpLHZlYzQoYS5yPGMueCkpO2Zsb2F0IGQ9Yi54LW1pbihiLncsYi55KTtmbG9hdCBlPWIueC1kKi41O3JldHVybiBlO312b2lkIG1haW4oKXt2ZWM0IGI9Y2xhbXAodGV4dHVyZTJEKGJnSW1nLHZDb29yZCksMC4sMS4pO2IucmdiLz1tYXgoYi5hLDFlLTcpO2lmKGdtIT0xLil7Yi5yZ2I9cG93KGIucmdiLHZlYzMoMS4vbWF4KGdtLDFlLTcpKSk7fWZsb2F0IGE9ZihiLnJnYik7ZmxvYXQgYz1ibGFraXNoPj0wLj9jbGFtcChwb3coYSwxLi8oYmxha2lzaCsxLikpK3BvdyhhLDIuLyhibGFraXNoKzEuKSkqLS43Ni1hLDAuLG1heChibGFraXNoLDEuKSk6LWNsYW1wKHBvdyhhLDEuLygtYmxha2lzaCsxLikpK3BvdyhhLDIuLygtYmxha2lzaCsxLikpKi0uNzYtYSwwLixtYXgoLWJsYWtpc2gsMS4pKTtmbG9hdCBlPWJyaWdodDwwLj9jbGFtcCgxLi1wb3coMS4tYSwxLi8oMS4tYnJpZ2h0KSktcG93KDEuLWEsMi4vKDEuLWJyaWdodCkpKi0uOC1hLC0xLiwwLik6LWNsYW1wKDEuLXBvdygxLi1hLDEuLygxLiticmlnaHQpKS1wb3coMS4tYSwyLi8oMS4rYnJpZ2h0KSkqLS44LWEsLTEuLDAuKTtmbG9hdCBkPWMqYSphO2Zsb2F0IGc9Yy1kO2IucmdiPWNsYW1wKChhK2UrZCkqKChiLnJnYitnKS9tYXgoYSwxZS03KSksMC4sMS4pO2I9Y2xhbXAoYipjbHJNdHJ4K2NsckluZHgsMC4sMS4pO2IucmdiKj1iLmE7Z2xfRnJhZ0NvbG9yPWI7fQ==")));
        this.f55784m = -1;
        this.f55785n = -1;
        this.f55786o = -1;
        this.f55787p = -1;
        this.f55788q = -1;
        this.f55789r = -1;
    }

    public void q(x6.a aVar) {
        if (this.f55784m == -1) {
            this.f55784m = k("bgImg");
        }
        aVar.h(this.f55784m, 33984);
    }

    public void r(float f10) {
        if (this.f55788q == -1) {
            this.f55788q = k("blakish");
        }
        GLES20.glUniform1f(this.f55788q, f10);
    }

    public void s(float f10) {
        if (this.f55785n == -1) {
            this.f55785n = k("bright");
        }
        GLES20.glUniform1f(this.f55785n, f10);
    }

    public void t(float f10, float f11, float f12, float f13) {
        if (this.f55789r == -1) {
            this.f55789r = k("clrIndx");
        }
        GLES20.glUniform4f(this.f55789r, f11, f10, f12, f13);
    }

    public void u(float[] fArr) {
        if (this.f55787p == -1) {
            this.f55787p = k("clrMtrx");
        }
        GLES20.glUniformMatrix4fv(this.f55787p, 1, false, fArr, 0);
    }

    public void v(float f10) {
        if (this.f55786o == -1) {
            this.f55786o = k("gm");
        }
        GLES20.glUniform1f(this.f55786o, f10);
    }
}
