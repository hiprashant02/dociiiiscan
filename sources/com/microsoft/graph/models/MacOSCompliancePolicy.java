package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MacOSCompliancePolicy extends DeviceCompliancePolicy {
    @a
    @c(alternate = {"PasswordMinutesOfInactivityBeforeLock"}, value = "passwordMinutesOfInactivityBeforeLock")
    public Integer A;
    @a
    @c(alternate = {"PasswordPreviousPasswordBlockCount"}, value = "passwordPreviousPasswordBlockCount")
    public Integer B;
    @a
    @c(alternate = {"PasswordRequired"}, value = "passwordRequired")
    public Boolean C;
    @a
    @c(alternate = {"PasswordRequiredType"}, value = "passwordRequiredType")
    public RequiredPasswordType D;
    @a
    @c(alternate = {"StorageRequireEncryption"}, value = "storageRequireEncryption")
    public Boolean E;
    @a
    @c(alternate = {"SystemIntegrityProtectionEnabled"}, value = "systemIntegrityProtectionEnabled")
    public Boolean F;
    @a
    @c(alternate = {"DeviceThreatProtectionEnabled"}, value = "deviceThreatProtectionEnabled")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f34570p;
    @a
    @c(alternate = {"DeviceThreatProtectionRequiredSecurityLevel"}, value = "deviceThreatProtectionRequiredSecurityLevel")

    /* renamed from: q  reason: collision with root package name */
    public DeviceThreatProtectionLevel f34571q;
    @a
    @c(alternate = {"FirewallBlockAllIncoming"}, value = "firewallBlockAllIncoming")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f34572r;
    @a
    @c(alternate = {"FirewallEnabled"}, value = "firewallEnabled")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f34573s;
    @a
    @c(alternate = {"FirewallEnableStealthMode"}, value = "firewallEnableStealthMode")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f34574t;
    @a
    @c(alternate = {"OsMaximumVersion"}, value = "osMaximumVersion")

    /* renamed from: u  reason: collision with root package name */
    public String f34575u;
    @a
    @c(alternate = {"OsMinimumVersion"}, value = "osMinimumVersion")

    /* renamed from: v  reason: collision with root package name */
    public String f34576v;
    @a
    @c(alternate = {"PasswordBlockSimple"}, value = "passwordBlockSimple")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f34577w;
    @a
    @c(alternate = {"PasswordExpirationDays"}, value = "passwordExpirationDays")

    /* renamed from: x  reason: collision with root package name */
    public Integer f34578x;
    @a
    @c(alternate = {"PasswordMinimumCharacterSetCount"}, value = "passwordMinimumCharacterSetCount")

    /* renamed from: y  reason: collision with root package name */
    public Integer f34579y;
    @a
    @c(alternate = {"PasswordMinimumLength"}, value = "passwordMinimumLength")

    /* renamed from: z  reason: collision with root package name */
    public Integer f34580z;

    @Override // com.microsoft.graph.models.DeviceCompliancePolicy, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
