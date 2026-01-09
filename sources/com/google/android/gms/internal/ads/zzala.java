package com.google.android.gms.internal.ads;

import android.text.Layout;
import com.ironsource.b9;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzala implements zzaka {
    private final XmlPullParserFactory zzi;
    private static final Pattern zzc = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern zzd = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern zze = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern zza = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern zzb = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    private static final Pattern zzf = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    private static final Pattern zzg = Pattern.compile("^(\\d+) (\\d+)$");
    private static final zzaky zzh = new zzaky(30.0f, 1, 1);

    public zzala() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.zzi = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:
        if (r13.equals("s") != false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static long zzc(java.lang.String r13, com.google.android.gms.internal.ads.zzaky r14) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzala.zzc(java.lang.String, com.google.android.gms.internal.ads.zzaky):long");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static Layout.Alignment zzd(String str) {
        char c10;
        String zza2 = zzftc.zza(str);
        switch (zza2.hashCode()) {
            case -1364013995:
                if (zza2.equals("center")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 100571:
                if (zza2.equals("end")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 3317767:
                if (zza2.equals("left")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 108511772:
                if (zza2.equals("right")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case 109757538:
                if (zza2.equals("start")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        if (c10 != 0 && c10 != 1) {
            if (c10 != 2 && c10 != 3) {
                if (c10 != 4) {
                    return null;
                }
                return Layout.Alignment.ALIGN_CENTER;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }

    private static zzald zze(zzald zzaldVar) {
        if (zzaldVar == null) {
            return new zzald();
        }
        return zzaldVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static zzald zzf(XmlPullParser xmlPullParser, zzald zzaldVar) {
        char c10;
        Matcher matcher;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
            char c11 = 65535;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        c10 = 6;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -1289044182:
                    if (attributeName.equals("extent")) {
                        c10 = 16;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        c10 = 7;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -1008619738:
                    if (attributeName.equals("origin")) {
                        c10 = 15;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        c10 = '\f';
                        break;
                    }
                    c10 = 65535;
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        c10 = 5;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        c10 = '\n';
                        break;
                    }
                    c10 = 65535;
                    break;
                case 94842723:
                    if (attributeName.equals(b9.h.S)) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        c10 = 14;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        c10 = '\t';
                        break;
                    }
                    c10 = 65535;
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        c10 = 4;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        c10 = '\r';
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        c10 = 11;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        c10 = '\b';
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            switch (c10) {
                case 0:
                    if ("style".equals(xmlPullParser.getName())) {
                        zzaldVar = zze(zzaldVar);
                        zzaldVar.zzt(attributeValue);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    zzaldVar = zze(zzaldVar);
                    try {
                        zzaldVar.zzm(zzdi.zzb(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        zzdx.zzf("TtmlParser", "Failed parsing background value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                case 2:
                    zzaldVar = zze(zzaldVar);
                    try {
                        zzaldVar.zzp(zzdi.zzb(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused2) {
                        zzdx.zzf("TtmlParser", "Failed parsing color value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                case 3:
                    zzaldVar = zze(zzaldVar);
                    zzaldVar.zzq(attributeValue);
                    break;
                case 4:
                    try {
                        zzaldVar = zze(zzaldVar);
                        int i11 = zzeu.zza;
                        String[] split = attributeValue.split("\\s+", -1);
                        int length = split.length;
                        if (length == 1) {
                            matcher = zze.matcher(attributeValue);
                        } else if (length == 2) {
                            matcher = zze.matcher(split[1]);
                            zzdx.zzf("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                        } else {
                            throw new zzajw("Invalid number of entries for fontSize: " + length + ".");
                        }
                        if (matcher.matches()) {
                            String group = matcher.group(3);
                            group.getClass();
                            int hashCode = group.hashCode();
                            if (hashCode != 37) {
                                if (hashCode != 3240) {
                                    if (hashCode == 3592 && group.equals("px")) {
                                        c11 = 0;
                                    }
                                } else if (group.equals("em")) {
                                    c11 = 1;
                                }
                            } else if (group.equals("%")) {
                                c11 = 2;
                            }
                            if (c11 != 0) {
                                if (c11 != 1) {
                                    if (c11 == 2) {
                                        zzaldVar.zzs(3);
                                    } else {
                                        throw new zzajw("Invalid unit for fontSize: '" + group + "'.");
                                    }
                                } else {
                                    zzaldVar.zzs(2);
                                }
                            } else {
                                zzaldVar.zzs(1);
                            }
                            String group2 = matcher.group(1);
                            group2.getClass();
                            zzaldVar.zzr(Float.parseFloat(group2));
                            break;
                        } else {
                            throw new zzajw("Invalid expression for fontSize: '" + attributeValue + "'.");
                        }
                    } catch (zzajw unused3) {
                        zzdx.zzf("TtmlParser", "Failed parsing fontSize value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                case 5:
                    zzaldVar = zze(zzaldVar);
                    zzaldVar.zzn("bold".equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    zzaldVar = zze(zzaldVar);
                    zzaldVar.zzu("italic".equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    zzaldVar = zze(zzaldVar);
                    zzaldVar.zzB(zzd(attributeValue));
                    break;
                case '\b':
                    zzaldVar = zze(zzaldVar);
                    zzaldVar.zzw(zzd(attributeValue));
                    break;
                case '\t':
                    String zza2 = zzftc.zza(attributeValue);
                    int hashCode2 = zza2.hashCode();
                    if (hashCode2 != 96673) {
                        if (hashCode2 == 3387192 && zza2.equals("none")) {
                            c11 = 0;
                        }
                    } else if (zza2.equals("all")) {
                        c11 = 1;
                    }
                    if (c11 != 0) {
                        if (c11 != 1) {
                            break;
                        } else {
                            zzaldVar = zze(zzaldVar);
                            zzaldVar.zzC(true);
                            break;
                        }
                    } else {
                        zzaldVar = zze(zzaldVar);
                        zzaldVar.zzC(false);
                        break;
                    }
                case '\n':
                    String zza3 = zzftc.zza(attributeValue);
                    switch (zza3.hashCode()) {
                        case -618561360:
                            if (zza3.equals("baseContainer")) {
                                c11 = 2;
                                break;
                            }
                            break;
                        case -410956671:
                            if (zza3.equals("container")) {
                                c11 = 0;
                                break;
                            }
                            break;
                        case -250518009:
                            if (zza3.equals("delimiter")) {
                                c11 = 5;
                                break;
                            }
                            break;
                        case -136074796:
                            if (zza3.equals("textContainer")) {
                                c11 = 4;
                                break;
                            }
                            break;
                        case 3016401:
                            if (zza3.equals("base")) {
                                c11 = 1;
                                break;
                            }
                            break;
                        case 3556653:
                            if (zza3.equals(b9.h.K0)) {
                                c11 = 3;
                                break;
                            }
                            break;
                    }
                    if (c11 != 0) {
                        if (c11 != 1 && c11 != 2) {
                            if (c11 != 3 && c11 != 4) {
                                if (c11 != 5) {
                                    break;
                                } else {
                                    zzaldVar = zze(zzaldVar);
                                    zzaldVar.zzz(4);
                                    break;
                                }
                            } else {
                                zzaldVar = zze(zzaldVar);
                                zzaldVar.zzz(3);
                                break;
                            }
                        } else {
                            zzaldVar = zze(zzaldVar);
                            zzaldVar.zzz(2);
                            break;
                        }
                    } else {
                        zzaldVar = zze(zzaldVar);
                        zzaldVar.zzz(1);
                        break;
                    }
                case 11:
                    String zza4 = zzftc.zza(attributeValue);
                    int hashCode3 = zza4.hashCode();
                    if (hashCode3 != -1392885889) {
                        if (hashCode3 == 92734940 && zza4.equals("after")) {
                            c11 = 1;
                        }
                    } else if (zza4.equals("before")) {
                        c11 = 0;
                    }
                    if (c11 != 0) {
                        if (c11 != 1) {
                            break;
                        } else {
                            zzaldVar = zze(zzaldVar);
                            zzaldVar.zzy(2);
                            break;
                        }
                    } else {
                        zzaldVar = zze(zzaldVar);
                        zzaldVar.zzy(1);
                        break;
                    }
                case '\f':
                    String zza5 = zzftc.zza(attributeValue);
                    switch (zza5.hashCode()) {
                        case -1461280213:
                            if (zza5.equals("nounderline")) {
                                c11 = 3;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (zza5.equals("underline")) {
                                c11 = 2;
                                break;
                            }
                            break;
                        case 913457136:
                            if (zza5.equals("nolinethrough")) {
                                c11 = 1;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (zza5.equals("linethrough")) {
                                c11 = 0;
                                break;
                            }
                            break;
                    }
                    if (c11 != 0) {
                        if (c11 != 1) {
                            if (c11 != 2) {
                                if (c11 != 3) {
                                    break;
                                } else {
                                    zzaldVar = zze(zzaldVar);
                                    zzaldVar.zzE(false);
                                    break;
                                }
                            } else {
                                zzaldVar = zze(zzaldVar);
                                zzaldVar.zzE(true);
                                break;
                            }
                        } else {
                            zzaldVar = zze(zzaldVar);
                            zzaldVar.zzv(false);
                            break;
                        }
                    } else {
                        zzaldVar = zze(zzaldVar);
                        zzaldVar.zzv(true);
                        break;
                    }
                case '\r':
                    zzaldVar = zze(zzaldVar);
                    zzaldVar.zzD(zzakw.zza(attributeValue));
                    break;
                case 14:
                    zzaldVar = zze(zzaldVar);
                    Matcher matcher2 = zza.matcher(attributeValue);
                    float f10 = Float.MAX_VALUE;
                    if (!matcher2.matches()) {
                        zzdx.zzf("TtmlParser", "Invalid value for shear: ".concat(String.valueOf(attributeValue)));
                    } else {
                        try {
                            String group3 = matcher2.group(1);
                            group3.getClass();
                            f10 = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(group3)));
                        } catch (NumberFormatException e10) {
                            zzdx.zzg("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e10);
                        }
                    }
                    zzaldVar.zzA(f10);
                    break;
                case 15:
                    zzaldVar = zze(zzaldVar);
                    zzaldVar.zzx(attributeValue);
                    break;
                case 16:
                    zzaldVar = zze(zzaldVar);
                    zzaldVar.zzo(attributeValue);
                    break;
            }
        }
        return zzaldVar;
    }

    private static String[] zzg(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return new String[0];
        }
        int i10 = zzeu.zza;
        return trim.split("\\s+", -1);
    }

    @Override // com.google.android.gms.internal.ads.zzaka
    public final void zza(byte[] bArr, int i10, int i11, zzajz zzajzVar, zzdk zzdkVar) {
        zzaju.zza(zzb(bArr, i10, i11), zzajzVar, zzdkVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0272 A[Catch: IOException -> 0x06f5, XmlPullParserException -> 0x06ff, LOOP:1: B:111:0x0272->B:264:0x0516, LOOP_START, PHI: r2 r10 
      PHI: (r2v43 com.google.android.gms.internal.ads.zzaky) = (r2v10 com.google.android.gms.internal.ads.zzaky), (r2v91 com.google.android.gms.internal.ads.zzaky) binds: [B:110:0x0270, B:264:0x0516] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v17 java.lang.String) = (r10v6 java.lang.String), (r10v31 java.lang.String) binds: [B:110:0x0270, B:264:0x0516] A[DONT_GENERATE, DONT_INLINE], TryCatch #16 {IOException -> 0x06f5, XmlPullParserException -> 0x06ff, blocks: (B:3:0x0006, B:6:0x0062, B:8:0x006d, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:21:0x009c, B:25:0x00ae, B:27:0x00cd, B:29:0x00d7, B:30:0x00db, B:32:0x00e7, B:34:0x00f2, B:60:0x0176, B:76:0x01cb, B:79:0x01df, B:81:0x01e5, B:83:0x01ed, B:85:0x01f5, B:87:0x01fd, B:89:0x0205, B:91:0x020d, B:93:0x0213, B:95:0x021b, B:97:0x0223, B:99:0x0229, B:101:0x022f, B:103:0x0237, B:105:0x023f, B:108:0x0248, B:394:0x06dc, B:109:0x026c, B:111:0x0272, B:113:0x027b, B:115:0x028a, B:117:0x0294, B:119:0x02a8, B:121:0x02ae, B:261:0x050a, B:122:0x02b2, B:125:0x02bc, B:127:0x02c2, B:129:0x02cd, B:131:0x02d3, B:132:0x02da, B:135:0x02e4, B:260:0x0505, B:139:0x02ef, B:141:0x02f7, B:143:0x02fd, B:145:0x0305, B:147:0x030b, B:150:0x031e, B:152:0x0325, B:154:0x0334, B:173:0x0392, B:175:0x039c, B:177:0x03a2, B:179:0x03aa, B:181:0x03b0, B:184:0x03c5, B:186:0x03cc, B:188:0x03db, B:206:0x0459, B:208:0x0461, B:229:0x04a7, B:231:0x04af, B:258:0x04f8, B:190:0x03e8, B:191:0x03f7, B:194:0x03ff, B:197:0x040f, B:199:0x0416, B:201:0x0422, B:203:0x0435, B:204:0x0444, B:157:0x033c, B:158:0x0346, B:161:0x034e, B:164:0x0359, B:166:0x0360, B:168:0x036c, B:170:0x037a, B:171:0x0385, B:266:0x051e, B:269:0x053f, B:317:0x05d9, B:303:0x059d, B:305:0x05a5, B:306:0x05ab, B:309:0x05b5, B:314:0x05c5, B:369:0x0673, B:315:0x05ca, B:316:0x05d2, B:323:0x05ef, B:355:0x064b, B:357:0x0659, B:359:0x065e, B:346:0x0638, B:63:0x0181, B:65:0x018d, B:68:0x0198, B:70:0x019f, B:72:0x01ab, B:74:0x01b7, B:38:0x0109, B:40:0x0115, B:43:0x0120, B:45:0x0127, B:47:0x0133, B:53:0x0149, B:55:0x0150, B:59:0x016c, B:375:0x0691, B:378:0x06a0, B:380:0x06aa, B:382:0x06b5, B:384:0x06bb, B:387:0x06cd, B:391:0x06d5), top: B:434:0x0006, inners: #1, #6, #7, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04af A[Catch: IOException -> 0x06f5, XmlPullParserException -> 0x06ff, TRY_LEAVE, TryCatch #16 {IOException -> 0x06f5, XmlPullParserException -> 0x06ff, blocks: (B:3:0x0006, B:6:0x0062, B:8:0x006d, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:21:0x009c, B:25:0x00ae, B:27:0x00cd, B:29:0x00d7, B:30:0x00db, B:32:0x00e7, B:34:0x00f2, B:60:0x0176, B:76:0x01cb, B:79:0x01df, B:81:0x01e5, B:83:0x01ed, B:85:0x01f5, B:87:0x01fd, B:89:0x0205, B:91:0x020d, B:93:0x0213, B:95:0x021b, B:97:0x0223, B:99:0x0229, B:101:0x022f, B:103:0x0237, B:105:0x023f, B:108:0x0248, B:394:0x06dc, B:109:0x026c, B:111:0x0272, B:113:0x027b, B:115:0x028a, B:117:0x0294, B:119:0x02a8, B:121:0x02ae, B:261:0x050a, B:122:0x02b2, B:125:0x02bc, B:127:0x02c2, B:129:0x02cd, B:131:0x02d3, B:132:0x02da, B:135:0x02e4, B:260:0x0505, B:139:0x02ef, B:141:0x02f7, B:143:0x02fd, B:145:0x0305, B:147:0x030b, B:150:0x031e, B:152:0x0325, B:154:0x0334, B:173:0x0392, B:175:0x039c, B:177:0x03a2, B:179:0x03aa, B:181:0x03b0, B:184:0x03c5, B:186:0x03cc, B:188:0x03db, B:206:0x0459, B:208:0x0461, B:229:0x04a7, B:231:0x04af, B:258:0x04f8, B:190:0x03e8, B:191:0x03f7, B:194:0x03ff, B:197:0x040f, B:199:0x0416, B:201:0x0422, B:203:0x0435, B:204:0x0444, B:157:0x033c, B:158:0x0346, B:161:0x034e, B:164:0x0359, B:166:0x0360, B:168:0x036c, B:170:0x037a, B:171:0x0385, B:266:0x051e, B:269:0x053f, B:317:0x05d9, B:303:0x059d, B:305:0x05a5, B:306:0x05ab, B:309:0x05b5, B:314:0x05c5, B:369:0x0673, B:315:0x05ca, B:316:0x05d2, B:323:0x05ef, B:355:0x064b, B:357:0x0659, B:359:0x065e, B:346:0x0638, B:63:0x0181, B:65:0x018d, B:68:0x0198, B:70:0x019f, B:72:0x01ab, B:74:0x01b7, B:38:0x0109, B:40:0x0115, B:43:0x0120, B:45:0x0127, B:47:0x0133, B:53:0x0149, B:55:0x0150, B:59:0x016c, B:375:0x0691, B:378:0x06a0, B:380:0x06aa, B:382:0x06b5, B:384:0x06bb, B:387:0x06cd, B:391:0x06d5), top: B:434:0x0006, inners: #1, #6, #7, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0505 A[Catch: IOException -> 0x06f5, XmlPullParserException -> 0x06ff, TryCatch #16 {IOException -> 0x06f5, XmlPullParserException -> 0x06ff, blocks: (B:3:0x0006, B:6:0x0062, B:8:0x006d, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:21:0x009c, B:25:0x00ae, B:27:0x00cd, B:29:0x00d7, B:30:0x00db, B:32:0x00e7, B:34:0x00f2, B:60:0x0176, B:76:0x01cb, B:79:0x01df, B:81:0x01e5, B:83:0x01ed, B:85:0x01f5, B:87:0x01fd, B:89:0x0205, B:91:0x020d, B:93:0x0213, B:95:0x021b, B:97:0x0223, B:99:0x0229, B:101:0x022f, B:103:0x0237, B:105:0x023f, B:108:0x0248, B:394:0x06dc, B:109:0x026c, B:111:0x0272, B:113:0x027b, B:115:0x028a, B:117:0x0294, B:119:0x02a8, B:121:0x02ae, B:261:0x050a, B:122:0x02b2, B:125:0x02bc, B:127:0x02c2, B:129:0x02cd, B:131:0x02d3, B:132:0x02da, B:135:0x02e4, B:260:0x0505, B:139:0x02ef, B:141:0x02f7, B:143:0x02fd, B:145:0x0305, B:147:0x030b, B:150:0x031e, B:152:0x0325, B:154:0x0334, B:173:0x0392, B:175:0x039c, B:177:0x03a2, B:179:0x03aa, B:181:0x03b0, B:184:0x03c5, B:186:0x03cc, B:188:0x03db, B:206:0x0459, B:208:0x0461, B:229:0x04a7, B:231:0x04af, B:258:0x04f8, B:190:0x03e8, B:191:0x03f7, B:194:0x03ff, B:197:0x040f, B:199:0x0416, B:201:0x0422, B:203:0x0435, B:204:0x0444, B:157:0x033c, B:158:0x0346, B:161:0x034e, B:164:0x0359, B:166:0x0360, B:168:0x036c, B:170:0x037a, B:171:0x0385, B:266:0x051e, B:269:0x053f, B:317:0x05d9, B:303:0x059d, B:305:0x05a5, B:306:0x05ab, B:309:0x05b5, B:314:0x05c5, B:369:0x0673, B:315:0x05ca, B:316:0x05d2, B:323:0x05ef, B:355:0x064b, B:357:0x0659, B:359:0x065e, B:346:0x0638, B:63:0x0181, B:65:0x018d, B:68:0x0198, B:70:0x019f, B:72:0x01ab, B:74:0x01b7, B:38:0x0109, B:40:0x0115, B:43:0x0120, B:45:0x0127, B:47:0x0133, B:53:0x0149, B:55:0x0150, B:59:0x016c, B:375:0x0691, B:378:0x06a0, B:380:0x06aa, B:382:0x06b5, B:384:0x06bb, B:387:0x06cd, B:391:0x06d5), top: B:434:0x0006, inners: #1, #6, #7, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0516 A[LOOP:1: B:111:0x0272->B:264:0x0516, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x065e A[Catch: zzajw -> 0x0669, IOException -> 0x06f5, XmlPullParserException -> 0x06ff, TRY_LEAVE, TryCatch #10 {zzajw -> 0x0669, blocks: (B:357:0x0659, B:359:0x065e), top: B:424:0x0659 }] */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0510 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0181 A[Catch: IOException -> 0x06f5, XmlPullParserException -> 0x06ff, TryCatch #16 {IOException -> 0x06f5, XmlPullParserException -> 0x06ff, blocks: (B:3:0x0006, B:6:0x0062, B:8:0x006d, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:21:0x009c, B:25:0x00ae, B:27:0x00cd, B:29:0x00d7, B:30:0x00db, B:32:0x00e7, B:34:0x00f2, B:60:0x0176, B:76:0x01cb, B:79:0x01df, B:81:0x01e5, B:83:0x01ed, B:85:0x01f5, B:87:0x01fd, B:89:0x0205, B:91:0x020d, B:93:0x0213, B:95:0x021b, B:97:0x0223, B:99:0x0229, B:101:0x022f, B:103:0x0237, B:105:0x023f, B:108:0x0248, B:394:0x06dc, B:109:0x026c, B:111:0x0272, B:113:0x027b, B:115:0x028a, B:117:0x0294, B:119:0x02a8, B:121:0x02ae, B:261:0x050a, B:122:0x02b2, B:125:0x02bc, B:127:0x02c2, B:129:0x02cd, B:131:0x02d3, B:132:0x02da, B:135:0x02e4, B:260:0x0505, B:139:0x02ef, B:141:0x02f7, B:143:0x02fd, B:145:0x0305, B:147:0x030b, B:150:0x031e, B:152:0x0325, B:154:0x0334, B:173:0x0392, B:175:0x039c, B:177:0x03a2, B:179:0x03aa, B:181:0x03b0, B:184:0x03c5, B:186:0x03cc, B:188:0x03db, B:206:0x0459, B:208:0x0461, B:229:0x04a7, B:231:0x04af, B:258:0x04f8, B:190:0x03e8, B:191:0x03f7, B:194:0x03ff, B:197:0x040f, B:199:0x0416, B:201:0x0422, B:203:0x0435, B:204:0x0444, B:157:0x033c, B:158:0x0346, B:161:0x034e, B:164:0x0359, B:166:0x0360, B:168:0x036c, B:170:0x037a, B:171:0x0385, B:266:0x051e, B:269:0x053f, B:317:0x05d9, B:303:0x059d, B:305:0x05a5, B:306:0x05ab, B:309:0x05b5, B:314:0x05c5, B:369:0x0673, B:315:0x05ca, B:316:0x05d2, B:323:0x05ef, B:355:0x064b, B:357:0x0659, B:359:0x065e, B:346:0x0638, B:63:0x0181, B:65:0x018d, B:68:0x0198, B:70:0x019f, B:72:0x01ab, B:74:0x01b7, B:38:0x0109, B:40:0x0115, B:43:0x0120, B:45:0x0127, B:47:0x0133, B:53:0x0149, B:55:0x0150, B:59:0x016c, B:375:0x0691, B:378:0x06a0, B:380:0x06aa, B:382:0x06b5, B:384:0x06bb, B:387:0x06cd, B:391:0x06d5), top: B:434:0x0006, inners: #1, #6, #7, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01df A[Catch: IOException -> 0x06f5, XmlPullParserException -> 0x06ff, TRY_ENTER, TryCatch #16 {IOException -> 0x06f5, XmlPullParserException -> 0x06ff, blocks: (B:3:0x0006, B:6:0x0062, B:8:0x006d, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:21:0x009c, B:25:0x00ae, B:27:0x00cd, B:29:0x00d7, B:30:0x00db, B:32:0x00e7, B:34:0x00f2, B:60:0x0176, B:76:0x01cb, B:79:0x01df, B:81:0x01e5, B:83:0x01ed, B:85:0x01f5, B:87:0x01fd, B:89:0x0205, B:91:0x020d, B:93:0x0213, B:95:0x021b, B:97:0x0223, B:99:0x0229, B:101:0x022f, B:103:0x0237, B:105:0x023f, B:108:0x0248, B:394:0x06dc, B:109:0x026c, B:111:0x0272, B:113:0x027b, B:115:0x028a, B:117:0x0294, B:119:0x02a8, B:121:0x02ae, B:261:0x050a, B:122:0x02b2, B:125:0x02bc, B:127:0x02c2, B:129:0x02cd, B:131:0x02d3, B:132:0x02da, B:135:0x02e4, B:260:0x0505, B:139:0x02ef, B:141:0x02f7, B:143:0x02fd, B:145:0x0305, B:147:0x030b, B:150:0x031e, B:152:0x0325, B:154:0x0334, B:173:0x0392, B:175:0x039c, B:177:0x03a2, B:179:0x03aa, B:181:0x03b0, B:184:0x03c5, B:186:0x03cc, B:188:0x03db, B:206:0x0459, B:208:0x0461, B:229:0x04a7, B:231:0x04af, B:258:0x04f8, B:190:0x03e8, B:191:0x03f7, B:194:0x03ff, B:197:0x040f, B:199:0x0416, B:201:0x0422, B:203:0x0435, B:204:0x0444, B:157:0x033c, B:158:0x0346, B:161:0x034e, B:164:0x0359, B:166:0x0360, B:168:0x036c, B:170:0x037a, B:171:0x0385, B:266:0x051e, B:269:0x053f, B:317:0x05d9, B:303:0x059d, B:305:0x05a5, B:306:0x05ab, B:309:0x05b5, B:314:0x05c5, B:369:0x0673, B:315:0x05ca, B:316:0x05d2, B:323:0x05ef, B:355:0x064b, B:357:0x0659, B:359:0x065e, B:346:0x0638, B:63:0x0181, B:65:0x018d, B:68:0x0198, B:70:0x019f, B:72:0x01ab, B:74:0x01b7, B:38:0x0109, B:40:0x0115, B:43:0x0120, B:45:0x0127, B:47:0x0133, B:53:0x0149, B:55:0x0150, B:59:0x016c, B:375:0x0691, B:378:0x06a0, B:380:0x06aa, B:382:0x06b5, B:384:0x06bb, B:387:0x06cd, B:391:0x06d5), top: B:434:0x0006, inners: #1, #6, #7, #8, #9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.ads.zzajv zzb(byte[] r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 1828
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzala.zzb(byte[], int, int):com.google.android.gms.internal.ads.zzajv");
    }
}
