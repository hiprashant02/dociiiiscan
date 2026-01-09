package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
import com.ironsource.b9;
/* compiled from: AdaptiveThresholdScriptP.java */
/* loaded from: classes2.dex */
abstract class b extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55746m;

    /* renamed from: n  reason: collision with root package name */
    private int f55747n;

    /* renamed from: o  reason: collision with root package name */
    private int f55748o;

    public b() {
        super(new c7.e(w4.D("YXR0cmlidXRlIHZlYzQgYV9Qb3M7DQphdHRyaWJ1dGUgdmVjNCBhX3RDb29yZDsNCg0KdmFyeWluZyBtZWRpdW1wIHZlYzIgdkNvb3JkOw0KDQp2b2lkIG1haW4oKSB7DQogICAgZ2xfUG9zaXRpb24gPSBhX1BvczsNCiAgICB2Q29vcmQgPSBhX3RDb29yZC54eTsNCn0=")), new c7.c(w4.D("cHJlY2lzaW9uIGhpZ2hwIGZsb2F0Ow0KDQoNCnVuaWZvcm0gc2FtcGxlcjJEIG1JbWc7DQp1bmlmb3JtIHNhbXBsZXIyRCBtSW1nMjsNCnVuaWZvcm0gaW50IHRyYW5zcGFyZW50Ow0KdmFyeWluZyBoaWdocCB2ZWMyIHZDb29yZDsNCg0Kdm9pZCBtYWluKCkNCnsNCiAgICAvL3ZhcnlpbmcgaGlnaHAgdmVjMiB0ZXh0dXJlQ29vcmRpbmF0ZTI7DQoNCiAgICBoaWdocCBmbG9hdCBibHVycmVkSW5wdXQgPSB0ZXh0dXJlMkQobUltZywgdkNvb3JkKS5yOw0KICAgIGhpZ2hwIGZsb2F0IGxvY2FsTHVtaW5hbmNlID0gdGV4dHVyZTJEKG1JbWcyLCB2Q29vcmQpLnI7DQogICAgaGlnaHAgZmxvYXQgdGhyZXNob2xkUmVzdWx0ID0gc21vb3Roc3RlcChibHVycmVkSW5wdXQqMC42LCBibHVycmVkSW5wdXQqMS4wLTAuMDIsIGxvY2FsTHVtaW5hbmNlKTsNCiAgICBnbF9GcmFnQ29sb3IgPSB2ZWM0KHZlYzModGhyZXNob2xkUmVzdWx0KSwgMS4wKTsNCg0KICAgIGlmKHRyYW5zcGFyZW50ID09IDEpew0KICAgICAgICB2ZWM0IHRleHR1cmVTYW1wbGUgPSBnbF9GcmFnQ29sb3I7Ly90ZXh0dXJlMkQobUltZywgdkNvb3JkKTsNCiAgICAgICAgbG93cCBmbG9hdCBncmF5c2NhbGVDb21wb25lbnQgPSB0ZXh0dXJlU2FtcGxlLngqKDEuMC8zLjApICsgdGV4dHVyZVNhbXBsZS55KigxLjAvMy4wKSArIHRleHR1cmVTYW1wbGUueiooMS4wLzMuMCk7DQogICAgICAgIGdsX0ZyYWdDb2xvciA9IHZlYzQoLjAsIC4wLCAuMCwgMS4wLWdyYXlzY2FsZUNvbXBvbmVudCk7DQogICAgfQ0KICAgIC8qdmVjMyBjb2wgPSBnbF9GcmFnQ29sb3IucmdiOw0KICAgIGZsb2F0IGEgPSAxLjAgLSBjb2wuciA7IC8vIG1ha2Ugd2hpdGUgdHJhbnNwYXJlbnQNCiAgICAvL2NvbC5yZ2IgPSAxLjAgLSBjb2wucmdiOyAvLyBpbnZlcnQgaWYgd2FudGVkDQogICAgZ2xfRnJhZ0NvbG9yID0gdmVjNChjb2wsIGEpOyovDQoNCg0KfQ0K")));
        this.f55746m = -1;
        this.f55747n = -1;
        this.f55748o = -1;
    }

    public void q(x6.a aVar) {
        if (this.f55747n == -1) {
            this.f55747n = k("mImg");
        }
        aVar.h(this.f55747n, 33985);
    }

    public void r(x6.a aVar) {
        if (this.f55746m == -1) {
            this.f55746m = k("mImg2");
        }
        aVar.h(this.f55746m, 33984);
    }

    public void s(int i10) {
        if (this.f55748o == -1) {
            this.f55748o = k(b9.h.T);
        }
        GLES20.glUniform1i(this.f55748o, i10);
    }
}
