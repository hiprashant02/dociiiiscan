package com.lowagie.text.pdf;
/* compiled from: ArabicLigaturizer.java */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final char[][] f29336a = {new char[]{1569, 65152}, new char[]{1570, 65153, 65154}, new char[]{1571, 65155, 65156}, new char[]{1572, 65157, 65158}, new char[]{1573, 65159, 65160}, new char[]{1574, 65161, 65162, 65163, 65164}, new char[]{1575, 65165, 65166}, new char[]{1576, 65167, 65168, 65169, 65170}, new char[]{1577, 65171, 65172}, new char[]{1578, 65173, 65174, 65175, 65176}, new char[]{1579, 65177, 65178, 65179, 65180}, new char[]{1580, 65181, 65182, 65183, 65184}, new char[]{1581, 65185, 65186, 65187, 65188}, new char[]{1582, 65189, 65190, 65191, 65192}, new char[]{1583, 65193, 65194}, new char[]{1584, 65195, 65196}, new char[]{1585, 65197, 65198}, new char[]{1586, 65199, 65200}, new char[]{1587, 65201, 65202, 65203, 65204}, new char[]{1588, 65205, 65206, 65207, 65208}, new char[]{1589, 65209, 65210, 65211, 65212}, new char[]{1590, 65213, 65214, 65215, 65216}, new char[]{1591, 65217, 65218, 65219, 65220}, new char[]{1592, 65221, 65222, 65223, 65224}, new char[]{1593, 65225, 65226, 65227, 65228}, new char[]{1594, 65229, 65230, 65231, 65232}, new char[]{1600, 1600, 1600, 1600, 1600}, new char[]{1601, 65233, 65234, 65235, 65236}, new char[]{1602, 65237, 65238, 65239, 65240}, new char[]{1603, 65241, 65242, 65243, 65244}, new char[]{1604, 65245, 65246, 65247, 65248}, new char[]{1605, 65249, 65250, 65251, 65252}, new char[]{1606, 65253, 65254, 65255, 65256}, new char[]{1607, 65257, 65258, 65259, 65260}, new char[]{1608, 65261, 65262}, new char[]{1609, 65263, 65264, 64488, 64489}, new char[]{1610, 65265, 65266, 65267, 65268}, new char[]{1649, 64336, 64337}, new char[]{1657, 64358, 64359, 64360, 64361}, new char[]{1658, 64350, 64351, 64352, 64353}, new char[]{1659, 64338, 64339, 64340, 64341}, new char[]{1662, 64342, 64343, 64344, 64345}, new char[]{1663, 64354, 64355, 64356, 64357}, new char[]{1664, 64346, 64347, 64348, 64349}, new char[]{1667, 64374, 64375, 64376, 64377}, new char[]{1668, 64370, 64371, 64372, 64373}, new char[]{1670, 64378, 64379, 64380, 64381}, new char[]{1671, 64382, 64383, 64384, 64385}, new char[]{1672, 64392, 64393}, new char[]{1676, 64388, 64389}, new char[]{1677, 64386, 64387}, new char[]{1678, 64390, 64391}, new char[]{1681, 64396, 64397}, new char[]{1688, 64394, 64395}, new char[]{1700, 64362, 64363, 64364, 64365}, new char[]{1702, 64366, 64367, 64368, 64369}, new char[]{1705, 64398, 64399, 64400, 64401}, new char[]{1709, 64467, 64468, 64469, 64470}, new char[]{1711, 64402, 64403, 64404, 64405}, new char[]{1713, 64410, 64411, 64412, 64413}, new char[]{1715, 64406, 64407, 64408, 64409}, new char[]{1722, 64414, 64415}, new char[]{1723, 64416, 64417, 64418, 64419}, new char[]{1726, 64426, 64427, 64428, 64429}, new char[]{1728, 64420, 64421}, new char[]{1729, 64422, 64423, 64424, 64425}, new char[]{1733, 64480, 64481}, new char[]{1734, 64473, 64474}, new char[]{1735, 64471, 64472}, new char[]{1736, 64475, 64476}, new char[]{1737, 64482, 64483}, new char[]{1739, 64478, 64479}, new char[]{1740, 64508, 64509, 64510, 64511}, new char[]{1744, 64484, 64485, 64486, 64487}, new char[]{1746, 64430, 64431}, new char[]{1747, 64432, 64433}};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ArabicLigaturizer.java */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        char f29337a;

        /* renamed from: b  reason: collision with root package name */
        char f29338b;

        /* renamed from: c  reason: collision with root package name */
        char f29339c;

        /* renamed from: d  reason: collision with root package name */
        int f29340d;

        /* renamed from: e  reason: collision with root package name */
        int f29341e = 1;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(char[] cArr, int i10, int i11, char[] cArr2, int i12, int i13, int i14) {
        char[] cArr3 = new char[i11];
        int i15 = (i11 + i10) - i10;
        if (i15 >= 0) {
            System.arraycopy(cArr, i10, cArr3, i10 - i10, i15);
        }
        StringBuffer stringBuffer = new StringBuffer(i11);
        i(cArr3, stringBuffer, i14);
        if ((i14 & 12) != 0) {
            e(stringBuffer, i14);
        }
        System.arraycopy(stringBuffer.toString().toCharArray(), 0, cArr2, i12, stringBuffer.length());
        return stringBuffer.length();
    }

    static char b(char c10, int i10) {
        if (c10 >= 1569 && c10 <= 1747) {
            int length = f29336a.length - 1;
            int i11 = 0;
            while (i11 <= length) {
                int i12 = (i11 + length) / 2;
                char[] cArr = f29336a[i12];
                char c11 = cArr[0];
                if (c10 == c11) {
                    return cArr[i10 + 1];
                }
                if (c10 < c11) {
                    length = i12 - 1;
                } else {
                    i11 = i12 + 1;
                }
            }
            return c10;
        } else if (c10 >= 65269 && c10 <= 65275) {
            return (char) (c10 + i10);
        } else {
            return c10;
        }
    }

    static boolean c(a aVar) {
        if (aVar.f29341e > 2) {
            return true;
        }
        return false;
    }

    static void d(StringBuffer stringBuffer, a aVar, int i10) {
        char c10 = aVar.f29337a;
        if (c10 == 0) {
            return;
        }
        stringBuffer.append(c10);
        int i11 = aVar.f29340d - 1;
        aVar.f29340d = i11;
        char c11 = aVar.f29338b;
        if (c11 != 0) {
            if ((i10 & 1) == 0) {
                stringBuffer.append(c11);
                aVar.f29340d--;
            } else {
                aVar.f29340d = i11 - 1;
            }
        }
        char c12 = aVar.f29339c;
        if (c12 != 0) {
            if ((i10 & 1) == 0) {
                stringBuffer.append(c12);
                aVar.f29340d--;
                return;
            }
            aVar.f29340d--;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
        if (r10.charAt(r2) == 1617) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
        if (r10.charAt(r2) == 1617) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
        if (r10.charAt(r2) == 1617) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void e(java.lang.StringBuffer r10, int r11) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.b.e(java.lang.StringBuffer, int):void");
    }

    static boolean f(char c10) {
        if ((c10 >= 1611 && c10 <= 1621) || c10 == 1648) {
            return true;
        }
        return false;
    }

    static int g(char c10, a aVar) {
        int i10;
        if (aVar.f29337a == 0) {
            return 0;
        }
        int i11 = 2;
        if (f(c10)) {
            if (aVar.f29339c != 0 && c10 != 1617) {
                i10 = 2;
            } else {
                i10 = 1;
            }
            switch (c10) {
                case 1617:
                    if (aVar.f29338b != 0) {
                        return 0;
                    }
                    aVar.f29338b = (char) 1617;
                    i11 = i10;
                    break;
                case 1618:
                default:
                    aVar.f29339c = c10;
                    i11 = i10;
                    break;
                case 1619:
                    if (aVar.f29337a == 1575) {
                        aVar.f29337a = (char) 1570;
                        break;
                    }
                    i11 = i10;
                    break;
                case 1620:
                    char c11 = aVar.f29337a;
                    if (c11 != 1575) {
                        if (c11 != 1740) {
                            if (c11 != 65275) {
                                switch (c11) {
                                    case 1608:
                                        aVar.f29337a = (char) 1572;
                                        break;
                                    case 1609:
                                    case 1610:
                                        break;
                                    default:
                                        aVar.f29338b = (char) 1620;
                                        i11 = i10;
                                        break;
                                }
                            } else {
                                aVar.f29337a = (char) 65271;
                                break;
                            }
                        }
                        aVar.f29337a = (char) 1574;
                        break;
                    } else {
                        aVar.f29337a = (char) 1571;
                        break;
                    }
                case 1621:
                    char c12 = aVar.f29337a;
                    if (c12 != 1575) {
                        if (c12 != 65275) {
                            aVar.f29338b = (char) 1621;
                            i11 = i10;
                            break;
                        } else {
                            aVar.f29337a = (char) 65273;
                            break;
                        }
                    } else {
                        aVar.f29337a = (char) 1573;
                        break;
                    }
            }
            if (i11 == 1) {
                aVar.f29340d++;
            }
            return i11;
        } else if (aVar.f29339c != 0) {
            return 0;
        } else {
            char c13 = aVar.f29337a;
            if (c13 != 0) {
                if (c13 != 1604) {
                    return 0;
                }
                if (c10 != 1570) {
                    if (c10 != 1571) {
                        if (c10 != 1573) {
                            if (c10 != 1575) {
                                return 0;
                            }
                            aVar.f29337a = (char) 65275;
                            aVar.f29341e = 2;
                        } else {
                            aVar.f29337a = (char) 65273;
                            aVar.f29341e = 2;
                        }
                    } else {
                        aVar.f29337a = (char) 65271;
                        aVar.f29341e = 2;
                    }
                } else {
                    aVar.f29337a = (char) 65269;
                    aVar.f29341e = 2;
                }
                return 3;
            }
            aVar.f29337a = c10;
            aVar.f29341e = k(c10);
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void h(char[] cArr, int i10, int i11, int i12) {
        char c10;
        int i13 = i10 + i11;
        int i14 = i12 & 224;
        if (i14 != 0) {
            int i15 = i12 & 256;
            if (i15 != 0) {
                if (i15 != 256) {
                    c10 = '0';
                } else {
                    c10 = 1776;
                }
            } else {
                c10 = 1632;
            }
            if (i14 != 32) {
                if (i14 != 64) {
                    if (i14 != 96) {
                        if (i14 == 128) {
                            j(cArr, 0, i11, c10, true);
                            return;
                        }
                        return;
                    }
                    j(cArr, 0, i11, c10, false);
                    return;
                }
                char c11 = (char) (c10 + '\t');
                int i16 = '0' - c10;
                while (i10 < i13) {
                    char c12 = cArr[i10];
                    if (c12 <= c11 && c12 >= c10) {
                        cArr[i10] = (char) (c12 + i16);
                    }
                    i10++;
                }
                return;
            }
            int i17 = c10 - '0';
            while (i10 < i13) {
                char c13 = cArr[i10];
                if (c13 <= '9' && c13 >= '0') {
                    cArr[i10] = (char) (c13 + i17);
                }
                i10++;
            }
        }
    }

    static void i(char[] cArr, StringBuffer stringBuffer, int i10) {
        int i11;
        a aVar = new a();
        a aVar2 = new a();
        int i12 = 0;
        while (i12 < cArr.length) {
            int i13 = i12 + 1;
            char c10 = cArr[i12];
            if (g(c10, aVar2) == 0) {
                int k10 = k(c10);
                if (k10 == 1) {
                    i11 = 0;
                } else {
                    i11 = 2;
                }
                if (c(aVar)) {
                    i11++;
                }
                aVar2.f29337a = b(aVar2.f29337a, i11 % aVar2.f29341e);
                d(stringBuffer, aVar, i10);
                a aVar3 = new a();
                aVar3.f29337a = c10;
                aVar3.f29341e = k10;
                aVar3.f29340d++;
                i12 = i13;
                a aVar4 = aVar2;
                aVar2 = aVar3;
                aVar = aVar4;
            } else {
                i12 = i13;
            }
        }
        aVar2.f29337a = b(aVar2.f29337a, (c(aVar) ? 1 : 0) % aVar2.f29341e);
        d(stringBuffer, aVar, i10);
        d(stringBuffer, aVar2, i10);
    }

    static void j(char[] cArr, int i10, int i11, char c10, boolean z10) {
        char c11 = (char) (c10 - '0');
        int i12 = i11 + i10;
        while (i10 < i12) {
            char c12 = cArr[i10];
            byte directionality = Character.getDirectionality(c12);
            if (directionality != 0 && directionality != 1) {
                if (directionality != 2) {
                    if (directionality == 3 && z10 && c12 <= '9') {
                        cArr[i10] = (char) (c12 + c11);
                    }
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            i10++;
        }
    }

    static int k(char c10) {
        if (c10 >= 1569 && c10 <= 1747 && !f(c10)) {
            int length = f29336a.length - 1;
            int i10 = 0;
            while (i10 <= length) {
                int i11 = (i10 + length) / 2;
                char[] cArr = f29336a[i11];
                char c11 = cArr[0];
                if (c10 == c11) {
                    return cArr.length - 1;
                }
                if (c10 < c11) {
                    length = i11 - 1;
                } else {
                    i10 = i11 + 1;
                }
            }
        } else if (c10 == 8205) {
            return 4;
        }
        return 1;
    }
}
