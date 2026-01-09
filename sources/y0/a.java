package y0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import y0.b;
/* compiled from: CursorAdapter.java */
/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* renamed from: a  reason: collision with root package name */
    protected boolean f54977a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f54978b;

    /* renamed from: c  reason: collision with root package name */
    protected Cursor f54979c;

    /* renamed from: d  reason: collision with root package name */
    protected Context f54980d;

    /* renamed from: e  reason: collision with root package name */
    protected int f54981e;

    /* renamed from: f  reason: collision with root package name */
    protected C0748a f54982f;

    /* renamed from: g  reason: collision with root package name */
    protected DataSetObserver f54983g;

    /* renamed from: h  reason: collision with root package name */
    protected y0.b f54984h;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CursorAdapter.java */
    /* renamed from: y0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0748a extends ContentObserver {
        C0748a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            a.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CursorAdapter.java */
    /* loaded from: classes.dex */
    public class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f54977a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f54977a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z10) {
        int i10;
        if (z10) {
            i10 = 1;
        } else {
            i10 = 2;
        }
        f(context, cursor, i10);
    }

    public void a(Cursor cursor) {
        Cursor j10 = j(cursor);
        if (j10 != null) {
            j10.close();
        }
    }

    public abstract CharSequence b(Cursor cursor);

    @Override // y0.b.a
    public Cursor d() {
        return this.f54979c;
    }

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i10) {
        int i11;
        boolean z10 = false;
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f54978b = true;
        } else {
            this.f54978b = false;
        }
        if (cursor != null) {
            z10 = true;
        }
        this.f54979c = cursor;
        this.f54977a = z10;
        this.f54980d = context;
        if (z10) {
            i11 = cursor.getColumnIndexOrThrow(QRContract.Columns._ID);
        } else {
            i11 = -1;
        }
        this.f54981e = i11;
        if ((i10 & 2) == 2) {
            this.f54982f = new C0748a();
            this.f54983g = new b();
        } else {
            this.f54982f = null;
            this.f54983g = null;
        }
        if (z10) {
            C0748a c0748a = this.f54982f;
            if (c0748a != null) {
                cursor.registerContentObserver(c0748a);
            }
            DataSetObserver dataSetObserver = this.f54983g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (this.f54977a && (cursor = this.f54979c) != null) {
            return cursor.getCount();
        }
        return 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (this.f54977a) {
            this.f54979c.moveToPosition(i10);
            if (view == null) {
                view = g(this.f54980d, this.f54979c, viewGroup);
            }
            e(view, this.f54980d, this.f54979c);
            return view;
        }
        return null;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f54984h == null) {
            this.f54984h = new y0.b(this);
        }
        return this.f54984h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (this.f54977a && (cursor = this.f54979c) != null) {
            cursor.moveToPosition(i10);
            return this.f54979c;
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (!this.f54977a || (cursor = this.f54979c) == null || !cursor.moveToPosition(i10)) {
            return 0L;
        }
        return this.f54979c.getLong(this.f54981e);
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (this.f54977a) {
            if (this.f54979c.moveToPosition(i10)) {
                if (view == null) {
                    view = h(this.f54980d, this.f54979c, viewGroup);
                }
                e(view, this.f54980d, this.f54979c);
                return view;
            }
            throw new IllegalStateException("couldn't move cursor to position " + i10);
        }
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (this.f54978b && (cursor = this.f54979c) != null && !cursor.isClosed()) {
            this.f54977a = this.f54979c.requery();
        }
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f54979c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0748a c0748a = this.f54982f;
            if (c0748a != null) {
                cursor2.unregisterContentObserver(c0748a);
            }
            DataSetObserver dataSetObserver = this.f54983g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f54979c = cursor;
        if (cursor != null) {
            C0748a c0748a2 = this.f54982f;
            if (c0748a2 != null) {
                cursor.registerContentObserver(c0748a2);
            }
            DataSetObserver dataSetObserver2 = this.f54983g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f54981e = cursor.getColumnIndexOrThrow(QRContract.Columns._ID);
            this.f54977a = true;
            notifyDataSetChanged();
        } else {
            this.f54981e = -1;
            this.f54977a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
