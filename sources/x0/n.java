package x0;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
/* compiled from: InputContentInfoCompat.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    private final c f54614a;

    /* compiled from: InputContentInfoCompat.java */
    /* loaded from: classes.dex */
    private interface c {
        Object a();

        Uri b();

        void c();

        Uri d();

        ClipDescription getDescription();
    }

    public n(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f54614a = new a(uri, clipDescription, uri2);
        } else {
            this.f54614a = new b(uri, clipDescription, uri2);
        }
    }

    public static n f(Object obj) {
        if (obj == null || Build.VERSION.SDK_INT < 25) {
            return null;
        }
        return new n(new a(obj));
    }

    public Uri a() {
        return this.f54614a.b();
    }

    public ClipDescription b() {
        return this.f54614a.getDescription();
    }

    public Uri c() {
        return this.f54614a.d();
    }

    public void d() {
        this.f54614a.c();
    }

    public Object e() {
        return this.f54614a.a();
    }

    /* compiled from: InputContentInfoCompat.java */
    /* loaded from: classes.dex */
    private static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final InputContentInfo f54615a;

        a(Object obj) {
            this.f54615a = e.a(obj);
        }

        @Override // x0.n.c
        public Object a() {
            return this.f54615a;
        }

        @Override // x0.n.c
        public Uri b() {
            Uri contentUri;
            contentUri = this.f54615a.getContentUri();
            return contentUri;
        }

        @Override // x0.n.c
        public void c() {
            this.f54615a.requestPermission();
        }

        @Override // x0.n.c
        public Uri d() {
            Uri linkUri;
            linkUri = this.f54615a.getLinkUri();
            return linkUri;
        }

        @Override // x0.n.c
        public ClipDescription getDescription() {
            ClipDescription description;
            description = this.f54615a.getDescription();
            return description;
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            i.a();
            this.f54615a = h.a(uri, clipDescription, uri2);
        }
    }

    private n(c cVar) {
        this.f54614a = cVar;
    }

    /* compiled from: InputContentInfoCompat.java */
    /* loaded from: classes.dex */
    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f54616a;

        /* renamed from: b  reason: collision with root package name */
        private final ClipDescription f54617b;

        /* renamed from: c  reason: collision with root package name */
        private final Uri f54618c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f54616a = uri;
            this.f54617b = clipDescription;
            this.f54618c = uri2;
        }

        @Override // x0.n.c
        public Object a() {
            return null;
        }

        @Override // x0.n.c
        public Uri b() {
            return this.f54616a;
        }

        @Override // x0.n.c
        public Uri d() {
            return this.f54618c;
        }

        @Override // x0.n.c
        public ClipDescription getDescription() {
            return this.f54617b;
        }

        @Override // x0.n.c
        public void c() {
        }
    }
}
