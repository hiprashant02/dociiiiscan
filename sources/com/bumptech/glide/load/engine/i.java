package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
/* compiled from: DiskCacheStrategy.java */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f9680a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final i f9681b = new b();

    /* renamed from: c  reason: collision with root package name */
    public static final i f9682c = new c();

    /* renamed from: d  reason: collision with root package name */
    public static final i f9683d = new d();

    /* renamed from: e  reason: collision with root package name */
    public static final i f9684e = new e();

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    class a extends i {
        a() {
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean c(DataSource dataSource) {
            if (dataSource == DataSource.REMOTE) {
                return true;
            }
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            if (dataSource != DataSource.RESOURCE_DISK_CACHE && dataSource != DataSource.MEMORY_CACHE) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    class b extends i {
        b() {
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    class c extends i {
        c() {
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean c(DataSource dataSource) {
            if (dataSource != DataSource.DATA_DISK_CACHE && dataSource != DataSource.MEMORY_CACHE) {
                return true;
            }
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    class d extends i {
        d() {
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            if (dataSource != DataSource.RESOURCE_DISK_CACHE && dataSource != DataSource.MEMORY_CACHE) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    class e extends i {
        e() {
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean c(DataSource dataSource) {
            if (dataSource == DataSource.REMOTE) {
                return true;
            }
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy) {
            if (((z10 && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED) {
                return true;
            }
            return false;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource dataSource);

    public abstract boolean d(boolean z10, DataSource dataSource, EncodeStrategy encodeStrategy);
}
