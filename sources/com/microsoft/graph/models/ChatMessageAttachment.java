package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChatMessageAttachment implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32211a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32212b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Content"}, value = "content")

    /* renamed from: c  reason: collision with root package name */
    public String f32213c;
    @a
    @c(alternate = {"ContentType"}, value = "contentType")

    /* renamed from: d  reason: collision with root package name */
    public String f32214d;
    @a
    @c(alternate = {"ContentUrl"}, value = "contentUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f32215e;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: f  reason: collision with root package name */
    public String f32216f;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: g  reason: collision with root package name */
    public String f32217g;
    @a
    @c(alternate = {"TeamsAppId"}, value = "teamsAppId")

    /* renamed from: h  reason: collision with root package name */
    public String f32218h;
    @a
    @c(alternate = {"ThumbnailUrl"}, value = "thumbnailUrl")

    /* renamed from: i  reason: collision with root package name */
    public String f32219i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32212b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
