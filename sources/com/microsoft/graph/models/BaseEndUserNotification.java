package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BaseEndUserNotification implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31739a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31740b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DefaultLanguage"}, value = "defaultLanguage")

    /* renamed from: c  reason: collision with root package name */
    public String f31741c;
    @a
    @c(alternate = {"EndUserNotification"}, value = "endUserNotification")

    /* renamed from: d  reason: collision with root package name */
    public EndUserNotification f31742d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31740b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
