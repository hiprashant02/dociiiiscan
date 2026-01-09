package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.ironsource.uc;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AgreementFileProperties extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f31121d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f31122e;
    @a
    @c(alternate = {"FileData"}, value = "fileData")

    /* renamed from: f  reason: collision with root package name */
    public AgreementFileData f31123f;
    @a
    @c(alternate = {"FileName"}, value = uc.c.f27944b)

    /* renamed from: g  reason: collision with root package name */
    public String f31124g;
    @a
    @c(alternate = {"IsDefault"}, value = "isDefault")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f31125h;
    @a
    @c(alternate = {"IsMajorVersion"}, value = "isMajorVersion")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f31126i;
    @a
    @c(alternate = {"Language"}, value = BoxUser.FIELD_LANGUAGE)

    /* renamed from: j  reason: collision with root package name */
    public String f31127j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
