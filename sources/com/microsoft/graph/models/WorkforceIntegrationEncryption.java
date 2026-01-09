package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.dto.Credential;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkforceIntegrationEncryption implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39333a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39334b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Protocol"}, value = b9.i.C)

    /* renamed from: c  reason: collision with root package name */
    public WorkforceIntegrationEncryptionProtocol f39335c;
    @a
    @c(alternate = {"Secret"}, value = Credential.SerializedNames.SECRET)

    /* renamed from: d  reason: collision with root package name */
    public String f39336d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39334b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
