package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PhoneAuthenticationMethod extends AuthenticationMethod {
    @a
    @c(alternate = {"PhoneNumber"}, value = "phoneNumber")

    /* renamed from: d  reason: collision with root package name */
    public String f35682d;
    @a
    @c(alternate = {"PhoneType"}, value = b9.i.S)

    /* renamed from: e  reason: collision with root package name */
    public AuthenticationPhoneType f35683e;
    @a
    @c(alternate = {"SmsSignInState"}, value = "smsSignInState")

    /* renamed from: f  reason: collision with root package name */
    public AuthenticationMethodSignInState f35684f;

    @Override // com.microsoft.graph.models.AuthenticationMethod, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
