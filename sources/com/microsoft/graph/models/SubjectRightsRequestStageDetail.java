package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SubjectRightsRequestStageDetail implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37351a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37352b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: c  reason: collision with root package name */
    public PublicError f37353c;
    @a
    @c(alternate = {"Stage"}, value = b9.h.f23640q)

    /* renamed from: d  reason: collision with root package name */
    public SubjectRightsRequestStage f37354d;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: e  reason: collision with root package name */
    public SubjectRightsRequestStageStatus f37355e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37352b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
