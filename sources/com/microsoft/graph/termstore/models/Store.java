package com.microsoft.graph.termstore.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import com.microsoft.graph.termstore.requests.GroupCollectionPage;
import com.microsoft.graph.termstore.requests.SetCollectionPage;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Store extends Entity {
    @a
    @c(alternate = {"DefaultLanguageTag"}, value = "defaultLanguageTag")

    /* renamed from: d  reason: collision with root package name */
    public String f40137d;
    @a
    @c(alternate = {"LanguageTags"}, value = "languageTags")

    /* renamed from: e  reason: collision with root package name */
    public List<String> f40138e;
    @a
    @c(alternate = {"Groups"}, value = "groups")

    /* renamed from: f  reason: collision with root package name */
    public GroupCollectionPage f40139f;
    @a
    @c(alternate = {"Sets"}, value = "sets")

    /* renamed from: g  reason: collision with root package name */
    public SetCollectionPage f40140g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("groups")) {
            this.f40139f = (GroupCollectionPage) g0Var.b(kVar.s("groups"), GroupCollectionPage.class);
        }
        if (kVar.v("sets")) {
            this.f40140g = (SetCollectionPage) g0Var.b(kVar.s("sets"), SetCollectionPage.class);
        }
    }
}
