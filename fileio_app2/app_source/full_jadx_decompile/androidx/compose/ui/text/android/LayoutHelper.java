package androidx.compose.ui.text.android;
/* compiled from: LayoutHelper.android.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\f\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001/B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\rJ\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u001e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001aJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\rH\u0000¢\u0006\u0004\b\"\u0010#J\u000e\u0010$\u001a\u00020\r2\u0006\u0010!\u001a\u00020\rJ\u0010\u0010%\u001a\u00020\r2\b\b\u0001\u0010\u0015\u001a\u00020\rJ\u001a\u0010&\u001a\u00020\r2\b\b\u0001\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u001aJ\u0010\u0010'\u001a\u00020\r2\b\b\u0001\u0010\u0015\u001a\u00020\rJ\u000e\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020*J\u0010\u0010+\u001a\u00020\u001a2\b\b\u0001\u0010\u0015\u001a\u00020\rJ\u0018\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Landroidx/compose/ui/text/android/LayoutHelper;", "", "layout", "Landroid/text/Layout;", "(Landroid/text/Layout;)V", "bidiProcessedParagraphs", "", "getLayout", "()Landroid/text/Layout;", "paragraphBidi", "", "Ljava/text/Bidi;", "paragraphCount", "", "getParagraphCount", "()I", "paragraphEnds", "", "tmpBuffer", "", "analyzeBidi", "paragraphIndex", "getDownstreamHorizontal", "", "offset", "primary", "", "getHorizontalPosition", "usePrimaryDirection", "upstream", "getLineBidiRuns", "", "Landroidx/compose/ui/text/android/LayoutHelper$BidiRun;", "lineIndex", "getLineBidiRuns$ui_text_release", "(I)[Landroidx/compose/ui/text/android/LayoutHelper$BidiRun;", "getLineVisibleEnd", "getParagraphEnd", "getParagraphForOffset", "getParagraphStart", "isLineEndSpace", "c", "", "isRtlParagraph", "lineEndToVisibleEnd", "lineEnd", "lineStart", "BidiRun", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutHelper {
    public static final int $stable = 8;
    private final boolean[] bidiProcessedParagraphs;
    private final android.text.Layout layout;
    private final java.util.List<java.text.Bidi> paragraphBidi;
    private final int paragraphCount;
    private final java.util.List<java.lang.Integer> paragraphEnds;
    private char[] tmpBuffer;

    /* compiled from: LayoutHelper.android.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/text/android/LayoutHelper$BidiRun;", "", "start", "", "end", "isRtl", "", "(IIZ)V", "getEnd", "()I", "()Z", "getStart", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class BidiRun {
        public static final int $stable = 0;
        private final int end;
        private final boolean isRtl;
        private final int start;

        static {
                return
        }

        public BidiRun(int r1, int r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.start = r1
                r0.end = r2
                r0.isRtl = r3
                return
        }

        public static /* synthetic */ androidx.compose.ui.text.android.LayoutHelper.BidiRun copy$default(androidx.compose.ui.text.android.LayoutHelper.BidiRun r0, int r1, int r2, boolean r3, int r4, java.lang.Object r5) {
                r5 = r4 & 1
                if (r5 == 0) goto L6
                int r1 = r0.start
            L6:
                r5 = r4 & 2
                if (r5 == 0) goto Lc
                int r2 = r0.end
            Lc:
                r4 = r4 & 4
                if (r4 == 0) goto L12
                boolean r3 = r0.isRtl
            L12:
                androidx.compose.ui.text.android.LayoutHelper$BidiRun r0 = r0.copy(r1, r2, r3)
                return r0
        }

        public final int component1() {
                r1 = this;
                int r0 = r1.start
                return r0
        }

        public final int component2() {
                r1 = this;
                int r0 = r1.end
                return r0
        }

        public final boolean component3() {
                r1 = this;
                boolean r0 = r1.isRtl
                return r0
        }

        public final androidx.compose.ui.text.android.LayoutHelper.BidiRun copy(int r2, int r3, boolean r4) {
                r1 = this;
                androidx.compose.ui.text.android.LayoutHelper$BidiRun r0 = new androidx.compose.ui.text.android.LayoutHelper$BidiRun
                r0.<init>(r2, r3, r4)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.text.android.LayoutHelper.BidiRun
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.text.android.LayoutHelper$BidiRun r5 = (androidx.compose.ui.text.android.LayoutHelper.BidiRun) r5
                int r1 = r4.start
                int r3 = r5.start
                if (r1 == r3) goto L13
                return r2
            L13:
                int r1 = r4.end
                int r3 = r5.end
                if (r1 == r3) goto L1a
                return r2
            L1a:
                boolean r1 = r4.isRtl
                boolean r5 = r5.isRtl
                if (r1 == r5) goto L21
                return r2
            L21:
                return r0
        }

        public final int getEnd() {
                r1 = this;
                int r0 = r1.end
                return r0
        }

        public final int getStart() {
                r1 = this;
                int r0 = r1.start
                return r0
        }

        public int hashCode() {
                r2 = this;
                int r0 = r2.start
                int r0 = java.lang.Integer.hashCode(r0)
                int r0 = r0 * 31
                int r1 = r2.end
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.isRtl
                int r1 = java.lang.Boolean.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public final boolean isRtl() {
                r1 = this;
                boolean r0 = r1.isRtl
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "BidiRun(start="
                r0.<init>(r1)
                int r1 = r2.start
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", end="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.end
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", isRtl="
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r2.isRtl
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            return
    }

    public LayoutHelper(android.text.Layout r8) {
            r7 = this;
            r7.<init>()
            r7.layout = r8
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.List r8 = (java.util.List) r8
            r0 = 0
            r3 = r0
        Le:
            android.text.Layout r1 = r7.layout
            java.lang.CharSequence r1 = r1.getText()
            r5 = 4
            r6 = 0
            r2 = 10
            r4 = 0
            int r1 = kotlin.text.StringsKt.indexOf$default(r1, r2, r3, r4, r5, r6)
            if (r1 >= 0) goto L2a
            android.text.Layout r1 = r7.layout
            java.lang.CharSequence r1 = r1.getText()
            int r1 = r1.length()
            goto L2c
        L2a:
            int r1 = r1 + 1
        L2c:
            r3 = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r8.add(r1)
            android.text.Layout r1 = r7.layout
            java.lang.CharSequence r1 = r1.getText()
            int r1 = r1.length()
            if (r3 < r1) goto Le
            r7.paragraphEnds = r8
            int r8 = r8.size()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r8)
        L4b:
            if (r0 >= r8) goto L54
            r2 = 0
            r1.add(r2)
            int r0 = r0 + 1
            goto L4b
        L54:
            java.util.List r1 = (java.util.List) r1
            r7.paragraphBidi = r1
            java.util.List<java.lang.Integer> r8 = r7.paragraphEnds
            int r8 = r8.size()
            boolean[] r8 = new boolean[r8]
            r7.bidiProcessedParagraphs = r8
            java.util.List<java.lang.Integer> r8 = r7.paragraphEnds
            int r8 = r8.size()
            r7.paragraphCount = r8
            return
    }

    private final float getDownstreamHorizontal(int r3, boolean r4) {
            r2 = this;
            android.text.Layout r0 = r2.layout
            int r0 = r0.getLineForOffset(r3)
            android.text.Layout r1 = r2.layout
            int r0 = r1.getLineEnd(r0)
            int r3 = kotlin.ranges.RangesKt.coerceAtMost(r3, r0)
            if (r4 == 0) goto L19
            android.text.Layout r4 = r2.layout
            float r3 = r4.getPrimaryHorizontal(r3)
            goto L1f
        L19:
            android.text.Layout r4 = r2.layout
            float r3 = r4.getSecondaryHorizontal(r3)
        L1f:
            return r3
    }

    public static /* synthetic */ int getParagraphForOffset$default(androidx.compose.ui.text.android.LayoutHelper r0, int r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            int r0 = r0.getParagraphForOffset(r1, r2)
            return r0
    }

    private final int lineEndToVisibleEnd(int r3, int r4) {
            r2 = this;
        L0:
            if (r3 <= r4) goto L17
            android.text.Layout r0 = r2.layout
            java.lang.CharSequence r0 = r0.getText()
            int r1 = r3 + (-1)
            char r0 = r0.charAt(r1)
            boolean r0 = r2.isLineEndSpace(r0)
            if (r0 == 0) goto L17
            int r3 = r3 + (-1)
            goto L0
        L17:
            return r3
    }

    public final java.text.Bidi analyzeBidi(int r12) {
            r11 = this;
            boolean[] r0 = r11.bidiProcessedParagraphs
            boolean r0 = r0[r12]
            if (r0 == 0) goto Lf
            java.util.List<java.text.Bidi> r0 = r11.paragraphBidi
            java.lang.Object r12 = r0.get(r12)
            java.text.Bidi r12 = (java.text.Bidi) r12
            return r12
        Lf:
            r0 = 0
            if (r12 != 0) goto L14
            r1 = r0
            goto L22
        L14:
            java.util.List<java.lang.Integer> r1 = r11.paragraphEnds
            int r2 = r12 + (-1)
            java.lang.Object r1 = r1.get(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
        L22:
            java.util.List<java.lang.Integer> r2 = r11.paragraphEnds
            java.lang.Object r2 = r2.get(r12)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r8 = r2 - r1
            char[] r3 = r11.tmpBuffer
            if (r3 == 0) goto L37
            int r4 = r3.length
            if (r4 >= r8) goto L39
        L37:
            char[] r3 = new char[r8]
        L39:
            r10 = r3
            android.text.Layout r3 = r11.layout
            java.lang.CharSequence r3 = r3.getText()
            android.text.TextUtils.getChars(r3, r1, r2, r10, r0)
            boolean r0 = java.text.Bidi.requiresBidi(r10, r0, r8)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5f
            boolean r9 = r11.isRtlParagraph(r12)
            java.text.Bidi r0 = new java.text.Bidi
            r6 = 0
            r7 = 0
            r5 = 0
            r3 = r0
            r4 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9)
            int r3 = r0.getRunCount()
            if (r3 != r2) goto L60
        L5f:
            r0 = r1
        L60:
            java.util.List<java.text.Bidi> r3 = r11.paragraphBidi
            r3.set(r12, r0)
            boolean[] r3 = r11.bidiProcessedParagraphs
            r3[r12] = r2
            if (r0 == 0) goto L72
            char[] r12 = r11.tmpBuffer
            if (r10 != r12) goto L71
            r10 = r1
            goto L72
        L71:
            r10 = r12
        L72:
            r11.tmpBuffer = r10
            return r0
    }

    public final float getHorizontalPosition(int r17, boolean r18, boolean r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            if (r2 != 0) goto Ld
            float r1 = r16.getDownstreamHorizontal(r17, r18)
            return r1
        Ld:
            android.text.Layout r3 = r0.layout
            int r3 = androidx.compose.ui.text.android.LayoutCompat_androidKt.getLineForOffset(r3, r1, r2)
            android.text.Layout r4 = r0.layout
            int r4 = r4.getLineStart(r3)
            android.text.Layout r5 = r0.layout
            int r5 = r5.getLineEnd(r3)
            if (r1 == r4) goto L28
            if (r1 == r5) goto L28
            float r1 = r16.getDownstreamHorizontal(r17, r18)
            return r1
        L28:
            if (r1 == 0) goto L188
            android.text.Layout r6 = r0.layout
            java.lang.CharSequence r6 = r6.getText()
            int r6 = r6.length()
            if (r1 != r6) goto L38
            goto L188
        L38:
            int r2 = r0.getParagraphForOffset(r1, r2)
            boolean r6 = r0.isRtlParagraph(r2)
            int r5 = r0.lineEndToVisibleEnd(r5, r4)
            int r7 = r0.getParagraphStart(r2)
            int r8 = r4 - r7
            int r7 = r5 - r7
            java.text.Bidi r2 = r0.analyzeBidi(r2)
            if (r2 == 0) goto L57
            java.text.Bidi r2 = r2.createLineBidi(r8, r7)
            goto L58
        L57:
            r2 = 0
        L58:
            r7 = 0
            r8 = 1
            if (r2 == 0) goto L164
            int r9 = r2.getRunCount()
            if (r9 != r8) goto L64
            goto L164
        L64:
            int r9 = r2.getRunCount()
            androidx.compose.ui.text.android.LayoutHelper$BidiRun[] r10 = new androidx.compose.ui.text.android.LayoutHelper.BidiRun[r9]
            r11 = r7
        L6b:
            if (r11 >= r9) goto L8c
            androidx.compose.ui.text.android.LayoutHelper$BidiRun r12 = new androidx.compose.ui.text.android.LayoutHelper$BidiRun
            int r13 = r2.getRunStart(r11)
            int r13 = r13 + r4
            int r14 = r2.getRunLimit(r11)
            int r14 = r14 + r4
            int r15 = r2.getRunLevel(r11)
            int r15 = r15 % 2
            if (r15 != r8) goto L83
            r15 = r8
            goto L84
        L83:
            r15 = r7
        L84:
            r12.<init>(r13, r14, r15)
            r10[r11] = r12
            int r11 = r11 + 1
            goto L6b
        L8c:
            int r11 = r2.getRunCount()
            byte[] r12 = new byte[r11]
            r13 = r7
        L93:
            if (r13 >= r11) goto L9f
            int r14 = r2.getRunLevel(r13)
            byte r14 = (byte) r14
            r12[r13] = r14
            int r13 = r13 + 1
            goto L93
        L9f:
            java.text.Bidi.reorderVisually(r12, r7, r10, r7, r9)
            r2 = -1
            if (r1 != r4) goto L101
            r4 = r7
        La6:
            if (r4 >= r9) goto Lba
            r5 = r10[r4]
            int r5 = r5.getStart()
            if (r5 != r1) goto Lb2
            r5 = r8
            goto Lb3
        Lb2:
            r5 = r7
        Lb3:
            if (r5 == 0) goto Lb7
            r2 = r4
            goto Lba
        Lb7:
            int r4 = r4 + 1
            goto La6
        Lba:
            r1 = r10[r2]
            if (r18 != 0) goto Lc4
            boolean r1 = r1.isRtl()
            if (r6 != r1) goto Lc9
        Lc4:
            if (r6 != 0) goto Lc8
            r6 = r8
            goto Lc9
        Lc8:
            r6 = r7
        Lc9:
            if (r2 != 0) goto Ld4
            if (r6 == 0) goto Ld4
            android.text.Layout r1 = r0.layout
            float r1 = r1.getLineLeft(r3)
            return r1
        Ld4:
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r10)
            if (r2 != r1) goto Le3
            if (r6 != 0) goto Le3
            android.text.Layout r1 = r0.layout
            float r1 = r1.getLineRight(r3)
            return r1
        Le3:
            if (r6 == 0) goto Lf3
            android.text.Layout r1 = r0.layout
            int r2 = r2 - r8
            r2 = r10[r2]
            int r2 = r2.getStart()
            float r1 = r1.getPrimaryHorizontal(r2)
            return r1
        Lf3:
            android.text.Layout r1 = r0.layout
            int r2 = r2 + r8
            r2 = r10[r2]
            int r2 = r2.getStart()
            float r1 = r1.getPrimaryHorizontal(r2)
            return r1
        L101:
            if (r1 <= r5) goto L107
            int r1 = r0.lineEndToVisibleEnd(r1, r4)
        L107:
            r4 = r7
        L108:
            if (r4 >= r9) goto L11c
            r5 = r10[r4]
            int r5 = r5.getEnd()
            if (r5 != r1) goto L114
            r5 = r8
            goto L115
        L114:
            r5 = r7
        L115:
            if (r5 == 0) goto L119
            r2 = r4
            goto L11c
        L119:
            int r4 = r4 + 1
            goto L108
        L11c:
            r1 = r10[r2]
            if (r18 != 0) goto L12c
            boolean r1 = r1.isRtl()
            if (r6 != r1) goto L127
            goto L12c
        L127:
            if (r6 != 0) goto L12b
            r6 = r8
            goto L12c
        L12b:
            r6 = r7
        L12c:
            if (r2 != 0) goto L137
            if (r6 == 0) goto L137
            android.text.Layout r1 = r0.layout
            float r1 = r1.getLineLeft(r3)
            return r1
        L137:
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r10)
            if (r2 != r1) goto L146
            if (r6 != 0) goto L146
            android.text.Layout r1 = r0.layout
            float r1 = r1.getLineRight(r3)
            return r1
        L146:
            if (r6 == 0) goto L156
            android.text.Layout r1 = r0.layout
            int r2 = r2 - r8
            r2 = r10[r2]
            int r2 = r2.getEnd()
            float r1 = r1.getPrimaryHorizontal(r2)
            return r1
        L156:
            android.text.Layout r1 = r0.layout
            int r2 = r2 + r8
            r2 = r10[r2]
            int r2 = r2.getEnd()
            float r1 = r1.getPrimaryHorizontal(r2)
            return r1
        L164:
            android.text.Layout r2 = r0.layout
            boolean r2 = r2.isRtlCharAt(r4)
            if (r18 != 0) goto L16e
            if (r6 != r2) goto L173
        L16e:
            if (r6 != 0) goto L172
            r6 = r8
            goto L173
        L172:
            r6 = r7
        L173:
            if (r1 != r4) goto L177
            r7 = r6
            goto L17a
        L177:
            if (r6 != 0) goto L17a
            r7 = r8
        L17a:
            android.text.Layout r1 = r0.layout
            if (r7 == 0) goto L183
            float r1 = r1.getLineLeft(r3)
            goto L187
        L183:
            float r1 = r1.getLineRight(r3)
        L187:
            return r1
        L188:
            float r1 = r16.getDownstreamHorizontal(r17, r18)
            return r1
    }

    public final android.text.Layout getLayout() {
            r1 = this;
            android.text.Layout r0 = r1.layout
            return r0
    }

    public final androidx.compose.ui.text.android.LayoutHelper.BidiRun[] getLineBidiRuns$ui_text_release(int r12) {
            r11 = this;
            android.text.Layout r0 = r11.layout
            int r0 = r0.getLineStart(r12)
            android.text.Layout r1 = r11.layout
            int r12 = r1.getLineEnd(r12)
            r1 = 0
            r2 = 0
            r3 = 2
            int r1 = getParagraphForOffset$default(r11, r0, r2, r3, r1)
            int r4 = r11.getParagraphStart(r1)
            int r5 = r0 - r4
            int r4 = r12 - r4
            java.text.Bidi r1 = r11.analyzeBidi(r1)
            r6 = 1
            if (r1 == 0) goto L51
            java.text.Bidi r1 = r1.createLineBidi(r5, r4)
            if (r1 != 0) goto L29
            goto L51
        L29:
            int r12 = r1.getRunCount()
            androidx.compose.ui.text.android.LayoutHelper$BidiRun[] r4 = new androidx.compose.ui.text.android.LayoutHelper.BidiRun[r12]
            r5 = r2
        L30:
            if (r5 >= r12) goto L50
            androidx.compose.ui.text.android.LayoutHelper$BidiRun r7 = new androidx.compose.ui.text.android.LayoutHelper$BidiRun
            int r8 = r1.getRunStart(r5)
            int r8 = r8 + r0
            int r9 = r1.getRunLimit(r5)
            int r9 = r9 + r0
            int r10 = r1.getRunLevel(r5)
            int r10 = r10 % r3
            if (r10 != r6) goto L47
            r10 = r6
            goto L48
        L47:
            r10 = r2
        L48:
            r7.<init>(r8, r9, r10)
            r4[r5] = r7
            int r5 = r5 + 1
            goto L30
        L50:
            return r4
        L51:
            androidx.compose.ui.text.android.LayoutHelper$BidiRun[] r1 = new androidx.compose.ui.text.android.LayoutHelper.BidiRun[r6]
            androidx.compose.ui.text.android.LayoutHelper$BidiRun r3 = new androidx.compose.ui.text.android.LayoutHelper$BidiRun
            android.text.Layout r4 = r11.layout
            boolean r4 = r4.isRtlCharAt(r0)
            r3.<init>(r0, r12, r4)
            r1[r2] = r3
            return r1
    }

    public final int getLineVisibleEnd(int r3) {
            r2 = this;
            android.text.Layout r0 = r2.layout
            int r0 = r0.getLineEnd(r3)
            android.text.Layout r1 = r2.layout
            int r3 = r1.getLineStart(r3)
            int r3 = r2.lineEndToVisibleEnd(r0, r3)
            return r3
    }

    public final int getParagraphCount() {
            r1 = this;
            int r0 = r1.paragraphCount
            return r0
    }

    public final int getParagraphEnd(int r2) {
            r1 = this;
            java.util.List<java.lang.Integer> r0 = r1.paragraphEnds
            java.lang.Object r2 = r0.get(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            return r2
    }

    public final int getParagraphForOffset(int r7, boolean r8) {
            r6 = this;
            java.util.List<java.lang.Integer> r0 = r6.paragraphEnds
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            int r0 = kotlin.collections.CollectionsKt.binarySearch$default(r0, r1, r2, r3, r4, r5)
            if (r0 >= 0) goto L16
            int r0 = r0 + 1
            int r0 = -r0
            goto L18
        L16:
            int r0 = r0 + 1
        L18:
            if (r8 == 0) goto L2d
            if (r0 <= 0) goto L2d
            java.util.List<java.lang.Integer> r8 = r6.paragraphEnds
            int r1 = r0 + (-1)
            java.lang.Object r8 = r8.get(r1)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            if (r7 != r8) goto L2d
            return r1
        L2d:
            return r0
    }

    public final int getParagraphStart(int r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r2 = 0
            goto L12
        L4:
            java.util.List<java.lang.Integer> r0 = r1.paragraphEnds
            int r2 = r2 + (-1)
            java.lang.Object r2 = r0.get(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
        L12:
            return r2
    }

    public final boolean isLineEndSpace(char r2) {
            r1 = this;
            r0 = 32
            if (r2 == r0) goto L2b
            r0 = 10
            if (r2 == r0) goto L2b
            r0 = 5760(0x1680, float:8.071E-42)
            if (r2 == r0) goto L2b
            r0 = 8192(0x2000, float:1.148E-41)
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r2, r0)
            if (r0 < 0) goto L20
            r0 = 8202(0x200a, float:1.1493E-41)
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r2, r0)
            if (r0 > 0) goto L20
            r0 = 8199(0x2007, float:1.1489E-41)
            if (r2 != r0) goto L2b
        L20:
            r0 = 8287(0x205f, float:1.1613E-41)
            if (r2 == r0) goto L2b
            r0 = 12288(0x3000, float:1.7219E-41)
            if (r2 != r0) goto L29
            goto L2b
        L29:
            r2 = 0
            goto L2c
        L2b:
            r2 = 1
        L2c:
            return r2
    }

    public final boolean isRtlParagraph(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.layout
            int r2 = r1.getParagraphStart(r2)
            int r2 = r0.getLineForOffset(r2)
            android.text.Layout r0 = r1.layout
            int r2 = r0.getParagraphDirection(r2)
            r0 = -1
            if (r2 != r0) goto L15
            r2 = 1
            goto L16
        L15:
            r2 = 0
        L16:
            return r2
    }
}
