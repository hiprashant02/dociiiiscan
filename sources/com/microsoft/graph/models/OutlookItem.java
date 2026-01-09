package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OutlookItem extends Entity {
    @a
    @c(alternate = {"Categories"}, value = "categories")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f35499d;
    @a
    @c(alternate = {"ChangeKey"}, value = "changeKey")

    /* renamed from: e  reason: collision with root package name */
    public String f35500e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f35501f;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f35502g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
