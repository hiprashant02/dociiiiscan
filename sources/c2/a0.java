package c2;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
/* compiled from: AssetHelper.java */
/* loaded from: classes.dex */
public class a0 {
    public static String a(File file) {
        String canonicalPath = file.getCanonicalPath();
        if (!canonicalPath.endsWith("/")) {
            return canonicalPath + "/";
        }
        return canonicalPath;
    }

    public static File b(File file, String str) {
        String a10 = a(file);
        String canonicalPath = new File(file, str).getCanonicalPath();
        if (canonicalPath.startsWith(a10)) {
            return new File(canonicalPath);
        }
        return null;
    }

    public static File c(Context context) {
        return d.e(context);
    }

    public static String d(String str) {
        String a10 = f0.a(str);
        if (a10 == null) {
            return "text/plain";
        }
        return a10;
    }

    private static InputStream e(String str, InputStream inputStream) {
        if (str.endsWith(".svgz")) {
            return new GZIPInputStream(inputStream);
        }
        return inputStream;
    }

    public static InputStream f(File file) {
        return e(file.getPath(), new FileInputStream(file));
    }
}
