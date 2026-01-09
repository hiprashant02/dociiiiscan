package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ResourceVisualization implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36465a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36466b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ContainerDisplayName"}, value = "containerDisplayName")

    /* renamed from: c  reason: collision with root package name */
    public String f36467c;
    @a
    @c(alternate = {"ContainerType"}, value = "containerType")

    /* renamed from: d  reason: collision with root package name */
    public String f36468d;
    @a
    @c(alternate = {"ContainerWebUrl"}, value = "containerWebUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f36469e;
    @a
    @c(alternate = {"MediaType"}, value = "mediaType")

    /* renamed from: f  reason: collision with root package name */
    public String f36470f;
    @a
    @c(alternate = {"PreviewImageUrl"}, value = "previewImageUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f36471g;
    @a
    @c(alternate = {"PreviewText"}, value = "previewText")

    /* renamed from: h  reason: collision with root package name */
    public String f36472h;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: i  reason: collision with root package name */
    public String f36473i;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: j  reason: collision with root package name */
    public String f36474j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36466b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
