package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
/* loaded from: classes4.dex */
public final class v1 {

    /* renamed from: a  reason: collision with root package name */
    private final String f28022a;

    /* renamed from: b  reason: collision with root package name */
    private final List<NetworkSettings> f28023b;

    /* renamed from: c  reason: collision with root package name */
    private final rk f28024c;

    /* JADX WARN: Multi-variable type inference failed */
    public v1(String str, List<? extends NetworkSettings> providerList, rk publisherDataHolder) {
        kotlin.jvm.internal.r.g(providerList, "providerList");
        kotlin.jvm.internal.r.g(publisherDataHolder, "publisherDataHolder");
        this.f28022a = str;
        this.f28023b = providerList;
        this.f28024c = publisherDataHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ v1 a(v1 v1Var, String str, List list, rk rkVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = v1Var.f28022a;
        }
        if ((i10 & 2) != 0) {
            list = v1Var.f28023b;
        }
        if ((i10 & 4) != 0) {
            rkVar = v1Var.f28024c;
        }
        return v1Var.a(str, list, rkVar);
    }

    public final List<NetworkSettings> b() {
        return this.f28023b;
    }

    public final rk c() {
        return this.f28024c;
    }

    public final List<NetworkSettings> d() {
        return this.f28023b;
    }

    public final rk e() {
        return this.f28024c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        if (kotlin.jvm.internal.r.b(this.f28022a, v1Var.f28022a) && kotlin.jvm.internal.r.b(this.f28023b, v1Var.f28023b) && kotlin.jvm.internal.r.b(this.f28024c, v1Var.f28024c)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f28022a;
    }

    public int hashCode() {
        int hashCode;
        String str = this.f28022a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return (((hashCode * 31) + this.f28023b.hashCode()) * 31) + this.f28024c.hashCode();
    }

    public String toString() {
        return "AdUnitCommonData(userId=" + this.f28022a + ", providerList=" + this.f28023b + ", publisherDataHolder=" + this.f28024c + ')';
    }

    public final v1 a(String str, List<? extends NetworkSettings> providerList, rk publisherDataHolder) {
        kotlin.jvm.internal.r.g(providerList, "providerList");
        kotlin.jvm.internal.r.g(publisherDataHolder, "publisherDataHolder");
        return new v1(str, providerList, publisherDataHolder);
    }

    public final String a() {
        return this.f28022a;
    }
}
