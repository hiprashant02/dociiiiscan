package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosStoreAppAssignmentSettings extends MobileAppAssignmentSettings {
    @a
    @c(alternate = {"IsRemovable"}, value = "isRemovable")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34282c;
    @a
    @c(alternate = {"UninstallOnDeviceRemoval"}, value = "uninstallOnDeviceRemoval")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f34283d;
    @a
    @c(alternate = {"VpnConfigurationId"}, value = "vpnConfigurationId")

    /* renamed from: e  reason: collision with root package name */
    public String f34284e;

    @Override // com.microsoft.graph.models.MobileAppAssignmentSettings, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
