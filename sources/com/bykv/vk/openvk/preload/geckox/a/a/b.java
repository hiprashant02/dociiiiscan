package com.bykv.vk.openvk.preload.geckox.a.a;

import java.io.File;
import java.util.List;
/* compiled from: CachePolicy.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f10398a = new d();

    /* renamed from: b  reason: collision with root package name */
    public static final b f10399b;

    /* renamed from: c  reason: collision with root package name */
    protected a f10400c;

    /* renamed from: d  reason: collision with root package name */
    protected File f10401d;

    /* renamed from: e  reason: collision with root package name */
    protected List<String> f10402e;

    static {
        new f();
        f10399b = new e();
    }

    public abstract void a();

    public void a(a aVar, File file, List<String> list) {
        this.f10400c = aVar;
        this.f10401d = file;
        this.f10402e = list;
    }
}
