package io.grpc.internal;

import com.ironsource.b9;
import java.util.ArrayList;
/* compiled from: InsightBuilder.java */
/* loaded from: classes5.dex */
public final class t0 {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<String> f46070a = new ArrayList<>();

    public t0 a(Object obj) {
        this.f46070a.add(String.valueOf(obj));
        return this;
    }

    public t0 b(String str, Object obj) {
        ArrayList<String> arrayList = this.f46070a;
        arrayList.add(str + b9.i.f23662b + obj);
        return this;
    }

    public String toString() {
        return this.f46070a.toString();
    }
}
