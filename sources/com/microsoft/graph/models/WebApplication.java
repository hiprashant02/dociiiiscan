package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WebApplication implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38608a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38609b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"HomePageUrl"}, value = "homePageUrl")

    /* renamed from: c  reason: collision with root package name */
    public String f38610c;
    @a
    @c(alternate = {"ImplicitGrantSettings"}, value = "implicitGrantSettings")

    /* renamed from: d  reason: collision with root package name */
    public ImplicitGrantSettings f38611d;
    @a
    @c(alternate = {"LogoutUrl"}, value = "logoutUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f38612e;
    @a
    @c(alternate = {"RedirectUris"}, value = "redirectUris")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f38613f;
    @a
    @c(alternate = {"RedirectUriSettings"}, value = "redirectUriSettings")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<RedirectUriSettings> f38614g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38609b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
