package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationRule implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37431a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37432b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ContainerFilter"}, value = "containerFilter")

    /* renamed from: c  reason: collision with root package name */
    public ContainerFilter f37433c;
    @a
    @c(alternate = {"Editable"}, value = "editable")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f37434d;
    @a
    @c(alternate = {"GroupFilter"}, value = "groupFilter")

    /* renamed from: e  reason: collision with root package name */
    public GroupFilter f37435e;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: f  reason: collision with root package name */
    public String f37436f;
    @a
    @c(alternate = {"Metadata"}, value = "metadata")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<StringKeyStringValuePair> f37437g;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: h  reason: collision with root package name */
    public String f37438h;
    @a
    @c(alternate = {"ObjectMappings"}, value = "objectMappings")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<ObjectMapping> f37439i;
    @a
    @c(alternate = {"Priority"}, value = "priority")

    /* renamed from: j  reason: collision with root package name */
    public Integer f37440j;
    @a
    @c(alternate = {"SourceDirectoryName"}, value = "sourceDirectoryName")

    /* renamed from: k  reason: collision with root package name */
    public String f37441k;
    @a
    @c(alternate = {"TargetDirectoryName"}, value = "targetDirectoryName")

    /* renamed from: l  reason: collision with root package name */
    public String f37442l;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37432b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
