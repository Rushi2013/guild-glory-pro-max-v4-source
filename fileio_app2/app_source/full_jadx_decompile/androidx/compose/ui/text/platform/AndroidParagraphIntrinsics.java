package androidx.compose.ui.text.platform;
/* compiled from: AndroidParagraphIntrinsics.android.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0014\u00101\u001a\u000202X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0014\u00105\u001a\u000206X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "text", "", "style", "Landroidx/compose/ui/text/TextStyle;", "spanStyles", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "placeholders", "Landroidx/compose/ui/text/Placeholder;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "density", "Landroidx/compose/ui/unit/Density;", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/ui/unit/Density;)V", "charSequence", "", "getCharSequence$ui_text_release", "()Ljava/lang/CharSequence;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "emojiCompatProcessed", "", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "hasStaleResolvedFonts", "getHasStaleResolvedFonts", "()Z", "layoutIntrinsics", "Landroidx/compose/ui/text/android/LayoutIntrinsics;", "getLayoutIntrinsics$ui_text_release", "()Landroidx/compose/ui/text/android/LayoutIntrinsics;", "maxIntrinsicWidth", "", "getMaxIntrinsicWidth", "()F", "minIntrinsicWidth", "getMinIntrinsicWidth", "getPlaceholders", "()Ljava/util/List;", "resolvedTypefaces", "Landroidx/compose/ui/text/platform/TypefaceDirtyTrackerLinkedList;", "getSpanStyles", "getStyle", "()Landroidx/compose/ui/text/TextStyle;", "getText", "()Ljava/lang/String;", "textDirectionHeuristic", "", "getTextDirectionHeuristic$ui_text_release", "()I", "textPaint", "Landroidx/compose/ui/text/platform/AndroidTextPaint;", "getTextPaint$ui_text_release", "()Landroidx/compose/ui/text/platform/AndroidTextPaint;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidParagraphIntrinsics implements androidx.compose.ui.text.ParagraphIntrinsics {
    public static final int $stable = 8;
    private final java.lang.CharSequence charSequence;
    private final androidx.compose.ui.unit.Density density;
    private final boolean emojiCompatProcessed;
    private final androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
    private final androidx.compose.ui.text.android.LayoutIntrinsics layoutIntrinsics;
    private final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> placeholders;
    private androidx.compose.ui.text.platform.TypefaceDirtyTrackerLinkedList resolvedTypefaces;
    private final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> spanStyles;
    private final androidx.compose.ui.text.TextStyle style;
    private final java.lang.String text;
    private final int textDirectionHeuristic;
    private final androidx.compose.ui.text.platform.AndroidTextPaint textPaint;

    static {
            return
    }

    public AndroidParagraphIntrinsics(java.lang.String r10, androidx.compose.ui.text.TextStyle r11, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> r12, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r13, androidx.compose.ui.text.font.FontFamily.Resolver r14, androidx.compose.ui.unit.Density r15) {
            r9 = this;
            r9.<init>()
            r9.text = r10
            r9.style = r11
            r9.spanStyles = r12
            r9.placeholders = r13
            r9.fontFamilyResolver = r14
            r9.density = r15
            androidx.compose.ui.text.platform.AndroidTextPaint r10 = new androidx.compose.ui.text.platform.AndroidTextPaint
            float r13 = r15.getDensity()
            r14 = 1
            r10.<init>(r14, r13)
            r9.textPaint = r10
            boolean r13 = androidx.compose.ui.text.platform.AndroidParagraphIntrinsics_androidKt.access$getHasEmojiCompat(r11)
            r0 = 0
            if (r13 != 0) goto L24
            r13 = r0
            goto L34
        L24:
            androidx.compose.ui.text.platform.EmojiCompatStatus r13 = androidx.compose.ui.text.platform.EmojiCompatStatus.INSTANCE
            androidx.compose.runtime.State r13 = r13.getFontLoaded()
            java.lang.Object r13 = r13.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
        L34:
            r9.emojiCompatProcessed = r13
            int r13 = r11.m5827getTextDirections_7Xco()
            androidx.compose.ui.text.intl.LocaleList r1 = r11.getLocaleList()
            int r13 = androidx.compose.ui.text.platform.AndroidParagraphIntrinsics_androidKt.m6042resolveTextDirectionHeuristicsHklW4sA(r13, r1)
            r9.textDirectionHeuristic = r13
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics$resolveTypeface$1 r13 = new androidx.compose.ui.text.platform.AndroidParagraphIntrinsics$resolveTypeface$1
            r13.<init>(r9)
            r7 = r13
            kotlin.jvm.functions.Function4 r7 = (kotlin.jvm.functions.Function4) r7
            androidx.compose.ui.text.style.TextMotion r13 = r11.getTextMotion()
            androidx.compose.ui.text.platform.extensions.TextPaintExtensions_androidKt.setTextMotion(r10, r13)
            androidx.compose.ui.text.SpanStyle r11 = r11.toSpanStyle()
            r13 = r12
            java.util.Collection r13 = (java.util.Collection) r13
            boolean r13 = r13.isEmpty()
            r13 = r13 ^ r14
            androidx.compose.ui.text.SpanStyle r10 = androidx.compose.ui.text.platform.extensions.TextPaintExtensions_androidKt.applySpanStyle(r10, r11, r7, r15, r13)
            if (r10 == 0) goto L92
            int r11 = r12.size()
            int r11 = r11 + r14
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>(r11)
            r13 = r0
        L70:
            if (r13 >= r11) goto L90
            if (r13 != 0) goto L80
            androidx.compose.ui.text.AnnotatedString$Range r14 = new androidx.compose.ui.text.AnnotatedString$Range
            java.lang.String r15 = r9.text
            int r15 = r15.length()
            r14.<init>(r10, r0, r15)
            goto L8a
        L80:
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.SpanStyle>> r14 = r9.spanStyles
            int r15 = r13 + (-1)
            java.lang.Object r14 = r14.get(r15)
            androidx.compose.ui.text.AnnotatedString$Range r14 = (androidx.compose.ui.text.AnnotatedString.Range) r14
        L8a:
            r12.add(r14)
            int r13 = r13 + 1
            goto L70
        L90:
            java.util.List r12 = (java.util.List) r12
        L92:
            r4 = r12
            java.lang.String r1 = r9.text
            androidx.compose.ui.text.platform.AndroidTextPaint r10 = r9.textPaint
            float r2 = r10.getTextSize()
            androidx.compose.ui.text.TextStyle r3 = r9.style
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r5 = r9.placeholders
            androidx.compose.ui.unit.Density r6 = r9.density
            boolean r8 = r9.emojiCompatProcessed
            java.lang.CharSequence r10 = androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt.createCharSequence(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.charSequence = r10
            androidx.compose.ui.text.android.LayoutIntrinsics r11 = new androidx.compose.ui.text.android.LayoutIntrinsics
            androidx.compose.ui.text.platform.AndroidTextPaint r12 = r9.textPaint
            android.text.TextPaint r12 = (android.text.TextPaint) r12
            int r13 = r9.textDirectionHeuristic
            r11.<init>(r10, r12, r13)
            r9.layoutIntrinsics = r11
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.platform.TypefaceDirtyTrackerLinkedList access$getResolvedTypefaces$p(androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r0) {
            androidx.compose.ui.text.platform.TypefaceDirtyTrackerLinkedList r0 = r0.resolvedTypefaces
            return r0
    }

    public static final /* synthetic */ void access$setResolvedTypefaces$p(androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r0, androidx.compose.ui.text.platform.TypefaceDirtyTrackerLinkedList r1) {
            r0.resolvedTypefaces = r1
            return
    }

    public final java.lang.CharSequence getCharSequence$ui_text_release() {
            r1 = this;
            java.lang.CharSequence r0 = r1.charSequence
            return r0
    }

    public final androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final androidx.compose.ui.text.font.FontFamily.Resolver getFontFamilyResolver() {
            r1 = this;
            androidx.compose.ui.text.font.FontFamily$Resolver r0 = r1.fontFamilyResolver
            return r0
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public boolean getHasStaleResolvedFonts() {
            r2 = this;
            androidx.compose.ui.text.platform.TypefaceDirtyTrackerLinkedList r0 = r2.resolvedTypefaces
            r1 = 0
            if (r0 == 0) goto La
            boolean r0 = r0.isStaleResolvedFont()
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 != 0) goto L2b
            boolean r0 = r2.emojiCompatProcessed
            if (r0 != 0) goto L2c
            androidx.compose.ui.text.TextStyle r0 = r2.style
            boolean r0 = androidx.compose.ui.text.platform.AndroidParagraphIntrinsics_androidKt.access$getHasEmojiCompat(r0)
            if (r0 == 0) goto L2c
            androidx.compose.ui.text.platform.EmojiCompatStatus r0 = androidx.compose.ui.text.platform.EmojiCompatStatus.INSTANCE
            androidx.compose.runtime.State r0 = r0.getFontLoaded()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2c
        L2b:
            r1 = 1
        L2c:
            return r1
    }

    public final androidx.compose.ui.text.android.LayoutIntrinsics getLayoutIntrinsics$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.android.LayoutIntrinsics r0 = r1.layoutIntrinsics
            return r0
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public float getMaxIntrinsicWidth() {
            r1 = this;
            androidx.compose.ui.text.android.LayoutIntrinsics r0 = r1.layoutIntrinsics
            float r0 = r0.getMaxIntrinsicWidth()
            return r0
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public float getMinIntrinsicWidth() {
            r1 = this;
            androidx.compose.ui.text.android.LayoutIntrinsics r0 = r1.layoutIntrinsics
            float r0 = r0.getMinIntrinsicWidth()
            return r0
    }

    public final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> getPlaceholders() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r0 = r1.placeholders
            return r0
    }

    public final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> getSpanStyles() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.SpanStyle>> r0 = r1.spanStyles
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getStyle() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.style
            return r0
    }

    public final java.lang.String getText() {
            r1 = this;
            java.lang.String r0 = r1.text
            return r0
    }

    public final int getTextDirectionHeuristic$ui_text_release() {
            r1 = this;
            int r0 = r1.textDirectionHeuristic
            return r0
    }

    public final androidx.compose.ui.text.platform.AndroidTextPaint getTextPaint$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.platform.AndroidTextPaint r0 = r1.textPaint
            return r0
    }
}
