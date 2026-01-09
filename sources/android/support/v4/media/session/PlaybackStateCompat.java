package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.g;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final int f619a;

    /* renamed from: b  reason: collision with root package name */
    final long f620b;

    /* renamed from: c  reason: collision with root package name */
    final long f621c;

    /* renamed from: d  reason: collision with root package name */
    final float f622d;

    /* renamed from: e  reason: collision with root package name */
    final long f623e;

    /* renamed from: f  reason: collision with root package name */
    final int f624f;

    /* renamed from: g  reason: collision with root package name */
    final CharSequence f625g;

    /* renamed from: h  reason: collision with root package name */
    final long f626h;

    /* renamed from: i  reason: collision with root package name */
    List<CustomAction> f627i;

    /* renamed from: j  reason: collision with root package name */
    final long f628j;

    /* renamed from: k  reason: collision with root package name */
    final Bundle f629k;

    /* renamed from: l  reason: collision with root package name */
    private Object f630l;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<PlaybackStateCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    PlaybackStateCompat(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, List<CustomAction> list, long j14, Bundle bundle) {
        this.f619a = i10;
        this.f620b = j10;
        this.f621c = j11;
        this.f622d = f10;
        this.f623e = j12;
        this.f624f = i11;
        this.f625g = charSequence;
        this.f626h = j13;
        this.f627i = new ArrayList(list);
        this.f628j = j14;
        this.f629k = bundle;
    }

    public static PlaybackStateCompat a(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        List<Object> d10 = g.d(obj);
        if (d10 != null) {
            arrayList = new ArrayList(d10.size());
            for (Object obj2 : d10) {
                arrayList.add(CustomAction.a(obj2));
            }
        }
        Bundle a10 = h.a(obj);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(g.i(obj), g.h(obj), g.c(obj), g.g(obj), g.a(obj), 0, g.e(obj), g.f(obj), arrayList, g.b(obj), a10);
        playbackStateCompat.f630l = obj;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f619a + ", position=" + this.f620b + ", buffered position=" + this.f621c + ", speed=" + this.f622d + ", updated=" + this.f626h + ", actions=" + this.f623e + ", error code=" + this.f624f + ", error message=" + this.f625g + ", custom actions=" + this.f627i + ", active item id=" + this.f628j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f619a);
        parcel.writeLong(this.f620b);
        parcel.writeFloat(this.f622d);
        parcel.writeLong(this.f626h);
        parcel.writeLong(this.f621c);
        parcel.writeLong(this.f623e);
        TextUtils.writeToParcel(this.f625g, parcel, i10);
        parcel.writeTypedList(this.f627i);
        parcel.writeLong(this.f628j);
        parcel.writeBundle(this.f629k);
        parcel.writeInt(this.f624f);
    }

    /* loaded from: classes.dex */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        private final String f631a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f632b;

        /* renamed from: c  reason: collision with root package name */
        private final int f633c;

        /* renamed from: d  reason: collision with root package name */
        private final Bundle f634d;

        /* renamed from: e  reason: collision with root package name */
        private Object f635e;

        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator<CustomAction> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        CustomAction(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.f631a = str;
            this.f632b = charSequence;
            this.f633c = i10;
            this.f634d = bundle;
        }

        public static CustomAction a(Object obj) {
            if (obj != null) {
                CustomAction customAction = new CustomAction(g.a.a(obj), g.a.d(obj), g.a.c(obj), g.a.b(obj));
                customAction.f635e = obj;
                return customAction;
            }
            return null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f632b) + ", mIcon=" + this.f633c + ", mExtras=" + this.f634d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f631a);
            TextUtils.writeToParcel(this.f632b, parcel, i10);
            parcel.writeInt(this.f633c);
            parcel.writeBundle(this.f634d);
        }

        CustomAction(Parcel parcel) {
            this.f631a = parcel.readString();
            this.f632b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f633c = parcel.readInt();
            this.f634d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f619a = parcel.readInt();
        this.f620b = parcel.readLong();
        this.f622d = parcel.readFloat();
        this.f626h = parcel.readLong();
        this.f621c = parcel.readLong();
        this.f623e = parcel.readLong();
        this.f625g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f627i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f628j = parcel.readLong();
        this.f629k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f624f = parcel.readInt();
    }
}
