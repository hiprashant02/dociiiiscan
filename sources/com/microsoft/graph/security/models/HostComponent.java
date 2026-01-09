package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HostComponent extends Artifact {
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: d  reason: collision with root package name */
    public String f39637d;
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39638e;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f39639f;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: g  reason: collision with root package name */
    public String f39640g;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: h  reason: collision with root package name */
    public String f39641h;
    @a
    @c(alternate = {"Host"}, value = "host")

    /* renamed from: i  reason: collision with root package name */
    public Host f39642i;

    @Override // com.microsoft.graph.security.models.Artifact, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
