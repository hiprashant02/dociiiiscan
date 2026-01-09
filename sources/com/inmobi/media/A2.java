package com.inmobi.media;

import java.util.concurrent.FutureTask;
/* loaded from: classes4.dex */
public final class A2 extends FutureTask implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public volatile V9 f21299a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A2(Runnable runnable, V9 priority) {
        super(runnable, null);
        kotlin.jvm.internal.r.g(priority, "priority");
        this.f21299a = priority;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        A2 other = (A2) obj;
        kotlin.jvm.internal.r.g(other, "other");
        return kotlin.jvm.internal.r.i(this.f21299a.f22027a, other.f21299a.f22027a);
    }
}
