package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.models.IdentitySet;
import com.microsoft.graph.security.requests.CaseOperationCollectionPage;
import com.microsoft.graph.security.requests.EdiscoveryCustodianCollectionPage;
import com.microsoft.graph.security.requests.EdiscoveryNoncustodialDataSourceCollectionPage;
import com.microsoft.graph.security.requests.EdiscoveryReviewSetCollectionPage;
import com.microsoft.graph.security.requests.EdiscoveryReviewTagCollectionPage;
import com.microsoft.graph.security.requests.EdiscoverySearchCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EdiscoveryCase extends Case {
    @a
    @c(alternate = {"ClosedBy"}, value = "closedBy")

    /* renamed from: j  reason: collision with root package name */
    public IdentitySet f39514j;
    @a
    @c(alternate = {"ClosedDateTime"}, value = "closedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f39515k;
    @a
    @c(alternate = {"ExternalId"}, value = "externalId")

    /* renamed from: l  reason: collision with root package name */
    public String f39516l;
    @a
    @c(alternate = {"Custodians"}, value = "custodians")

    /* renamed from: m  reason: collision with root package name */
    public EdiscoveryCustodianCollectionPage f39517m;
    @a
    @c(alternate = {"NoncustodialDataSources"}, value = "noncustodialDataSources")

    /* renamed from: n  reason: collision with root package name */
    public EdiscoveryNoncustodialDataSourceCollectionPage f39518n;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: o  reason: collision with root package name */
    public CaseOperationCollectionPage f39519o;
    @a
    @c(alternate = {"ReviewSets"}, value = "reviewSets")

    /* renamed from: p  reason: collision with root package name */
    public EdiscoveryReviewSetCollectionPage f39520p;
    @a
    @c(alternate = {"Searches"}, value = "searches")

    /* renamed from: q  reason: collision with root package name */
    public EdiscoverySearchCollectionPage f39521q;
    @a
    @c(alternate = {"Settings"}, value = "settings")

    /* renamed from: r  reason: collision with root package name */
    public EdiscoveryCaseSettings f39522r;
    @a
    @c(alternate = {"Tags"}, value = BoxItem.FIELD_TAGS)

    /* renamed from: s  reason: collision with root package name */
    public EdiscoveryReviewTagCollectionPage f39523s;

    @Override // com.microsoft.graph.security.models.Case, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("custodians")) {
            this.f39517m = (EdiscoveryCustodianCollectionPage) g0Var.b(kVar.s("custodians"), EdiscoveryCustodianCollectionPage.class);
        }
        if (kVar.v("noncustodialDataSources")) {
            this.f39518n = (EdiscoveryNoncustodialDataSourceCollectionPage) g0Var.b(kVar.s("noncustodialDataSources"), EdiscoveryNoncustodialDataSourceCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f39519o = (CaseOperationCollectionPage) g0Var.b(kVar.s("operations"), CaseOperationCollectionPage.class);
        }
        if (kVar.v("reviewSets")) {
            this.f39520p = (EdiscoveryReviewSetCollectionPage) g0Var.b(kVar.s("reviewSets"), EdiscoveryReviewSetCollectionPage.class);
        }
        if (kVar.v("searches")) {
            this.f39521q = (EdiscoverySearchCollectionPage) g0Var.b(kVar.s("searches"), EdiscoverySearchCollectionPage.class);
        }
        if (kVar.v(BoxItem.FIELD_TAGS)) {
            this.f39523s = (EdiscoveryReviewTagCollectionPage) g0Var.b(kVar.s(BoxItem.FIELD_TAGS), EdiscoveryReviewTagCollectionPage.class);
        }
    }
}
