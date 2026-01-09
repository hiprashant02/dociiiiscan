package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppLogCollectionRequest extends Entity {
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f31315d;
    @a
    @c(alternate = {"CustomLogFolders"}, value = "customLogFolders")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f31316e;
    @a
    @c(alternate = {"ErrorMessage"}, value = "errorMessage")

    /* renamed from: f  reason: collision with root package name */
    public String f31317f;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: g  reason: collision with root package name */
    public AppLogUploadState f31318g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
