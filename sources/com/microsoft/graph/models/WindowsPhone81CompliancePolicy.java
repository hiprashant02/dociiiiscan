package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsPhone81CompliancePolicy extends DeviceCompliancePolicy {
    @a
    @c(alternate = {"OsMaximumVersion"}, value = "osMaximumVersion")

    /* renamed from: p  reason: collision with root package name */
    public String f39019p;
    @a
    @c(alternate = {"OsMinimumVersion"}, value = "osMinimumVersion")

    /* renamed from: q  reason: collision with root package name */
    public String f39020q;
    @a
    @c(alternate = {"PasswordBlockSimple"}, value = "passwordBlockSimple")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f39021r;
    @a
    @c(alternate = {"PasswordExpirationDays"}, value = "passwordExpirationDays")

    /* renamed from: s  reason: collision with root package name */
    public Integer f39022s;
    @a
    @c(alternate = {"PasswordMinimumCharacterSetCount"}, value = "passwordMinimumCharacterSetCount")

    /* renamed from: t  reason: collision with root package name */
    public Integer f39023t;
    @a
    @c(alternate = {"PasswordMinimumLength"}, value = "passwordMinimumLength")

    /* renamed from: u  reason: collision with root package name */
    public Integer f39024u;
    @a
    @c(alternate = {"PasswordMinutesOfInactivityBeforeLock"}, value = "passwordMinutesOfInactivityBeforeLock")

    /* renamed from: v  reason: collision with root package name */
    public Integer f39025v;
    @a
    @c(alternate = {"PasswordPreviousPasswordBlockCount"}, value = "passwordPreviousPasswordBlockCount")

    /* renamed from: w  reason: collision with root package name */
    public Integer f39026w;
    @a
    @c(alternate = {"PasswordRequired"}, value = "passwordRequired")

    /* renamed from: x  reason: collision with root package name */
    public Boolean f39027x;
    @a
    @c(alternate = {"PasswordRequiredType"}, value = "passwordRequiredType")

    /* renamed from: y  reason: collision with root package name */
    public RequiredPasswordType f39028y;
    @a
    @c(alternate = {"StorageRequireEncryption"}, value = "storageRequireEncryption")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f39029z;

    @Override // com.microsoft.graph.models.DeviceCompliancePolicy, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
