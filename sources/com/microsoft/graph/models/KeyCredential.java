package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class KeyCredential implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34377a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34378b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CustomKeyIdentifier"}, value = "customKeyIdentifier")

    /* renamed from: c  reason: collision with root package name */
    public byte[] f34379c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f34380d;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f34381e;
    @a
    @c(alternate = {"Key"}, value = b9.h.W)

    /* renamed from: f  reason: collision with root package name */
    public byte[] f34382f;
    @a
    @c(alternate = {"KeyId"}, value = "keyId")

    /* renamed from: g  reason: collision with root package name */
    public UUID f34383g;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f34384h;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: i  reason: collision with root package name */
    public String f34385i;
    @a
    @c(alternate = {"Usage"}, value = "usage")

    /* renamed from: j  reason: collision with root package name */
    public String f34386j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34378b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
