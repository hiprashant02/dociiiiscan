package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceLocalCredential extends Entity {
    @a
    @c(alternate = {"AccountName"}, value = "accountName")

    /* renamed from: d  reason: collision with root package name */
    public String f33121d;
    @a
    @c(alternate = {"AccountSid"}, value = "accountSid")

    /* renamed from: e  reason: collision with root package name */
    public String f33122e;
    @a
    @c(alternate = {"BackupDateTime"}, value = "backupDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f33123f;
    @a
    @c(alternate = {"PasswordBase64"}, value = "passwordBase64")

    /* renamed from: g  reason: collision with root package name */
    public String f33124g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
