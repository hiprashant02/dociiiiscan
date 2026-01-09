package com.cv.lufick.editor.docscannereditor.ext.external.executor.platform.newscrt.scrt;

import c7.c;
import com.cv.lufick.common.helper.w4;
import d7.e;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GDLShapeScriptP.java */
/* loaded from: classes2.dex */
public abstract class a extends e {

    /* renamed from: m  reason: collision with root package name */
    private int f14053m;

    public a() {
        super(new c7.e(w4.D("YXR0cmlidXRlIHZlYzQgYV9Qb3M7DQphdHRyaWJ1dGUgdmVjNCBhX3RDb29yZDsNCg0KdmFyeWluZyBtZWRpdW1wIHZlYzIgdkNvb3JkOw0KDQp2b2lkIG1haW4oKSB7DQogICAgZ2xfUG9zaXRpb24gPSBhX1BvczsNCiAgICB2Q29vcmQgPSBhX3RDb29yZC54eTsNCn0NCg==")), new c(w4.D("cHJlY2lzaW9uIG1lZGl1bXAgZmxvYXQ7DQoNCnZhcnlpbmcgbWVkaXVtcCB2ZWMyIHZDb29yZDsNCnVuaWZvcm0gbWVkaXVtcCBfSU1HMkQgbUltZzsNCg0Kdm9pZCBtYWluKCkgew0KICAgIHZlYzQgY29sb3IgPSB0ZXh0dXJlMkQobUltZywgdkNvb3JkKTsNCiAgICBnbF9GcmFnQ29sb3IgPSBjb2xvcjsNCn0=")));
        this.f14053m = -1;
    }

    public void q(x6.a aVar) {
        if (this.f14053m == -1) {
            this.f14053m = k("mImg");
        }
        aVar.h(this.f14053m, 33984);
    }
}
