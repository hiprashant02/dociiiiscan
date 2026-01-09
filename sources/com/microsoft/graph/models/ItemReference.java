package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ItemReference implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34355a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34356b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DriveId"}, value = "driveId")

    /* renamed from: c  reason: collision with root package name */
    public String f34357c;
    @a
    @c(alternate = {"DriveType"}, value = "driveType")

    /* renamed from: d  reason: collision with root package name */
    public String f34358d;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: e  reason: collision with root package name */
    public String f34359e;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: f  reason: collision with root package name */
    public String f34360f;
    @a
    @c(alternate = {"Path"}, value = "path")

    /* renamed from: g  reason: collision with root package name */
    public String f34361g;
    @a
    @c(alternate = {"ShareId"}, value = "shareId")

    /* renamed from: h  reason: collision with root package name */
    public String f34362h;
    @a
    @c(alternate = {"SharepointIds"}, value = "sharepointIds")

    /* renamed from: i  reason: collision with root package name */
    public SharepointIds f34363i;
    @a
    @c(alternate = {"SiteId"}, value = "siteId")

    /* renamed from: j  reason: collision with root package name */
    public String f34364j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34356b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
