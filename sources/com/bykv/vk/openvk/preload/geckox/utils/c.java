package com.bykv.vk.openvk.preload.geckox.utils;

import java.util.concurrent.Executor;
/* compiled from: IOSerialExecutor.java */
/* loaded from: classes.dex */
public class c implements Executor {

    /* renamed from: a  reason: collision with root package name */
    private static volatile c f10561a;

    public static c a() {
        if (f10561a == null) {
            synchronized (c.class) {
                if (f10561a == null) {
                    f10561a = new c();
                }
            }
        }
        return f10561a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bykv.vk.openvk.preload.geckox.b.p().execute(runnable);
    }
}
