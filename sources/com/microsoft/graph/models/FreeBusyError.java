package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FreeBusyError implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33858a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33859b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {AuthenticationConstants.BUNDLE_MESSAGE}, value = "message")

    /* renamed from: c  reason: collision with root package name */
    public String f33860c;
    @a
    @c(alternate = {"ResponseCode"}, value = "responseCode")

    /* renamed from: d  reason: collision with root package name */
    public String f33861d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33859b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
