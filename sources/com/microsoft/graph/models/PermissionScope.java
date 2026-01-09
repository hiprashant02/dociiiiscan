package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PermissionScope implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35636a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35637b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AdminConsentDescription"}, value = "adminConsentDescription")

    /* renamed from: c  reason: collision with root package name */
    public String f35638c;
    @a
    @c(alternate = {"AdminConsentDisplayName"}, value = "adminConsentDisplayName")

    /* renamed from: d  reason: collision with root package name */
    public String f35639d;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: e  reason: collision with root package name */
    public UUID f35640e;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f35641f;
    @a
    @c(alternate = {"Origin"}, value = "origin")

    /* renamed from: g  reason: collision with root package name */
    public String f35642g;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: h  reason: collision with root package name */
    public String f35643h;
    @a
    @c(alternate = {"UserConsentDescription"}, value = "userConsentDescription")

    /* renamed from: i  reason: collision with root package name */
    public String f35644i;
    @a
    @c(alternate = {"UserConsentDisplayName"}, value = "userConsentDisplayName")

    /* renamed from: j  reason: collision with root package name */
    public String f35645j;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: k  reason: collision with root package name */
    public String f35646k;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35637b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
