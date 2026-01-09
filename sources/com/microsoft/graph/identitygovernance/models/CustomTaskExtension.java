package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.models.CustomCalloutExtension;
import com.microsoft.graph.models.CustomExtensionCallbackConfiguration;
import com.microsoft.graph.models.User;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CustomTaskExtension extends CustomCalloutExtension {
    @a
    @c(alternate = {"CallbackConfiguration"}, value = "callbackConfiguration")

    /* renamed from: i  reason: collision with root package name */
    public CustomExtensionCallbackConfiguration f30571i;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f30572j;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f30573k;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: l  reason: collision with root package name */
    public User f30574l;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: m  reason: collision with root package name */
    public User f30575m;

    @Override // com.microsoft.graph.models.CustomCalloutExtension, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
