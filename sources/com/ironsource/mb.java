package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Random;
import org.json.JSONException;
/* loaded from: classes4.dex */
public class mb {

    /* renamed from: d  reason: collision with root package name */
    public static final int f25331d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f25332e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final String f25333f = "C38FB23A402222A0C17D34A92F971D1F";

    /* renamed from: g  reason: collision with root package name */
    public static final String f25334g = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDaUZaiASqhU4+s3JiQaIzVYtC+rZiPX2K+ZRg4C21kBZDNQM5+SEkp5GT5a9W/IR2oz6Q/ucifXcc7QEo5Xl5GX1BAhFI+8KaxPmn5Km5zFdH0aCvrrpDYQpH239Q+2uuUC79G5MpfSIw0zixU4VkF0WbVdHDpgQDds39cPl6cTwIDAQAB";

    /* renamed from: h  reason: collision with root package name */
    public static final String f25335h = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";

    /* renamed from: i  reason: collision with root package name */
    public static final int f25336i = 32;

    /* renamed from: j  reason: collision with root package name */
    private static final mb f25337j = new mb();

    /* renamed from: a  reason: collision with root package name */
    private String f25338a = "";

    /* renamed from: b  reason: collision with root package name */
    private String f25339b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f25340c = "";

    public static mb b() {
        return f25337j;
    }

    public String a() {
        if (TextUtils.isEmpty(this.f25340c)) {
            try {
                this.f25340c = hk.a(d(), f25334g);
            } catch (Exception e10) {
                o9.d().a(e10);
                String str = "Session key encryption exception: " + e10.getLocalizedMessage();
                IronLog.INTERNAL.error(str);
                throw new JSONException(str);
            }
        }
        return this.f25340c;
    }

    public String c() {
        if (TextUtils.isEmpty(this.f25338a)) {
            this.f25338a = f25333f;
        }
        return this.f25338a;
    }

    public synchronized String d() {
        if (TextUtils.isEmpty(this.f25339b)) {
            this.f25339b = a(f25335h, 32);
        }
        return this.f25339b;
    }

    private String a(String str, int i10) {
        StringBuilder sb2 = new StringBuilder();
        Random random = new Random();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(str.charAt(random.nextInt(str.length())));
        }
        return sb2.toString();
    }
}
