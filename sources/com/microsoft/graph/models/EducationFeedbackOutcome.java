package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationFeedbackOutcome extends EducationOutcome {
    @a
    @c(alternate = {"Feedback"}, value = "feedback")

    /* renamed from: f  reason: collision with root package name */
    public EducationFeedback f33479f;
    @a
    @c(alternate = {"PublishedFeedback"}, value = "publishedFeedback")

    /* renamed from: g  reason: collision with root package name */
    public EducationFeedback f33480g;

    @Override // com.microsoft.graph.models.EducationOutcome, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
