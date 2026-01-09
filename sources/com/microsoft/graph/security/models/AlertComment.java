package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxComment;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AlertComment implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39383a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39384b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Comment"}, value = BoxComment.TYPE)

    /* renamed from: c  reason: collision with root package name */
    public String f39385c;
    @a
    @c(alternate = {"CreatedByDisplayName"}, value = "createdByDisplayName")

    /* renamed from: d  reason: collision with root package name */
    public String f39386d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39387e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39384b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
