package androidx.compose.ui.text.platform;
/* compiled from: AndroidMultiParagraphDraw.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a^\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aT\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"drawMultiParagraph", "", "Landroidx/compose/ui/text/MultiParagraph;", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "decoration", "Landroidx/compose/ui/text/style/TextDecoration;", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "drawMultiParagraph-7AXcY_I", "(Landroidx/compose/ui/text/MultiParagraph;Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "drawParagraphs", "drawParagraphs-7AXcY_I", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidMultiParagraphDraw_androidKt {
    /* renamed from: drawMultiParagraph-7AXcY_I  reason: not valid java name */
    public static final void m6038drawMultiParagraph7AXcY_I(androidx.compose.ui.text.MultiParagraph r15, androidx.compose.ui.graphics.Canvas r16, androidx.compose.ui.graphics.Brush r17, float r18, androidx.compose.ui.graphics.Shadow r19, androidx.compose.ui.text.style.TextDecoration r20, androidx.compose.ui.graphics.drawscope.DrawStyle r21, int r22) {
            r0 = r17
            r16.save()
            java.util.List r1 = r15.getParagraphInfoList$ui_text_release()
            int r1 = r1.size()
            r2 = 1
            if (r1 > r2) goto L17
            m6040drawParagraphs7AXcY_I(r15, r16, r17, r18, r19, r20, r21, r22)
        L13:
            r8 = r16
            goto La9
        L17:
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.SolidColor
            if (r1 == 0) goto L1f
            m6040drawParagraphs7AXcY_I(r15, r16, r17, r18, r19, r20, r21, r22)
            goto L13
        L1f:
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.ShaderBrush
            if (r1 == 0) goto L13
            java.util.List r1 = r15.getParagraphInfoList$ui_text_release()
            int r2 = r1.size()
            r3 = 0
            r4 = 0
            r5 = r3
            r6 = r4
            r7 = r6
        L30:
            if (r5 >= r2) goto L50
            java.lang.Object r8 = r1.get(r5)
            androidx.compose.ui.text.ParagraphInfo r8 = (androidx.compose.ui.text.ParagraphInfo) r8
            androidx.compose.ui.text.Paragraph r9 = r8.getParagraph()
            float r9 = r9.getHeight()
            float r7 = r7 + r9
            androidx.compose.ui.text.Paragraph r8 = r8.getParagraph()
            float r8 = r8.getWidth()
            float r6 = java.lang.Math.max(r6, r8)
            int r5 = r5 + 1
            goto L30
        L50:
            androidx.compose.ui.graphics.ShaderBrush r0 = (androidx.compose.ui.graphics.ShaderBrush) r0
            long r1 = androidx.compose.ui.geometry.SizeKt.Size(r6, r7)
            android.graphics.Shader r0 = r0.mo3809createShaderuvyYCjk(r1)
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0.getLocalMatrix(r1)
            java.util.List r2 = r15.getParagraphInfoList$ui_text_release()
            int r5 = r2.size()
        L6a:
            if (r3 >= r5) goto L13
            java.lang.Object r6 = r2.get(r3)
            androidx.compose.ui.text.ParagraphInfo r6 = (androidx.compose.ui.text.ParagraphInfo) r6
            androidx.compose.ui.text.Paragraph r7 = r6.getParagraph()
            androidx.compose.ui.graphics.ShaderBrush r8 = androidx.compose.ui.graphics.BrushKt.ShaderBrush(r0)
            r9 = r8
            androidx.compose.ui.graphics.Brush r9 = (androidx.compose.ui.graphics.Brush) r9
            r8 = r16
            r10 = r18
            r11 = r19
            r12 = r20
            r13 = r21
            r14 = r22
            r7.mo5622painthn5TExg(r8, r9, r10, r11, r12, r13, r14)
            androidx.compose.ui.text.Paragraph r7 = r6.getParagraph()
            float r7 = r7.getHeight()
            r8.translate(r4, r7)
            androidx.compose.ui.text.Paragraph r6 = r6.getParagraph()
            float r6 = r6.getHeight()
            float r6 = -r6
            r1.setTranslate(r4, r6)
            r0.setLocalMatrix(r1)
            int r3 = r3 + 1
            goto L6a
        La9:
            r16.restore()
            return
    }

    /* renamed from: drawMultiParagraph-7AXcY_I$default  reason: not valid java name */
    public static /* synthetic */ void m6039drawMultiParagraph7AXcY_I$default(androidx.compose.ui.text.MultiParagraph r9, androidx.compose.ui.graphics.Canvas r10, androidx.compose.ui.graphics.Brush r11, float r12, androidx.compose.ui.graphics.Shadow r13, androidx.compose.ui.text.style.TextDecoration r14, androidx.compose.ui.graphics.drawscope.DrawStyle r15, int r16, int r17, java.lang.Object r18) {
            r0 = r17 & 4
            if (r0 == 0) goto L8
            r0 = 2143289344(0x7fc00000, float:NaN)
            r4 = r0
            goto L9
        L8:
            r4 = r12
        L9:
            r0 = r17 & 8
            r1 = 0
            if (r0 == 0) goto L10
            r5 = r1
            goto L11
        L10:
            r5 = r13
        L11:
            r0 = r17 & 16
            if (r0 == 0) goto L17
            r6 = r1
            goto L18
        L17:
            r6 = r14
        L18:
            r0 = r17 & 32
            if (r0 == 0) goto L1e
            r7 = r1
            goto L1f
        L1e:
            r7 = r15
        L1f:
            r0 = r17 & 64
            if (r0 == 0) goto L2b
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3782getSrcOver0nO6VwU()
            r8 = r0
            goto L2d
        L2b:
            r8 = r16
        L2d:
            r1 = r9
            r2 = r10
            r3 = r11
            m6038drawMultiParagraph7AXcY_I(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    /* renamed from: drawParagraphs-7AXcY_I  reason: not valid java name */
    private static final void m6040drawParagraphs7AXcY_I(androidx.compose.ui.text.MultiParagraph r12, androidx.compose.ui.graphics.Canvas r13, androidx.compose.ui.graphics.Brush r14, float r15, androidx.compose.ui.graphics.Shadow r16, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.drawscope.DrawStyle r18, int r19) {
            java.util.List r0 = r12.getParagraphInfoList$ui_text_release()
            int r1 = r0.size()
            r2 = 0
        L9:
            if (r2 >= r1) goto L32
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.text.ParagraphInfo r3 = (androidx.compose.ui.text.ParagraphInfo) r3
            androidx.compose.ui.text.Paragraph r4 = r3.getParagraph()
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            r10 = r18
            r11 = r19
            r4.mo5622painthn5TExg(r5, r6, r7, r8, r9, r10, r11)
            androidx.compose.ui.text.Paragraph r3 = r3.getParagraph()
            float r3 = r3.getHeight()
            r4 = 0
            r13.translate(r4, r3)
            int r2 = r2 + 1
            goto L9
        L32:
            return
    }
}
