package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes4.dex */
public final class X implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.r.g(source, "source");
        return new Y(source, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new Y[i10];
    }
}
