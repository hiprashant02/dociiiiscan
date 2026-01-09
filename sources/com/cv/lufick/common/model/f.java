package com.cv.lufick.common.model;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* compiled from: CategoryModel.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: d  reason: collision with root package name */
    public static final f f13847d = new f(q3.e(R.string.all_docs), 0);

    /* renamed from: e  reason: collision with root package name */
    public static final f f13848e = new f(q3.e(R.string.favourite), 2);

    /* renamed from: f  reason: collision with root package name */
    public static final f f13849f = new f(q3.e(R.string.recent), 1);

    /* renamed from: a  reason: collision with root package name */
    public long f13850a;

    /* renamed from: b  reason: collision with root package name */
    private String f13851b;

    /* renamed from: c  reason: collision with root package name */
    public String f13852c;

    public f(String str, long j10) {
        this.f13851b = str;
        this.f13850a = j10;
    }

    public String a() {
        return this.f13851b;
    }

    public boolean b() {
        long j10 = s6.a.f52285a.f13850a;
        if (j10 != 0 && j10 != 1 && j10 != 2) {
            return true;
        }
        return false;
    }

    public void c(String str) {
        this.f13851b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof f) && this.f13850a == ((f) obj).f13850a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f13850a);
    }

    public f() {
    }
}
