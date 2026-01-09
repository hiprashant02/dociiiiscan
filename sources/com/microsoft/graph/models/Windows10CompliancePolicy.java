package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Windows10CompliancePolicy extends DeviceCompliancePolicy {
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
    @c(alternate = {"PasswordRequiredToUnlockFromIdle"}, value = "passwordRequiredToUnlockFromIdle")
    public Boolean D;
    @a
    @c(alternate = {"PasswordRequiredType"}, value = "passwordRequiredType")
    public RequiredPasswordType E;
    @a
    @c(alternate = {"RequireHealthyDeviceReport"}, value = "requireHealthyDeviceReport")
    public Boolean F;
    @a
    @c(alternate = {"SecureBootEnabled"}, value = "secureBootEnabled")
    public Boolean G;
    @a
    @c(alternate = {"StorageRequireEncryption"}, value = "storageRequireEncryption")
    public Boolean H;
    @a
    @c(alternate = {"BitLockerEnabled"}, value = "bitLockerEnabled")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f38676p;
    @a
    @c(alternate = {"CodeIntegrityEnabled"}, value = "codeIntegrityEnabled")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f38677q;
    @a
    @c(alternate = {"EarlyLaunchAntiMalwareDriverEnabled"}, value = "earlyLaunchAntiMalwareDriverEnabled")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f38678r;
    @a
    @c(alternate = {"MobileOsMaximumVersion"}, value = "mobileOsMaximumVersion")

    /* renamed from: s  reason: collision with root package name */
    public String f38679s;
    @a
    @c(alternate = {"MobileOsMinimumVersion"}, value = "mobileOsMinimumVersion")

    /* renamed from: t  reason: collision with root package name */
    public String f38680t;
    @a
    @c(alternate = {"OsMaximumVersion"}, value = "osMaximumVersion")

    /* renamed from: u  reason: collision with root package name */
    public String f38681u;
    @a
    @c(alternate = {"OsMinimumVersion"}, value = "osMinimumVersion")

    /* renamed from: v  reason: collision with root package name */
    public String f38682v;
    @a
    @c(alternate = {"PasswordBlockSimple"}, value = "passwordBlockSimple")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f38683w;
    @a
    @c(alternate = {"PasswordExpirationDays"}, value = "passwordExpirationDays")

    /* renamed from: x  reason: collision with root package name */
    public Integer f38684x;
    @a
    @c(alternate = {"PasswordMinimumCharacterSetCount"}, value = "passwordMinimumCharacterSetCount")

    /* renamed from: y  reason: collision with root package name */
    public Integer f38685y;
    @a
    @c(alternate = {"PasswordMinimumLength"}, value = "passwordMinimumLength")

    /* renamed from: z  reason: collision with root package name */
    public Integer f38686z;

    @Override // com.microsoft.graph.models.DeviceCompliancePolicy, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
