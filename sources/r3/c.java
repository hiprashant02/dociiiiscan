package r3;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
/* compiled from: DrawableCrossFadeFactory.java */
/* loaded from: classes.dex */
public class c implements g<Drawable> {

    /* renamed from: a  reason: collision with root package name */
    private final int f51318a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f51319b;

    /* renamed from: c  reason: collision with root package name */
    private d f51320c;

    /* compiled from: DrawableCrossFadeFactory.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f51321a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f51322b;

        public a() {
            this(300);
        }

        public c a() {
            return new c(this.f51321a, this.f51322b);
        }

        public a(int i10) {
            this.f51321a = i10;
        }
    }

    protected c(int i10, boolean z10) {
        this.f51318a = i10;
        this.f51319b = z10;
    }

    private f<Drawable> b() {
        if (this.f51320c == null) {
            this.f51320c = new d(this.f51318a, this.f51319b);
        }
        return this.f51320c;
    }

    @Override // r3.g
    public f<Drawable> a(DataSource dataSource, boolean z10) {
        if (dataSource == DataSource.MEMORY_CACHE) {
            return e.b();
        }
        return b();
    }
}
