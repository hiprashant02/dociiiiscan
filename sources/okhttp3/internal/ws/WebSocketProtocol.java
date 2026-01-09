package okhttp3.internal.ws;

import kotlin.jvm.internal.r;
import okio.e;
import okio.h;
/* compiled from: WebSocketProtocol.kt */
/* loaded from: classes5.dex */
public final class WebSocketProtocol {
    public static final String ACCEPT_MAGIC = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    public static final int B0_FLAG_FIN = 128;
    public static final int B0_FLAG_RSV1 = 64;
    public static final int B0_FLAG_RSV2 = 32;
    public static final int B0_FLAG_RSV3 = 16;
    public static final int B0_MASK_OPCODE = 15;
    public static final int B1_FLAG_MASK = 128;
    public static final int B1_MASK_LENGTH = 127;
    public static final int CLOSE_CLIENT_GOING_AWAY = 1001;
    public static final long CLOSE_MESSAGE_MAX = 123;
    public static final int CLOSE_NO_STATUS_CODE = 1005;
    public static final WebSocketProtocol INSTANCE = new WebSocketProtocol();
    public static final int OPCODE_BINARY = 2;
    public static final int OPCODE_CONTINUATION = 0;
    public static final int OPCODE_CONTROL_CLOSE = 8;
    public static final int OPCODE_CONTROL_PING = 9;
    public static final int OPCODE_CONTROL_PONG = 10;
    public static final int OPCODE_FLAG_CONTROL = 8;
    public static final int OPCODE_TEXT = 1;
    public static final long PAYLOAD_BYTE_MAX = 125;
    public static final int PAYLOAD_LONG = 127;
    public static final int PAYLOAD_SHORT = 126;
    public static final long PAYLOAD_SHORT_MAX = 65535;

    private WebSocketProtocol() {
    }

    public final String acceptHeader(String key) {
        r.g(key, "key");
        h.a aVar = h.f49610d;
        return aVar.d(key + ACCEPT_MAGIC).s().a();
    }

    public final String closeCodeExceptionMessage(int i10) {
        boolean z10;
        if (i10 >= 1000 && i10 < 5000) {
            boolean z11 = true;
            if (1004 <= i10 && i10 < 1007) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (1015 > i10 || i10 >= 3000) {
                    z11 = false;
                }
                if (!z11) {
                    return null;
                }
            }
            return "Code " + i10 + " is reserved and may not be used.";
        }
        return "Code must be in range [1000,5000): " + i10;
    }

    public final void toggleMask(e.a cursor, byte[] key) {
        r.g(cursor, "cursor");
        r.g(key, "key");
        int length = key.length;
        int i10 = 0;
        do {
            byte[] bArr = cursor.f49605e;
            int i11 = cursor.f49606f;
            int i12 = cursor.f49607g;
            if (bArr != null) {
                while (i11 < i12) {
                    int i13 = i10 % length;
                    bArr[i11] = (byte) (bArr[i11] ^ key[i13]);
                    i11++;
                    i10 = i13 + 1;
                }
            }
        } while (cursor.c() != -1);
    }

    public final void validateCloseCode(int i10) {
        boolean z10;
        String closeCodeExceptionMessage = closeCodeExceptionMessage(i10);
        if (closeCodeExceptionMessage == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        r.d(closeCodeExceptionMessage);
        throw new IllegalArgumentException(closeCodeExceptionMessage.toString());
    }
}
