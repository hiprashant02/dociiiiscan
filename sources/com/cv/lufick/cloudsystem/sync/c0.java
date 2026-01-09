package com.cv.lufick.cloudsystem.sync;

import com.cv.docscanner.R;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Locale;
/* compiled from: OfflineSyncUtility.java */
/* loaded from: classes2.dex */
public class c0 {
    public static File a(File file) {
        return new File(file, "OriginalImages");
    }

    public static File b(File file) {
        return new File(file, "DMFiles");
    }

    public static File c(File file) {
        File file2 = new File(file, g());
        i(file2);
        return file2;
    }

    public static File d(File file) {
        File file2 = new File(file, "backup.info");
        i(file2);
        return new File(file2, ".backup_info");
    }

    public static File e(File file) {
        return new File(file, "ScanImages");
    }

    public static HashSet<String> f(File file, File file2) {
        HashSet<String> hashSet = new HashSet<>();
        if (file.exists()) {
            i(file2);
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return hashSet;
            }
            for (File file3 : listFiles) {
                if (file3.isFile()) {
                    w4.u(file3, new File(file2, file3.getName()));
                    hashSet.add(file3.getName());
                }
            }
        }
        return hashSet;
    }

    public static String g() {
        String format = new SimpleDateFormat("dd-MMM-yyyy HH-mm-ss", Locale.getDefault()).format(Calendar.getInstance().getTime());
        return "DocScanner " + format + ".backup";
    }

    public static String h() {
        String format = new SimpleDateFormat("dd-MMM-yyyy HH-mm-ss", Locale.getDefault()).format(Calendar.getInstance().getTime());
        return "DocScanner " + format + " backup.zip";
    }

    public static void i(File file) {
        if (!file.exists() && !file.mkdir()) {
            throw new DSException(q3.e(R.string.unable_to_create_folder) + TokenAuthenticationScheme.SCHEME_DELIMITER + file.getPath(), true);
        }
    }

    public static void j(c1.a aVar) {
        if (aVar != null) {
            if (aVar.i()) {
                if (aVar.m() != null && aVar.m().length != 0) {
                    if (aVar.m() != null && aVar.m().length != 0) {
                        c1.a d10 = aVar.d("OriginalImages");
                        c1.a d11 = aVar.d("ScanImages");
                        c1.a d12 = aVar.d("DMFiles");
                        if (d10 == null && d11 == null && d12 == null) {
                            throw new DSException("Invalid backup folder, Please select backup folder.", false);
                        }
                        return;
                    }
                    throw new DSException("Invalid backup folder.", false);
                }
                throw new DSException("Invalid backup folder.", false);
            }
            throw new DSException("Selected backup folder is a file", false);
        }
        throw DSException.g(null);
    }

    public static void k(File file) {
        if (file != null) {
            if (file.isDirectory()) {
                if (file.listFiles() != null && file.listFiles().length != 0) {
                    if (file.listFiles() != null && file.listFiles().length != 0) {
                        File a10 = a(file);
                        File e10 = e(file);
                        File b10 = b(file);
                        if (!a10.exists() && !e10.exists() && !b10.exists()) {
                            throw new DSException("Invalid backup folder, Please select backup folder.", false);
                        }
                        return;
                    }
                    throw new DSException("Invalid backup folder.", false);
                }
                throw new DSException("Invalid backup folder.", false);
            }
            throw new DSException("Selected backup folder is a file", false);
        }
        throw DSException.g(null);
    }
}
