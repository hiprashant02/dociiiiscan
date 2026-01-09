package j8;

import android.net.Uri;
import android.provider.MediaStore;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
/* compiled from: MediaQuery.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    static final Uri f47031a = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;

    /* renamed from: b  reason: collision with root package name */
    static final String[] f47032b = {QRContract.Columns._ID, "date_modified", "bucket_id", "bucket_display_name"};

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f47033c = {QRContract.Columns._ID, "bucket_id", "bucket_display_name"};

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f47034d = {QRContract.Columns._ID, "bucket_id", "bucket_display_name", "custom_cover_photo"};

    /* renamed from: e  reason: collision with root package name */
    public static String f47035e = "datetaken";
}
