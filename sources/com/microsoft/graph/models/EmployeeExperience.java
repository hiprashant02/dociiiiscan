package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.LearningCourseActivityCollectionPage;
import com.microsoft.graph.requests.LearningProviderCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EmployeeExperience implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33629a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33630b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"LearningCourseActivities"}, value = "learningCourseActivities")

    /* renamed from: c  reason: collision with root package name */
    public LearningCourseActivityCollectionPage f33631c;
    @a
    @c(alternate = {"LearningProviders"}, value = "learningProviders")

    /* renamed from: d  reason: collision with root package name */
    public LearningProviderCollectionPage f33632d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33630b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("learningCourseActivities")) {
            this.f33631c = (LearningCourseActivityCollectionPage) g0Var.b(kVar.s("learningCourseActivities"), LearningCourseActivityCollectionPage.class);
        }
        if (kVar.v("learningProviders")) {
            this.f33632d = (LearningProviderCollectionPage) g0Var.b(kVar.s("learningProviders"), LearningProviderCollectionPage.class);
        }
    }
}
