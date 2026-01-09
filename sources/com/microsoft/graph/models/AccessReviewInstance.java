package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AccessReviewInstanceDecisionItemCollectionPage;
import com.microsoft.graph.requests.AccessReviewReviewerCollectionPage;
import com.microsoft.graph.requests.AccessReviewStageCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewInstance extends Entity {
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30947d;
    @a
    @c(alternate = {"FallbackReviewers"}, value = "fallbackReviewers")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<AccessReviewReviewerScope> f30948e;
    @a
    @c(alternate = {"Reviewers"}, value = "reviewers")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AccessReviewReviewerScope> f30949f;
    @a
    @c(alternate = {"Scope"}, value = "scope")

    /* renamed from: g  reason: collision with root package name */
    public AccessReviewScope f30950g;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f30951h;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: i  reason: collision with root package name */
    public String f30952i;
    @a
    @c(alternate = {"ContactedReviewers"}, value = "contactedReviewers")

    /* renamed from: j  reason: collision with root package name */
    public AccessReviewReviewerCollectionPage f30953j;
    @a
    @c(alternate = {"Decisions"}, value = "decisions")

    /* renamed from: k  reason: collision with root package name */
    public AccessReviewInstanceDecisionItemCollectionPage f30954k;
    @a
    @c(alternate = {"Stages"}, value = "stages")

    /* renamed from: l  reason: collision with root package name */
    public AccessReviewStageCollectionPage f30955l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("contactedReviewers")) {
            this.f30953j = (AccessReviewReviewerCollectionPage) g0Var.b(kVar.s("contactedReviewers"), AccessReviewReviewerCollectionPage.class);
        }
        if (kVar.v("decisions")) {
            this.f30954k = (AccessReviewInstanceDecisionItemCollectionPage) g0Var.b(kVar.s("decisions"), AccessReviewInstanceDecisionItemCollectionPage.class);
        }
        if (kVar.v("stages")) {
            this.f30955l = (AccessReviewStageCollectionPage) g0Var.b(kVar.s("stages"), AccessReviewStageCollectionPage.class);
        }
    }
}
