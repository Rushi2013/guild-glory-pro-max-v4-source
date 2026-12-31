package androidx.compose.foundation.text.input;
/* compiled from: TextFieldCharSequence.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0001J\u0013\u0010\u001a\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\u0011\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000fH\u0096\u0002J\b\u0010\u001f\u001a\u00020\u000fH\u0016J\u0006\u0010 \u001a\u00020\u0018J\u0018\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000fH\u0016J&\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000fJ\b\u0010+\u001a\u00020,H\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006-"}, d2 = {"Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "", "text", "selection", "Landroidx/compose/ui/text/TextRange;", "composition", "highlight", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/input/TextHighlightType;", "(Ljava/lang/CharSequence;JLandroidx/compose/ui/text/TextRange;Lkotlin/Pair;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getComposition-MzsxiRA", "()Landroidx/compose/ui/text/TextRange;", "getHighlight", "()Lkotlin/Pair;", "length", "", "getLength", "()I", "getSelection-d9O1mEE", "()J", "J", "getText", "()Ljava/lang/CharSequence;", "contentEquals", "", "other", "equals", "", "get", "", "index", "hashCode", "shouldShowSelection", "subSequence", "startIndex", "endIndex", "toCharArray", "", "destination", "", "destinationOffset", "sourceStartIndex", "sourceEndIndex", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldCharSequence implements java.lang.CharSequence {
    public static final int $stable = 8;
    private final androidx.compose.ui.text.TextRange composition;
    private final kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> highlight;
    private final long selection;
    private final java.lang.CharSequence text;

    static {
            return
    }

    private TextFieldCharSequence(java.lang.CharSequence r3, long r4, androidx.compose.ui.text.TextRange r6, kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> r7) {
            r2 = this;
            r2.<init>()
            boolean r0 = r3 instanceof androidx.compose.foundation.text.input.TextFieldCharSequence
            if (r0 == 0) goto Ld
            r0 = r3
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = (androidx.compose.foundation.text.input.TextFieldCharSequence) r0
            java.lang.CharSequence r0 = r0.text
            goto Le
        Ld:
            r0 = r3
        Le:
            r2.text = r0
            int r0 = r3.length()
            r1 = 0
            long r4 = androidx.compose.ui.text.TextRangeKt.m5790coerceIn8ffj60Q(r4, r1, r0)
            r2.selection = r4
            r4 = 0
            if (r6 == 0) goto L2f
            long r5 = r6.m5788unboximpl()
            int r0 = r3.length()
            long r5 = androidx.compose.ui.text.TextRangeKt.m5790coerceIn8ffj60Q(r5, r1, r0)
            androidx.compose.ui.text.TextRange r5 = androidx.compose.ui.text.TextRange.m5772boximpl(r5)
            goto L30
        L2f:
            r5 = r4
        L30:
            r2.composition = r5
            if (r7 == 0) goto L4f
            java.lang.Object r5 = r7.getSecond()
            androidx.compose.ui.text.TextRange r5 = (androidx.compose.ui.text.TextRange) r5
            long r5 = r5.m5788unboximpl()
            int r3 = r3.length()
            long r5 = androidx.compose.ui.text.TextRangeKt.m5790coerceIn8ffj60Q(r5, r1, r3)
            androidx.compose.ui.text.TextRange r3 = androidx.compose.ui.text.TextRange.m5772boximpl(r5)
            r5 = 1
            kotlin.Pair r4 = kotlin.Pair.copy$default(r7, r4, r3, r5, r4)
        L4f:
            r2.highlight = r4
            return
    }

    public /* synthetic */ TextFieldCharSequence(java.lang.CharSequence r8, long r9, androidx.compose.ui.text.TextRange r11, kotlin.Pair r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 1
            if (r14 == 0) goto L8
            java.lang.String r8 = ""
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
        L8:
            r1 = r8
            r8 = r13 & 2
            if (r8 == 0) goto L13
            androidx.compose.ui.text.TextRange$Companion r8 = androidx.compose.ui.text.TextRange.Companion
            long r9 = r8.m5789getZerod9O1mEE()
        L13:
            r2 = r9
            r8 = r13 & 4
            r9 = 0
            if (r8 == 0) goto L1b
            r4 = r9
            goto L1c
        L1b:
            r4 = r11
        L1c:
            r8 = r13 & 8
            if (r8 == 0) goto L22
            r5 = r9
            goto L23
        L22:
            r5 = r12
        L23:
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r4, r5, r6)
            return
    }

    public /* synthetic */ TextFieldCharSequence(java.lang.CharSequence r1, long r2, androidx.compose.ui.text.TextRange r4, kotlin.Pair r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r4, r5)
            return
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int r1) {
            r0 = this;
            char r1 = r0.get(r1)
            return r1
    }

    public final boolean contentEquals(java.lang.CharSequence r2) {
            r1 = this;
            java.lang.CharSequence r0 = r1.text
            boolean r2 = kotlin.text.StringsKt.contentEquals(r0, r2)
            return r2
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r6.getClass()
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L13
            return r1
        L13:
            androidx.compose.foundation.text.input.TextFieldCharSequence r7 = (androidx.compose.foundation.text.input.TextFieldCharSequence) r7
            long r2 = r6.selection
            long r4 = r7.selection
            boolean r2 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r2, r4)
            if (r2 != 0) goto L20
            return r1
        L20:
            androidx.compose.ui.text.TextRange r2 = r6.composition
            androidx.compose.ui.text.TextRange r3 = r7.composition
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L2b
            return r1
        L2b:
            kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> r2 = r6.highlight
            kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> r3 = r7.highlight
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L36
            return r1
        L36:
            java.lang.CharSequence r7 = r7.text
            boolean r7 = r6.contentEquals(r7)
            if (r7 != 0) goto L3f
            return r1
        L3f:
            return r0
    }

    public char get(int r2) {
            r1 = this;
            java.lang.CharSequence r0 = r1.text
            char r2 = r0.charAt(r2)
            return r2
    }

    /* renamed from: getComposition-MzsxiRA  reason: not valid java name */
    public final androidx.compose.ui.text.TextRange m1107getCompositionMzsxiRA() {
            r1 = this;
            androidx.compose.ui.text.TextRange r0 = r1.composition
            return r0
    }

    public final kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> getHighlight() {
            r1 = this;
            kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> r0 = r1.highlight
            return r0
    }

    public int getLength() {
            r1 = this;
            java.lang.CharSequence r0 = r1.text
            int r0 = r0.length()
            return r0
    }

    /* renamed from: getSelection-d9O1mEE  reason: not valid java name */
    public final long m1108getSelectiond9O1mEE() {
            r2 = this;
            long r0 = r2.selection
            return r0
    }

    public final java.lang.CharSequence getText() {
            r1 = this;
            java.lang.CharSequence r0 = r1.text
            return r0
    }

    public int hashCode() {
            r5 = this;
            java.lang.CharSequence r0 = r5.text
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r5.selection
            int r1 = androidx.compose.ui.text.TextRange.m5785hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextRange r1 = r5.composition
            r2 = 0
            if (r1 == 0) goto L1f
            long r3 = r1.m5788unboximpl()
            int r1 = androidx.compose.ui.text.TextRange.m5785hashCodeimpl(r3)
            goto L20
        L1f:
            r1 = r2
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> r1 = r5.highlight
            if (r1 == 0) goto L2b
            int r2 = r1.hashCode()
        L2b:
            int r0 = r0 + r2
            return r0
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
            r1 = this;
            int r0 = r1.getLength()
            return r0
    }

    public final boolean shouldShowSelection() {
            r1 = this;
            kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> r0 = r1.highlight
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // java.lang.CharSequence
    public java.lang.CharSequence subSequence(int r2, int r3) {
            r1 = this;
            java.lang.CharSequence r0 = r1.text
            java.lang.CharSequence r2 = r0.subSequence(r2, r3)
            return r2
    }

    public final void toCharArray(char[] r2, int r3, int r4, int r5) {
            r1 = this;
            java.lang.CharSequence r0 = r1.text
            androidx.compose.foundation.text.input.internal.ToCharArray_androidKt.toCharArray(r0, r2, r3, r4, r5)
            return
    }

    @Override // java.lang.CharSequence
    public java.lang.String toString() {
            r1 = this;
            java.lang.CharSequence r0 = r1.text
            java.lang.String r0 = r0.toString()
            return r0
    }
}
