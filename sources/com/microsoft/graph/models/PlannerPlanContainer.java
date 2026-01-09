package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerPlanContainer implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35798a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35799b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ContainerId"}, value = "containerId")

    /* renamed from: c  reason: collision with root package name */
    public String f35800c;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: d  reason: collision with root package name */
    public PlannerContainerType f35801d;
    @a
    @c(alternate = {"Url"}, value = "url")

    /* renamed from: e  reason: collision with root package name */
    public String f35802e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35799b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
