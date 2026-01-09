package com.microsoft.identity.common.java.storage;

import java.util.function.Function;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StringSeparatedMultiTypeNameValueStorage f40155a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f40156b;

    public /* synthetic */ a(StringSeparatedMultiTypeNameValueStorage stringSeparatedMultiTypeNameValueStorage, String str) {
        this.f40155a = stringSeparatedMultiTypeNameValueStorage;
        this.f40156b = str;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return StringSeparatedMultiTypeNameValueStorage.a(this.f40155a, this.f40156b, (String) obj);
    }
}
