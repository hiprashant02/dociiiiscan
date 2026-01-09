package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Attachment extends Entity {
    @a
    @c(alternate = {"ContentType"}, value = "contentType")

    /* renamed from: d  reason: collision with root package name */
    public String f31446d;
    @a
    @c(alternate = {"IsInline"}, value = "isInline")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f31447e;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f31448f;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: g  reason: collision with root package name */
    public String f31449g;
    @a
    @c(alternate = {"Size"}, value = "size")

    /* renamed from: h  reason: collision with root package name */
    public Integer f31450h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
