package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DefaultUserRolePermissions implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32735a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32736b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowedToCreateApps"}, value = "allowedToCreateApps")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f32737c;
    @a
    @c(alternate = {"AllowedToCreateSecurityGroups"}, value = "allowedToCreateSecurityGroups")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f32738d;
    @a
    @c(alternate = {"AllowedToCreateTenants"}, value = "allowedToCreateTenants")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f32739e;
    @a
    @c(alternate = {"AllowedToReadBitlockerKeysForOwnedDevice"}, value = "allowedToReadBitlockerKeysForOwnedDevice")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f32740f;
    @a
    @c(alternate = {"AllowedToReadOtherUsers"}, value = "allowedToReadOtherUsers")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f32741g;
    @a
    @c(alternate = {"PermissionGrantPoliciesAssigned"}, value = "permissionGrantPoliciesAssigned")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<String> f32742h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32736b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
