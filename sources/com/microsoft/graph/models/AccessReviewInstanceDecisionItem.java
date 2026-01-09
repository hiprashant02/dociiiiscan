package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.GovernanceInsightCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewInstanceDecisionItem extends Entity {
    @a
    @c(alternate = {"AccessReviewId"}, value = "accessReviewId")

    /* renamed from: d  reason: collision with root package name */
    public String f30956d;
    @a
    @c(alternate = {"AppliedBy"}, value = "appliedBy")

    /* renamed from: e  reason: collision with root package name */
    public UserIdentity f30957e;
    @a
    @c(alternate = {"AppliedDateTime"}, value = "appliedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f30958f;
    @a
    @c(alternate = {"ApplyResult"}, value = "applyResult")

    /* renamed from: g  reason: collision with root package name */
    public String f30959g;
    @a
    @c(alternate = {"Decision"}, value = "decision")

    /* renamed from: h  reason: collision with root package name */
    public String f30960h;
    @a
    @c(alternate = {"Justification"}, value = "justification")

    /* renamed from: i  reason: collision with root package name */
    public String f30961i;
    @a
    @c(alternate = {"Principal"}, value = "principal")

    /* renamed from: j  reason: collision with root package name */
    public Identity f30962j;
    @a
    @c(alternate = {"PrincipalLink"}, value = "principalLink")

    /* renamed from: k  reason: collision with root package name */
    public String f30963k;
    @a
    @c(alternate = {"Recommendation"}, value = "recommendation")

    /* renamed from: l  reason: collision with root package name */
    public String f30964l;
    @a
    @c(alternate = {"Resource"}, value = "resource")

    /* renamed from: m  reason: collision with root package name */
    public AccessReviewInstanceDecisionItemResource f30965m;
    @a
    @c(alternate = {"ResourceLink"}, value = "resourceLink")

    /* renamed from: n  reason: collision with root package name */
    public String f30966n;
    @a
    @c(alternate = {"ReviewedBy"}, value = "reviewedBy")

    /* renamed from: o  reason: collision with root package name */
    public UserIdentity f30967o;
    @a
    @c(alternate = {"ReviewedDateTime"}, value = "reviewedDateTime")

    /* renamed from: p  reason: collision with root package name */
    public OffsetDateTime f30968p;
    @a
    @c(alternate = {"Insights"}, value = "insights")

    /* renamed from: q  reason: collision with root package name */
    public GovernanceInsightCollectionPage f30969q;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("insights")) {
            this.f30969q = (GovernanceInsightCollectionPage) g0Var.b(kVar.s("insights"), GovernanceInsightCollectionPage.class);
        }
    }
}
