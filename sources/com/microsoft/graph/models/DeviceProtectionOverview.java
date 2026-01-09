package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceProtectionOverview implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33229a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33230b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CleanDeviceCount"}, value = "cleanDeviceCount")

    /* renamed from: c  reason: collision with root package name */
    public Integer f33231c;
    @a
    @c(alternate = {"CriticalFailuresDeviceCount"}, value = "criticalFailuresDeviceCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f33232d;
    @a
    @c(alternate = {"InactiveThreatAgentDeviceCount"}, value = "inactiveThreatAgentDeviceCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f33233e;
    @a
    @c(alternate = {"PendingFullScanDeviceCount"}, value = "pendingFullScanDeviceCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f33234f;
    @a
    @c(alternate = {"PendingManualStepsDeviceCount"}, value = "pendingManualStepsDeviceCount")

    /* renamed from: g  reason: collision with root package name */
    public Integer f33235g;
    @a
    @c(alternate = {"PendingOfflineScanDeviceCount"}, value = "pendingOfflineScanDeviceCount")

    /* renamed from: h  reason: collision with root package name */
    public Integer f33236h;
    @a
    @c(alternate = {"PendingQuickScanDeviceCount"}, value = "pendingQuickScanDeviceCount")

    /* renamed from: i  reason: collision with root package name */
    public Integer f33237i;
    @a
    @c(alternate = {"PendingRestartDeviceCount"}, value = "pendingRestartDeviceCount")

    /* renamed from: j  reason: collision with root package name */
    public Integer f33238j;
    @a
    @c(alternate = {"PendingSignatureUpdateDeviceCount"}, value = "pendingSignatureUpdateDeviceCount")

    /* renamed from: k  reason: collision with root package name */
    public Integer f33239k;
    @a
    @c(alternate = {"TotalReportedDeviceCount"}, value = "totalReportedDeviceCount")

    /* renamed from: l  reason: collision with root package name */
    public Integer f33240l;
    @a
    @c(alternate = {"UnknownStateThreatAgentDeviceCount"}, value = "unknownStateThreatAgentDeviceCount")

    /* renamed from: m  reason: collision with root package name */
    public Integer f33241m;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33230b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
