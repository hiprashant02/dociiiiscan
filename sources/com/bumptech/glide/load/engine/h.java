package com.bumptech.glide.load.engine;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: DecodePath.java */
/* loaded from: classes.dex */
public class h<DataType, ResourceType, Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<DataType> f9675a;

    /* renamed from: b  reason: collision with root package name */
    private final List<? extends b3.e<DataType, ResourceType>> f9676b;

    /* renamed from: c  reason: collision with root package name */
    private final n3.e<ResourceType, Transcode> f9677c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.core.util.f<List<Throwable>> f9678d;

    /* renamed from: e  reason: collision with root package name */
    private final String f9679e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodePath.java */
    /* loaded from: classes.dex */
    public interface a<ResourceType> {
        t<ResourceType> a(t<ResourceType> tVar);
    }

    public h(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends b3.e<DataType, ResourceType>> list, n3.e<ResourceType, Transcode> eVar, androidx.core.util.f<List<Throwable>> fVar) {
        this.f9675a = cls;
        this.f9676b = list;
        this.f9677c = eVar;
        this.f9678d = fVar;
        this.f9679e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private t<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, b3.d dVar) {
        List<Throwable> list = (List) t3.k.d(this.f9678d.b());
        try {
            return c(eVar, i10, i11, dVar, list);
        } finally {
            this.f9678d.a(list);
        }
    }

    private t<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, b3.d dVar, List<Throwable> list) {
        int size = this.f9676b.size();
        t<ResourceType> tVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            b3.e<DataType, ResourceType> eVar2 = this.f9676b.get(i12);
            try {
                if (eVar2.a(eVar.a(), dVar)) {
                    tVar = eVar2.b(eVar.a(), i10, i11, dVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + eVar2, e10);
                }
                list.add(e10);
            }
            if (tVar != null) {
                break;
            }
        }
        if (tVar != null) {
            return tVar;
        }
        throw new GlideException(this.f9679e, new ArrayList(list));
    }

    public t<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, b3.d dVar, a<ResourceType> aVar) {
        return this.f9677c.a(aVar.a(b(eVar, i10, i11, dVar)), dVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f9675a + ", decoders=" + this.f9676b + ", transcoder=" + this.f9677c + '}';
    }
}
