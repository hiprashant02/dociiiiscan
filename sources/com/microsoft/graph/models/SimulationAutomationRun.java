package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SimulationAutomationRun extends Entity {
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f37183d;
    @a
    @c(alternate = {"SimulationId"}, value = "simulationId")

    /* renamed from: e  reason: collision with root package name */
    public String f37184e;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f37185f;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: g  reason: collision with root package name */
    public SimulationAutomationRunStatus f37186g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
