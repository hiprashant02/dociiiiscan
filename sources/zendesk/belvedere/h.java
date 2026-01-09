package zendesk.belvedere;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.MediaStore;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import java.util.Locale;
/* compiled from: ImageStreamCursorProvider.java */
/* loaded from: classes5.dex */
class h {

    /* renamed from: c  reason: collision with root package name */
    static final String[] f55948c = {QRContract.Columns._ID, "_display_name", "_size", "width", "height"};

    /* renamed from: a  reason: collision with root package name */
    private final Context f55949a;

    /* renamed from: b  reason: collision with root package name */
    private final int f55950b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Context context, int i10) {
        this.f55949a = context;
        this.f55950b = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cursor a(int i10) {
        Cursor query;
        if (this.f55949a == null) {
            return null;
        }
        String b10 = b();
        if (this.f55950b >= 26) {
            Bundle bundle = new Bundle();
            bundle.putInt("android:query-arg-limit", i10);
            bundle.putStringArray("android:query-arg-sort-columns", new String[]{b10});
            bundle.putInt("android:query-arg-sort-direction", 1);
            query = this.f55949a.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, f55948c, bundle, null);
            return query;
        }
        return this.f55949a.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, f55948c, null, null, String.format(Locale.US, "%s DESC LIMIT %s", b10, Integer.valueOf(i10)));
    }

    String b() {
        if (this.f55950b >= 29) {
            return "datetaken";
        }
        return "date_modified";
    }
}
