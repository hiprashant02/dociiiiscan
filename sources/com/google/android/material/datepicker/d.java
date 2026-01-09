package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
/* compiled from: DateSelector.java */
/* loaded from: classes3.dex */
public interface d<S> extends Parcelable {
    View I0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, a aVar, o<S> oVar);

    boolean T0();

    Collection<Long> a1();

    String b(Context context);

    int c(Context context);

    S e1();

    String getError();

    String k(Context context);

    void m1(long j10);

    Collection<androidx.core.util.d<Long, Long>> q0();
}
