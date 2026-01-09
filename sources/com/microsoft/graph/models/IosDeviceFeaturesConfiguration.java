package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosDeviceFeaturesConfiguration extends AppleDeviceFeaturesConfigurationBase {
    @a
    @c(alternate = {"AssetTagTemplate"}, value = "assetTagTemplate")

    /* renamed from: o  reason: collision with root package name */
    public String f34155o;
    @a
    @c(alternate = {"HomeScreenDockIcons"}, value = "homeScreenDockIcons")

    /* renamed from: p  reason: collision with root package name */
    public java.util.List<IosHomeScreenItem> f34156p;
    @a
    @c(alternate = {"HomeScreenPages"}, value = "homeScreenPages")

    /* renamed from: q  reason: collision with root package name */
    public java.util.List<IosHomeScreenPage> f34157q;
    @a
    @c(alternate = {"LockScreenFootnote"}, value = "lockScreenFootnote")

    /* renamed from: r  reason: collision with root package name */
    public String f34158r;
    @a
    @c(alternate = {"NotificationSettings"}, value = "notificationSettings")

    /* renamed from: s  reason: collision with root package name */
    public java.util.List<IosNotificationSettings> f34159s;

    @Override // com.microsoft.graph.models.AppleDeviceFeaturesConfigurationBase, com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
