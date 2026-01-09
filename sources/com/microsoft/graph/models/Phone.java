package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Phone implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35676a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35677b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Language"}, value = BoxUser.FIELD_LANGUAGE)

    /* renamed from: c  reason: collision with root package name */
    public String f35678c;
    @a
    @c(alternate = {"Number"}, value = "number")

    /* renamed from: d  reason: collision with root package name */
    public String f35679d;
    @a
    @c(alternate = {"Region"}, value = "region")

    /* renamed from: e  reason: collision with root package name */
    public String f35680e;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: f  reason: collision with root package name */
    public PhoneType f35681f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35677b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
