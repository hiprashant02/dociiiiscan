package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FileSecurityState implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33812a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33813b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"FileHash"}, value = "fileHash")

    /* renamed from: c  reason: collision with root package name */
    public FileHash f33814c;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: d  reason: collision with root package name */
    public String f33815d;
    @a
    @c(alternate = {"Path"}, value = "path")

    /* renamed from: e  reason: collision with root package name */
    public String f33816e;
    @a
    @c(alternate = {"RiskScore"}, value = "riskScore")

    /* renamed from: f  reason: collision with root package name */
    public String f33817f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33813b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
