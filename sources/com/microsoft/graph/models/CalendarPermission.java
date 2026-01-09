package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CalendarPermission extends Entity {
    @a
    @c(alternate = {"AllowedRoles"}, value = "allowedRoles")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<CalendarRoleType> f32001d;
    @a
    @c(alternate = {"EmailAddress"}, value = "emailAddress")

    /* renamed from: e  reason: collision with root package name */
    public EmailAddress f32002e;
    @a
    @c(alternate = {"IsInsideOrganization"}, value = "isInsideOrganization")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f32003f;
    @a
    @c(alternate = {"IsRemovable"}, value = "isRemovable")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f32004g;
    @a
    @c(alternate = {"Role"}, value = "role")

    /* renamed from: h  reason: collision with root package name */
    public CalendarRoleType f32005h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
