package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerAssignment implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35731a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35732b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AssignedBy"}, value = "assignedBy")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f35733c;
    @a
    @c(alternate = {"AssignedDateTime"}, value = "assignedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f35734d;
    @a
    @c(alternate = {"OrderHint"}, value = "orderHint")

    /* renamed from: e  reason: collision with root package name */
    public String f35735e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35732b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
