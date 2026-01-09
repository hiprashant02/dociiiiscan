package c1;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
/* compiled from: DocumentsContractApi19.java */
/* loaded from: classes.dex */
class b {
    private static void a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean b(Context context, Uri uri) {
        ContentResolver contentResolver = context.getContentResolver();
        boolean z10 = false;
        Cursor cursor = null;
        try {
            cursor = contentResolver.query(uri, new String[]{"document_id"}, null, null, null);
            if (cursor.getCount() > 0) {
                z10 = true;
            }
            return z10;
        } catch (Exception e10) {
            Log.w("DocumentFile", "Failed query: " + e10);
            return false;
        } finally {
            a(cursor);
        }
    }

    public static String c(Context context, Uri uri) {
        return j(context, uri, "_display_name", null);
    }

    private static String d(Context context, Uri uri) {
        return j(context, uri, "mime_type", null);
    }

    public static boolean e(Context context, Uri uri) {
        return "vnd.android.document/directory".equals(d(context, uri));
    }

    public static boolean f(Context context, Uri uri) {
        String d10 = d(context, uri);
        if (!"vnd.android.document/directory".equals(d10) && !TextUtils.isEmpty(d10)) {
            return true;
        }
        return false;
    }

    public static long g(Context context, Uri uri) {
        return i(context, uri, "last_modified", 0L);
    }

    public static long h(Context context, Uri uri) {
        return i(context, uri, "_size", 0L);
    }

    private static long i(Context context, Uri uri, String str, long j10) {
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            if (cursor.moveToFirst() && !cursor.isNull(0)) {
                return cursor.getLong(0);
            }
            return j10;
        } catch (Exception e10) {
            Log.w("DocumentFile", "Failed query: " + e10);
            return j10;
        } finally {
            a(cursor);
        }
    }

    private static String j(Context context, Uri uri, String str, String str2) {
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            if (cursor.moveToFirst() && !cursor.isNull(0)) {
                return cursor.getString(0);
            }
            return str2;
        } catch (Exception e10) {
            Log.w("DocumentFile", "Failed query: " + e10);
            return str2;
        } finally {
            a(cursor);
        }
    }
}
