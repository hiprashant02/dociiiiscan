package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.RiskyServicePrincipalHistoryItemCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RiskyServicePrincipal extends Entity {
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: d  reason: collision with root package name */
    public String f36537d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f36538e;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f36539f;
    @a
    @c(alternate = {"IsProcessing"}, value = "isProcessing")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f36540g;
    @a
    @c(alternate = {"RiskDetail"}, value = "riskDetail")

    /* renamed from: h  reason: collision with root package name */
    public RiskDetail f36541h;
    @a
    @c(alternate = {"RiskLastUpdatedDateTime"}, value = "riskLastUpdatedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f36542i;
    @a
    @c(alternate = {"RiskLevel"}, value = "riskLevel")

    /* renamed from: j  reason: collision with root package name */
    public RiskLevel f36543j;
    @a
    @c(alternate = {"RiskState"}, value = "riskState")

    /* renamed from: k  reason: collision with root package name */
    public RiskState f36544k;
    @a
    @c(alternate = {"ServicePrincipalType"}, value = "servicePrincipalType")

    /* renamed from: l  reason: collision with root package name */
    public String f36545l;
    @a
    @c(alternate = {"History"}, value = "history")

    /* renamed from: m  reason: collision with root package name */
    public RiskyServicePrincipalHistoryItemCollectionPage f36546m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("history")) {
            this.f36546m = (RiskyServicePrincipalHistoryItemCollectionPage) g0Var.b(kVar.s("history"), RiskyServicePrincipalHistoryItemCollectionPage.class);
        }
    }
}
