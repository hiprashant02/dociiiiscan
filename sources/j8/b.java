package j8;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.TextView;
import androidx.fragment.app.j;
import androidx.loader.app.a;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import com.ironsource.b4;
import i8.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
/* compiled from: MediaLoader.java */
/* loaded from: classes2.dex */
public class b implements a.InterfaceC0080a<Cursor> {

    /* renamed from: a  reason: collision with root package name */
    private j f47027a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.loader.app.a f47028b;

    /* renamed from: c  reason: collision with root package name */
    private a f47029c;

    /* renamed from: d  reason: collision with root package name */
    private String f47030d = "1";

    /* compiled from: MediaLoader.java */
    /* loaded from: classes2.dex */
    public interface a {
        void b(Cursor cursor);

        void i(Cursor cursor);
    }

    private void a() {
        if (this.f47027a != null) {
            return;
        }
        throw new IllegalStateException("The Fragment Activity was not attached!");
    }

    public void b(NewGalleryActivity newGalleryActivity, Cursor cursor) {
        if (cursor != null) {
            try {
                if (!cursor.isClosed() && cursor.getCount() > 0) {
                    ArrayList arrayList = new ArrayList();
                    int columnIndex = cursor.getColumnIndex("bucket_id");
                    int columnIndex2 = cursor.getColumnIndex("bucket_display_name");
                    int columnIndex3 = cursor.getColumnIndex(QRContract.Columns._ID);
                    HashMap hashMap = new HashMap();
                    while (cursor.moveToNext()) {
                        long j10 = cursor.getLong(columnIndex);
                        String string = cursor.getString(columnIndex2);
                        Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, cursor.getLong(columnIndex3));
                        HashSet hashSet = (HashSet) hashMap.get(Long.valueOf(j10));
                        if (hashSet == null || !hashSet.contains(withAppendedId)) {
                            if (hashSet == null) {
                                hashSet = new HashSet();
                                hashMap.put(Long.valueOf(j10), hashSet);
                            }
                            hashSet.add(withAppendedId);
                            i8.c cVar = newGalleryActivity.f14996r.get(Long.valueOf(j10));
                            if (cVar == null) {
                                i8.c cVar2 = new i8.c(withAppendedId, j10, string);
                                cVar2.l(1);
                                newGalleryActivity.f14996r.put(Long.valueOf(j10), cVar2);
                            } else {
                                cVar.l(cVar.g() + 1);
                            }
                            d dVar = new d(newGalleryActivity, withAppendedId);
                            dVar.j(j10);
                            arrayList.add(dVar);
                        }
                    }
                    cursor.close();
                    if (!arrayList.isEmpty()) {
                        newGalleryActivity.f14995q.m(((d) arrayList.get(0)).h());
                        newGalleryActivity.f14995q.l(arrayList.size());
                    }
                    newGalleryActivity.f14997s.C0(arrayList);
                    TextView textView = newGalleryActivity.f14980b;
                    textView.setText(q3.e(R.string.all_media) + "(" + newGalleryActivity.f14997s.getItemCount() + ")");
                }
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
        newGalleryActivity.f14990l.setVisibility(8);
    }

    public void c() {
        a();
        this.f47028b.e(1, null, this);
    }

    public void d(long j10) {
        a();
        if (0 == j10) {
            this.f47028b.e(0, null, this);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("bucket_id", j10);
        this.f47028b.e(2, bundle, this);
    }

    public void e(j jVar, a aVar) {
        this.f47027a = jVar;
        this.f47028b = androidx.loader.app.a.b(jVar);
        this.f47029c = aVar;
    }

    public void f() {
        this.f47027a = null;
        this.f47029c = null;
        this.f47028b = null;
    }

    @Override // androidx.loader.app.a.InterfaceC0080a
    /* renamed from: g */
    public final void onLoadFinished(androidx.loader.content.c<Cursor> cVar, Cursor cursor) {
        if (this.f47029c != null) {
            if (cVar.getId() == 1) {
                this.f47029c.b(cursor);
            } else {
                this.f47029c.i(cursor);
            }
        }
    }

    @Override // androidx.loader.app.a.InterfaceC0080a
    public final androidx.loader.content.c<Cursor> onCreateLoader(int i10, Bundle bundle) {
        Uri contentUri;
        if (i10 == 1) {
            if (j8.a.e()) {
                return new j8.a(this.f47027a, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, c.f47033c, String.format(" %s AND %s ", this.f47030d, "1) GROUP BY (bucket_id"), null, "date_modified DESC , _id DESC ");
            }
            return new j8.a(this.f47027a, MediaStore.Images.Media.getContentUri(b4.f23467e), c.f47033c, null, null, "date_modified DESC , _id DESC ");
        }
        if (j8.a.e()) {
            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else {
            contentUri = MediaStore.Images.Media.getContentUri(b4.f23467e);
        }
        Uri uri = contentUri;
        if (i10 == 0) {
            return new androidx.loader.content.b(this.f47027a, uri, c.f47032b, null, null, "date_modified DESC , _id DESC ");
        }
        return new androidx.loader.content.b(this.f47027a, uri, c.f47032b, String.format(" %s=%s ", "bucket_id", Long.valueOf(bundle.getLong("bucket_id"))), null, "date_modified DESC , _id DESC ");
    }

    @Override // androidx.loader.app.a.InterfaceC0080a
    public void onLoaderReset(androidx.loader.content.c<Cursor> cVar) {
    }
}
