package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosUpdateDeviceStatus extends Entity {
    @a
    @c(alternate = {"ComplianceGracePeriodExpirationDateTime"}, value = "complianceGracePeriodExpirationDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f34289d;
    @a
    @c(alternate = {"DeviceDisplayName"}, value = "deviceDisplayName")

    /* renamed from: e  reason: collision with root package name */
    public String f34290e;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: f  reason: collision with root package name */
    public String f34291f;
    @a
    @c(alternate = {"DeviceModel"}, value = b9.i.f23682l)

    /* renamed from: g  reason: collision with root package name */
    public String f34292g;
    @a
    @c(alternate = {"InstallStatus"}, value = "installStatus")

    /* renamed from: h  reason: collision with root package name */
    public IosUpdatesInstallStatus f34293h;
    @a
    @c(alternate = {"LastReportedDateTime"}, value = "lastReportedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f34294i;
    @a
    @c(alternate = {"OsVersion"}, value = "osVersion")

    /* renamed from: j  reason: collision with root package name */
    public String f34295j;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: k  reason: collision with root package name */
    public ComplianceStatus f34296k;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: l  reason: collision with root package name */
    public String f34297l;
    @a
    @c(alternate = {"UserName"}, value = "userName")

    /* renamed from: m  reason: collision with root package name */
    public String f34298m;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: n  reason: collision with root package name */
    public String f34299n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
