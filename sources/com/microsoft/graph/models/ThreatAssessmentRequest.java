package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ThreatAssessmentResultCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ThreatAssessmentRequest extends Entity {
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: d  reason: collision with root package name */
    public ThreatCategory f37780d;
    @a
    @c(alternate = {"ContentType"}, value = "contentType")

    /* renamed from: e  reason: collision with root package name */
    public ThreatAssessmentContentType f37781e;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: f  reason: collision with root package name */
    public IdentitySet f37782f;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f37783g;
    @a
    @c(alternate = {"ExpectedAssessment"}, value = "expectedAssessment")

    /* renamed from: h  reason: collision with root package name */
    public ThreatExpectedAssessment f37784h;
    @a
    @c(alternate = {"RequestSource"}, value = "requestSource")

    /* renamed from: i  reason: collision with root package name */
    public ThreatAssessmentRequestSource f37785i;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: j  reason: collision with root package name */
    public ThreatAssessmentStatus f37786j;
    @a
    @c(alternate = {"Results"}, value = "results")

    /* renamed from: k  reason: collision with root package name */
    public ThreatAssessmentResultCollectionPage f37787k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("results")) {
            this.f37787k = (ThreatAssessmentResultCollectionPage) g0Var.b(kVar.s("results"), ThreatAssessmentResultCollectionPage.class);
        }
    }
}
