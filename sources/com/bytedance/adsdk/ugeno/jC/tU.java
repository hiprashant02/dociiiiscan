package com.bytedance.adsdk.ugeno.jC;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes.dex */
public abstract class tU {
    private final DataSetObservable Ry = new DataSetObservable();
    private DataSetObserver tU;

    public float Ry(int i10) {
        return 1.0f;
    }

    public abstract int Ry();

    public abstract boolean Ry(View view, Object obj);

    public Parcelable tU() {
        return null;
    }

    public void zJ() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.tU;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.Ry.notifyChanged();
    }

    public int Ry(Object obj) {
        return -1;
    }

    public Object Ry(ViewGroup viewGroup, int i10) {
        return Ry((View) viewGroup, i10);
    }

    public void Ry(ViewGroup viewGroup, int i10, Object obj) {
        Ry((View) viewGroup, i10, obj);
    }

    @Deprecated
    public Object Ry(View view, int i10) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void Ry(View view, int i10, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.tU = dataSetObserver;
        }
    }
}
