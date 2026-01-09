package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class StaffAvailabilityItem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37274a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37275b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AvailabilityItems"}, value = "availabilityItems")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<AvailabilityItem> f37276c;
    @a
    @c(alternate = {"StaffId"}, value = "staffId")

    /* renamed from: d  reason: collision with root package name */
    public String f37277d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37275b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
