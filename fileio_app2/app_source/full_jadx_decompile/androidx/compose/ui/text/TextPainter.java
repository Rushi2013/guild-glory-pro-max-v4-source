package androidx.compose.ui.text;
/* compiled from: TextPainter.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/TextPainter;", "", "()V", "paint", "", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextPainter {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.TextPainter INSTANCE = null;

    static {
            androidx.compose.ui.text.TextPainter r0 = new androidx.compose.ui.text.TextPainter
            r0.<init>()
            androidx.compose.ui.text.TextPainter.INSTANCE = r0
            return
    }

    private TextPainter() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void paint(androidx.compose.ui.graphics.Canvas r14, androidx.compose.ui.text.TextLayoutResult r15) {
            r13 = this;
            boolean r0 = r15.getHasVisualOverflow()
            r1 = 0
            if (r0 == 0) goto L1d
            androidx.compose.ui.text.TextLayoutInput r0 = r15.getLayoutInput()
            int r0 = r0.m5753getOverflowgIe3tQ8()
            androidx.compose.ui.text.style.TextOverflow$Companion r2 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r2 = r2.m6239getVisiblegIe3tQ8()
            boolean r0 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r0, r2)
            if (r0 != 0) goto L1d
            r0 = 1
            goto L1e
        L1d:
            r0 = r1
        L1e:
            if (r0 == 0) goto L48
            long r2 = r15.m5757getSizeYbymL2g()
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            float r2 = (float) r2
            long r3 = r15.m5757getSizeYbymL2g()
            int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
            float r3 = (float) r3
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r4.m3615getZeroF1C5BW0()
            long r2 = androidx.compose.ui.geometry.SizeKt.Size(r2, r3)
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.ui.geometry.RectKt.m3639Recttz77jQw(r4, r2)
            r14.save()
            r3 = 2
            r4 = 0
            androidx.compose.ui.graphics.Canvas.m3813clipRectmtrdDE$default(r14, r2, r1, r3, r4)
        L48:
            androidx.compose.ui.text.TextLayoutInput r1 = r15.getLayoutInput()
            androidx.compose.ui.text.TextStyle r1 = r1.getStyle()
            androidx.compose.ui.text.SpanStyle r1 = r1.getSpanStyle$ui_text_release()
            androidx.compose.ui.text.style.TextDecoration r2 = r1.getTextDecoration()
            if (r2 != 0) goto L60
            androidx.compose.ui.text.style.TextDecoration$Companion r2 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r2 = r2.getNone()
        L60:
            r8 = r2
            androidx.compose.ui.graphics.Shadow r2 = r1.getShadow()
            if (r2 != 0) goto L6d
            androidx.compose.ui.graphics.Shadow$Companion r2 = androidx.compose.ui.graphics.Shadow.Companion
            androidx.compose.ui.graphics.Shadow r2 = r2.getNone()
        L6d:
            r7 = r2
            androidx.compose.ui.graphics.drawscope.DrawStyle r2 = r1.getDrawStyle()
            if (r2 != 0) goto L78
            androidx.compose.ui.graphics.drawscope.Fill r2 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r2 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r2
        L78:
            r9 = r2
            androidx.compose.ui.graphics.Brush r5 = r1.getBrush()     // Catch: java.lang.Throwable -> Lca
            if (r5 == 0) goto La0
            androidx.compose.ui.text.style.TextForegroundStyle r2 = r1.getTextForegroundStyle$ui_text_release()     // Catch: java.lang.Throwable -> Lca
            androidx.compose.ui.text.style.TextForegroundStyle$Unspecified r3 = androidx.compose.ui.text.style.TextForegroundStyle.Unspecified.INSTANCE     // Catch: java.lang.Throwable -> Lca
            if (r2 == r3) goto L90
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.getTextForegroundStyle$ui_text_release()     // Catch: java.lang.Throwable -> Lca
            float r1 = r1.getAlpha()     // Catch: java.lang.Throwable -> Lca
            goto L92
        L90:
            r1 = 1065353216(0x3f800000, float:1.0)
        L92:
            r6 = r1
            androidx.compose.ui.text.MultiParagraph r3 = r15.getMultiParagraph()     // Catch: java.lang.Throwable -> Lca
            r11 = 64
            r12 = 0
            r10 = 0
            r4 = r14
            androidx.compose.ui.text.MultiParagraph.m5648painthn5TExg$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Lca
            goto Lc4
        La0:
            androidx.compose.ui.text.style.TextForegroundStyle r2 = r1.getTextForegroundStyle$ui_text_release()     // Catch: java.lang.Throwable -> Lca
            androidx.compose.ui.text.style.TextForegroundStyle$Unspecified r3 = androidx.compose.ui.text.style.TextForegroundStyle.Unspecified.INSTANCE     // Catch: java.lang.Throwable -> Lca
            if (r2 == r3) goto Lb1
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.getTextForegroundStyle$ui_text_release()     // Catch: java.lang.Throwable -> Lca
            long r1 = r1.mo6086getColor0d7_KjU()     // Catch: java.lang.Throwable -> Lca
            goto Lb7
        Lb1:
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion     // Catch: java.lang.Throwable -> Lca
            long r1 = r1.m3866getBlack0d7_KjU()     // Catch: java.lang.Throwable -> Lca
        Lb7:
            r5 = r1
            androidx.compose.ui.text.MultiParagraph r3 = r15.getMultiParagraph()     // Catch: java.lang.Throwable -> Lca
            r11 = 32
            r12 = 0
            r10 = 0
            r4 = r14
            androidx.compose.ui.text.MultiParagraph.m5646paintLG529CI$default(r3, r4, r5, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Lca
        Lc4:
            if (r0 == 0) goto Lc9
            r14.restore()
        Lc9:
            return
        Lca:
            r15 = move-exception
            if (r0 == 0) goto Ld0
            r14.restore()
        Ld0:
            throw r15
    }
}
