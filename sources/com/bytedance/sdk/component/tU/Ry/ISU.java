package com.bytedance.sdk.component.tU.Ry;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.cc;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.HttpUrl;
/* loaded from: classes.dex */
public final class ISU {
    private static final char[] LbE = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final String BOt;
    private final List<String> ISU;
    private final String KN;
    private final String QM;
    private final String QlQ;
    final String Ry;
    private final List<String> jC;
    final String tU;
    final int zJ;

    /* loaded from: classes.dex */
    public static final class Ry {
        List<String> ISU;
        final List<String> KN;
        String LbE;
        String Ry;
        String jC;
        String tU = "";
        String zJ = "";
        int QlQ = -1;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bytedance.sdk.component.tU.Ry.ISU$Ry$Ry  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public enum EnumC0209Ry {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public Ry() {
            ArrayList arrayList = new ArrayList();
            this.KN = arrayList;
            arrayList.add("");
        }

        private boolean KN(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private boolean QlQ(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        public Ry LbE(String str) {
            this.ISU = str != null ? ISU.tU(ISU.Ry(str, HttpUrl.QUERY_ENCODE_SET, true, false, true, true)) : null;
            return this;
        }

        public Ry Ry(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase("http")) {
                    this.Ry = "http";
                } else if (str.equalsIgnoreCase(AuthenticationConstants.HTTPS_PROTOCOL_STRING)) {
                    this.Ry = AuthenticationConstants.HTTPS_PROTOCOL_STRING;
                } else {
                    throw new IllegalArgumentException("unexpected scheme: ".concat(str));
                }
                return this;
            }
            throw new NullPointerException("scheme == null");
        }

        public Ry tU(String str) {
            if (str != null) {
                String QlQ = QlQ(str, 0, str.length());
                if (QlQ != null) {
                    this.LbE = QlQ;
                    return this;
                }
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            throw new NullPointerException("host == null");
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.Ry);
            sb2.append("://");
            if (!this.tU.isEmpty() || !this.zJ.isEmpty()) {
                sb2.append(this.tU);
                if (!this.zJ.isEmpty()) {
                    sb2.append(':');
                    sb2.append(this.zJ);
                }
                sb2.append('@');
            }
            if (this.LbE.indexOf(58) != -1) {
                sb2.append('[');
                sb2.append(this.LbE);
                sb2.append(']');
            } else {
                sb2.append(this.LbE);
            }
            int Ry = Ry();
            if (Ry != ISU.Ry(this.Ry)) {
                sb2.append(':');
                sb2.append(Ry);
            }
            ISU.Ry(sb2, this.KN);
            if (this.ISU != null) {
                sb2.append('?');
                ISU.tU(sb2, this.ISU);
            }
            if (this.jC != null) {
                sb2.append('#');
                sb2.append(this.jC);
            }
            return sb2.toString();
        }

        public Ry zJ(String str) {
            if (str != null) {
                return Ry(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        private static String QlQ(String str, int i10, int i11) {
            return com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(ISU.Ry(str, i10, i11, false));
        }

        private static int LbE(String str, int i10, int i11) {
            while (i10 < i11) {
                char charAt = str.charAt(i10);
                if (charAt == ':') {
                    return i10;
                }
                if (charAt == '[') {
                    do {
                        i10++;
                        if (i10 < i11) {
                        }
                    } while (str.charAt(i10) != ']');
                }
                i10++;
            }
            return i11;
        }

        private void zJ() {
            List<String> list = this.KN;
            if (list.remove(list.size() - 1).isEmpty() && !this.KN.isEmpty()) {
                List<String> list2 = this.KN;
                list2.set(list2.size() - 1, "");
                return;
            }
            this.KN.add("");
        }

        private static int KN(String str, int i10, int i11) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(ISU.Ry(str, i10, i11, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }

        public ISU tU() {
            if (this.Ry != null) {
                if (this.LbE != null) {
                    return new ISU(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private static int zJ(String str, int i10, int i11) {
            int i12 = 0;
            while (i10 < i11) {
                char charAt = str.charAt(i10);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i12++;
                i10++;
            }
            return i12;
        }

        int Ry() {
            int i10 = this.QlQ;
            return i10 != -1 ? i10 : ISU.Ry(this.Ry);
        }

        private Ry Ry(String str, boolean z10) {
            int i10 = 0;
            do {
                int Ry = com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str, i10, str.length(), "/\\");
                Ry(str, i10, Ry, Ry < str.length(), z10);
                i10 = Ry + 1;
            } while (i10 <= str.length());
            return this;
        }

        private static int tU(String str, int i10, int i11) {
            if (i11 - i10 < 2) {
                return -1;
            }
            char charAt = str.charAt(i10);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i10++;
                    if (i10 >= i11) {
                        break;
                    }
                    char charAt2 = str.charAt(i10);
                    if (charAt2 < 'a' || charAt2 > 'z') {
                        if (charAt2 < 'A' || charAt2 > 'Z') {
                            if (charAt2 < '0' || charAt2 > '9') {
                                if (charAt2 != '+' && charAt2 != '-' && charAt2 != '.') {
                                    if (charAt2 == ':') {
                                        return i10;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public Ry Ry(String str, String str2) {
            if (str != null) {
                if (this.ISU == null) {
                    this.ISU = new ArrayList();
                }
                this.ISU.add(ISU.Ry(str, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true));
                this.ISU.add(str2 != null ? ISU.Ry(str2, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        EnumC0209Ry Ry(ISU isu, String str) {
            int Ry;
            int i10;
            int Ry2 = com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str, 0, str.length());
            int tU = com.bytedance.sdk.component.tU.Ry.tU.QM.tU(str, Ry2, str.length());
            if (tU(str, Ry2, tU) != -1) {
                if (str.regionMatches(true, Ry2, "https:", 0, 6)) {
                    this.Ry = AuthenticationConstants.HTTPS_PROTOCOL_STRING;
                    Ry2 += 6;
                } else if (str.regionMatches(true, Ry2, "http:", 0, 5)) {
                    this.Ry = "http";
                    Ry2 += 5;
                } else {
                    return EnumC0209Ry.UNSUPPORTED_SCHEME;
                }
            } else if (isu != null) {
                this.Ry = isu.Ry;
            } else {
                return EnumC0209Ry.MISSING_SCHEME;
            }
            int zJ = zJ(str, Ry2, tU);
            char c10 = '?';
            char c11 = '#';
            if (zJ < 2 && isu != null && isu.Ry.equals(this.Ry)) {
                this.tU = isu.tU();
                this.zJ = isu.zJ();
                this.LbE = isu.tU;
                this.QlQ = isu.zJ;
                this.KN.clear();
                this.KN.addAll(isu.LbE());
                if (Ry2 == tU || str.charAt(Ry2) == '#') {
                    LbE(isu.QlQ());
                }
            } else {
                boolean z10 = false;
                boolean z11 = false;
                int i11 = Ry2 + zJ;
                while (true) {
                    Ry = com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str, i11, tU, "@/\\?#");
                    char charAt = Ry != tU ? str.charAt(Ry) : (char) 65535;
                    if (charAt == 65535 || charAt == c11 || charAt == '/' || charAt == '\\' || charAt == c10) {
                        break;
                    } else if (charAt == '@') {
                        if (!z10) {
                            int Ry3 = com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str, i11, Ry, ':');
                            i10 = Ry;
                            String Ry4 = ISU.Ry(str, i11, Ry3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z11) {
                                Ry4 = this.tU + "%40" + Ry4;
                            }
                            this.tU = Ry4;
                            if (Ry3 != i10) {
                                this.zJ = ISU.Ry(str, Ry3 + 1, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z10 = true;
                            }
                            z11 = true;
                        } else {
                            i10 = Ry;
                            this.zJ += "%40" + ISU.Ry(str, i11, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i11 = i10 + 1;
                        c10 = '?';
                        c11 = '#';
                    }
                }
                int LbE = LbE(str, i11, Ry);
                int i12 = LbE + 1;
                if (i12 < Ry) {
                    this.LbE = QlQ(str, i11, LbE);
                    int KN = KN(str, i12, Ry);
                    this.QlQ = KN;
                    if (KN == -1) {
                        return EnumC0209Ry.INVALID_PORT;
                    }
                } else {
                    this.LbE = QlQ(str, i11, LbE);
                    this.QlQ = ISU.Ry(this.Ry);
                }
                if (this.LbE == null) {
                    return EnumC0209Ry.INVALID_HOST;
                }
                Ry2 = Ry;
            }
            int Ry5 = com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str, Ry2, tU, "?#");
            Ry(str, Ry2, Ry5);
            if (Ry5 < tU && str.charAt(Ry5) == '?') {
                int Ry6 = com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str, Ry5, tU, '#');
                this.ISU = ISU.tU(ISU.Ry(str, Ry5 + 1, Ry6, HttpUrl.QUERY_ENCODE_SET, true, false, true, true, null));
                Ry5 = Ry6;
            }
            if (Ry5 < tU && str.charAt(Ry5) == '#') {
                this.jC = ISU.Ry(str, 1 + Ry5, tU, "", true, false, false, false, null);
            }
            return EnumC0209Ry.SUCCESS;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0028 -> B:12:0x002a). Please submit an issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void Ry(java.lang.String r11, int r12, int r13) {
            /*
                r10 = this;
                if (r12 != r13) goto L3
                return
            L3:
                char r0 = r11.charAt(r12)
                r1 = 47
                java.lang.String r2 = ""
                r3 = 1
                if (r0 == r1) goto L1e
                r1 = 92
                if (r0 != r1) goto L13
                goto L1e
            L13:
                java.util.List<java.lang.String> r0 = r10.KN
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
                goto L2a
            L1e:
                java.util.List<java.lang.String> r0 = r10.KN
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.KN
                r0.add(r2)
            L28:
                int r12 = r12 + 1
            L2a:
                r6 = r12
                if (r6 >= r13) goto L43
                java.lang.String r12 = "/\\"
                int r12 = com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(r11, r6, r13, r12)
                if (r12 >= r13) goto L37
                r0 = r3
                goto L38
            L37:
                r0 = 0
            L38:
                r9 = 1
                r4 = r10
                r5 = r11
                r7 = r12
                r8 = r0
                r4.Ry(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L2a
                goto L28
            L43:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.tU.Ry.ISU.Ry.Ry(java.lang.String, int, int):void");
        }

        private void Ry(String str, int i10, int i11, boolean z10, boolean z11) {
            String Ry = ISU.Ry(str, i10, i11, HttpUrl.PATH_SEGMENT_ENCODE_SET, z11, false, false, true, null);
            if (QlQ(Ry)) {
                return;
            }
            if (KN(Ry)) {
                zJ();
                return;
            }
            List<String> list = this.KN;
            if (list.get(list.size() - 1).isEmpty()) {
                List<String> list2 = this.KN;
                list2.set(list2.size() - 1, Ry);
            } else {
                this.KN.add(Ry);
            }
            if (z10) {
                this.KN.add("");
            }
        }
    }

    ISU(Ry ry) {
        List<String> list;
        this.Ry = ry.Ry;
        this.QlQ = Ry(ry.tU, false);
        this.KN = Ry(ry.zJ, false);
        this.tU = ry.LbE;
        this.zJ = ry.Ry();
        this.ISU = Ry(ry.KN, false);
        List<String> list2 = ry.ISU;
        if (list2 != null) {
            list = Ry(list2, true);
        } else {
            list = null;
        }
        this.jC = list;
        String str = ry.jC;
        this.QM = str != null ? Ry(str, false) : null;
        this.BOt = ry.toString();
    }

    public List<String> LbE() {
        int indexOf = this.BOt.indexOf(47, this.Ry.length() + 3);
        String str = this.BOt;
        int Ry2 = com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < Ry2) {
            int i10 = indexOf + 1;
            int Ry3 = com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(this.BOt, i10, Ry2, '/');
            arrayList.add(this.BOt.substring(i10, Ry3));
            indexOf = Ry3;
        }
        return arrayList;
    }

    public String QlQ() {
        if (this.jC == null) {
            return null;
        }
        int indexOf = this.BOt.indexOf(63) + 1;
        String str = this.BOt;
        return this.BOt.substring(indexOf, com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str, indexOf, str.length(), '#'));
    }

    public URL Ry() {
        try {
            return new URL(this.BOt);
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof ISU) && ((ISU) obj).BOt.equals(this.BOt)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.BOt.hashCode();
    }

    public String tU() {
        if (this.QlQ.isEmpty()) {
            return "";
        }
        int length = this.Ry.length() + 3;
        String str = this.BOt;
        return this.BOt.substring(length, com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str, length, str.length(), ":@"));
    }

    public String toString() {
        return this.BOt;
    }

    public String zJ() {
        if (this.KN.isEmpty()) {
            return "";
        }
        int indexOf = this.BOt.indexOf(64);
        return this.BOt.substring(this.BOt.indexOf(58, this.Ry.length() + 3) + 1, indexOf);
    }

    public static int Ry(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals(AuthenticationConstants.HTTPS_PROTOCOL_STRING) ? 443 : -1;
    }

    static void Ry(StringBuilder sb2, List<String> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append('/');
            sb2.append(list.get(i10));
        }
    }

    static void tU(StringBuilder sb2, List<String> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10 += 2) {
            String str = list.get(i10);
            String str2 = list.get(i10 + 1);
            if (i10 > 0) {
                sb2.append('&');
            }
            sb2.append(str);
            if (str2 != null) {
                sb2.append(cc.T);
                sb2.append(str2);
            }
        }
    }

    public static ISU zJ(String str) {
        Ry ry = new Ry();
        if (ry.Ry((ISU) null, str) == Ry.EnumC0209Ry.SUCCESS) {
            return ry.tU();
        }
        return null;
    }

    static String Ry(String str, boolean z10) {
        return Ry(str, 0, str.length(), z10);
    }

    private List<String> Ry(List<String> list, boolean z10) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            String str = list.get(i10);
            arrayList.add(str != null ? Ry(str, z10) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static List<String> tU(String str) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 <= str.length()) {
            int indexOf = str.indexOf(38, i10);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i10);
            if (indexOf2 != -1 && indexOf2 <= indexOf) {
                arrayList.add(str.substring(i10, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            } else {
                arrayList.add(str.substring(i10, indexOf));
                arrayList.add(null);
            }
            i10 = indexOf + 1;
        }
        return arrayList;
    }

    static String Ry(String str, int i10, int i11, boolean z10) {
        for (int i12 = i10; i12 < i11; i12++) {
            char charAt = str.charAt(i12);
            if (charAt == '%' || (charAt == '+' && z10)) {
                com.bytedance.sdk.component.tU.Ry.tU.Ry ry = new com.bytedance.sdk.component.tU.Ry.tU.Ry();
                ry.Ry(str, i10, i12);
                Ry(ry, str, i12, i11, z10);
                return ry.zJ();
            }
        }
        return str.substring(i10, i11);
    }

    static void Ry(com.bytedance.sdk.component.tU.Ry.tU.Ry ry, String str, int i10, int i11, boolean z10) {
        int i12;
        while (i10 < i11) {
            int codePointAt = str.codePointAt(i10);
            if (codePointAt == 37 && (i12 = i10 + 2) < i11) {
                int Ry2 = com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str.charAt(i10 + 1));
                int Ry3 = com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str.charAt(i12));
                if (Ry2 != -1 && Ry3 != -1) {
                    ry.tU((Ry2 << 4) + Ry3);
                    i10 = i12;
                }
                ry.Ry(codePointAt);
            } else {
                if (codePointAt == 43 && z10) {
                    ry.tU(32);
                }
                ry.Ry(codePointAt);
            }
            i10 += Character.charCount(codePointAt);
        }
    }

    static boolean Ry(String str, int i10, int i11) {
        int i12 = i10 + 2;
        return i12 < i11 && str.charAt(i10) == '%' && com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str.charAt(i10 + 1)) != -1 && com.bytedance.sdk.component.tU.Ry.tU.QM.Ry(str.charAt(i12)) != -1;
    }

    static String Ry(String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) {
        int i12 = i10;
        while (i12 < i11) {
            int codePointAt = str.codePointAt(i12);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z13)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z10 && (!z11 || Ry(str, i12, i11)))) && (codePointAt != 43 || !z12))) {
                    i12 += Character.charCount(codePointAt);
                }
            }
            com.bytedance.sdk.component.tU.Ry.tU.Ry ry = new com.bytedance.sdk.component.tU.Ry.tU.Ry();
            ry.Ry(str, i10, i12);
            Ry(ry, str, i12, i11, str2, z10, z11, z12, z13, charset);
            return ry.zJ();
        }
        return str.substring(i10, i11);
    }

    static void Ry(com.bytedance.sdk.component.tU.Ry.tU.Ry ry, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) {
        com.bytedance.sdk.component.tU.Ry.tU.Ry ry2 = null;
        while (i10 < i11) {
            int codePointAt = str.codePointAt(i10);
            if (!z10 || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt == 43 && z12) {
                    ry.Ry(z10 ? "+" : "%2B");
                } else if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || !z13) && str2.indexOf(codePointAt) == -1 && (codePointAt != 37 || (z10 && (!z11 || Ry(str, i10, i11)))))) {
                    ry.Ry(codePointAt);
                } else {
                    if (ry2 == null) {
                        ry2 = new com.bytedance.sdk.component.tU.Ry.tU.Ry();
                    }
                    if (charset != null && !charset.equals(com.bytedance.sdk.component.tU.Ry.tU.QM.Ry)) {
                        ry2.Ry(str, i10, Character.charCount(codePointAt) + i10, charset);
                    } else {
                        ry2.Ry(codePointAt);
                    }
                    while (!ry2.Ry()) {
                        int tU = ry2.tU() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        ry.tU(37);
                        char[] cArr = LbE;
                        ry.tU((int) cArr[(tU >> 4) & 15]);
                        ry.tU((int) cArr[tU & 15]);
                    }
                }
            }
            i10 += Character.charCount(codePointAt);
        }
    }

    static String Ry(String str, String str2, boolean z10, boolean z11, boolean z12, boolean z13) {
        return Ry(str, 0, str.length(), str2, z10, z11, z12, z13, null);
    }
}
