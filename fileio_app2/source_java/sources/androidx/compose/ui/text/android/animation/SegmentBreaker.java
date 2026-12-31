package androidx.compose.ui.text.android.animation;
/* compiled from: SegmentBreaker.android.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/text/android/animation/SegmentBreaker;", "", "()V", "breakInWords", "", "", "layoutHelper", "Landroidx/compose/ui/text/android/LayoutHelper;", "breakOffsets", "segmentType", "Landroidx/compose/ui/text/android/animation/SegmentType;", "breakSegmentWithChar", "Landroidx/compose/ui/text/android/animation/Segment;", "dropSpaces", "", "breakSegmentWithDocument", "breakSegmentWithLine", "breakSegmentWithParagraph", "breakSegmentWithWord", "breakSegments", "breakWithBreakIterator", "text", "", "breaker", "Ljava/text/BreakIterator;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SegmentBreaker {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.android.animation.SegmentBreaker INSTANCE = null;

    /* compiled from: SegmentBreaker.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.text.android.animation.SegmentType[] r0 = androidx.compose.ui.text.android.animation.SegmentType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.text.android.animation.SegmentType r1 = androidx.compose.ui.text.android.animation.SegmentType.Document     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.text.android.animation.SegmentType r1 = androidx.compose.ui.text.android.animation.SegmentType.Paragraph     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.text.android.animation.SegmentType r1 = androidx.compose.ui.text.android.animation.SegmentType.Line     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.text.android.animation.SegmentType r1 = androidx.compose.ui.text.android.animation.SegmentType.Word     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.text.android.animation.SegmentType r1 = androidx.compose.ui.text.android.animation.SegmentType.Character     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.compose.ui.text.android.animation.SegmentBreaker.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            androidx.compose.ui.text.android.animation.SegmentBreaker r0 = new androidx.compose.ui.text.android.animation.SegmentBreaker
            r0.<init>()
            androidx.compose.ui.text.android.animation.SegmentBreaker.INSTANCE = r0
            return
    }

    private SegmentBreaker() {
            r0 = this;
            r0.<init>()
            return
    }

    private final java.util.List<java.lang.Integer> breakInWords(androidx.compose.ui.text.android.LayoutHelper r10) {
            r9 = this;
            android.text.Layout r0 = r10.getLayout()
            java.lang.CharSequence r0 = r0.getText()
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.text.BreakIterator r1 = java.text.BreakIterator.getLineInstance(r1)
            java.util.List r0 = r9.breakWithBreakIterator(r0, r1)
            java.util.TreeSet r1 = new java.util.TreeSet
            r1.<init>()
            int r2 = r0.size()
            r3 = 0
            r4 = r3
        L1f:
            if (r4 >= r2) goto L35
            java.lang.Object r5 = r0.get(r4)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.add(r5)
            int r4 = r4 + 1
            goto L1f
        L35:
            int r0 = r10.getParagraphCount()
            r2 = r3
        L3a:
            if (r2 >= r0) goto L60
            java.text.Bidi r4 = r10.analyzeBidi(r2)
            if (r4 != 0) goto L43
            goto L5d
        L43:
            int r5 = r10.getParagraphStart(r2)
            int r6 = r4.getRunCount()
            r7 = r3
        L4c:
            if (r7 >= r6) goto L5d
            int r8 = r4.getRunStart(r7)
            int r8 = r8 + r5
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r1.add(r8)
            int r7 = r7 + 1
            goto L4c
        L5d:
            int r2 = r2 + 1
            goto L3a
        L60:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r10 = kotlin.collections.CollectionsKt.toList(r1)
            return r10
    }

    private final java.util.List<androidx.compose.ui.text.android.animation.Segment> breakSegmentWithChar(androidx.compose.ui.text.android.LayoutHelper r21, boolean r22) {
            r20 = this;
            r0 = r21
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            androidx.compose.ui.text.android.animation.SegmentType r2 = androidx.compose.ui.text.android.animation.SegmentType.Character
            r3 = r20
            java.util.List r2 = r3.breakOffsets(r0, r2)
            int r4 = r2.size()
            if (r4 == 0) goto Lbe
            int r4 = r2.size()
            r5 = 1
            if (r4 != r5) goto L20
            goto Lbe
        L20:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List r4 = (java.util.List) r4
            r6 = 0
            java.lang.Object r7 = r2.get(r6)
            int r8 = kotlin.collections.CollectionsKt.getLastIndex(r2)
            r9 = r6
        L31:
            if (r9 >= r8) goto Lc1
            int r9 = r9 + 1
            java.lang.Object r10 = r2.get(r9)
            r11 = r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r14 = r11.intValue()
            java.lang.Number r7 = (java.lang.Number) r7
            int r13 = r7.intValue()
            android.text.Layout r7 = r21.getLayout()
            if (r22 == 0) goto L61
            int r11 = r13 + 1
            if (r14 != r11) goto L61
            java.lang.CharSequence r11 = r7.getText()
            char r11 = r11.charAt(r13)
            boolean r11 = r0.isLineEndSpace(r11)
            if (r11 == 0) goto L61
            r19 = r8
            goto Lb2
        L61:
            int r11 = androidx.compose.ui.text.android.LayoutCompat_androidKt.getLineForOffset(r7, r13, r6)
            int r12 = r7.getParagraphDirection(r11)
            r15 = -1
            if (r12 != r15) goto L6e
            r12 = r5
            goto L6f
        L6e:
            r12 = r6
        L6f:
            boolean r15 = r7.isRtlCharAt(r13)
            if (r15 != r12) goto L76
            goto L77
        L76:
            r5 = r6
        L77:
            float r5 = r0.getHorizontalPosition(r13, r5, r6)
            r16 = r7
            double r6 = (double) r5
            double r5 = java.lang.Math.ceil(r6)
            float r5 = (float) r5
            int r5 = (int) r5
            if (r15 != r12) goto L88
            r6 = 1
            goto L89
        L88:
            r6 = 0
        L89:
            r7 = 1
            float r6 = r0.getHorizontalPosition(r14, r6, r7)
            r19 = r8
            double r7 = (double) r6
            double r6 = java.lang.Math.ceil(r7)
            float r6 = (float) r6
            int r6 = (int) r6
            androidx.compose.ui.text.android.animation.Segment r7 = new androidx.compose.ui.text.android.animation.Segment
            int r15 = java.lang.Math.min(r5, r6)
            r8 = r16
            int r16 = r8.getLineTop(r11)
            int r17 = java.lang.Math.max(r5, r6)
            int r18 = r8.getLineBottom(r11)
            r12 = r7
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r1.add(r7)
        Lb2:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            r4.add(r5)
            r7 = r10
            r8 = r19
            r5 = 1
            r6 = 0
            goto L31
        Lbe:
            kotlin.collections.CollectionsKt.emptyList()
        Lc1:
            return r1
    }

    private final java.util.List<androidx.compose.ui.text.android.animation.Segment> breakSegmentWithDocument(androidx.compose.ui.text.android.LayoutHelper r9) {
            r8 = this;
            androidx.compose.ui.text.android.animation.Segment r7 = new androidx.compose.ui.text.android.animation.Segment
            android.text.Layout r0 = r9.getLayout()
            java.lang.CharSequence r0 = r0.getText()
            int r2 = r0.length()
            android.text.Layout r0 = r9.getLayout()
            int r5 = r0.getWidth()
            android.text.Layout r9 = r9.getLayout()
            int r6 = r9.getHeight()
            r1 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.List r9 = kotlin.collections.CollectionsKt.listOf(r7)
            return r9
    }

    private final java.util.List<androidx.compose.ui.text.android.animation.Segment> breakSegmentWithLine(androidx.compose.ui.text.android.LayoutHelper r13, boolean r14) {
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            android.text.Layout r1 = r13.getLayout()
            android.text.Layout r13 = r13.getLayout()
            int r13 = r13.getLineCount()
            r2 = 0
            r3 = r2
        L15:
            if (r3 >= r13) goto L56
            androidx.compose.ui.text.android.animation.Segment r11 = new androidx.compose.ui.text.android.animation.Segment
            int r5 = r1.getLineStart(r3)
            int r6 = r1.getLineEnd(r3)
            if (r14 == 0) goto L30
            float r4 = r1.getLineLeft(r3)
            double r7 = (double) r4
            double r7 = java.lang.Math.ceil(r7)
            float r4 = (float) r7
            int r4 = (int) r4
            r7 = r4
            goto L31
        L30:
            r7 = r2
        L31:
            int r8 = r1.getLineTop(r3)
            if (r14 == 0) goto L43
            float r4 = r1.getLineRight(r3)
            double r9 = (double) r4
            double r9 = java.lang.Math.ceil(r9)
            float r4 = (float) r9
            int r4 = (int) r4
            goto L47
        L43:
            int r4 = r1.getWidth()
        L47:
            r9 = r4
            int r10 = r1.getLineBottom(r3)
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r0.add(r11)
            int r3 = r3 + 1
            goto L15
        L56:
            return r0
    }

    private final java.util.List<androidx.compose.ui.text.android.animation.Segment> breakSegmentWithParagraph(androidx.compose.ui.text.android.LayoutHelper r14) {
            r13 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            android.text.Layout r1 = r14.getLayout()
            int r2 = r14.getParagraphCount()
            r3 = 0
            r4 = r3
        L11:
            if (r4 >= r2) goto L3d
            int r6 = r14.getParagraphStart(r4)
            int r7 = r14.getParagraphEnd(r4)
            int r5 = androidx.compose.ui.text.android.LayoutCompat_androidKt.getLineForOffset(r1, r6, r3)
            r8 = 1
            int r8 = androidx.compose.ui.text.android.LayoutCompat_androidKt.getLineForOffset(r1, r7, r8)
            androidx.compose.ui.text.android.animation.Segment r12 = new androidx.compose.ui.text.android.animation.Segment
            int r9 = r1.getLineTop(r5)
            int r10 = r1.getWidth()
            int r11 = r1.getLineBottom(r8)
            r8 = 0
            r5 = r12
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r0.add(r12)
            int r4 = r4 + 1
            goto L11
        L3d:
            return r0
    }

    private final java.util.List<androidx.compose.ui.text.android.animation.Segment> breakSegmentWithWord(androidx.compose.ui.text.android.LayoutHelper r21, boolean r22) {
            r20 = this;
            r0 = r21
            android.text.Layout r1 = r21.getLayout()
            android.text.TextPaint r2 = r1.getPaint()
            java.lang.String r3 = " "
            float r2 = r2.measureText(r3)
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r2 = (int) r2
            androidx.compose.ui.text.android.animation.SegmentType r3 = androidx.compose.ui.text.android.animation.SegmentType.Word
            r4 = r20
            java.util.List r3 = r4.breakOffsets(r0, r3)
            int r5 = r3.size()
            if (r5 == 0) goto Lce
            int r5 = r3.size()
            r6 = 1
            if (r5 != r6) goto L2e
            goto Lce
        L2e:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r5 = (java.util.List) r5
            r7 = 0
            java.lang.Object r8 = r3.get(r7)
            int r9 = kotlin.collections.CollectionsKt.getLastIndex(r3)
            r10 = r7
        L3f:
            if (r10 >= r9) goto Ld2
            int r10 = r10 + 1
            java.lang.Object r11 = r3.get(r10)
            r12 = r11
            java.lang.Number r12 = (java.lang.Number) r12
            int r15 = r12.intValue()
            java.lang.Number r8 = (java.lang.Number) r8
            int r14 = r8.intValue()
            int r8 = androidx.compose.ui.text.android.LayoutCompat_androidKt.getLineForOffset(r1, r14, r7)
            int r12 = r1.getParagraphDirection(r8)
            r13 = -1
            if (r12 != r13) goto L61
            r12 = r6
            goto L62
        L61:
            r12 = r7
        L62:
            boolean r13 = r1.isRtlCharAt(r14)
            if (r13 != r12) goto L69
            goto L6a
        L69:
            r6 = r7
        L6a:
            float r6 = r0.getHorizontalPosition(r14, r6, r7)
            r16 = r8
            double r7 = (double) r6
            double r6 = java.lang.Math.ceil(r7)
            float r6 = (float) r6
            int r6 = (int) r6
            if (r13 != r12) goto L7b
            r7 = 1
            goto L7c
        L7b:
            r7 = 0
        L7c:
            r8 = 1
            float r7 = r0.getHorizontalPosition(r15, r7, r8)
            r12 = r9
            double r8 = (double) r7
            double r7 = java.lang.Math.ceil(r8)
            float r7 = (float) r7
            int r7 = (int) r7
            int r8 = java.lang.Math.min(r6, r7)
            int r6 = java.lang.Math.max(r6, r7)
            if (r22 == 0) goto Lb1
            if (r15 == 0) goto Lb1
            java.lang.CharSequence r7 = r1.getText()
            int r9 = r15 + (-1)
            char r7 = r7.charAt(r9)
            r9 = 32
            if (r7 != r9) goto Lb1
            r7 = r16
            int r9 = r1.getLineEnd(r7)
            if (r9 == r15) goto Lb3
            if (r13 == 0) goto Laf
            int r8 = r8 + r2
            goto Lb3
        Laf:
            int r6 = r6 - r2
            goto Lb3
        Lb1:
            r7 = r16
        Lb3:
            r18 = r6
            r16 = r8
            androidx.compose.ui.text.android.animation.Segment r6 = new androidx.compose.ui.text.android.animation.Segment
            int r17 = r1.getLineTop(r7)
            int r19 = r1.getLineBottom(r7)
            r13 = r6
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r5.add(r6)
            r8 = r11
            r9 = r12
            r6 = 1
            r7 = 0
            goto L3f
        Lce:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        Ld2:
            return r5
    }

    private final java.util.List<java.lang.Integer> breakWithBreakIterator(java.lang.CharSequence r4, java.text.BreakIterator r5) {
            r3 = this;
            androidx.compose.ui.text.android.CharSequenceCharacterIterator r0 = new androidx.compose.ui.text.android.CharSequenceCharacterIterator
            int r1 = r4.length()
            r2 = 0
            r0.<init>(r4, r2, r1)
            r4 = 1
            java.lang.Integer[] r4 = new java.lang.Integer[r4]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r4[r2] = r1
            java.util.List r4 = kotlin.collections.CollectionsKt.mutableListOf(r4)
            java.text.CharacterIterator r0 = (java.text.CharacterIterator) r0
            r5.setText(r0)
        L1c:
            int r0 = r5.next()
            r1 = -1
            if (r0 == r1) goto L2f
            int r0 = r5.current()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.add(r0)
            goto L1c
        L2f:
            return r4
    }

    public final java.util.List<java.lang.Integer> breakOffsets(androidx.compose.ui.text.android.LayoutHelper r6, androidx.compose.ui.text.android.animation.SegmentType r7) {
            r5 = this;
            android.text.Layout r0 = r6.getLayout()
            java.lang.CharSequence r1 = r0.getText()
            int[] r2 = androidx.compose.ui.text.android.animation.SegmentBreaker.WhenMappings.$EnumSwitchMapping$0
            int r7 = r7.ordinal()
            r7 = r2[r7]
            r2 = 2
            r3 = 1
            r4 = 0
            if (r7 == r3) goto L7a
            if (r7 == r2) goto L58
            r2 = 3
            if (r7 == r2) goto L38
            r0 = 4
            if (r7 == r0) goto L33
            r6 = 5
            if (r7 != r6) goto L2d
            java.util.Locale r6 = java.util.Locale.getDefault()
            java.text.BreakIterator r6 = java.text.BreakIterator.getCharacterInstance(r6)
            java.util.List r6 = r5.breakWithBreakIterator(r1, r6)
            goto L90
        L2d:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L33:
            java.util.List r6 = r5.breakInWords(r6)
            goto L90
        L38:
            java.lang.Integer[] r6 = new java.lang.Integer[r3]
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            r6[r4] = r7
            java.util.List r6 = kotlin.collections.CollectionsKt.mutableListOf(r6)
            int r7 = r0.getLineCount()
        L48:
            if (r4 >= r7) goto L90
            int r1 = r0.getLineEnd(r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r6.add(r1)
            int r4 = r4 + 1
            goto L48
        L58:
            java.lang.Integer[] r7 = new java.lang.Integer[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r7[r4] = r0
            java.util.List r7 = kotlin.collections.CollectionsKt.mutableListOf(r7)
            int r0 = r6.getParagraphCount()
        L68:
            if (r4 >= r0) goto L78
            int r1 = r6.getParagraphEnd(r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r7.add(r1)
            int r4 = r4 + 1
            goto L68
        L78:
            r6 = r7
            goto L90
        L7a:
            java.lang.Integer[] r6 = new java.lang.Integer[r2]
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            r6[r4] = r7
            int r7 = r1.length()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r3] = r7
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r6)
        L90:
            return r6
    }

    public final java.util.List<androidx.compose.ui.text.android.animation.Segment> breakSegments(androidx.compose.ui.text.android.LayoutHelper r2, androidx.compose.ui.text.android.animation.SegmentType r3, boolean r4) {
            r1 = this;
            int[] r0 = androidx.compose.ui.text.android.animation.SegmentBreaker.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            if (r3 == r0) goto L31
            r0 = 2
            if (r3 == r0) goto L2c
            r0 = 3
            if (r3 == r0) goto L27
            r0 = 4
            if (r3 == r0) goto L22
            r0 = 5
            if (r3 != r0) goto L1c
            java.util.List r2 = r1.breakSegmentWithChar(r2, r4)
            goto L35
        L1c:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
        L22:
            java.util.List r2 = r1.breakSegmentWithWord(r2, r4)
            goto L35
        L27:
            java.util.List r2 = r1.breakSegmentWithLine(r2, r4)
            goto L35
        L2c:
            java.util.List r2 = r1.breakSegmentWithParagraph(r2)
            goto L35
        L31:
            java.util.List r2 = r1.breakSegmentWithDocument(r2)
        L35:
            return r2
    }
}
