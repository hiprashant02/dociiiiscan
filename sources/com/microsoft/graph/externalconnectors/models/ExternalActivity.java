package com.microsoft.graph.externalconnectors.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ExternalActivity extends Entity {
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30491d;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: e  reason: collision with root package name */
    public ExternalActivityType f30492e;
    @a
    @c(alternate = {"PerformedBy"}, value = "performedBy")

    /* renamed from: f  reason: collision with root package name */
    public Identity f30493f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
