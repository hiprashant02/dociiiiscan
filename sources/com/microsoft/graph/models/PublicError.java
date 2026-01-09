package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PublicError implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36239a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36240b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Code"}, value = "code")

    /* renamed from: c  reason: collision with root package name */
    public String f36241c;
    @a
    @c(alternate = {"Details"}, value = "details")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<PublicErrorDetail> f36242d;
    @a
    @c(alternate = {"InnerError"}, value = "innerError")

    /* renamed from: e  reason: collision with root package name */
    public PublicInnerError f36243e;
    @a
    @c(alternate = {AuthenticationConstants.BUNDLE_MESSAGE}, value = "message")

    /* renamed from: f  reason: collision with root package name */
    public String f36244f;
    @a
    @c(alternate = {"Target"}, value = "target")

    /* renamed from: g  reason: collision with root package name */
    public String f36245g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36240b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
