package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttachmentItem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31461a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31462b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AttachmentType"}, value = "attachmentType")

    /* renamed from: c  reason: collision with root package name */
    public AttachmentType f31463c;
    @a
    @c(alternate = {"ContentId"}, value = "contentId")

    /* renamed from: d  reason: collision with root package name */
    public String f31464d;
    @a
    @c(alternate = {"ContentType"}, value = "contentType")

    /* renamed from: e  reason: collision with root package name */
    public String f31465e;
    @a
    @c(alternate = {"IsInline"}, value = "isInline")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f31466f;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: g  reason: collision with root package name */
    public String f31467g;
    @a
    @c(alternate = {"Size"}, value = "size")

    /* renamed from: h  reason: collision with root package name */
    public Long f31468h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31462b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
