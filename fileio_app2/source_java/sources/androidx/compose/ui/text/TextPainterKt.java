package androidx.compose.ui.text;
/* compiled from: TextPainter.kt */
@kotlin.Metadata(d1 = {"\u0000\u0096\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001af\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001ah\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0080\u0001\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\u0014\b\u0002\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0(2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010\u0013\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001aj\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020/2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010\u0013\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a&\u00102\u001a\u000203*\u00020\u00062\u0006\u0010+\u001a\u00020,2\u0006\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b4\u00105\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00066"}, d2 = {"clip", "", "Landroidx/compose/ui/graphics/drawscope/DrawTransform;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "drawText", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "brush", "Landroidx/compose/ui/graphics/Brush;", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "alpha", "", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "drawText-LVfH_YU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/graphics/Brush;JFLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "color", "Landroidx/compose/ui/graphics/Color;", "drawText-d8-rzKo", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextLayoutResult;JJFLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "textMeasurer", "Landroidx/compose/ui/text/TextMeasurer;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "size", "Landroidx/compose/ui/geometry/Size;", "drawText-JFhB2K4", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextMeasurer;Landroidx/compose/ui/text/AnnotatedString;JLandroidx/compose/ui/text/TextStyle;IZILjava/util/List;JI)V", "", "drawText-TPWCCtM", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextMeasurer;Ljava/lang/String;JLandroidx/compose/ui/text/TextStyle;IZIJI)V", "textLayoutConstraints", "Landroidx/compose/ui/unit/Constraints;", "textLayoutConstraints-v_w8tDc", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJ)J", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextPainterKt {
    private static final void clip(androidx.compose.ui.graphics.drawscope.DrawTransform r9, androidx.compose.ui.text.TextLayoutResult r10) {
            boolean r0 = r10.getHasVisualOverflow()
            if (r0 == 0) goto L36
            androidx.compose.ui.text.TextLayoutInput r0 = r10.getLayoutInput()
            int r0 = r0.m5753getOverflowgIe3tQ8()
            androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r1 = r1.m6239getVisiblegIe3tQ8()
            boolean r0 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r0, r1)
            if (r0 != 0) goto L36
            long r0 = r10.m5757getSizeYbymL2g()
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            float r4 = (float) r0
            long r0 = r10.m5757getSizeYbymL2g()
            int r10 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            float r5 = (float) r10
            r7 = 16
            r8 = 0
            r2 = 0
            r3 = 0
            r6 = 0
            r1 = r9
            androidx.compose.ui.graphics.drawscope.DrawTransform.m4453clipRectN_I0leg$default(r1, r2, r3, r4, r5, r6, r7, r8)
        L36:
            return
    }

    /* renamed from: drawText-JFhB2K4  reason: not valid java name */
    public static final void m5763drawTextJFhB2K4(androidx.compose.ui.graphics.drawscope.DrawScope r18, androidx.compose.ui.text.TextMeasurer r19, androidx.compose.ui.text.AnnotatedString r20, long r21, androidx.compose.ui.text.TextStyle r23, int r24, boolean r25, int r26, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r27, long r28, int r30) {
            r0 = r18
            r1 = r21
            r3 = r28
            long r10 = m5771textLayoutConstraintsv_w8tDc(r0, r3, r1)
            androidx.compose.ui.unit.LayoutDirection r12 = r18.getLayoutDirection()
            r13 = r0
            androidx.compose.ui.unit.Density r13 = (androidx.compose.ui.unit.Density) r13
            r16 = 1536(0x600, float:2.152E-42)
            r17 = 0
            r14 = 0
            r15 = 0
            r3 = r19
            r4 = r20
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            androidx.compose.ui.text.TextLayoutResult r3 = androidx.compose.ui.text.TextMeasurer.m5760measurexDpz5zY$default(r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17)
            androidx.compose.ui.graphics.drawscope.DrawContext r4 = r18.getDrawContext()
            long r5 = r4.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r7 = r4.getCanvas()
            r7.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r7 = r4.getTransform()     // Catch: java.lang.Throwable -> L7e
            float r8 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r21)     // Catch: java.lang.Throwable -> L7e
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r21)     // Catch: java.lang.Throwable -> L7e
            r7.translate(r8, r1)     // Catch: java.lang.Throwable -> L7e
            clip(r7, r3)     // Catch: java.lang.Throwable -> L7e
            androidx.compose.ui.text.MultiParagraph r1 = r3.getMultiParagraph()     // Catch: java.lang.Throwable -> L7e
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r18.getDrawContext()     // Catch: java.lang.Throwable -> L7e
            androidx.compose.ui.graphics.Canvas r0 = r0.getCanvas()     // Catch: java.lang.Throwable -> L7e
            r2 = 30
            r3 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r18 = r1
            r19 = r0
            r20 = r7
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r30
            r26 = r2
            r27 = r3
            androidx.compose.ui.text.MultiParagraph.m5646paintLG529CI$default(r18, r19, r20, r22, r23, r24, r25, r26, r27)     // Catch: java.lang.Throwable -> L7e
            androidx.compose.ui.graphics.Canvas r0 = r4.getCanvas()
            r0.restore()
            r4.mo4318setSizeuvyYCjk(r5)
            return
        L7e:
            r0 = move-exception
            androidx.compose.ui.graphics.Canvas r1 = r4.getCanvas()
            r1.restore()
            r4.mo4318setSizeuvyYCjk(r5)
            throw r0
    }

    /* renamed from: drawText-JFhB2K4$default  reason: not valid java name */
    public static /* synthetic */ void m5764drawTextJFhB2K4$default(androidx.compose.ui.graphics.drawscope.DrawScope r16, androidx.compose.ui.text.TextMeasurer r17, androidx.compose.ui.text.AnnotatedString r18, long r19, androidx.compose.ui.text.TextStyle r21, int r22, boolean r23, int r24, java.util.List r25, long r26, int r28, int r29, java.lang.Object r30) {
            r0 = r29
            r1 = r0 & 4
            if (r1 == 0) goto Le
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            r6 = r1
            goto L10
        Le:
            r6 = r19
        L10:
            r1 = r0 & 8
            if (r1 == 0) goto L1c
            androidx.compose.ui.text.TextStyle$Companion r1 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r1 = r1.getDefault()
            r8 = r1
            goto L1e
        L1c:
            r8 = r21
        L1e:
            r1 = r0 & 16
            if (r1 == 0) goto L2a
            androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r1 = r1.m6237getClipgIe3tQ8()
            r9 = r1
            goto L2c
        L2a:
            r9 = r22
        L2c:
            r1 = r0 & 32
            if (r1 == 0) goto L33
            r1 = 1
            r10 = r1
            goto L35
        L33:
            r10 = r23
        L35:
            r1 = r0 & 64
            if (r1 == 0) goto L3e
            r1 = 2147483647(0x7fffffff, float:NaN)
            r11 = r1
            goto L40
        L3e:
            r11 = r24
        L40:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L4a
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r12 = r1
            goto L4c
        L4a:
            r12 = r25
        L4c:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L58
            androidx.compose.ui.geometry.Size$Companion r1 = androidx.compose.ui.geometry.Size.Companion
            long r1 = r1.m3676getUnspecifiedNHjbRc()
            r13 = r1
            goto L5a
        L58:
            r13 = r26
        L5a:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L66
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r15 = r0
            goto L68
        L66:
            r15 = r28
        L68:
            r3 = r16
            r4 = r17
            r5 = r18
            m5763drawTextJFhB2K4(r3, r4, r5, r6, r8, r9, r10, r11, r12, r13, r15)
            return
    }

    /* renamed from: drawText-LVfH_YU  reason: not valid java name */
    public static final void m5765drawTextLVfH_YU(androidx.compose.ui.graphics.drawscope.DrawScope r12, androidx.compose.ui.text.TextLayoutResult r13, androidx.compose.ui.graphics.Brush r14, long r15, float r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.text.style.TextDecoration r19, androidx.compose.ui.graphics.drawscope.DrawStyle r20, int r21) {
            if (r18 != 0) goto L10
            androidx.compose.ui.text.TextLayoutInput r0 = r13.getLayoutInput()
            androidx.compose.ui.text.TextStyle r0 = r0.getStyle()
            androidx.compose.ui.graphics.Shadow r0 = r0.getShadow()
            r5 = r0
            goto L12
        L10:
            r5 = r18
        L12:
            if (r19 != 0) goto L22
            androidx.compose.ui.text.TextLayoutInput r0 = r13.getLayoutInput()
            androidx.compose.ui.text.TextStyle r0 = r0.getStyle()
            androidx.compose.ui.text.style.TextDecoration r0 = r0.getTextDecoration()
            r6 = r0
            goto L24
        L22:
            r6 = r19
        L24:
            if (r20 != 0) goto L34
            androidx.compose.ui.text.TextLayoutInput r0 = r13.getLayoutInput()
            androidx.compose.ui.text.TextStyle r0 = r0.getStyle()
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r0.getDrawStyle()
            r7 = r0
            goto L36
        L34:
            r7 = r20
        L36:
            androidx.compose.ui.graphics.drawscope.DrawContext r9 = r12.getDrawContext()
            long r10 = r9.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r0 = r9.getCanvas()
            r0.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r0 = r9.getTransform()     // Catch: java.lang.Throwable -> L8c
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r15)     // Catch: java.lang.Throwable -> L8c
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r15)     // Catch: java.lang.Throwable -> L8c
            r0.translate(r1, r2)     // Catch: java.lang.Throwable -> L8c
            r1 = r13
            clip(r0, r13)     // Catch: java.lang.Throwable -> L8c
            androidx.compose.ui.text.MultiParagraph r0 = r13.getMultiParagraph()     // Catch: java.lang.Throwable -> L8c
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r12.getDrawContext()     // Catch: java.lang.Throwable -> L8c
            androidx.compose.ui.graphics.Canvas r2 = r2.getCanvas()     // Catch: java.lang.Throwable -> L8c
            boolean r3 = java.lang.Float.isNaN(r17)     // Catch: java.lang.Throwable -> L8c
            if (r3 != 0) goto L6d
            r4 = r17
            goto L7a
        L6d:
            androidx.compose.ui.text.TextLayoutInput r1 = r13.getLayoutInput()     // Catch: java.lang.Throwable -> L8c
            androidx.compose.ui.text.TextStyle r1 = r1.getStyle()     // Catch: java.lang.Throwable -> L8c
            float r1 = r1.getAlpha()     // Catch: java.lang.Throwable -> L8c
            r4 = r1
        L7a:
            r1 = r0
            r3 = r14
            r8 = r21
            r1.m5655painthn5TExg(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L8c
            androidx.compose.ui.graphics.Canvas r0 = r9.getCanvas()
            r0.restore()
            r9.mo4318setSizeuvyYCjk(r10)
            return
        L8c:
            r0 = move-exception
            androidx.compose.ui.graphics.Canvas r1 = r9.getCanvas()
            r1.restore()
            r9.mo4318setSizeuvyYCjk(r10)
            throw r0
    }

    /* renamed from: drawText-LVfH_YU$default  reason: not valid java name */
    public static /* synthetic */ void m5766drawTextLVfH_YU$default(androidx.compose.ui.graphics.drawscope.DrawScope r13, androidx.compose.ui.text.TextLayoutResult r14, androidx.compose.ui.graphics.Brush r15, long r16, float r18, androidx.compose.ui.graphics.Shadow r19, androidx.compose.ui.text.style.TextDecoration r20, androidx.compose.ui.graphics.drawscope.DrawStyle r21, int r22, int r23, java.lang.Object r24) {
            r0 = r23
            r1 = r0 & 4
            if (r1 == 0) goto Le
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            r6 = r1
            goto L10
        Le:
            r6 = r16
        L10:
            r1 = r0 & 8
            if (r1 == 0) goto L18
            r1 = 2143289344(0x7fc00000, float:NaN)
            r8 = r1
            goto L1a
        L18:
            r8 = r18
        L1a:
            r1 = r0 & 16
            r2 = 0
            if (r1 == 0) goto L21
            r9 = r2
            goto L23
        L21:
            r9 = r19
        L23:
            r1 = r0 & 32
            if (r1 == 0) goto L29
            r10 = r2
            goto L2b
        L29:
            r10 = r20
        L2b:
            r1 = r0 & 64
            if (r1 == 0) goto L31
            r11 = r2
            goto L33
        L31:
            r11 = r21
        L33:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L3f
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r12 = r0
            goto L41
        L3f:
            r12 = r22
        L41:
            r3 = r13
            r4 = r14
            r5 = r15
            m5765drawTextLVfH_YU(r3, r4, r5, r6, r8, r9, r10, r11, r12)
            return
    }

    /* renamed from: drawText-TPWCCtM  reason: not valid java name */
    public static final void m5767drawTextTPWCCtM(androidx.compose.ui.graphics.drawscope.DrawScope r19, androidx.compose.ui.text.TextMeasurer r20, java.lang.String r21, long r22, androidx.compose.ui.text.TextStyle r24, int r25, boolean r26, int r27, long r28, int r30) {
            r0 = r19
            androidx.compose.ui.text.AnnotatedString r7 = new androidx.compose.ui.text.AnnotatedString
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r1 = r7
            r2 = r21
            r1.<init>(r2, r3, r4, r5, r6)
            r14 = r22
            r1 = r28
            long r8 = m5771textLayoutConstraintsv_w8tDc(r0, r1, r14)
            androidx.compose.ui.unit.LayoutDirection r10 = r19.getLayoutDirection()
            r11 = r0
            androidx.compose.ui.unit.Density r11 = (androidx.compose.ui.unit.Density) r11
            r16 = 1568(0x620, float:2.197E-42)
            r17 = 0
            r12 = 0
            r13 = 0
            r18 = 0
            r1 = r20
            r2 = r7
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r27
            r7 = r12
            r12 = r13
            r13 = r18
            r14 = r16
            r15 = r17
            androidx.compose.ui.text.TextLayoutResult r1 = androidx.compose.ui.text.TextMeasurer.m5760measurexDpz5zY$default(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11, r12, r13, r14, r15)
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r19.getDrawContext()
            long r3 = r2.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r5 = r2.getCanvas()
            r5.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r5 = r2.getTransform()     // Catch: java.lang.Throwable -> L91
            float r6 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r22)     // Catch: java.lang.Throwable -> L91
            float r7 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r22)     // Catch: java.lang.Throwable -> L91
            r5.translate(r6, r7)     // Catch: java.lang.Throwable -> L91
            clip(r5, r1)     // Catch: java.lang.Throwable -> L91
            androidx.compose.ui.text.MultiParagraph r1 = r1.getMultiParagraph()     // Catch: java.lang.Throwable -> L91
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r19.getDrawContext()     // Catch: java.lang.Throwable -> L91
            androidx.compose.ui.graphics.Canvas r0 = r0.getCanvas()     // Catch: java.lang.Throwable -> L91
            r5 = 30
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r19 = r1
            r20 = r0
            r21 = r7
            r23 = r9
            r24 = r10
            r25 = r11
            r26 = r30
            r27 = r5
            r28 = r6
            androidx.compose.ui.text.MultiParagraph.m5646paintLG529CI$default(r19, r20, r21, r23, r24, r25, r26, r27, r28)     // Catch: java.lang.Throwable -> L91
            androidx.compose.ui.graphics.Canvas r0 = r2.getCanvas()
            r0.restore()
            r2.mo4318setSizeuvyYCjk(r3)
            return
        L91:
            r0 = move-exception
            androidx.compose.ui.graphics.Canvas r1 = r2.getCanvas()
            r1.restore()
            r2.mo4318setSizeuvyYCjk(r3)
            throw r0
    }

    /* renamed from: drawText-TPWCCtM$default  reason: not valid java name */
    public static /* synthetic */ void m5768drawTextTPWCCtM$default(androidx.compose.ui.graphics.drawscope.DrawScope r15, androidx.compose.ui.text.TextMeasurer r16, java.lang.String r17, long r18, androidx.compose.ui.text.TextStyle r20, int r21, boolean r22, int r23, long r24, int r26, int r27, java.lang.Object r28) {
            r0 = r27
            r1 = r0 & 4
            if (r1 == 0) goto Le
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            r6 = r1
            goto L10
        Le:
            r6 = r18
        L10:
            r1 = r0 & 8
            if (r1 == 0) goto L1c
            androidx.compose.ui.text.TextStyle$Companion r1 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r1 = r1.getDefault()
            r8 = r1
            goto L1e
        L1c:
            r8 = r20
        L1e:
            r1 = r0 & 16
            if (r1 == 0) goto L2a
            androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r1 = r1.m6237getClipgIe3tQ8()
            r9 = r1
            goto L2c
        L2a:
            r9 = r21
        L2c:
            r1 = r0 & 32
            if (r1 == 0) goto L33
            r1 = 1
            r10 = r1
            goto L35
        L33:
            r10 = r22
        L35:
            r1 = r0 & 64
            if (r1 == 0) goto L3e
            r1 = 2147483647(0x7fffffff, float:NaN)
            r11 = r1
            goto L40
        L3e:
            r11 = r23
        L40:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L4c
            androidx.compose.ui.geometry.Size$Companion r1 = androidx.compose.ui.geometry.Size.Companion
            long r1 = r1.m3676getUnspecifiedNHjbRc()
            r12 = r1
            goto L4e
        L4c:
            r12 = r24
        L4e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L5a
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r14 = r0
            goto L5c
        L5a:
            r14 = r26
        L5c:
            r3 = r15
            r4 = r16
            r5 = r17
            m5767drawTextTPWCCtM(r3, r4, r5, r6, r8, r9, r10, r11, r12, r14)
            return
    }

    /* renamed from: drawText-d8-rzKo  reason: not valid java name */
    public static final void m5769drawTextd8rzKo(androidx.compose.ui.graphics.drawscope.DrawScope r11, androidx.compose.ui.text.TextLayoutResult r12, long r13, long r15, float r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.text.style.TextDecoration r19, androidx.compose.ui.graphics.drawscope.DrawStyle r20, int r21) {
            if (r18 != 0) goto Lf
            androidx.compose.ui.text.TextLayoutInput r0 = r12.getLayoutInput()
            androidx.compose.ui.text.TextStyle r0 = r0.getStyle()
            androidx.compose.ui.graphics.Shadow r0 = r0.getShadow()
            goto L11
        Lf:
            r0 = r18
        L11:
            if (r19 != 0) goto L20
            androidx.compose.ui.text.TextLayoutInput r1 = r12.getLayoutInput()
            androidx.compose.ui.text.TextStyle r1 = r1.getStyle()
            androidx.compose.ui.text.style.TextDecoration r1 = r1.getTextDecoration()
            goto L22
        L20:
            r1 = r19
        L22:
            if (r20 != 0) goto L31
            androidx.compose.ui.text.TextLayoutInput r2 = r12.getLayoutInput()
            androidx.compose.ui.text.TextStyle r2 = r2.getStyle()
            androidx.compose.ui.graphics.drawscope.DrawStyle r2 = r2.getDrawStyle()
            goto L33
        L31:
            r2 = r20
        L33:
            androidx.compose.ui.graphics.drawscope.DrawContext r3 = r11.getDrawContext()
            long r4 = r3.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r6 = r3.getCanvas()
            r6.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r6 = r3.getTransform()     // Catch: java.lang.Throwable -> Ld6
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r15)     // Catch: java.lang.Throwable -> Ld6
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r15)     // Catch: java.lang.Throwable -> Ld6
            r6.translate(r7, r8)     // Catch: java.lang.Throwable -> Ld6
            r7 = r12
            clip(r6, r12)     // Catch: java.lang.Throwable -> Ld6
            androidx.compose.ui.text.TextLayoutInput r6 = r12.getLayoutInput()     // Catch: java.lang.Throwable -> Ld6
            androidx.compose.ui.text.TextStyle r6 = r6.getStyle()     // Catch: java.lang.Throwable -> Ld6
            androidx.compose.ui.graphics.Brush r6 = r6.getBrush()     // Catch: java.lang.Throwable -> Ld6
            r8 = 16
            if (r6 == 0) goto L99
            int r10 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r10 != 0) goto L99
            androidx.compose.ui.text.MultiParagraph r8 = r12.getMultiParagraph()     // Catch: java.lang.Throwable -> Ld6
            androidx.compose.ui.graphics.drawscope.DrawContext r9 = r11.getDrawContext()     // Catch: java.lang.Throwable -> Ld6
            androidx.compose.ui.graphics.Canvas r9 = r9.getCanvas()     // Catch: java.lang.Throwable -> Ld6
            boolean r10 = java.lang.Float.isNaN(r17)     // Catch: java.lang.Throwable -> Ld6
            if (r10 != 0) goto L7e
            r7 = r17
            goto L8a
        L7e:
            androidx.compose.ui.text.TextLayoutInput r7 = r12.getLayoutInput()     // Catch: java.lang.Throwable -> Ld6
            androidx.compose.ui.text.TextStyle r7 = r7.getStyle()     // Catch: java.lang.Throwable -> Ld6
            float r7 = r7.getAlpha()     // Catch: java.lang.Throwable -> Ld6
        L8a:
            r11 = r8
            r12 = r9
            r13 = r6
            r14 = r7
            r15 = r0
            r16 = r1
            r17 = r2
            r18 = r21
            r11.m5655painthn5TExg(r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> Ld6
            goto Lcb
        L99:
            androidx.compose.ui.text.MultiParagraph r6 = r12.getMultiParagraph()     // Catch: java.lang.Throwable -> Ld6
            androidx.compose.ui.graphics.drawscope.DrawContext r10 = r11.getDrawContext()     // Catch: java.lang.Throwable -> Ld6
            androidx.compose.ui.graphics.Canvas r10 = r10.getCanvas()     // Catch: java.lang.Throwable -> Ld6
            int r8 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r8 == 0) goto Lad
            r7 = r13
        Laa:
            r9 = r17
            goto Lba
        Lad:
            androidx.compose.ui.text.TextLayoutInput r7 = r12.getLayoutInput()     // Catch: java.lang.Throwable -> Ld6
            androidx.compose.ui.text.TextStyle r7 = r7.getStyle()     // Catch: java.lang.Throwable -> Ld6
            long r7 = r7.m5814getColor0d7_KjU()     // Catch: java.lang.Throwable -> Ld6
            goto Laa
        Lba:
            long r7 = androidx.compose.ui.text.style.TextDrawStyleKt.m6208modulateDxMtmZc(r7, r9)     // Catch: java.lang.Throwable -> Ld6
            r11 = r6
            r12 = r10
            r13 = r7
            r15 = r0
            r16 = r1
            r17 = r2
            r18 = r21
            r11.m5653paintLG529CI(r12, r13, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> Ld6
        Lcb:
            androidx.compose.ui.graphics.Canvas r0 = r3.getCanvas()
            r0.restore()
            r3.mo4318setSizeuvyYCjk(r4)
            return
        Ld6:
            r0 = move-exception
            androidx.compose.ui.graphics.Canvas r1 = r3.getCanvas()
            r1.restore()
            r3.mo4318setSizeuvyYCjk(r4)
            throw r0
    }

    /* renamed from: drawText-d8-rzKo$default  reason: not valid java name */
    public static /* synthetic */ void m5770drawTextd8rzKo$default(androidx.compose.ui.graphics.drawscope.DrawScope r10, androidx.compose.ui.text.TextLayoutResult r11, long r12, long r14, float r16, androidx.compose.ui.graphics.Shadow r17, androidx.compose.ui.text.style.TextDecoration r18, androidx.compose.ui.graphics.drawscope.DrawStyle r19, int r20, int r21, java.lang.Object r22) {
            r0 = r21
            r1 = r0 & 2
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Le
        Ld:
            r1 = r12
        Le:
            r3 = r0 & 4
            if (r3 == 0) goto L19
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r3.m3615getZeroF1C5BW0()
            goto L1a
        L19:
            r3 = r14
        L1a:
            r5 = r0 & 8
            if (r5 == 0) goto L21
            r5 = 2143289344(0x7fc00000, float:NaN)
            goto L23
        L21:
            r5 = r16
        L23:
            r6 = r0 & 16
            r7 = 0
            if (r6 == 0) goto L2a
            r6 = r7
            goto L2c
        L2a:
            r6 = r17
        L2c:
            r8 = r0 & 32
            if (r8 == 0) goto L32
            r8 = r7
            goto L34
        L32:
            r8 = r18
        L34:
            r9 = r0 & 64
            if (r9 == 0) goto L39
            goto L3b
        L39:
            r7 = r19
        L3b:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L46
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            goto L48
        L46:
            r0 = r20
        L48:
            r12 = r10
            r13 = r11
            r14 = r1
            r16 = r3
            r18 = r5
            r19 = r6
            r20 = r8
            r21 = r7
            r22 = r0
            m5769drawTextd8rzKo(r12, r13, r14, r16, r18, r19, r20, r21, r22)
            return
    }

    /* renamed from: textLayoutConstraints-v_w8tDc  reason: not valid java name */
    private static final long m5771textLayoutConstraintsv_w8tDc(androidx.compose.ui.graphics.drawscope.DrawScope r4, long r5, long r7) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto Lb
            goto L15
        Lb:
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r5)
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L2f
        L15:
            long r2 = r4.mo4396getSizeNHjbRc()
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            float r2 = r2 - r3
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r2 = java.lang.Math.round(r2)
            r3 = r2
            r2 = r1
            goto L3e
        L2f:
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r5)
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r2 = java.lang.Math.round(r2)
            r3 = r2
        L3e:
            if (r0 != 0) goto L41
            goto L4b
        L41:
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r5)
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L63
        L4b:
            long r4 = r4.mo4396getSizeNHjbRc()
            float r4 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            float r4 = r4 - r5
            double r4 = (double) r4
            double r4 = java.lang.Math.ceil(r4)
            float r4 = (float) r4
            int r4 = java.lang.Math.round(r4)
            goto L72
        L63:
            float r4 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r5)
            double r4 = (double) r4
            double r4 = java.lang.Math.ceil(r4)
            float r4 = (float) r4
            int r1 = java.lang.Math.round(r4)
            r4 = r1
        L72:
            long r4 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r2, r3, r1, r4)
            return r4
    }
}
