package com.bykv.vk.openvk.preload.geckox.e.a;

import java.io.File;
import java.io.InputStream;
/* compiled from: FileLoader.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private File f10492a;

    public a() {
    }

    public a(File file) {
        this.f10492a = file;
    }

    protected abstract InputStream a(File file, String str);

    public final InputStream a(String str) {
        return a(this.f10492a, str);
    }

    protected abstract boolean b(File file, String str);

    public final boolean b(String str) {
        return b(this.f10492a, str);
    }
}
