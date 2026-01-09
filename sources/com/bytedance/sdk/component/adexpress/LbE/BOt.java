package com.bytedance.sdk.component.adexpress.LbE;

import android.net.Uri;
import android.text.TextUtils;
/* loaded from: classes.dex */
public class BOt {

    /* loaded from: classes.dex */
    public enum Ry {
        HTML("text/html"),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE("image/*");
        
        private String QlQ;

        Ry(String str) {
            this.QlQ = str;
        }

        public String Ry() {
            return this.QlQ;
        }
    }

    public static Ry Ry(String str) {
        Ry ry = Ry.IMAGE;
        if (!TextUtils.isEmpty(str)) {
            try {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    if (path.endsWith(".css")) {
                        ry = Ry.CSS;
                    } else if (path.endsWith(".js")) {
                        ry = Ry.JS;
                    } else if (!path.endsWith(".jpg") && !path.endsWith(".gif") && !path.endsWith(".png") && !path.endsWith(".jpeg") && !path.endsWith(".webp") && !path.endsWith(".bmp") && !path.endsWith(".ico") && path.endsWith(".html")) {
                        ry = Ry.HTML;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return ry;
    }

    public static boolean tU(String str) {
        Uri parse;
        if (TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null) {
            return false;
        }
        String path = parse.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return path.endsWith(".gif");
    }
}
