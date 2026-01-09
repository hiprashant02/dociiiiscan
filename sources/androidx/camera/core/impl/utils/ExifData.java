package androidx.camera.core.impl.utils;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.i1;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.n1;
import androidx.core.util.i;
import com.google.android.gms.ads.RequestConfiguration;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.ws.WebSocketProtocol;
/* loaded from: classes.dex */
public class ExifData {

    /* renamed from: c  reason: collision with root package name */
    static final String[] f3044c = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: d  reason: collision with root package name */
    private static final d[] f3045d;

    /* renamed from: e  reason: collision with root package name */
    private static final d[] f3046e;

    /* renamed from: f  reason: collision with root package name */
    private static final d[] f3047f;

    /* renamed from: g  reason: collision with root package name */
    static final d[] f3048g;

    /* renamed from: h  reason: collision with root package name */
    private static final d[] f3049h;

    /* renamed from: i  reason: collision with root package name */
    static final d[][] f3050i;

    /* renamed from: j  reason: collision with root package name */
    static final HashSet<String> f3051j;

    /* renamed from: a  reason: collision with root package name */
    private final List<Map<String, androidx.camera.core.impl.utils.b>> f3052a;

    /* renamed from: b  reason: collision with root package name */
    private final ByteOrder f3053b;

    /* loaded from: classes.dex */
    public enum WhiteBalanceMode {
        AUTO,
        MANUAL
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3054a;

        static {
            int[] iArr = new int[CameraCaptureMetaData$FlashState.values().length];
            f3054a = iArr;
            try {
                iArr[CameraCaptureMetaData$FlashState.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3054a[CameraCaptureMetaData$FlashState.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3054a[CameraCaptureMetaData$FlashState.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: c  reason: collision with root package name */
        private static final Pattern f3055c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: d  reason: collision with root package name */
        private static final Pattern f3056d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: e  reason: collision with root package name */
        private static final Pattern f3057e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: f  reason: collision with root package name */
        static final List<HashMap<String, d>> f3058f = Collections.list(new a());

        /* renamed from: a  reason: collision with root package name */
        final List<Map<String, androidx.camera.core.impl.utils.b>> f3059a = Collections.list(new C0031b());

        /* renamed from: b  reason: collision with root package name */
        private final ByteOrder f3060b;

        /* loaded from: classes.dex */
        class a implements Enumeration<HashMap<String, d>> {

            /* renamed from: a  reason: collision with root package name */
            int f3061a = 0;

            a() {
            }

            @Override // java.util.Enumeration
            /* renamed from: a */
            public HashMap<String, d> nextElement() {
                d[] dVarArr;
                HashMap<String, d> hashMap = new HashMap<>();
                for (d dVar : ExifData.f3050i[this.f3061a]) {
                    hashMap.put(dVar.f3087b, dVar);
                }
                this.f3061a++;
                return hashMap;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                if (this.f3061a < ExifData.f3050i.length) {
                    return true;
                }
                return false;
            }
        }

        /* renamed from: androidx.camera.core.impl.utils.ExifData$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0031b implements Enumeration<Map<String, androidx.camera.core.impl.utils.b>> {

            /* renamed from: a  reason: collision with root package name */
            int f3062a = 0;

            C0031b() {
            }

            @Override // java.util.Enumeration
            /* renamed from: a */
            public Map<String, androidx.camera.core.impl.utils.b> nextElement() {
                this.f3062a++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                if (this.f3062a < ExifData.f3050i.length) {
                    return true;
                }
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class c implements Enumeration<Map<String, androidx.camera.core.impl.utils.b>> {

            /* renamed from: a  reason: collision with root package name */
            final Enumeration<Map<String, androidx.camera.core.impl.utils.b>> f3064a;

            c() {
                this.f3064a = Collections.enumeration(b.this.f3059a);
            }

            @Override // java.util.Enumeration
            /* renamed from: a */
            public Map<String, androidx.camera.core.impl.utils.b> nextElement() {
                return new HashMap(this.f3064a.nextElement());
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f3064a.hasMoreElements();
            }
        }

        b(ByteOrder byteOrder) {
            this.f3060b = byteOrder;
        }

        private static Pair<Integer, Integer> b(String str) {
            int intValue;
            int i10;
            if (str.contains(SchemaConstants.SEPARATOR_COMMA)) {
                String[] split = str.split(SchemaConstants.SEPARATOR_COMMA, -1);
                Pair<Integer, Integer> b10 = b(split[0]);
                if (((Integer) b10.first).intValue() == 2) {
                    return b10;
                }
                for (int i11 = 1; i11 < split.length; i11++) {
                    Pair<Integer, Integer> b11 = b(split[i11]);
                    if (!((Integer) b11.first).equals(b10.first) && !((Integer) b11.second).equals(b10.first)) {
                        intValue = -1;
                    } else {
                        intValue = ((Integer) b10.first).intValue();
                    }
                    if (((Integer) b10.second).intValue() != -1 && (((Integer) b11.first).equals(b10.second) || ((Integer) b11.second).equals(b10.second))) {
                        i10 = ((Integer) b10.second).intValue();
                    } else {
                        i10 = -1;
                    }
                    if (intValue == -1 && i10 == -1) {
                        return new Pair<>(2, -1);
                    }
                    if (intValue == -1) {
                        b10 = new Pair<>(Integer.valueOf(i10), -1);
                    } else if (i10 == -1) {
                        b10 = new Pair<>(Integer.valueOf(intValue), -1);
                    }
                }
                return b10;
            } else if (str.contains("/")) {
                String[] split2 = str.split("/", -1);
                if (split2.length == 2) {
                    try {
                        long parseDouble = (long) Double.parseDouble(split2[0]);
                        long parseDouble2 = (long) Double.parseDouble(split2[1]);
                        if (parseDouble >= 0 && parseDouble2 >= 0) {
                            if (parseDouble <= 2147483647L && parseDouble2 <= 2147483647L) {
                                return new Pair<>(10, 5);
                            }
                            return new Pair<>(5, -1);
                        }
                        return new Pair<>(10, -1);
                    } catch (NumberFormatException unused) {
                    }
                }
                return new Pair<>(2, -1);
            } else {
                try {
                    try {
                        long parseLong = Long.parseLong(str);
                        int i12 = (parseLong > 0L ? 1 : (parseLong == 0L ? 0 : -1));
                        if (i12 >= 0 && parseLong <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                            return new Pair<>(3, 4);
                        }
                        if (i12 < 0) {
                            return new Pair<>(9, -1);
                        }
                        return new Pair<>(4, -1);
                    } catch (NumberFormatException unused2) {
                        return new Pair<>(2, -1);
                    }
                } catch (NumberFormatException unused3) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            }
        }

        private void d(String str, String str2, List<Map<String, androidx.camera.core.impl.utils.b>> list) {
            for (Map<String, androidx.camera.core.impl.utils.b> map : list) {
                if (map.containsKey(str)) {
                    return;
                }
            }
            e(str, str2, list);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x018a, code lost:
            if (r7 != r0) goto L100;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void e(java.lang.String r18, java.lang.String r19, java.util.List<java.util.Map<java.lang.String, androidx.camera.core.impl.utils.b>> r20) {
            /*
                Method dump skipped, instructions count: 772
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.ExifData.b.e(java.lang.String, java.lang.String, java.util.List):void");
        }

        public ExifData a() {
            ArrayList list = Collections.list(new c());
            if (!list.get(1).isEmpty()) {
                d("ExposureProgram", String.valueOf(0), list);
                d("ExifVersion", "0230", list);
                d("ComponentsConfiguration", "1,2,3,0", list);
                d("MeteringMode", String.valueOf(0), list);
                d("LightSource", String.valueOf(0), list);
                d("FlashpixVersion", "0100", list);
                d("FocalPlaneResolutionUnit", String.valueOf(2), list);
                d("FileSource", String.valueOf(3), list);
                d("SceneType", String.valueOf(1), list);
                d("CustomRendered", String.valueOf(0), list);
                d("SceneCaptureType", String.valueOf(0), list);
                d("Contrast", String.valueOf(0), list);
                d("Saturation", String.valueOf(0), list);
                d("Sharpness", String.valueOf(0), list);
            }
            if (!list.get(2).isEmpty()) {
                d("GPSVersionID", "2300", list);
                d("GPSSpeedRef", "K", list);
                d("GPSTrackRef", RequestConfiguration.MAX_AD_CONTENT_RATING_T, list);
                d("GPSImgDirectionRef", RequestConfiguration.MAX_AD_CONTENT_RATING_T, list);
                d("GPSDestBearingRef", RequestConfiguration.MAX_AD_CONTENT_RATING_T, list);
                d("GPSDestDistanceRef", "K", list);
            }
            return new ExifData(this.f3060b, list);
        }

        public b c(String str, String str2) {
            e(str, str2, this.f3059a);
            return this;
        }

        public b f(long j10) {
            return c("ExposureTime", String.valueOf(j10 / TimeUnit.SECONDS.toNanos(1L)));
        }

        public b g(CameraCaptureMetaData$FlashState cameraCaptureMetaData$FlashState) {
            int i10;
            if (cameraCaptureMetaData$FlashState == CameraCaptureMetaData$FlashState.UNKNOWN) {
                return this;
            }
            int i11 = a.f3054a[cameraCaptureMetaData$FlashState.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        n1.l("ExifData", "Unknown flash state: " + cameraCaptureMetaData$FlashState);
                        return this;
                    }
                    i10 = 1;
                } else {
                    i10 = 32;
                }
            } else {
                i10 = 0;
            }
            if ((i10 & 1) == 1) {
                c("LightSource", String.valueOf(4));
            }
            return c("Flash", String.valueOf(i10));
        }

        public b h(float f10) {
            return c("FocalLength", new e(f10 * 1000.0f, 1000L).toString());
        }

        public b i(int i10) {
            return c("ImageLength", String.valueOf(i10));
        }

        public b j(int i10) {
            return c("ImageWidth", String.valueOf(i10));
        }

        public b k(int i10) {
            return c("SensitivityType", String.valueOf(3)).c("PhotographicSensitivity", String.valueOf(Math.min((int) Settings.DEFAULT_INITIAL_WINDOW_SIZE, i10)));
        }

        public b l(float f10) {
            return c("FNumber", String.valueOf(f10));
        }

        public b m(int i10) {
            int i11;
            if (i10 != 0) {
                if (i10 != 90) {
                    if (i10 != 180) {
                        if (i10 != 270) {
                            n1.l("ExifData", "Unexpected orientation value: " + i10 + ". Must be one of 0, 90, 180, 270.");
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                    } else {
                        i11 = 3;
                    }
                } else {
                    i11 = 6;
                }
            } else {
                i11 = 1;
            }
            return c("Orientation", String.valueOf(i11));
        }

        public b n(WhiteBalanceMode whiteBalanceMode) {
            String valueOf;
            int ordinal = whiteBalanceMode.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    valueOf = null;
                } else {
                    valueOf = String.valueOf(1);
                }
            } else {
                valueOf = String.valueOf(0);
            }
            return c("WhiteBalance", valueOf);
        }
    }

    static {
        d[] dVarArr = {new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("Make", 271, 2), new d("Model", 272, 2), new d("Orientation", 274, 3), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("ResolutionUnit", 296, 3), new d("Software", Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2), new d("DateTime", 306, 2), new d("YCbCrPositioning", 531, 3), new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4)};
        f3045d = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("PhotographicSensitivity", 34855, 3), new d("SensitivityType", 34864, 3), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("ComponentsConfiguration", 37121, 7), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("SceneCaptureType", 41990, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3)};
        f3046e = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSpeedRef", 12, 2), new d("GPSTrackRef", 14, 2), new d("GPSImgDirectionRef", 16, 2), new d("GPSDestBearingRef", 23, 2), new d("GPSDestDistanceRef", 25, 2)};
        f3047f = dVarArr3;
        f3048g = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        f3049h = dVarArr4;
        f3050i = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4};
        f3051j = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    ExifData(ByteOrder byteOrder, List<Map<String, androidx.camera.core.impl.utils.b>> list) {
        boolean z10;
        if (list.size() == f3050i.length) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.j(z10, "Malformed attributes list. Number of IFDs mismatch.");
        this.f3053b = byteOrder;
        this.f3052a = list;
    }

    public static b a() {
        return new b(ByteOrder.BIG_ENDIAN).c("Orientation", String.valueOf(1)).c("XResolution", "72/1").c("YResolution", "72/1").c("ResolutionUnit", String.valueOf(2)).c("YCbCrPositioning", String.valueOf(1)).c("Make", Build.MANUFACTURER).c("Model", Build.MODEL);
    }

    public static ExifData b(i1 i1Var, int i10) {
        b a10 = a();
        if (i1Var.Q0() != null) {
            i1Var.Q0().b(a10);
        }
        a10.m(i10);
        return a10.j(i1Var.getWidth()).i(i1Var.getHeight()).a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, androidx.camera.core.impl.utils.b> c(int i10) {
        int length = f3050i.length;
        i.c(i10, 0, length, "Invalid IFD index: " + i10 + ". Index should be between [0, EXIF_TAGS.length] ");
        return this.f3052a.get(i10);
    }

    public ByteOrder d() {
        return this.f3053b;
    }
}
