package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttackSimulationRepeatOffender implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31474a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31475b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AttackSimulationUser"}, value = "attackSimulationUser")

    /* renamed from: c  reason: collision with root package name */
    public AttackSimulationUser f31476c;
    @a
    @c(alternate = {"RepeatOffenceCount"}, value = "repeatOffenceCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f31477d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31475b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
