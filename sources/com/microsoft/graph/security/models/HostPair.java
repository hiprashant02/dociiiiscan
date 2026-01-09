package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HostPair extends Entity {
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f39653d;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39654e;
    @a
    @c(alternate = {"LinkKind"}, value = "linkKind")

    /* renamed from: f  reason: collision with root package name */
    public String f39655f;
    @a
    @c(alternate = {"ChildHost"}, value = "childHost")

    /* renamed from: g  reason: collision with root package name */
    public Host f39656g;
    @a
    @c(alternate = {"ParentHost"}, value = "parentHost")

    /* renamed from: h  reason: collision with root package name */
    public Host f39657h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
