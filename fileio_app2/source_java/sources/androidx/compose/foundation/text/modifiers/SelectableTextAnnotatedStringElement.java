package androidx.compose.foundation.text.modifiers;
/* compiled from: SelectableTextAnnotatedStringElement.kt */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u00ad\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010\u0015\u0012\u001e\b\u0002\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0015\u0012\u0004\u0012\u00020\f\u0018\u00010\n\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010\u001eJ\t\u0010 \u001a\u00020\u0004HÂ\u0003J\u001f\u0010!\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0015\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÂ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u001bHÂ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u001dHÂ\u0003J\t\u0010$\u001a\u00020\u0006HÂ\u0003J\t\u0010%\u001a\u00020\bHÂ\u0003J\u0017\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÂ\u0003J\u0016\u0010'\u001a\u00020\u000eHÂ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\t\u0010*\u001a\u00020\u0010HÂ\u0003J\t\u0010+\u001a\u00020\u0012HÂ\u0003J\t\u0010,\u001a\u00020\u0012HÂ\u0003J\u0017\u0010-\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010\u0015HÂ\u0003JÁ\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010\u00152\u001e\b\u0002\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0015\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b/\u00100J\b\u00101\u001a\u00020\u0002H\u0016J\u0013\u00102\u001a\u00020\u00102\b\u00103\u001a\u0004\u0018\u000104H\u0096\u0002J\b\u00105\u001a\u00020\u0012H\u0016J\t\u00106\u001a\u000207HÖ\u0001J\u0010\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020\u0002H\u0016J\f\u0010:\u001a\u00020\f*\u00020;H\u0016R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0015\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u00020\u000eX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001fR\u001c\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006<"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringNode;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "onTextLayout", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "onPlaceholderLayout", "Landroidx/compose/ui/geometry/Rect;", "selectionController", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "I", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component5-gIe3tQ8", "()I", "component6", "component7", "component8", "component9", "copy", "copy-VhcvRP8", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;)Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "create", "equals", "other", "", "hashCode", "toString", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectableTextAnnotatedStringElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringNode> {
    public static final int $stable = 0;
    private final androidx.compose.ui.graphics.ColorProducer color;
    private final androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
    private final int maxLines;
    private final int minLines;
    private final kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> onPlaceholderLayout;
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

    private SelectableTextAnnotatedStringElement(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r4, int r5, boolean r6, int r7, int r8, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r9, kotlin.jvm.functions.Function1<? super java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r10, androidx.compose.foundation.text.modifiers.SelectionController r11, androidx.compose.ui.graphics.ColorProducer r12) {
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
            return
    }

    public /* synthetic */ SelectableTextAnnotatedStringElement(androidx.compose.ui.text.AnnotatedString r18, androidx.compose.ui.text.TextStyle r19, androidx.compose.ui.text.font.FontFamily.Resolver r20, kotlin.jvm.functions.Function1 r21, int r22, boolean r23, int r24, int r25, java.util.List r26, kotlin.jvm.functions.Function1 r27, androidx.compose.foundation.text.modifiers.SelectionController r28, androidx.compose.ui.graphics.ColorProducer r29, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
            r17 = this;
            r0 = r30
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L9
            r7 = r2
            goto Lb
        L9:
            r7 = r21
        Lb:
            r1 = r0 & 16
            if (r1 == 0) goto L17
            androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r1 = r1.m6237getClipgIe3tQ8()
            r8 = r1
            goto L19
        L17:
            r8 = r22
        L19:
            r1 = r0 & 32
            r3 = 1
            if (r1 == 0) goto L20
            r9 = r3
            goto L22
        L20:
            r9 = r23
        L22:
            r1 = r0 & 64
            if (r1 == 0) goto L2b
            r1 = 2147483647(0x7fffffff, float:NaN)
            r10 = r1
            goto L2d
        L2b:
            r10 = r24
        L2d:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L33
            r11 = r3
            goto L35
        L33:
            r11 = r25
        L35:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L3b
            r12 = r2
            goto L3d
        L3b:
            r12 = r26
        L3d:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L43
            r13 = r2
            goto L45
        L43:
            r13 = r27
        L45:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L4b
            r14 = r2
            goto L4d
        L4b:
            r14 = r28
        L4d:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L53
            r15 = r2
            goto L55
        L53:
            r15 = r29
        L55:
            r16 = 0
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
    }

    public /* synthetic */ SelectableTextAnnotatedStringElement(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, kotlin.jvm.functions.Function1 r4, int r5, boolean r6, int r7, int r8, java.util.List r9, kotlin.jvm.functions.Function1 r10, androidx.compose.foundation.text.modifiers.SelectionController r11, androidx.compose.ui.graphics.ColorProducer r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    private final androidx.compose.ui.text.AnnotatedString component1() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.text
            return r0
    }

    private final kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> component10() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r0 = r1.onPlaceholderLayout
            return r0
    }

    private final androidx.compose.foundation.text.modifiers.SelectionController component11() {
            r1 = this;
            androidx.compose.foundation.text.modifiers.SelectionController r0 = r1.selectionController
            return r0
    }

    private final androidx.compose.ui.graphics.ColorProducer component12() {
            r1 = this;
            androidx.compose.ui.graphics.ColorProducer r0 = r1.color
            return r0
    }

    private final androidx.compose.ui.text.TextStyle component2() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.style
            return r0
    }

    private final androidx.compose.ui.text.font.FontFamily.Resolver component3() {
            r1 = this;
            androidx.compose.ui.text.font.FontFamily$Resolver r0 = r1.fontFamilyResolver
            return r0
    }

    private final kotlin.jvm.functions.Function1<androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> component4() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r0 = r1.onTextLayout
            return r0
    }

    /* renamed from: component5-gIe3tQ8  reason: not valid java name */
    private final int m1316component5gIe3tQ8() {
            r1 = this;
            int r0 = r1.overflow
            return r0
    }

    private final boolean component6() {
            r1 = this;
            boolean r0 = r1.softWrap
            return r0
    }

    private final int component7() {
            r1 = this;
            int r0 = r1.maxLines
            return r0
    }

    private final int component8() {
            r1 = this;
            int r0 = r1.minLines
            return r0
    }

    private final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> component9() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r0 = r1.placeholders
            return r0
    }

    /* renamed from: copy-VhcvRP8$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement m1317copyVhcvRP8$default(androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement r13, androidx.compose.ui.text.AnnotatedString r14, androidx.compose.ui.text.TextStyle r15, androidx.compose.ui.text.font.FontFamily.Resolver r16, kotlin.jvm.functions.Function1 r17, int r18, boolean r19, int r20, int r21, java.util.List r22, kotlin.jvm.functions.Function1 r23, androidx.compose.foundation.text.modifiers.SelectionController r24, androidx.compose.ui.graphics.ColorProducer r25, int r26, java.lang.Object r27) {
            r0 = r13
            r1 = r26
            r2 = r1 & 1
            if (r2 == 0) goto La
            androidx.compose.ui.text.AnnotatedString r2 = r0.text
            goto Lb
        La:
            r2 = r14
        Lb:
            r3 = r1 & 2
            if (r3 == 0) goto L12
            androidx.compose.ui.text.TextStyle r3 = r0.style
            goto L13
        L12:
            r3 = r15
        L13:
            r4 = r1 & 4
            if (r4 == 0) goto L1a
            androidx.compose.ui.text.font.FontFamily$Resolver r4 = r0.fontFamilyResolver
            goto L1c
        L1a:
            r4 = r16
        L1c:
            r5 = r1 & 8
            if (r5 == 0) goto L23
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r5 = r0.onTextLayout
            goto L25
        L23:
            r5 = r17
        L25:
            r6 = r1 & 16
            if (r6 == 0) goto L2c
            int r6 = r0.overflow
            goto L2e
        L2c:
            r6 = r18
        L2e:
            r7 = r1 & 32
            if (r7 == 0) goto L35
            boolean r7 = r0.softWrap
            goto L37
        L35:
            r7 = r19
        L37:
            r8 = r1 & 64
            if (r8 == 0) goto L3e
            int r8 = r0.maxLines
            goto L40
        L3e:
            r8 = r20
        L40:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L47
            int r9 = r0.minLines
            goto L49
        L47:
            r9 = r21
        L49:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L50
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r10 = r0.placeholders
            goto L52
        L50:
            r10 = r22
        L52:
            r11 = r1 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L59
            kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r11 = r0.onPlaceholderLayout
            goto L5b
        L59:
            r11 = r23
        L5b:
            r12 = r1 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L62
            androidx.compose.foundation.text.modifiers.SelectionController r12 = r0.selectionController
            goto L64
        L62:
            r12 = r24
        L64:
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L6b
            androidx.compose.ui.graphics.ColorProducer r1 = r0.color
            goto L6d
        L6b:
            r1 = r25
        L6d:
            r14 = r2
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r12
            r25 = r1
            androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement r0 = r13.m1318copyVhcvRP8(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return r0
    }

    /* renamed from: copy-VhcvRP8  reason: not valid java name */
    public final androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement m1318copyVhcvRP8(androidx.compose.ui.text.AnnotatedString r16, androidx.compose.ui.text.TextStyle r17, androidx.compose.ui.text.font.FontFamily.Resolver r18, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r19, int r20, boolean r21, int r22, int r23, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r24, kotlin.jvm.functions.Function1<? super java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r25, androidx.compose.foundation.text.modifiers.SelectionController r26, androidx.compose.ui.graphics.ColorProducer r27) {
            r15 = this;
            androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement r14 = new androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement
            r13 = 0
            r0 = r14
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r11 = r26
            r12 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r14
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringNode create() {
            r18 = this;
            r0 = r18
            androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringNode r17 = new androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringNode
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
            r15 = 4096(0x1000, float:5.74E-42)
            r16 = 0
            r14 = 0
            r1 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r17
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringNode create() {
            r1 = this;
            androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.graphics.ColorProducer r1 = r4.color
            androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement r5 = (androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement) r5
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
            int r1 = r4.overflow
            int r3 = r5.overflow
            boolean r1 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r1, r3)
            if (r1 != 0) goto L55
            return r2
        L55:
            boolean r1 = r4.softWrap
            boolean r3 = r5.softWrap
            if (r1 == r3) goto L5c
            return r2
        L5c:
            int r1 = r4.maxLines
            int r3 = r5.maxLines
            if (r1 == r3) goto L63
            return r2
        L63:
            int r1 = r4.minLines
            int r3 = r5.minLines
            if (r1 == r3) goto L6a
            return r2
        L6a:
            kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r1 = r4.onPlaceholderLayout
            kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r3 = r5.onPlaceholderLayout
            if (r1 == r3) goto L71
            return r2
        L71:
            androidx.compose.foundation.text.modifiers.SelectionController r1 = r4.selectionController
            androidx.compose.foundation.text.modifiers.SelectionController r5 = r5.selectionController
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L7c
            return r2
        L7c:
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
            if (r1 == 0) goto L73
            int r2 = r1.hashCode()
        L73:
            int r0 = r0 + r2
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r1) {
            r0 = this;
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SelectableTextAnnotatedStringElement(text="
            r0.<init>(r1)
            androidx.compose.ui.text.AnnotatedString r1 = r3.text
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", style="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.style
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontFamilyResolver="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.font.FontFamily$Resolver r2 = r3.fontFamilyResolver
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", onTextLayout="
            java.lang.StringBuilder r1 = r1.append(r2)
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r2 = r3.onTextLayout
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", overflow="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.overflow
            java.lang.String r2 = androidx.compose.ui.text.style.TextOverflow.m6232toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", softWrap="
            java.lang.StringBuilder r1 = r1.append(r2)
            boolean r2 = r3.softWrap
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", maxLines="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.maxLines
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", minLines="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.minLines
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", placeholders="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r2 = r3.placeholders
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", onPlaceholderLayout="
            java.lang.StringBuilder r1 = r1.append(r2)
            kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r2 = r3.onPlaceholderLayout
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", selectionController="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.foundation.text.modifiers.SelectionController r2 = r3.selectionController
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", color="
            r1.append(r2)
            androidx.compose.ui.graphics.ColorProducer r1 = r3.color
            java.lang.StringBuilder r1 = r0.append(r1)
            r2 = 41
            r1.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringNode r14) {
            r13 = this;
            androidx.compose.ui.text.AnnotatedString r1 = r13.text
            androidx.compose.ui.text.TextStyle r2 = r13.style
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r3 = r13.placeholders
            int r4 = r13.minLines
            int r5 = r13.maxLines
            boolean r6 = r13.softWrap
            androidx.compose.ui.text.font.FontFamily$Resolver r7 = r13.fontFamilyResolver
            int r8 = r13.overflow
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r9 = r13.onTextLayout
            kotlin.jvm.functions.Function1<java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r10 = r13.onPlaceholderLayout
            androidx.compose.foundation.text.modifiers.SelectionController r11 = r13.selectionController
            androidx.compose.ui.graphics.ColorProducer r12 = r13.color
            r0 = r14
            r0.m1319updateL09Iy8E(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringNode r1) {
            r0 = this;
            androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringNode r1 = (androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringNode) r1
            r0.update2(r1)
            return
    }
}
