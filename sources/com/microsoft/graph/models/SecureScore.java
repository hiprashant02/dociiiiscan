package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SecureScore extends Entity {
    @a
    @c(alternate = {"ActiveUserCount"}, value = "activeUserCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f36765d;
    @a
    @c(alternate = {"AverageComparativeScores"}, value = "averageComparativeScores")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<AverageComparativeScore> f36766e;
    @a
    @c(alternate = {"AzureTenantId"}, value = "azureTenantId")

    /* renamed from: f  reason: collision with root package name */
    public String f36767f;
    @a
    @c(alternate = {"ControlScores"}, value = "controlScores")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<ControlScore> f36768g;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f36769h;
    @a
    @c(alternate = {"CurrentScore"}, value = "currentScore")

    /* renamed from: i  reason: collision with root package name */
    public Double f36770i;
    @a
    @c(alternate = {"EnabledServices"}, value = "enabledServices")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<String> f36771j;
    @a
    @c(alternate = {"LicensedUserCount"}, value = "licensedUserCount")

    /* renamed from: k  reason: collision with root package name */
    public Integer f36772k;
    @a
    @c(alternate = {"MaxScore"}, value = "maxScore")

    /* renamed from: l  reason: collision with root package name */
    public Double f36773l;
    @a
    @c(alternate = {"VendorInformation"}, value = "vendorInformation")

    /* renamed from: m  reason: collision with root package name */
    public SecurityVendorInformation f36774m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
