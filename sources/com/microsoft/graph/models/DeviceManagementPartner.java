package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceManagementPartner extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f33195d;
    @a
    @c(alternate = {"GroupsRequiringPartnerEnrollment"}, value = "groupsRequiringPartnerEnrollment")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<DeviceManagementPartnerAssignment> f33196e;
    @a
    @c(alternate = {"IsConfigured"}, value = "isConfigured")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f33197f;
    @a
    @c(alternate = {"LastHeartbeatDateTime"}, value = "lastHeartbeatDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f33198g;
    @a
    @c(alternate = {"PartnerAppType"}, value = "partnerAppType")

    /* renamed from: h  reason: collision with root package name */
    public DeviceManagementPartnerAppType f33199h;
    @a
    @c(alternate = {"PartnerState"}, value = "partnerState")

    /* renamed from: i  reason: collision with root package name */
    public DeviceManagementPartnerTenantState f33200i;
    @a
    @c(alternate = {"SingleTenantAppId"}, value = "singleTenantAppId")

    /* renamed from: j  reason: collision with root package name */
    public String f33201j;
    @a
    @c(alternate = {"WhenPartnerDevicesWillBeMarkedAsNonCompliantDateTime"}, value = "whenPartnerDevicesWillBeMarkedAsNonCompliantDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f33202k;
    @a
    @c(alternate = {"WhenPartnerDevicesWillBeRemovedDateTime"}, value = "whenPartnerDevicesWillBeRemovedDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f33203l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
