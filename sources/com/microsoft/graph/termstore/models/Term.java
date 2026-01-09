package com.microsoft.graph.termstore.models;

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
public class Term extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f40141d;
    @a
    @c(alternate = {"Descriptions"}, value = "descriptions")

    /* renamed from: e  reason: collision with root package name */
    public List<LocalizedDescription> f40142e;
    @a
    @c(alternate = {"Labels"}, value = "labels")

    /* renamed from: f  reason: collision with root package name */
    public List<LocalizedLabel> f40143f;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f40144g;
    @a
    @c(alternate = {"Properties"}, value = "properties")

    /* renamed from: h  reason: collision with root package name */
    public List<KeyValue> f40145h;
    @a
    @c(alternate = {"Children"}, value = "children")

    /* renamed from: i  reason: collision with root package name */
    public TermCollectionPage f40146i;
    @a
    @c(alternate = {"Relations"}, value = "relations")

    /* renamed from: j  reason: collision with root package name */
    public RelationCollectionPage f40147j;
    @a
    @c(alternate = {"Set"}, value = "set")

    /* renamed from: k  reason: collision with root package name */
    public Set f40148k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("children")) {
            this.f40146i = (TermCollectionPage) g0Var.b(kVar.s("children"), TermCollectionPage.class);
        }
        if (kVar.v("relations")) {
            this.f40147j = (RelationCollectionPage) g0Var.b(kVar.s("relations"), RelationCollectionPage.class);
        }
    }
}
