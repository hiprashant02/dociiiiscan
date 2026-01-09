package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OnPremisesProvisioningError implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35305a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35306b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: c  reason: collision with root package name */
    public String f35307c;
    @a
    @c(alternate = {"OccurredDateTime"}, value = "occurredDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f35308d;
    @a
    @c(alternate = {"PropertyCausingError"}, value = "propertyCausingError")

    /* renamed from: e  reason: collision with root package name */
    public String f35309e;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: f  reason: collision with root package name */
    public String f35310f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35306b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
