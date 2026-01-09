package g3;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import g3.o;
import java.io.InputStream;
/* compiled from: ResourceLoader.java */
/* loaded from: classes.dex */
public class t<Data> implements o<Integer, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final o<Uri, Data> f42828a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f42829b;

    public t(Resources resources, o<Uri, Data> oVar) {
        this.f42829b = resources;
        this.f42828a = oVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f42829b.getResourcePackageName(num.intValue()) + '/' + this.f42829b.getResourceTypeName(num.intValue()) + '/' + this.f42829b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e10) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num, e10);
                return null;
            }
            return null;
        }
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<Data> a(Integer num, int i10, int i11, b3.d dVar) {
        Uri d10 = d(num);
        if (d10 == null) {
            return null;
        }
        return this.f42828a.a(d10, i10, i11, dVar);
    }

    @Override // g3.o
    /* renamed from: e */
    public boolean b(Integer num) {
        return true;
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements p<Integer, AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f42830a;

        public a(Resources resources) {
            this.f42830a = resources;
        }

        @Override // g3.p
        public o<Integer, AssetFileDescriptor> e(s sVar) {
            return new t(this.f42830a, sVar.d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static class b implements p<Integer, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f42831a;

        public b(Resources resources) {
            this.f42831a = resources;
        }

        @Override // g3.p
        public o<Integer, InputStream> e(s sVar) {
            return new t(this.f42831a, sVar.d(Uri.class, InputStream.class));
        }

        @Override // g3.p
        public void d() {
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static class c implements p<Integer, Uri> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f42832a;

        public c(Resources resources) {
            this.f42832a = resources;
        }

        @Override // g3.p
        public o<Integer, Uri> e(s sVar) {
            return new t(this.f42832a, x.c());
        }

        @Override // g3.p
        public void d() {
        }
    }
}
