package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ScheduleInformation implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36660a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36661b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AvailabilityView"}, value = "availabilityView")

    /* renamed from: c  reason: collision with root package name */
    public String f36662c;
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: d  reason: collision with root package name */
    public FreeBusyError f36663d;
    @a
    @c(alternate = {"ScheduleId"}, value = "scheduleId")

    /* renamed from: e  reason: collision with root package name */
    public String f36664e;
    @a
    @c(alternate = {"ScheduleItems"}, value = "scheduleItems")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<ScheduleItem> f36665f;
    @a
    @c(alternate = {"WorkingHours"}, value = "workingHours")

    /* renamed from: g  reason: collision with root package name */
    public WorkingHours f36666g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36661b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
