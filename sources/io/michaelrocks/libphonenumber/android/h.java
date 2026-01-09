package io.michaelrocks.libphonenumber.android;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: MultiFileMetadataSourceImpl.java */
/* loaded from: classes5.dex */
final class h implements g {

    /* renamed from: a  reason: collision with root package name */
    private final String f46692a;

    /* renamed from: b  reason: collision with root package name */
    private final String f46693b;

    /* renamed from: c  reason: collision with root package name */
    private final String f46694c;

    /* renamed from: d  reason: collision with root package name */
    private final f f46695d;

    /* renamed from: e  reason: collision with root package name */
    private final ConcurrentHashMap<String, k> f46696e;

    /* renamed from: f  reason: collision with root package name */
    private final ConcurrentHashMap<Integer, k> f46697f;

    h(String str, String str2, String str3, e eVar) {
        this.f46696e = new ConcurrentHashMap<>();
        this.f46697f = new ConcurrentHashMap<>();
        this.f46692a = str;
        this.f46693b = str2;
        this.f46694c = str3;
        this.f46695d = new f(eVar);
    }

    private boolean c(int i10) {
        List<String> list = d.a().get(Integer.valueOf(i10));
        if (list.size() != 1 || !"001".equals(list.get(0))) {
            return false;
        }
        return true;
    }

    @Override // io.michaelrocks.libphonenumber.android.g
    public k a(String str) {
        return this.f46695d.a(str, this.f46696e, this.f46692a);
    }

    @Override // io.michaelrocks.libphonenumber.android.g
    public k b(int i10) {
        if (!c(i10)) {
            return null;
        }
        return this.f46695d.a(Integer.valueOf(i10), this.f46697f, this.f46692a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(e eVar) {
        this("/io/michaelrocks/libphonenumber/android/data/PhoneNumberMetadataProto", "/io/michaelrocks/libphonenumber/android/data/PhoneNumberAlternateFormatsProto", "/io/michaelrocks/libphonenumber/android/data/ShortNumberMetadataProto", eVar);
    }
}
