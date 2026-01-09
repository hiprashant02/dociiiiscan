package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConditionalAccessSessionControls implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32445a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32446b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ApplicationEnforcedRestrictions"}, value = "applicationEnforcedRestrictions")

    /* renamed from: c  reason: collision with root package name */
    public ApplicationEnforcedRestrictionsSessionControl f32447c;
    @a
    @c(alternate = {"CloudAppSecurity"}, value = "cloudAppSecurity")

    /* renamed from: d  reason: collision with root package name */
    public CloudAppSecuritySessionControl f32448d;
    @a
    @c(alternate = {"DisableResilienceDefaults"}, value = "disableResilienceDefaults")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f32449e;
    @a
    @c(alternate = {"PersistentBrowser"}, value = "persistentBrowser")

    /* renamed from: f  reason: collision with root package name */
    public PersistentBrowserSessionControl f32450f;
    @a
    @c(alternate = {"SignInFrequency"}, value = "signInFrequency")

    /* renamed from: g  reason: collision with root package name */
    public SignInFrequencySessionControl f32451g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32446b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
