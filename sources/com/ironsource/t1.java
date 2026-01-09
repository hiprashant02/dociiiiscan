package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class t1 {

    /* renamed from: a  reason: collision with root package name */
    private final p1 f27697a;

    /* renamed from: b  reason: collision with root package name */
    private final LevelPlayAdInfo f27698b;

    public t1(p1 adUnit, LevelPlayAdInfo levelPlayAdInfo) {
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        this.f27697a = adUnit;
        this.f27698b = levelPlayAdInfo;
    }

    public final p1 a() {
        return this.f27697a;
    }

    public final LevelPlayAdInfo b() {
        return this.f27698b;
    }

    public final LevelPlayAdInfo c() {
        return this.f27698b;
    }

    public final p1 d() {
        return this.f27697a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        if (kotlin.jvm.internal.r.b(this.f27697a, t1Var.f27697a) && kotlin.jvm.internal.r.b(this.f27698b, t1Var.f27698b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.f27697a.hashCode() * 31;
        LevelPlayAdInfo levelPlayAdInfo = this.f27698b;
        if (levelPlayAdInfo == null) {
            hashCode = 0;
        } else {
            hashCode = levelPlayAdInfo.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        return "AdUnitCallback(adUnit=" + this.f27697a + ", adInfo=" + this.f27698b + ')';
    }

    public /* synthetic */ t1(p1 p1Var, LevelPlayAdInfo levelPlayAdInfo, int i10, kotlin.jvm.internal.j jVar) {
        this(p1Var, (i10 & 2) != 0 ? null : levelPlayAdInfo);
    }

    public final t1 a(p1 adUnit, LevelPlayAdInfo levelPlayAdInfo) {
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        return new t1(adUnit, levelPlayAdInfo);
    }

    public static /* synthetic */ t1 a(t1 t1Var, p1 p1Var, LevelPlayAdInfo levelPlayAdInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            p1Var = t1Var.f27697a;
        }
        if ((i10 & 2) != 0) {
            levelPlayAdInfo = t1Var.f27698b;
        }
        return t1Var.a(p1Var, levelPlayAdInfo);
    }
}
