package j8;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
/* compiled from: BucketCursorLoader.java */
/* loaded from: classes2.dex */
public class a extends androidx.loader.content.b {
    public a(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context, uri, strArr, str, strArr2, str2);
    }

    private Cursor d(Cursor cursor) {
        if (cursor != null && cursor.moveToPosition(0)) {
            String e10 = q3.e(R.string.all_media);
            String string = cursor.getString(cursor.getColumnIndex("custom_cover_photo"));
            MatrixCursor matrixCursor = new MatrixCursor(c.f47034d);
            matrixCursor.newRow().add(0L).add(0L).add(e10).add(string);
            return new MergeCursor(new Cursor[]{matrixCursor, cursor});
        }
        return null;
    }

    public static boolean e() {
        if (Build.VERSION.SDK_INT < 29) {
            return true;
        }
        return false;
    }

    private static Uri f(Cursor cursor) {
        try {
            return ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, cursor.getLong(cursor.getColumnIndex(QRContract.Columns._ID)));
        } catch (Exception e10) {
            Log.e("GALLERY_ERROR", "Error:", e10);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cc A[LOOP:1: B:19:0x0077->B:29:0x00cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce A[EDGE_INSN: B:37:0x00ce->B:30:0x00ce ?: BREAK  , SYNTHETIC] */
    @Override // androidx.loader.content.b, androidx.loader.content.a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.database.Cursor loadInBackground() {
        /*
            r17 = this;
            r0 = r17
            android.database.Cursor r1 = super.loadInBackground()
            if (r1 != 0) goto La
            r1 = 0
            return r1
        La:
            boolean r2 = e()
            r4 = 2
            r5 = 1
            r6 = 0
            r7 = 4
            java.lang.String r8 = "bucket_display_name"
            java.lang.String r9 = "_id"
            java.lang.String r10 = "bucket_id"
            if (r2 == 0) goto L65
            android.database.MatrixCursor r2 = new android.database.MatrixCursor
            java.lang.String[] r11 = j8.c.f47034d
            r2.<init>(r11)
        L21:
            boolean r11 = r1.moveToNext()
            if (r11 == 0) goto L60
            int r11 = r1.getColumnIndex(r9)
            long r11 = r1.getLong(r11)
            int r13 = r1.getColumnIndex(r10)
            long r13 = r1.getLong(r13)
            int r15 = r1.getColumnIndex(r8)
            java.lang.String r15 = r1.getString(r15)
            android.net.Uri r16 = f(r1)
            if (r16 == 0) goto L21
            java.lang.String[] r3 = new java.lang.String[r7]
            java.lang.String r11 = java.lang.Long.toString(r11)
            r3[r6] = r11
            java.lang.String r11 = java.lang.Long.toString(r13)
            r3[r5] = r11
            r3[r4] = r15
            java.lang.String r11 = r16.toString()
            r12 = 3
            r3[r12] = r11
            r2.addRow(r3)
            goto L21
        L60:
            android.database.Cursor r1 = r0.d(r2)
            return r1
        L65:
            android.database.MatrixCursor r2 = new android.database.MatrixCursor
            java.lang.String[] r3 = j8.c.f47034d
            r2.<init>(r3)
            boolean r3 = r1.moveToFirst()
            if (r3 == 0) goto Lce
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
        L77:
            int r11 = r1.getColumnIndex(r10)
            long r11 = r1.getLong(r11)
            java.lang.Long r13 = java.lang.Long.valueOf(r11)
            boolean r13 = r3.contains(r13)
            if (r13 == 0) goto L8a
            goto Lc3
        L8a:
            int r13 = r1.getColumnIndex(r9)
            long r13 = r1.getLong(r13)
            int r15 = r1.getColumnIndex(r8)
            java.lang.String r15 = r1.getString(r15)
            android.net.Uri r16 = f(r1)
            if (r16 == 0) goto Lc3
            java.lang.String[] r4 = new java.lang.String[r7]
            java.lang.String r13 = java.lang.Long.toString(r13)
            r4[r6] = r13
            java.lang.String r13 = java.lang.Long.toString(r11)
            r4[r5] = r13
            r13 = 2
            r4[r13] = r15
            java.lang.String r14 = r16.toString()
            r15 = 3
            r4[r15] = r14
            r2.addRow(r4)
            java.lang.Long r4 = java.lang.Long.valueOf(r11)
            r3.add(r4)
            goto Lc5
        Lc3:
            r13 = r4
            r15 = 3
        Lc5:
            boolean r4 = r1.moveToNext()
            if (r4 != 0) goto Lcc
            goto Lce
        Lcc:
            r4 = r13
            goto L77
        Lce:
            android.database.Cursor r1 = r0.d(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j8.a.loadInBackground():android.database.Cursor");
    }

    @Override // androidx.loader.content.c
    public void onContentChanged() {
    }
}
