package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SimulationEventsContent implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37191a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37192b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CompromisedRate"}, value = "compromisedRate")

    /* renamed from: c  reason: collision with root package name */
    public Double f37193c;
    @a
    @c(alternate = {"Events"}, value = "events")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<SimulationEvent> f37194d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37192b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
