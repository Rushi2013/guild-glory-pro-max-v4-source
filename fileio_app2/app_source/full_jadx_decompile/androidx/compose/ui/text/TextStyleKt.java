package androidx.compose.ui.text;
/* compiled from: TextStyle.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001e\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002\u001a\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b\u001a\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f\u001a\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0011H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"createPlatformTextStyleInternal", "Landroidx/compose/ui/text/PlatformTextStyle;", "platformSpanStyle", "Landroidx/compose/ui/text/PlatformSpanStyle;", "platformParagraphStyle", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "lerp", "Landroidx/compose/ui/text/TextStyle;", "start", "stop", "fraction", "", "resolveDefaults", "style", "direction", "Landroidx/compose/ui/unit/LayoutDirection;", "resolveTextDirection", "Landroidx/compose/ui/text/style/TextDirection;", "layoutDirection", "textDirection", "resolveTextDirection-IhaHGbI", "(Landroidx/compose/ui/unit/LayoutDirection;I)I", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextStyleKt {

    /* compiled from: TextStyle.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.unit.LayoutDirection[] r0 = androidx.compose.ui.unit.LayoutDirection.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.text.TextStyleKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final /* synthetic */ androidx.compose.ui.text.PlatformTextStyle access$createPlatformTextStyleInternal(androidx.compose.ui.text.PlatformSpanStyle r0, androidx.compose.ui.text.PlatformParagraphStyle r1) {
            androidx.compose.ui.text.PlatformTextStyle r0 = createPlatformTextStyleInternal(r0, r1)
            return r0
    }

    private static final androidx.compose.ui.text.PlatformTextStyle createPlatformTextStyleInternal(androidx.compose.ui.text.PlatformSpanStyle r0, androidx.compose.ui.text.PlatformParagraphStyle r1) {
            if (r0 != 0) goto L6
            if (r1 != 0) goto L6
            r0 = 0
            goto La
        L6:
            androidx.compose.ui.text.PlatformTextStyle r0 = androidx.compose.ui.text.AndroidTextStyle_androidKt.createPlatformTextStyle(r0, r1)
        La:
            return r0
    }

    public static final androidx.compose.ui.text.TextStyle lerp(androidx.compose.ui.text.TextStyle r3, androidx.compose.ui.text.TextStyle r4, float r5) {
            androidx.compose.ui.text.TextStyle r0 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r1 = r3.toSpanStyle()
            androidx.compose.ui.text.SpanStyle r2 = r4.toSpanStyle()
            androidx.compose.ui.text.SpanStyle r1 = androidx.compose.ui.text.SpanStyleKt.lerp(r1, r2, r5)
            androidx.compose.ui.text.ParagraphStyle r3 = r3.toParagraphStyle()
            androidx.compose.ui.text.ParagraphStyle r4 = r4.toParagraphStyle()
            androidx.compose.ui.text.ParagraphStyle r3 = androidx.compose.ui.text.ParagraphStyleKt.lerp(r3, r4, r5)
            r0.<init>(r1, r3)
            return r0
    }

    public static final androidx.compose.ui.text.TextStyle resolveDefaults(androidx.compose.ui.text.TextStyle r3, androidx.compose.ui.unit.LayoutDirection r4) {
            androidx.compose.ui.text.TextStyle r0 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r1 = r3.getSpanStyle$ui_text_release()
            androidx.compose.ui.text.SpanStyle r1 = androidx.compose.ui.text.SpanStyleKt.resolveSpanStyleDefaults(r1)
            androidx.compose.ui.text.ParagraphStyle r2 = r3.getParagraphStyle$ui_text_release()
            androidx.compose.ui.text.ParagraphStyle r4 = androidx.compose.ui.text.ParagraphStyleKt.resolveParagraphStyleDefaults(r2, r4)
            androidx.compose.ui.text.PlatformTextStyle r3 = r3.getPlatformStyle()
            r0.<init>(r1, r4, r3)
            return r0
    }

    /* renamed from: resolveTextDirection-IhaHGbI  reason: not valid java name */
    public static final int m5830resolveTextDirectionIhaHGbI(androidx.compose.ui.unit.LayoutDirection r3, int r4) {
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6202getContents_7Xco()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r4, r0)
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L2e
            int[] r4 = androidx.compose.ui.text.TextStyleKt.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r4[r3]
            if (r3 == r2) goto L27
            if (r3 != r1) goto L21
            androidx.compose.ui.text.style.TextDirection$Companion r3 = androidx.compose.ui.text.style.TextDirection.Companion
            int r4 = r3.m6204getContentOrRtls_7Xco()
            goto L59
        L21:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L27:
            androidx.compose.ui.text.style.TextDirection$Companion r3 = androidx.compose.ui.text.style.TextDirection.Companion
            int r4 = r3.m6203getContentOrLtrs_7Xco()
            goto L59
        L2e:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6207getUnspecifieds_7Xco()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r4, r0)
            if (r0 == 0) goto L59
            int[] r4 = androidx.compose.ui.text.TextStyleKt.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r4[r3]
            if (r3 == r2) goto L53
            if (r3 != r1) goto L4d
            androidx.compose.ui.text.style.TextDirection$Companion r3 = androidx.compose.ui.text.style.TextDirection.Companion
            int r4 = r3.m6206getRtls_7Xco()
            goto L59
        L4d:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L53:
            androidx.compose.ui.text.style.TextDirection$Companion r3 = androidx.compose.ui.text.style.TextDirection.Companion
            int r4 = r3.m6205getLtrs_7Xco()
        L59:
            return r4
    }
}
