package androidx.compose.foundation.text.modifiers;
/* compiled from: SelectableTextAnnotatedStringNode.kt */
@kotlin.Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BÅ\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0018\u00010\u0017\u0012\u001e\b\u0002\u0010\u001a\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0017\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¢\u0006\u0002\u0010\"J\u0010\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'H\u0016J¦\u0001\u0010(\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0014\u0010\u0016\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0018\u00010\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u001c\u0010\u001a\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0017\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u001fø\u0001\u0000¢\u0006\u0004\b*\u0010+J\f\u0010,\u001a\u00020\u000e*\u00020-H\u0016J\u001c\u0010.\u001a\u00020\u0014*\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0014H\u0016J\u001c\u00103\u001a\u00020\u0014*\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00104\u001a\u00020\u0014H\u0016J&\u00105\u001a\u000206*\u0002072\u0006\u00100\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0016ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u001c\u0010=\u001a\u00020\u0014*\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0014H\u0016J\u001c\u0010>\u001a\u00020\u0014*\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00104\u001a\u00020\u0014H\u0016R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006?"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "onTextLayout", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "onPlaceholderLayout", "Landroidx/compose/ui/geometry/Rect;", "selectionController", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "overrideColor", "Landroidx/compose/ui/graphics/ColorProducer;", "onShowTranslation", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "delegate", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode;", "onGloballyPositioned", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "update", "color", "update-L09Iy8E", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;IIZLandroidx/compose/ui/text/font/FontFamily$Resolver;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;)V", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "maxIntrinsicHeight", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectableTextAnnotatedStringNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.LayoutModifierNode, androidx.compose.ui.node.DrawModifierNode, androidx.compose.ui.node.GlobalPositionAwareModifierNode {
    public static final int $stable = 8;
    private final androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode delegate;
    private kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode.TextSubstitutionValue, kotlin.Unit> onShowTranslation;
    private androidx.compose.foundation.text.modifiers.SelectionController selectionController;

    static {
            return
    }

    private SelectableTextAnnotatedStringNode(androidx.compose.ui.text.AnnotatedString r18, androidx.compose.ui.text.TextStyle r19, androidx.compose.ui.text.font.FontFamily.Resolver r20, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r21, int r22, boolean r23, int r24, int r25, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r26, kotlin.jvm.functions.Function1<? super java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r27, androidx.compose.foundation.text.modifiers.SelectionController r28, androidx.compose.ui.graphics.ColorProducer r29, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode.TextSubstitutionValue, kotlin.Unit> r30) {
            r17 = this;
            r0 = r17
            r17.<init>()
            r1 = r28
            r0.selectionController = r1
            r1 = r30
            r0.onShowTranslation = r1
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r16 = new androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode
            androidx.compose.foundation.text.modifiers.SelectionController r12 = r0.selectionController
            kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$TextSubstitutionValue, kotlin.Unit> r14 = r0.onShowTranslation
            r15 = 0
            r1 = r16
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r13 = r29
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = r16
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.DelegatableNode r1 = r0.delegate(r1)
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r1 = (androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode) r1
            r0.delegate = r1
            androidx.compose.foundation.text.modifiers.SelectionController r1 = r0.selectionController
            if (r1 == 0) goto L40
            return
        L40:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Do not use SelectionCapableStaticTextModifier unless selectionController != null"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public /* synthetic */ SelectableTextAnnotatedStringNode(androidx.compose.ui.text.AnnotatedString r19, androidx.compose.ui.text.TextStyle r20, androidx.compose.ui.text.font.FontFamily.Resolver r21, kotlin.jvm.functions.Function1 r22, int r23, boolean r24, int r25, int r26, java.util.List r27, kotlin.jvm.functions.Function1 r28, androidx.compose.foundation.text.modifiers.SelectionController r29, androidx.compose.ui.graphics.ColorProducer r30, kotlin.jvm.functions.Function1 r31, int r32, kotlin.jvm.internal.DefaultConstructorMarker r33) {
            r18 = this;
            r0 = r32
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L9
            r7 = r2
            goto Lb
        L9:
            r7 = r22
        Lb:
            r1 = r0 & 16
            if (r1 == 0) goto L17
            androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r1 = r1.m6237getClipgIe3tQ8()
            r8 = r1
            goto L19
        L17:
            r8 = r23
        L19:
            r1 = r0 & 32
            r3 = 1
            if (r1 == 0) goto L20
            r9 = r3
            goto L22
        L20:
            r9 = r24
        L22:
            r1 = r0 & 64
            if (r1 == 0) goto L2b
            r1 = 2147483647(0x7fffffff, float:NaN)
            r10 = r1
            goto L2d
        L2b:
            r10 = r25
        L2d:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L33
            r11 = r3
            goto L35
        L33:
            r11 = r26
        L35:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L3b
            r12 = r2
            goto L3d
        L3b:
            r12 = r27
        L3d:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L43
            r13 = r2
            goto L45
        L43:
            r13 = r28
        L45:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L4b
            r14 = r2
            goto L4d
        L4b:
            r14 = r29
        L4d:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L53
            r15 = r2
            goto L55
        L53:
            r15 = r30
        L55:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L5c
            r16 = r2
            goto L5e
        L5c:
            r16 = r31
        L5e:
            r17 = 0
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
    }

    public /* synthetic */ SelectableTextAnnotatedStringNode(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, kotlin.jvm.functions.Function1 r4, int r5, boolean r6, int r7, int r8, java.util.List r9, kotlin.jvm.functions.Function1 r10, androidx.compose.foundation.text.modifiers.SelectionController r11, androidx.compose.ui.graphics.ColorProducer r12, kotlin.jvm.functions.Function1 r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r2) {
            r1 = this;
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r0 = r1.delegate
            r0.drawNonExtension(r2)
            return
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r0 = r1.delegate
            int r2 = r0.maxIntrinsicHeightNonExtension(r2, r3, r4)
            return r2
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r0 = r1.delegate
            int r2 = r0.maxIntrinsicWidthNonExtension(r2, r3, r4)
            return r2
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r2, androidx.compose.ui.layout.Measurable r3, long r4) {
            r1 = this;
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r0 = r1.delegate
            androidx.compose.ui.layout.MeasureResult r2 = r0.m1320measureNonExtension3p2s80s(r2, r3, r4)
            return r2
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r0 = r1.delegate
            int r2 = r0.minIntrinsicHeightNonExtension(r2, r3, r4)
            return r2
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r0 = r1.delegate
            int r2 = r0.minIntrinsicWidthNonExtension(r2, r3, r4)
            return r2
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.foundation.text.modifiers.SelectionController r0 = r1.selectionController
            if (r0 == 0) goto L7
            r0.updateGlobalPosition(r2)
        L7:
            return
    }

    /* renamed from: update-L09Iy8E  reason: not valid java name */
    public final void m1319updateL09Iy8E(androidx.compose.ui.text.AnnotatedString r14, androidx.compose.ui.text.TextStyle r15, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r16, int r17, int r18, boolean r19, androidx.compose.ui.text.font.FontFamily.Resolver r20, int r21, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r22, kotlin.jvm.functions.Function1<? super java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r23, androidx.compose.foundation.text.modifiers.SelectionController r24, androidx.compose.ui.graphics.ColorProducer r25) {
            r13 = this;
            r0 = r13
            r1 = r24
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r2 = r0.delegate
            r4 = r15
            r3 = r25
            boolean r11 = r2.updateDraw(r3, r15)
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r3 = r0.delegate
            r5 = r14
            boolean r12 = r3.updateText$foundation_release(r14)
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r3 = r0.delegate
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            boolean r3 = r3.m1321updateLayoutRelatedArgsMPT68mk(r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r4 = r0.delegate
            kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$TextSubstitutionValue, kotlin.Unit> r5 = r0.onShowTranslation
            r6 = r22
            r7 = r23
            boolean r4 = r4.updateCallbacks(r6, r7, r1, r5)
            r2.doInvalidations(r11, r12, r3, r4)
            r0.selectionController = r1
            r1 = r0
            androidx.compose.ui.node.LayoutModifierNode r1 = (androidx.compose.ui.node.LayoutModifierNode) r1
            androidx.compose.ui.node.LayoutModifierNodeKt.invalidateMeasurement(r1)
            return
    }
}
