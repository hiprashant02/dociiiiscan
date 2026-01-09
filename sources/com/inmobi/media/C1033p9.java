package com.inmobi.media;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.PowerManager;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.p9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1033p9 implements J2 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f22826a;

    static {
        LinkedHashMap linkedHashMap = K2.f21604a;
        RootConfig rootConfig = (RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", null);
        f22826a = ((AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getSkipNetworkValidationFeatureEnabled();
    }

    @Override // com.inmobi.media.J2
    public final void a(Config config) {
        kotlin.jvm.internal.r.g(config, "config");
        if (config instanceof AdConfig) {
            f22826a = ((AdConfig) config).getSkipNetworkValidationFeatureEnabled();
        }
    }

    public static EnumC0833c4 a(ConnectivityManager connectivityManager, boolean z10) {
        NetworkCapabilities networkCapabilities;
        Network network = connectivityManager.getActiveNetwork();
        if (network != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null) {
            kotlin.jvm.internal.r.f("p9", "TAG");
            networkCapabilities.toString();
            if (!networkCapabilities.hasCapability(12)) {
                return EnumC0833c4.f22320p;
            }
            if ((!f22826a || z10) && !networkCapabilities.hasCapability(16)) {
                AdConfig.CustomNetworkValidation customNetworkValidation = C0982m3.f22699a;
                kotlin.jvm.internal.r.g(network, "network");
                AdConfig.CustomNetworkValidation customNetworkValidation2 = C0982m3.f22699a;
                if (!(customNetworkValidation2 != null ? customNetworkValidation2.getEnabled() : false)) {
                    return EnumC0833c4.f22320p;
                }
                C0982m3.a(network);
                if (C0982m3.f22701c) {
                    return null;
                }
                return EnumC0833c4.f22324t;
            }
            return null;
        }
        return EnumC0833c4.f22320p;
    }

    public static EnumC0833c4 a(boolean z10) {
        EnumC0833c4 enumC0833c4;
        Context d10 = Kb.d();
        if (d10 != null) {
            try {
                Object systemService = d10.getSystemService("connectivity");
                kotlin.jvm.internal.r.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                enumC0833c4 = a((ConnectivityManager) systemService, z10);
            } catch (Exception unused) {
                kotlin.jvm.internal.r.f("p9", "TAG");
                enumC0833c4 = EnumC0833c4.f22322r;
            }
            if (enumC0833c4 == null) {
                Context d11 = Kb.d();
                boolean z11 = false;
                if (d11 != null) {
                    try {
                        Object systemService2 = d11.getSystemService("power");
                        PowerManager powerManager = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
                        if (powerManager != null) {
                            z11 = powerManager.isDeviceIdleMode();
                        }
                    } catch (Exception unused2) {
                        kotlin.jvm.internal.r.f("p9", "TAG");
                    }
                }
                if (z11) {
                    return EnumC0833c4.f22319o;
                }
                return null;
            }
            return enumC0833c4;
        }
        return EnumC0833c4.f22318n;
    }

    public static String a(String delimiter, Map map) {
        String str;
        String str2;
        kotlin.jvm.internal.r.g(delimiter, "delimiter");
        StringBuilder sb2 = new StringBuilder();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                if (sb2.length() > 0) {
                    sb2.append(delimiter);
                }
                kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.j0.f48060a;
                Locale locale = Locale.US;
                try {
                    str = URLEncoder.encode(str3, "UTF-8");
                    kotlin.jvm.internal.r.f(str, "encode(...)");
                } catch (UnsupportedEncodingException unused) {
                    str = "";
                }
                try {
                    str2 = URLEncoder.encode(str4, "UTF-8");
                    kotlin.jvm.internal.r.f(str2, "encode(...)");
                } catch (UnsupportedEncodingException unused2) {
                    str2 = "";
                }
                String format = String.format(locale, "%s=%s", Arrays.copyOf(new Object[]{str, str2}, 2));
                kotlin.jvm.internal.r.f(format, "format(locale, format, *args)");
                sb2.append(format);
            }
        }
        String sb3 = sb2.toString();
        kotlin.jvm.internal.r.f(sb3, "toString(...)");
        return sb3;
    }

    public static void a(HashMap hashMap) {
        if (hashMap != null) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() != null) {
                    String str = (String) entry.getValue();
                    int length = str.length() - 1;
                    int i10 = 0;
                    boolean z10 = false;
                    while (i10 <= length) {
                        boolean z11 = kotlin.jvm.internal.r.i(str.charAt(!z10 ? i10 : length), 32) <= 0;
                        if (z10) {
                            if (!z11) {
                                break;
                            }
                            length--;
                        } else if (z11) {
                            i10++;
                        } else {
                            z10 = true;
                        }
                    }
                    if (str.subSequence(i10, length + 1).toString().length() > 0 && entry.getKey() != null) {
                        String str2 = (String) entry.getKey();
                        int length2 = str2.length() - 1;
                        int i11 = 0;
                        boolean z12 = false;
                        while (i11 <= length2) {
                            boolean z13 = kotlin.jvm.internal.r.i(str2.charAt(!z12 ? i11 : length2), 32) <= 0;
                            if (z12) {
                                if (!z13) {
                                    break;
                                }
                                length2--;
                            } else if (z13) {
                                i11++;
                            } else {
                                z12 = true;
                            }
                        }
                        if (str2.subSequence(i11, length2 + 1).toString().length() > 0) {
                            String str3 = (String) entry.getKey();
                            int length3 = str3.length() - 1;
                            int i12 = 0;
                            boolean z14 = false;
                            while (i12 <= length3) {
                                boolean z15 = kotlin.jvm.internal.r.i(str3.charAt(!z14 ? i12 : length3), 32) <= 0;
                                if (z14) {
                                    if (!z15) {
                                        break;
                                    }
                                    length3--;
                                } else if (z15) {
                                    i12++;
                                } else {
                                    z14 = true;
                                }
                            }
                            String a10 = AbstractC0926i7.a(length3, 1, str3, i12);
                            String str4 = (String) entry.getValue();
                            int length4 = str4.length() - 1;
                            int i13 = 0;
                            boolean z16 = false;
                            while (i13 <= length4) {
                                boolean z17 = kotlin.jvm.internal.r.i(str4.charAt(!z16 ? i13 : length4), 32) <= 0;
                                if (z16) {
                                    if (!z17) {
                                        break;
                                    }
                                    length4--;
                                } else if (z17) {
                                    i13++;
                                } else {
                                    z16 = true;
                                }
                            }
                            hashMap2.put(a10, AbstractC0926i7.a(length4, 1, str4, i13));
                        }
                    }
                }
            }
            hashMap.clear();
            hashMap.putAll(hashMap2);
        }
    }

    public static HashMap a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject != null) {
            try {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    kotlin.jvm.internal.r.d(next);
                    String string = jSONObject.getString(next);
                    kotlin.jvm.internal.r.f(string, "getString(...)");
                    hashMap.put(next, string);
                }
            } catch (Exception unused) {
            }
        }
        return hashMap;
    }

    public static String a(String url, HashMap hashMap) {
        kotlin.jvm.internal.r.g(url, "url");
        if (hashMap == null || hashMap.isEmpty()) {
            return url;
        }
        String str = url;
        for (Map.Entry entry : hashMap.entrySet()) {
            str = kotlin.text.u.G(str, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
        }
        return str;
    }

    public static byte[] a(byte[] compressedData) {
        GZIPInputStream gZIPInputStream;
        kotlin.jvm.internal.r.g(compressedData, "compressedData");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(compressedData);
        GZIPInputStream gZIPInputStream2 = null;
        try {
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            } catch (IOException e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            compressedData = a((InputStream) gZIPInputStream);
        } catch (IOException e11) {
            e = e11;
            gZIPInputStream2 = gZIPInputStream;
            I6.a((byte) 2, "p9", "Failed to decompress response", e);
            gZIPInputStream = gZIPInputStream2;
            a((Closeable) byteArrayInputStream);
            a((Closeable) gZIPInputStream);
            return compressedData;
        } catch (Throwable th3) {
            th = th3;
            gZIPInputStream2 = gZIPInputStream;
            a((Closeable) byteArrayInputStream);
            a((Closeable) gZIPInputStream2);
            throw th;
        }
        a((Closeable) byteArrayInputStream);
        a((Closeable) gZIPInputStream);
        return compressedData;
    }

    public static byte[] a(InputStream input) {
        kotlin.jvm.internal.r.g(input, "input");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int read = input.read(bArr);
                xj.e0 e0Var = xj.e0.f54843a;
                if (-1 != read) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    kotlin.jvm.internal.r.d(byteArray);
                    return byteArray;
                }
            } finally {
                a(byteArrayOutputStream);
            }
        }
    }

    public static void a(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        if (httpURLConnection != null) {
            try {
                inputStream = httpURLConnection.getInputStream();
            } catch (Error | Exception unused) {
                return;
            }
        } else {
            inputStream = null;
        }
        a((Closeable) inputStream);
        a((Closeable) (httpURLConnection != null ? httpURLConnection.getErrorStream() : null));
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public static final void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException | Error | Exception unused) {
            }
        }
    }
}
