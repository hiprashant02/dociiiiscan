package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MacOSGeneralDeviceConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"CompliantAppListType"}, value = "compliantAppListType")

    /* renamed from: o  reason: collision with root package name */
    public AppListType f34588o;
    @a
    @c(alternate = {"CompliantAppsList"}, value = "compliantAppsList")

    /* renamed from: p  reason: collision with root package name */
    public java.util.List<AppListItem> f34589p;
    @a
    @c(alternate = {"EmailInDomainSuffixes"}, value = "emailInDomainSuffixes")

    /* renamed from: q  reason: collision with root package name */
    public java.util.List<String> f34590q;
    @a
    @c(alternate = {"PasswordBlockSimple"}, value = "passwordBlockSimple")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f34591r;
    @a
    @c(alternate = {"PasswordExpirationDays"}, value = "passwordExpirationDays")

    /* renamed from: s  reason: collision with root package name */
    public Integer f34592s;
    @a
    @c(alternate = {"PasswordMinimumCharacterSetCount"}, value = "passwordMinimumCharacterSetCount")

    /* renamed from: t  reason: collision with root package name */
    public Integer f34593t;
    @a
    @c(alternate = {"PasswordMinimumLength"}, value = "passwordMinimumLength")

    /* renamed from: u  reason: collision with root package name */
    public Integer f34594u;
    @a
    @c(alternate = {"PasswordMinutesOfInactivityBeforeLock"}, value = "passwordMinutesOfInactivityBeforeLock")

    /* renamed from: v  reason: collision with root package name */
    public Integer f34595v;
    @a
    @c(alternate = {"PasswordMinutesOfInactivityBeforeScreenTimeout"}, value = "passwordMinutesOfInactivityBeforeScreenTimeout")

    /* renamed from: w  reason: collision with root package name */
    public Integer f34596w;
    @a
    @c(alternate = {"PasswordPreviousPasswordBlockCount"}, value = "passwordPreviousPasswordBlockCount")

    /* renamed from: x  reason: collision with root package name */
    public Integer f34597x;
    @a
    @c(alternate = {"PasswordRequired"}, value = "passwordRequired")

    /* renamed from: y  reason: collision with root package name */
    public Boolean f34598y;
    @a
    @c(alternate = {"PasswordRequiredType"}, value = "passwordRequiredType")

    /* renamed from: z  reason: collision with root package name */
    public RequiredPasswordType f34599z;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
