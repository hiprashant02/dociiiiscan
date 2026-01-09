package z6;

import android.opengl.GLES20;
import com.cv.lufick.common.helper.w4;
/* compiled from: GDLSketch2ScriptP.java */
/* loaded from: classes2.dex */
abstract class d0 extends d7.e {

    /* renamed from: m  reason: collision with root package name */
    private int f55756m;

    /* renamed from: n  reason: collision with root package name */
    private int f55757n;

    /* renamed from: o  reason: collision with root package name */
    private int f55758o;

    public d0() {
        super(new c7.e(w4.D("YXR0cmlidXRlIHZlYzQgYV9Qb3M7DQphdHRyaWJ1dGUgdmVjNCBhX3RDb29yZDsNCg0KdmFyeWluZyBtZWRpdW1wIHZlYzIgdkNvb3JkOw0KDQp2b2lkIG1haW4oKSB7DQogICAgZ2xfUG9zaXRpb24gPSBhX1BvczsNCiAgICB2Q29vcmQgPSBhX3RDb29yZC54eTsNCn0NCg==")), new c7.c(w4.D("cHJlY2lzaW9uIGhpZ2hwIGZsb2F0Ow0KdmFyeWluZyBoaWdocCB2ZWMyIHZDb29yZDsNCnVuaWZvcm0gc2FtcGxlcjJEIG1JbWc7DQp1bmlmb3JtIHZlYzIgc2luZ2xlU3RlcE9mZnNldDsNCnVuaWZvcm0gZmxvYXQgc3RyZW5ndGg7DQoNCmNvbnN0IGhpZ2hwIHZlYzMgVyA9IHZlYzMoMC4yOTksMC41ODcsMC4xMTQpOw0KDQoNCnZvaWQgbWFpbigpIHsNCiAJZmxvYXQgdGhyZXNob2xkID0gMC4wOw0KIAkvL3BpYzENCiAJdmVjNCBvcmFsQ29sb3IgPSB0ZXh0dXJlMkQobUltZywgdkNvb3JkKTsNCg0KIAkvL3BpYzINCiAJdmVjMyBtYXhWYWx1ZSA9IHZlYzMoMC4sMC4sMC4pOw0KDQogCWZvcihpbnQgaSA9IC0yOyBpPD0yOyBpKyspDQogCXsNCiAJCWZvcihpbnQgaiA9IC0yOyBqPD0yOyBqKyspDQogCQl7DQogCQkJdmVjNCB0ZW1wQ29sb3IgPSB0ZXh0dXJlMkQobUltZywgdkNvb3JkK3NpbmdsZVN0ZXBPZmZzZXQqdmVjMihpLGopKTsNCiAJCQltYXhWYWx1ZS5yID0gbWF4KG1heFZhbHVlLnIsdGVtcENvbG9yLnIpOw0KIAkJCW1heFZhbHVlLmcgPSBtYXgobWF4VmFsdWUuZyx0ZW1wQ29sb3IuZyk7DQogCQkJbWF4VmFsdWUuYiA9IG1heChtYXhWYWx1ZS5iLHRlbXBDb2xvci5iKTsNCiAJCQl0aHJlc2hvbGQgKz0gZG90KHRlbXBDb2xvci5yZ2IsIFcpOw0KIAkJfQ0KIAl9DQogCS8vcGljMw0KIAlmbG9hdCBncmF5MSA9IGRvdChvcmFsQ29sb3IucmdiLCBXKTsNCg0KIAkvL3BpYzQNCiAJZmxvYXQgZ3JheTIgPSBkb3QobWF4VmFsdWUsIFcpOw0KDQogCS8vcGljNQ0KIAlmbG9hdCBjb250b3VyID0gZ3JheTEgLyBncmF5MjsNCg0KIAl0aHJlc2hvbGQgPSB0aHJlc2hvbGQgLyAyNS47DQogCWZsb2F0IGFscGhhID0gbWF4KHN0cmVuZ3RoLGdyYXkxPnRocmVzaG9sZD8xLjA6KGdyYXkxL3RocmVzaG9sZCkpOw0KDQogCWZsb2F0IHJlc3VsdCA9IGNvbnRvdXIgKiBhbHBoYSArICgxLjAtYWxwaGEpKmdyYXkxOw0KDQogCWdsX0ZyYWdDb2xvciA9IHZlYzQodmVjMyhyZXN1bHQscmVzdWx0LHJlc3VsdCksIG9yYWxDb2xvci53KTsNCn0=")));
        this.f55756m = -1;
        this.f55757n = -1;
        this.f55758o = -1;
    }

    public void q(x6.a aVar) {
        if (this.f55757n == -1) {
            this.f55757n = k("mImg");
        }
        aVar.h(this.f55757n, 33984);
    }

    public void r(float f10, float f11) {
        if (this.f55758o == -1) {
            this.f55758o = k("singleStepOffset");
        }
        GLES20.glUniform2f(this.f55758o, f10, f11);
    }

    public void s(float f10) {
        if (this.f55756m == -1) {
            this.f55756m = k("strength");
        }
        GLES20.glUniform1f(this.f55756m, f10);
    }
}
