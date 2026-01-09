package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.RiskDetectionCollectionPage;
import com.microsoft.graph.requests.RiskyServicePrincipalCollectionPage;
import com.microsoft.graph.requests.RiskyUserCollectionPage;
import com.microsoft.graph.requests.ServicePrincipalRiskDetectionCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IdentityProtectionRoot implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33975a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33976b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"RiskDetections"}, value = "riskDetections")

    /* renamed from: c  reason: collision with root package name */
    public RiskDetectionCollectionPage f33977c;
    @a
    @c(alternate = {"RiskyServicePrincipals"}, value = "riskyServicePrincipals")

    /* renamed from: d  reason: collision with root package name */
    public RiskyServicePrincipalCollectionPage f33978d;
    @a
    @c(alternate = {"RiskyUsers"}, value = "riskyUsers")

    /* renamed from: e  reason: collision with root package name */
    public RiskyUserCollectionPage f33979e;
    @a
    @c(alternate = {"ServicePrincipalRiskDetections"}, value = "servicePrincipalRiskDetections")

    /* renamed from: f  reason: collision with root package name */
    public ServicePrincipalRiskDetectionCollectionPage f33980f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33976b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("riskDetections")) {
            this.f33977c = (RiskDetectionCollectionPage) g0Var.b(kVar.s("riskDetections"), RiskDetectionCollectionPage.class);
        }
        if (kVar.v("riskyServicePrincipals")) {
            this.f33978d = (RiskyServicePrincipalCollectionPage) g0Var.b(kVar.s("riskyServicePrincipals"), RiskyServicePrincipalCollectionPage.class);
        }
        if (kVar.v("riskyUsers")) {
            this.f33979e = (RiskyUserCollectionPage) g0Var.b(kVar.s("riskyUsers"), RiskyUserCollectionPage.class);
        }
        if (kVar.v("servicePrincipalRiskDetections")) {
            this.f33980f = (ServicePrincipalRiskDetectionCollectionPage) g0Var.b(kVar.s("servicePrincipalRiskDetections"), ServicePrincipalRiskDetectionCollectionPage.class);
        }
    }
}
