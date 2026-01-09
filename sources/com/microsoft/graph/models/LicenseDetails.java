package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LicenseDetails extends Entity {
    @a
    @c(alternate = {"ServicePlans"}, value = "servicePlans")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<ServicePlanInfo> f34462d;
    @a
    @c(alternate = {"SkuId"}, value = "skuId")

    /* renamed from: e  reason: collision with root package name */
    public UUID f34463e;
    @a
    @c(alternate = {"SkuPartNumber"}, value = "skuPartNumber")

    /* renamed from: f  reason: collision with root package name */
    public String f34464f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
