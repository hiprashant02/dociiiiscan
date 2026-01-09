package com.microsoft.graph.termstore.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.models.KeyValue;
import com.microsoft.graph.serializer.g0;
import com.microsoft.graph.termstore.requests.RelationCollectionPage;
import com.microsoft.graph.termstore.requests.TermCollectionPage;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Set extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f40129d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f40130e;
    @a
    @c(alternate = {"LocalizedNames"}, value = "localizedNames")

    /* renamed from: f  reason: collision with root package name */
    public List<LocalizedName> f40131f;
    @a
    @c(alternate = {"Properties"}, value = "properties")

    /* renamed from: g  reason: collision with root package name */
    public List<KeyValue> f40132g;
    @a
    @c(alternate = {"Children"}, value = "children")

    /* renamed from: h  reason: collision with root package name */
    public TermCollectionPage f40133h;
    @a
    @c(alternate = {"ParentGroup"}, value = "parentGroup")

    /* renamed from: i  reason: collision with root package name */
    public Group f40134i;
    @a
    @c(alternate = {"Relations"}, value = "relations")

    /* renamed from: j  reason: collision with root package name */
    public RelationCollectionPage f40135j;
    @a
    @c(alternate = {"Terms"}, value = "terms")

    /* renamed from: k  reason: collision with root package name */
    public TermCollectionPage f40136k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("children")) {
            this.f40133h = (TermCollectionPage) g0Var.b(kVar.s("children"), TermCollectionPage.class);
        }
        if (kVar.v("relations")) {
            this.f40135j = (RelationCollectionPage) g0Var.b(kVar.s("relations"), RelationCollectionPage.class);
        }
        if (kVar.v("terms")) {
            this.f40136k = (TermCollectionPage) g0Var.b(kVar.s("terms"), TermCollectionPage.class);
        }
    }
}
