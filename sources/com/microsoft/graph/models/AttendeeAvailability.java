package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttendeeAvailability implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31514a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31515b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Attendee"}, value = "attendee")

    /* renamed from: c  reason: collision with root package name */
    public AttendeeBase f31516c;
    @a
    @c(alternate = {"Availability"}, value = "availability")

    /* renamed from: d  reason: collision with root package name */
    public FreeBusyStatus f31517d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31515b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
