package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChangeNotificationEncryptedContent implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32115a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32116b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Data"}, value = "data")

    /* renamed from: c  reason: collision with root package name */
    public String f32117c;
    @a
    @c(alternate = {"DataKey"}, value = "dataKey")

    /* renamed from: d  reason: collision with root package name */
    public String f32118d;
    @a
    @c(alternate = {"DataSignature"}, value = "dataSignature")

    /* renamed from: e  reason: collision with root package name */
    public String f32119e;
    @a
    @c(alternate = {"EncryptionCertificateId"}, value = "encryptionCertificateId")

    /* renamed from: f  reason: collision with root package name */
    public String f32120f;
    @a
    @c(alternate = {"EncryptionCertificateThumbprint"}, value = "encryptionCertificateThumbprint")

    /* renamed from: g  reason: collision with root package name */
    public String f32121g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32116b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
