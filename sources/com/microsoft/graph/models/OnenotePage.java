package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OnenotePage extends OnenoteEntitySchemaObjectModel {
    @a
    @c(alternate = {"ContentUrl"}, value = "contentUrl")

    /* renamed from: f  reason: collision with root package name */
    public String f35331f;
    @a
    @c(alternate = {"CreatedByAppId"}, value = "createdByAppId")

    /* renamed from: g  reason: collision with root package name */
    public String f35332g;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f35333h;
    @a
    @c(alternate = {"Level"}, value = "level")

    /* renamed from: i  reason: collision with root package name */
    public Integer f35334i;
    @a
    @c(alternate = {"Links"}, value = "links")

    /* renamed from: j  reason: collision with root package name */
    public PageLinks f35335j;
    @a
    @c(alternate = {"Order"}, value = "order")

    /* renamed from: k  reason: collision with root package name */
    public Integer f35336k;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: l  reason: collision with root package name */
    public String f35337l;
    @a
    @c(alternate = {"UserTags"}, value = "userTags")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<String> f35338m;
    @a
    @c(alternate = {"ParentNotebook"}, value = "parentNotebook")

    /* renamed from: n  reason: collision with root package name */
    public Notebook f35339n;
    @a
    @c(alternate = {"ParentSection"}, value = "parentSection")

    /* renamed from: o  reason: collision with root package name */
    public OnenoteSection f35340o;

    @Override // com.microsoft.graph.models.OnenoteEntitySchemaObjectModel, com.microsoft.graph.models.OnenoteEntityBaseModel, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
