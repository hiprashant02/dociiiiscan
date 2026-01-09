package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.engine.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* compiled from: LoadPath.java */
/* loaded from: classes.dex */
public class r<Data, ResourceType, Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<Data> f9762a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.core.util.f<List<Throwable>> f9763b;

    /* renamed from: c  reason: collision with root package name */
    private final List<? extends h<Data, ResourceType, Transcode>> f9764c;

    /* renamed from: d  reason: collision with root package name */
    private final String f9765d;

    public r(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<h<Data, ResourceType, Transcode>> list, androidx.core.util.f<List<Throwable>> fVar) {
        this.f9762a = cls;
        this.f9763b = fVar;
        this.f9764c = (List) t3.k.c(list);
        this.f9765d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private t<Transcode> b(com.bumptech.glide.load.data.e<Data> eVar, b3.d dVar, int i10, int i11, h.a<ResourceType> aVar, List<Throwable> list) {
        int size = this.f9764c.size();
        t<Transcode> tVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                tVar = this.f9764c.get(i12).a(eVar, i10, i11, dVar, aVar);
            } catch (GlideException e10) {
                list.add(e10);
            }
            if (tVar != null) {
                break;
            }
        }
        if (tVar != null) {
            return tVar;
        }
        throw new GlideException(this.f9765d, new ArrayList(list));
    }

    public t<Transcode> a(com.bumptech.glide.load.data.e<Data> eVar, b3.d dVar, int i10, int i11, h.a<ResourceType> aVar) {
        List<Throwable> list = (List) t3.k.d(this.f9763b.b());
        try {
            return b(eVar, dVar, i10, i11, aVar, list);
        } finally {
            this.f9763b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f9764c.toArray()) + '}';
    }
}
