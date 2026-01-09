package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PermissionGrantConditionSet extends Entity {
    @a
    @c(alternate = {"ClientApplicationIds"}, value = "clientApplicationIds")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f35626d;
    @a
    @c(alternate = {"ClientApplicationPublisherIds"}, value = "clientApplicationPublisherIds")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f35627e;
    @a
    @c(alternate = {"ClientApplicationsFromVerifiedPublisherOnly"}, value = "clientApplicationsFromVerifiedPublisherOnly")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f35628f;
    @a
    @c(alternate = {"ClientApplicationTenantIds"}, value = "clientApplicationTenantIds")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<String> f35629g;
    @a
    @c(alternate = {"PermissionClassification"}, value = "permissionClassification")

    /* renamed from: h  reason: collision with root package name */
    public String f35630h;
    @a
    @c(alternate = {"Permissions"}, value = "permissions")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<String> f35631i;
    @a
    @c(alternate = {"PermissionType"}, value = "permissionType")

    /* renamed from: j  reason: collision with root package name */
    public PermissionType f35632j;
    @a
    @c(alternate = {"ResourceApplication"}, value = "resourceApplication")

    /* renamed from: k  reason: collision with root package name */
    public String f35633k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
