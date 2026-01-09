package com.inmobi.media;
/* loaded from: classes4.dex */
public abstract class S1 {

    /* renamed from: a  reason: collision with root package name */
    public String f21953a;

    /* renamed from: b  reason: collision with root package name */
    public long f21954b;

    /* renamed from: c  reason: collision with root package name */
    public int f21955c;

    /* renamed from: d  reason: collision with root package name */
    public String f21956d;

    public S1(String eventType, String str) {
        kotlin.jvm.internal.r.g(eventType, "eventType");
        this.f21953a = eventType;
        this.f21956d = str;
        this.f21954b = System.currentTimeMillis();
    }

    public final String a() {
        String str = this.f21956d;
        if (str == null) {
            return "";
        }
        return str;
    }
}
