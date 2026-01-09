package com.bytedance.adsdk.Ry.tU.QlQ;

import com.bytedance.adsdk.Ry.tU.LbE.LbE;
import com.bytedance.adsdk.Ry.tU.LbE.zJ;
import com.bytedance.adsdk.Ry.tU.tU.Ry.AC;
import com.bytedance.adsdk.Ry.tU.tU.Ry.ACI;
import com.bytedance.adsdk.Ry.tU.tU.Ry.FtF;
import com.bytedance.adsdk.Ry.tU.tU.Ry.KN;
import com.bytedance.adsdk.Ry.tU.tU.Ry.QM;
import com.bytedance.adsdk.Ry.tU.tU.Ry.QlQ;
import com.bytedance.adsdk.Ry.tU.tU.Ry.fzd;
import com.bytedance.adsdk.Ry.tU.tU.Ry.jC;
import com.bytedance.adsdk.Ry.tU.tU.Ry.jOT;
import com.bytedance.adsdk.Ry.tU.tU.Ry.vv;
import com.bytedance.adsdk.Ry.tU.tU.Ry.yN;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes.dex */
public class tU {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.adsdk.Ry.tU.QlQ.tU$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[zJ.values().length];
            Ry = iArr;
            try {
                iArr[zJ.MINUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[zJ.PLUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Ry[zJ.DIVISION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                Ry[zJ.MULTI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                Ry[zJ.MOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                Ry[zJ.EQ.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                Ry[zJ.NOT_EQ.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                Ry[zJ.GT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                Ry[zJ.LT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                Ry[zJ.GT_EQ.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                Ry[zJ.LT_EQ.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                Ry[zJ.DOUBLE_AMP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                Ry[zJ.DOUBLE_BAR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public static com.bytedance.adsdk.Ry.tU.tU.Ry Ry(List<com.bytedance.adsdk.Ry.tU.tU.Ry> list, String str, int i10) {
        zJ(list, str, i10);
        Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> Ry = Ry(tU(list, str, i10));
        if (Ry.size() == 1) {
            return Ry.getFirst();
        }
        throw new IllegalStateException();
    }

    private static Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> tU(List<com.bytedance.adsdk.Ry.tU.tU.Ry> list, String str, int i10) {
        LinkedList<com.bytedance.adsdk.Ry.tU.tU.Ry> linkedList = new LinkedList(list);
        int i11 = 5;
        while (i11 > 0) {
            LinkedList linkedList2 = new LinkedList();
            for (com.bytedance.adsdk.Ry.tU.tU.Ry ry : linkedList) {
                if (!linkedList2.isEmpty() && zJ.Ry(((com.bytedance.adsdk.Ry.tU.tU.Ry) linkedList2.peekLast()).Ry()) && ((zJ) ((com.bytedance.adsdk.Ry.tU.tU.Ry) linkedList2.peekLast()).Ry()).tU() == i11) {
                    com.bytedance.adsdk.Ry.tU.tU.Ry ry2 = (com.bytedance.adsdk.Ry.tU.tU.Ry) linkedList2.pollLast();
                    com.bytedance.adsdk.Ry.tU.tU.Ry ry3 = (com.bytedance.adsdk.Ry.tU.tU.Ry) linkedList2.pollLast();
                    if (!zJ.Ry(ry3.Ry()) && !zJ.Ry(ry.Ry())) {
                        linkedList2.addLast(Ry(ry3, ry2, ry));
                    } else {
                        throw new IllegalArgumentException(str.substring(0, i10));
                    }
                } else {
                    linkedList2.addLast(ry);
                }
            }
            i11--;
            linkedList = linkedList2;
        }
        return linkedList;
    }

    private static void zJ(List<com.bytedance.adsdk.Ry.tU.tU.Ry> list, String str, int i10) {
        for (com.bytedance.adsdk.Ry.tU.tU.Ry ry : list) {
            if (LbE.Ry(ry.Ry())) {
                throw new IllegalArgumentException(str.substring(0, i10));
            }
        }
    }

    private static Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> Ry(Deque<com.bytedance.adsdk.Ry.tU.tU.Ry> deque) {
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.adsdk.Ry.tU.tU.Ry ry : deque) {
            if (!linkedList.isEmpty() && ((com.bytedance.adsdk.Ry.tU.tU.Ry) linkedList.peekLast()).Ry() == zJ.COLON) {
                linkedList.pollLast();
                com.bytedance.adsdk.Ry.tU.tU.Ry ry2 = (com.bytedance.adsdk.Ry.tU.tU.Ry) linkedList.pollLast();
                if (((com.bytedance.adsdk.Ry.tU.tU.Ry) linkedList.pollLast()).Ry() == zJ.QUESTION) {
                    vv vvVar = new vv();
                    vvVar.Ry((com.bytedance.adsdk.Ry.tU.tU.Ry) linkedList.pollLast());
                    vvVar.tU(ry2);
                    vvVar.zJ(ry);
                    linkedList.addLast(vvVar);
                } else {
                    throw new IllegalStateException();
                }
            } else {
                linkedList.addLast(ry);
            }
        }
        return linkedList;
    }

    private static com.bytedance.adsdk.Ry.tU.tU.Ry Ry(com.bytedance.adsdk.Ry.tU.tU.Ry ry, com.bytedance.adsdk.Ry.tU.tU.Ry ry2, com.bytedance.adsdk.Ry.tU.tU.Ry ry3) {
        FtF jot;
        switch (AnonymousClass1.Ry[((zJ) ry2.Ry()).ordinal()]) {
            case 1:
                jot = new jOT();
                break;
            case 2:
                jot = new ACI();
                break;
            case 3:
                jot = new com.bytedance.adsdk.Ry.tU.tU.Ry.Ry();
                break;
            case 4:
                jot = new yN();
                break;
            case 5:
                jot = new AC();
                break;
            case 6:
                jot = new com.bytedance.adsdk.Ry.tU.tU.Ry.LbE();
                break;
            case 7:
                jot = new fzd();
                break;
            case 8:
                jot = new KN();
                break;
            case 9:
                jot = new QM();
                break;
            case 10:
                jot = new QlQ();
                break;
            case 11:
                jot = new jC();
                break;
            case 12:
                jot = new com.bytedance.adsdk.Ry.tU.tU.Ry.tU();
                break;
            case 13:
                jot = new com.bytedance.adsdk.Ry.tU.tU.Ry.zJ();
                break;
            default:
                throw new UnsupportedOperationException(ry2.Ry().toString());
        }
        jot.Ry(ry);
        jot.tU(ry3);
        return jot;
    }

    public static boolean Ry(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) {
            return !(obj instanceof Number) || ((Number) obj).floatValue() >= 0.0f;
        }
        return false;
    }
}
