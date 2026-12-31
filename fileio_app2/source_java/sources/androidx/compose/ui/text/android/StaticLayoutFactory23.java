package androidx.compose.ui.text.android;
/* compiled from: StaticLayoutFactory.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0017J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/android/StaticLayoutFactory23;", "Landroidx/compose/ui/text/android/StaticLayoutFactoryImpl;", "()V", "create", "Landroid/text/StaticLayout;", "params", "Landroidx/compose/ui/text/android/StaticLayoutParams;", "isFallbackLineSpacingEnabled", "", "layout", "useFallbackLineSpacing", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StaticLayoutFactory23 implements androidx.compose.ui.text.android.StaticLayoutFactoryImpl {
    public StaticLayoutFactory23() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.text.android.StaticLayoutFactoryImpl
    public android.text.StaticLayout create(androidx.compose.ui.text.android.StaticLayoutParams r6) {
            r5 = this;
            java.lang.CharSequence r0 = r6.getText()
            int r1 = r6.getStart()
            int r2 = r6.getEnd()
            android.text.TextPaint r3 = r6.getPaint()
            int r4 = r6.getWidth()
            android.text.StaticLayout$Builder r0 = android.text.StaticLayout.Builder.obtain(r0, r1, r2, r3, r4)
            android.text.TextDirectionHeuristic r1 = r6.getTextDir()
            r0.setTextDirection(r1)
            android.text.Layout$Alignment r1 = r6.getAlignment()
            r0.setAlignment(r1)
            int r1 = r6.getMaxLines()
            r0.setMaxLines(r1)
            android.text.TextUtils$TruncateAt r1 = r6.getEllipsize()
            r0.setEllipsize(r1)
            int r1 = r6.getEllipsizedWidth()
            r0.setEllipsizedWidth(r1)
            float r1 = r6.getLineSpacingExtra()
            float r2 = r6.getLineSpacingMultiplier()
            r0.setLineSpacing(r1, r2)
            boolean r1 = r6.getIncludePadding()
            r0.setIncludePad(r1)
            int r1 = r6.getBreakStrategy()
            r0.setBreakStrategy(r1)
            int r1 = r6.getHyphenationFrequency()
            r0.setHyphenationFrequency(r1)
            int[] r1 = r6.getLeftIndents()
            int[] r2 = r6.getRightIndents()
            r0.setIndents(r1, r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L73
            int r1 = r6.getJustificationMode()
            androidx.compose.ui.text.android.StaticLayoutFactory26.setJustificationMode(r0, r1)
        L73:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 < r2) goto L80
            boolean r1 = r6.getUseFallbackLineSpacing()
            androidx.compose.ui.text.android.StaticLayoutFactory28.setUseLineSpacingFromFallbacks(r0, r1)
        L80:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 < r2) goto L91
            int r1 = r6.getLineBreakStyle()
            int r6 = r6.getLineBreakWordStyle()
            androidx.compose.ui.text.android.StaticLayoutFactory33.setLineBreakConfig(r0, r1, r6)
        L91:
            android.text.StaticLayout r6 = r0.build()
            return r6
    }

    @Override // androidx.compose.ui.text.android.StaticLayoutFactoryImpl
    public boolean isFallbackLineSpacingEnabled(android.text.StaticLayout r3, boolean r4) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto Lb
            boolean r4 = androidx.compose.ui.text.android.StaticLayoutFactory33.isFallbackLineSpacingEnabled(r3)
            goto L13
        Lb:
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r3 < r0) goto L12
            goto L13
        L12:
            r4 = 0
        L13:
            return r4
    }
}
