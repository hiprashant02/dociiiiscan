package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.ironsource.b9;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzha {
    private static final Pattern zza = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");
    private static final Pattern zzb = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    public static long zza(String str, String str2) {
        long j10 = -1;
        if (!TextUtils.isEmpty(str)) {
            try {
                j10 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                zzdx.zzc("HttpUtil", "Unexpected Content-Length [" + str + b9.i.f23668e);
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            Matcher matcher = zza.matcher(str2);
            if (matcher.matches()) {
                try {
                    String group = matcher.group(2);
                    group.getClass();
                    long parseLong = Long.parseLong(group);
                    String group2 = matcher.group(1);
                    group2.getClass();
                    int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
                    long parseLong2 = (parseLong - Long.parseLong(group2)) + 1;
                    if (i10 < 0) {
                        return parseLong2;
                    }
                    if (j10 != parseLong2) {
                        zzdx.zzf("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + b9.i.f23668e);
                        return Math.max(j10, parseLong2);
                    }
                    return j10;
                } catch (NumberFormatException unused2) {
                    zzdx.zzc("HttpUtil", "Unexpected Content-Range [" + str2 + b9.i.f23668e);
                    return j10;
                }
            }
            return j10;
        }
        return j10;
    }

    public static long zzb(String str) {
        if (!TextUtils.isEmpty(str)) {
            Matcher matcher = zzb.matcher(str);
            if (matcher.matches()) {
                String group = matcher.group(1);
                group.getClass();
                return Long.parseLong(group);
            }
            return -1L;
        }
        return -1L;
    }
}
