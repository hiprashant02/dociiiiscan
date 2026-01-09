package com.lowagie.text.pdf;

import com.google.android.gms.ads.RequestConfiguration;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.marker.PerfConstants;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PdfName.java */
/* loaded from: classes4.dex */
public class a2 extends h2 implements Comparable<a2> {

    /* renamed from: gd  reason: collision with root package name */
    public static Map<String, a2> f29084gd;

    /* renamed from: d  reason: collision with root package name */
    private int f29313d;

    /* renamed from: e  reason: collision with root package name */
    public static final a2 f29046e = new a2("3D");

    /* renamed from: f  reason: collision with root package name */
    public static final a2 f29059f = new a2("A");

    /* renamed from: g  reason: collision with root package name */
    public static final a2 f29072g = new a2("AA");

    /* renamed from: h  reason: collision with root package name */
    public static final a2 f29085h = new a2("AbsoluteColorimetric");

    /* renamed from: i  reason: collision with root package name */
    public static final a2 f29097i = new a2("AC");

    /* renamed from: j  reason: collision with root package name */
    public static final a2 f29109j = new a2("AcroForm");

    /* renamed from: k  reason: collision with root package name */
    public static final a2 f29121k = new a2("Action");

    /* renamed from: l  reason: collision with root package name */
    public static final a2 f29133l = new a2("Activation");

    /* renamed from: m  reason: collision with root package name */
    public static final a2 f29145m = new a2("ADBE");

    /* renamed from: n  reason: collision with root package name */
    public static final a2 f29157n = new a2("ActualText");

    /* renamed from: o  reason: collision with root package name */
    public static final a2 f29169o = new a2("adbe.pkcs7.detached");

    /* renamed from: p  reason: collision with root package name */
    public static final a2 f29181p = new a2("adbe.pkcs7.s4");

    /* renamed from: q  reason: collision with root package name */
    public static final a2 f29193q = new a2("adbe.pkcs7.s5");

    /* renamed from: r  reason: collision with root package name */
    public static final a2 f29205r = new a2("adbe.pkcs7.sha1");

    /* renamed from: s  reason: collision with root package name */
    public static final a2 f29217s = new a2("adbe.x509.rsa_sha1");

    /* renamed from: t  reason: collision with root package name */
    public static final a2 f29229t = new a2("Adobe.PPKLite");

    /* renamed from: u  reason: collision with root package name */
    public static final a2 f29241u = new a2("Adobe.PPKMS");

    /* renamed from: v  reason: collision with root package name */
    public static final a2 f29253v = new a2("AESV2");

    /* renamed from: w  reason: collision with root package name */
    public static final a2 f29265w = new a2("AESV3");

    /* renamed from: x  reason: collision with root package name */
    public static final a2 f29277x = new a2("AIS");

    /* renamed from: y  reason: collision with root package name */
    public static final a2 f29289y = new a2("AllPages");

    /* renamed from: z  reason: collision with root package name */
    public static final a2 f29301z = new a2("Alt");
    public static final a2 A = new a2("Alternate");
    public static final a2 B = new a2("Animation");
    public static final a2 C = new a2("Annot");
    public static final a2 D = new a2("Annots");
    public static final a2 E = new a2("AntiAlias");
    public static final a2 F = new a2("AP");
    public static final a2 G = new a2("AppDefault");
    public static final a2 H = new a2("Art");
    public static final a2 I = new a2("ArtBox");
    public static final a2 J = new a2("Artifact");
    public static final a2 K = new a2("Ascent");
    public static final a2 L = new a2("AS");
    public static final a2 M = new a2("ASCII85Decode");
    public static final a2 N = new a2("ASCIIHexDecode");
    public static final a2 O = new a2("Asset");
    public static final a2 P = new a2("Assets");
    public static final a2 Q = new a2("AuthEvent");
    public static final a2 R = new a2("Author");
    public static final a2 S = new a2("B");
    public static final a2 T = new a2("Background");
    public static final a2 U = new a2("BaseEncoding");
    public static final a2 V = new a2("BaseFont");
    public static final a2 W = new a2("BaseVersion");
    public static final a2 X = new a2("BBox");
    public static final a2 Y = new a2("BC");
    public static final a2 Z = new a2("BG");

    /* renamed from: a0  reason: collision with root package name */
    public static final a2 f28998a0 = new a2("BibEntry");

    /* renamed from: b0  reason: collision with root package name */
    public static final a2 f29010b0 = new a2("BigFive");

    /* renamed from: c0  reason: collision with root package name */
    public static final a2 f29022c0 = new a2("Binding");

    /* renamed from: d0  reason: collision with root package name */
    public static final a2 f29034d0 = new a2("BindingMaterialName");

    /* renamed from: e0  reason: collision with root package name */
    public static final a2 f29047e0 = new a2("BitsPerComponent");

    /* renamed from: f0  reason: collision with root package name */
    public static final a2 f29060f0 = new a2("BitsPerSample");

    /* renamed from: g0  reason: collision with root package name */
    public static final a2 f29073g0 = new a2("Bl");

    /* renamed from: h0  reason: collision with root package name */
    public static final a2 f29086h0 = new a2("BlackIs1");

    /* renamed from: i0  reason: collision with root package name */
    public static final a2 f29098i0 = new a2("BlackPoint");

    /* renamed from: j0  reason: collision with root package name */
    public static final a2 f29110j0 = new a2("BlockQuote");

    /* renamed from: k0  reason: collision with root package name */
    public static final a2 f29122k0 = new a2("BleedBox");

    /* renamed from: l0  reason: collision with root package name */
    public static final a2 f29134l0 = new a2("Blinds");

    /* renamed from: m0  reason: collision with root package name */
    public static final a2 f29146m0 = new a2("BM");

    /* renamed from: n0  reason: collision with root package name */
    public static final a2 f29158n0 = new a2("Border");

    /* renamed from: o0  reason: collision with root package name */
    public static final a2 f29170o0 = new a2("Bounds");

    /* renamed from: p0  reason: collision with root package name */
    public static final a2 f29182p0 = new a2("Box");

    /* renamed from: q0  reason: collision with root package name */
    public static final a2 f29194q0 = new a2("BS");

    /* renamed from: r0  reason: collision with root package name */
    public static final a2 f29206r0 = new a2("Btn");

    /* renamed from: s0  reason: collision with root package name */
    public static final a2 f29218s0 = new a2("ByteRange");

    /* renamed from: t0  reason: collision with root package name */
    public static final a2 f29230t0 = new a2("C");

    /* renamed from: u0  reason: collision with root package name */
    public static final a2 f29242u0 = new a2("C0");

    /* renamed from: v0  reason: collision with root package name */
    public static final a2 f29254v0 = new a2("C1");

    /* renamed from: w0  reason: collision with root package name */
    public static final a2 f29266w0 = new a2("CA");

    /* renamed from: x0  reason: collision with root package name */
    public static final a2 f29278x0 = new a2("ca");

    /* renamed from: y0  reason: collision with root package name */
    public static final a2 f29290y0 = new a2("CalGray");

    /* renamed from: z0  reason: collision with root package name */
    public static final a2 f29302z0 = new a2("CalRGB");
    public static final a2 A0 = new a2("CapHeight");
    public static final a2 B0 = new a2("Caption");
    public static final a2 C0 = new a2("Catalog");
    public static final a2 D0 = new a2("Category");
    public static final a2 E0 = new a2("CCITTFaxDecode");
    public static final a2 F0 = new a2("Center");
    public static final a2 G0 = new a2("CenterWindow");
    public static final a2 H0 = new a2("Cert");
    public static final a2 I0 = new a2("CF");
    public static final a2 J0 = new a2("CFM");
    public static final a2 K0 = new a2("Ch");
    public static final a2 L0 = new a2("CharProcs");
    public static final a2 M0 = new a2("CheckSum");
    public static final a2 N0 = new a2("CI");
    public static final a2 O0 = new a2("CIDFontType0");
    public static final a2 P0 = new a2("CIDFontType2");
    public static final a2 Q0 = new a2("CIDSet");
    public static final a2 R0 = new a2("CIDSystemInfo");
    public static final a2 H1 = new a2("CIDToGIDMap");
    public static final a2 V1 = new a2("Circle");
    public static final a2 H2 = new a2("CMD");
    public static final a2 J2 = new a2("CO");
    public static final a2 K2 = new a2("Code");
    public static final a2 L2 = new a2("Colors");
    public static final a2 M2 = new a2("ColorSpace");
    public static final a2 N2 = new a2("Collection");
    public static final a2 O2 = new a2("CollectionField");
    public static final a2 P2 = new a2("CollectionItem");
    public static final a2 Q2 = new a2("CollectionSchema");
    public static final a2 R2 = new a2("CollectionSort");
    public static final a2 S2 = new a2("CollectionSubitem");
    public static final a2 T2 = new a2("Columns");
    public static final a2 U2 = new a2("Condition");
    public static final a2 V2 = new a2("Configuration");
    public static final a2 W2 = new a2("Configurations");
    public static final a2 X2 = new a2("ContactInfo");
    public static final a2 Y2 = new a2("Content");
    public static final a2 Z2 = new a2("Contents");

    /* renamed from: a3  reason: collision with root package name */
    public static final a2 f28999a3 = new a2("Coords");

    /* renamed from: b3  reason: collision with root package name */
    public static final a2 f29011b3 = new a2("Count");

    /* renamed from: c3  reason: collision with root package name */
    public static final a2 f29023c3 = new a2("Courier");

    /* renamed from: d3  reason: collision with root package name */
    public static final a2 f29035d3 = new a2("Courier-Bold");

    /* renamed from: e3  reason: collision with root package name */
    public static final a2 f29048e3 = new a2("Courier-Oblique");

    /* renamed from: f3  reason: collision with root package name */
    public static final a2 f29061f3 = new a2("Courier-BoldOblique");

    /* renamed from: g3  reason: collision with root package name */
    public static final a2 f29074g3 = new a2("CreationDate");

    /* renamed from: h3  reason: collision with root package name */
    public static final a2 f29087h3 = new a2("Creator");

    /* renamed from: i3  reason: collision with root package name */
    public static final a2 f29099i3 = new a2("CreatorInfo");

    /* renamed from: j3  reason: collision with root package name */
    public static final a2 f29111j3 = new a2("CropBox");

    /* renamed from: k3  reason: collision with root package name */
    public static final a2 f29123k3 = new a2("Crypt");

    /* renamed from: l3  reason: collision with root package name */
    public static final a2 f29135l3 = new a2("CS");

    /* renamed from: m3  reason: collision with root package name */
    public static final a2 f29147m3 = new a2("CuePoint");

    /* renamed from: n3  reason: collision with root package name */
    public static final a2 f29159n3 = new a2("CuePoints");

    /* renamed from: o3  reason: collision with root package name */
    public static final a2 f29171o3 = new a2("D");

    /* renamed from: p3  reason: collision with root package name */
    public static final a2 f29183p3 = new a2("DA");

    /* renamed from: q3  reason: collision with root package name */
    public static final a2 f29195q3 = new a2("Data");

    /* renamed from: r3  reason: collision with root package name */
    public static final a2 f29207r3 = new a2("DC");

    /* renamed from: s3  reason: collision with root package name */
    public static final a2 f29219s3 = new a2("DCTDecode");

    /* renamed from: t3  reason: collision with root package name */
    public static final a2 f29231t3 = new a2("Deactivation");

    /* renamed from: u3  reason: collision with root package name */
    public static final a2 f29243u3 = new a2("Decode");

    /* renamed from: v3  reason: collision with root package name */
    public static final a2 f29255v3 = new a2("DecodeParms");

    /* renamed from: w3  reason: collision with root package name */
    public static final a2 f29267w3 = new a2(AuthenticationConstants.Broker.ACCOUNT_DEFAULT_NAME);

    /* renamed from: x3  reason: collision with root package name */
    public static final a2 f29279x3 = new a2("DefaultCryptFilter");

    /* renamed from: y3  reason: collision with root package name */
    public static final a2 f29291y3 = new a2("DefaultCMYK");

    /* renamed from: z3  reason: collision with root package name */
    public static final a2 f29303z3 = new a2("DefaultGray");
    public static final a2 A3 = new a2("DefaultRGB");
    public static final a2 B3 = new a2("Desc");
    public static final a2 C3 = new a2("DescendantFonts");
    public static final a2 D3 = new a2("Descent");
    public static final a2 E3 = new a2("Dest");
    public static final a2 F3 = new a2("DestOutputProfile");
    public static final a2 G3 = new a2("Dests");
    public static final a2 H3 = new a2("DeviceGray");
    public static final a2 I3 = new a2("DeviceRGB");
    public static final a2 J3 = new a2("DeviceCMYK");
    public static final a2 K3 = new a2("Di");
    public static final a2 L3 = new a2("Differences");
    public static final a2 M3 = new a2("Dissolve");
    public static final a2 N3 = new a2("Direction");
    public static final a2 O3 = new a2("DisplayDocTitle");
    public static final a2 P3 = new a2("Div");
    public static final a2 Q3 = new a2("DL");
    public static final a2 R3 = new a2("Dm");
    public static final a2 S3 = new a2("DocMDP");
    public static final a2 T3 = new a2("DocOpen");
    public static final a2 U3 = new a2("Document");
    public static final a2 V3 = new a2("Domain");
    public static final a2 W3 = new a2("DP");
    public static final a2 X3 = new a2("DR");
    public static final a2 Y3 = new a2("DS");
    public static final a2 Z3 = new a2("Dur");

    /* renamed from: a4  reason: collision with root package name */
    public static final a2 f29000a4 = new a2("Duplex");

    /* renamed from: b4  reason: collision with root package name */
    public static final a2 f29012b4 = new a2("DuplexFlipShortEdge");

    /* renamed from: c4  reason: collision with root package name */
    public static final a2 f29024c4 = new a2("DuplexFlipLongEdge");

    /* renamed from: d4  reason: collision with root package name */
    public static final a2 f29036d4 = new a2("DV");

    /* renamed from: e4  reason: collision with root package name */
    public static final a2 f29049e4 = new a2("DW");

    /* renamed from: f4  reason: collision with root package name */
    public static final a2 f29062f4 = new a2("E");

    /* renamed from: g4  reason: collision with root package name */
    public static final a2 f29075g4 = new a2("EarlyChange");

    /* renamed from: h4  reason: collision with root package name */
    public static final a2 f29088h4 = new a2("EF");

    /* renamed from: i4  reason: collision with root package name */
    public static final a2 f29100i4 = new a2("EFF");

    /* renamed from: j4  reason: collision with root package name */
    public static final a2 f29112j4 = new a2("EFOpen");

    /* renamed from: k4  reason: collision with root package name */
    public static final a2 f29124k4 = new a2("Embedded");

    /* renamed from: l4  reason: collision with root package name */
    public static final a2 f29136l4 = new a2("EmbeddedFile");

    /* renamed from: m4  reason: collision with root package name */
    public static final a2 f29148m4 = new a2("EmbeddedFiles");

    /* renamed from: n4  reason: collision with root package name */
    public static final a2 f29160n4 = new a2("Encode");

    /* renamed from: o4  reason: collision with root package name */
    public static final a2 f29172o4 = new a2("EncodedByteAlign");

    /* renamed from: p4  reason: collision with root package name */
    public static final a2 f29184p4 = new a2("Encoding");

    /* renamed from: q4  reason: collision with root package name */
    public static final a2 f29196q4 = new a2("Encrypt");

    /* renamed from: r4  reason: collision with root package name */
    public static final a2 f29208r4 = new a2("EncryptMetadata");

    /* renamed from: s4  reason: collision with root package name */
    public static final a2 f29220s4 = new a2("EndOfBlock");

    /* renamed from: t4  reason: collision with root package name */
    public static final a2 f29232t4 = new a2("EndOfLine");

    /* renamed from: u4  reason: collision with root package name */
    public static final a2 f29244u4 = new a2("Extend");

    /* renamed from: v4  reason: collision with root package name */
    public static final a2 f29256v4 = new a2("Extensions");

    /* renamed from: w4  reason: collision with root package name */
    public static final a2 f29268w4 = new a2("ExtensionLevel");

    /* renamed from: x4  reason: collision with root package name */
    public static final a2 f29280x4 = new a2("ExtGState");

    /* renamed from: y4  reason: collision with root package name */
    public static final a2 f29292y4 = new a2("Export");

    /* renamed from: z4  reason: collision with root package name */
    public static final a2 f29304z4 = new a2("ExportState");
    public static final a2 A4 = new a2("Event");
    public static final a2 B4 = new a2("F");
    public static final a2 C4 = new a2("Far");
    public static final a2 D4 = new a2("FB");
    public static final a2 E4 = new a2("FDecodeParms");
    public static final a2 F4 = new a2("FDF");
    public static final a2 G4 = new a2("Ff");
    public static final a2 H4 = new a2("FFilter");
    public static final a2 I4 = new a2("Fields");
    public static final a2 J4 = new a2("Figure");
    public static final a2 K4 = new a2("FileAttachment");
    public static final a2 L4 = new a2("FileId");
    public static final a2 M4 = new a2("Filespec");
    public static final a2 N4 = new a2("Filter");
    public static final a2 O4 = new a2("First");
    public static final a2 P4 = new a2("FirstChar");
    public static final a2 Q4 = new a2("FirstPage");
    public static final a2 R4 = new a2("Fit");
    public static final a2 S4 = new a2("FitH");
    public static final a2 T4 = new a2("FitV");
    public static final a2 U4 = new a2("FitR");
    public static final a2 V4 = new a2("FitB");
    public static final a2 W4 = new a2("FitBH");
    public static final a2 X4 = new a2("FitBV");
    public static final a2 Y4 = new a2("FitWindow");
    public static final a2 Z4 = new a2("Flags");

    /* renamed from: a5  reason: collision with root package name */
    public static final a2 f29001a5 = new a2("Flash");

    /* renamed from: b5  reason: collision with root package name */
    public static final a2 f29013b5 = new a2("FlashVars");

    /* renamed from: c5  reason: collision with root package name */
    public static final a2 f29025c5 = new a2("FlateDecode");

    /* renamed from: d5  reason: collision with root package name */
    public static final a2 f29037d5 = new a2("Fo");

    /* renamed from: e5  reason: collision with root package name */
    public static final a2 f29050e5 = new a2("Font");

    /* renamed from: f5  reason: collision with root package name */
    public static final a2 f29063f5 = new a2("FontBBox");

    /* renamed from: g5  reason: collision with root package name */
    public static final a2 f29076g5 = new a2("FontDescriptor");

    /* renamed from: h5  reason: collision with root package name */
    public static final a2 f29089h5 = new a2("FontFile");

    /* renamed from: i5  reason: collision with root package name */
    public static final a2 f29101i5 = new a2("FontFile2");

    /* renamed from: j5  reason: collision with root package name */
    public static final a2 f29113j5 = new a2("FontFile3");

    /* renamed from: k5  reason: collision with root package name */
    public static final a2 f29125k5 = new a2("FontMatrix");

    /* renamed from: l5  reason: collision with root package name */
    public static final a2 f29137l5 = new a2("FontName");

    /* renamed from: m5  reason: collision with root package name */
    public static final a2 f29149m5 = new a2("Foreground");

    /* renamed from: n5  reason: collision with root package name */
    public static final a2 f29161n5 = new a2("Form");

    /* renamed from: o5  reason: collision with root package name */
    public static final a2 f29173o5 = new a2("FormType");

    /* renamed from: p5  reason: collision with root package name */
    public static final a2 f29185p5 = new a2("Formula");

    /* renamed from: q5  reason: collision with root package name */
    public static final a2 f29197q5 = new a2("FreeText");

    /* renamed from: r5  reason: collision with root package name */
    public static final a2 f29209r5 = new a2("FRM");

    /* renamed from: s5  reason: collision with root package name */
    public static final a2 f29221s5 = new a2("FS");

    /* renamed from: t5  reason: collision with root package name */
    public static final a2 f29233t5 = new a2("FT");

    /* renamed from: u5  reason: collision with root package name */
    public static final a2 f29245u5 = new a2("FullScreen");

    /* renamed from: v5  reason: collision with root package name */
    public static final a2 f29257v5 = new a2("Function");

    /* renamed from: w5  reason: collision with root package name */
    public static final a2 f29269w5 = new a2("Functions");

    /* renamed from: x5  reason: collision with root package name */
    public static final a2 f29281x5 = new a2("FunctionType");

    /* renamed from: y5  reason: collision with root package name */
    public static final a2 f29293y5 = new a2("Gamma");

    /* renamed from: z5  reason: collision with root package name */
    public static final a2 f29305z5 = new a2("GBK");
    public static final a2 A5 = new a2("Glitter");
    public static final a2 B5 = new a2("GoTo");
    public static final a2 C5 = new a2("GoToE");
    public static final a2 D5 = new a2("GoToR");
    public static final a2 E5 = new a2("Group");
    public static final a2 F5 = new a2("GTS_PDFA1");
    public static final a2 G5 = new a2("GTS_PDFX");
    public static final a2 H5 = new a2("GTS_PDFXVersion");
    public static final a2 I5 = new a2("H");
    public static final a2 J5 = new a2("H1");
    public static final a2 K5 = new a2("H2");
    public static final a2 L5 = new a2("H3");
    public static final a2 M5 = new a2("H4");
    public static final a2 N5 = new a2("H5");
    public static final a2 O5 = new a2("H6");
    public static final a2 P5 = new a2("HAlign");
    public static final a2 Q5 = new a2("Height");
    public static final a2 R5 = new a2("Helv");
    public static final a2 S5 = new a2("Helvetica");
    public static final a2 T5 = new a2("Helvetica-Bold");
    public static final a2 U5 = new a2("Helvetica-Oblique");
    public static final a2 V5 = new a2("Helvetica-BoldOblique");
    public static final a2 W5 = new a2("Hid");
    public static final a2 X5 = new a2("Hide");
    public static final a2 Y5 = new a2("HideMenubar");
    public static final a2 Z5 = new a2("HideToolbar");

    /* renamed from: a6  reason: collision with root package name */
    public static final a2 f29002a6 = new a2("HideWindowUI");

    /* renamed from: b6  reason: collision with root package name */
    public static final a2 f29014b6 = new a2("Highlight");

    /* renamed from: c6  reason: collision with root package name */
    public static final a2 f29026c6 = new a2("HOffset");

    /* renamed from: d6  reason: collision with root package name */
    public static final a2 f29038d6 = new a2("I");

    /* renamed from: e6  reason: collision with root package name */
    public static final a2 f29051e6 = new a2("ICCBased");

    /* renamed from: f6  reason: collision with root package name */
    public static final a2 f29064f6 = new a2("ID");

    /* renamed from: g6  reason: collision with root package name */
    public static final a2 f29077g6 = new a2(AbstractDevicePopManager.CertificateProperties.ORGANIZATION_UNIT);

    /* renamed from: h6  reason: collision with root package name */
    public static final a2 f29090h6 = new a2("IF");

    /* renamed from: i6  reason: collision with root package name */
    public static final a2 f29102i6 = new a2("Image");

    /* renamed from: j6  reason: collision with root package name */
    public static final a2 f29114j6 = new a2("ImageB");

    /* renamed from: k6  reason: collision with root package name */
    public static final a2 f29126k6 = new a2("ImageC");

    /* renamed from: l6  reason: collision with root package name */
    public static final a2 f29138l6 = new a2("ImageI");

    /* renamed from: m6  reason: collision with root package name */
    public static final a2 f29150m6 = new a2("ImageMask");

    /* renamed from: n6  reason: collision with root package name */
    public static final a2 f29162n6 = new a2("Index");

    /* renamed from: o6  reason: collision with root package name */
    public static final a2 f29174o6 = new a2("Indexed");

    /* renamed from: p6  reason: collision with root package name */
    public static final a2 f29186p6 = new a2("Info");

    /* renamed from: q6  reason: collision with root package name */
    public static final a2 f29198q6 = new a2("Ink");

    /* renamed from: r6  reason: collision with root package name */
    public static final a2 f29210r6 = new a2("InkList");

    /* renamed from: s6  reason: collision with root package name */
    public static final a2 f29222s6 = new a2("Instances");

    /* renamed from: t6  reason: collision with root package name */
    public static final a2 f29234t6 = new a2("ImportData");

    /* renamed from: u6  reason: collision with root package name */
    public static final a2 f29246u6 = new a2("Intent");

    /* renamed from: v6  reason: collision with root package name */
    public static final a2 f29258v6 = new a2("Interpolate");

    /* renamed from: w6  reason: collision with root package name */
    public static final a2 f29270w6 = new a2("IsMap");

    /* renamed from: x6  reason: collision with root package name */
    public static final a2 f29282x6 = new a2("IRT");

    /* renamed from: y6  reason: collision with root package name */
    public static final a2 f29294y6 = new a2("ItalicAngle");
    @Deprecated

    /* renamed from: z6  reason: collision with root package name */
    public static final a2 f29306z6 = new a2("ITXT");
    public static final a2 A6 = new a2("IX");
    public static final a2 B6 = new a2("JavaScript");
    public static final a2 C6 = new a2("JBIG2Decode");
    public static final a2 D6 = new a2("JBIG2Globals");
    public static final a2 E6 = new a2("JPXDecode");
    public static final a2 F6 = new a2("JS");
    public static final a2 G6 = new a2("K");
    public static final a2 H6 = new a2("Keywords");
    public static final a2 I6 = new a2("Kids");
    public static final a2 J6 = new a2("L");
    public static final a2 K6 = new a2("L2R");
    public static final a2 L6 = new a2("Lang");
    public static final a2 M6 = new a2("Language");
    public static final a2 N6 = new a2("Last");
    public static final a2 O6 = new a2("LastChar");
    public static final a2 P6 = new a2("LastPage");
    public static final a2 Q6 = new a2("Launch");
    public static final a2 R6 = new a2("Lbl");
    public static final a2 S6 = new a2("LBody");
    public static final a2 T6 = new a2("Length");
    public static final a2 U6 = new a2("Length1");
    public static final a2 V6 = new a2("LI");
    public static final a2 W6 = new a2("Limits");
    public static final a2 X6 = new a2("Line");
    public static final a2 Y6 = new a2("Linear");
    public static final a2 Z6 = new a2("Link");

    /* renamed from: a7  reason: collision with root package name */
    public static final a2 f29003a7 = new a2("ListMode");

    /* renamed from: b7  reason: collision with root package name */
    public static final a2 f29015b7 = new a2("Location");

    /* renamed from: c7  reason: collision with root package name */
    public static final a2 f29027c7 = new a2("Lock");

    /* renamed from: d7  reason: collision with root package name */
    public static final a2 f29039d7 = new a2("Locked");

    /* renamed from: e7  reason: collision with root package name */
    public static final a2 f29052e7 = new a2("LZWDecode");

    /* renamed from: f7  reason: collision with root package name */
    public static final a2 f29065f7 = new a2("M");

    /* renamed from: g7  reason: collision with root package name */
    public static final a2 f29078g7 = new a2("Material");

    /* renamed from: h7  reason: collision with root package name */
    public static final a2 f29091h7 = new a2("Matrix");

    /* renamed from: i7  reason: collision with root package name */
    public static final a2 f29103i7 = new a2("MacExpertEncoding");

    /* renamed from: j7  reason: collision with root package name */
    public static final a2 f29115j7 = new a2("MacRomanEncoding");

    /* renamed from: k7  reason: collision with root package name */
    public static final a2 f29127k7 = new a2("Marked");

    /* renamed from: l7  reason: collision with root package name */
    public static final a2 f29139l7 = new a2("MarkInfo");

    /* renamed from: m7  reason: collision with root package name */
    public static final a2 f29151m7 = new a2("Mask");

    /* renamed from: n7  reason: collision with root package name */
    public static final a2 f29163n7 = new a2("max");

    /* renamed from: o7  reason: collision with root package name */
    public static final a2 f29175o7 = new a2("Max");

    /* renamed from: p7  reason: collision with root package name */
    public static final a2 f29187p7 = new a2("MaxLen");

    /* renamed from: q7  reason: collision with root package name */
    public static final a2 f29199q7 = new a2("MediaBox");

    /* renamed from: r7  reason: collision with root package name */
    public static final a2 f29211r7 = new a2("MCID");

    /* renamed from: s7  reason: collision with root package name */
    public static final a2 f29223s7 = new a2("MCR");

    /* renamed from: t7  reason: collision with root package name */
    public static final a2 f29235t7 = new a2("Metadata");

    /* renamed from: u7  reason: collision with root package name */
    public static final a2 f29247u7 = new a2("min");

    /* renamed from: v7  reason: collision with root package name */
    public static final a2 f29259v7 = new a2("Min");

    /* renamed from: w7  reason: collision with root package name */
    public static final a2 f29271w7 = new a2("MK");

    /* renamed from: x7  reason: collision with root package name */
    public static final a2 f29283x7 = new a2("MMType1");

    /* renamed from: y7  reason: collision with root package name */
    public static final a2 f29295y7 = new a2("ModDate");

    /* renamed from: z7  reason: collision with root package name */
    public static final a2 f29307z7 = new a2("N");
    public static final a2 A7 = new a2("n0");
    public static final a2 B7 = new a2("n1");
    public static final a2 C7 = new a2("n2");
    public static final a2 D7 = new a2("n3");
    public static final a2 E7 = new a2("n4");
    public static final a2 F7 = new a2("Name");
    public static final a2 G7 = new a2("Named");
    public static final a2 H7 = new a2("Names");
    public static final a2 I7 = new a2("Navigation");
    public static final a2 J7 = new a2("NavigationPane");
    public static final a2 K7 = new a2("Near");
    public static final a2 L7 = new a2("NeedAppearances");
    public static final a2 M7 = new a2("NewWindow");
    public static final a2 N7 = new a2("Next");
    public static final a2 O7 = new a2("NextPage");
    public static final a2 P7 = new a2("NM");
    public static final a2 Q7 = new a2("None");
    public static final a2 R7 = new a2("NonFullScreenPageMode");
    public static final a2 S7 = new a2("NonStruct");
    public static final a2 T7 = new a2("Note");
    public static final a2 U7 = new a2("NumCopies");
    public static final a2 V7 = new a2("Nums");
    public static final a2 W7 = new a2("O");
    public static final a2 X7 = new a2("Obj");
    public static final a2 Y7 = new a2("OBJR");
    public static final a2 Z7 = new a2("ObjStm");

    /* renamed from: a8  reason: collision with root package name */
    public static final a2 f29004a8 = new a2("OC");

    /* renamed from: b8  reason: collision with root package name */
    public static final a2 f29016b8 = new a2("OCG");

    /* renamed from: c8  reason: collision with root package name */
    public static final a2 f29028c8 = new a2("OCGs");

    /* renamed from: d8  reason: collision with root package name */
    public static final a2 f29040d8 = new a2("OCMD");

    /* renamed from: e8  reason: collision with root package name */
    public static final a2 f29053e8 = new a2("OCProperties");

    /* renamed from: f8  reason: collision with root package name */
    public static final a2 f29066f8 = new a2("OE");

    /* renamed from: g8  reason: collision with root package name */
    public static final a2 f29079g8 = new a2("Off");

    /* renamed from: h8  reason: collision with root package name */
    public static final a2 f29092h8 = new a2("OFF");

    /* renamed from: i8  reason: collision with root package name */
    public static final a2 f29104i8 = new a2("ON");

    /* renamed from: j8  reason: collision with root package name */
    public static final a2 f29116j8 = new a2("OneColumn");

    /* renamed from: k8  reason: collision with root package name */
    public static final a2 f29128k8 = new a2("Open");

    /* renamed from: l8  reason: collision with root package name */
    public static final a2 f29140l8 = new a2("OpenAction");

    /* renamed from: m8  reason: collision with root package name */
    public static final a2 f29152m8 = new a2("OP");

    /* renamed from: n8  reason: collision with root package name */
    public static final a2 f29164n8 = new a2("op");

    /* renamed from: o8  reason: collision with root package name */
    public static final a2 f29176o8 = new a2("OPM");

    /* renamed from: p8  reason: collision with root package name */
    public static final a2 f29188p8 = new a2("Opt");

    /* renamed from: q8  reason: collision with root package name */
    public static final a2 f29200q8 = new a2("Order");

    /* renamed from: r8  reason: collision with root package name */
    public static final a2 f29212r8 = new a2("Ordering");

    /* renamed from: s8  reason: collision with root package name */
    public static final a2 f29224s8 = new a2("Oscillating");

    /* renamed from: t8  reason: collision with root package name */
    public static final a2 f29236t8 = new a2("Outlines");

    /* renamed from: u8  reason: collision with root package name */
    public static final a2 f29248u8 = new a2("OutputCondition");

    /* renamed from: v8  reason: collision with root package name */
    public static final a2 f29260v8 = new a2("OutputConditionIdentifier");

    /* renamed from: w8  reason: collision with root package name */
    public static final a2 f29272w8 = new a2("OutputIntent");

    /* renamed from: x8  reason: collision with root package name */
    public static final a2 f29284x8 = new a2("OutputIntents");

    /* renamed from: y8  reason: collision with root package name */
    public static final a2 f29296y8 = new a2("P");

    /* renamed from: z8  reason: collision with root package name */
    public static final a2 f29308z8 = new a2("Page");
    public static final a2 A8 = new a2("PageLabels");
    public static final a2 B8 = new a2("PageLayout");
    public static final a2 C8 = new a2("PageMode");
    public static final a2 D8 = new a2("Pages");
    public static final a2 E8 = new a2("PaintType");
    public static final a2 F8 = new a2("Panose");
    public static final a2 G8 = new a2("Params");
    public static final a2 H8 = new a2("Parent");
    public static final a2 I8 = new a2("ParentTree");
    public static final a2 J8 = new a2("ParentTreeNextKey");
    public static final a2 K8 = new a2("Part");
    public static final a2 L8 = new a2("PassContextClick");
    public static final a2 M8 = new a2("Pattern");
    public static final a2 N8 = new a2("PatternType");
    public static final a2 O8 = new a2("PC");
    public static final a2 P8 = new a2("PDF");
    public static final a2 Q8 = new a2("PDFDocEncoding");
    public static final a2 R8 = new a2("Perceptual");
    public static final a2 S8 = new a2("Perms");
    public static final a2 T8 = new a2("Pg");
    public static final a2 U8 = new a2("PI");
    public static final a2 V8 = new a2("PickTrayByPDFSize");
    public static final a2 W8 = new a2("PlayCount");
    public static final a2 X8 = new a2("PO");
    public static final a2 Y8 = new a2("Popup");
    public static final a2 Z8 = new a2("Position");

    /* renamed from: a9  reason: collision with root package name */
    public static final a2 f29005a9 = new a2("Predictor");

    /* renamed from: b9  reason: collision with root package name */
    public static final a2 f29017b9 = new a2("Preferred");

    /* renamed from: c9  reason: collision with root package name */
    public static final a2 f29029c9 = new a2("Presentation");

    /* renamed from: d9  reason: collision with root package name */
    public static final a2 f29041d9 = new a2("PreserveRB");

    /* renamed from: e9  reason: collision with root package name */
    public static final a2 f29054e9 = new a2("Prev");

    /* renamed from: f9  reason: collision with root package name */
    public static final a2 f29067f9 = new a2("PrevPage");

    /* renamed from: g9  reason: collision with root package name */
    public static final a2 f29080g9 = new a2("Print");

    /* renamed from: h9  reason: collision with root package name */
    public static final a2 f29093h9 = new a2("PrintArea");

    /* renamed from: i9  reason: collision with root package name */
    public static final a2 f29105i9 = new a2("PrintClip");

    /* renamed from: j9  reason: collision with root package name */
    public static final a2 f29117j9 = new a2("PrintPageRange");

    /* renamed from: k9  reason: collision with root package name */
    public static final a2 f29129k9 = new a2("PrintScaling");

    /* renamed from: l9  reason: collision with root package name */
    public static final a2 f29141l9 = new a2("PrintState");

    /* renamed from: m9  reason: collision with root package name */
    public static final a2 f29153m9 = new a2("Private");

    /* renamed from: n9  reason: collision with root package name */
    public static final a2 f29165n9 = new a2("ProcSet");

    /* renamed from: o9  reason: collision with root package name */
    public static final a2 f29177o9 = new a2("Producer");

    /* renamed from: p9  reason: collision with root package name */
    public static final a2 f29189p9 = new a2("Properties");

    /* renamed from: q9  reason: collision with root package name */
    public static final a2 f29201q9 = new a2("PS");

    /* renamed from: r9  reason: collision with root package name */
    public static final a2 f29213r9 = new a2("Adobe.PubSec");

    /* renamed from: s9  reason: collision with root package name */
    public static final a2 f29225s9 = new a2("PV");

    /* renamed from: t9  reason: collision with root package name */
    public static final a2 f29237t9 = new a2("Q");

    /* renamed from: u9  reason: collision with root package name */
    public static final a2 f29249u9 = new a2("QuadPoints");

    /* renamed from: v9  reason: collision with root package name */
    public static final a2 f29261v9 = new a2("Quote");

    /* renamed from: w9  reason: collision with root package name */
    public static final a2 f29273w9 = new a2("R");

    /* renamed from: x9  reason: collision with root package name */
    public static final a2 f29285x9 = new a2("R2L");

    /* renamed from: y9  reason: collision with root package name */
    public static final a2 f29297y9 = new a2("Range");

    /* renamed from: z9  reason: collision with root package name */
    public static final a2 f29309z9 = new a2("RC");
    public static final a2 A9 = new a2("RBGroups");
    public static final a2 B9 = new a2("Reason");
    public static final a2 C9 = new a2("Recipients");
    public static final a2 D9 = new a2("Rect");
    public static final a2 E9 = new a2("Reference");
    public static final a2 F9 = new a2("Registry");
    public static final a2 G9 = new a2("RegistryName");
    public static final a2 H9 = new a2("RelativeColorimetric");
    public static final a2 I9 = new a2("Rendition");
    public static final a2 J9 = new a2("ResetForm");
    public static final a2 K9 = new a2("Resources");
    public static final a2 L9 = new a2("RI");
    public static final a2 M9 = new a2("RichMedia");
    public static final a2 N9 = new a2("RichMediaActivation");
    public static final a2 O9 = new a2("RichMediaAnimation");
    public static final a2 P9 = new a2("RichMediaCommand");
    public static final a2 Q9 = new a2("RichMediaConfiguration");
    public static final a2 R9 = new a2("RichMediaContent");
    public static final a2 S9 = new a2("RichMediaDeactivation");
    public static final a2 T9 = new a2("RichMediaExecute");
    public static final a2 U9 = new a2("RichMediaInstance");
    public static final a2 V9 = new a2("RichMediaParams");
    public static final a2 W9 = new a2("RichMediaPosition");
    public static final a2 X9 = new a2("RichMediaPresentation");
    public static final a2 Y9 = new a2("RichMediaSettings");
    public static final a2 Z9 = new a2("RichMediaWindow");

    /* renamed from: aa  reason: collision with root package name */
    public static final a2 f29006aa = new a2("RoleMap");

    /* renamed from: ba  reason: collision with root package name */
    public static final a2 f29018ba = new a2("Root");

    /* renamed from: ca  reason: collision with root package name */
    public static final a2 f29030ca = new a2("Rotate");

    /* renamed from: da  reason: collision with root package name */
    public static final a2 f29042da = new a2("Rows");

    /* renamed from: ea  reason: collision with root package name */
    public static final a2 f29055ea = new a2("Ruby");

    /* renamed from: fa  reason: collision with root package name */
    public static final a2 f29068fa = new a2("RunLengthDecode");

    /* renamed from: ga  reason: collision with root package name */
    public static final a2 f29081ga = new a2(IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE);

    /* renamed from: ha  reason: collision with root package name */
    public static final a2 f29094ha = new a2("S");

    /* renamed from: ia  reason: collision with root package name */
    public static final a2 f29106ia = new a2("Saturation");

    /* renamed from: ja  reason: collision with root package name */
    public static final a2 f29118ja = new a2("Schema");

    /* renamed from: ka  reason: collision with root package name */
    public static final a2 f29130ka = new a2("Screen");

    /* renamed from: la  reason: collision with root package name */
    public static final a2 f29142la = new a2("Scripts");

    /* renamed from: ma  reason: collision with root package name */
    public static final a2 f29154ma = new a2("Sect");

    /* renamed from: na  reason: collision with root package name */
    public static final a2 f29166na = new a2("Separation");

    /* renamed from: oa  reason: collision with root package name */
    public static final a2 f29178oa = new a2("SetOCGState");

    /* renamed from: pa  reason: collision with root package name */
    public static final a2 f29190pa = new a2("Settings");

    /* renamed from: qa  reason: collision with root package name */
    public static final a2 f29202qa = new a2("Shading");

    /* renamed from: ra  reason: collision with root package name */
    public static final a2 f29214ra = new a2("ShadingType");

    /* renamed from: sa  reason: collision with root package name */
    public static final a2 f29226sa = new a2("Shift-JIS");

    /* renamed from: ta  reason: collision with root package name */
    public static final a2 f29238ta = new a2("Sig");

    /* renamed from: ua  reason: collision with root package name */
    public static final a2 f29250ua = new a2("SigFlags");

    /* renamed from: va  reason: collision with root package name */
    public static final a2 f29262va = new a2("SigRef");

    /* renamed from: wa  reason: collision with root package name */
    public static final a2 f29274wa = new a2("Simplex");

    /* renamed from: xa  reason: collision with root package name */
    public static final a2 f29286xa = new a2("SinglePage");

    /* renamed from: ya  reason: collision with root package name */
    public static final a2 f29298ya = new a2("Size");

    /* renamed from: za  reason: collision with root package name */
    public static final a2 f29310za = new a2("SMask");
    public static final a2 Aa = new a2("Sort");
    public static final a2 Ba = new a2("Sound");
    public static final a2 Ca = new a2("Span");
    public static final a2 Da = new a2("Speed");
    public static final a2 Ea = new a2("Split");
    public static final a2 Fa = new a2("Square");
    public static final a2 Ga = new a2("Squiggly");
    public static final a2 Ha = new a2("St");
    public static final a2 Ia = new a2("Stamp");
    public static final a2 Ja = new a2("Standard");
    public static final a2 Ka = new a2("State");
    public static final a2 La = new a2("StdCF");
    public static final a2 Ma = new a2("StemV");
    public static final a2 Na = new a2("StmF");
    public static final a2 Oa = new a2("StrF");
    public static final a2 Pa = new a2("StrikeOut");
    public static final a2 Qa = new a2("StructParent");
    public static final a2 Ra = new a2("StructParents");
    public static final a2 Sa = new a2("StructTreeRoot");
    public static final a2 Ta = new a2("Style");
    public static final a2 Ua = new a2("SubFilter");
    public static final a2 Va = new a2("Subject");
    public static final a2 Wa = new a2("SubmitForm");
    public static final a2 Xa = new a2("Subtype");
    public static final a2 Ya = new a2("Supplement");
    public static final a2 Za = new a2("SV");

    /* renamed from: ab  reason: collision with root package name */
    public static final a2 f29007ab = new a2("SW");

    /* renamed from: bb  reason: collision with root package name */
    public static final a2 f29019bb = new a2("Symbol");

    /* renamed from: cb  reason: collision with root package name */
    public static final a2 f29031cb = new a2(RequestConfiguration.MAX_AD_CONTENT_RATING_T);

    /* renamed from: db  reason: collision with root package name */
    public static final a2 f29043db = new a2("TA");

    /* renamed from: eb  reason: collision with root package name */
    public static final a2 f29056eb = new a2("Table");

    /* renamed from: fb  reason: collision with root package name */
    public static final a2 f29069fb = new a2("Tabs");

    /* renamed from: gb  reason: collision with root package name */
    public static final a2 f29082gb = new a2("TBody");

    /* renamed from: hb  reason: collision with root package name */
    public static final a2 f29095hb = new a2("TD");

    /* renamed from: ib  reason: collision with root package name */
    public static final a2 f29107ib = new a2("Text");

    /* renamed from: jb  reason: collision with root package name */
    public static final a2 f29119jb = new a2("TFoot");

    /* renamed from: kb  reason: collision with root package name */
    public static final a2 f29131kb = new a2("TH");

    /* renamed from: lb  reason: collision with root package name */
    public static final a2 f29143lb = new a2("THead");

    /* renamed from: mb  reason: collision with root package name */
    public static final a2 f29155mb = new a2("Thumb");

    /* renamed from: nb  reason: collision with root package name */
    public static final a2 f29167nb = new a2("Threads");

    /* renamed from: ob  reason: collision with root package name */
    public static final a2 f29179ob = new a2("TI");

    /* renamed from: pb  reason: collision with root package name */
    public static final a2 f29191pb = new a2(PerfConstants.CodeMarkerParameters.TIME);

    /* renamed from: qb  reason: collision with root package name */
    public static final a2 f29203qb = new a2("TilingType");

    /* renamed from: rb  reason: collision with root package name */
    public static final a2 f29215rb = new a2("Times-Roman");

    /* renamed from: sb  reason: collision with root package name */
    public static final a2 f29227sb = new a2("Times-Bold");

    /* renamed from: tb  reason: collision with root package name */
    public static final a2 f29239tb = new a2("Times-Italic");

    /* renamed from: ub  reason: collision with root package name */
    public static final a2 f29251ub = new a2("Times-BoldItalic");

    /* renamed from: vb  reason: collision with root package name */
    public static final a2 f29263vb = new a2("Title");

    /* renamed from: wb  reason: collision with root package name */
    public static final a2 f29275wb = new a2("TK");

    /* renamed from: xb  reason: collision with root package name */
    public static final a2 f29287xb = new a2("TM");

    /* renamed from: yb  reason: collision with root package name */
    public static final a2 f29299yb = new a2("TOC");

    /* renamed from: zb  reason: collision with root package name */
    public static final a2 f29311zb = new a2("TOCI");
    public static final a2 Ab = new a2("Toggle");
    public static final a2 Bb = new a2("Toolbar");
    public static final a2 Cb = new a2("ToUnicode");
    public static final a2 Db = new a2("TP");
    public static final a2 Eb = new a2("TR");
    public static final a2 Fb = new a2("Trans");
    public static final a2 Gb = new a2("TransformParams");
    public static final a2 Hb = new a2("TransformMethod");
    public static final a2 Ib = new a2("Transparency");
    public static final a2 Jb = new a2("Transparent");
    public static final a2 Kb = new a2("Trapped");
    public static final a2 Lb = new a2("TrimBox");
    public static final a2 Mb = new a2("TrueType");
    public static final a2 Nb = new a2("TU");
    public static final a2 Ob = new a2("TwoColumnLeft");
    public static final a2 Pb = new a2("TwoColumnRight");
    public static final a2 Qb = new a2("TwoPageLeft");
    public static final a2 Rb = new a2("TwoPageRight");
    public static final a2 Sb = new a2("Tx");
    public static final a2 Tb = new a2("Type");
    public static final a2 Ub = new a2("Type0");
    public static final a2 Vb = new a2("Type1");
    public static final a2 Wb = new a2("Type3");
    public static final a2 Xb = new a2("U");
    public static final a2 Yb = new a2("UE");
    public static final a2 Zb = new a2("UF");

    /* renamed from: ac  reason: collision with root package name */
    public static final a2 f29008ac = new a2("UHC");

    /* renamed from: bc  reason: collision with root package name */
    public static final a2 f29020bc = new a2("Underline");

    /* renamed from: cc  reason: collision with root package name */
    public static final a2 f29032cc = new a2("UR");

    /* renamed from: dc  reason: collision with root package name */
    public static final a2 f29044dc = new a2("UR3");

    /* renamed from: ec  reason: collision with root package name */
    public static final a2 f29057ec = new a2("URI");

    /* renamed from: fc  reason: collision with root package name */
    public static final a2 f29070fc = new a2("URL");

    /* renamed from: gc  reason: collision with root package name */
    public static final a2 f29083gc = new a2("Usage");

    /* renamed from: hc  reason: collision with root package name */
    public static final a2 f29096hc = new a2("UseAttachments");

    /* renamed from: ic  reason: collision with root package name */
    public static final a2 f29108ic = new a2("UseNone");

    /* renamed from: jc  reason: collision with root package name */
    public static final a2 f29120jc = new a2("UseOC");

    /* renamed from: kc  reason: collision with root package name */
    public static final a2 f29132kc = new a2("UseOutlines");

    /* renamed from: lc  reason: collision with root package name */
    public static final a2 f29144lc = new a2("User");

    /* renamed from: mc  reason: collision with root package name */
    public static final a2 f29156mc = new a2("UserProperties");

    /* renamed from: nc  reason: collision with root package name */
    public static final a2 f29168nc = new a2("UserUnit");

    /* renamed from: oc  reason: collision with root package name */
    public static final a2 f29180oc = new a2("UseThumbs");

    /* renamed from: pc  reason: collision with root package name */
    public static final a2 f29192pc = new a2("V");

    /* renamed from: qc  reason: collision with root package name */
    public static final a2 f29204qc = new a2("V2");

    /* renamed from: rc  reason: collision with root package name */
    public static final a2 f29216rc = new a2("VAlign");

    /* renamed from: sc  reason: collision with root package name */
    public static final a2 f29228sc = new a2("VeriSign.PPKVS");

    /* renamed from: tc  reason: collision with root package name */
    public static final a2 f29240tc = new a2("Version");

    /* renamed from: uc  reason: collision with root package name */
    public static final a2 f29252uc = new a2("Video");

    /* renamed from: vc  reason: collision with root package name */
    public static final a2 f29264vc = new a2("View");

    /* renamed from: wc  reason: collision with root package name */
    public static final a2 f29276wc = new a2("Views");

    /* renamed from: xc  reason: collision with root package name */
    public static final a2 f29288xc = new a2("ViewArea");

    /* renamed from: yc  reason: collision with root package name */
    public static final a2 f29300yc = new a2("ViewClip");

    /* renamed from: zc  reason: collision with root package name */
    public static final a2 f29312zc = new a2("ViewerPreferences");
    public static final a2 Ac = new a2("ViewState");
    public static final a2 Bc = new a2("VisiblePages");
    public static final a2 Cc = new a2("VOffset");
    public static final a2 Dc = new a2("W");
    public static final a2 Ec = new a2("W2");
    public static final a2 Fc = new a2("Warichu");
    public static final a2 Gc = new a2("WC");
    public static final a2 Hc = new a2("Widget");
    public static final a2 Ic = new a2("Width");
    public static final a2 Jc = new a2("Widths");
    public static final a2 Kc = new a2("Win");
    public static final a2 Lc = new a2("WinAnsiEncoding");
    public static final a2 Mc = new a2("Window");
    public static final a2 Nc = new a2("Windowed");
    public static final a2 Oc = new a2("Wipe");
    public static final a2 Pc = new a2("WhitePoint");
    public static final a2 Qc = new a2("WP");
    public static final a2 Rc = new a2("WS");
    public static final a2 Sc = new a2("X");
    public static final a2 Tc = new a2("XA");
    public static final a2 Uc = new a2("XD");
    public static final a2 Vc = new a2("XFA");
    public static final a2 Wc = new a2("XML");
    public static final a2 Xc = new a2("XObject");
    public static final a2 Yc = new a2("XStep");
    public static final a2 Zc = new a2("XRef");

    /* renamed from: ad  reason: collision with root package name */
    public static final a2 f29009ad = new a2("XRefStm");

    /* renamed from: bd  reason: collision with root package name */
    public static final a2 f29021bd = new a2("XYZ");

    /* renamed from: cd  reason: collision with root package name */
    public static final a2 f29033cd = new a2("YStep");

    /* renamed from: dd  reason: collision with root package name */
    public static final a2 f29045dd = new a2("ZaDb");

    /* renamed from: ed  reason: collision with root package name */
    public static final a2 f29058ed = new a2("ZapfDingbats");

    /* renamed from: fd  reason: collision with root package name */
    public static final a2 f29071fd = new a2("Zoom");

    static {
        Field[] declaredFields = a2.class.getDeclaredFields();
        f29084gd = new HashMap(declaredFields.length);
        try {
            for (Field field : declaredFields) {
                if ((field.getModifiers() & 25) == 25 && field.getType().equals(a2.class)) {
                    a2 a2Var = (a2) field.get(null);
                    f29084gd.put(s(a2Var.toString()), a2Var);
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public a2(String str) {
        this(str, true);
    }

    public static String s(String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            int length = str.length();
            int i10 = 1;
            while (i10 < length) {
                char charAt = str.charAt(i10);
                if (charAt == '#') {
                    char charAt2 = str.charAt(i10 + 1);
                    i10 += 2;
                    charAt = (char) ((i0.h(charAt2) << 4) + i0.h(str.charAt(i10)));
                }
                sb2.append(charAt);
                i10++;
            }
        } catch (IndexOutOfBoundsException unused) {
        }
        return sb2.toString();
    }

    public static byte[] t(String str) {
        int length = str.length();
        e eVar = new e(length + 20);
        eVar.c('/');
        char[] charArray = str.toCharArray();
        for (int i10 = 0; i10 < length; i10++) {
            char c10 = (char) (charArray[i10] & 255);
            if (c10 != ' ' && c10 != '#' && c10 != '%' && c10 != '/' && c10 != '<' && c10 != '>' && c10 != '[' && c10 != ']' && c10 != '{' && c10 != '}' && c10 != '(' && c10 != ')') {
                if (c10 >= ' ' && c10 <= '~') {
                    eVar.c(c10);
                } else {
                    eVar.c('#');
                    if (c10 < 16) {
                        eVar.c('0');
                    }
                    eVar.q(Integer.toString(c10, 16));
                }
            } else {
                eVar.c('#');
                eVar.q(Integer.toString(c10, 16));
            }
        }
        return eVar.V();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a2) && compareTo((a2) obj) == 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f29313d;
        if (i10 == 0) {
            int length = this.f29624a.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                i10 = (i10 * 31) + (this.f29624a[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                i11++;
                i12++;
            }
            this.f29313d = i10;
        }
        return i10;
    }

    @Override // java.lang.Comparable
    /* renamed from: r */
    public int compareTo(a2 a2Var) {
        byte[] bArr = this.f29624a;
        byte[] bArr2 = a2Var.f29624a;
        int min = Math.min(bArr.length, bArr2.length);
        for (int i10 = 0; i10 < min; i10++) {
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            if (b10 > b11) {
                return 1;
            }
            if (b10 < b11) {
                return -1;
            }
        }
        return Integer.compare(bArr.length, bArr2.length);
    }

    public a2(String str, boolean z10) {
        super(4);
        this.f29313d = 0;
        int length = str.length();
        if (z10 && length > 127) {
            throw new IllegalArgumentException(p003if.a.d("the.name.1.is.too.long.2.characters", str, String.valueOf(length)));
        }
        this.f29624a = t(str);
    }

    public a2(byte[] bArr) {
        super(4, bArr);
        this.f29313d = 0;
    }
}
