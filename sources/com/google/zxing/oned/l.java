package com.google.zxing.oned;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.logging.type.LogSeverity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import com.unity3d.mediation.LevelPlayAdError;
import java.util.ArrayList;
import java.util.List;
/* compiled from: EANManufacturerOrgSupport.java */
/* loaded from: classes2.dex */
final class l {

    /* renamed from: a  reason: collision with root package name */
    private final List<int[]> f20415a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f20416b = new ArrayList();

    private void a(int[] iArr, String str) {
        this.f20415a.add(iArr);
        this.f20416b.add(str);
    }

    private synchronized void b() {
        if (this.f20415a.isEmpty()) {
            a(new int[]{0, 19}, "US/CA");
            a(new int[]{30, 39}, AbstractDevicePopManager.CertificateProperties.COUNTRY);
            a(new int[]{60, 139}, "US/CA");
            a(new int[]{300, 379}, "FR");
            a(new int[]{380}, "BG");
            a(new int[]{383}, "SI");
            a(new int[]{385}, "HR");
            a(new int[]{387}, "BA");
            a(new int[]{400, 440}, "DE");
            a(new int[]{450, 459}, "JP");
            a(new int[]{460, 469}, "RU");
            a(new int[]{471}, "TW");
            a(new int[]{474}, "EE");
            a(new int[]{475}, "LV");
            a(new int[]{476}, "AZ");
            a(new int[]{477}, "LT");
            a(new int[]{478}, "UZ");
            a(new int[]{479}, "LK");
            a(new int[]{480}, "PH");
            a(new int[]{481}, "BY");
            a(new int[]{482}, "UA");
            a(new int[]{484}, "MD");
            a(new int[]{485}, "AM");
            a(new int[]{486}, "GE");
            a(new int[]{487}, "KZ");
            a(new int[]{489}, "HK");
            a(new int[]{490, 499}, "JP");
            a(new int[]{500, IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW}, "GB");
            a(new int[]{IronSourceError.ERROR_NO_INTERNET_CONNECTION}, "GR");
            a(new int[]{528}, "LB");
            a(new int[]{529}, "CY");
            a(new int[]{531}, "MK");
            a(new int[]{535}, "MT");
            a(new int[]{539}, "IE");
            a(new int[]{540, 549}, "BE/LU");
            a(new int[]{560}, "PT");
            a(new int[]{569}, IronSourceConstants.INTERSTITIAL_EVENT_TYPE);
            a(new int[]{570, 579}, "DK");
            a(new int[]{590}, "PL");
            a(new int[]{594}, "RO");
            a(new int[]{599}, "HU");
            a(new int[]{600, IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION}, "ZA");
            a(new int[]{IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION}, "GH");
            a(new int[]{608}, "BH");
            a(new int[]{IronSourceError.ERROR_BN_INSTANCE_RELOAD_TIMEOUT}, "MU");
            a(new int[]{IronSourceError.ERROR_BN_INSTANCE_LOAD_EMPTY_ADAPTER}, RequestConfiguration.MAX_AD_CONTENT_RATING_MA);
            a(new int[]{IronSourceError.ERROR_BN_RELOAD_SKIP_INVISIBLE}, "DZ");
            a(new int[]{IronSourceError.ERROR_BN_UNSUPPORTED_SIZE}, "KE");
            a(new int[]{618}, "CI");
            a(new int[]{619}, "TN");
            a(new int[]{621}, "SY");
            a(new int[]{IronSourceError.ERROR_BN_RELOAD_SKIP_BANNER_LAYOUT_IS_NULL}, "EG");
            a(new int[]{LevelPlayAdError.ERROR_CODE_NO_AD_UNIT_ID_SPECIFIED}, "LY");
            a(new int[]{LevelPlayAdError.ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK}, "JO");
            a(new int[]{LevelPlayAdError.ERROR_CODE_INVALID_AD_UNIT_ID}, "IR");
            a(new int[]{LevelPlayAdError.ERROR_CODE_LOAD_FAILED_ALREADY_CALLED}, "KW");
            a(new int[]{LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK}, "SA");
            a(new int[]{LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW}, "AE");
            a(new int[]{640, 649}, "FI");
            a(new int[]{690, 695}, "CN");
            a(new int[]{700, 709}, "NO");
            a(new int[]{729}, "IL");
            a(new int[]{730, 739}, "SE");
            a(new int[]{740}, "GT");
            a(new int[]{741}, "SV");
            a(new int[]{742}, "HN");
            a(new int[]{743}, "NI");
            a(new int[]{744}, "CR");
            a(new int[]{745}, "PA");
            a(new int[]{746}, "DO");
            a(new int[]{750}, "MX");
            a(new int[]{754, 755}, "CA");
            a(new int[]{759}, "VE");
            a(new int[]{760, 769}, "CH");
            a(new int[]{770}, "CO");
            a(new int[]{773}, "UY");
            a(new int[]{775}, "PE");
            a(new int[]{777}, "BO");
            a(new int[]{779}, "AR");
            a(new int[]{780}, "CL");
            a(new int[]{784}, "PY");
            a(new int[]{785}, "PE");
            a(new int[]{786}, "EC");
            a(new int[]{789, 790}, "BR");
            a(new int[]{LogSeverity.EMERGENCY_VALUE, 839}, "IT");
            a(new int[]{840, 849}, "ES");
            a(new int[]{850}, "CU");
            a(new int[]{858}, "SK");
            a(new int[]{859}, "CZ");
            a(new int[]{860}, "YU");
            a(new int[]{865}, "MN");
            a(new int[]{867}, "KP");
            a(new int[]{868, 869}, "TR");
            a(new int[]{870, 879}, "NL");
            a(new int[]{880}, "KR");
            a(new int[]{885}, "TH");
            a(new int[]{888}, "SG");
            a(new int[]{890}, "IN");
            a(new int[]{893}, "VN");
            a(new int[]{896}, "PK");
            a(new int[]{899}, "ID");
            a(new int[]{900, 919}, "AT");
            a(new int[]{930, 939}, "AU");
            a(new int[]{940, 949}, "AZ");
            a(new int[]{955}, "MY");
            a(new int[]{958}, "MO");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c(String str) {
        int[] iArr;
        int i10;
        b();
        int parseInt = Integer.parseInt(str.substring(0, 3));
        int size = this.f20415a.size();
        for (int i11 = 0; i11 < size && parseInt >= (i10 = (iArr = this.f20415a.get(i11))[0]); i11++) {
            if (iArr.length != 1) {
                i10 = iArr[1];
            }
            if (parseInt <= i10) {
                return this.f20416b.get(i11);
            }
        }
        return null;
    }
}
