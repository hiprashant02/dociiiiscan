package com.pgl.ssdk;

import com.pgl.ssdk.y0;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
/* loaded from: classes3.dex */
public class z0<T extends y0> {

    /* renamed from: a  reason: collision with root package name */
    private int f40606a;

    /* renamed from: b  reason: collision with root package name */
    private BlockingQueue<T> f40607b = new LinkedBlockingQueue();

    private z0(int i10) {
        this.f40606a = i10;
    }

    public static z0 a(int i10) {
        return new z0(i10);
    }

    public T a() {
        return this.f40607b.poll();
    }
}
