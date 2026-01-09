package mj;

import com.ironsource.mediationsdk.logger.IronSourceError;
import okhttp3.internal.http2.Header;
/* compiled from: Header.java */
/* loaded from: classes5.dex */
public final class c {

    /* renamed from: d  reason: collision with root package name */
    public static final okio.h f48881d = okio.h.d(Header.RESPONSE_STATUS_UTF8);

    /* renamed from: e  reason: collision with root package name */
    public static final okio.h f48882e = okio.h.d(Header.TARGET_METHOD_UTF8);

    /* renamed from: f  reason: collision with root package name */
    public static final okio.h f48883f = okio.h.d(Header.TARGET_PATH_UTF8);

    /* renamed from: g  reason: collision with root package name */
    public static final okio.h f48884g = okio.h.d(Header.TARGET_SCHEME_UTF8);

    /* renamed from: h  reason: collision with root package name */
    public static final okio.h f48885h = okio.h.d(Header.TARGET_AUTHORITY_UTF8);

    /* renamed from: i  reason: collision with root package name */
    public static final okio.h f48886i = okio.h.d(":host");

    /* renamed from: j  reason: collision with root package name */
    public static final okio.h f48887j = okio.h.d(":version");

    /* renamed from: a  reason: collision with root package name */
    public final okio.h f48888a;

    /* renamed from: b  reason: collision with root package name */
    public final okio.h f48889b;

    /* renamed from: c  reason: collision with root package name */
    final int f48890c;

    public c(String str, String str2) {
        this(okio.h.d(str), okio.h.d(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!this.f48888a.equals(cVar.f48888a) || !this.f48889b.equals(cVar.f48889b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f48888a.hashCode()) * 31) + this.f48889b.hashCode();
    }

    public String toString() {
        return String.format("%s: %s", this.f48888a.y(), this.f48889b.y());
    }

    public c(okio.h hVar, String str) {
        this(hVar, okio.h.d(str));
    }

    public c(okio.h hVar, okio.h hVar2) {
        this.f48888a = hVar;
        this.f48889b = hVar2;
        this.f48890c = hVar.u() + 32 + hVar2.u();
    }
}
