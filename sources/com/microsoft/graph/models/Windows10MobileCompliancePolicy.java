package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Windows10MobileCompliancePolicy extends DeviceCompliancePolicy {
    @a
    @c(alternate = {"PasswordRequired"}, value = "passwordRequired")
    public Boolean A;
    @a
    @c(alternate = {"PasswordRequiredType"}, value = "passwordRequiredType")
    public RequiredPasswordType B;
    @a
    @c(alternate = {"PasswordRequireToUnlockFromIdle"}, value = "passwordRequireToUnlockFromIdle")
    public Boolean C;
    @a
    @c(alternate = {"SecureBootEnabled"}, value = "secureBootEnabled")
    public Boolean D;
    @a
    @c(alternate = {"StorageRequireEncryption"}, value = "storageRequireEncryption")
    public Boolean E;
    @a
    @c(alternate = {"BitLockerEnabled"}, value = "bitLockerEnabled")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f38791p;
    @a
    @c(alternate = {"CodeIntegrityEnabled"}, value = "codeIntegrityEnabled")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f38792q;
    @a
    @c(alternate = {"EarlyLaunchAntiMalwareDriverEnabled"}, value = "earlyLaunchAntiMalwareDriverEnabled")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f38793r;
    @a
    @c(alternate = {"OsMaximumVersion"}, value = "osMaximumVersion")

    /* renamed from: s  reason: collision with root package name */
    public String f38794s;
    @a
    @c(alternate = {"OsMinimumVersion"}, value = "osMinimumVersion")

    /* renamed from: t  reason: collision with root package name */
    public String f38795t;
    @a
    @c(alternate = {"PasswordBlockSimple"}, value = "passwordBlockSimple")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f38796u;
    @a
    @c(alternate = {"PasswordExpirationDays"}, value = "passwordExpirationDays")

    /* renamed from: v  reason: collision with root package name */
    public Integer f38797v;
    @a
    @c(alternate = {"PasswordMinimumCharacterSetCount"}, value = "passwordMinimumCharacterSetCount")

    /* renamed from: w  reason: collision with root package name */
    public Integer f38798w;
    @a
    @c(alternate = {"PasswordMinimumLength"}, value = "passwordMinimumLength")

    /* renamed from: x  reason: collision with root package name */
    public Integer f38799x;
    @a
    @c(alternate = {"PasswordMinutesOfInactivityBeforeLock"}, value = "passwordMinutesOfInactivityBeforeLock")

    /* renamed from: y  reason: collision with root package name */
    public Integer f38800y;
    @a
    @c(alternate = {"PasswordPreviousPasswordBlockCount"}, value = "passwordPreviousPasswordBlockCount")

    /* renamed from: z  reason: collision with root package name */
    public Integer f38801z;

    @Override // com.microsoft.graph.models.DeviceCompliancePolicy, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
