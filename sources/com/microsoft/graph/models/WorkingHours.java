package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import jg.d;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkingHours implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39337a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39338b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DaysOfWeek"}, value = "daysOfWeek")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<DayOfWeek> f39339c;
    @a
    @c(alternate = {"EndTime"}, value = "endTime")

    /* renamed from: d  reason: collision with root package name */
    public d f39340d;
    @a
    @c(alternate = {"StartTime"}, value = "startTime")

    /* renamed from: e  reason: collision with root package name */
    public d f39341e;
    @a
    @c(alternate = {"TimeZone"}, value = "timeZone")

    /* renamed from: f  reason: collision with root package name */
    public TimeZoneBase f39342f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39338b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
