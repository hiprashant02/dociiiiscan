package com.microsoft.graph.externalconnectors.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.externalconnectors.requests.IdentityCollectionPage;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ExternalGroup extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f30506d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f30507e;
    @a
    @c(alternate = {"Members"}, value = "members")

    /* renamed from: f  reason: collision with root package name */
    public IdentityCollectionPage f30508f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("members")) {
            this.f30508f = (IdentityCollectionPage) g0Var.b(kVar.s("members"), IdentityCollectionPage.class);
        }
    }
}
