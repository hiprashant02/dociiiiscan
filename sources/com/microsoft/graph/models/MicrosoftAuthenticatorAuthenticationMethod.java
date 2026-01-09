package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MicrosoftAuthenticatorAuthenticationMethod extends AuthenticationMethod {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f35044d;
    @a
    @c(alternate = {"DeviceTag"}, value = "deviceTag")

    /* renamed from: e  reason: collision with root package name */
    public String f35045e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f35046f;
    @a
    @c(alternate = {"PhoneAppVersion"}, value = "phoneAppVersion")

    /* renamed from: g  reason: collision with root package name */
    public String f35047g;
    @a
    @c(alternate = {"Device"}, value = b9.h.G)

    /* renamed from: h  reason: collision with root package name */
    public Device f35048h;

    @Override // com.microsoft.graph.models.AuthenticationMethod, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
