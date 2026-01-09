package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class GoogleCloudResourceEvidence extends AlertEvidence {
    @a
    @c(alternate = {"Location"}, value = "location")

    /* renamed from: j  reason: collision with root package name */
    public String f39616j;
    @a
    @c(alternate = {"LocationType"}, value = "locationType")

    /* renamed from: k  reason: collision with root package name */
    public GoogleCloudLocationType f39617k;
    @a
    @c(alternate = {"ProjectId"}, value = "projectId")

    /* renamed from: l  reason: collision with root package name */
    public String f39618l;
    @a
    @c(alternate = {"ProjectNumber"}, value = "projectNumber")

    /* renamed from: m  reason: collision with root package name */
    public Long f39619m;
    @a
    @c(alternate = {"ResourceName"}, value = "resourceName")

    /* renamed from: n  reason: collision with root package name */
    public String f39620n;
    @a
    @c(alternate = {"ResourceType"}, value = "resourceType")

    /* renamed from: o  reason: collision with root package name */
    public String f39621o;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
