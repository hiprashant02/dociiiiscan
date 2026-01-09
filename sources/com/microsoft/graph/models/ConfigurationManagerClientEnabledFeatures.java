package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConfigurationManagerClientEnabledFeatures implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32466a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32467b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CompliancePolicy"}, value = "compliancePolicy")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f32468c;
    @a
    @c(alternate = {"DeviceConfiguration"}, value = "deviceConfiguration")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f32469d;
    @a
    @c(alternate = {"Inventory"}, value = "inventory")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f32470e;
    @a
    @c(alternate = {"ModernApps"}, value = "modernApps")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f32471f;
    @a
    @c(alternate = {"ResourceAccess"}, value = "resourceAccess")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f32472g;
    @a
    @c(alternate = {"WindowsUpdateForBusiness"}, value = "windowsUpdateForBusiness")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f32473h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32467b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
