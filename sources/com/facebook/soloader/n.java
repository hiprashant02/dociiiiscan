package com.facebook.soloader;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedByInterruptException;
import okhttp3.internal.ws.WebSocketProtocol;
/* compiled from: MinElf.java */
/* loaded from: classes2.dex */
public final class n {

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: MinElf.java */
    /* loaded from: classes2.dex */
    public static class a extends UnsatisfiedLinkError {
        a(String str) {
            super(str);
        }
    }

    public static String[] a(f fVar) {
        if (fVar instanceof g) {
            return c((g) fVar);
        }
        return b(fVar);
    }

    private static String[] b(f fVar) {
        long g10;
        long d10;
        long f10;
        long j10;
        long j11;
        long d11;
        long j12;
        long d12;
        long j13;
        String str;
        long j14;
        long d13;
        String str2;
        long j15;
        long d14;
        long g11;
        long d15;
        long d16;
        long d17;
        long g12;
        long d18;
        long g13;
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (g(fVar, allocate, 0L) == 1179403647) {
            boolean z10 = true;
            if (h(fVar, allocate, 4L) != 1) {
                z10 = false;
            }
            if (h(fVar, allocate, 5L) == 2) {
                allocate.order(ByteOrder.BIG_ENDIAN);
            }
            if (z10) {
                d10 = g(fVar, allocate, 28L);
            } else {
                d10 = d(fVar, allocate, 32L);
            }
            if (z10) {
                f10 = f(fVar, allocate, 44L);
            } else {
                f10 = f(fVar, allocate, 56L);
            }
            if (z10) {
                j10 = 42;
            } else {
                j10 = 54;
            }
            int f11 = f(fVar, allocate, j10);
            if (f10 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                if (z10) {
                    d18 = g(fVar, allocate, 32L);
                } else {
                    d18 = d(fVar, allocate, 40L);
                }
                if (z10) {
                    g13 = g(fVar, allocate, d18 + 28);
                } else {
                    g13 = g(fVar, allocate, d18 + 44);
                }
                f10 = g13;
            }
            long j16 = d10;
            long j17 = 0;
            while (true) {
                if (j17 < f10) {
                    if (z10) {
                        g12 = g(fVar, allocate, j16 + 0);
                    } else {
                        g12 = g(fVar, allocate, j16 + 0);
                    }
                    if (g12 == 2) {
                        if (z10) {
                            j11 = g(fVar, allocate, j16 + 4);
                        } else {
                            j11 = d(fVar, allocate, j16 + 8);
                        }
                    } else {
                        j16 += f11;
                        j17++;
                    }
                } else {
                    j11 = 0;
                    break;
                }
            }
            long j18 = 0;
            if (j11 != 0) {
                long j19 = j11;
                long j20 = 0;
                int i10 = 0;
                while (true) {
                    boolean z11 = z10;
                    if (z10) {
                        d11 = g(fVar, allocate, j19 + j18);
                    } else {
                        d11 = d(fVar, allocate, j19 + j18);
                    }
                    long j21 = j11;
                    String str3 = "malformed DT_NEEDED section";
                    if (d11 == 1) {
                        if (i10 != Integer.MAX_VALUE) {
                            i10++;
                            j12 = d11;
                        } else {
                            throw new a("malformed DT_NEEDED section");
                        }
                    } else {
                        j12 = d11;
                        if (d11 == 5) {
                            if (z11) {
                                d12 = g(fVar, allocate, j19 + 4);
                            } else {
                                d12 = d(fVar, allocate, j19 + 8);
                            }
                            j20 = d12;
                        }
                    }
                    long j22 = 16;
                    if (z11) {
                        j13 = 8;
                    } else {
                        j13 = 16;
                    }
                    j19 += j13;
                    j18 = 0;
                    if (j12 == 0) {
                        if (j20 != 0) {
                            int i11 = 0;
                            while (true) {
                                if (i11 < f10) {
                                    if (z11) {
                                        g11 = g(fVar, allocate, d10 + j18);
                                    } else {
                                        g11 = g(fVar, allocate, d10 + j18);
                                    }
                                    if (g11 == 1) {
                                        if (z11) {
                                            d15 = g(fVar, allocate, d10 + 8);
                                        } else {
                                            d15 = d(fVar, allocate, d10 + j22);
                                        }
                                        if (z11) {
                                            str = str3;
                                            d16 = g(fVar, allocate, d10 + 20);
                                        } else {
                                            str = str3;
                                            d16 = d(fVar, allocate, d10 + 40);
                                        }
                                        if (d15 <= j20 && j20 < d16 + d15) {
                                            if (z11) {
                                                d17 = g(fVar, allocate, d10 + 4);
                                            } else {
                                                d17 = d(fVar, allocate, d10 + 8);
                                            }
                                            j14 = d17 + (j20 - d15);
                                        }
                                    } else {
                                        str = str3;
                                    }
                                    d10 += f11;
                                    i11++;
                                    str3 = str;
                                    j22 = 16;
                                    j18 = 0;
                                } else {
                                    str = str3;
                                    j14 = 0;
                                    break;
                                }
                            }
                            long j23 = 0;
                            if (j14 != 0) {
                                String[] strArr = new String[i10];
                                long j24 = j21;
                                int i12 = 0;
                                while (true) {
                                    long j25 = j24 + j23;
                                    if (z11) {
                                        d13 = g(fVar, allocate, j25);
                                    } else {
                                        d13 = d(fVar, allocate, j25);
                                    }
                                    if (d13 == 1) {
                                        if (z11) {
                                            d14 = g(fVar, allocate, j24 + 4);
                                        } else {
                                            d14 = d(fVar, allocate, j24 + 8);
                                        }
                                        strArr[i12] = e(fVar, allocate, d14 + j14);
                                        if (i12 != Integer.MAX_VALUE) {
                                            i12++;
                                            str2 = str;
                                        } else {
                                            throw new a(str);
                                        }
                                    } else {
                                        str2 = str;
                                    }
                                    if (z11) {
                                        j15 = 8;
                                    } else {
                                        j15 = 16;
                                    }
                                    j24 += j15;
                                    if (d13 == 0) {
                                        if (i12 == i10) {
                                            return strArr;
                                        }
                                        throw new a(str2);
                                    }
                                    str = str2;
                                    j23 = 0;
                                }
                            } else {
                                throw new a("did not find file offset of DT_STRTAB table");
                            }
                        } else {
                            throw new a("Dynamic section string-table not found");
                        }
                    } else {
                        z10 = z11;
                        j11 = j21;
                    }
                }
            } else {
                throw new a("ELF file does not contain dynamic linking information");
            }
        } else {
            throw new a("file is not ELF: magic is 0x" + Long.toHexString(g10) + ", it should be " + Long.toHexString(1179403647L));
        }
    }

    private static String[] c(g gVar) {
        int i10 = 0;
        while (true) {
            try {
                return b(gVar);
            } catch (ClosedByInterruptException e10) {
                i10++;
                if (i10 <= 4) {
                    Thread.interrupted();
                    l.c("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e10);
                    gVar.b();
                } else {
                    throw e10;
                }
            }
        }
    }

    private static long d(f fVar, ByteBuffer byteBuffer, long j10) {
        i(fVar, byteBuffer, 8, j10);
        return byteBuffer.getLong();
    }

    private static String e(f fVar, ByteBuffer byteBuffer, long j10) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            long j11 = 1 + j10;
            short h10 = h(fVar, byteBuffer, j10);
            if (h10 != 0) {
                sb2.append((char) h10);
                j10 = j11;
            } else {
                return sb2.toString();
            }
        }
    }

    private static int f(f fVar, ByteBuffer byteBuffer, long j10) {
        i(fVar, byteBuffer, 2, j10);
        return byteBuffer.getShort() & 65535;
    }

    private static long g(f fVar, ByteBuffer byteBuffer, long j10) {
        i(fVar, byteBuffer, 4, j10);
        return byteBuffer.getInt() & 4294967295L;
    }

    private static short h(f fVar, ByteBuffer byteBuffer, long j10) {
        i(fVar, byteBuffer, 1, j10);
        return (short) (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    private static void i(f fVar, ByteBuffer byteBuffer, int i10, long j10) {
        int m10;
        byteBuffer.position(0);
        byteBuffer.limit(i10);
        while (byteBuffer.remaining() > 0 && (m10 = fVar.m(byteBuffer, j10)) != -1) {
            j10 += m10;
        }
        if (byteBuffer.remaining() <= 0) {
            byteBuffer.position(0);
            return;
        }
        throw new a("ELF file truncated");
    }
}
