package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingWorkHours implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31882a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31883b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Day"}, value = "day")

    /* renamed from: c  reason: collision with root package name */
    public DayOfWeek f31884c;
    @a
    @c(alternate = {"TimeSlots"}, value = "timeSlots")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<BookingWorkTimeSlot> f31885d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31883b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
