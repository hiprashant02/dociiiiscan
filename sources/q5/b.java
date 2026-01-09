package q5;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.f;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.EnumMap;
import java.util.HashSet;
/* compiled from: QRGEncoder.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f50939a;

    /* renamed from: b  reason: collision with root package name */
    private String f50940b = null;

    /* renamed from: c  reason: collision with root package name */
    private String f50941c = null;

    /* renamed from: d  reason: collision with root package name */
    private String f50942d = null;

    /* renamed from: e  reason: collision with root package name */
    private BarcodeFormat f50943e = null;

    /* renamed from: f  reason: collision with root package name */
    private boolean f50944f;

    public b(String str, Bundle bundle, String str2, int i10) {
        this.f50944f = false;
        this.f50939a = i10;
        this.f50944f = b(str, bundle, str2);
    }

    private boolean b(String str, Bundle bundle, String str2) {
        BarcodeFormat barcodeFormat = BarcodeFormat.QR_CODE;
        this.f50943e = barcodeFormat;
        this.f50943e = barcodeFormat;
        c(str, bundle, str2);
        String str3 = this.f50940b;
        if (str3 != null && str3.length() > 0) {
            return true;
        }
        return false;
    }

    private void c(String str, Bundle bundle, String str2) {
        if (str2 == null) {
            str2 = "TEXT_TYPE";
        }
        int i10 = 0;
        char c10 = 65535;
        switch (str2.hashCode()) {
            case -1309271157:
                if (str2.equals("PHONE_TYPE")) {
                    c10 = 0;
                    break;
                }
                break;
            case -670199783:
                if (str2.equals("CONTACT_TYPE")) {
                    c10 = 1;
                    break;
                }
                break;
            case 549083983:
                if (str2.equals("URL_KEY")) {
                    c10 = 2;
                    break;
                }
                break;
            case 709220992:
                if (str2.equals("SMS_TYPE")) {
                    c10 = 3;
                    break;
                }
                break;
            case 1349204356:
                if (str2.equals("LOCATION_TYPE")) {
                    c10 = 4;
                    break;
                }
                break;
            case 1778595596:
                if (str2.equals("TEXT_TYPE")) {
                    c10 = 5;
                    break;
                }
                break;
            case 1833351709:
                if (str2.equals("EMAIL_TYPE")) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                String f10 = f(str);
                if (f10 != null) {
                    this.f50940b = "Phone :-" + f10;
                    this.f50941c = PhoneNumberUtils.formatNumber(f10);
                    this.f50942d = "Phone";
                    return;
                }
                return;
            case 1:
                if (bundle != null) {
                    StringBuilder sb2 = new StringBuilder(100);
                    StringBuilder sb3 = new StringBuilder(100);
                    sb2.append("MECARD:");
                    String f11 = f(bundle.getString("name"));
                    if (f11 != null) {
                        sb2.append("N:");
                        sb2.append(d(f11));
                        sb2.append(';');
                        sb3.append(f11);
                    }
                    String f12 = f(bundle.getString("postal"));
                    if (f12 != null) {
                        sb2.append("ADR:");
                        sb2.append(d(f12));
                        sb2.append(';');
                        sb3.append('\n');
                        sb3.append(f12);
                    }
                    HashSet<String> hashSet = new HashSet(a.f50935a.length);
                    int i11 = 0;
                    while (true) {
                        String[] strArr = a.f50935a;
                        if (i11 < strArr.length) {
                            String f13 = f(bundle.getString(strArr[i11]));
                            if (f13 != null) {
                                hashSet.add(f13);
                            }
                            i11++;
                        } else {
                            for (String str3 : hashSet) {
                                sb2.append("TEL:");
                                sb2.append(d(str3));
                                sb2.append(';');
                                sb3.append('\n');
                                sb3.append(PhoneNumberUtils.formatNumber(str3));
                            }
                            HashSet<String> hashSet2 = new HashSet(a.f50937c.length);
                            while (true) {
                                String[] strArr2 = a.f50937c;
                                if (i10 < strArr2.length) {
                                    String f14 = f(bundle.getString(strArr2[i10]));
                                    if (f14 != null) {
                                        hashSet2.add(f14);
                                    }
                                    i10++;
                                } else {
                                    for (String str4 : hashSet2) {
                                        sb2.append("EMAIL:");
                                        sb2.append(d(str4));
                                        sb2.append(';');
                                        sb3.append('\n');
                                        sb3.append(str4);
                                    }
                                    String f15 = f(bundle.getString("URL_KEY"));
                                    if (f15 != null) {
                                        sb2.append("URL:");
                                        sb2.append(f15);
                                        sb2.append(';');
                                        sb3.append('\n');
                                        sb3.append(f15);
                                    }
                                    String f16 = f(bundle.getString("NOTE_KEY"));
                                    if (f16 != null) {
                                        sb2.append("NOTE:");
                                        sb2.append(d(f16));
                                        sb2.append(';');
                                        sb3.append('\n');
                                        sb3.append(f16);
                                    }
                                    if (sb3.length() > 0) {
                                        sb2.append(';');
                                        this.f50940b = sb2.toString();
                                        this.f50941c = sb3.toString();
                                        this.f50942d = "Contact";
                                        return;
                                    }
                                    this.f50940b = null;
                                    this.f50941c = null;
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    return;
                }
            case 2:
                String f17 = f(str);
                if (f17 != null) {
                    this.f50940b = "URL :-" + f17;
                    this.f50941c = f17;
                    this.f50942d = "URL";
                    return;
                }
                return;
            case 3:
                String f18 = f(str);
                if (f18 != null) {
                    this.f50940b = "SMS :-" + f18;
                    this.f50941c = PhoneNumberUtils.formatNumber(f18);
                    this.f50942d = "SMS";
                    return;
                }
                return;
            case 4:
                if (bundle != null) {
                    float f19 = bundle.getFloat("LAT", Float.MAX_VALUE);
                    float f20 = bundle.getFloat("LONG", Float.MAX_VALUE);
                    if (f19 != Float.MAX_VALUE && f20 != Float.MAX_VALUE) {
                        this.f50940b = "geo:" + f19 + ',' + f20;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(f19);
                        sb4.append(SchemaConstants.SEPARATOR_COMMA);
                        sb4.append(f20);
                        this.f50941c = sb4.toString();
                        this.f50942d = "Location";
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (str != null && str.length() > 0) {
                    this.f50940b = "Text :-" + str;
                    this.f50941c = str;
                    this.f50942d = "Text";
                    return;
                }
                return;
            case 6:
                String f21 = f(str);
                if (f21 != null) {
                    this.f50940b = "E-Mail :-" + f21;
                    this.f50941c = f21;
                    this.f50942d = "E-Mail";
                    return;
                }
                return;
            default:
                return;
        }
    }

    private static String d(String str) {
        if (str != null) {
            if (str.indexOf(58) >= 0 || str.indexOf(59) >= 0) {
                int length = str.length();
                StringBuilder sb2 = new StringBuilder(length);
                for (int i10 = 0; i10 < length; i10++) {
                    char charAt = str.charAt(i10);
                    if (charAt == ':' || charAt == ';') {
                        sb2.append('\\');
                    }
                    sb2.append(charAt);
                }
                return sb2.toString();
            }
            return str;
        }
        return str;
    }

    private static String e(CharSequence charSequence) {
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (charSequence.charAt(i10) > 255) {
                return "UTF-8";
            }
        }
        return null;
    }

    private static String f(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() == 0) {
            return null;
        }
        return trim;
    }

    public Bitmap a() {
        int i10;
        EnumMap enumMap = null;
        if (!this.f50944f) {
            return null;
        }
        String e10 = e(this.f50940b);
        if (e10 != null) {
            enumMap = new EnumMap(EncodeHintType.class);
            enumMap.put((EnumMap) EncodeHintType.CHARACTER_SET, (EncodeHintType) e10);
        }
        f fVar = new f();
        String str = this.f50940b;
        BarcodeFormat barcodeFormat = this.f50943e;
        int i11 = this.f50939a;
        he.b a10 = fVar.a(str, barcodeFormat, i11, i11, enumMap);
        int l10 = a10.l();
        int i12 = a10.i();
        int[] iArr = new int[l10 * i12];
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 * l10;
            for (int i15 = 0; i15 < l10; i15++) {
                int i16 = i14 + i15;
                if (a10.e(i15, i13)) {
                    i10 = -16777216;
                } else {
                    i10 = -1;
                }
                iArr[i16] = i10;
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(l10, i12, Bitmap.Config.ARGB_8888);
        createBitmap.setPixels(iArr, 0, l10, 0, 0, l10, i12);
        return createBitmap;
    }
}
