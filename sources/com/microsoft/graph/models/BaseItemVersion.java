package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BaseItemVersion extends Entity {
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f31754d;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f31755e;
    @a
    @c(alternate = {"Publication"}, value = "publication")

    /* renamed from: f  reason: collision with root package name */
    public PublicationFacet f31756f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
