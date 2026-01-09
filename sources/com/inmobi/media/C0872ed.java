package com.inmobi.media;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
/* renamed from: com.inmobi.media.ed  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0872ed {

    /* renamed from: f  reason: collision with root package name */
    public static final HashMap f22438f;

    /* renamed from: a  reason: collision with root package name */
    public final AdConfig.VastVideoConfig f22439a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0879f5 f22440b;

    /* renamed from: c  reason: collision with root package name */
    public final C0947jd f22441c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f22442d;

    /* renamed from: e  reason: collision with root package name */
    public int f22443e;

    static {
        HashMap i10;
        i10 = yj.m0.i(xj.u.a("Error", "error"), xj.u.a("Impression", "Impression"), xj.u.a("ClickTracking", "click"), xj.u.a("creativeView", "creativeView"), xj.u.a("start", "start"), xj.u.a("firstQuartile", "firstQuartile"), xj.u.a("midpoint", "midpoint"), xj.u.a("thirdQuartile", "thirdQuartile"), xj.u.a("complete", "complete"), xj.u.a("mute", "mute"), xj.u.a("unmute", "unmute"), xj.u.a("pause", "pause"), xj.u.a("resume", "resume"), xj.u.a(com.vungle.ads.internal.e.TEMPLATE_TYPE_FULLSCREEN, com.vungle.ads.internal.e.TEMPLATE_TYPE_FULLSCREEN), xj.u.a("exitFullscreen", "exitFullscreen"), xj.u.a("closeEndCard", "closeEndCard"));
        f22438f = i10;
    }

    public C0872ed(AdConfig.VastVideoConfig mVastVideoConfig, InterfaceC0879f5 interfaceC0879f5) {
        List j10;
        kotlin.jvm.internal.r.g(mVastVideoConfig, "mVastVideoConfig");
        this.f22439a = mVastVideoConfig;
        this.f22440b = interfaceC0879f5;
        j10 = yj.r.j();
        this.f22441c = new C0947jd(j10, mVastVideoConfig);
    }

    public static boolean b(int i10) {
        return i10 == 3;
    }

    public final C0947jd a(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22440b;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("ed", AbstractC0955k6.a("ed", "TAG", "vastXML = ", str));
        }
        try {
        } catch (XmlPullParserException e10) {
            c(100);
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        } catch (Exception e11) {
            c(900);
            C1127w5 c1127w52 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e11, BoxEvent.TYPE));
        }
        if (TextUtils.isEmpty(str)) {
            c(303);
            return this.f22441c;
        }
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        String[] strArr = {"Wrapper", "InLine"};
        kotlin.jvm.internal.r.d(newPullParser);
        a(newPullParser, "VAST");
        if (kotlin.jvm.internal.r.b("VAST", newPullParser.getName())) {
            a(newPullParser, "Ad");
            if (kotlin.jvm.internal.r.b("Ad", newPullParser.getName())) {
                a(newPullParser, strArr);
                if (kotlin.jvm.internal.r.b("InLine", newPullParser.getName())) {
                    c(newPullParser);
                } else if (kotlin.jvm.internal.r.b("Wrapper", newPullParser.getName())) {
                    f(newPullParser);
                } else {
                    InterfaceC0879f5 interfaceC0879f52 = this.f22440b;
                    if (interfaceC0879f52 != null) {
                        kotlin.jvm.internal.r.f("ed", "TAG");
                        ((C0894g5) interfaceC0879f52).b("ed", "VAST Schema validation error: InLine node or Wrapper node at appropriate hierarchy not found");
                    }
                    c(101);
                }
            } else {
                InterfaceC0879f5 interfaceC0879f53 = this.f22440b;
                if (interfaceC0879f53 != null) {
                    kotlin.jvm.internal.r.f("ed", "TAG");
                    ((C0894g5) interfaceC0879f53).b("ed", "VAST Schema validation error: Ad node at appropriate hierarchy not found");
                }
                c(303);
            }
        } else {
            InterfaceC0879f5 interfaceC0879f54 = this.f22440b;
            if (interfaceC0879f54 != null) {
                kotlin.jvm.internal.r.f("ed", "TAG");
                ((C0894g5) interfaceC0879f54).b("ed", "VAST Schema validation error: VAST node at appropriate hierarchy not found");
            }
            c(101);
        }
        return this.f22441c;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:119:0x01e8
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    public final void c(org.xmlpull.v1.XmlPullParser r30) {
        /*
            Method dump skipped, instructions count: 2544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0872ed.c(org.xmlpull.v1.XmlPullParser):void");
    }

    public final int d(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.next();
        } catch (IOException unused) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22440b;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("ed", "TAG");
                ((C0894g5) interfaceC0879f5).b("ed", "Parsing failed.");
                return -1;
            }
            return -1;
        } catch (XmlPullParserException unused2) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22440b;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("ed", "TAG");
                ((C0894g5) interfaceC0879f52).b("ed", "VAST Schema validation error: VAST node at appropriate hierarchy not found.");
                return -1;
            }
            return -1;
        }
    }

    public final void e(XmlPullParser xmlPullParser) {
        int d10 = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && kotlin.jvm.internal.r.b(xmlPullParser.getName(), "TrackingEvents") && b(d10)) {
                return;
            }
            if (xmlPullParser.getName() != null && kotlin.jvm.internal.r.b("Tracking", xmlPullParser.getName()) && !b(d10)) {
                int attributeCount = xmlPullParser.getAttributeCount();
                int i10 = 0;
                while (true) {
                    if (i10 >= attributeCount) {
                        break;
                    } else if (kotlin.jvm.internal.r.b(xmlPullParser.getAttributeName(i10), BoxEvent.TYPE)) {
                        String attributeValue = xmlPullParser.getAttributeValue(i10);
                        if (d(xmlPullParser) == 4) {
                            HashMap hashMap = f22438f;
                            if (hashMap.containsKey(attributeValue)) {
                                Object obj = hashMap.get(attributeValue);
                                kotlin.jvm.internal.r.d(obj);
                                String text = xmlPullParser.getText();
                                kotlin.jvm.internal.r.f(text, "getText(...)");
                                a((String) obj, text);
                            }
                        }
                    } else {
                        i10++;
                    }
                }
            }
            d10 = d(xmlPullParser);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x01b3, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(org.xmlpull.v1.XmlPullParser r13) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0872ed.f(org.xmlpull.v1.XmlPullParser):void");
    }

    public final void b(XmlPullParser xmlPullParser) {
        int d10 = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && kotlin.jvm.internal.r.b(xmlPullParser.getName(), "Extensions") && b(d10)) {
                return;
            }
            if (xmlPullParser.getName() != null && !b(d10)) {
                String name = xmlPullParser.getName();
                if (kotlin.jvm.internal.r.b(name, "CompanionAdTracking")) {
                    int d11 = d(xmlPullParser);
                    while (true) {
                        if (xmlPullParser.getName() == null || !kotlin.jvm.internal.r.b(xmlPullParser.getName(), "CompanionAdTracking") || !b(d11)) {
                            if (xmlPullParser.getName() != null && !b(d11) && kotlin.jvm.internal.r.b("TrackingEvents", xmlPullParser.getName())) {
                                e(xmlPullParser);
                            }
                            d11 = d(xmlPullParser);
                        }
                    }
                } else if (kotlin.jvm.internal.r.b(name, "Extension") && kotlin.jvm.internal.r.b(xmlPullParser.getAttributeValue(null, "type"), "AdVerifications")) {
                    a(xmlPullParser);
                }
            }
            d10 = d(xmlPullParser);
        }
    }

    public final void a(XmlPullParser xmlPullParser, String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22440b;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("ed", "TAG");
            ((C0894g5) interfaceC0879f5).c("ed", "name=".concat(str));
        }
        int i10 = 0;
        while (true) {
            try {
                i10 = xmlPullParser.next();
            } catch (IOException e10) {
                InterfaceC0879f5 interfaceC0879f52 = this.f22440b;
                if (interfaceC0879f52 != null) {
                    StringBuilder a10 = AbstractC0940j6.a("ed", "TAG", "Parsing failed. ");
                    a10.append(Arrays.toString(e10.getStackTrace()));
                    ((C0894g5) interfaceC0879f52).b("ed", a10.toString());
                }
            } catch (XmlPullParserException e11) {
                InterfaceC0879f5 interfaceC0879f53 = this.f22440b;
                if (interfaceC0879f53 != null) {
                    StringBuilder a11 = AbstractC0940j6.a("ed", "TAG", "VAST Schema validation error: VAST node at appropriate hierarchy not found. ");
                    a11.append(Arrays.toString(e11.getStackTrace()));
                    ((C0894g5) interfaceC0879f53).b("ed", a11.toString());
                }
            }
            if (i10 == 1) {
                return;
            }
            if (xmlPullParser.getName() != null && kotlin.jvm.internal.r.b(xmlPullParser.getName(), str)) {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0048, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(org.xmlpull.v1.XmlPullParser r11, java.lang.String[] r12) {
        /*
            r10 = this;
            java.lang.String r0 = "TAG"
            java.lang.String r1 = "ed"
            r2 = 0
            r3 = r2
            r4 = r3
        L7:
            int r3 = r11.next()     // Catch: org.xmlpull.v1.XmlPullParserException -> Lc java.io.IOException -> L1b
            goto L29
        Lc:
            com.inmobi.media.f5 r5 = r10.f22440b
            if (r5 == 0) goto L29
            kotlin.jvm.internal.r.f(r1, r0)
            com.inmobi.media.g5 r5 = (com.inmobi.media.C0894g5) r5
            java.lang.String r6 = "VAST Schema validation error: VAST node at appropriate hierarchy not found."
            r5.b(r1, r6)
            goto L29
        L1b:
            com.inmobi.media.f5 r5 = r10.f22440b
            if (r5 == 0) goto L29
            kotlin.jvm.internal.r.f(r1, r0)
            com.inmobi.media.g5 r5 = (com.inmobi.media.C0894g5) r5
            java.lang.String r6 = "Parsing failed."
            r5.b(r1, r6)
        L29:
            r5 = 1
            if (r3 != r5) goto L2d
            goto L4a
        L2d:
            java.lang.String r6 = r11.getName()
            if (r6 == 0) goto L48
            int r6 = r12.length
            r7 = r2
        L35:
            if (r7 >= r6) goto L48
            r8 = r12[r7]
            java.lang.String r9 = r11.getName()
            boolean r8 = kotlin.jvm.internal.r.b(r9, r8)
            if (r8 == 0) goto L45
            r4 = r5
            goto L48
        L45:
            int r7 = r7 + 1
            goto L35
        L48:
            if (r4 == 0) goto L7
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0872ed.a(org.xmlpull.v1.XmlPullParser, java.lang.String[]):void");
    }

    public final void a(XmlPullParser xmlPullParser, boolean z10) {
        String str;
        int d10 = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && kotlin.jvm.internal.r.b(xmlPullParser.getName(), "VideoClicks") && b(d10)) {
                return;
            }
            if (xmlPullParser.getName() != null && !b(d10)) {
                String name = xmlPullParser.getName();
                if (kotlin.jvm.internal.r.b(name, "ClickThrough")) {
                    if (!z10) {
                        return;
                    }
                    if (d(xmlPullParser) == 4) {
                        String text = xmlPullParser.getText();
                        if (text == null || text.length() == 0) {
                            str = null;
                        } else {
                            kotlin.jvm.internal.r.d(text);
                            int length = text.length() - 1;
                            int i10 = 0;
                            boolean z11 = false;
                            while (i10 <= length) {
                                boolean z12 = kotlin.jvm.internal.r.i(text.charAt(!z11 ? i10 : length), 32) <= 0;
                                if (z11) {
                                    if (!z12) {
                                        break;
                                    }
                                    length--;
                                } else if (z12) {
                                    i10++;
                                } else {
                                    z11 = true;
                                }
                            }
                            str = AbstractC0926i7.a(length, 1, text, i10);
                        }
                        this.f22441c.f22628k = str;
                    }
                } else if (kotlin.jvm.internal.r.b(name, "ClickTracking") && d(xmlPullParser) == 4) {
                    String text2 = xmlPullParser.getText();
                    kotlin.jvm.internal.r.f(text2, "getText(...)");
                    a("click", text2);
                }
            }
            d10 = d(xmlPullParser);
        }
    }

    public final void a(XmlPullParser vastParser) {
        String vendor;
        int d10;
        CharSequence U0;
        boolean K;
        int d11 = d(vastParser);
        while (true) {
            if (vastParser.getName() != null && kotlin.jvm.internal.r.b(vastParser.getName(), "AdVerifications") && b(d11)) {
                return;
            }
            if (vastParser.getName() != null && !b(d11) && kotlin.jvm.internal.r.b(vastParser.getName(), "Verification") && (vendor = vastParser.getAttributeValue(null, "vendor")) != null) {
                kotlin.jvm.internal.r.g(vastParser, "vastParser");
                kotlin.jvm.internal.r.g(vendor, "vendor");
                int d12 = d(vastParser);
                String str = null;
                String str2 = null;
                while (true) {
                    if (vastParser.getName() != null && kotlin.jvm.internal.r.b(vastParser.getName(), "Verification") && b(d12)) {
                        break;
                    }
                    if (vastParser.getName() != null && !b(d12)) {
                        String name = vastParser.getName();
                        if (kotlin.jvm.internal.r.b(name, "JavaScriptResource")) {
                            String attributeValue = vastParser.getAttributeValue(null, "apiFramework");
                            if (attributeValue != null) {
                                K = kotlin.text.u.K(attributeValue, "omid", false, 2, null);
                                if (K && d(vastParser) == 4) {
                                    String text = vastParser.getText();
                                    if (text == null || text.length() == 0) {
                                        str = null;
                                    } else {
                                        int length = text.length() - 1;
                                        int i10 = 0;
                                        boolean z10 = false;
                                        while (i10 <= length) {
                                            boolean z11 = kotlin.jvm.internal.r.i(text.charAt(!z10 ? i10 : length), 32) <= 0;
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
                                        str = AbstractC0926i7.a(length, 1, text, i10);
                                    }
                                }
                            }
                        } else if (kotlin.jvm.internal.r.b(name, "VerificationParameters") && ((d10 = d(vastParser)) == 4 || d10 == 5)) {
                            String text2 = vastParser.getText();
                            if (text2 == null || text2.length() == 0) {
                                str2 = null;
                            } else {
                                String text3 = vastParser.getText();
                                kotlin.jvm.internal.r.f(text3, "getText(...)");
                                U0 = kotlin.text.x.U0(text3);
                                str2 = U0.toString();
                            }
                        }
                    }
                    d12 = d(vastParser);
                }
                if (URLUtil.isValidUrl(str)) {
                    kotlin.jvm.internal.r.d(str);
                    A9 tracker = new A9(vendor, str2, str, null);
                    C0947jd c0947jd = this.f22441c;
                    c0947jd.getClass();
                    kotlin.jvm.internal.r.g(tracker, "tracker");
                    c0947jd.f22625h.add(tracker);
                    InterfaceC0879f5 interfaceC0879f5 = this.f22440b;
                    if (interfaceC0879f5 != null) {
                        kotlin.jvm.internal.r.f("ed", "TAG");
                        ((C0894g5) interfaceC0879f5).b("ed", "Omid JavaScript URL found inside VAST : ".concat(str));
                    }
                }
            }
            d11 = d(vastParser);
        }
    }

    public final void a(int i10) {
        HashMap hashMap = new HashMap();
        hashMap.put("[ERRORCODE]", String.valueOf(i10));
        Iterator it2 = this.f22441c.f22625h.iterator();
        while (it2.hasNext()) {
            C1102u8 c1102u8 = (C1102u8) it2.next();
            if (kotlin.jvm.internal.r.b("error", c1102u8.f23028b)) {
                C1096u2.f22993a.a(C1033p9.a(c1102u8.f23030d, hashMap), c1102u8.f23029c, true, null, V9.f22025c, this.f22440b);
            }
        }
    }

    public final void a(String str, String str2) {
        String a10;
        if (str2.length() == 0) {
            a10 = null;
        } else {
            int length = str2.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = kotlin.jvm.internal.r.i(str2.charAt(!z10 ? i10 : length), 32) <= 0;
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
            a10 = AbstractC0926i7.a(length, 1, str2, i10);
        }
        if (!URLUtil.isValidUrl(a10)) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22440b;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("ed", "TAG");
                ((C0894g5) interfaceC0879f5).b("ed", "Malformed URL " + a10 + " Discarding this tracker");
            }
            kotlin.jvm.internal.r.b(str, "Impression");
            return;
        }
        kotlin.jvm.internal.r.d(a10);
        C1102u8 tracker = new C1102u8(a10, 0, str, null);
        C0947jd c0947jd = this.f22441c;
        c0947jd.getClass();
        kotlin.jvm.internal.r.g(tracker, "tracker");
        c0947jd.f22625h.add(tracker);
    }

    public final void c(int i10) {
        this.f22441c.f22629l = i10;
        a(i10);
    }
}
