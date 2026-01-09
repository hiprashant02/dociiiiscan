package com.inmobi.media;

import com.google.api.client.http.UrlEncodedParser;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.rb  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1063rb extends C0973l9 {
    public final AtomicBoolean A;

    /* renamed from: y  reason: collision with root package name */
    public final int f22896y;

    /* renamed from: z  reason: collision with root package name */
    public final int f22897z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1063rb(String url, Kc kc2, String str, int i10, int i11) {
        super("POST", url, kc2, C1084t4.a(C1084t4.f22928a, false, 1, null), (InterfaceC0879f5) null, UrlEncodedParser.CONTENT_TYPE, 64);
        kotlin.jvm.internal.r.g("POST", "requestType");
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(UrlEncodedParser.CONTENT_TYPE, "requestContentType");
        this.f22896y = i10;
        this.f22897z = i11;
        this.f22673m = str;
        this.A = new AtomicBoolean(false);
    }
}
