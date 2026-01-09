package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EditionUpgradeConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"License"}, value = "license")

    /* renamed from: o  reason: collision with root package name */
    public String f33398o;
    @a
    @c(alternate = {"LicenseType"}, value = "licenseType")

    /* renamed from: p  reason: collision with root package name */
    public EditionUpgradeLicenseType f33399p;
    @a
    @c(alternate = {"ProductKey"}, value = "productKey")

    /* renamed from: q  reason: collision with root package name */
    public String f33400q;
    @a
    @c(alternate = {"TargetEdition"}, value = "targetEdition")

    /* renamed from: r  reason: collision with root package name */
    public Windows10EditionType f33401r;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
