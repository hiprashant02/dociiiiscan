package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosCompliancePolicy extends DeviceCompliancePolicy {
    @a
    @c(alternate = {"PasscodeRequired"}, value = "passcodeRequired")
    public Boolean A;
    @a
    @c(alternate = {"PasscodeRequiredType"}, value = "passcodeRequiredType")
    public RequiredPasswordType B;
    @a
    @c(alternate = {"SecurityBlockJailbrokenDevices"}, value = "securityBlockJailbrokenDevices")
    public Boolean C;
    @a
    @c(alternate = {"DeviceThreatProtectionEnabled"}, value = "deviceThreatProtectionEnabled")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f34141p;
    @a
    @c(alternate = {"DeviceThreatProtectionRequiredSecurityLevel"}, value = "deviceThreatProtectionRequiredSecurityLevel")

    /* renamed from: q  reason: collision with root package name */
    public DeviceThreatProtectionLevel f34142q;
    @a
    @c(alternate = {"ManagedEmailProfileRequired"}, value = "managedEmailProfileRequired")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f34143r;
    @a
    @c(alternate = {"OsMaximumVersion"}, value = "osMaximumVersion")

    /* renamed from: s  reason: collision with root package name */
    public String f34144s;
    @a
    @c(alternate = {"OsMinimumVersion"}, value = "osMinimumVersion")

    /* renamed from: t  reason: collision with root package name */
    public String f34145t;
    @a
    @c(alternate = {"PasscodeBlockSimple"}, value = "passcodeBlockSimple")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f34146u;
    @a
    @c(alternate = {"PasscodeExpirationDays"}, value = "passcodeExpirationDays")

    /* renamed from: v  reason: collision with root package name */
    public Integer f34147v;
    @a
    @c(alternate = {"PasscodeMinimumCharacterSetCount"}, value = "passcodeMinimumCharacterSetCount")

    /* renamed from: w  reason: collision with root package name */
    public Integer f34148w;
    @a
    @c(alternate = {"PasscodeMinimumLength"}, value = "passcodeMinimumLength")

    /* renamed from: x  reason: collision with root package name */
    public Integer f34149x;
    @a
    @c(alternate = {"PasscodeMinutesOfInactivityBeforeLock"}, value = "passcodeMinutesOfInactivityBeforeLock")

    /* renamed from: y  reason: collision with root package name */
    public Integer f34150y;
    @a
    @c(alternate = {"PasscodePreviousPasscodeBlockCount"}, value = "passcodePreviousPasscodeBlockCount")

    /* renamed from: z  reason: collision with root package name */
    public Integer f34151z;

    @Override // com.microsoft.graph.models.DeviceCompliancePolicy, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
