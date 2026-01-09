package com.bumptech.glide.load.engine;

import e3.a;
import java.io.File;
/* compiled from: DataCacheWriter.java */
/* loaded from: classes.dex */
class e<DataType> implements a.b {

    /* renamed from: a  reason: collision with root package name */
    private final b3.a<DataType> f9654a;

    /* renamed from: b  reason: collision with root package name */
    private final DataType f9655b;

    /* renamed from: c  reason: collision with root package name */
    private final b3.d f9656c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(b3.a<DataType> aVar, DataType datatype, b3.d dVar) {
        this.f9654a = aVar;
        this.f9655b = datatype;
        this.f9656c = dVar;
    }

    @Override // e3.a.b
    public boolean a(File file) {
        return this.f9654a.a(this.f9655b, file, this.f9656c);
    }
}
