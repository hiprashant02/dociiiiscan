package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceLogCollectionResponse extends Entity {
    @a
    @c(alternate = {"EnrolledByUser"}, value = "enrolledByUser")

    /* renamed from: d  reason: collision with root package name */
    public String f33129d;
    @a
    @c(alternate = {"ExpirationDateTimeUTC"}, value = "expirationDateTimeUTC")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f33130e;
    @a
    @c(alternate = {"InitiatedByUserPrincipalName"}, value = "initiatedByUserPrincipalName")

    /* renamed from: f  reason: collision with root package name */
    public String f33131f;
    @a
    @c(alternate = {"ManagedDeviceId"}, value = "managedDeviceId")

    /* renamed from: g  reason: collision with root package name */
    public UUID f33132g;
    @a
    @c(alternate = {"ReceivedDateTimeUTC"}, value = "receivedDateTimeUTC")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f33133h;
    @a
    @c(alternate = {"RequestedDateTimeUTC"}, value = "requestedDateTimeUTC")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f33134i;
    @a
    @c(alternate = {"SizeInKB"}, value = "sizeInKB")

    /* renamed from: j  reason: collision with root package name */
    public Double f33135j;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: k  reason: collision with root package name */
    public AppLogUploadState f33136k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
