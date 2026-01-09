package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CommunicationsIdentitySet extends IdentitySet {
    @a
    @c(alternate = {"ApplicationInstance"}, value = "applicationInstance")

    /* renamed from: f  reason: collision with root package name */
    public Identity f32340f;
    @a
    @c(alternate = {"AssertedIdentity"}, value = "assertedIdentity")

    /* renamed from: g  reason: collision with root package name */
    public Identity f32341g;
    @a
    @c(alternate = {"AzureCommunicationServicesUser"}, value = "azureCommunicationServicesUser")

    /* renamed from: h  reason: collision with root package name */
    public Identity f32342h;
    @a
    @c(alternate = {"Encrypted"}, value = "encrypted")

    /* renamed from: i  reason: collision with root package name */
    public Identity f32343i;
    @a
    @c(alternate = {"EndpointType"}, value = "endpointType")

    /* renamed from: j  reason: collision with root package name */
    public EndpointType f32344j;
    @a
    @c(alternate = {"Guest"}, value = "guest")

    /* renamed from: k  reason: collision with root package name */
    public Identity f32345k;
    @a
    @c(alternate = {"OnPremises"}, value = "onPremises")

    /* renamed from: l  reason: collision with root package name */
    public Identity f32346l;
    @a
    @c(alternate = {"Phone"}, value = BoxUser.FIELD_PHONE)

    /* renamed from: m  reason: collision with root package name */
    public Identity f32347m;

    @Override // com.microsoft.graph.models.IdentitySet, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
