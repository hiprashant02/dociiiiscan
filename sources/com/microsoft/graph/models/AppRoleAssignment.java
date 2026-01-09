package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppRoleAssignment extends DirectoryObject {
    @a
    @c(alternate = {"AppRoleId"}, value = "appRoleId")

    /* renamed from: e  reason: collision with root package name */
    public UUID f31335e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f31336f;
    @a
    @c(alternate = {"PrincipalDisplayName"}, value = "principalDisplayName")

    /* renamed from: g  reason: collision with root package name */
    public String f31337g;
    @a
    @c(alternate = {"PrincipalId"}, value = "principalId")

    /* renamed from: h  reason: collision with root package name */
    public UUID f31338h;
    @a
    @c(alternate = {"PrincipalType"}, value = "principalType")

    /* renamed from: i  reason: collision with root package name */
    public String f31339i;
    @a
    @c(alternate = {"ResourceDisplayName"}, value = "resourceDisplayName")

    /* renamed from: j  reason: collision with root package name */
    public String f31340j;
    @a
    @c(alternate = {"ResourceId"}, value = "resourceId")

    /* renamed from: k  reason: collision with root package name */
    public UUID f31341k;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
