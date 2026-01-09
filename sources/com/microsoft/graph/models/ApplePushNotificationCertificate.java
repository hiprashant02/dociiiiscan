package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ApplePushNotificationCertificate extends Entity {
    @a
    @c(alternate = {"AppleIdentifier"}, value = "appleIdentifier")

    /* renamed from: d  reason: collision with root package name */
    public String f31348d;
    @a
    @c(alternate = {"Certificate"}, value = "certificate")

    /* renamed from: e  reason: collision with root package name */
    public String f31349e;
    @a
    @c(alternate = {"CertificateSerialNumber"}, value = "certificateSerialNumber")

    /* renamed from: f  reason: collision with root package name */
    public String f31350f;
    @a
    @c(alternate = {"CertificateUploadFailureReason"}, value = "certificateUploadFailureReason")

    /* renamed from: g  reason: collision with root package name */
    public String f31351g;
    @a
    @c(alternate = {"CertificateUploadStatus"}, value = "certificateUploadStatus")

    /* renamed from: h  reason: collision with root package name */
    public String f31352h;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f31353i;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f31354j;
    @a
    @c(alternate = {"TopicIdentifier"}, value = "topicIdentifier")

    /* renamed from: k  reason: collision with root package name */
    public String f31355k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
