package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MailSearchFolder extends MailFolder {
    @a
    @c(alternate = {"FilterQuery"}, value = "filterQuery")

    /* renamed from: o  reason: collision with root package name */
    public String f34643o;
    @a
    @c(alternate = {"IncludeNestedFolders"}, value = "includeNestedFolders")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f34644p;
    @a
    @c(alternate = {"IsSupported"}, value = "isSupported")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f34645q;
    @a
    @c(alternate = {"SourceFolderIds"}, value = "sourceFolderIds")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<String> f34646r;

    @Override // com.microsoft.graph.models.MailFolder, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
