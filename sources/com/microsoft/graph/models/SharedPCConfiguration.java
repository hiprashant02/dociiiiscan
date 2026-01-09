package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import jg.d;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SharedPCConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"AccountManagerPolicy"}, value = "accountManagerPolicy")

    /* renamed from: o  reason: collision with root package name */
    public SharedPCAccountManagerPolicy f37013o;
    @a
    @c(alternate = {"AllowedAccounts"}, value = "allowedAccounts")

    /* renamed from: p  reason: collision with root package name */
    public EnumSet<SharedPCAllowedAccountType> f37014p;
    @a
    @c(alternate = {"AllowLocalStorage"}, value = "allowLocalStorage")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f37015q;
    @a
    @c(alternate = {"DisableAccountManager"}, value = "disableAccountManager")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f37016r;
    @a
    @c(alternate = {"DisableEduPolicies"}, value = "disableEduPolicies")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f37017s;
    @a
    @c(alternate = {"DisablePowerPolicies"}, value = "disablePowerPolicies")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f37018t;
    @a
    @c(alternate = {"DisableSignInOnResume"}, value = "disableSignInOnResume")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f37019u;
    @a
    @c(alternate = {"Enabled"}, value = "enabled")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f37020v;
    @a
    @c(alternate = {"IdleTimeBeforeSleepInSeconds"}, value = "idleTimeBeforeSleepInSeconds")

    /* renamed from: w  reason: collision with root package name */
    public Integer f37021w;
    @a
    @c(alternate = {"KioskAppDisplayName"}, value = "kioskAppDisplayName")

    /* renamed from: x  reason: collision with root package name */
    public String f37022x;
    @a
    @c(alternate = {"KioskAppUserModelId"}, value = "kioskAppUserModelId")

    /* renamed from: y  reason: collision with root package name */
    public String f37023y;
    @a
    @c(alternate = {"MaintenanceStartTime"}, value = "maintenanceStartTime")

    /* renamed from: z  reason: collision with root package name */
    public d f37024z;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
