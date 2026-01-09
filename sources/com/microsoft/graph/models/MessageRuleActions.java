package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MessageRuleActions implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34991a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34992b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AssignCategories"}, value = "assignCategories")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<String> f34993c;
    @a
    @c(alternate = {"CopyToFolder"}, value = "copyToFolder")

    /* renamed from: d  reason: collision with root package name */
    public String f34994d;
    @a
    @c(alternate = {"Delete"}, value = "delete")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f34995e;
    @a
    @c(alternate = {"ForwardAsAttachmentTo"}, value = "forwardAsAttachmentTo")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<Recipient> f34996f;
    @a
    @c(alternate = {"ForwardTo"}, value = "forwardTo")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<Recipient> f34997g;
    @a
    @c(alternate = {"MarkAsRead"}, value = "markAsRead")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f34998h;
    @a
    @c(alternate = {"MarkImportance"}, value = "markImportance")

    /* renamed from: i  reason: collision with root package name */
    public Importance f34999i;
    @a
    @c(alternate = {"MoveToFolder"}, value = "moveToFolder")

    /* renamed from: j  reason: collision with root package name */
    public String f35000j;
    @a
    @c(alternate = {"PermanentDelete"}, value = "permanentDelete")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f35001k;
    @a
    @c(alternate = {"RedirectTo"}, value = "redirectTo")

    /* renamed from: l  reason: collision with root package name */
    public java.util.List<Recipient> f35002l;
    @a
    @c(alternate = {"StopProcessingRules"}, value = "stopProcessingRules")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f35003m;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34992b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
