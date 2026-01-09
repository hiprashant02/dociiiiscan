package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceManagementTroubleshootingEvent extends Entity {
    @a
    @c(alternate = {"CorrelationId"}, value = "correlationId")

    /* renamed from: d  reason: collision with root package name */
    public String f33213d;
    @a
    @c(alternate = {"EventDateTime"}, value = "eventDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f33214e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
