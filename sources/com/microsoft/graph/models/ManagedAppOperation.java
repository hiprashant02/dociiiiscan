package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedAppOperation extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f34705d;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f34706e;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: f  reason: collision with root package name */
    public String f34707f;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: g  reason: collision with root package name */
    public String f34708g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
