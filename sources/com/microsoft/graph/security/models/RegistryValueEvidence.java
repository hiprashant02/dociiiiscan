package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RegistryValueEvidence extends AlertEvidence {
    @a
    @c(alternate = {"MdeDeviceId"}, value = "mdeDeviceId")

    /* renamed from: j  reason: collision with root package name */
    public String f39876j;
    @a
    @c(alternate = {"RegistryHive"}, value = "registryHive")

    /* renamed from: k  reason: collision with root package name */
    public String f39877k;
    @a
    @c(alternate = {"RegistryKey"}, value = "registryKey")

    /* renamed from: l  reason: collision with root package name */
    public String f39878l;
    @a
    @c(alternate = {"RegistryValue"}, value = "registryValue")

    /* renamed from: m  reason: collision with root package name */
    public String f39879m;
    @a
    @c(alternate = {"RegistryValueName"}, value = "registryValueName")

    /* renamed from: n  reason: collision with root package name */
    public String f39880n;
    @a
    @c(alternate = {"RegistryValueType"}, value = "registryValueType")

    /* renamed from: o  reason: collision with root package name */
    public String f39881o;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
