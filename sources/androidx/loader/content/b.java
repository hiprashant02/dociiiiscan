package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.os.OperationCanceledException;
import androidx.core.os.e;
import androidx.loader.content.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
/* compiled from: CursorLoader.java */
/* loaded from: classes.dex */
public class b extends a<Cursor> {

    /* renamed from: a  reason: collision with root package name */
    final c<Cursor>.a f5829a;

    /* renamed from: b  reason: collision with root package name */
    Uri f5830b;

    /* renamed from: c  reason: collision with root package name */
    String[] f5831c;

    /* renamed from: d  reason: collision with root package name */
    String f5832d;

    /* renamed from: e  reason: collision with root package name */
    String[] f5833e;

    /* renamed from: f  reason: collision with root package name */
    String f5834f;

    /* renamed from: g  reason: collision with root package name */
    Cursor f5835g;

    /* renamed from: h  reason: collision with root package name */
    e f5836h;

    public b(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context);
        this.f5829a = new c.a();
        this.f5830b = uri;
        this.f5831c = strArr;
        this.f5832d = str;
        this.f5833e = strArr2;
        this.f5834f = str2;
    }

    @Override // androidx.loader.content.c
    /* renamed from: a */
    public void deliverResult(Cursor cursor) {
        if (isReset()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f5835g;
        this.f5835g = cursor;
        if (isStarted()) {
            super.deliverResult(cursor);
        }
        if (cursor2 != null && cursor2 != cursor && !cursor2.isClosed()) {
            cursor2.close();
        }
    }

    @Override // androidx.loader.content.a
    /* renamed from: b */
    public Cursor loadInBackground() {
        synchronized (this) {
            if (!isLoadInBackgroundCanceled()) {
                this.f5836h = new e();
            } else {
                throw new OperationCanceledException();
            }
        }
        try {
            Cursor a10 = androidx.core.content.a.a(getContext().getContentResolver(), this.f5830b, this.f5831c, this.f5832d, this.f5833e, this.f5834f, this.f5836h);
            if (a10 != null) {
                try {
                    a10.getCount();
                    a10.registerContentObserver(this.f5829a);
                } catch (RuntimeException e10) {
                    a10.close();
                    throw e10;
                }
            }
            synchronized (this) {
                this.f5836h = null;
            }
            return a10;
        } catch (Throwable th2) {
            synchronized (this) {
                this.f5836h = null;
                throw th2;
            }
        }
    }

    @Override // androidx.loader.content.a
    /* renamed from: c */
    public void onCanceled(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
    }

    @Override // androidx.loader.content.a
    public void cancelLoadInBackground() {
        super.cancelLoadInBackground();
        synchronized (this) {
            e eVar = this.f5836h;
            if (eVar != null) {
                eVar.a();
            }
        }
    }

    @Override // androidx.loader.content.a, androidx.loader.content.c
    @Deprecated
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f5830b);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f5831c));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f5832d);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f5833e));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f5834f);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f5835g);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.mContentChanged);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.c
    public void onReset() {
        super.onReset();
        onStopLoading();
        Cursor cursor = this.f5835g;
        if (cursor != null && !cursor.isClosed()) {
            this.f5835g.close();
        }
        this.f5835g = null;
    }

    @Override // androidx.loader.content.c
    protected void onStartLoading() {
        Cursor cursor = this.f5835g;
        if (cursor != null) {
            deliverResult(cursor);
        }
        if (takeContentChanged() || this.f5835g == null) {
            forceLoad();
        }
    }

    @Override // androidx.loader.content.c
    protected void onStopLoading() {
        cancelLoad();
    }
}
