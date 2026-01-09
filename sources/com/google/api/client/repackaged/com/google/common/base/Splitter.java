package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.Beta;
import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import com.google.api.client.repackaged.com.google.common.annotations.GwtIncompatible;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
@GwtCompatible(emulated = true)
/* loaded from: classes3.dex */
public final class Splitter {
    private final int limit;
    private final boolean omitEmptyStrings;
    private final Strategy strategy;
    private final CharMatcher trimmer;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static class AnonymousClass1 implements Strategy {
        final /* synthetic */ CharMatcher val$separatorMatcher;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes3.dex */
        public class C03421 extends SplittingIterator {
            C03421(Splitter splitter, CharSequence charSequence) {
                super(splitter, charSequence);
            }

            @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.SplittingIterator
            int separatorEnd(int i10) {
                return i10 + 1;
            }

            @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.SplittingIterator
            int separatorStart(int i10) {
                return AnonymousClass1.this.val$separatorMatcher.indexIn(this.toSplit, i10);
            }
        }

        AnonymousClass1(CharMatcher charMatcher) {
            this.val$separatorMatcher = charMatcher;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.Strategy
        public SplittingIterator iterator(Splitter splitter, CharSequence charSequence) {
            return new C03421(splitter, charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static class AnonymousClass2 implements Strategy {
        final /* synthetic */ String val$separator;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$2$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        public class AnonymousClass1 extends SplittingIterator {
            AnonymousClass1(Splitter splitter, CharSequence charSequence) {
                super(splitter, charSequence);
            }

            @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.SplittingIterator
            public int separatorEnd(int i10) {
                return i10 + AnonymousClass2.this.val$separator.length();
            }

            /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
                r6 = r6 + 1;
             */
            @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.SplittingIterator
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public int separatorStart(int r6) {
                /*
                    r5 = this;
                    com.google.api.client.repackaged.com.google.common.base.Splitter$2 r0 = com.google.api.client.repackaged.com.google.common.base.Splitter.AnonymousClass2.this
                    java.lang.String r0 = r0.val$separator
                    int r0 = r0.length()
                    java.lang.CharSequence r1 = r5.toSplit
                    int r1 = r1.length()
                    int r1 = r1 - r0
                Lf:
                    if (r6 > r1) goto L2d
                    r2 = 0
                L12:
                    if (r2 >= r0) goto L2c
                    java.lang.CharSequence r3 = r5.toSplit
                    int r4 = r2 + r6
                    char r3 = r3.charAt(r4)
                    com.google.api.client.repackaged.com.google.common.base.Splitter$2 r4 = com.google.api.client.repackaged.com.google.common.base.Splitter.AnonymousClass2.this
                    java.lang.String r4 = r4.val$separator
                    char r4 = r4.charAt(r2)
                    if (r3 == r4) goto L29
                    int r6 = r6 + 1
                    goto Lf
                L29:
                    int r2 = r2 + 1
                    goto L12
                L2c:
                    return r6
                L2d:
                    r6 = -1
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.repackaged.com.google.common.base.Splitter.AnonymousClass2.AnonymousClass1.separatorStart(int):int");
            }
        }

        AnonymousClass2(String str) {
            this.val$separator = str;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.Strategy
        public SplittingIterator iterator(Splitter splitter, CharSequence charSequence) {
            return new AnonymousClass1(splitter, charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static class AnonymousClass3 implements Strategy {
        final /* synthetic */ Pattern val$separatorPattern;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$3$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        public class AnonymousClass1 extends SplittingIterator {
            final /* synthetic */ Matcher val$matcher;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Splitter splitter, CharSequence charSequence, Matcher matcher) {
                super(splitter, charSequence);
                this.val$matcher = matcher;
            }

            @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.SplittingIterator
            public int separatorEnd(int i10) {
                return this.val$matcher.end();
            }

            @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.SplittingIterator
            public int separatorStart(int i10) {
                if (this.val$matcher.find(i10)) {
                    return this.val$matcher.start();
                }
                return -1;
            }
        }

        AnonymousClass3(Pattern pattern) {
            this.val$separatorPattern = pattern;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.Strategy
        public SplittingIterator iterator(Splitter splitter, CharSequence charSequence) {
            return new AnonymousClass1(splitter, charSequence, this.val$separatorPattern.matcher(charSequence));
        }
    }

    /* renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    static class AnonymousClass4 implements Strategy {
        final /* synthetic */ int val$length;

        AnonymousClass4(int i10) {
            this.val$length = i10;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.Strategy
        public SplittingIterator iterator(Splitter splitter, CharSequence charSequence) {
            return new AnonymousClass1(splitter, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$4$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        public class AnonymousClass1 extends SplittingIterator {
            AnonymousClass1(Splitter splitter, CharSequence charSequence) {
                super(splitter, charSequence);
            }

            @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.SplittingIterator
            public int separatorStart(int i10) {
                int i11 = i10 + AnonymousClass4.this.val$length;
                if (i11 >= this.toSplit.length()) {
                    return -1;
                }
                return i11;
            }

            @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.SplittingIterator
            public int separatorEnd(int i10) {
                return i10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$5  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass5 implements Iterable<String> {
        final /* synthetic */ CharSequence val$sequence;

        AnonymousClass5(CharSequence charSequence) {
            this.val$sequence = charSequence;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return Splitter.this.splittingIterator(this.val$sequence);
        }

        public String toString() {
            Joiner on2 = Joiner.on(", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            StringBuilder appendTo = on2.appendTo(sb2, (Iterable<?>) this);
            appendTo.append(']');
            return appendTo.toString();
        }
    }

    @Beta
    /* loaded from: classes3.dex */
    public static final class MapSplitter {
        private static final String INVALID_ENTRY_MESSAGE = "Chunk [%s] is not a valid entry";
        private final Splitter entrySplitter;
        private final Splitter outerSplitter;

        /* synthetic */ MapSplitter(Splitter splitter, Splitter splitter2, AnonymousClass1 anonymousClass1) {
            this(splitter, splitter2);
        }

        public Map<String, String> split(CharSequence charSequence) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : this.outerSplitter.split(charSequence)) {
                Iterator splittingIterator = this.entrySplitter.splittingIterator(str);
                Preconditions.checkArgument(splittingIterator.hasNext(), INVALID_ENTRY_MESSAGE, str);
                String str2 = (String) splittingIterator.next();
                Preconditions.checkArgument(!linkedHashMap.containsKey(str2), "Duplicate key [%s] found.", str2);
                Preconditions.checkArgument(splittingIterator.hasNext(), INVALID_ENTRY_MESSAGE, str);
                linkedHashMap.put(str2, (String) splittingIterator.next());
                Preconditions.checkArgument(!splittingIterator.hasNext(), INVALID_ENTRY_MESSAGE, str);
            }
            return Collections.unmodifiableMap(linkedHashMap);
        }

        private MapSplitter(Splitter splitter, Splitter splitter2) {
            this.outerSplitter = splitter;
            this.entrySplitter = (Splitter) Preconditions.checkNotNull(splitter2);
        }
    }

    /* loaded from: classes3.dex */
    private static abstract class SplittingIterator extends AbstractIterator<String> {
        int limit;
        int offset = 0;
        final boolean omitEmptyStrings;
        final CharSequence toSplit;
        final CharMatcher trimmer;

        protected SplittingIterator(Splitter splitter, CharSequence charSequence) {
            this.trimmer = splitter.trimmer;
            this.omitEmptyStrings = splitter.omitEmptyStrings;
            this.limit = splitter.limit;
            this.toSplit = charSequence;
        }

        abstract int separatorEnd(int i10);

        abstract int separatorStart(int i10);

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.api.client.repackaged.com.google.common.base.AbstractIterator
        public String computeNext() {
            int separatorStart;
            int i10 = this.offset;
            while (true) {
                int i11 = this.offset;
                if (i11 != -1) {
                    separatorStart = separatorStart(i11);
                    if (separatorStart == -1) {
                        separatorStart = this.toSplit.length();
                        this.offset = -1;
                    } else {
                        this.offset = separatorEnd(separatorStart);
                    }
                    int i12 = this.offset;
                    if (i12 == i10) {
                        int i13 = i12 + 1;
                        this.offset = i13;
                        if (i13 >= this.toSplit.length()) {
                            this.offset = -1;
                        }
                    } else {
                        while (i10 < separatorStart && this.trimmer.matches(this.toSplit.charAt(i10))) {
                            i10++;
                        }
                        while (separatorStart > i10 && this.trimmer.matches(this.toSplit.charAt(separatorStart - 1))) {
                            separatorStart--;
                        }
                        if (!this.omitEmptyStrings || i10 != separatorStart) {
                            break;
                        }
                        i10 = this.offset;
                    }
                } else {
                    return endOfData();
                }
            }
            int i14 = this.limit;
            if (i14 == 1) {
                separatorStart = this.toSplit.length();
                this.offset = -1;
                while (separatorStart > i10 && this.trimmer.matches(this.toSplit.charAt(separatorStart - 1))) {
                    separatorStart--;
                }
            } else {
                this.limit = i14 - 1;
            }
            return this.toSplit.subSequence(i10, separatorStart).toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public interface Strategy {
        Iterator<String> iterator(Splitter splitter, CharSequence charSequence);
    }

    private Splitter(Strategy strategy) {
        this(strategy, false, CharMatcher.NONE, Integer.MAX_VALUE);
    }

    public static Splitter fixedLength(int i10) {
        boolean z10;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10, "The length may not be less than 1");
        return new Splitter(new AnonymousClass4(i10));
    }

    public static Splitter on(char c10) {
        return on(CharMatcher.is(c10));
    }

    @GwtIncompatible("java.util.regex")
    public static Splitter onPattern(String str) {
        return on(Pattern.compile(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Iterator<String> splittingIterator(CharSequence charSequence) {
        return this.strategy.iterator(this, charSequence);
    }

    public Splitter limit(int i10) {
        boolean z10;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10, "must be greater than zero: %s", Integer.valueOf(i10));
        return new Splitter(this.strategy, this.omitEmptyStrings, this.trimmer, i10);
    }

    public Splitter omitEmptyStrings() {
        return new Splitter(this.strategy, true, this.trimmer, this.limit);
    }

    public Iterable<String> split(CharSequence charSequence) {
        Preconditions.checkNotNull(charSequence);
        return new AnonymousClass5(charSequence);
    }

    @Beta
    public List<String> splitToList(CharSequence charSequence) {
        Preconditions.checkNotNull(charSequence);
        Iterator<String> splittingIterator = splittingIterator(charSequence);
        ArrayList arrayList = new ArrayList();
        while (splittingIterator.hasNext()) {
            arrayList.add(splittingIterator.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public Splitter trimResults() {
        return trimResults(CharMatcher.WHITESPACE);
    }

    @Beta
    public MapSplitter withKeyValueSeparator(String str) {
        return withKeyValueSeparator(on(str));
    }

    private Splitter(Strategy strategy, boolean z10, CharMatcher charMatcher, int i10) {
        this.strategy = strategy;
        this.omitEmptyStrings = z10;
        this.trimmer = charMatcher;
        this.limit = i10;
    }

    public static Splitter on(CharMatcher charMatcher) {
        Preconditions.checkNotNull(charMatcher);
        return new Splitter(new AnonymousClass1(charMatcher));
    }

    public Splitter trimResults(CharMatcher charMatcher) {
        Preconditions.checkNotNull(charMatcher);
        return new Splitter(this.strategy, this.omitEmptyStrings, charMatcher, this.limit);
    }

    @Beta
    public MapSplitter withKeyValueSeparator(char c10) {
        return withKeyValueSeparator(on(c10));
    }

    @Beta
    public MapSplitter withKeyValueSeparator(Splitter splitter) {
        return new MapSplitter(this, splitter, null);
    }

    public static Splitter on(String str) {
        Preconditions.checkArgument(str.length() != 0, "The separator may not be the empty string.");
        return new Splitter(new AnonymousClass2(str));
    }

    @GwtIncompatible("java.util.regex")
    public static Splitter on(Pattern pattern) {
        Preconditions.checkNotNull(pattern);
        Preconditions.checkArgument(!pattern.matcher("").matches(), "The pattern may not match the empty string: %s", pattern);
        return new Splitter(new AnonymousClass3(pattern));
    }
}
