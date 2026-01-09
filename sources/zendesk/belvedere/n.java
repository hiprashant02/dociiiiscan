package zendesk.belvedere;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import com.ironsource.b4;
import java.util.ArrayList;
import java.util.List;
/* compiled from: ImageStreamService.java */
/* loaded from: classes5.dex */
class n {

    /* renamed from: a  reason: collision with root package name */
    private final Context f55984a;

    /* renamed from: b  reason: collision with root package name */
    private final h f55985b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(Context context) {
        this.f55984a = context.getApplicationContext();
        this.f55985b = new h(context, Build.VERSION.SDK_INT);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(String str) {
        return z.c(str, this.f55984a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<t> b(int i10) {
        int lastIndexOf;
        ArrayList arrayList = new ArrayList();
        Cursor a10 = this.f55985b.a(i10);
        if (a10 != null) {
            while (a10.moveToNext()) {
                try {
                    Uri contentUri = MediaStore.Files.getContentUri(b4.f23467e, a10.getLong(a10.getColumnIndex(QRContract.Columns._ID)));
                    long j10 = a10.getLong(a10.getColumnIndex("_size"));
                    long j11 = a10.getLong(a10.getColumnIndex("width"));
                    long j12 = a10.getLong(a10.getColumnIndex("height"));
                    String string = a10.getString(a10.getColumnIndex("_display_name"));
                    String str = "image/jpeg";
                    if (!TextUtils.isEmpty(string) && (lastIndexOf = string.lastIndexOf(".")) != -1) {
                        str = MimeTypeMap.getSingleton().getMimeTypeFromExtension(string.substring(lastIndexOf + 1));
                    }
                    arrayList.add(new t(null, contentUri, contentUri, string, str, j10, j11, j12));
                } finally {
                    a10.close();
                }
            }
        }
        if (a10 != null) {
        }
        return arrayList;
    }
}
