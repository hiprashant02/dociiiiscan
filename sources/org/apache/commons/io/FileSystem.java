package org.apache.commons.io;

import java.io.PrintStream;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes5.dex */
public enum FileSystem {
    GENERIC(false, false, Integer.MAX_VALUE, Integer.MAX_VALUE, new char[]{0}, new String[0]),
    LINUX(true, true, LoaderCallbackInterface.INIT_FAILED, 4096, new char[]{0, '/'}, new String[0]),
    MAC_OSX(true, true, LoaderCallbackInterface.INIT_FAILED, 1024, new char[]{0, '/', ':'}, new String[0]),
    WINDOWS(false, true, LoaderCallbackInterface.INIT_FAILED, 32000, new char[]{0, 1, 2, 3, 4, 5, 6, 7, '\b', '\t', '\n', 11, '\f', '\r', 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, '\"', '*', '/', ':', '<', '>', '?', '\\', '|'}, new String[]{"AUX", "COM1", "COM2", "COM3", "COM4", "COM5", "COM6", "COM7", "COM8", "COM9", "CON", "LPT1", "LPT2", "LPT3", "LPT4", "LPT5", "LPT6", "LPT7", "LPT8", "LPT9", "NUL", "PRN"});
    
    private final boolean casePreserving;
    private final boolean caseSensitive;
    private final char[] illegalFileNameChars;
    private final int maxFileNameLength;
    private final int maxPathLength;
    private final String[] reservedFileNames;
    private static final boolean IS_OS_LINUX = getOsMatchesName("Linux");
    private static final boolean IS_OS_MAC = getOsMatchesName("Mac");
    private static final String OS_NAME_WINDOWS_PREFIX = "Windows";
    private static final boolean IS_OS_WINDOWS = getOsMatchesName(OS_NAME_WINDOWS_PREFIX);
    private static final String OS_NAME = getSystemProperty("os.name");

    FileSystem(boolean z10, boolean z11, int i10, int i11, char[] cArr, String[] strArr) {
        this.maxFileNameLength = i10;
        this.maxPathLength = i11;
        Objects.requireNonNull(cArr, "illegalFileNameChars");
        this.illegalFileNameChars = cArr;
        Objects.requireNonNull(strArr, "reservedFileNames");
        this.reservedFileNames = strArr;
        this.caseSensitive = z10;
        this.casePreserving = z11;
    }

    public static FileSystem getCurrent() {
        if (IS_OS_LINUX) {
            return LINUX;
        }
        if (IS_OS_MAC) {
            return MAC_OSX;
        }
        if (IS_OS_WINDOWS) {
            return WINDOWS;
        }
        return GENERIC;
    }

    private static boolean getOsMatchesName(String str) {
        return isOsNameMatch(OS_NAME, str);
    }

    private static String getSystemProperty(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            PrintStream printStream = System.err;
            printStream.println("Caught a SecurityException reading the system property '" + str + "'; the SystemUtils property value will default to null.");
            return null;
        }
    }

    private boolean isIllegalFileNameChar(char c10) {
        if (Arrays.binarySearch(this.illegalFileNameChars, c10) >= 0) {
            return true;
        }
        return false;
    }

    private static boolean isOsNameMatch(String str, String str2) {
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return str.toUpperCase(locale).startsWith(str2.toUpperCase(locale));
    }

    public char[] getIllegalFileNameChars() {
        return (char[]) this.illegalFileNameChars.clone();
    }

    public int getMaxFileNameLength() {
        return this.maxFileNameLength;
    }

    public int getMaxPathLength() {
        return this.maxPathLength;
    }

    public String[] getReservedFileNames() {
        return (String[]) this.reservedFileNames.clone();
    }

    public boolean isCasePreserving() {
        return this.casePreserving;
    }

    public boolean isCaseSensitive() {
        return this.caseSensitive;
    }

    public boolean isLegalFileName(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0 || charSequence.length() > this.maxFileNameLength || isReservedFileName(charSequence)) {
            return false;
        }
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (isIllegalFileNameChar(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public boolean isReservedFileName(CharSequence charSequence) {
        if (Arrays.binarySearch(this.reservedFileNames, charSequence) >= 0) {
            return true;
        }
        return false;
    }

    public String toLegalFileName(String str, char c10) {
        Object valueOf;
        if (isIllegalFileNameChar(c10)) {
            Object[] objArr = new Object[3];
            if (c10 == 0) {
                valueOf = "\\0";
            } else {
                valueOf = Character.valueOf(c10);
            }
            objArr[0] = valueOf;
            objArr[1] = name();
            objArr[2] = Arrays.toString(this.illegalFileNameChars);
            throw new IllegalArgumentException(String.format("The replacement character '%s' cannot be one of the %s illegal characters: %s", objArr));
        }
        int length = str.length();
        int i10 = this.maxFileNameLength;
        if (length > i10) {
            str = str.substring(0, i10);
        }
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i11 = 0; i11 < charArray.length; i11++) {
            if (isIllegalFileNameChar(charArray[i11])) {
                charArray[i11] = c10;
                z10 = true;
            }
        }
        if (z10) {
            return String.valueOf(charArray);
        }
        return str;
    }
}
