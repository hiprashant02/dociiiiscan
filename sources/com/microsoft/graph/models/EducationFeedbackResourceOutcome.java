package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationFeedbackResourceOutcome extends EducationOutcome {
    @a
    @c(alternate = {"FeedbackResource"}, value = "feedbackResource")

    /* renamed from: f  reason: collision with root package name */
    public EducationResource f33481f;
    @a
    @c(alternate = {"ResourceStatus"}, value = "resourceStatus")

    /* renamed from: g  reason: collision with root package name */
    public EducationFeedbackResourceOutcomeStatus f33482g;

    @Override // com.microsoft.graph.models.EducationOutcome, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
