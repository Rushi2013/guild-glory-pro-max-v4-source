package androidx.compose.ui.text.android;
/* compiled from: StaticLayoutFactory.android.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b!\b\u0002\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u0005\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\u0006\u0010\u001c\u001a\u00020\u0005\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0011\u0010\u001b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010.R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u0018\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b=\u0010+R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u0010$¨\u0006?"}, d2 = {"Landroidx/compose/ui/text/android/StaticLayoutParams;", "", "text", "", "start", "", "end", "paint", "Landroid/text/TextPaint;", "width", "textDir", "Landroid/text/TextDirectionHeuristic;", "alignment", "Landroid/text/Layout$Alignment;", "maxLines", "ellipsize", "Landroid/text/TextUtils$TruncateAt;", "ellipsizedWidth", "lineSpacingMultiplier", "", "lineSpacingExtra", "justificationMode", "includePadding", "", "useFallbackLineSpacing", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "hyphenationFrequency", "leftIndents", "", "rightIndents", "(Ljava/lang/CharSequence;IILandroid/text/TextPaint;ILandroid/text/TextDirectionHeuristic;Landroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;IFFIZZIIII[I[I)V", "getAlignment", "()Landroid/text/Layout$Alignment;", "getBreakStrategy", "()I", "getEllipsize", "()Landroid/text/TextUtils$TruncateAt;", "getEllipsizedWidth", "getEnd", "getHyphenationFrequency", "getIncludePadding", "()Z", "getJustificationMode", "getLeftIndents", "()[I", "getLineBreakStyle", "getLineBreakWordStyle", "getLineSpacingExtra", "()F", "getLineSpacingMultiplier", "getMaxLines", "getPaint", "()Landroid/text/TextPaint;", "getRightIndents", "getStart", "getText", "()Ljava/lang/CharSequence;", "getTextDir", "()Landroid/text/TextDirectionHeuristic;", "getUseFallbackLineSpacing", "getWidth", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StaticLayoutParams {
    private final android.text.Layout.Alignment alignment;
    private final int breakStrategy;
    private final android.text.TextUtils.TruncateAt ellipsize;
    private final int ellipsizedWidth;
    private final int end;
    private final int hyphenationFrequency;
    private final boolean includePadding;
    private final int justificationMode;
    private final int[] leftIndents;
    private final int lineBreakStyle;
    private final int lineBreakWordStyle;
    private final float lineSpacingExtra;
    private final float lineSpacingMultiplier;
    private final int maxLines;
    private final android.text.TextPaint paint;
    private final int[] rightIndents;
    private final int start;
    private final java.lang.CharSequence text;
    private final android.text.TextDirectionHeuristic textDir;
    private final boolean useFallbackLineSpacing;
    private final int width;

    public StaticLayoutParams(java.lang.CharSequence r10, int r11, int r12, android.text.TextPaint r13, int r14, android.text.TextDirectionHeuristic r15, android.text.Layout.Alignment r16, int r17, android.text.TextUtils.TruncateAt r18, int r19, float r20, float r21, int r22, boolean r23, boolean r24, int r25, int r26, int r27, int r28, int[] r29, int[] r30) {
            r9 = this;
            r0 = r9
            r1 = r11
            r2 = r12
            r3 = r14
            r4 = r17
            r5 = r19
            r6 = r20
            r9.<init>()
            r7 = r10
            r0.text = r7
            r0.start = r1
            r0.end = r2
            r8 = r13
            r0.paint = r8
            r0.width = r3
            r8 = r15
            r0.textDir = r8
            r8 = r16
            r0.alignment = r8
            r0.maxLines = r4
            r8 = r18
            r0.ellipsize = r8
            r0.ellipsizedWidth = r5
            r0.lineSpacingMultiplier = r6
            r8 = r21
            r0.lineSpacingExtra = r8
            r8 = r22
            r0.justificationMode = r8
            r8 = r23
            r0.includePadding = r8
            r8 = r24
            r0.useFallbackLineSpacing = r8
            r8 = r25
            r0.breakStrategy = r8
            r8 = r26
            r0.lineBreakStyle = r8
            r8 = r27
            r0.lineBreakWordStyle = r8
            r8 = r28
            r0.hyphenationFrequency = r8
            r8 = r29
            r0.leftIndents = r8
            r8 = r30
            r0.rightIndents = r8
            if (r1 < 0) goto La6
            if (r1 > r2) goto La6
            int r1 = r10.length()
            if (r2 < 0) goto L9a
            if (r2 > r1) goto L9a
            if (r4 < 0) goto L8e
            if (r3 < 0) goto L82
            if (r5 < 0) goto L76
            r1 = 0
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 < 0) goto L6a
            return
        L6a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid lineSpacingMultiplier value"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L76:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid ellipsizedWidth value"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L82:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid width value"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L8e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid maxLines value"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L9a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid end value"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        La6:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid start value"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public /* synthetic */ StaticLayoutParams(java.lang.CharSequence r24, int r25, int r26, android.text.TextPaint r27, int r28, android.text.TextDirectionHeuristic r29, android.text.Layout.Alignment r30, int r31, android.text.TextUtils.TruncateAt r32, int r33, float r34, float r35, int r36, boolean r37, boolean r38, int r39, int r40, int r41, int r42, int[] r43, int[] r44, int r45, kotlin.jvm.internal.DefaultConstructorMarker r46) {
            r23 = this;
            r0 = r45 & 2
            if (r0 == 0) goto L7
            r0 = 0
            r3 = r0
            goto L9
        L7:
            r3 = r25
        L9:
            r1 = r23
            r2 = r24
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r14 = r36
            r15 = r37
            r16 = r38
            r17 = r39
            r18 = r40
            r19 = r41
            r20 = r42
            r21 = r43
            r22 = r44
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
    }

    public final android.text.Layout.Alignment getAlignment() {
            r1 = this;
            android.text.Layout$Alignment r0 = r1.alignment
            return r0
    }

    public final int getBreakStrategy() {
            r1 = this;
            int r0 = r1.breakStrategy
            return r0
    }

    public final android.text.TextUtils.TruncateAt getEllipsize() {
            r1 = this;
            android.text.TextUtils$TruncateAt r0 = r1.ellipsize
            return r0
    }

    public final int getEllipsizedWidth() {
            r1 = this;
            int r0 = r1.ellipsizedWidth
            return r0
    }

    public final int getEnd() {
            r1 = this;
            int r0 = r1.end
            return r0
    }

    public final int getHyphenationFrequency() {
            r1 = this;
            int r0 = r1.hyphenationFrequency
            return r0
    }

    public final boolean getIncludePadding() {
            r1 = this;
            boolean r0 = r1.includePadding
            return r0
    }

    public final int getJustificationMode() {
            r1 = this;
            int r0 = r1.justificationMode
            return r0
    }

    public final int[] getLeftIndents() {
            r1 = this;
            int[] r0 = r1.leftIndents
            return r0
    }

    public final int getLineBreakStyle() {
            r1 = this;
            int r0 = r1.lineBreakStyle
            return r0
    }

    public final int getLineBreakWordStyle() {
            r1 = this;
            int r0 = r1.lineBreakWordStyle
            return r0
    }

    public final float getLineSpacingExtra() {
            r1 = this;
            float r0 = r1.lineSpacingExtra
            return r0
    }

    public final float getLineSpacingMultiplier() {
            r1 = this;
            float r0 = r1.lineSpacingMultiplier
            return r0
    }

    public final int getMaxLines() {
            r1 = this;
            int r0 = r1.maxLines
            return r0
    }

    public final android.text.TextPaint getPaint() {
            r1 = this;
            android.text.TextPaint r0 = r1.paint
            return r0
    }

    public final int[] getRightIndents() {
            r1 = this;
            int[] r0 = r1.rightIndents
            return r0
    }

    public final int getStart() {
            r1 = this;
            int r0 = r1.start
            return r0
    }

    public final java.lang.CharSequence getText() {
            r1 = this;
            java.lang.CharSequence r0 = r1.text
            return r0
    }

    public final android.text.TextDirectionHeuristic getTextDir() {
            r1 = this;
            android.text.TextDirectionHeuristic r0 = r1.textDir
            return r0
    }

    public final boolean getUseFallbackLineSpacing() {
            r1 = this;
            boolean r0 = r1.useFallbackLineSpacing
            return r0
    }

    public final int getWidth() {
            r1 = this;
            int r0 = r1.width
            return r0
    }
}
