package y0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
/* compiled from: ResourceCursorAdapter.java */
/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: i  reason: collision with root package name */
    private int f54988i;

    /* renamed from: j  reason: collision with root package name */
    private int f54989j;

    /* renamed from: k  reason: collision with root package name */
    private LayoutInflater f54990k;

    @Deprecated
    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f54989j = i10;
        this.f54988i = i10;
        this.f54990k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // y0.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f54990k.inflate(this.f54989j, viewGroup, false);
    }

    @Override // y0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f54990k.inflate(this.f54988i, viewGroup, false);
    }
}
