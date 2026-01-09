package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAssignmentWorkflowExtension extends CustomCalloutExtension {
    @a
    @c(alternate = {"CallbackConfiguration"}, value = "callbackConfiguration")

    /* renamed from: i  reason: collision with root package name */
    public CustomExtensionCallbackConfiguration f30834i;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: j  reason: collision with root package name */
    public String f30835j;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f30836k;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: l  reason: collision with root package name */
    public String f30837l;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: m  reason: collision with root package name */
    public OffsetDateTime f30838m;

    @Override // com.microsoft.graph.models.CustomCalloutExtension, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
