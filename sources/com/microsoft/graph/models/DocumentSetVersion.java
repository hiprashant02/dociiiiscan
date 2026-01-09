package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxComment;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DocumentSetVersion extends ListItemVersion {
    @a
    @c(alternate = {"Comment"}, value = BoxComment.TYPE)

    /* renamed from: h  reason: collision with root package name */
    public String f33300h;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: i  reason: collision with root package name */
    public IdentitySet f33301i;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f33302j;
    @a
    @c(alternate = {"Items"}, value = "items")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<DocumentSetVersionItem> f33303k;
    @a
    @c(alternate = {"ShouldCaptureMinorVersion"}, value = "shouldCaptureMinorVersion")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f33304l;

    @Override // com.microsoft.graph.models.ListItemVersion, com.microsoft.graph.models.BaseItemVersion, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
