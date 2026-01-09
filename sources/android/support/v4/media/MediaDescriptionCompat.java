package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.a;
import android.support.v4.media.b;
/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f577a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f578b;

    /* renamed from: c  reason: collision with root package name */
    private final CharSequence f579c;

    /* renamed from: d  reason: collision with root package name */
    private final CharSequence f580d;

    /* renamed from: e  reason: collision with root package name */
    private final Bitmap f581e;

    /* renamed from: f  reason: collision with root package name */
    private final Uri f582f;

    /* renamed from: g  reason: collision with root package name */
    private final Bundle f583g;

    /* renamed from: h  reason: collision with root package name */
    private final Uri f584h;

    /* renamed from: i  reason: collision with root package name */
    private Object f585i;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<MediaDescriptionCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(android.support.v4.media.a.a(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f586a;

        /* renamed from: b  reason: collision with root package name */
        private CharSequence f587b;

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f588c;

        /* renamed from: d  reason: collision with root package name */
        private CharSequence f589d;

        /* renamed from: e  reason: collision with root package name */
        private Bitmap f590e;

        /* renamed from: f  reason: collision with root package name */
        private Uri f591f;

        /* renamed from: g  reason: collision with root package name */
        private Bundle f592g;

        /* renamed from: h  reason: collision with root package name */
        private Uri f593h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f586a, this.f587b, this.f588c, this.f589d, this.f590e, this.f591f, this.f592g, this.f593h);
        }

        public b b(CharSequence charSequence) {
            this.f589d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f592g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f590e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f591f = uri;
            return this;
        }

        public b f(String str) {
            this.f586a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f593h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f588c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f587b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f577a = str;
        this.f578b = charSequence;
        this.f579c = charSequence2;
        this.f580d = charSequence3;
        this.f581e = bitmap;
        this.f582f = uri;
        this.f583g = bundle;
        this.f584h = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.support.v4.media.MediaDescriptionCompat a(java.lang.Object r8) {
        /*
            r0 = 0
            if (r8 == 0) goto L74
            android.support.v4.media.MediaDescriptionCompat$b r1 = new android.support.v4.media.MediaDescriptionCompat$b
            r1.<init>()
            java.lang.String r2 = android.support.v4.media.a.f(r8)
            r1.f(r2)
            java.lang.CharSequence r2 = android.support.v4.media.a.h(r8)
            r1.i(r2)
            java.lang.CharSequence r2 = android.support.v4.media.a.g(r8)
            r1.h(r2)
            java.lang.CharSequence r2 = android.support.v4.media.a.b(r8)
            r1.b(r2)
            android.graphics.Bitmap r2 = android.support.v4.media.a.d(r8)
            r1.d(r2)
            android.net.Uri r2 = android.support.v4.media.a.e(r8)
            r1.e(r2)
            android.os.Bundle r2 = android.support.v4.media.a.c(r8)
            java.lang.String r3 = "android.support.v4.media.description.MEDIA_URI"
            if (r2 == 0) goto L44
            android.support.v4.media.session.MediaSessionCompat.a(r2)
            android.os.Parcelable r4 = r2.getParcelable(r3)
            android.net.Uri r4 = (android.net.Uri) r4
            goto L45
        L44:
            r4 = r0
        L45:
            if (r4 == 0) goto L5d
            java.lang.String r5 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r6 = r2.containsKey(r5)
            if (r6 == 0) goto L57
            int r6 = r2.size()
            r7 = 2
            if (r6 != r7) goto L57
            goto L5e
        L57:
            r2.remove(r3)
            r2.remove(r5)
        L5d:
            r0 = r2
        L5e:
            r1.c(r0)
            if (r4 == 0) goto L67
            r1.g(r4)
            goto L6e
        L67:
            android.net.Uri r0 = android.support.v4.media.b.a(r8)
            r1.g(r0)
        L6e:
            android.support.v4.media.MediaDescriptionCompat r0 = r1.a()
            r0.f585i = r8
        L74:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.MediaDescriptionCompat.a(java.lang.Object):android.support.v4.media.MediaDescriptionCompat");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object e() {
        Object obj = this.f585i;
        if (obj == null) {
            Object b10 = a.C0010a.b();
            a.C0010a.g(b10, this.f577a);
            a.C0010a.i(b10, this.f578b);
            a.C0010a.h(b10, this.f579c);
            a.C0010a.c(b10, this.f580d);
            a.C0010a.e(b10, this.f581e);
            a.C0010a.f(b10, this.f582f);
            a.C0010a.d(b10, this.f583g);
            b.a.a(b10, this.f584h);
            Object a10 = a.C0010a.a(b10);
            this.f585i = a10;
            return a10;
        }
        return obj;
    }

    public String toString() {
        return ((Object) this.f578b) + ", " + ((Object) this.f579c) + ", " + ((Object) this.f580d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        android.support.v4.media.a.i(e(), parcel, i10);
    }
}
