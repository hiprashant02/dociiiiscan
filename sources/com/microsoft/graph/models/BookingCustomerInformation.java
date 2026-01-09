package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingCustomerInformation extends BookingCustomerInformationBase {
    @a
    @c(alternate = {"CustomerId"}, value = "customerId")

    /* renamed from: c  reason: collision with root package name */
    public String f31818c;
    @a
    @c(alternate = {"CustomQuestionAnswers"}, value = "customQuestionAnswers")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<BookingQuestionAnswer> f31819d;
    @a
    @c(alternate = {"EmailAddress"}, value = "emailAddress")

    /* renamed from: e  reason: collision with root package name */
    public String f31820e;
    @a
    @c(alternate = {"Location"}, value = "location")

    /* renamed from: f  reason: collision with root package name */
    public Location f31821f;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: g  reason: collision with root package name */
    public String f31822g;
    @a
    @c(alternate = {"Notes"}, value = "notes")

    /* renamed from: h  reason: collision with root package name */
    public String f31823h;
    @a
    @c(alternate = {"Phone"}, value = BoxUser.FIELD_PHONE)

    /* renamed from: i  reason: collision with root package name */
    public String f31824i;
    @a
    @c(alternate = {"TimeZone"}, value = "timeZone")

    /* renamed from: j  reason: collision with root package name */
    public String f31825j;

    @Override // com.microsoft.graph.models.BookingCustomerInformationBase, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
