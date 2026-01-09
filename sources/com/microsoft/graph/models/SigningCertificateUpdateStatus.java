package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SigningCertificateUpdateStatus implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37146a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37147b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CertificateUpdateResult"}, value = "certificateUpdateResult")

    /* renamed from: c  reason: collision with root package name */
    public String f37148c;
    @a
    @c(alternate = {"LastRunDateTime"}, value = "lastRunDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f37149d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37147b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
