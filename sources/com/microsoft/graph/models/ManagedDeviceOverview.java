package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedDeviceOverview extends Entity {
    @a
    @c(alternate = {"DeviceExchangeAccessStateSummary"}, value = "deviceExchangeAccessStateSummary")

    /* renamed from: d  reason: collision with root package name */
    public DeviceExchangeAccessStateSummary f34830d;
    @a
    @c(alternate = {"DeviceOperatingSystemSummary"}, value = "deviceOperatingSystemSummary")

    /* renamed from: e  reason: collision with root package name */
    public DeviceOperatingSystemSummary f34831e;
    @a
    @c(alternate = {"DualEnrolledDeviceCount"}, value = "dualEnrolledDeviceCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f34832f;
    @a
    @c(alternate = {"EnrolledDeviceCount"}, value = "enrolledDeviceCount")

    /* renamed from: g  reason: collision with root package name */
    public Integer f34833g;
    @a
    @c(alternate = {"MdmEnrolledCount"}, value = "mdmEnrolledCount")

    /* renamed from: h  reason: collision with root package name */
    public Integer f34834h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
