package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Windows81CompliancePolicy extends DeviceCompliancePolicy {
    @a
    @c(alternate = {"OsMaximumVersion"}, value = "osMaximumVersion")

    /* renamed from: p  reason: collision with root package name */
    public String f38824p;
    @a
    @c(alternate = {"OsMinimumVersion"}, value = "osMinimumVersion")

    /* renamed from: q  reason: collision with root package name */
    public String f38825q;
    @a
    @c(alternate = {"PasswordBlockSimple"}, value = "passwordBlockSimple")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f38826r;
    @a
    @c(alternate = {"PasswordExpirationDays"}, value = "passwordExpirationDays")

    /* renamed from: s  reason: collision with root package name */
    public Integer f38827s;
    @a
    @c(alternate = {"PasswordMinimumCharacterSetCount"}, value = "passwordMinimumCharacterSetCount")

    /* renamed from: t  reason: collision with root package name */
    public Integer f38828t;
    @a
    @c(alternate = {"PasswordMinimumLength"}, value = "passwordMinimumLength")

    /* renamed from: u  reason: collision with root package name */
    public Integer f38829u;
    @a
    @c(alternate = {"PasswordMinutesOfInactivityBeforeLock"}, value = "passwordMinutesOfInactivityBeforeLock")

    /* renamed from: v  reason: collision with root package name */
    public Integer f38830v;
    @a
    @c(alternate = {"PasswordPreviousPasswordBlockCount"}, value = "passwordPreviousPasswordBlockCount")

    /* renamed from: w  reason: collision with root package name */
    public Integer f38831w;
    @a
    @c(alternate = {"PasswordRequired"}, value = "passwordRequired")

    /* renamed from: x  reason: collision with root package name */
    public Boolean f38832x;
    @a
    @c(alternate = {"PasswordRequiredType"}, value = "passwordRequiredType")

    /* renamed from: y  reason: collision with root package name */
    public RequiredPasswordType f38833y;
    @a
    @c(alternate = {"StorageRequireEncryption"}, value = "storageRequireEncryption")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f38834z;

    @Override // com.microsoft.graph.models.DeviceCompliancePolicy, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
