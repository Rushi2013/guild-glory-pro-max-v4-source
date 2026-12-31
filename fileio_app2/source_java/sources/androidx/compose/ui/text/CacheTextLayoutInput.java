package androidx.compose.ui.text;
/* compiled from: TextMeasurer.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/CacheTextLayoutInput;", "", "textLayoutInput", "Landroidx/compose/ui/text/TextLayoutInput;", "(Landroidx/compose/ui/text/TextLayoutInput;)V", "getTextLayoutInput", "()Landroidx/compose/ui/text/TextLayoutInput;", "equals", "", "other", "hashCode", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CacheTextLayoutInput {
    public static final int $stable = 0;
    private final androidx.compose.ui.text.TextLayoutInput textLayoutInput;

    static {
            return
    }

    public CacheTextLayoutInput(androidx.compose.ui.text.TextLayoutInput r1) {
            r0 = this;
            r0.<init>()
            r0.textLayoutInput = r1
            return
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof androidx.compose.ui.text.CacheTextLayoutInput
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.TextLayoutInput r1 = r6.textLayoutInput
            androidx.compose.ui.text.AnnotatedString r3 = r1.getText()
            androidx.compose.ui.text.CacheTextLayoutInput r7 = (androidx.compose.ui.text.CacheTextLayoutInput) r7
            androidx.compose.ui.text.TextLayoutInput r4 = r7.textLayoutInput
            androidx.compose.ui.text.AnnotatedString r4 = r4.getText()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L1f
            return r2
        L1f:
            androidx.compose.ui.text.TextStyle r3 = r1.getStyle()
            androidx.compose.ui.text.TextLayoutInput r4 = r7.textLayoutInput
            androidx.compose.ui.text.TextStyle r4 = r4.getStyle()
            boolean r3 = r3.hasSameLayoutAffectingAttributes(r4)
            if (r3 != 0) goto L30
            return r2
        L30:
            java.util.List r3 = r1.getPlaceholders()
            androidx.compose.ui.text.TextLayoutInput r4 = r7.textLayoutInput
            java.util.List r4 = r4.getPlaceholders()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L41
            return r2
        L41:
            int r3 = r1.getMaxLines()
            androidx.compose.ui.text.TextLayoutInput r4 = r7.textLayoutInput
            int r4 = r4.getMaxLines()
            if (r3 == r4) goto L4e
            return r2
        L4e:
            boolean r3 = r1.getSoftWrap()
            androidx.compose.ui.text.TextLayoutInput r4 = r7.textLayoutInput
            boolean r4 = r4.getSoftWrap()
            if (r3 == r4) goto L5b
            return r2
        L5b:
            int r3 = r1.m5753getOverflowgIe3tQ8()
            androidx.compose.ui.text.TextLayoutInput r4 = r7.textLayoutInput
            int r4 = r4.m5753getOverflowgIe3tQ8()
            boolean r3 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r3, r4)
            if (r3 != 0) goto L6c
            return r2
        L6c:
            androidx.compose.ui.unit.Density r3 = r1.getDensity()
            androidx.compose.ui.text.TextLayoutInput r4 = r7.textLayoutInput
            androidx.compose.ui.unit.Density r4 = r4.getDensity()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L7d
            return r2
        L7d:
            androidx.compose.ui.unit.LayoutDirection r3 = r1.getLayoutDirection()
            androidx.compose.ui.text.TextLayoutInput r4 = r7.textLayoutInput
            androidx.compose.ui.unit.LayoutDirection r4 = r4.getLayoutDirection()
            if (r3 == r4) goto L8a
            return r2
        L8a:
            androidx.compose.ui.text.font.FontFamily$Resolver r3 = r1.getFontFamilyResolver()
            androidx.compose.ui.text.TextLayoutInput r4 = r7.textLayoutInput
            androidx.compose.ui.text.font.FontFamily$Resolver r4 = r4.getFontFamilyResolver()
            if (r3 == r4) goto L97
            return r2
        L97:
            long r3 = r1.m5752getConstraintsmsEJaDk()
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r3)
            androidx.compose.ui.text.TextLayoutInput r4 = r7.textLayoutInput
            long r4 = r4.m5752getConstraintsmsEJaDk()
            int r4 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
            if (r3 == r4) goto Lac
            return r2
        Lac:
            long r3 = r1.m5752getConstraintsmsEJaDk()
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r3)
            androidx.compose.ui.text.TextLayoutInput r7 = r7.textLayoutInput
            long r3 = r7.m5752getConstraintsmsEJaDk()
            int r7 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r3)
            if (r1 == r7) goto Lc1
            return r2
        Lc1:
            return r0
    }

    public final androidx.compose.ui.text.TextLayoutInput getTextLayoutInput() {
            r1 = this;
            androidx.compose.ui.text.TextLayoutInput r0 = r1.textLayoutInput
            return r0
    }

    public int hashCode() {
            r4 = this;
            androidx.compose.ui.text.TextLayoutInput r0 = r4.textLayoutInput
            androidx.compose.ui.text.AnnotatedString r1 = r0.getText()
            int r1 = r1.hashCode()
            int r1 = r1 * 31
            androidx.compose.ui.text.TextStyle r2 = r0.getStyle()
            int r2 = r2.hashCodeLayoutAffectingAttributes$ui_text_release()
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.util.List r2 = r0.getPlaceholders()
            int r2 = r2.hashCode()
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r2 = r0.getMaxLines()
            int r1 = r1 + r2
            int r1 = r1 * 31
            boolean r2 = r0.getSoftWrap()
            int r2 = java.lang.Boolean.hashCode(r2)
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r2 = r0.m5753getOverflowgIe3tQ8()
            int r2 = androidx.compose.ui.text.style.TextOverflow.m6231hashCodeimpl(r2)
            int r1 = r1 + r2
            int r1 = r1 * 31
            androidx.compose.ui.unit.Density r2 = r0.getDensity()
            int r2 = r2.hashCode()
            int r1 = r1 + r2
            int r1 = r1 * 31
            androidx.compose.ui.unit.LayoutDirection r2 = r0.getLayoutDirection()
            int r2 = r2.hashCode()
            int r1 = r1 + r2
            int r1 = r1 * 31
            androidx.compose.ui.text.font.FontFamily$Resolver r2 = r0.getFontFamilyResolver()
            int r2 = r2.hashCode()
            int r1 = r1 + r2
            int r1 = r1 * 31
            long r2 = r0.m5752getConstraintsmsEJaDk()
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r2)
            int r2 = java.lang.Integer.hashCode(r2)
            int r1 = r1 + r2
            int r1 = r1 * 31
            long r2 = r0.m5752getConstraintsmsEJaDk()
            int r0 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r2)
            int r0 = java.lang.Integer.hashCode(r0)
            int r1 = r1 + r0
            return r1
    }
}
