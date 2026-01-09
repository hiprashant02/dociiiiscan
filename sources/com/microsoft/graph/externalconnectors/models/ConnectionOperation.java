package com.microsoft.graph.externalconnectors.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.models.PublicError;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConnectionOperation extends Entity {
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: d  reason: collision with root package name */
    public PublicError f30480d;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: e  reason: collision with root package name */
    public ConnectionOperationStatus f30481e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
