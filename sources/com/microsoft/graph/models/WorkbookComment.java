package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.WorkbookCommentReplyCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookComment extends Entity {
    @a
    @c(alternate = {"Content"}, value = "content")

    /* renamed from: d  reason: collision with root package name */
    public String f39169d;
    @a
    @c(alternate = {"ContentType"}, value = "contentType")

    /* renamed from: e  reason: collision with root package name */
    public String f39170e;
    @a
    @c(alternate = {"Replies"}, value = "replies")

    /* renamed from: f  reason: collision with root package name */
    public WorkbookCommentReplyCollectionPage f39171f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("replies")) {
            this.f39171f = (WorkbookCommentReplyCollectionPage) g0Var.b(kVar.s("replies"), WorkbookCommentReplyCollectionPage.class);
        }
    }
}
