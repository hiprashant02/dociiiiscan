package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AccessReviewInstanceDecisionItemCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewStage extends Entity {
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f31035d;
    @a
    @c(alternate = {"FallbackReviewers"}, value = "fallbackReviewers")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<AccessReviewReviewerScope> f31036e;
    @a
    @c(alternate = {"Reviewers"}, value = "reviewers")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AccessReviewReviewerScope> f31037f;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f31038g;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: h  reason: collision with root package name */
    public String f31039h;
    @a
    @c(alternate = {"Decisions"}, value = "decisions")

    /* renamed from: i  reason: collision with root package name */
    public AccessReviewInstanceDecisionItemCollectionPage f31040i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("decisions")) {
            this.f31040i = (AccessReviewInstanceDecisionItemCollectionPage) g0Var.b(kVar.s("decisions"), AccessReviewInstanceDecisionItemCollectionPage.class);
        }
    }
}
