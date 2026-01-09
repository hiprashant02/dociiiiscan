package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RequestSignatureVerification implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36419a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36420b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowedWeakAlgorithms"}, value = "allowedWeakAlgorithms")

    /* renamed from: c  reason: collision with root package name */
    public EnumSet<WeakAlgorithms> f36421c;
    @a
    @c(alternate = {"IsSignedRequestRequired"}, value = "isSignedRequestRequired")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f36422d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36420b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
