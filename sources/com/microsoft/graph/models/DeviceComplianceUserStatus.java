package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceComplianceUserStatus extends Entity {
    @a
    @c(alternate = {"DevicesCount"}, value = "devicesCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f32960d;
    @a
    @c(alternate = {"LastReportedDateTime"}, value = "lastReportedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f32961e;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: f  reason: collision with root package name */
    public ComplianceStatus f32962f;
    @a
    @c(alternate = {"UserDisplayName"}, value = "userDisplayName")

    /* renamed from: g  reason: collision with root package name */
    public String f32963g;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: h  reason: collision with root package name */
    public String f32964h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
