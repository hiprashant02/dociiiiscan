package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceConfigurationDeviceStatus extends Entity {
    @a
    @c(alternate = {"ComplianceGracePeriodExpirationDateTime"}, value = "complianceGracePeriodExpirationDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32991d;
    @a
    @c(alternate = {"DeviceDisplayName"}, value = "deviceDisplayName")

    /* renamed from: e  reason: collision with root package name */
    public String f32992e;
    @a
    @c(alternate = {"DeviceModel"}, value = b9.i.f23682l)

    /* renamed from: f  reason: collision with root package name */
    public String f32993f;
    @a
    @c(alternate = {"LastReportedDateTime"}, value = "lastReportedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f32994g;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: h  reason: collision with root package name */
    public ComplianceStatus f32995h;
    @a
    @c(alternate = {"UserName"}, value = "userName")

    /* renamed from: i  reason: collision with root package name */
    public String f32996i;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: j  reason: collision with root package name */
    public String f32997j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
