package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SignInFrequencySessionControl extends ConditionalAccessSessionControl {
    @a
    @c(alternate = {"AuthenticationType"}, value = "authenticationType")

    /* renamed from: d  reason: collision with root package name */
    public SignInFrequencyAuthenticationType f37131d;
    @a
    @c(alternate = {"FrequencyInterval"}, value = "frequencyInterval")

    /* renamed from: e  reason: collision with root package name */
    public SignInFrequencyInterval f37132e;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: f  reason: collision with root package name */
    public SigninFrequencyType f37133f;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: g  reason: collision with root package name */
    public Integer f37134g;

    @Override // com.microsoft.graph.models.ConditionalAccessSessionControl, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
