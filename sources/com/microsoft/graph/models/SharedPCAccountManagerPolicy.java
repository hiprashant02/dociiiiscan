package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SharedPCAccountManagerPolicy implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37007a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37008b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AccountDeletionPolicy"}, value = "accountDeletionPolicy")

    /* renamed from: c  reason: collision with root package name */
    public SharedPCAccountDeletionPolicyType f37009c;
    @a
    @c(alternate = {"CacheAccountsAboveDiskFreePercentage"}, value = "cacheAccountsAboveDiskFreePercentage")

    /* renamed from: d  reason: collision with root package name */
    public Integer f37010d;
    @a
    @c(alternate = {"InactiveThresholdDays"}, value = "inactiveThresholdDays")

    /* renamed from: e  reason: collision with root package name */
    public Integer f37011e;
    @a
    @c(alternate = {"RemoveAccountsBelowDiskFreePercentage"}, value = "removeAccountsBelowDiskFreePercentage")

    /* renamed from: f  reason: collision with root package name */
    public Integer f37012f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37008b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
