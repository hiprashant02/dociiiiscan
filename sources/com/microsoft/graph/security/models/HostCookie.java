package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HostCookie extends Artifact {
    @a
    @c(alternate = {"Domain"}, value = b9.i.D)

    /* renamed from: d  reason: collision with root package name */
    public String f39643d;
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39644e;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f39645f;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: g  reason: collision with root package name */
    public String f39646g;
    @a
    @c(alternate = {"Host"}, value = "host")

    /* renamed from: h  reason: collision with root package name */
    public Host f39647h;

    @Override // com.microsoft.graph.security.models.Artifact, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
