package com.apm.insight.i;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.apm.insight.runtime.q;
import java.util.UUID;
/* compiled from: DeviceUuidFactory.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile UUID f8979a = null;

    /* renamed from: b  reason: collision with root package name */
    private static String f8980b = "";

    private a(Context context) {
        String str;
        if (f8979a == null) {
            synchronized (a.class) {
                if (f8979a == null) {
                    String c10 = q.a().c();
                    if (c10 != null) {
                        f8979a = UUID.fromString(c10);
                    } else {
                        try {
                            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
                        } catch (Throwable unused) {
                            str = null;
                        }
                        try {
                            if (str != null) {
                                f8979a = UUID.nameUUIDFromBytes(str.getBytes("utf8"));
                            } else {
                                f8979a = UUID.randomUUID();
                            }
                        } catch (Throwable unused2) {
                        }
                        try {
                            q.a().b(f8979a.toString());
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        }
    }

    public static synchronized String a(Context context) {
        String str;
        synchronized (a.class) {
            if (TextUtils.isEmpty(f8980b)) {
                new a(context);
                UUID uuid = f8979a;
                if (uuid != null) {
                    f8980b = uuid.toString();
                }
            }
            str = f8980b;
        }
        return str;
    }
}
