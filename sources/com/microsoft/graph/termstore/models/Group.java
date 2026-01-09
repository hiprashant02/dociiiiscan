package com.microsoft.graph.termstore.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import com.microsoft.graph.termstore.requests.SetCollectionPage;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Group extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f40106d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f40107e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f40108f;
    @a
    @c(alternate = {"ParentSiteId"}, value = "parentSiteId")

    /* renamed from: g  reason: collision with root package name */
    public String f40109g;
    @a
    @c(alternate = {"Scope"}, value = "scope")

    /* renamed from: h  reason: collision with root package name */
    public TermGroupScope f40110h;
    @a
    @c(alternate = {"Sets"}, value = "sets")

    /* renamed from: i  reason: collision with root package name */
    public SetCollectionPage f40111i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("sets")) {
            this.f40111i = (SetCollectionPage) g0Var.b(kVar.s("sets"), SetCollectionPage.class);
        }
    }
}
