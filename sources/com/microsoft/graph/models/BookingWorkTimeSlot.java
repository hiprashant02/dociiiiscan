package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import jg.d;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingWorkTimeSlot implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31886a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31887b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"EndTime"}, value = "endTime")

    /* renamed from: c  reason: collision with root package name */
    public d f31888c;
    @a
    @c(alternate = {"StartTime"}, value = "startTime")

    /* renamed from: d  reason: collision with root package name */
    public d f31889d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31887b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
