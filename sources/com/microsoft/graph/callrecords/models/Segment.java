package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Segment extends Entity {
    @a
    @c(alternate = {"Callee"}, value = "callee")

    /* renamed from: d  reason: collision with root package name */
    public Endpoint f30440d;
    @a
    @c(alternate = {"Caller"}, value = "caller")

    /* renamed from: e  reason: collision with root package name */
    public Endpoint f30441e;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f30442f;
    @a
    @c(alternate = {"FailureInfo"}, value = "failureInfo")

    /* renamed from: g  reason: collision with root package name */
    public FailureInfo f30443g;
    @a
    @c(alternate = {"Media"}, value = b9.h.I0)

    /* renamed from: h  reason: collision with root package name */
    public List<Media> f30444h;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f30445i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
