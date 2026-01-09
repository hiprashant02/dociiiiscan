package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ResourceSpecificPermissionGrant extends DirectoryObject {
    @a
    @c(alternate = {"ClientAppId"}, value = "clientAppId")

    /* renamed from: e  reason: collision with root package name */
    public String f36460e;
    @a
    @c(alternate = {"ClientId"}, value = "clientId")

    /* renamed from: f  reason: collision with root package name */
    public String f36461f;
    @a
    @c(alternate = {"Permission"}, value = "permission")

    /* renamed from: g  reason: collision with root package name */
    public String f36462g;
    @a
    @c(alternate = {"PermissionType"}, value = "permissionType")

    /* renamed from: h  reason: collision with root package name */
    public String f36463h;
    @a
    @c(alternate = {"ResourceAppId"}, value = "resourceAppId")

    /* renamed from: i  reason: collision with root package name */
    public String f36464i;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
