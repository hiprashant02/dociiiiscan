package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import com.box.androidsdk.content.models.BoxEvent;
import java.util.Objects;
/* compiled from: ContentInfoCompat.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final f f4850a;

    /* compiled from: ContentInfoCompat.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final c f4851a;

        public a(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f4851a = new b(clipData, i10);
            } else {
                this.f4851a = new C0062d(clipData, i10);
            }
        }

        public d a() {
            return this.f4851a.build();
        }

        public a b(Bundle bundle) {
            this.f4851a.setExtras(bundle);
            return this;
        }

        public a c(int i10) {
            this.f4851a.b(i10);
            return this;
        }

        public a d(Uri uri) {
            this.f4851a.a(uri);
            return this;
        }
    }

    /* compiled from: ContentInfoCompat.java */
    /* loaded from: classes.dex */
    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final ContentInfo.Builder f4852a;

        b(ClipData clipData, int i10) {
            h.a();
            this.f4852a = androidx.core.view.g.a(clipData, i10);
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f4852a.setLinkUri(uri);
        }

        @Override // androidx.core.view.d.c
        public void b(int i10) {
            this.f4852a.setFlags(i10);
        }

        @Override // androidx.core.view.d.c
        public d build() {
            ContentInfo build;
            build = this.f4852a.build();
            return new d(new e(build));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f4852a.setExtras(bundle);
        }
    }

    /* compiled from: ContentInfoCompat.java */
    /* loaded from: classes.dex */
    private interface c {
        void a(Uri uri);

        void b(int i10);

        d build();

        void setExtras(Bundle bundle);
    }

    /* compiled from: ContentInfoCompat.java */
    /* renamed from: androidx.core.view.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0062d implements c {

        /* renamed from: a  reason: collision with root package name */
        ClipData f4853a;

        /* renamed from: b  reason: collision with root package name */
        int f4854b;

        /* renamed from: c  reason: collision with root package name */
        int f4855c;

        /* renamed from: d  reason: collision with root package name */
        Uri f4856d;

        /* renamed from: e  reason: collision with root package name */
        Bundle f4857e;

        C0062d(ClipData clipData, int i10) {
            this.f4853a = clipData;
            this.f4854b = i10;
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f4856d = uri;
        }

        @Override // androidx.core.view.d.c
        public void b(int i10) {
            this.f4855c = i10;
        }

        @Override // androidx.core.view.d.c
        public d build() {
            return new d(new g(this));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f4857e = bundle;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ContentInfoCompat.java */
    /* loaded from: classes.dex */
    public static final class e implements f {

        /* renamed from: a  reason: collision with root package name */
        private final ContentInfo f4858a;

        e(ContentInfo contentInfo) {
            this.f4858a = androidx.core.view.c.a(androidx.core.util.i.g(contentInfo));
        }

        @Override // androidx.core.view.d.f
        public ContentInfo a() {
            return this.f4858a;
        }

        @Override // androidx.core.view.d.f
        public int b() {
            int source;
            source = this.f4858a.getSource();
            return source;
        }

        @Override // androidx.core.view.d.f
        public ClipData c() {
            ClipData clip;
            clip = this.f4858a.getClip();
            return clip;
        }

        @Override // androidx.core.view.d.f
        public int d() {
            int flags;
            flags = this.f4858a.getFlags();
            return flags;
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f4858a + "}";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ContentInfoCompat.java */
    /* loaded from: classes.dex */
    public interface f {
        ContentInfo a();

        int b();

        ClipData c();

        int d();
    }

    /* compiled from: ContentInfoCompat.java */
    /* loaded from: classes.dex */
    private static final class g implements f {

        /* renamed from: a  reason: collision with root package name */
        private final ClipData f4859a;

        /* renamed from: b  reason: collision with root package name */
        private final int f4860b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4861c;

        /* renamed from: d  reason: collision with root package name */
        private final Uri f4862d;

        /* renamed from: e  reason: collision with root package name */
        private final Bundle f4863e;

        g(C0062d c0062d) {
            this.f4859a = (ClipData) androidx.core.util.i.g(c0062d.f4853a);
            this.f4860b = androidx.core.util.i.c(c0062d.f4854b, 0, 5, BoxEvent.FIELD_SOURCE);
            this.f4861c = androidx.core.util.i.f(c0062d.f4855c, 1);
            this.f4862d = c0062d.f4856d;
            this.f4863e = c0062d.f4857e;
        }

        @Override // androidx.core.view.d.f
        public ContentInfo a() {
            return null;
        }

        @Override // androidx.core.view.d.f
        public int b() {
            return this.f4860b;
        }

        @Override // androidx.core.view.d.f
        public ClipData c() {
            return this.f4859a;
        }

        @Override // androidx.core.view.d.f
        public int d() {
            return this.f4861c;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f4859a.getDescription());
            sb2.append(", source=");
            sb2.append(d.e(this.f4860b));
            sb2.append(", flags=");
            sb2.append(d.a(this.f4861c));
            String str2 = "";
            if (this.f4862d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f4862d.toString().length() + ")";
            }
            sb2.append(str);
            if (this.f4863e != null) {
                str2 = ", hasExtras";
            }
            sb2.append(str2);
            sb2.append("}");
            return sb2.toString();
        }
    }

    d(f fVar) {
        this.f4850a = fVar;
    }

    static String a(int i10) {
        if ((i10 & 1) != 0) {
            return "FLAG_CONVERT_TO_PLAIN_TEXT";
        }
        return String.valueOf(i10);
    }

    static String e(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return String.valueOf(i10);
                            }
                            return "SOURCE_PROCESS_TEXT";
                        }
                        return "SOURCE_AUTOFILL";
                    }
                    return "SOURCE_DRAG_AND_DROP";
                }
                return "SOURCE_INPUT_METHOD";
            }
            return "SOURCE_CLIPBOARD";
        }
        return "SOURCE_APP";
    }

    public static d g(ContentInfo contentInfo) {
        return new d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f4850a.c();
    }

    public int c() {
        return this.f4850a.d();
    }

    public int d() {
        return this.f4850a.b();
    }

    public ContentInfo f() {
        ContentInfo a10 = this.f4850a.a();
        Objects.requireNonNull(a10);
        return androidx.core.view.c.a(a10);
    }

    public String toString() {
        return this.f4850a.toString();
    }
}
