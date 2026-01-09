package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttackSimulationTrainingUserCoverage implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31493a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31494b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AttackSimulationUser"}, value = "attackSimulationUser")

    /* renamed from: c  reason: collision with root package name */
    public AttackSimulationUser f31495c;
    @a
    @c(alternate = {"UserTrainings"}, value = "userTrainings")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<UserTrainingStatusInfo> f31496d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31494b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
