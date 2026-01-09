package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConditionalAccessGrantControls implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32404a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32405b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BuiltInControls"}, value = "builtInControls")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<ConditionalAccessGrantControl> f32406c;
    @a
    @c(alternate = {"CustomAuthenticationFactors"}, value = "customAuthenticationFactors")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f32407d;
    @a
    @c(alternate = {"Operator"}, value = "operator")

    /* renamed from: e  reason: collision with root package name */
    public String f32408e;
    @a
    @c(alternate = {"TermsOfUse"}, value = "termsOfUse")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f32409f;
    @a
    @c(alternate = {"AuthenticationStrength"}, value = "authenticationStrength")

    /* renamed from: g  reason: collision with root package name */
    public AuthenticationStrengthPolicy f32410g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32405b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
