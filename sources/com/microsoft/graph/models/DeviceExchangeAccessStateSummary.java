package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceExchangeAccessStateSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33070a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33071b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowedDeviceCount"}, value = "allowedDeviceCount")

    /* renamed from: c  reason: collision with root package name */
    public Integer f33072c;
    @a
    @c(alternate = {"BlockedDeviceCount"}, value = "blockedDeviceCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f33073d;
    @a
    @c(alternate = {"QuarantinedDeviceCount"}, value = "quarantinedDeviceCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f33074e;
    @a
    @c(alternate = {"UnavailableDeviceCount"}, value = "unavailableDeviceCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f33075f;
    @a
    @c(alternate = {"UnknownDeviceCount"}, value = "unknownDeviceCount")

    /* renamed from: g  reason: collision with root package name */
    public Integer f33076g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33071b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
