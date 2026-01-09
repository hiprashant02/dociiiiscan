package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.ironsource.uc;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdProviderConfiguration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FileDetails implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39579a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39580b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"FileName"}, value = uc.c.f27944b)

    /* renamed from: c  reason: collision with root package name */
    public String f39581c;
    @a
    @c(alternate = {"FilePath"}, value = uc.c.f27945c)

    /* renamed from: d  reason: collision with root package name */
    public String f39582d;
    @a
    @c(alternate = {"FilePublisher"}, value = "filePublisher")

    /* renamed from: e  reason: collision with root package name */
    public String f39583e;
    @a
    @c(alternate = {"FileSize"}, value = "fileSize")

    /* renamed from: f  reason: collision with root package name */
    public Long f39584f;
    @a
    @c(alternate = {"Issuer"}, value = OpenIdProviderConfiguration.SerializedNames.ISSUER)

    /* renamed from: g  reason: collision with root package name */
    public String f39585g;
    @a
    @c(alternate = {"Sha1"}, value = "sha1")

    /* renamed from: h  reason: collision with root package name */
    public String f39586h;
    @a
    @c(alternate = {"Sha256"}, value = "sha256")

    /* renamed from: i  reason: collision with root package name */
    public String f39587i;
    @a
    @c(alternate = {"Signer"}, value = "signer")

    /* renamed from: j  reason: collision with root package name */
    public String f39588j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39580b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
