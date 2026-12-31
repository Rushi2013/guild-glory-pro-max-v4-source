package androidx.compose.foundation.text;
/* compiled from: TextDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001av\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\f\u0010\u0018\u001a\u00020\u0010*\u00020\u0019H\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"updateTextDelegate", "Landroidx/compose/foundation/text/TextDelegate;", "current", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "softWrap", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "maxLines", "", "minLines", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "updateTextDelegate-rm0N8CA", "(Landroidx/compose/foundation/text/TextDelegate;Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;ZIIILjava/util/List;)Landroidx/compose/foundation/text/TextDelegate;", "ceilToIntPx", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextDelegateKt {
    public static final int ceilToIntPx(float r2) {
            double r0 = (double) r2
            double r0 = java.lang.Math.ceil(r0)
            float r2 = (float) r0
            int r2 = java.lang.Math.round(r2)
            return r2
    }

    /* renamed from: updateTextDelegate-rm0N8CA  reason: not valid java name */
    public static final androidx.compose.foundation.text.TextDelegate m1056updateTextDelegaterm0N8CA(androidx.compose.foundation.text.TextDelegate r12, androidx.compose.ui.text.AnnotatedString r13, androidx.compose.ui.text.TextStyle r14, androidx.compose.ui.unit.Density r15, androidx.compose.ui.text.font.FontFamily.Resolver r16, boolean r17, int r18, int r19, int r20, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r21) {
            androidx.compose.ui.text.AnnotatedString r0 = r12.getText()
            r2 = r13
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r13)
            if (r0 == 0) goto L6f
            androidx.compose.ui.text.TextStyle r0 = r12.getStyle()
            r3 = r14
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r14)
            if (r0 == 0) goto L70
            boolean r0 = r12.getSoftWrap()
            r6 = r17
            if (r0 != r6) goto L6b
            int r0 = r12.m1054getOverflowgIe3tQ8()
            r7 = r18
            boolean r0 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r0, r7)
            if (r0 == 0) goto L67
            int r0 = r12.getMaxLines()
            r4 = r19
            if (r0 != r4) goto L63
            int r0 = r12.getMinLines()
            r5 = r20
            if (r0 != r5) goto L5f
            androidx.compose.ui.unit.Density r0 = r12.getDensity()
            r8 = r15
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r15)
            if (r0 == 0) goto L60
            java.util.List r0 = r12.getPlaceholders()
            r10 = r21
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r0 == 0) goto L5c
            androidx.compose.ui.text.font.FontFamily$Resolver r0 = r12.getFontFamilyResolver()
            r9 = r16
            if (r0 == r9) goto L5a
            goto L7d
        L5a:
            r0 = r12
            goto L93
        L5c:
            r9 = r16
            goto L7d
        L5f:
            r8 = r15
        L60:
            r9 = r16
            goto L7b
        L63:
            r8 = r15
            r9 = r16
            goto L79
        L67:
            r8 = r15
            r9 = r16
            goto L77
        L6b:
            r8 = r15
            r9 = r16
            goto L75
        L6f:
            r3 = r14
        L70:
            r8 = r15
            r9 = r16
            r6 = r17
        L75:
            r7 = r18
        L77:
            r4 = r19
        L79:
            r5 = r20
        L7b:
            r10 = r21
        L7d:
            androidx.compose.foundation.text.TextDelegate r0 = new androidx.compose.foundation.text.TextDelegate
            r11 = 0
            r1 = r0
            r2 = r13
            r3 = r14
            r4 = r19
            r5 = r20
            r6 = r17
            r7 = r18
            r8 = r15
            r9 = r16
            r10 = r21
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L93:
            return r0
    }

    /* renamed from: updateTextDelegate-rm0N8CA$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.text.TextDelegate m1057updateTextDelegaterm0N8CA$default(androidx.compose.foundation.text.TextDelegate r13, androidx.compose.ui.text.AnnotatedString r14, androidx.compose.ui.text.TextStyle r15, androidx.compose.ui.unit.Density r16, androidx.compose.ui.text.font.FontFamily.Resolver r17, boolean r18, int r19, int r20, int r21, java.util.List r22, int r23, java.lang.Object r24) {
            r0 = r23
            r1 = r0 & 32
            r2 = 1
            if (r1 == 0) goto L9
            r8 = r2
            goto Lb
        L9:
            r8 = r18
        Lb:
            r1 = r0 & 64
            if (r1 == 0) goto L17
            androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r1 = r1.m6237getClipgIe3tQ8()
            r9 = r1
            goto L19
        L17:
            r9 = r19
        L19:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L22
            r1 = 2147483647(0x7fffffff, float:NaN)
            r10 = r1
            goto L24
        L22:
            r10 = r20
        L24:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L2a
            r11 = r2
            goto L2c
        L2a:
            r11 = r21
        L2c:
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r12 = r22
            androidx.compose.foundation.text.TextDelegate r0 = m1056updateTextDelegaterm0N8CA(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
    }
}
