package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.EducationGradingCategoryCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationAssignmentSettings extends Entity {
    @a
    @c(alternate = {"SubmissionAnimationDisabled"}, value = "submissionAnimationDisabled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f33442d;
    @a
    @c(alternate = {"GradingCategories"}, value = "gradingCategories")

    /* renamed from: e  reason: collision with root package name */
    public EducationGradingCategoryCollectionPage f33443e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("gradingCategories")) {
            this.f33443e = (EducationGradingCategoryCollectionPage) g0Var.b(kVar.s("gradingCategories"), EducationGradingCategoryCollectionPage.class);
        }
    }
}
