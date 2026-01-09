package e3;

import android.content.Context;
import e3.d;
import java.io.File;
/* compiled from: InternalCacheDiskCacheFactory.java */
/* loaded from: classes.dex */
public final class f extends d {

    /* compiled from: InternalCacheDiskCacheFactory.java */
    /* loaded from: classes.dex */
    class a implements d.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f41823a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f41824b;

        a(Context context, String str) {
            this.f41823a = context;
            this.f41824b = str;
        }

        @Override // e3.d.a
        public File a() {
            File cacheDir = this.f41823a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            if (this.f41824b != null) {
                return new File(cacheDir, this.f41824b);
            }
            return cacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public f(Context context, String str, long j10) {
        super(new a(context, str), j10);
    }
}
