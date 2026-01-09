package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttackSimulationSimulationUserCoverage implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31486a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31487b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AttackSimulationUser"}, value = "attackSimulationUser")

    /* renamed from: c  reason: collision with root package name */
    public AttackSimulationUser f31488c;
    @a
    @c(alternate = {"ClickCount"}, value = "clickCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f31489d;
    @a
    @c(alternate = {"CompromisedCount"}, value = "compromisedCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f31490e;
    @a
    @c(alternate = {"LatestSimulationDateTime"}, value = "latestSimulationDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f31491f;
    @a
    @c(alternate = {"SimulationCount"}, value = "simulationCount")

    /* renamed from: g  reason: collision with root package name */
    public Integer f31492g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31487b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
