package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SubscribedSku extends Entity {
    @a
    @c(alternate = {"AccountId"}, value = "accountId")

    /* renamed from: d  reason: collision with root package name */
    public String f37358d;
    @a
    @c(alternate = {"AccountName"}, value = "accountName")

    /* renamed from: e  reason: collision with root package name */
    public String f37359e;
    @a
    @c(alternate = {"AppliesTo"}, value = "appliesTo")

    /* renamed from: f  reason: collision with root package name */
    public String f37360f;
    @a
    @c(alternate = {"CapabilityStatus"}, value = "capabilityStatus")

    /* renamed from: g  reason: collision with root package name */
    public String f37361g;
    @a
    @c(alternate = {"ConsumedUnits"}, value = "consumedUnits")

    /* renamed from: h  reason: collision with root package name */
    public Integer f37362h;
    @a
    @c(alternate = {"PrepaidUnits"}, value = "prepaidUnits")

    /* renamed from: i  reason: collision with root package name */
    public LicenseUnitsDetail f37363i;
    @a
    @c(alternate = {"ServicePlans"}, value = "servicePlans")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<ServicePlanInfo> f37364j;
    @a
    @c(alternate = {"SkuId"}, value = "skuId")

    /* renamed from: k  reason: collision with root package name */
    public UUID f37365k;
    @a
    @c(alternate = {"SkuPartNumber"}, value = "skuPartNumber")

    /* renamed from: l  reason: collision with root package name */
    public String f37366l;
    @a
    @c(alternate = {"SubscriptionIds"}, value = "subscriptionIds")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<String> f37367m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
