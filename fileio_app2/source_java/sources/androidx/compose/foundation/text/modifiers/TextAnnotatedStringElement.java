package androidx.compose.foundation.text.modifiers;
/* compiled from: TextAnnotatedStringElement.kt */
@kotlin.Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010\u0015\u0012\u001e\b\u0002\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0015\u0012\u0004\u0012\u00020\f\u0018\u00010\n\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\u0010 J\b\u0010\"\u001a\u00020\u0002H\u0016J\u0013\u0010#\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\b\u0010&\u001a\u00020\u0012H\u0016J\u0010\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0002H\u0016J\f\u0010)\u001a\u00020\f*\u00020*H\u0016R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0015\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u00020\u000eX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010!R\u001c\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "onTextLayout", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "onPlaceholderLayout", "Landroidx/compose/ui/geometry/Rect;", "selectionController", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "onShowTranslation", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "I", "create", "equals", "other", "", "hashCode", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextAnnotatedStringElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode> {
    public static final int $stable = 0;
    private final androidx.compose.ui.graphics.ColorProducer color;
    private final androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
    private final int maxLines;
    private final int minLines;
    private final kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> onPlaceholderLayout;
    private final kotlin.jvm.functions.Function1<androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode.TextSubstitutionValue, kotlin.Unit> onShowTranslation;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> onTextLayout;
    private final int overflow;
    private final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> placeholders;
    private final androidx.compose.foundation.text.modifiers.SelectionController selectionController;
    private final boolean softWrap;
    private final androidx.compose.ui.text.TextStyle style;
    private final androidx.compose.ui.text.AnnotatedString text;

    static {
            return
    }

    private TextAnnotatedStringElement(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r4, int r5, boolean r6, int r7, int r8, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r9, kotlin.jvm.functions.Function1<? super java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r10, androidx.compose.foundation.text.modifiers.SelectionController r11, androidx.compose.ui.graphics.ColorProducer r12, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode.TextSubstitutionValue, kotlin.Unit> r13) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r0.style = r2
            r0.fontFamilyResolver = r3
            r0.onTextLayout = r4
            r0.overflow = r5
            r0.softWrap = r6
            r0.maxLines = r7
            r0.minLines = r8
            r0.placeholders = r9
            r0.onPlaceholderLayout = r10
            r0.selectionController = r11
            r0.color = r12
            r0.onShowTranslation = r13
            return
    }

    public /* synthetic */ TextAnnotatedStringElement(androidx.compose.ui.text.AnnotatedString r19, androidx.compose.ui.text.TextStyle r20, androidx.compose.ui.text.font.FontFamily.Resolver r21, kotlin.jvm.functions.Function1 r22, int r23, boolean r24, int r25, int r26, java.util.List r27, kotlin.jvm.functions.Function1 r28, androidx.compose.foundation.text.modifiers.SelectionController r29, androidx.compose.ui.graphics.ColorProducer r30, kotlin.jvm.functions.Function1 r31, int r32, kotlin.jvm.internal.DefaultConstructorMarker r33) {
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

    public /* synthetic */ TextAnnotatedStringElement(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, kotlin.jvm.functions.Function1 r4, int r5, boolean r6, int r7, int r8, java.util.List r9, kotlin.jvm.functions.Function1 r10, androidx.compose.foundation.text.modifiers.SelectionController r11, androidx.compose.ui.graphics.ColorProducer r12, kotlin.jvm.functions.Function1 r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode create() {
            r17 = this;
            r0 = r17
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r16 = new androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode
            androidx.compose.ui.text.AnnotatedString r2 = r0.text
            androidx.compose.ui.text.TextStyle r3 = r0.style
            androidx.compose.ui.text.font.FontFamily$Resolver r4 = r0.fontFamilyResolver
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r5 = r0.onTextLayout
            int r6 = r0.overflow
            boolean r7 = r0.softWrap
            int r8 = r0.maxLines
            int r9 = r0.minLines
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r10 = r0.placeholders
            kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r11 = r0.onPlaceholderLayout
            androidx.compose.foundation.text.modifiers.SelectionController r12 = r0.selectionController
            androidx.compose.ui.graphics.ColorProducer r13 = r0.color
            kotlin.jvm.functions.Function1<androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$TextSubstitutionValue, kotlin.Unit> r14 = r0.onShowTranslation
            r15 = 0
            r1 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r16
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode create() {
            r1 = this;
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.graphics.ColorProducer r1 = r4.color
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement r5 = (androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement) r5
            androidx.compose.ui.graphics.ColorProducer r3 = r5.color
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.text.AnnotatedString r1 = r4.text
            androidx.compose.ui.text.AnnotatedString r3 = r5.text
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.ui.text.TextStyle r1 = r4.style
            androidx.compose.ui.text.TextStyle r3 = r5.style
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r1 = r4.placeholders
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r3 = r5.placeholders
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            androidx.compose.ui.text.font.FontFamily$Resolver r1 = r4.fontFamilyResolver
            androidx.compose.ui.text.font.FontFamily$Resolver r3 = r5.fontFamilyResolver
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r1 = r4.onTextLayout
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r3 = r5.onTextLayout
            if (r1 == r3) goto L4a
            return r2
        L4a:
            kotlin.jvm.functions.Function1<androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$TextSubstitutionValue, kotlin.Unit> r1 = r4.onShowTranslation
            kotlin.jvm.functions.Function1<androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$TextSubstitutionValue, kotlin.Unit> r3 = r5.onShowTranslation
            if (r1 == r3) goto L51
            return r2
        L51:
            int r1 = r4.overflow
            int r3 = r5.overflow
            boolean r1 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r1, r3)
            if (r1 != 0) goto L5c
            return r2
        L5c:
            boolean r1 = r4.softWrap
            boolean r3 = r5.softWrap
            if (r1 == r3) goto L63
            return r2
        L63:
            int r1 = r4.maxLines
            int r3 = r5.maxLines
            if (r1 == r3) goto L6a
            return r2
        L6a:
            int r1 = r4.minLines
            int r3 = r5.minLines
            if (r1 == r3) goto L71
            return r2
        L71:
            kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r1 = r4.onPlaceholderLayout
            kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r3 = r5.onPlaceholderLayout
            if (r1 == r3) goto L78
            return r2
        L78:
            androidx.compose.foundation.text.modifiers.SelectionController r1 = r4.selectionController
            androidx.compose.foundation.text.modifiers.SelectionController r5 = r5.selectionController
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L83
            return r2
        L83:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r3.text
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r3.style
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontFamily$Resolver r1 = r3.fontFamilyResolver
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r1 = r3.onTextLayout
            r2 = 0
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r2
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.overflow
            int r1 = androidx.compose.ui.text.style.TextOverflow.m6231hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.softWrap
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.maxLines
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.minLines
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r1 = r3.placeholders
            if (r1 == 0) goto L4d
            int r1 = r1.hashCode()
            goto L4e
        L4d:
            r1 = r2
        L4e:
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r1 = r3.onPlaceholderLayout
            if (r1 == 0) goto L5a
            int r1 = r1.hashCode()
            goto L5b
        L5a:
            r1 = r2
        L5b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.modifiers.SelectionController r1 = r3.selectionController
            if (r1 == 0) goto L67
            int r1 = r1.hashCode()
            goto L68
        L67:
            r1 = r2
        L68:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.ColorProducer r1 = r3.color
            if (r1 == 0) goto L74
            int r1 = r1.hashCode()
            goto L75
        L74:
            r1 = r2
        L75:
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$TextSubstitutionValue, kotlin.Unit> r1 = r3.onShowTranslation
            if (r1 == 0) goto L80
            int r2 = r1.hashCode()
        L80:
            int r0 = r0 + r2
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r1) {
            r0 = this;
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r11) {
            r10 = this;
            androidx.compose.ui.graphics.ColorProducer r0 = r10.color
            androidx.compose.ui.text.TextStyle r1 = r10.style
            boolean r0 = r11.updateDraw(r0, r1)
            androidx.compose.ui.text.AnnotatedString r1 = r10.text
            boolean r1 = r11.updateText$foundation_release(r1)
            androidx.compose.ui.text.TextStyle r3 = r10.style
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r4 = r10.placeholders
            int r5 = r10.minLines
            int r6 = r10.maxLines
            boolean r7 = r10.softWrap
            androidx.compose.ui.text.font.FontFamily$Resolver r8 = r10.fontFamilyResolver
            int r9 = r10.overflow
            r2 = r11
            boolean r2 = r2.m1321updateLayoutRelatedArgsMPT68mk(r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r3 = r10.onTextLayout
            kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r4 = r10.onPlaceholderLayout
            androidx.compose.foundation.text.modifiers.SelectionController r5 = r10.selectionController
            kotlin.jvm.functions.Function1<androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$TextSubstitutionValue, kotlin.Unit> r6 = r10.onShowTranslation
            boolean r3 = r11.updateCallbacks(r3, r4, r5, r6)
            r11.doInvalidations(r0, r1, r2, r3)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r1) {
            r0 = this;
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r1 = (androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode) r1
            r0.update2(r1)
            return
    }
}
