package com.bytedance.sdk.openadsdk;

import a4.b;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.KN;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.multipro.tU;
import g4.a;
import java.io.File;
/* loaded from: classes.dex */
public class CacheDirFactory {
    public static volatile b MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    private static String Ry = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;

    private static b Ry() {
        if (MEDIA_CACHE_DIR == null) {
            synchronized (CacheDirFactory.class) {
                if (MEDIA_CACHE_DIR == null) {
                    a aVar = new a();
                    MEDIA_CACHE_DIR = aVar;
                    aVar.Ry(getRootDir());
                    MEDIA_CACHE_DIR.LbE();
                }
            }
        }
        return MEDIA_CACHE_DIR;
    }

    public static int getCacheType() {
        return 1;
    }

    public static String getDiskCacheDirPath(String str) {
        return getRootDir() + File.separator + str;
    }

    public static b getICacheDir(int i10) {
        return Ry();
    }

    public static String getImageCacheDir() {
        if (Ry == null) {
            Ry = getDiskCacheDirPath("image");
        }
        return Ry;
    }

    public static String getRootDir() {
        if (!TextUtils.isEmpty(ROOT_DIR)) {
            return ROOT_DIR;
        }
        File Ry2 = KN.Ry(FtF.Ry(), tU.zJ(), "tt_ad");
        if (Ry2.isFile()) {
            Ry2.delete();
        }
        if (!Ry2.exists()) {
            Ry2.mkdirs();
        }
        String absolutePath = Ry2.getAbsolutePath();
        ROOT_DIR = absolutePath;
        return absolutePath;
    }
}
