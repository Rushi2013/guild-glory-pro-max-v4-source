package androidx.compose.foundation.text.input;
/* compiled from: TextFieldLineLimits.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "", "Companion", "MultiLine", "SingleLine", "Landroidx/compose/foundation/text/input/TextFieldLineLimits$MultiLine;", "Landroidx/compose/foundation/text/input/TextFieldLineLimits$SingleLine;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface TextFieldLineLimits {
    public static final androidx.compose.foundation.text.input.TextFieldLineLimits.Companion Companion = null;

    /* compiled from: TextFieldLineLimits.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/TextFieldLineLimits$Companion;", "", "()V", "Default", "Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "getDefault", "()Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.foundation.text.input.TextFieldLineLimits.Companion $$INSTANCE = null;
        private static final androidx.compose.foundation.text.input.TextFieldLineLimits Default = null;

        static {
                androidx.compose.foundation.text.input.TextFieldLineLimits$Companion r0 = new androidx.compose.foundation.text.input.TextFieldLineLimits$Companion
                r0.<init>()
                androidx.compose.foundation.text.input.TextFieldLineLimits.Companion.$$INSTANCE = r0
                androidx.compose.foundation.text.input.TextFieldLineLimits$MultiLine r0 = new androidx.compose.foundation.text.input.TextFieldLineLimits$MultiLine
                r1 = 3
                r2 = 0
                r3 = 0
                r0.<init>(r3, r3, r1, r2)
                androidx.compose.foundation.text.input.TextFieldLineLimits r0 = (androidx.compose.foundation.text.input.TextFieldLineLimits) r0
                androidx.compose.foundation.text.input.TextFieldLineLimits.Companion.Default = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.foundation.text.input.TextFieldLineLimits getDefault() {
                r1 = this;
                androidx.compose.foundation.text.input.TextFieldLineLimits r0 = androidx.compose.foundation.text.input.TextFieldLineLimits.Companion.Default
                return r0
        }
    }

    /* compiled from: TextFieldLineLimits.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/text/input/TextFieldLineLimits$MultiLine;", "Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "minHeightInLines", "", "maxHeightInLines", "(II)V", "getMaxHeightInLines", "()I", "getMinHeightInLines", "equals", "", "other", "", "hashCode", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class MultiLine implements androidx.compose.foundation.text.input.TextFieldLineLimits {
        public static final int $stable = 0;
        private final int maxHeightInLines;
        private final int minHeightInLines;

        static {
                return
        }

        public MultiLine() {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
        }

        public MultiLine(int r3, int r4) {
                r2 = this;
                r2.<init>()
                r2.minHeightInLines = r3
                r2.maxHeightInLines = r4
                r0 = 1
                if (r0 > r3) goto Ld
                if (r3 > r4) goto Ld
                return
            Ld:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Expected 1 ≤ minHeightInLines ≤ maxHeightInLines, were "
                r0.<init>(r1)
                java.lang.StringBuilder r3 = r0.append(r3)
                java.lang.String r0 = ", "
                java.lang.StringBuilder r3 = r3.append(r0)
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.String r3 = r3.toString()
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r3 = r3.toString()
                r4.<init>(r3)
                throw r4
        }

        public /* synthetic */ MultiLine(int r1, int r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
                r0 = this;
                r4 = r3 & 1
                if (r4 == 0) goto L5
                r1 = 1
            L5:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                r2 = 2147483647(0x7fffffff, float:NaN)
            Lc:
                r0.<init>(r1, r2)
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 != 0) goto L8
                return r1
            L8:
                java.lang.Class r2 = r4.getClass()
                java.lang.Class r3 = r5.getClass()
                if (r2 == r3) goto L13
                return r1
            L13:
                androidx.compose.foundation.text.input.TextFieldLineLimits$MultiLine r5 = (androidx.compose.foundation.text.input.TextFieldLineLimits.MultiLine) r5
                int r2 = r4.minHeightInLines
                int r3 = r5.minHeightInLines
                if (r2 == r3) goto L1c
                return r1
            L1c:
                int r2 = r4.maxHeightInLines
                int r5 = r5.maxHeightInLines
                if (r2 == r5) goto L23
                return r1
            L23:
                return r0
        }

        public final int getMaxHeightInLines() {
                r1 = this;
                int r0 = r1.maxHeightInLines
                return r0
        }

        public final int getMinHeightInLines() {
                r1 = this;
                int r0 = r1.minHeightInLines
                return r0
        }

        public int hashCode() {
                r2 = this;
                int r0 = r2.minHeightInLines
                int r0 = r0 * 31
                int r1 = r2.maxHeightInLines
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MultiLine(minHeightInLines="
                r0.<init>(r1)
                int r1 = r2.minHeightInLines
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", maxHeightInLines="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.maxHeightInLines
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: TextFieldLineLimits.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text/input/TextFieldLineLimits$SingleLine;", "Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "()V", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class SingleLine implements androidx.compose.foundation.text.input.TextFieldLineLimits {
        public static final int $stable = 0;
        public static final androidx.compose.foundation.text.input.TextFieldLineLimits.SingleLine INSTANCE = null;

        static {
                androidx.compose.foundation.text.input.TextFieldLineLimits$SingleLine r0 = new androidx.compose.foundation.text.input.TextFieldLineLimits$SingleLine
                r0.<init>()
                androidx.compose.foundation.text.input.TextFieldLineLimits.SingleLine.INSTANCE = r0
                return
        }

        private SingleLine() {
                r0 = this;
                r0.<init>()
                return
        }

        public java.lang.String toString() {
                r1 = this;
                java.lang.String r0 = "TextFieldLineLimits.SingleLine"
                return r0
        }
    }

    static {
            androidx.compose.foundation.text.input.TextFieldLineLimits$Companion r0 = androidx.compose.foundation.text.input.TextFieldLineLimits.Companion.$$INSTANCE
            androidx.compose.foundation.text.input.TextFieldLineLimits.Companion = r0
            return
    }
}
