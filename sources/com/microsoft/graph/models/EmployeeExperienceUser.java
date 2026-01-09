package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.LearningCourseActivityCollectionPage;
import com.microsoft.graph.serializer.g0;
/* loaded from: classes4.dex */
public class EmployeeExperienceUser extends Entity {

    /* renamed from: d  reason: collision with root package name */
    public LearningCourseActivityCollectionPage f33633d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("learningCourseActivities")) {
            this.f33633d = (LearningCourseActivityCollectionPage) g0Var.b(kVar.s("learningCourseActivities"), LearningCourseActivityCollectionPage.class);
        }
    }
}
