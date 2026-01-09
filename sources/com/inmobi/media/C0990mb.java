package com.inmobi.media;

import java.util.HashMap;
/* renamed from: com.inmobi.media.mb  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0990mb {

    /* renamed from: a  reason: collision with root package name */
    public final String f22723a;

    /* renamed from: b  reason: collision with root package name */
    public final EnumC0945jb f22724b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f22725c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f22726d;

    /* renamed from: e  reason: collision with root package name */
    public final String f22727e;

    /* renamed from: f  reason: collision with root package name */
    public final EnumC0960kb f22728f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f22729g;

    /* renamed from: h  reason: collision with root package name */
    public final C0975lb f22730h;

    /* renamed from: i  reason: collision with root package name */
    public final int f22731i;

    /* renamed from: j  reason: collision with root package name */
    public final int f22732j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f22733k;

    /* renamed from: l  reason: collision with root package name */
    public C0958k9 f22734l;

    /* renamed from: m  reason: collision with root package name */
    public int f22735m;

    public C0990mb(C0930ib c0930ib) {
        boolean z10;
        int i10;
        boolean z11;
        kotlin.jvm.internal.r.f(C0990mb.class.getSimpleName(), "getSimpleName(...)");
        this.f22723a = c0930ib.f22570a;
        this.f22724b = c0930ib.f22571b;
        this.f22725c = c0930ib.f22572c;
        this.f22726d = c0930ib.f22573d;
        String str = c0930ib.f22574e;
        this.f22727e = str == null ? "" : str;
        this.f22728f = EnumC0960kb.f22647a;
        Boolean bool = c0930ib.f22575f;
        if (bool != null) {
            z10 = bool.booleanValue();
        } else {
            z10 = true;
        }
        this.f22729g = z10;
        this.f22730h = c0930ib.f22576g;
        Integer num = c0930ib.f22577h;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 60000;
        }
        this.f22731i = i10;
        Integer num2 = c0930ib.f22578i;
        this.f22732j = num2 != null ? num2.intValue() : 60000;
        Boolean bool2 = c0930ib.f22579j;
        if (bool2 != null) {
            z11 = bool2.booleanValue();
        } else {
            z11 = false;
        }
        this.f22733k = z11;
    }

    public final String toString() {
        return "URL:" + AbstractC0943j9.a(this.f22723a, this.f22726d) + " | TAG:null | METHOD:" + this.f22724b + " | PAYLOAD:" + this.f22727e + " | HEADERS:" + this.f22725c + " | RETRY_POLICY:" + this.f22730h;
    }
}
