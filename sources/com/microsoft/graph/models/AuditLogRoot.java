package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DirectoryAuditCollectionPage;
import com.microsoft.graph.requests.ProvisioningObjectSummaryCollectionPage;
import com.microsoft.graph.requests.SignInCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuditLogRoot extends Entity {
    @a
    @c(alternate = {"DirectoryAudits"}, value = "directoryAudits")

    /* renamed from: d  reason: collision with root package name */
    public DirectoryAuditCollectionPage f31617d;
    @a
    @c(alternate = {"Provisioning"}, value = "provisioning")

    /* renamed from: e  reason: collision with root package name */
    public ProvisioningObjectSummaryCollectionPage f31618e;
    @a
    @c(alternate = {"SignIns"}, value = "signIns")

    /* renamed from: f  reason: collision with root package name */
    public SignInCollectionPage f31619f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("directoryAudits")) {
            this.f31617d = (DirectoryAuditCollectionPage) g0Var.b(kVar.s("directoryAudits"), DirectoryAuditCollectionPage.class);
        }
        if (kVar.v("provisioning")) {
            this.f31618e = (ProvisioningObjectSummaryCollectionPage) g0Var.b(kVar.s("provisioning"), ProvisioningObjectSummaryCollectionPage.class);
        }
        if (kVar.v("signIns")) {
            this.f31619f = (SignInCollectionPage) g0Var.b(kVar.s("signIns"), SignInCollectionPage.class);
        }
    }
}
