package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthoredNote extends Entity {
    @a
    @c(alternate = {"Author"}, value = "author")

    /* renamed from: d  reason: collision with root package name */
    public Identity f31692d;
    @a
    @c(alternate = {"Content"}, value = "content")

    /* renamed from: e  reason: collision with root package name */
    public ItemBody f31693e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f31694f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
