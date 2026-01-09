package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SimulationEvent implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37187a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37188b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Count"}, value = "count")

    /* renamed from: c  reason: collision with root package name */
    public Integer f37189c;
    @a
    @c(alternate = {"EventName"}, value = b9.h.f23627j0)

    /* renamed from: d  reason: collision with root package name */
    public String f37190d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37188b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
