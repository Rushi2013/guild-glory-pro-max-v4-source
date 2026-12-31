package androidx.compose.foundation.text;
/* compiled from: TextFieldDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0010\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0011"}, d2 = {"DefaultWidthCharCount", "", "EmptyTextReplacement", "", "getEmptyTextReplacement", "()Ljava/lang/String;", "computeSizeForDefaultText", "Landroidx/compose/ui/unit/IntSize;", "style", "Landroidx/compose/ui/text/TextStyle;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "text", "maxLines", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/lang/String;I)J", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldDelegateKt {
    public static final int DefaultWidthCharCount = 10;
    private static final java.lang.String EmptyTextReplacement = null;

    static {
            java.lang.String r0 = "H"
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = 10
            java.lang.String r0 = kotlin.text.StringsKt.repeat(r0, r1)
            androidx.compose.foundation.text.TextFieldDelegateKt.EmptyTextReplacement = r0
            return
    }

    public static final long computeSizeForDefaultText(androidx.compose.ui.text.TextStyle r12, androidx.compose.ui.unit.Density r13, androidx.compose.ui.text.font.FontFamily.Resolver r14, java.lang.String r15, int r16) {
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            r4 = 15
            r5 = 0
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            long r2 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            r10 = 64
            r11 = 0
            r7 = 0
            r9 = 0
            r0 = r15
            r1 = r12
            r4 = r13
            r5 = r14
            r8 = r16
            androidx.compose.ui.text.Paragraph r0 = androidx.compose.ui.text.ParagraphKt.m5667ParagraphUdtVg6A$default(r0, r1, r2, r4, r5, r6, r7, r8, r9, r10, r11)
            float r1 = r0.getMinIntrinsicWidth()
            int r1 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r1)
            float r0 = r0.getHeight()
            int r0 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r0)
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r0)
            return r0
    }

    public static /* synthetic */ long computeSizeForDefaultText$default(androidx.compose.ui.text.TextStyle r0, androidx.compose.ui.unit.Density r1, androidx.compose.ui.text.font.FontFamily.Resolver r2, java.lang.String r3, int r4, int r5, java.lang.Object r6) {
            r6 = r5 & 8
            if (r6 == 0) goto L6
            java.lang.String r3 = androidx.compose.foundation.text.TextFieldDelegateKt.EmptyTextReplacement
        L6:
            r5 = r5 & 16
            if (r5 == 0) goto Lb
            r4 = 1
        Lb:
            long r0 = computeSizeForDefaultText(r0, r1, r2, r3, r4)
            return r0
    }

    public static final java.lang.String getEmptyTextReplacement() {
            java.lang.String r0 = androidx.compose.foundation.text.TextFieldDelegateKt.EmptyTextReplacement
            return r0
    }
}
