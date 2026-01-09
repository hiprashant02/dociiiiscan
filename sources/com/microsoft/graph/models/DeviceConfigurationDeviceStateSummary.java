package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceConfigurationDeviceStateSummary extends Entity {
    @a
    @c(alternate = {"CompliantDeviceCount"}, value = "compliantDeviceCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f32984d;
    @a
    @c(alternate = {"ConflictDeviceCount"}, value = "conflictDeviceCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f32985e;
    @a
    @c(alternate = {"ErrorDeviceCount"}, value = "errorDeviceCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f32986f;
    @a
    @c(alternate = {"NonCompliantDeviceCount"}, value = "nonCompliantDeviceCount")

    /* renamed from: g  reason: collision with root package name */
    public Integer f32987g;
    @a
    @c(alternate = {"NotApplicableDeviceCount"}, value = "notApplicableDeviceCount")

    /* renamed from: h  reason: collision with root package name */
    public Integer f32988h;
    @a
    @c(alternate = {"RemediatedDeviceCount"}, value = "remediatedDeviceCount")

    /* renamed from: i  reason: collision with root package name */
    public Integer f32989i;
    @a
    @c(alternate = {"UnknownDeviceCount"}, value = "unknownDeviceCount")

    /* renamed from: j  reason: collision with root package name */
    public Integer f32990j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
