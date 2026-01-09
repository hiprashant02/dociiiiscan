package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FileAttachment extends Attachment {
    @a
    @c(alternate = {"ContentBytes"}, value = "contentBytes")

    /* renamed from: i  reason: collision with root package name */
    public byte[] f33796i;
    @a
    @c(alternate = {"ContentId"}, value = "contentId")

    /* renamed from: j  reason: collision with root package name */
    public String f33797j;
    @a
    @c(alternate = {"ContentLocation"}, value = "contentLocation")

    /* renamed from: k  reason: collision with root package name */
    public String f33798k;

    @Override // com.microsoft.graph.models.Attachment, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
