package sm;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import com.nimbusds.jose.shaded.json.parser.JSONParserBase;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.reflect.Array;
import oo.g;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.c;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes5.dex */
public class a implements org.bouncycastle.crypto.a {

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f52655e = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, Byte.MIN_VALUE, -30, -21, 39, -78, 117, 9, -125, 44, JSONParserBase.EOI, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, Byte.MAX_VALUE, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22};

    /* renamed from: f  reason: collision with root package name */
    private static final byte[] f52656f = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, JSONParserBase.EOI, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, Byte.MIN_VALUE, -20, 95, 96, 81, Byte.MAX_VALUE, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, 12, 125};

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f52657g = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, Sdk$SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, Sdk$SDKError.Reason.PLACEMENT_SLEEP_VALUE, 179, 125, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 239, 197, 145};

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f52658h = {-1520213050, -2072216328, -1720223762, -1921287178, 234025727, -1117033514, -1318096930, 1422247313, 1345335392, 50397442, -1452841010, 2099981142, 436141799, 1658312629, -424957107, -1703512340, 1170918031, -1652391393, 1086966153, -2021818886, 368769775, -346465870, -918075506, 200339707, -324162239, 1742001331, -39673249, -357585083, -1080255453, -140204973, -1770884380, 1539358875, -1028147339, 486407649, -1366060227, 1780885068, 1513502316, 1094664062, 49805301, 1338821763, 1546925160, -190470831, 887481809, 150073849, -1821281822, 1943591083, 1395732834, 1058346282, 201589768, 1388824469, 1696801606, 1589887901, 672667696, -1583966665, 251987210, -1248159185, 151455502, 907153956, -1686077413, 1038279391, 652995533, 1764173646, -843926913, -1619692054, 453576978, -1635548387, 1949051992, 773462580, 756751158, -1301385508, -296068428, -73359269, -162377052, 1295727478, 1641469623, -827083907, 2066295122, 1055122397, 1898917726, -1752923117, -179088474, 1758581177, 0, 753790401, 1612718144, 536673507, -927878791, -312779850, -1100322092, 1187761037, -641810841, 1262041458, -565556588, -733197160, -396863312, 1255133061, 1808847035, 720367557, -441800113, 385612781, -985447546, -682799718, 1429418854, -1803188975, -817543798, 284817897, 100794884, -2122350594, -263171936, 1144798328, -1163944155, -475486133, -212774494, -22830243, -1069531008, -1970303227, -1382903233, -1130521311, 1211644016, 83228145, -541279133, -1044990345, 1977277103, 1663115586, 806359072, 452984805, 250868733, 1842533055, 1288555905, 336333848, 890442534, 804056259, -513843266, -1567123659, -867941240, 957814574, 1472513171, -223893675, -2105639172, 1195195770, -1402706744, -413311558, 723065138, -1787595802, -1604296512, -1736343271, -783331426, 2145180835, 1713513028, 2116692564, -1416589253, -2088204277, -901364084, 703524551, -742868885, 1007948840, 2044649127, -497131844, 487262998, 1994120109, 1004593371, 1446130276, 1312438900, 503974420, -615954030, 168166924, 1814307912, -463709000, 1573044895, 1859376061, -273896381, -1503501628, -1466855111, -1533700815, 937747667, -1954973198, 854058965, 1137232011, 1496790894, -1217565222, -1936880383, 1691735473, -766620004, -525751991, -1267962664, -95005012, 133494003, 636152527, -1352309302, -1904575756, -374428089, 403179536, -709182865, -2005370640, 1864705354, 1915629148, 605822008, -240736681, -944458637, 1371981463, 602466507, 2094914977, -1670089496, 555687742, -582268010, -591544991, -2037675251, -2054518257, -1871679264, 1111375484, -994724495, -1436129588, -666351472, 84083462, 32962295, 302911004, -1553899070, 1597322602, -111716434, -793134743, -1853454825, 1489093017, 656219450, -1180787161, 954327513, 335083755, -1281845205, 856756514, -1150719534, 1893325225, -1987146233, -1483434957, -1231316179, 572399164, -1836611819, 552200649, 1238290055, -11184726, 2015897680, 2061492133, -1886614525, -123625127, -2138470135, 386731290, -624967835, 837215959, -968736124, -1201116976, -1019133566, -1332111063, 1999449434, 286199582, -877612933, -61582168, -692339859, 974525996};

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f52659i = {1353184337, 1399144830, -1012656358, -1772214470, -882136261, -247096033, -1420232020, -1828461749, 1442459680, -160598355, -1854485368, 625738485, -52959921, -674551099, -2143013594, -1885117771, 1230680542, 1729870373, -1743852987, -507445667, 41234371, 317738113, -1550367091, -956705941, -413167869, -1784901099, -344298049, -631680363, 763608788, -752782248, 694804553, 1154009486, 1787413109, 2021232372, 1799248025, -579749593, -1236278850, 397248752, 1722556617, -1271214467, 407560035, -2110711067, 1613975959, 1165972322, -529046351, -2068943941, 480281086, -1809118983, 1483229296, 436028815, -2022908268, -1208452270, 601060267, -503166094, 1468997603, 715871590, 120122290, 63092015, -1703164538, -1526188077, -226023376, -1297760477, -1167457534, 1552029421, 723308426, -1833666137, -252573709, -1578997426, -839591323, -708967162, 526529745, -1963022652, -1655493068, -1604979806, 853641733, 1978398372, 971801355, -1427152832, 111112542, 1360031421, -108388034, 1023860118, -1375387939, 1186850381, -1249028975, 90031217, 1876166148, -15380384, 620468249, -1746289194, -868007799, 2006899047, -1119688528, -2004121337, 945494503, -605108103, 1191869601, -384875908, -920746760, 0, -2088337399, 1223502642, -1401941730, 1316117100, -67170563, 1446544655, 517320253, 658058550, 1691946762, 564550760, -783000677, 976107044, -1318647284, 266819475, -761860428, -1634624741, 1338359936, -1574904735, 1766553434, 370807324, 179999714, -450191168, 1138762300, 488053522, 185403662, -1379431438, -1180125651, -928440812, -2061897385, 1275557295, -1143105042, -44007517, -1624899081, -1124765092, -985962940, 880737115, 1982415755, -590994485, 1761406390, 1676797112, -891538985, 277177154, 1076008723, 538035844, 2099530373, -130171950, 288553390, 1839278535, 1261411869, -214912292, -330136051, -790380169, 1813426987, -1715900247, -95906799, 577038663, -997393240, 440397984, -668172970, -275762398, -951170681, -1043253031, -22885748, 906744984, -813566554, 685669029, 646887386, -1530942145, -459458004, 227702864, -1681105046, 1648787028, -1038905866, -390539120, 1593260334, -173030526, -1098883681, 2090061929, -1456614033, -1290656305, 999926984, -1484974064, 1852021992, 2075868123, 158869197, -199730834, 28809964, -1466282109, 1701746150, 2129067946, 147831841, -420997649, -644094022, -835293366, -737566742, -696471511, -1347247055, 824393514, 815048134, -1067015627, 935087732, -1496677636, -1328508704, 366520115, 1251476721, -136647615, 240176511, 804688151, -1915335306, 1303441219, 1414376140, -553347356, -474623586, 461924940, -1205916479, 2136040774, 82468509, 1563790337, 1937016826, 776014843, 1511876531, 1389550482, 861278441, 323475053, -1939744870, 2047648055, -1911228327, -1992551445, -299390514, 902390199, -303751967, 1018251130, 1507840668, 1064563285, 2043548696, -1086863501, -355600557, 1537932639, 342834655, -2032450440, -2114736182, 1053059257, 741614648, 1598071746, 1925389590, 203809468, -1958134744, 1100287487, 1895934009, -558691320, -1662733096, -1866377628, 1636092795, 1890988757, 1952214088, 1113045200};

    /* renamed from: a  reason: collision with root package name */
    private int f52660a;

    /* renamed from: b  reason: collision with root package name */
    private int[][] f52661b = null;

    /* renamed from: c  reason: collision with root package name */
    private boolean f52662c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f52663d;

    private static int e(int i10) {
        return (((i10 & (-2139062144)) >>> 7) * 27) ^ ((2139062143 & i10) << 1);
    }

    private static int f(int i10) {
        int i11 = i10 & (-1061109568);
        int i12 = i11 ^ (i11 >>> 1);
        return (i12 >>> 5) ^ (((1061109567 & i10) << 2) ^ (i12 >>> 2));
    }

    private void g(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        int g10 = g.g(bArr, i10 + 0);
        int g11 = g.g(bArr, i10 + 4);
        int g12 = g.g(bArr, i10 + 8);
        int g13 = g.g(bArr, i10 + 12);
        int i12 = this.f52660a;
        int[] iArr2 = iArr[i12];
        char c10 = 0;
        int i13 = g10 ^ iArr2[0];
        int i14 = g11 ^ iArr2[1];
        int i15 = g12 ^ iArr2[2];
        int i16 = i12 - 1;
        int i17 = g13 ^ iArr2[3];
        for (int i18 = 1; i16 > i18; i18 = 1) {
            int[] iArr3 = f52659i;
            int k10 = (((k(iArr3[(i17 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24) ^ iArr3[i13 & LoaderCallbackInterface.INIT_FAILED]) ^ k(iArr3[(i15 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(i14 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i16][c10];
            int k11 = (((k(iArr3[(i13 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24) ^ iArr3[i14 & LoaderCallbackInterface.INIT_FAILED]) ^ k(iArr3[(i17 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(i15 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i16][i18];
            int k12 = (((k(iArr3[(i14 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24) ^ iArr3[i15 & LoaderCallbackInterface.INIT_FAILED]) ^ k(iArr3[(i13 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(i17 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i16][2];
            int k13 = ((iArr3[i17 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr3[(i15 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr3[(i14 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(i13 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8);
            int i19 = i16 - 1;
            int i20 = k13 ^ iArr[i16][3];
            int k14 = (((iArr3[k10 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr3[(i20 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr3[(k12 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(k11 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i19][0];
            int k15 = (((iArr3[k11 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr3[(k10 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr3[(i20 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(k12 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i19][1];
            int i21 = i19 - 1;
            i17 = (((iArr3[i20 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr3[(k12 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr3[(k11 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(k10 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i19][3];
            i13 = k14;
            i14 = k15;
            i15 = (((iArr3[k12 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr3[(k11 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr3[(k10 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(i20 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i19][2];
            i16 = i21;
            c10 = 0;
        }
        int[] iArr4 = f52659i;
        int k16 = (((iArr4[i13 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr4[(i17 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr4[(i15 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr4[(i14 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i16][0];
        int k17 = (((iArr4[i14 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr4[(i13 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr4[(i17 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr4[(i15 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i16][1];
        int k18 = (((iArr4[i15 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr4[(i14 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr4[(i13 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr4[(i17 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i16][2];
        int k19 = (((iArr4[i17 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr4[(i15 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr4[(i14 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr4[(i13 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i16][3];
        byte[] bArr3 = f52656f;
        int i22 = bArr3[k16 & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte[] bArr4 = this.f52663d;
        int[] iArr5 = iArr[0];
        int i23 = (((i22 ^ ((bArr4[(k19 >> 8) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) ^ ((bArr4[(k18 >> 16) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) ^ (bArr3[(k17 >> 24) & LoaderCallbackInterface.INIT_FAILED] << 24)) ^ iArr5[0];
        int i24 = ((((bArr4[k17 & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) ^ ((bArr4[(k16 >> 8) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) ^ ((bArr3[(k19 >> 16) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) ^ (bArr4[(k18 >> 24) & LoaderCallbackInterface.INIT_FAILED] << 24)) ^ iArr5[1];
        int i25 = bArr4[k18 & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i26 = ((((bArr3[k19 & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) ^ ((bArr4[(k18 >> 8) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) ^ ((bArr4[(k17 >> 16) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) ^ (bArr4[(k16 >> 24) & LoaderCallbackInterface.INIT_FAILED] << 24)) ^ iArr5[3];
        g.f(i23, bArr2, i11 + 0);
        g.f(i24, bArr2, i11 + 4);
        g.f((((((bArr3[(k17 >> 8) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) ^ i25) ^ ((bArr3[(k16 >> 16) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) ^ (bArr4[(k19 >> 24) & LoaderCallbackInterface.INIT_FAILED] << 24)) ^ iArr5[2], bArr2, i11 + 8);
        g.f(i26, bArr2, i11 + 12);
    }

    private void h(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        int g10 = g.g(bArr, i10 + 0);
        int g11 = g.g(bArr, i10 + 4);
        int g12 = g.g(bArr, i10 + 8);
        int g13 = g.g(bArr, i10 + 12);
        char c10 = 0;
        int[] iArr2 = iArr[0];
        int i12 = g10 ^ iArr2[0];
        int i13 = 1;
        int i14 = g11 ^ iArr2[1];
        int i15 = g12 ^ iArr2[2];
        int i16 = g13 ^ iArr2[3];
        int i17 = 1;
        while (i17 < this.f52660a - i13) {
            int[] iArr3 = f52658h;
            int k10 = (((k(iArr3[(i14 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24) ^ iArr3[i12 & LoaderCallbackInterface.INIT_FAILED]) ^ k(iArr3[(i15 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(i16 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i17][c10];
            int k11 = (((k(iArr3[(i15 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24) ^ iArr3[i14 & LoaderCallbackInterface.INIT_FAILED]) ^ k(iArr3[(i16 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(i12 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i17][i13];
            int k12 = (((k(iArr3[(i16 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24) ^ iArr3[i15 & LoaderCallbackInterface.INIT_FAILED]) ^ k(iArr3[(i12 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(i14 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i17][2];
            int k13 = ((iArr3[i16 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr3[(i12 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr3[(i14 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(i15 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8);
            int i18 = i17 + 1;
            int i19 = k13 ^ iArr[i17][3];
            int k14 = (((iArr3[k10 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr3[(k11 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr3[(k12 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(i19 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i18][0];
            int k15 = (((iArr3[k11 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr3[(k12 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr3[(i19 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(k10 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i18][1];
            int k16 = ((iArr3[i19 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr3[(k10 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr3[(k11 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(k12 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8);
            int i20 = i18 + 1;
            i16 = k16 ^ iArr[i18][3];
            i12 = k14;
            i14 = k15;
            i15 = (((iArr3[k12 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr3[(i19 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr3[(k10 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr3[(k11 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i18][2];
            i13 = 1;
            i17 = i20;
            c10 = 0;
        }
        int[] iArr4 = f52658h;
        int k17 = (((iArr4[i12 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr4[(i14 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr4[(i15 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr4[(i16 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i17][0];
        int k18 = (((iArr4[i14 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr4[(i15 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr4[(i16 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr4[(i12 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i17][1];
        int k19 = (((iArr4[i15 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr4[(i16 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr4[(i12 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr4[(i14 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i17][2];
        int k20 = (((iArr4[i16 & LoaderCallbackInterface.INIT_FAILED] ^ k(iArr4[(i12 >> 8) & LoaderCallbackInterface.INIT_FAILED], 24)) ^ k(iArr4[(i14 >> 16) & LoaderCallbackInterface.INIT_FAILED], 16)) ^ k(iArr4[(i15 >> 24) & LoaderCallbackInterface.INIT_FAILED], 8)) ^ iArr[i17][3];
        byte[] bArr3 = f52655e;
        int i21 = (bArr3[k17 & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) ^ ((bArr3[(k18 >> 8) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        byte[] bArr4 = this.f52663d;
        int[] iArr5 = iArr[i17 + 1];
        int i22 = ((i21 ^ ((bArr4[(k19 >> 16) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) ^ (bArr4[(k20 >> 24) & LoaderCallbackInterface.INIT_FAILED] << 24)) ^ iArr5[0];
        int i23 = ((((bArr4[k18 & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) ^ ((bArr3[(k19 >> 8) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) ^ ((bArr3[(k20 >> 16) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) ^ (bArr4[(k17 >> 24) & LoaderCallbackInterface.INIT_FAILED] << 24)) ^ iArr5[1];
        int i24 = bArr4[k19 & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i25 = ((((bArr4[k20 & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) ^ ((bArr4[(k17 >> 8) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) ^ ((bArr4[(k18 >> 16) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) ^ (bArr3[(k19 >> 24) & LoaderCallbackInterface.INIT_FAILED] << 24)) ^ iArr5[3];
        g.f(i22, bArr2, i11 + 0);
        g.f(i23, bArr2, i11 + 4);
        g.f((((((bArr3[(k20 >> 8) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) ^ i24) ^ ((bArr3[(k17 >> 16) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) ^ (bArr3[(k18 >> 24) & LoaderCallbackInterface.INIT_FAILED] << 24)) ^ iArr5[2], bArr2, i11 + 8);
        g.f(i25, bArr2, i11 + 12);
    }

    private int[][] i(byte[] bArr, boolean z10) {
        int length = bArr.length;
        if (length >= 16 && length <= 32 && (length & 7) == 0) {
            int i10 = length >>> 2;
            int i11 = i10 + 6;
            this.f52660a = i11;
            int[][] iArr = (int[][]) Array.newInstance(Integer.TYPE, i11 + 1, 4);
            int i12 = 8;
            char c10 = 3;
            if (i10 != 4) {
                if (i10 != 6) {
                    if (i10 == 8) {
                        int g10 = g.g(bArr, 0);
                        iArr[0][0] = g10;
                        int g11 = g.g(bArr, 4);
                        iArr[0][1] = g11;
                        int g12 = g.g(bArr, 8);
                        iArr[0][2] = g12;
                        int g13 = g.g(bArr, 12);
                        iArr[0][3] = g13;
                        int g14 = g.g(bArr, 16);
                        iArr[1][0] = g14;
                        int g15 = g.g(bArr, 20);
                        iArr[1][1] = g15;
                        int g16 = g.g(bArr, 24);
                        iArr[1][2] = g16;
                        int g17 = g.g(bArr, 28);
                        iArr[1][3] = g17;
                        int i13 = 2;
                        int i14 = 1;
                        while (true) {
                            int l10 = l(k(g17, i12)) ^ i14;
                            i14 <<= 1;
                            g10 ^= l10;
                            int[] iArr2 = iArr[i13];
                            iArr2[0] = g10;
                            g11 ^= g10;
                            iArr2[1] = g11;
                            g12 ^= g11;
                            iArr2[2] = g12;
                            g13 ^= g12;
                            iArr2[c10] = g13;
                            int i15 = i13 + 1;
                            if (i15 >= 15) {
                                break;
                            }
                            g14 ^= l(g13);
                            int[] iArr3 = iArr[i15];
                            iArr3[0] = g14;
                            g15 ^= g14;
                            iArr3[1] = g15;
                            g16 ^= g15;
                            iArr3[2] = g16;
                            g17 ^= g16;
                            iArr3[3] = g17;
                            i13 = i15 + 1;
                            i12 = 8;
                            c10 = 3;
                        }
                    } else {
                        throw new IllegalStateException("Should never get here");
                    }
                } else {
                    int g18 = g.g(bArr, 0);
                    iArr[0][0] = g18;
                    int g19 = g.g(bArr, 4);
                    iArr[0][1] = g19;
                    int g20 = g.g(bArr, 8);
                    iArr[0][2] = g20;
                    int g21 = g.g(bArr, 12);
                    iArr[0][3] = g21;
                    int g22 = g.g(bArr, 16);
                    int g23 = g.g(bArr, 20);
                    int i16 = 1;
                    int i17 = 1;
                    while (true) {
                        int[] iArr4 = iArr[i16];
                        iArr4[0] = g22;
                        iArr4[1] = g23;
                        int l11 = l(k(g23, 8)) ^ i17;
                        int i18 = i17 << 1;
                        int i19 = g18 ^ l11;
                        int[] iArr5 = iArr[i16];
                        iArr5[2] = i19;
                        int i20 = g19 ^ i19;
                        iArr5[3] = i20;
                        int i21 = g20 ^ i20;
                        int[] iArr6 = iArr[i16 + 1];
                        iArr6[0] = i21;
                        int i22 = g21 ^ i21;
                        iArr6[1] = i22;
                        int i23 = g22 ^ i22;
                        iArr6[2] = i23;
                        int i24 = g23 ^ i23;
                        iArr6[3] = i24;
                        int l12 = l(k(i24, 8)) ^ i18;
                        i17 = i18 << 1;
                        g18 = i19 ^ l12;
                        int[] iArr7 = iArr[i16 + 2];
                        iArr7[0] = g18;
                        g19 = i20 ^ g18;
                        iArr7[1] = g19;
                        g20 = i21 ^ g19;
                        iArr7[2] = g20;
                        g21 = i22 ^ g20;
                        iArr7[3] = g21;
                        i16 += 3;
                        if (i16 >= 13) {
                            break;
                        }
                        g22 = i23 ^ g21;
                        g23 = i24 ^ g22;
                    }
                }
            } else {
                int g24 = g.g(bArr, 0);
                iArr[0][0] = g24;
                int g25 = g.g(bArr, 4);
                iArr[0][1] = g25;
                int g26 = g.g(bArr, 8);
                iArr[0][2] = g26;
                int g27 = g.g(bArr, 12);
                iArr[0][3] = g27;
                for (int i25 = 1; i25 <= 10; i25++) {
                    g24 ^= l(k(g27, 8)) ^ f52657g[i25 - 1];
                    int[] iArr8 = iArr[i25];
                    iArr8[0] = g24;
                    g25 ^= g24;
                    iArr8[1] = g25;
                    g26 ^= g25;
                    iArr8[2] = g26;
                    g27 ^= g26;
                    iArr8[3] = g27;
                }
            }
            if (!z10) {
                for (int i26 = 1; i26 < this.f52660a; i26++) {
                    for (int i27 = 0; i27 < 4; i27++) {
                        int[] iArr9 = iArr[i26];
                        iArr9[i27] = j(iArr9[i27]);
                    }
                }
            }
            return iArr;
        }
        throw new IllegalArgumentException("Key length not 128/192/256 bits.");
    }

    private static int j(int i10) {
        int k10 = k(i10, 8) ^ i10;
        int e10 = i10 ^ e(k10);
        int f10 = k10 ^ f(e10);
        return e10 ^ (f10 ^ k(f10, 16));
    }

    private static int k(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    private static int l(int i10) {
        byte[] bArr = f52655e;
        return (bArr[(i10 >> 24) & LoaderCallbackInterface.INIT_FAILED] << 24) | (bArr[i10 & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[(i10 >> 8) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr[(i10 >> 16) & LoaderCallbackInterface.INIT_FAILED] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    @Override // org.bouncycastle.crypto.a
    public String a() {
        return AES256KeyLoader.AES_ALGORITHM;
    }

    @Override // org.bouncycastle.crypto.a
    public void b(boolean z10, c cVar) {
        if (cVar instanceof wm.g) {
            this.f52661b = i(((wm.g) cVar).a(), z10);
            this.f52662c = z10;
            if (z10) {
                this.f52663d = oo.a.e(f52655e);
                return;
            } else {
                this.f52663d = oo.a.e(f52656f);
                return;
            }
        }
        throw new IllegalArgumentException("invalid parameter passed to AES init - " + cVar.getClass().getName());
    }

    @Override // org.bouncycastle.crypto.a
    public int c() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.a
    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[][] iArr = this.f52661b;
        if (iArr != null) {
            if (i10 <= bArr.length - 16) {
                if (i11 <= bArr2.length - 16) {
                    if (this.f52662c) {
                        h(bArr, i10, bArr2, i11, iArr);
                    } else {
                        g(bArr, i10, bArr2, i11, iArr);
                    }
                    return 16;
                }
                throw new OutputLengthException("output buffer too short");
            }
            throw new DataLengthException("input buffer too short");
        }
        throw new IllegalStateException("AES engine not initialised");
    }

    @Override // org.bouncycastle.crypto.a
    public void reset() {
    }
}
