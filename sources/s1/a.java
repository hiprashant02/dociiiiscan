package s1;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Build;
import android.util.Log;
import kotlin.jvm.internal.r;
import kotlin.text.u;
import yj.n;
/* compiled from: CursorUtil.kt */
/* loaded from: classes.dex */
public final class a {
    public static final Cursor a(Cursor c10) {
        r.g(c10, "c");
        Cursor cursor = c10;
        try {
            Cursor cursor2 = cursor;
            MatrixCursor matrixCursor = new MatrixCursor(cursor2.getColumnNames(), cursor2.getCount());
            while (cursor2.moveToNext()) {
                Object[] objArr = new Object[cursor2.getColumnCount()];
                int columnCount = c10.getColumnCount();
                for (int i10 = 0; i10 < columnCount; i10++) {
                    int type = cursor2.getType(i10);
                    if (type != 0) {
                        if (type != 1) {
                            if (type != 2) {
                                if (type != 3) {
                                    if (type == 4) {
                                        objArr[i10] = cursor2.getBlob(i10);
                                    } else {
                                        throw new IllegalStateException();
                                    }
                                } else {
                                    objArr[i10] = cursor2.getString(i10);
                                }
                            } else {
                                objArr[i10] = Double.valueOf(cursor2.getDouble(i10));
                            }
                        } else {
                            objArr[i10] = Long.valueOf(cursor2.getLong(i10));
                        }
                    } else {
                        objArr[i10] = null;
                    }
                }
                matrixCursor.addRow(objArr);
            }
            hk.b.a(cursor, null);
            return matrixCursor;
        } finally {
        }
    }

    private static final int b(Cursor cursor, String str) {
        boolean z10;
        if (Build.VERSION.SDK_INT > 25) {
            return -1;
        }
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return -1;
        }
        String[] columnNames = cursor.getColumnNames();
        r.f(columnNames, "columnNames");
        return c(columnNames, str);
    }

    public static final int c(String[] columnNames, String name) {
        boolean w10;
        boolean w11;
        r.g(columnNames, "columnNames");
        r.g(name, "name");
        String str = '.' + name;
        String str2 = '.' + name + '`';
        int length = columnNames.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            String str3 = columnNames[i10];
            int i12 = i11 + 1;
            if (str3.length() >= name.length() + 2) {
                w10 = u.w(str3, str, false, 2, null);
                if (w10) {
                    return i11;
                }
                if (str3.charAt(0) == '`') {
                    w11 = u.w(str3, str2, false, 2, null);
                    if (w11) {
                        return i11;
                    }
                } else {
                    continue;
                }
            }
            i10++;
            i11 = i12;
        }
        return -1;
    }

    public static final int d(Cursor c10, String name) {
        r.g(c10, "c");
        r.g(name, "name");
        int columnIndex = c10.getColumnIndex(name);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = c10.getColumnIndex('`' + name + '`');
        if (columnIndex2 < 0) {
            return b(c10, name);
        }
        return columnIndex2;
    }

    public static final int e(Cursor c10, String name) {
        String str;
        r.g(c10, "c");
        r.g(name, "name");
        int d10 = d(c10, name);
        if (d10 >= 0) {
            return d10;
        }
        try {
            String[] columnNames = c10.getColumnNames();
            r.f(columnNames, "c.columnNames");
            str = n.H(columnNames, null, null, null, 0, null, null, 63, null);
        } catch (Exception e10) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e10);
            str = "unknown";
        }
        throw new IllegalArgumentException("column '" + name + "' does not exist. Available columns: " + str);
    }
}
