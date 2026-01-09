package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.i;
import com.google.gson.k;
import com.ironsource.c9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class VisualInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38573a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38574b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Attribution"}, value = c9.f23819c)

    /* renamed from: c  reason: collision with root package name */
    public ImageInfo f38575c;
    @a
    @c(alternate = {"BackgroundColor"}, value = "backgroundColor")

    /* renamed from: d  reason: collision with root package name */
    public String f38576d;
    @a
    @c(alternate = {"Content"}, value = "content")

    /* renamed from: e  reason: collision with root package name */
    public i f38577e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f38578f;
    @a
    @c(alternate = {"DisplayText"}, value = "displayText")

    /* renamed from: g  reason: collision with root package name */
    public String f38579g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38574b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
