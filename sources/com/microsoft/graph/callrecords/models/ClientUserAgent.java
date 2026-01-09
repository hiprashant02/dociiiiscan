package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ClientUserAgent extends UserAgent {
    @a
    @c(alternate = {"AzureADAppId"}, value = "azureADAppId")

    /* renamed from: e  reason: collision with root package name */
    public String f30290e;
    @a
    @c(alternate = {"CommunicationServiceId"}, value = "communicationServiceId")

    /* renamed from: f  reason: collision with root package name */
    public String f30291f;
    @a
    @c(alternate = {"Platform"}, value = ge.G)

    /* renamed from: g  reason: collision with root package name */
    public ClientPlatform f30292g;
    @a
    @c(alternate = {"ProductFamily"}, value = "productFamily")

    /* renamed from: h  reason: collision with root package name */
    public ProductFamily f30293h;

    @Override // com.microsoft.graph.callrecords.models.UserAgent, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
