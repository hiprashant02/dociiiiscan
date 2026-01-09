package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.security.requests.DataSourceCollectionPage;
import com.microsoft.graph.security.requests.EdiscoveryNoncustodialDataSourceCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EdiscoverySearch extends Search {
    @a
    @c(alternate = {"DataSourceScopes"}, value = "dataSourceScopes")

    /* renamed from: k  reason: collision with root package name */
    public EnumSet<DataSourceScopes> f39553k;
    @a
    @c(alternate = {"AdditionalSources"}, value = "additionalSources")

    /* renamed from: l  reason: collision with root package name */
    public DataSourceCollectionPage f39554l;
    @a
    @c(alternate = {"AddToReviewSetOperation"}, value = "addToReviewSetOperation")

    /* renamed from: m  reason: collision with root package name */
    public EdiscoveryAddToReviewSetOperation f39555m;

    /* renamed from: n  reason: collision with root package name */
    public DataSourceCollectionPage f39556n;
    @a
    @c(alternate = {"LastEstimateStatisticsOperation"}, value = "lastEstimateStatisticsOperation")

    /* renamed from: o  reason: collision with root package name */
    public EdiscoveryEstimateOperation f39557o;

    /* renamed from: p  reason: collision with root package name */
    public EdiscoveryNoncustodialDataSourceCollectionPage f39558p;

    @Override // com.microsoft.graph.security.models.Search, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("additionalSources")) {
            this.f39554l = (DataSourceCollectionPage) g0Var.b(kVar.s("additionalSources"), DataSourceCollectionPage.class);
        }
        if (kVar.v("custodianSources")) {
            this.f39556n = (DataSourceCollectionPage) g0Var.b(kVar.s("custodianSources"), DataSourceCollectionPage.class);
        }
        if (kVar.v("noncustodialSources")) {
            this.f39558p = (EdiscoveryNoncustodialDataSourceCollectionPage) g0Var.b(kVar.s("noncustodialSources"), EdiscoveryNoncustodialDataSourceCollectionPage.class);
        }
    }
}
