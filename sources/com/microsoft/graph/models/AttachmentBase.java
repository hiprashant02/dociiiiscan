package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttachmentBase extends Entity {
    @a
    @c(alternate = {"ContentType"}, value = "contentType")

    /* renamed from: d  reason: collision with root package name */
    public String f31451d;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f31452e;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: f  reason: collision with root package name */
    public String f31453f;
    @a
    @c(alternate = {"Size"}, value = "size")

    /* renamed from: g  reason: collision with root package name */
    public Integer f31454g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
