package io.grpc.okhttp.internal;

import java.net.ProtocolException;
/* compiled from: StatusLine.java */
/* loaded from: classes5.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final Protocol f46475a;

    /* renamed from: b  reason: collision with root package name */
    public final int f46476b;

    /* renamed from: c  reason: collision with root package name */
    public final String f46477c;

    public g(Protocol protocol, int i10, String str) {
        this.f46475a = protocol;
        this.f46476b = i10;
        this.f46477c = str;
    }

    public static g a(String str) {
        Protocol protocol;
        int i10;
        String str2;
        if (str.startsWith("HTTP/1.")) {
            i10 = 9;
            if (str.length() >= 9 && str.charAt(8) == ' ') {
                int charAt = str.charAt(7) - '0';
                if (charAt == 0) {
                    protocol = Protocol.HTTP_1_0;
                } else if (charAt == 1) {
                    protocol = Protocol.HTTP_1_1;
                } else {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
            } else {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else if (str.startsWith("ICY ")) {
            protocol = Protocol.HTTP_1_0;
            i10 = 4;
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
        int i11 = i10 + 3;
        if (str.length() >= i11) {
            try {
                int parseInt = Integer.parseInt(str.substring(i10, i11));
                if (str.length() > i11) {
                    if (str.charAt(i11) == ' ') {
                        str2 = str.substring(i10 + 4);
                    } else {
                        throw new ProtocolException("Unexpected status line: " + str);
                    }
                } else {
                    str2 = "";
                }
                return new g(protocol, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        }
        throw new ProtocolException("Unexpected status line: " + str);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f46475a == Protocol.HTTP_1_0) {
            str = "HTTP/1.0";
        } else {
            str = "HTTP/1.1";
        }
        sb2.append(str);
        sb2.append(' ');
        sb2.append(this.f46476b);
        if (this.f46477c != null) {
            sb2.append(' ');
            sb2.append(this.f46477c);
        }
        return sb2.toString();
    }
}
