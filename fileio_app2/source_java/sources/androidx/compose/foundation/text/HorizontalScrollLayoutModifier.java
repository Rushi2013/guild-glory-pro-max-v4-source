package androidx.compose.foundation.text;
/* compiled from: TextFieldScroll.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J&\u0010 \u001a\u00020!*\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016ø\u0001\u0000¢\u0006\u0004\b'\u0010(R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"Landroidx/compose/foundation/text/HorizontalScrollLayoutModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "scrollerPosition", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "cursorOffset", "", "transformedText", "Landroidx/compose/ui/text/input/TransformedText;", "textLayoutResultProvider", "Lkotlin/Function0;", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "(Landroidx/compose/foundation/text/TextFieldScrollerPosition;ILandroidx/compose/ui/text/input/TransformedText;Lkotlin/jvm/functions/Function0;)V", "getCursorOffset", "()I", "getScrollerPosition", "()Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "getTextLayoutResultProvider", "()Lkotlin/jvm/functions/Function0;", "getTransformedText", "()Landroidx/compose/ui/text/input/TransformedText;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class HorizontalScrollLayoutModifier implements androidx.compose.ui.layout.LayoutModifier {
    private final int cursorOffset;
    private final androidx.compose.foundation.text.TextFieldScrollerPosition scrollerPosition;
    private final kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> textLayoutResultProvider;
    private final androidx.compose.ui.text.input.TransformedText transformedText;

    public HorizontalScrollLayoutModifier(androidx.compose.foundation.text.TextFieldScrollerPosition r1, int r2, androidx.compose.ui.text.input.TransformedText r3, kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> r4) {
            r0 = this;
            r0.<init>()
            r0.scrollerPosition = r1
            r0.cursorOffset = r2
            r0.transformedText = r3
            r0.textLayoutResultProvider = r4
            return
    }

    public static /* synthetic */ androidx.compose.foundation.text.HorizontalScrollLayoutModifier copy$default(androidx.compose.foundation.text.HorizontalScrollLayoutModifier r0, androidx.compose.foundation.text.TextFieldScrollerPosition r1, int r2, androidx.compose.ui.text.input.TransformedText r3, kotlin.jvm.functions.Function0 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            androidx.compose.foundation.text.TextFieldScrollerPosition r1 = r0.scrollerPosition
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            int r2 = r0.cursorOffset
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            androidx.compose.ui.text.input.TransformedText r3 = r0.transformedText
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> r4 = r0.textLayoutResultProvider
        L18:
            androidx.compose.foundation.text.HorizontalScrollLayoutModifier r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final androidx.compose.foundation.text.TextFieldScrollerPosition component1() {
            r1 = this;
            androidx.compose.foundation.text.TextFieldScrollerPosition r0 = r1.scrollerPosition
            return r0
    }

    public final int component2() {
            r1 = this;
            int r0 = r1.cursorOffset
            return r0
    }

    public final androidx.compose.ui.text.input.TransformedText component3() {
            r1 = this;
            androidx.compose.ui.text.input.TransformedText r0 = r1.transformedText
            return r0
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> component4() {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> r0 = r1.textLayoutResultProvider
            return r0
    }

    public final androidx.compose.foundation.text.HorizontalScrollLayoutModifier copy(androidx.compose.foundation.text.TextFieldScrollerPosition r2, int r3, androidx.compose.ui.text.input.TransformedText r4, kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> r5) {
            r1 = this;
            androidx.compose.foundation.text.HorizontalScrollLayoutModifier r0 = new androidx.compose.foundation.text.HorizontalScrollLayoutModifier
            r0.<init>(r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.text.HorizontalScrollLayoutModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.HorizontalScrollLayoutModifier r5 = (androidx.compose.foundation.text.HorizontalScrollLayoutModifier) r5
            androidx.compose.foundation.text.TextFieldScrollerPosition r1 = r4.scrollerPosition
            androidx.compose.foundation.text.TextFieldScrollerPosition r3 = r5.scrollerPosition
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.cursorOffset
            int r3 = r5.cursorOffset
            if (r1 == r3) goto L1e
            return r2
        L1e:
            androidx.compose.ui.text.input.TransformedText r1 = r4.transformedText
            androidx.compose.ui.text.input.TransformedText r3 = r5.transformedText
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> r1 = r4.textLayoutResultProvider
            kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> r5 = r5.textLayoutResultProvider
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final int getCursorOffset() {
            r1 = this;
            int r0 = r1.cursorOffset
            return r0
    }

    public final androidx.compose.foundation.text.TextFieldScrollerPosition getScrollerPosition() {
            r1 = this;
            androidx.compose.foundation.text.TextFieldScrollerPosition r0 = r1.scrollerPosition
            return r0
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> getTextLayoutResultProvider() {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> r0 = r1.textLayoutResultProvider
            return r0
    }

    public final androidx.compose.ui.text.input.TransformedText getTransformedText() {
            r1 = this;
            androidx.compose.ui.text.input.TransformedText r0 = r1.transformedText
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.text.TextFieldScrollerPosition r0 = r2.scrollerPosition
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r2.cursorOffset
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.input.TransformedText r1 = r2.transformedText
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> r1 = r2.textLayoutResultProvider
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo64measure3p2s80s(androidx.compose.ui.layout.MeasureScope r11, androidx.compose.ui.layout.Measurable r12, long r13) {
            r10 = this;
            int r0 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r13)
            int r0 = r12.maxIntrinsicWidth(r0)
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r13)
            if (r0 >= r1) goto L10
            r0 = r13
            goto L1e
        L10:
            r8 = 13
            r9 = 0
            r4 = 0
            r5 = 2147483647(0x7fffffff, float:NaN)
            r6 = 0
            r7 = 0
            r2 = r13
            long r0 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r2, r4, r5, r6, r7, r8, r9)
        L1e:
            androidx.compose.ui.layout.Placeable r12 = r12.mo5175measureBRTryo0(r0)
            int r0 = r12.getWidth()
            int r13 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r13)
            int r2 = java.lang.Math.min(r0, r13)
            int r3 = r12.getHeight()
            androidx.compose.foundation.text.HorizontalScrollLayoutModifier$measure$1 r13 = new androidx.compose.foundation.text.HorizontalScrollLayoutModifier$measure$1
            r13.<init>(r11, r10, r12, r2)
            r5 = r13
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = 4
            r7 = 0
            r4 = 0
            r1 = r11
            androidx.compose.ui.layout.MeasureResult r11 = androidx.compose.ui.layout.MeasureScope.layout$default(r1, r2, r3, r4, r5, r6, r7)
            return r11
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HorizontalScrollLayoutModifier(scrollerPosition="
            r0.<init>(r1)
            androidx.compose.foundation.text.TextFieldScrollerPosition r1 = r2.scrollerPosition
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", cursorOffset="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.cursorOffset
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", transformedText="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.input.TransformedText r1 = r2.transformedText
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textLayoutResultProvider="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function0<androidx.compose.foundation.text.TextLayoutResultProxy> r1 = r2.textLayoutResultProvider
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
