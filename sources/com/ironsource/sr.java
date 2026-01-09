package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.List;
/* loaded from: classes4.dex */
public final class sr {

    /* renamed from: a  reason: collision with root package name */
    private final String f27647a;

    /* renamed from: b  reason: collision with root package name */
    private final String f27648b;

    /* renamed from: c  reason: collision with root package name */
    private final List<IronSource.AD_UNIT> f27649c;

    public sr(String appKey, String str, List<IronSource.AD_UNIT> legacyAdFormats) {
        kotlin.jvm.internal.r.g(appKey, "appKey");
        kotlin.jvm.internal.r.g(legacyAdFormats, "legacyAdFormats");
        this.f27647a = appKey;
        this.f27648b = str;
        this.f27649c = legacyAdFormats;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ sr a(sr srVar, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = srVar.f27647a;
        }
        if ((i10 & 2) != 0) {
            str2 = srVar.f27648b;
        }
        if ((i10 & 4) != 0) {
            list = srVar.f27649c;
        }
        return srVar.a(str, str2, list);
    }

    public final String b() {
        return this.f27648b;
    }

    public final List<IronSource.AD_UNIT> c() {
        return this.f27649c;
    }

    public final String d() {
        return this.f27647a;
    }

    public final List<IronSource.AD_UNIT> e() {
        return this.f27649c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr)) {
            return false;
        }
        sr srVar = (sr) obj;
        if (kotlin.jvm.internal.r.b(this.f27647a, srVar.f27647a) && kotlin.jvm.internal.r.b(this.f27648b, srVar.f27648b) && kotlin.jvm.internal.r.b(this.f27649c, srVar.f27649c)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f27648b;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.f27647a.hashCode() * 31;
        String str = this.f27648b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return ((hashCode2 + hashCode) * 31) + this.f27649c.hashCode();
    }

    public String toString() {
        return "SdkInitRequest(appKey=" + this.f27647a + ", userId=" + this.f27648b + ", legacyAdFormats=" + this.f27649c + ')';
    }

    public /* synthetic */ sr(String str, String str2, List list, int i10, kotlin.jvm.internal.j jVar) {
        this(str, (i10 & 2) != 0 ? null : str2, list);
    }

    public final sr a(String appKey, String str, List<IronSource.AD_UNIT> legacyAdFormats) {
        kotlin.jvm.internal.r.g(appKey, "appKey");
        kotlin.jvm.internal.r.g(legacyAdFormats, "legacyAdFormats");
        return new sr(appKey, str, legacyAdFormats);
    }

    public final String a() {
        return this.f27647a;
    }

    public final void a(List<? extends IronSource.AD_UNIT> adFormats) {
        kotlin.jvm.internal.r.g(adFormats, "adFormats");
        this.f27649c.clear();
        this.f27649c.addAll(adFormats);
    }
}
