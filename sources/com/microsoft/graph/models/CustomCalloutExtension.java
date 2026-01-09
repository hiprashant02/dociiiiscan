package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CustomCalloutExtension extends Entity {
    @a
    @c(alternate = {"AuthenticationConfiguration"}, value = "authenticationConfiguration")

    /* renamed from: d  reason: collision with root package name */
    public CustomExtensionAuthenticationConfiguration f32655d;
    @a
    @c(alternate = {"ClientConfiguration"}, value = "clientConfiguration")

    /* renamed from: e  reason: collision with root package name */
    public CustomExtensionClientConfiguration f32656e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f32657f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f32658g;
    @a
    @c(alternate = {"EndpointConfiguration"}, value = "endpointConfiguration")

    /* renamed from: h  reason: collision with root package name */
    public CustomExtensionEndpointConfiguration f32659h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
