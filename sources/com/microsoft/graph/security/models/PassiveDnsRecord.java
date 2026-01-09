package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PassiveDnsRecord extends Artifact {
    @a
    @c(alternate = {"CollectedDateTime"}, value = "collectedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f39852d;
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39853e;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f39854f;
    @a
    @c(alternate = {"RecordType"}, value = "recordType")

    /* renamed from: g  reason: collision with root package name */
    public String f39855g;
    @a
    @c(alternate = {"Artifact"}, value = "artifact")

    /* renamed from: h  reason: collision with root package name */
    public Artifact f39856h;
    @a
    @c(alternate = {"ParentHost"}, value = "parentHost")

    /* renamed from: i  reason: collision with root package name */
    public Host f39857i;

    @Override // com.microsoft.graph.security.models.Artifact, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
