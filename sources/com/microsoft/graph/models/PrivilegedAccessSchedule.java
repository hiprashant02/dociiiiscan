package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrivilegedAccessSchedule extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f36150d;
    @a
    @c(alternate = {"CreatedUsing"}, value = "createdUsing")

    /* renamed from: e  reason: collision with root package name */
    public String f36151e;
    @a
    @c(alternate = {"ModifiedDateTime"}, value = "modifiedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f36152f;
    @a
    @c(alternate = {"ScheduleInfo"}, value = "scheduleInfo")

    /* renamed from: g  reason: collision with root package name */
    public RequestSchedule f36153g;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: h  reason: collision with root package name */
    public String f36154h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
