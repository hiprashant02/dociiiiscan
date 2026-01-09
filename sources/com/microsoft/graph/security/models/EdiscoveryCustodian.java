package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.security.requests.SiteSourceCollectionPage;
import com.microsoft.graph.security.requests.UnifiedGroupSourceCollectionPage;
import com.microsoft.graph.security.requests.UserSourceCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EdiscoveryCustodian extends DataSourceContainer {
    @a
    @c(alternate = {"AcknowledgedDateTime"}, value = "acknowledgedDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f39527j;
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: k  reason: collision with root package name */
    public String f39528k;
    @a
    @c(alternate = {"LastIndexOperation"}, value = "lastIndexOperation")

    /* renamed from: l  reason: collision with root package name */
    public EdiscoveryIndexOperation f39529l;
    @a
    @c(alternate = {"SiteSources"}, value = "siteSources")

    /* renamed from: m  reason: collision with root package name */
    public SiteSourceCollectionPage f39530m;
    @a
    @c(alternate = {"UnifiedGroupSources"}, value = "unifiedGroupSources")

    /* renamed from: n  reason: collision with root package name */
    public UnifiedGroupSourceCollectionPage f39531n;
    @a
    @c(alternate = {"UserSources"}, value = "userSources")

    /* renamed from: o  reason: collision with root package name */
    public UserSourceCollectionPage f39532o;

    @Override // com.microsoft.graph.security.models.DataSourceContainer, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("siteSources")) {
            this.f39530m = (SiteSourceCollectionPage) g0Var.b(kVar.s("siteSources"), SiteSourceCollectionPage.class);
        }
        if (kVar.v("unifiedGroupSources")) {
            this.f39531n = (UnifiedGroupSourceCollectionPage) g0Var.b(kVar.s("unifiedGroupSources"), UnifiedGroupSourceCollectionPage.class);
        }
        if (kVar.v("userSources")) {
            this.f39532o = (UserSourceCollectionPage) g0Var.b(kVar.s("userSources"), UserSourceCollectionPage.class);
        }
    }
}
