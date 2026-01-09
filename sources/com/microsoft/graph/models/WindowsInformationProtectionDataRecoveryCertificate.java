package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsInformationProtectionDataRecoveryCertificate implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38937a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38938b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Certificate"}, value = "certificate")

    /* renamed from: c  reason: collision with root package name */
    public byte[] f38939c;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f38940d;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f38941e;
    @a
    @c(alternate = {"SubjectName"}, value = "subjectName")

    /* renamed from: f  reason: collision with root package name */
    public String f38942f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38938b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
