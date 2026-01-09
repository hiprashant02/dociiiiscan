package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
import java.io.BufferedOutputStream;
import java.io.File;
import java.net.HttpURLConnection;
/* renamed from: com.inmobi.media.m  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0978m {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f22694b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0965l1 f22695a;

    public C0978m(InterfaceC0965l1 mResultListener) {
        kotlin.jvm.internal.r.g(mResultListener, "mResultListener");
        this.f22695a = mResultListener;
    }

    public static void a(File file, HttpURLConnection httpURLConnection, BufferedOutputStream bufferedOutputStream) {
        try {
            if (file.exists()) {
                file.delete();
                kotlin.jvm.internal.r.f("m", "TAG");
            }
            httpURLConnection.disconnect();
            C1033p9.a(bufferedOutputStream);
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }
}
