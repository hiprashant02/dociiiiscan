package com.ironsource;

import java.util.ArrayList;
/* loaded from: classes4.dex */
public class q8 {

    /* renamed from: a  reason: collision with root package name */
    private a f26824a = a.NOT_READY;

    /* renamed from: b  reason: collision with root package name */
    private ArrayList f26825b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private String f26826c;

    /* loaded from: classes4.dex */
    enum a {
        NOT_READY,
        READY
    }

    public q8(String str) {
        this.f26826c = str;
    }

    public synchronized void a() {
        Object[] array = this.f26825b.toArray();
        for (int i10 = 0; i10 < array.length; i10++) {
            ((Runnable) array[i10]).run();
            array[i10] = null;
        }
        this.f26825b.clear();
    }

    public synchronized void b() {
        this.f26824a = a.NOT_READY;
    }

    public synchronized void c() {
        this.f26824a = a.READY;
    }

    public synchronized void a(Runnable runnable) {
        if (this.f26824a != a.READY) {
            this.f26825b.add(runnable);
        } else {
            runnable.run();
        }
    }
}
