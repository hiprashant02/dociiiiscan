package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EnrollmentTroubleshootingEvent extends DeviceManagementTroubleshootingEvent {
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: f  reason: collision with root package name */
    public String f33666f;
    @a
    @c(alternate = {"EnrollmentType"}, value = "enrollmentType")

    /* renamed from: g  reason: collision with root package name */
    public DeviceEnrollmentType f33667g;
    @a
    @c(alternate = {"FailureCategory"}, value = "failureCategory")

    /* renamed from: h  reason: collision with root package name */
    public DeviceEnrollmentFailureReason f33668h;
    @a
    @c(alternate = {"FailureReason"}, value = "failureReason")

    /* renamed from: i  reason: collision with root package name */
    public String f33669i;
    @a
    @c(alternate = {"ManagedDeviceIdentifier"}, value = "managedDeviceIdentifier")

    /* renamed from: j  reason: collision with root package name */
    public String f33670j;
    @a
    @c(alternate = {"OperatingSystem"}, value = "operatingSystem")

    /* renamed from: k  reason: collision with root package name */
    public String f33671k;
    @a
    @c(alternate = {"OsVersion"}, value = "osVersion")

    /* renamed from: l  reason: collision with root package name */
    public String f33672l;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: m  reason: collision with root package name */
    public String f33673m;

    @Override // com.microsoft.graph.models.DeviceManagementTroubleshootingEvent, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
