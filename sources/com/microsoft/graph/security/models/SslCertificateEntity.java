package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.PhysicalAddress;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SslCertificateEntity implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39944a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39945b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Address"}, value = "address")

    /* renamed from: c  reason: collision with root package name */
    public PhysicalAddress f39946c;
    @a
    @c(alternate = {"AlternateNames"}, value = "alternateNames")

    /* renamed from: d  reason: collision with root package name */
    public List<String> f39947d;
    @a
    @c(alternate = {"CommonName"}, value = "commonName")

    /* renamed from: e  reason: collision with root package name */
    public String f39948e;
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: f  reason: collision with root package name */
    public String f39949f;
    @a
    @c(alternate = {"GivenName"}, value = "givenName")

    /* renamed from: g  reason: collision with root package name */
    public String f39950g;
    @a
    @c(alternate = {"OrganizationName"}, value = "organizationName")

    /* renamed from: h  reason: collision with root package name */
    public String f39951h;
    @a
    @c(alternate = {"OrganizationUnitName"}, value = "organizationUnitName")

    /* renamed from: i  reason: collision with root package name */
    public String f39952i;
    @a
    @c(alternate = {"SerialNumber"}, value = "serialNumber")

    /* renamed from: j  reason: collision with root package name */
    public String f39953j;
    @a
    @c(alternate = {"Surname"}, value = "surname")

    /* renamed from: k  reason: collision with root package name */
    public String f39954k;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39945b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
