package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SimulationReportOverview implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37200a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37201b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"RecommendedActions"}, value = "recommendedActions")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<RecommendedAction> f37202c;
    @a
    @c(alternate = {"ResolvedTargetsCount"}, value = "resolvedTargetsCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f37203d;
    @a
    @c(alternate = {"SimulationEventsContent"}, value = "simulationEventsContent")

    /* renamed from: e  reason: collision with root package name */
    public SimulationEventsContent f37204e;
    @a
    @c(alternate = {"TrainingEventsContent"}, value = "trainingEventsContent")

    /* renamed from: f  reason: collision with root package name */
    public TrainingEventsContent f37205f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37201b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
