package io.opentelemetry.api.baggage.propagation;

import com.ironsource.cc;
import java.util.BitSet;
/* loaded from: classes5.dex */
class Element {
    private static final BitSet EXCLUDED_KEY_CHARS = new BitSet(128);
    private static final BitSet EXCLUDED_VALUE_CHARS = new BitSet(128);
    private int end;
    private final BitSet excluded;
    private boolean leadingSpace;
    private boolean readingValue;
    private int start;
    private boolean trailingSpace;
    private String value;

    static {
        char[] cArr = {'(', ')', '<', '>', '@', ',', ';', ':', '\\', '\"', '/', '[', ']', '?', cc.T, '{', '}'};
        for (int i10 = 0; i10 < 17; i10++) {
            EXCLUDED_KEY_CHARS.set(cArr[i10]);
        }
        char[] cArr2 = {'\"', ',', ';', '\\'};
        for (int i11 = 0; i11 < 4; i11++) {
            EXCLUDED_VALUE_CHARS.set(cArr2[i11]);
        }
    }

    private Element(BitSet bitSet) {
        this.excluded = bitSet;
        reset(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Element createKeyElement() {
        return new Element(EXCLUDED_KEY_CHARS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Element createValueElement() {
        return new Element(EXCLUDED_VALUE_CHARS);
    }

    private boolean isExcluded(char c10) {
        if (c10 > ' ' && c10 < 127 && !this.excluded.get(c10)) {
            return false;
        }
        return true;
    }

    private static boolean isWhitespace(char c10) {
        if (c10 != ' ' && c10 != '\t') {
            return false;
        }
        return true;
    }

    private void markEnd(int i10) {
        this.end = i10;
        this.readingValue = false;
        this.trailingSpace = true;
    }

    private void markStart(int i10) {
        this.start = i10;
        this.readingValue = true;
        this.leadingSpace = false;
    }

    private void setValue(String str) {
        this.value = str.substring(this.start, this.end);
    }

    private boolean tryNextTokenChar(int i10) {
        if (this.leadingSpace) {
            markStart(i10);
        }
        return !this.trailingSpace;
    }

    private boolean tryNextWhitespace(int i10) {
        if (this.readingValue) {
            markEnd(i10);
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getValue() {
        return this.value;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void reset(int i10) {
        this.start = i10;
        this.leadingSpace = true;
        this.readingValue = false;
        this.trailingSpace = false;
        this.value = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean tryNextChar(char c10, int i10) {
        if (isWhitespace(c10)) {
            return tryNextWhitespace(i10);
        }
        if (isExcluded(c10)) {
            return false;
        }
        return tryNextTokenChar(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean tryTerminating(int i10, String str) {
        if (this.readingValue) {
            markEnd(i10);
        }
        if (this.trailingSpace) {
            setValue(str);
            return true;
        }
        return false;
    }
}
