package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.m5;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Win32LobAppAssignmentSettings extends MobileAppAssignmentSettings {
    @a
    @c(alternate = {"DeliveryOptimizationPriority"}, value = "deliveryOptimizationPriority")

    /* renamed from: c  reason: collision with root package name */
    public Win32LobAppDeliveryOptimizationPriority f38624c;
    @a
    @c(alternate = {"InstallTimeSettings"}, value = "installTimeSettings")

    /* renamed from: d  reason: collision with root package name */
    public MobileAppInstallTimeSettings f38625d;
    @a
    @c(alternate = {"Notifications"}, value = m5.f25290x)

    /* renamed from: e  reason: collision with root package name */
    public Win32LobAppNotification f38626e;
    @a
    @c(alternate = {"RestartSettings"}, value = "restartSettings")

    /* renamed from: f  reason: collision with root package name */
    public Win32LobAppRestartSettings f38627f;

    @Override // com.microsoft.graph.models.MobileAppAssignmentSettings, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
