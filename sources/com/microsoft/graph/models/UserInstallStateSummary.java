package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DeviceInstallStateCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserInstallStateSummary extends Entity {
    @a
    @c(alternate = {"FailedDeviceCount"}, value = "failedDeviceCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f38411d;
    @a
    @c(alternate = {"InstalledDeviceCount"}, value = "installedDeviceCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f38412e;
    @a
    @c(alternate = {"NotInstalledDeviceCount"}, value = "notInstalledDeviceCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f38413f;
    @a
    @c(alternate = {"UserName"}, value = "userName")

    /* renamed from: g  reason: collision with root package name */
    public String f38414g;
    @a
    @c(alternate = {"DeviceStates"}, value = "deviceStates")

    /* renamed from: h  reason: collision with root package name */
    public DeviceInstallStateCollectionPage f38415h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("deviceStates")) {
            this.f38415h = (DeviceInstallStateCollectionPage) g0Var.b(kVar.s("deviceStates"), DeviceInstallStateCollectionPage.class);
        }
    }
}
