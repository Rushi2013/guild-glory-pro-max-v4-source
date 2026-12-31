package androidx.compose.foundation.text;
/* compiled from: TextLayoutHelper.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ar\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"canReuse", "", "Landroidx/compose/ui/text/TextLayoutResult;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "maxLines", "", "softWrap", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "density", "Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "canReuse-7_7YC6M", "(Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IZILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;J)Z", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLayoutHelperKt {
    /* renamed from: canReuse-7_7YC6M  reason: not valid java name */
    public static final boolean m1088canReuse7_7YC6M(androidx.compose.ui.text.TextLayoutResult r2, androidx.compose.ui.text.AnnotatedString r3, androidx.compose.ui.text.TextStyle r4, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r5, int r6, boolean r7, int r8, androidx.compose.ui.unit.Density r9, androidx.compose.ui.unit.LayoutDirection r10, androidx.compose.ui.text.font.FontFamily.Resolver r11, long r12) {
            androidx.compose.ui.text.TextLayoutInput r0 = r2.getLayoutInput()
            androidx.compose.ui.text.MultiParagraph r2 = r2.getMultiParagraph()
            androidx.compose.ui.text.MultiParagraphIntrinsics r2 = r2.getIntrinsics()
            boolean r2 = r2.getHasStaleResolvedFonts()
            r1 = 0
            if (r2 == 0) goto L14
            return r1
        L14:
            androidx.compose.ui.text.AnnotatedString r2 = r0.getText()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L9f
            androidx.compose.ui.text.TextStyle r2 = r0.getStyle()
            boolean r2 = r2.hasSameLayoutAffectingAttributes(r4)
            if (r2 == 0) goto L9f
            java.util.List r2 = r0.getPlaceholders()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r2 == 0) goto L9f
            int r2 = r0.getMaxLines()
            if (r2 != r6) goto L9f
            boolean r2 = r0.getSoftWrap()
            if (r2 != r7) goto L9f
            int r2 = r0.m5753getOverflowgIe3tQ8()
            boolean r2 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r2, r8)
            if (r2 == 0) goto L9f
            androidx.compose.ui.unit.Density r2 = r0.getDensity()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r9)
            if (r2 == 0) goto L9f
            androidx.compose.ui.unit.LayoutDirection r2 = r0.getLayoutDirection()
            if (r2 != r10) goto L9f
            androidx.compose.ui.text.font.FontFamily$Resolver r2 = r0.getFontFamilyResolver()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r11)
            if (r2 != 0) goto L63
            goto L9f
        L63:
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r12)
            long r3 = r0.m5752getConstraintsmsEJaDk()
            int r3 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r3)
            if (r2 == r3) goto L72
            return r1
        L72:
            r2 = 1
            if (r7 != 0) goto L82
            androidx.compose.ui.text.style.TextOverflow$Companion r3 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r3 = r3.m6238getEllipsisgIe3tQ8()
            boolean r3 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r8, r3)
            if (r3 != 0) goto L82
            return r2
        L82:
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r12)
            long r4 = r0.m5752getConstraintsmsEJaDk()
            int r4 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
            if (r3 != r4) goto L9f
            int r3 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r12)
            long r4 = r0.m5752getConstraintsmsEJaDk()
            int r4 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
            if (r3 != r4) goto L9f
            r1 = r2
        L9f:
            return r1
    }
}
