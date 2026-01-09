package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthorizationPolicy extends PolicyBase {
    @a
    @c(alternate = {"AllowedToSignUpEmailBasedSubscriptions"}, value = "allowedToSignUpEmailBasedSubscriptions")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f31698g;
    @a
    @c(alternate = {"AllowedToUseSSPR"}, value = "allowedToUseSSPR")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f31699h;
    @a
    @c(alternate = {"AllowEmailVerifiedUsersToJoinOrganization"}, value = "allowEmailVerifiedUsersToJoinOrganization")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f31700i;
    @a
    @c(alternate = {"AllowInvitesFrom"}, value = "allowInvitesFrom")

    /* renamed from: j  reason: collision with root package name */
    public AllowInvitesFrom f31701j;
    @a
    @c(alternate = {"AllowUserConsentForRiskyApps"}, value = "allowUserConsentForRiskyApps")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f31702k;
    @a
    @c(alternate = {"BlockMsolPowerShell"}, value = "blockMsolPowerShell")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f31703l;
    @a
    @c(alternate = {"DefaultUserRolePermissions"}, value = "defaultUserRolePermissions")

    /* renamed from: m  reason: collision with root package name */
    public DefaultUserRolePermissions f31704m;
    @a
    @c(alternate = {"GuestUserRoleId"}, value = "guestUserRoleId")

    /* renamed from: n  reason: collision with root package name */
    public UUID f31705n;

    @Override // com.microsoft.graph.models.PolicyBase, com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
