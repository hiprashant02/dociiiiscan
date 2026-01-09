package com.inmobi.media;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class H6 extends C0973l9 {

    /* renamed from: y  reason: collision with root package name */
    public final C1170z6 f21536y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H6(String url, C1170z6 data) {
        super("POST", url, (Kc) null, true, (InterfaceC0879f5) null, "application/json", 64);
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(data, "data");
        this.f21536y = data;
    }

    public static String a(String str) {
        File file = new File(str);
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb2.append(readLine);
                sb2.append('\n');
            }
            bufferedReader.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        String sb3 = sb2.toString();
        kotlin.jvm.internal.r.f(sb3, "toString(...)");
        return sb3;
    }

    @Override // com.inmobi.media.C0973l9
    public final void f() {
        super.f();
        this.f22680t = false;
        this.f22681u = false;
        this.f22684x = false;
        try {
            this.f22672l = new JSONObject(a(this.f21536y.f23156a));
        } catch (FileNotFoundException unused) {
            C0988m9 response = new C0988m9();
            response.f22720c = new C0928i9(EnumC0833c4.f22323s, "File - " + this.f21536y.f23156a + " not found");
            kotlin.jvm.internal.r.g(response, "response");
            this.f22674n = response;
        } catch (IOException unused2) {
            C0988m9 response2 = new C0988m9();
            response2.f22720c = new C0928i9(EnumC0833c4.f22323s, "IOException while reading file - " + this.f21536y.f23156a);
            kotlin.jvm.internal.r.g(response2, "response");
            this.f22674n = response2;
        } catch (JSONException unused3) {
            C0988m9 response3 = new C0988m9();
            response3.f22720c = new C0928i9(EnumC0833c4.f22323s, "JSON exception while parsing file - " + this.f21536y.f23156a);
            kotlin.jvm.internal.r.g(response3, "response");
            this.f22674n = response3;
        }
    }
}
