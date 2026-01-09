package zendesk.belvedere;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import com.box.androidsdk.content.models.BoxUser;
import com.ironsource.b9;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
/* compiled from: Storage.java */
/* loaded from: classes5.dex */
class y {
    private File a(File file, String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        sb2.append(str2);
        return new File(file, sb2.toString());
    }

    private File b(Context context, String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            str2 = str + File.separator;
        } else {
            str2 = "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(k(context));
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append("belvedere-data-v2");
        sb2.append(str3);
        sb2.append(str2);
        File file = new File(sb2.toString());
        if (!file.isDirectory()) {
            file.mkdirs();
        }
        if (!file.isDirectory()) {
            return null;
        }
        return file;
    }

    private static String c(Context context, Uri uri, boolean z10) {
        String str;
        String lastPathSegment;
        int lastIndexOf;
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String scheme = uri.getScheme();
        if ("content".equals(scheme)) {
            str = singleton.getExtensionFromMimeType(context.getContentResolver().getType(uri));
        } else if ("file".equals(scheme) && (lastIndexOf = (lastPathSegment = uri.getLastPathSegment()).lastIndexOf(".")) != -1) {
            str = lastPathSegment.substring(lastIndexOf + 1, lastPathSegment.length());
        } else {
            str = "tmp";
        }
        if (z10) {
            return String.format(Locale.US, ".%s", str);
        }
        return str;
    }

    private static String g(Context context, Uri uri) {
        String scheme = uri.getScheme();
        String str = "";
        if ("content".equals(scheme)) {
            Cursor query = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (query == null) {
                return "";
            }
            try {
                if (query.moveToFirst()) {
                    str = query.getString(0);
                }
                return str;
            } finally {
                query.close();
            }
        } else if (!"file".equals(scheme)) {
            return "";
        } else {
            return uri.getLastPathSegment();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t j(Context context, Uri uri) {
        long j10;
        String str;
        String str2;
        long j11 = -1;
        String str3 = "";
        if ("content".equals(uri.getScheme())) {
            ContentResolver contentResolver = context.getContentResolver();
            Cursor query = contentResolver.query(uri, new String[]{"_size", "_display_name"}, null, null, null);
            String type = contentResolver.getType(uri);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        long j12 = query.getLong(query.getColumnIndex("_size"));
                        str3 = query.getString(query.getColumnIndex("_display_name"));
                        j11 = j12;
                    }
                } finally {
                    query.close();
                }
            }
            j10 = j11;
            str = str3;
            str2 = type;
        } else {
            j10 = -1;
            str = "";
            str2 = str;
        }
        return new t(null, uri, uri, str, str2, j10, -1L, -1L);
    }

    private String k(Context context) {
        return context.getCacheDir().getAbsolutePath();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File d(Context context, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str);
        String str3 = BoxUser.TYPE;
        if (!isEmpty) {
            str3 = BoxUser.TYPE + File.separator + str;
        }
        File b10 = b(context, str3);
        if (b10 == null) {
            r.e("Belvedere", "Error creating cache directory");
            return null;
        }
        return a(b10, str2, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File e(Context context) {
        File b10 = b(context, b9.h.I0);
        if (b10 == null) {
            r.e("Belvedere", "Error creating cache directory");
            return null;
        }
        Locale locale = Locale.US;
        return a(b10, String.format(locale, "camera_image_%s", new SimpleDateFormat("yyyyMMddHHmmssSSS", locale).format(new Date(System.currentTimeMillis()))), ".jpg");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File f(Context context, Uri uri, String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            str2 = BoxUser.TYPE + File.separator + str;
        } else {
            str2 = b9.h.I0;
        }
        File b10 = b(context, str2);
        String str3 = null;
        if (b10 == null) {
            r.e("Belvedere", "Error creating cache directory");
            return null;
        }
        String g10 = g(context, uri);
        if (TextUtils.isEmpty(g10)) {
            Locale locale = Locale.US;
            g10 = String.format(locale, "attachment_%s", new SimpleDateFormat("yyyyMMddHHmmssSSS", locale).format(new Date(System.currentTimeMillis())));
            str3 = c(context, uri, true);
        }
        return a(b10, g10, str3);
    }

    String h(Context context) {
        return String.format(Locale.US, "%s%s", context.getPackageName(), context.getString(R$string.belvedere_sdk_fpa_suffix_v2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Uri i(Context context, File file) {
        String h10 = h(context);
        try {
            return FileProvider.f(context, h10, file);
        } catch (IllegalArgumentException unused) {
            r.b("Belvedere", String.format(Locale.US, "The selected file can't be shared %s", file.toString()));
            return null;
        } catch (NullPointerException e10) {
            String format = String.format(Locale.US, "=====================\nFileProvider failed to retrieve file uri. There might be an issue with the FileProvider \nPlease make sure that manifest-merger is working, and that you have defined the applicationId (package name) in the build.gradle\nManifest merger: http://tools.android.com/tech-docs/new-build-system/user-guide/manifest-merger\nIf your are not able to use gradle or the manifest merger, please add the following to your AndroidManifest.xml:\n        <provider\n            android:name=\"com.zendesk.belvedere.BelvedereFileProvider\"\n            android:authorities=\"${applicationId}%s\"\n            android:exported=\"false\"\n            android:grantUriPermissions=\"true\">\n            <meta-data\n                android:name=\"android.support.FILE_PROVIDER_PATHS\"\n                android:resource=\"@xml/belvedere_attachment_storage_v2\" />\n        </provider>\n=====================", h10);
            Log.e("Belvedere", format, e10);
            r.c("Belvedere", format, e10);
            throw new RuntimeException("Please specify your application id");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(Context context, Intent intent, Uri uri, int i10) {
        intent.addFlags(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(Context context, Uri uri, int i10) {
        context.revokeUriPermission(uri, i10);
    }
}
