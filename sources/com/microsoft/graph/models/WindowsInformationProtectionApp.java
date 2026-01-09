package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsInformationProtectionApp implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38923a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38924b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Denied"}, value = "denied")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f38925c;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f38926d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f38927e;
    @a
    @c(alternate = {"ProductName"}, value = "productName")

    /* renamed from: f  reason: collision with root package name */
    public String f38928f;
    @a
    @c(alternate = {"PublisherName"}, value = "publisherName")

    /* renamed from: g  reason: collision with root package name */
    public String f38929g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38924b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
