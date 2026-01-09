package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationResponse;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RecurrencePattern implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36306a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36307b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DayOfMonth"}, value = "dayOfMonth")

    /* renamed from: c  reason: collision with root package name */
    public Integer f36308c;
    @a
    @c(alternate = {"DaysOfWeek"}, value = "daysOfWeek")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<DayOfWeek> f36309d;
    @a
    @c(alternate = {"FirstDayOfWeek"}, value = "firstDayOfWeek")

    /* renamed from: e  reason: collision with root package name */
    public DayOfWeek f36310e;
    @a
    @c(alternate = {"Index"}, value = "index")

    /* renamed from: f  reason: collision with root package name */
    public WeekIndex f36311f;
    @a
    @c(alternate = {"Interval"}, value = MicrosoftAuthorizationResponse.INTERVAL)

    /* renamed from: g  reason: collision with root package name */
    public Integer f36312g;
    @a
    @c(alternate = {"Month"}, value = "month")

    /* renamed from: h  reason: collision with root package name */
    public Integer f36313h;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: i  reason: collision with root package name */
    public RecurrencePatternType f36314i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36307b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
