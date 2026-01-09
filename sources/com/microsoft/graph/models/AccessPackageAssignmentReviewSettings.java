package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAssignmentReviewSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30824a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30825b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ExpirationBehavior"}, value = "expirationBehavior")

    /* renamed from: c  reason: collision with root package name */
    public AccessReviewExpirationBehavior f30826c;
    @a
    @c(alternate = {"FallbackReviewers"}, value = "fallbackReviewers")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<SubjectSet> f30827d;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f30828e;
    @a
    @c(alternate = {"IsRecommendationEnabled"}, value = "isRecommendationEnabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f30829f;
    @a
    @c(alternate = {"IsReviewerJustificationRequired"}, value = "isReviewerJustificationRequired")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f30830g;
    @a
    @c(alternate = {"IsSelfReview"}, value = "isSelfReview")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f30831h;
    @a
    @c(alternate = {"PrimaryReviewers"}, value = "primaryReviewers")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<SubjectSet> f30832i;
    @a
    @c(alternate = {"Schedule"}, value = "schedule")

    /* renamed from: j  reason: collision with root package name */
    public EntitlementManagementSchedule f30833j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30825b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
