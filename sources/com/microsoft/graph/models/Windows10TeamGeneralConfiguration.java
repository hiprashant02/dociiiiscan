package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import jg.d;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Windows10TeamGeneralConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"SettingsBlockSigninSuggestions"}, value = "settingsBlockSigninSuggestions")
    public Boolean A;
    @a
    @c(alternate = {"SettingsDefaultVolume"}, value = "settingsDefaultVolume")
    public Integer B;
    @a
    @c(alternate = {"SettingsScreenTimeoutInMinutes"}, value = "settingsScreenTimeoutInMinutes")
    public Integer C;
    @a
    @c(alternate = {"SettingsSessionTimeoutInMinutes"}, value = "settingsSessionTimeoutInMinutes")
    public Integer D;
    @a
    @c(alternate = {"SettingsSleepTimeoutInMinutes"}, value = "settingsSleepTimeoutInMinutes")
    public Integer E;
    @a
    @c(alternate = {"WelcomeScreenBackgroundImageUrl"}, value = "welcomeScreenBackgroundImageUrl")
    public String F;
    @a
    @c(alternate = {"WelcomeScreenBlockAutomaticWakeUp"}, value = "welcomeScreenBlockAutomaticWakeUp")
    public Boolean G;
    @a
    @c(alternate = {"WelcomeScreenMeetingInformation"}, value = "welcomeScreenMeetingInformation")
    public WelcomeScreenMeetingInformation H;
    @a
    @c(alternate = {"AzureOperationalInsightsBlockTelemetry"}, value = "azureOperationalInsightsBlockTelemetry")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f38812o;
    @a
    @c(alternate = {"AzureOperationalInsightsWorkspaceId"}, value = "azureOperationalInsightsWorkspaceId")

    /* renamed from: p  reason: collision with root package name */
    public String f38813p;
    @a
    @c(alternate = {"AzureOperationalInsightsWorkspaceKey"}, value = "azureOperationalInsightsWorkspaceKey")

    /* renamed from: q  reason: collision with root package name */
    public String f38814q;
    @a
    @c(alternate = {"ConnectAppBlockAutoLaunch"}, value = "connectAppBlockAutoLaunch")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f38815r;
    @a
    @c(alternate = {"MaintenanceWindowBlocked"}, value = "maintenanceWindowBlocked")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f38816s;
    @a
    @c(alternate = {"MaintenanceWindowDurationInHours"}, value = "maintenanceWindowDurationInHours")

    /* renamed from: t  reason: collision with root package name */
    public Integer f38817t;
    @a
    @c(alternate = {"MaintenanceWindowStartTime"}, value = "maintenanceWindowStartTime")

    /* renamed from: u  reason: collision with root package name */
    public d f38818u;
    @a
    @c(alternate = {"MiracastBlocked"}, value = "miracastBlocked")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f38819v;
    @a
    @c(alternate = {"MiracastChannel"}, value = "miracastChannel")

    /* renamed from: w  reason: collision with root package name */
    public MiracastChannel f38820w;
    @a
    @c(alternate = {"MiracastRequirePin"}, value = "miracastRequirePin")

    /* renamed from: x  reason: collision with root package name */
    public Boolean f38821x;
    @a
    @c(alternate = {"SettingsBlockMyMeetingsAndFiles"}, value = "settingsBlockMyMeetingsAndFiles")

    /* renamed from: y  reason: collision with root package name */
    public Boolean f38822y;
    @a
    @c(alternate = {"SettingsBlockSessionResume"}, value = "settingsBlockSessionResume")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f38823z;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
