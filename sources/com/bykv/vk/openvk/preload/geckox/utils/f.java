package com.bykv.vk.openvk.preload.geckox.utils;

import java.util.concurrent.Executor;
/* compiled from: PiecemealSerialExecutor.java */
/* loaded from: classes.dex */
public class f implements Executor {

    /* renamed from: a  reason: collision with root package name */
    private static volatile f f10563a;

    public static f a() {
        if (f10563a == null) {
            synchronized (f.class) {
                if (f10563a == null) {
                    f10563a = new f();
                }
            }
        }
        return f10563a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bykv.vk.openvk.preload.geckox.b.p().execute(runnable);
    }
}
