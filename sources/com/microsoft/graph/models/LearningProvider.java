package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.LearningContentCollectionPage;
import com.microsoft.graph.requests.LearningCourseActivityCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LearningProvider extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f34444d;
    @a
    @c(alternate = {"IsCourseActivitySyncEnabled"}, value = "isCourseActivitySyncEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f34445e;
    @a
    @c(alternate = {"LoginWebUrl"}, value = "loginWebUrl")

    /* renamed from: f  reason: collision with root package name */
    public String f34446f;
    @a
    @c(alternate = {"LongLogoWebUrlForDarkTheme"}, value = "longLogoWebUrlForDarkTheme")

    /* renamed from: g  reason: collision with root package name */
    public String f34447g;
    @a
    @c(alternate = {"LongLogoWebUrlForLightTheme"}, value = "longLogoWebUrlForLightTheme")

    /* renamed from: h  reason: collision with root package name */
    public String f34448h;
    @a
    @c(alternate = {"SquareLogoWebUrlForDarkTheme"}, value = "squareLogoWebUrlForDarkTheme")

    /* renamed from: i  reason: collision with root package name */
    public String f34449i;
    @a
    @c(alternate = {"SquareLogoWebUrlForLightTheme"}, value = "squareLogoWebUrlForLightTheme")

    /* renamed from: j  reason: collision with root package name */
    public String f34450j;
    @a
    @c(alternate = {"LearningContents"}, value = "learningContents")

    /* renamed from: k  reason: collision with root package name */
    public LearningContentCollectionPage f34451k;
    @a
    @c(alternate = {"LearningCourseActivities"}, value = "learningCourseActivities")

    /* renamed from: l  reason: collision with root package name */
    public LearningCourseActivityCollectionPage f34452l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("learningContents")) {
            this.f34451k = (LearningContentCollectionPage) g0Var.b(kVar.s("learningContents"), LearningContentCollectionPage.class);
        }
        if (kVar.v("learningCourseActivities")) {
            this.f34452l = (LearningCourseActivityCollectionPage) g0Var.b(kVar.s("learningCourseActivities"), LearningCourseActivityCollectionPage.class);
        }
    }
}
