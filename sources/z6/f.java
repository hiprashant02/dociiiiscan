package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
/* compiled from: BoxBlurScriptP.java */
/* loaded from: classes2.dex */
abstract class f extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55759m;

    /* renamed from: n  reason: collision with root package name */
    private int f55760n;

    /* renamed from: o  reason: collision with root package name */
    private int f55761o;

    public f() {
        super(new c7.e(w4.D("YXR0cmlidXRlIHZlYzQgYV9Qb3M7DQphdHRyaWJ1dGUgdmVjMiBhX3RDb29yZDsNCg0KdW5pZm9ybSBmbG9hdCB0ZXhlbFdpZHRoT2Zmc2V0Ow0KdW5pZm9ybSBmbG9hdCB0ZXhlbEhlaWdodE9mZnNldDsNCnZhcnlpbmcgdmVjMiBjZW50ZXJUZXh0dXJlQ29vcmRpbmF0ZTsNCnZhcnlpbmcgdmVjMiBvbmVTdGVwTGVmdFRleHR1cmVDb29yZGluYXRlOw0KdmFyeWluZyB2ZWMyIHR3b1N0ZXBzTGVmdFRleHR1cmVDb29yZGluYXRlOw0KdmFyeWluZyB2ZWMyIG9uZVN0ZXBSaWdodFRleHR1cmVDb29yZGluYXRlOw0KdmFyeWluZyB2ZWMyIHR3b1N0ZXBzUmlnaHRUZXh0dXJlQ29vcmRpbmF0ZTsNCnZvaWQgbWFpbigpDQp7DQogICAgZ2xfUG9zaXRpb24gPSBhX1BvczsNCiAgICB2ZWMyIGZpcnN0T2Zmc2V0ID0gdmVjMigxLjUgKiB0ZXhlbFdpZHRoT2Zmc2V0LCAxLjUgKiB0ZXhlbEhlaWdodE9mZnNldCk7DQogICAgdmVjMiBzZWNvbmRPZmZzZXQgPSB2ZWMyKDMuNSAqIHRleGVsV2lkdGhPZmZzZXQsIDMuNSAqIHRleGVsSGVpZ2h0T2Zmc2V0KTsNCiAgICBjZW50ZXJUZXh0dXJlQ29vcmRpbmF0ZSA9IGFfdENvb3JkOw0KICAgIG9uZVN0ZXBMZWZ0VGV4dHVyZUNvb3JkaW5hdGUgPSBhX3RDb29yZCAtIGZpcnN0T2Zmc2V0Ow0KICAgIHR3b1N0ZXBzTGVmdFRleHR1cmVDb29yZGluYXRlID0gYV90Q29vcmQgLSBzZWNvbmRPZmZzZXQ7DQogICAgb25lU3RlcFJpZ2h0VGV4dHVyZUNvb3JkaW5hdGUgPSBhX3RDb29yZCArIGZpcnN0T2Zmc2V0Ow0KICAgIHR3b1N0ZXBzUmlnaHRUZXh0dXJlQ29vcmRpbmF0ZSA9IGFfdENvb3JkICsgc2Vjb25kT2Zmc2V0Ow0KfQ==")), new c7.c(w4.D("cHJlY2lzaW9uIGhpZ2hwIGZsb2F0Ow0KdW5pZm9ybSBzYW1wbGVyMkQgbUltZzsNCnZhcnlpbmcgdmVjMiBjZW50ZXJUZXh0dXJlQ29vcmRpbmF0ZTsNCnZhcnlpbmcgdmVjMiBvbmVTdGVwTGVmdFRleHR1cmVDb29yZGluYXRlOw0KdmFyeWluZyB2ZWMyIHR3b1N0ZXBzTGVmdFRleHR1cmVDb29yZGluYXRlOw0KdmFyeWluZyB2ZWMyIG9uZVN0ZXBSaWdodFRleHR1cmVDb29yZGluYXRlOw0KdmFyeWluZyB2ZWMyIHR3b1N0ZXBzUmlnaHRUZXh0dXJlQ29vcmRpbmF0ZTsNCnZvaWQgbWFpbigpDQp7DQogICAgbG93cCB2ZWM0IGZyYWdtZW50Q29sb3IgPSB0ZXh0dXJlMkQobUltZywgY2VudGVyVGV4dHVyZUNvb3JkaW5hdGUpICogMC4yOw0KICAgIGZyYWdtZW50Q29sb3IgKz0gdGV4dHVyZTJEKG1JbWcsIG9uZVN0ZXBMZWZ0VGV4dHVyZUNvb3JkaW5hdGUpICogMC4yOw0KICAgIGZyYWdtZW50Q29sb3IgKz0gdGV4dHVyZTJEKG1JbWcsIG9uZVN0ZXBSaWdodFRleHR1cmVDb29yZGluYXRlKSAqIDAuMjsNCiAgICBmcmFnbWVudENvbG9yICs9IHRleHR1cmUyRChtSW1nLCB0d29TdGVwc0xlZnRUZXh0dXJlQ29vcmRpbmF0ZSkgKiAwLjI7DQogICAgZnJhZ21lbnRDb2xvciArPSB0ZXh0dXJlMkQobUltZywgdHdvU3RlcHNSaWdodFRleHR1cmVDb29yZGluYXRlKSAqIDAuMjsNCiAgICBnbF9GcmFnQ29sb3IgPSBmcmFnbWVudENvbG9yOw0KfQ0K")));
        this.f55759m = -1;
        this.f55760n = -1;
        this.f55761o = -1;
    }

    public void q(x6.a aVar) {
        if (this.f55759m == -1) {
            this.f55759m = k("mImg");
        }
        aVar.h(this.f55759m, 33984);
    }

    public void r(float f10) {
        if (this.f55761o == -1) {
            this.f55761o = k("texelHeightOffset");
        }
        GLES20.glUniform1f(this.f55761o, f10);
    }

    public void s(float f10) {
        if (this.f55760n == -1) {
            this.f55760n = k("texelWidthOffset");
        }
        GLES20.glUniform1f(this.f55760n, f10);
    }
}
