package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ProfileCardPropertyCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PeopleAdminSettings extends Entity {
    @a
    @c(alternate = {"ProfileCardProperties"}, value = "profileCardProperties")

    /* renamed from: d  reason: collision with root package name */
    public ProfileCardPropertyCollectionPage f35613d;
    @a
    @c(alternate = {"Pronouns"}, value = "pronouns")

    /* renamed from: e  reason: collision with root package name */
    public PronounsSettings f35614e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("profileCardProperties")) {
            this.f35613d = (ProfileCardPropertyCollectionPage) g0Var.b(kVar.s("profileCardProperties"), ProfileCardPropertyCollectionPage.class);
        }
    }
}
