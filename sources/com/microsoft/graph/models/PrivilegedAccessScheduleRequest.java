package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrivilegedAccessScheduleRequest extends Request {
    @a
    @c(alternate = {"Action"}, value = "action")

    /* renamed from: j  reason: collision with root package name */
    public ScheduleRequestActions f36157j;
    @a
    @c(alternate = {"IsValidationOnly"}, value = "isValidationOnly")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f36158k;
    @a
    @c(alternate = {"Justification"}, value = "justification")

    /* renamed from: l  reason: collision with root package name */
    public String f36159l;
    @a
    @c(alternate = {"ScheduleInfo"}, value = "scheduleInfo")

    /* renamed from: m  reason: collision with root package name */
    public RequestSchedule f36160m;
    @a
    @c(alternate = {"TicketInfo"}, value = "ticketInfo")

    /* renamed from: n  reason: collision with root package name */
    public TicketInfo f36161n;

    @Override // com.microsoft.graph.models.Request, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
