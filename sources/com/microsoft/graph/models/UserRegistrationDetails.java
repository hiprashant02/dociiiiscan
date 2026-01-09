package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserRegistrationDetails extends Entity {
    @a
    @c(alternate = {"IsAdmin"}, value = "isAdmin")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f38421d;
    @a
    @c(alternate = {"IsMfaCapable"}, value = "isMfaCapable")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f38422e;
    @a
    @c(alternate = {"IsMfaRegistered"}, value = "isMfaRegistered")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f38423f;
    @a
    @c(alternate = {"IsPasswordlessCapable"}, value = "isPasswordlessCapable")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f38424g;
    @a
    @c(alternate = {"IsSsprCapable"}, value = "isSsprCapable")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f38425h;
    @a
    @c(alternate = {"IsSsprEnabled"}, value = "isSsprEnabled")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f38426i;
    @a
    @c(alternate = {"IsSsprRegistered"}, value = "isSsprRegistered")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f38427j;
    @a
    @c(alternate = {"IsSystemPreferredAuthenticationMethodEnabled"}, value = "isSystemPreferredAuthenticationMethodEnabled")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f38428k;
    @a
    @c(alternate = {"LastUpdatedDateTime"}, value = "lastUpdatedDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f38429l;
    @a
    @c(alternate = {"MethodsRegistered"}, value = "methodsRegistered")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<String> f38430m;
    @a
    @c(alternate = {"SystemPreferredAuthenticationMethods"}, value = "systemPreferredAuthenticationMethods")

    /* renamed from: n  reason: collision with root package name */
    public java.util.List<String> f38431n;
    @a
    @c(alternate = {"UserDisplayName"}, value = "userDisplayName")

    /* renamed from: o  reason: collision with root package name */
    public String f38432o;
    @a
    @c(alternate = {"UserPreferredMethodForSecondaryAuthentication"}, value = "userPreferredMethodForSecondaryAuthentication")

    /* renamed from: p  reason: collision with root package name */
    public UserDefaultAuthenticationMethod f38433p;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: q  reason: collision with root package name */
    public String f38434q;
    @a
    @c(alternate = {"UserType"}, value = "userType")

    /* renamed from: r  reason: collision with root package name */
    public SignInUserType f38435r;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
