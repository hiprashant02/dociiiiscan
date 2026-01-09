package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TraceRouteHop implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30455a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30456b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"HopCount"}, value = "hopCount")

    /* renamed from: c  reason: collision with root package name */
    public Integer f30457c;
    @a
    @c(alternate = {"IpAddress"}, value = "ipAddress")

    /* renamed from: d  reason: collision with root package name */
    public String f30458d;
    @a
    @c(alternate = {"RoundTripTime"}, value = "roundTripTime")

    /* renamed from: e  reason: collision with root package name */
    public Duration f30459e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30456b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
