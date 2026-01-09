package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationRubricOutcome extends EducationOutcome {
    @a
    @c(alternate = {"PublishedRubricQualityFeedback"}, value = "publishedRubricQualityFeedback")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<RubricQualityFeedbackModel> f33526f;
    @a
    @c(alternate = {"PublishedRubricQualitySelectedLevels"}, value = "publishedRubricQualitySelectedLevels")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<RubricQualitySelectedColumnModel> f33527g;
    @a
    @c(alternate = {"RubricQualityFeedback"}, value = "rubricQualityFeedback")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<RubricQualityFeedbackModel> f33528h;
    @a
    @c(alternate = {"RubricQualitySelectedLevels"}, value = "rubricQualitySelectedLevels")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<RubricQualitySelectedColumnModel> f33529i;

    @Override // com.microsoft.graph.models.EducationOutcome, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
