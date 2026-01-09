package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosMobileAppConfiguration extends ManagedDeviceMobileAppConfiguration {
    @a
    @c(alternate = {"EncodedSettingXml"}, value = "encodedSettingXml")

    /* renamed from: o  reason: collision with root package name */
    public byte[] f34259o;
    @a
    @c(alternate = {"Settings"}, value = "settings")

    /* renamed from: p  reason: collision with root package name */
    public java.util.List<AppConfigurationSettingItem> f34260p;

    @Override // com.microsoft.graph.models.ManagedDeviceMobileAppConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
