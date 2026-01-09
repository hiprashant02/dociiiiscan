package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AvailabilityItem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31720a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31721b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: c  reason: collision with root package name */
    public DateTimeTimeZone f31722c;
    @a
    @c(alternate = {"ServiceId"}, value = "serviceId")

    /* renamed from: d  reason: collision with root package name */
    public String f31723d;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: e  reason: collision with root package name */
    public DateTimeTimeZone f31724e;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: f  reason: collision with root package name */
    public BookingsAvailabilityStatus f31725f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31721b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
