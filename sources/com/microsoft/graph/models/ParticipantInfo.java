package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ParticipantInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35531a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35532b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CountryCode"}, value = "countryCode")

    /* renamed from: c  reason: collision with root package name */
    public String f35533c;
    @a
    @c(alternate = {"EndpointType"}, value = "endpointType")

    /* renamed from: d  reason: collision with root package name */
    public EndpointType f35534d;
    @a
    @c(alternate = {AbstractDevicePopManager.CertificateProperties.ORGANIZATION_UNIT}, value = "identity")

    /* renamed from: e  reason: collision with root package name */
    public IdentitySet f35535e;
    @a
    @c(alternate = {"LanguageId"}, value = "languageId")

    /* renamed from: f  reason: collision with root package name */
    public String f35536f;
    @a
    @c(alternate = {"ParticipantId"}, value = "participantId")

    /* renamed from: g  reason: collision with root package name */
    public String f35537g;
    @a
    @c(alternate = {"Region"}, value = "region")

    /* renamed from: h  reason: collision with root package name */
    public String f35538h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35532b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
