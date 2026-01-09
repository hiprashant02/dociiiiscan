package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.RiskyUserHistoryItemCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RiskyUser extends Entity {
    @a
    @c(alternate = {"IsDeleted"}, value = "isDeleted")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f36549d;
    @a
    @c(alternate = {"IsProcessing"}, value = "isProcessing")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f36550e;
    @a
    @c(alternate = {"RiskDetail"}, value = "riskDetail")

    /* renamed from: f  reason: collision with root package name */
    public RiskDetail f36551f;
    @a
    @c(alternate = {"RiskLastUpdatedDateTime"}, value = "riskLastUpdatedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f36552g;
    @a
    @c(alternate = {"RiskLevel"}, value = "riskLevel")

    /* renamed from: h  reason: collision with root package name */
    public RiskLevel f36553h;
    @a
    @c(alternate = {"RiskState"}, value = "riskState")

    /* renamed from: i  reason: collision with root package name */
    public RiskState f36554i;
    @a
    @c(alternate = {"UserDisplayName"}, value = "userDisplayName")

    /* renamed from: j  reason: collision with root package name */
    public String f36555j;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: k  reason: collision with root package name */
    public String f36556k;
    @a
    @c(alternate = {"History"}, value = "history")

    /* renamed from: l  reason: collision with root package name */
    public RiskyUserHistoryItemCollectionPage f36557l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("history")) {
            this.f36557l = (RiskyUserHistoryItemCollectionPage) g0Var.b(kVar.s("history"), RiskyUserHistoryItemCollectionPage.class);
        }
    }
}
