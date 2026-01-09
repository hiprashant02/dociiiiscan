package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxOrder;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MediaStream implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34905a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34906b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Direction"}, value = BoxOrder.FIELD_DIRECTION)

    /* renamed from: c  reason: collision with root package name */
    public MediaDirection f34907c;
    @a
    @c(alternate = {"Label"}, value = "label")

    /* renamed from: d  reason: collision with root package name */
    public String f34908d;
    @a
    @c(alternate = {"MediaType"}, value = "mediaType")

    /* renamed from: e  reason: collision with root package name */
    public Modality f34909e;
    @a
    @c(alternate = {"ServerMuted"}, value = "serverMuted")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f34910f;
    @a
    @c(alternate = {"SourceId"}, value = "sourceId")

    /* renamed from: g  reason: collision with root package name */
    public String f34911g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34906b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
