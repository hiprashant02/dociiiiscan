package com.inmobi.media;

import java.util.Map;
/* renamed from: com.inmobi.media.m9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0988m9 {

    /* renamed from: a  reason: collision with root package name */
    public String f22718a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f22719b;

    /* renamed from: c  reason: collision with root package name */
    public C0928i9 f22720c;

    /* renamed from: d  reason: collision with root package name */
    public int f22721d;

    /* renamed from: e  reason: collision with root package name */
    public Map f22722e;

    public final String a() {
        String str = this.f22718a;
        if (str == null) {
            String a10 = AbstractC0943j9.a(this.f22719b);
            this.f22718a = a10;
            return a10;
        }
        return str;
    }

    public final boolean b() {
        if (this.f22720c != null) {
            return true;
        }
        return false;
    }
}
