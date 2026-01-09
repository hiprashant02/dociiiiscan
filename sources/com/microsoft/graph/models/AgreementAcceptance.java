package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AgreementAcceptance extends Entity {
    @a
    @c(alternate = {"AgreementFileId"}, value = "agreementFileId")

    /* renamed from: d  reason: collision with root package name */
    public String f31103d;
    @a
    @c(alternate = {"AgreementId"}, value = "agreementId")

    /* renamed from: e  reason: collision with root package name */
    public String f31104e;
    @a
    @c(alternate = {"DeviceDisplayName"}, value = "deviceDisplayName")

    /* renamed from: f  reason: collision with root package name */
    public String f31105f;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: g  reason: collision with root package name */
    public String f31106g;
    @a
    @c(alternate = {"DeviceOSType"}, value = "deviceOSType")

    /* renamed from: h  reason: collision with root package name */
    public String f31107h;
    @a
    @c(alternate = {"DeviceOSVersion"}, value = b9.i.f23686n)

    /* renamed from: i  reason: collision with root package name */
    public String f31108i;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f31109j;
    @a
    @c(alternate = {"RecordedDateTime"}, value = "recordedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f31110k;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: l  reason: collision with root package name */
    public AgreementAcceptanceState f31111l;
    @a
    @c(alternate = {"UserDisplayName"}, value = "userDisplayName")

    /* renamed from: m  reason: collision with root package name */
    public String f31112m;
    @a
    @c(alternate = {"UserEmail"}, value = "userEmail")

    /* renamed from: n  reason: collision with root package name */
    public String f31113n;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: o  reason: collision with root package name */
    public String f31114o;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: p  reason: collision with root package name */
    public String f31115p;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
