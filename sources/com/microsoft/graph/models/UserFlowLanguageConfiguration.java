package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.UserFlowLanguagePageCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserFlowLanguageConfiguration extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f38405d;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f38406e;
    @a
    @c(alternate = {"DefaultPages"}, value = "defaultPages")

    /* renamed from: f  reason: collision with root package name */
    public UserFlowLanguagePageCollectionPage f38407f;
    @a
    @c(alternate = {"OverridesPages"}, value = "overridesPages")

    /* renamed from: g  reason: collision with root package name */
    public UserFlowLanguagePageCollectionPage f38408g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("defaultPages")) {
            this.f38407f = (UserFlowLanguagePageCollectionPage) g0Var.b(kVar.s("defaultPages"), UserFlowLanguagePageCollectionPage.class);
        }
        if (kVar.v("overridesPages")) {
            this.f38408g = (UserFlowLanguagePageCollectionPage) g0Var.b(kVar.s("overridesPages"), UserFlowLanguagePageCollectionPage.class);
        }
    }
}
