package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MailboxSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34665a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34666b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ArchiveFolder"}, value = "archiveFolder")

    /* renamed from: c  reason: collision with root package name */
    public String f34667c;
    @a
    @c(alternate = {"AutomaticRepliesSetting"}, value = "automaticRepliesSetting")

    /* renamed from: d  reason: collision with root package name */
    public AutomaticRepliesSetting f34668d;
    @a
    @c(alternate = {"DateFormat"}, value = "dateFormat")

    /* renamed from: e  reason: collision with root package name */
    public String f34669e;
    @a
    @c(alternate = {"DelegateMeetingMessageDeliveryOptions"}, value = "delegateMeetingMessageDeliveryOptions")

    /* renamed from: f  reason: collision with root package name */
    public DelegateMeetingMessageDeliveryOptions f34670f;
    @a
    @c(alternate = {"Language"}, value = BoxUser.FIELD_LANGUAGE)

    /* renamed from: g  reason: collision with root package name */
    public LocaleInfo f34671g;
    @a
    @c(alternate = {"TimeFormat"}, value = "timeFormat")

    /* renamed from: h  reason: collision with root package name */
    public String f34672h;
    @a
    @c(alternate = {"TimeZone"}, value = "timeZone")

    /* renamed from: i  reason: collision with root package name */
    public String f34673i;
    @a
    @c(alternate = {"UserPurpose"}, value = "userPurpose")

    /* renamed from: j  reason: collision with root package name */
    public UserPurpose f34674j;
    @a
    @c(alternate = {"WorkingHours"}, value = "workingHours")

    /* renamed from: k  reason: collision with root package name */
    public WorkingHours f34675k;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34666b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
