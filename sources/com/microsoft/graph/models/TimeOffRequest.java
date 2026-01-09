package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TimeOffRequest extends ScheduleChangeRequest {
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: o  reason: collision with root package name */
    public OffsetDateTime f37818o;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: p  reason: collision with root package name */
    public OffsetDateTime f37819p;
    @a
    @c(alternate = {"TimeOffReasonId"}, value = "timeOffReasonId")

    /* renamed from: q  reason: collision with root package name */
    public String f37820q;

    @Override // com.microsoft.graph.models.ScheduleChangeRequest, com.microsoft.graph.models.ChangeTrackedEntity, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
