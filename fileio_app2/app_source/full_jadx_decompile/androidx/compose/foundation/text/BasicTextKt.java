package androidx.compose.foundation.text;
/* compiled from: BasicText.kt */
@kotlin.Metadata(d1 = {"\u0000¦\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0084\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0090\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001az\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001ad\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001an\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010 \u001az\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010!\u001a°\u0001\u0010\"\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0006\u0010#\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH\u0003ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a@\u0010,\u001a\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020/\u0012\f\u0012\n\u0012\u0004\u0012\u000201\u0018\u0001000.\u0018\u00010-2\f\u00102\u001a\b\u0012\u0004\u0012\u0002030-2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e00H\u0002\u001a\u001e\u00105\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u000207062\b\u00108\u001a\u0004\u0018\u000109H\u0002\u001aÂ\u0001\u0010:\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%2\u0014\u0010;\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<\u0018\u00010-2\u001c\u0010>\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010?0-\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH\u0002ø\u0001\u0000¢\u0006\u0004\b@\u0010A\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006B²\u0006\n\u0010C\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"BasicText", "", "text", "Landroidx/compose/ui/text/AnnotatedString;", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Landroidx/compose/ui/text/TextStyle;", "onTextLayout", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "inlineContent", "", "", "Landroidx/compose/foundation/text/InlineTextContent;", "BasicText-VhcvRP8", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/runtime/Composer;II)V", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "BasicText-RWo7tUw", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/ColorProducer;Landroidx/compose/runtime/Composer;II)V", "BasicText-4YKlhWE", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;Landroidx/compose/runtime/Composer;II)V", "BasicText-BpD7jsM", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZILandroidx/compose/runtime/Composer;II)V", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/runtime/Composer;II)V", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/ColorProducer;Landroidx/compose/runtime/Composer;II)V", "LayoutWithLinksAndInlineContent", "hasInlineContent", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "selectionController", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "onShowTranslation", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "LayoutWithLinksAndInlineContent-vOo2fZY", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/AnnotatedString;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/TextStyle;IZIILandroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "measureWithTextRangeMeasureConstraints", "", "Lkotlin/Pair;", "Landroidx/compose/ui/layout/Placeable;", "Lkotlin/Function0;", "Landroidx/compose/ui/unit/IntOffset;", "measurables", "Landroidx/compose/ui/layout/Measurable;", "shouldMeasureLinks", "selectionIdSaver", "Landroidx/compose/runtime/saveable/Saver;", "", "selectionRegistrar", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "textModifier", "placeholders", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "onPlaceholderLayout", "Landroidx/compose/ui/geometry/Rect;", "textModifier-cFh6CEA", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "foundation_release", "displayedText"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BasicTextKt {
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* renamed from: BasicText-4YKlhWE  reason: not valid java name */
    public static final /* synthetic */ void m972BasicText4YKlhWE(androidx.compose.ui.text.AnnotatedString r24, androidx.compose.ui.Modifier r25, androidx.compose.ui.text.TextStyle r26, kotlin.jvm.functions.Function1 r27, int r28, boolean r29, int r30, java.util.Map r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r9 = r33
            r10 = r34
            r0 = -648605928(0xffffffffd9570f18, float:-3.7833572E15)
            r1 = r32
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(BasicText)P(7,2,6,3,4:c#ui.text.style.TextOverflow,5,1)303@13046L273:BasicText.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r10 & 1
            if (r2 == 0) goto L1c
            r2 = r9 | 6
            r3 = r2
            r2 = r24
            goto L30
        L1c:
            r2 = r9 & 6
            if (r2 != 0) goto L2d
            r2 = r24
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r9
            goto L30
        L2d:
            r2 = r24
            r3 = r9
        L30:
            r4 = r10 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r5 = r9 & 48
            if (r5 != 0) goto L4a
            r5 = r25
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 32
            goto L48
        L46:
            r6 = 16
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r25
        L4c:
            r6 = r10 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r7 = r9 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r26
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L62
            r8 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r8 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r8
            goto L68
        L66:
            r7 = r26
        L68:
            r8 = r10 & 8
            if (r8 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r11 = r9 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L82
            r11 = r27
            boolean r12 = r1.changedInstance(r11)
            if (r12 == 0) goto L7e
            r12 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r12 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r12
            goto L84
        L82:
            r11 = r27
        L84:
            r12 = r10 & 16
            if (r12 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r13 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9e
            r13 = r28
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L9a
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r14 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r14
            goto La0
        L9e:
            r13 = r28
        La0:
            r14 = r10 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto La8
            r3 = r3 | r15
            goto Lbb
        La8:
            r15 = r15 & r9
            if (r15 != 0) goto Lbb
            r15 = r29
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Lb6
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r16
            goto Lbd
        Lbb:
            r15 = r29
        Lbd:
            r16 = r10 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc8
            r3 = r3 | r17
            r0 = r30
            goto Ldb
        Lc8:
            r17 = r9 & r17
            r0 = r30
            if (r17 != 0) goto Ldb
            boolean r18 = r1.changed(r0)
            if (r18 == 0) goto Ld7
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ld9
        Ld7:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ld9:
            r3 = r3 | r18
        Ldb:
            r0 = r10 & 128(0x80, float:1.8E-43)
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le6
            r3 = r3 | r18
            r2 = r31
            goto Lf9
        Le6:
            r19 = r9 & r18
            r2 = r31
            if (r19 != 0) goto Lf9
            boolean r19 = r1.changedInstance(r2)
            if (r19 == 0) goto Lf5
            r19 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf7
        Lf5:
            r19 = 4194304(0x400000, float:5.877472E-39)
        Lf7:
            r3 = r3 | r19
        Lf9:
            r19 = 4793491(0x492493, float:6.717112E-39)
            r2 = r3 & r19
            r5 = 4793490(0x492492, float:6.71711E-39)
            if (r2 != r5) goto L119
            boolean r2 = r1.getSkipping()
            if (r2 != 0) goto L10a
            goto L119
        L10a:
            r1.skipToGroupEnd()
            r2 = r25
            r8 = r31
            r3 = r7
            r4 = r11
            r5 = r13
            r6 = r15
            r7 = r30
            goto L1a3
        L119:
            if (r4 == 0) goto L120
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L122
        L120:
            r2 = r25
        L122:
            if (r6 == 0) goto L12b
            androidx.compose.ui.text.TextStyle$Companion r4 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r4 = r4.getDefault()
            r7 = r4
        L12b:
            if (r8 == 0) goto L12f
            r4 = 0
            goto L130
        L12f:
            r4 = r11
        L130:
            if (r12 == 0) goto L139
            androidx.compose.ui.text.style.TextOverflow$Companion r5 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r5 = r5.m6237getClipgIe3tQ8()
            goto L13a
        L139:
            r5 = r13
        L13a:
            if (r14 == 0) goto L13e
            r6 = 1
            goto L13f
        L13e:
            r6 = r15
        L13f:
            if (r16 == 0) goto L145
            r8 = 2147483647(0x7fffffff, float:NaN)
            goto L147
        L145:
            r8 = r30
        L147:
            if (r0 == 0) goto L14e
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            goto L150
        L14e:
            r0 = r31
        L150:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L15f
            r11 = -1
            java.lang.String r12 = "androidx.compose.foundation.text.BasicText (BasicText.kt:302)"
            r13 = -648605928(0xffffffffd9570f18, float:-3.7833572E15)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r3, r11, r12)
        L15f:
            r11 = r3 & 14
            r11 = r11 | r18
            r12 = r3 & 112(0x70, float:1.57E-43)
            r11 = r11 | r12
            r12 = r3 & 896(0x380, float:1.256E-42)
            r11 = r11 | r12
            r12 = r3 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r3
            r11 = r11 | r12
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r3
            r11 = r11 | r12
            r12 = 3670016(0x380000, float:5.142788E-39)
            r12 = r12 & r3
            r11 = r11 | r12
            int r3 = r3 << 3
            r12 = 234881024(0xe000000, float:1.5777218E-30)
            r3 = r3 & r12
            r22 = r11 | r3
            r23 = 512(0x200, float:7.17E-43)
            r18 = 1
            r20 = 0
            r11 = r24
            r12 = r2
            r13 = r7
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r8
            r19 = r0
            r21 = r1
            m975BasicTextRWo7tUw(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1a0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1a0:
            r3 = r7
            r7 = r8
            r8 = r0
        L1a3:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L1ba
            androidx.compose.foundation.text.BasicTextKt$BasicText$5 r12 = new androidx.compose.foundation.text.BasicTextKt$BasicText$5
            r0 = r12
            r1 = r24
            r9 = r33
            r10 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L1ba:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compat")
    /* renamed from: BasicText-4YKlhWE  reason: not valid java name */
    public static final /* synthetic */ void m973BasicText4YKlhWE(java.lang.String r25, androidx.compose.ui.Modifier r26, androidx.compose.ui.text.TextStyle r27, kotlin.jvm.functions.Function1 r28, int r29, boolean r30, int r31, int r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
            r9 = r34
            r10 = r35
            r0 = 1542716361(0x5bf3fbc9, float:1.3735052E17)
            r1 = r33
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(BasicText)P(7,2,6,3,4:c#ui.text.style.TextOverflow,5)327@13717L86:BasicText.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r10 & 1
            if (r2 == 0) goto L1c
            r2 = r9 | 6
            r3 = r2
            r2 = r25
            goto L30
        L1c:
            r2 = r9 & 6
            if (r2 != 0) goto L2d
            r2 = r25
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r9
            goto L30
        L2d:
            r2 = r25
            r3 = r9
        L30:
            r4 = r10 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r5 = r9 & 48
            if (r5 != 0) goto L4a
            r5 = r26
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 32
            goto L48
        L46:
            r6 = 16
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r26
        L4c:
            r6 = r10 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r7 = r9 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r27
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L62
            r8 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r8 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r8
            goto L68
        L66:
            r7 = r27
        L68:
            r8 = r10 & 8
            if (r8 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r11 = r9 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L82
            r11 = r28
            boolean r12 = r1.changedInstance(r11)
            if (r12 == 0) goto L7e
            r12 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r12 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r12
            goto L84
        L82:
            r11 = r28
        L84:
            r12 = r10 & 16
            if (r12 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r13 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9e
            r13 = r29
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L9a
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r14 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r14
            goto La0
        L9e:
            r13 = r29
        La0:
            r14 = r10 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto La8
            r3 = r3 | r15
            goto Lbb
        La8:
            r15 = r15 & r9
            if (r15 != 0) goto Lbb
            r15 = r30
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Lb6
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r16
            goto Lbd
        Lbb:
            r15 = r30
        Lbd:
            r16 = r10 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc8
            r3 = r3 | r17
            r0 = r31
            goto Ldb
        Lc8:
            r17 = r9 & r17
            r0 = r31
            if (r17 != 0) goto Ldb
            boolean r18 = r1.changed(r0)
            if (r18 == 0) goto Ld7
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ld9
        Ld7:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ld9:
            r3 = r3 | r18
        Ldb:
            r0 = r10 & 128(0x80, float:1.8E-43)
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le6
            r3 = r3 | r18
            r2 = r32
            goto Lf9
        Le6:
            r18 = r9 & r18
            r2 = r32
            if (r18 != 0) goto Lf9
            boolean r18 = r1.changed(r2)
            if (r18 == 0) goto Lf5
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf7
        Lf5:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lf7:
            r3 = r3 | r18
        Lf9:
            r18 = 4793491(0x492493, float:6.717112E-39)
            r2 = r3 & r18
            r5 = 4793490(0x492492, float:6.71711E-39)
            if (r2 != r5) goto L119
            boolean r2 = r1.getSkipping()
            if (r2 != 0) goto L10a
            goto L119
        L10a:
            r1.skipToGroupEnd()
            r2 = r26
            r8 = r32
            r3 = r7
            r4 = r11
            r5 = r13
            r6 = r15
            r7 = r31
            goto L189
        L119:
            if (r4 == 0) goto L120
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L122
        L120:
            r2 = r26
        L122:
            if (r6 == 0) goto L12b
            androidx.compose.ui.text.TextStyle$Companion r4 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r4 = r4.getDefault()
            r7 = r4
        L12b:
            if (r8 == 0) goto L12f
            r4 = 0
            goto L130
        L12f:
            r4 = r11
        L130:
            if (r12 == 0) goto L139
            androidx.compose.ui.text.style.TextOverflow$Companion r5 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r5 = r5.m6237getClipgIe3tQ8()
            goto L13a
        L139:
            r5 = r13
        L13a:
            r6 = 1
            if (r14 == 0) goto L13f
            r8 = r6
            goto L140
        L13f:
            r8 = r15
        L140:
            if (r16 == 0) goto L148
            r11 = 2147483647(0x7fffffff, float:NaN)
            r23 = r11
            goto L14a
        L148:
            r23 = r31
        L14a:
            if (r0 == 0) goto L14d
            goto L14f
        L14d:
            r6 = r32
        L14f:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L15e
            r0 = -1
            java.lang.String r11 = "androidx.compose.foundation.text.BasicText (BasicText.kt:327)"
            r12 = 1542716361(0x5bf3fbc9, float:1.3735052E17)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r3, r0, r11)
        L15e:
            r0 = 33554430(0x1fffffe, float:9.4039537E-38)
            r21 = r3 & r0
            r22 = 256(0x100, float:3.59E-43)
            r19 = 0
            r11 = r25
            r12 = r2
            r13 = r7
            r14 = r4
            r15 = r5
            r16 = r8
            r17 = r23
            r18 = r6
            r20 = r1
            m977BasicTextVhcvRP8(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L181
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L181:
            r3 = r7
            r7 = r23
            r24 = r8
            r8 = r6
            r6 = r24
        L189:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L1a0
            androidx.compose.foundation.text.BasicTextKt$BasicText$6 r12 = new androidx.compose.foundation.text.BasicTextKt$BasicText$6
            r0 = r12
            r1 = r25
            r9 = r34
            r10 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L1a0:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* renamed from: BasicText-BpD7jsM  reason: not valid java name */
    public static final /* synthetic */ void m974BasicTextBpD7jsM(java.lang.String r21, androidx.compose.ui.Modifier r22, androidx.compose.ui.text.TextStyle r23, kotlin.jvm.functions.Function1 r24, int r25, boolean r26, int r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
            r8 = r29
            r0 = 1022429478(0x3cf10926, float:0.029423308)
            r1 = r28
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(BasicText)P(6,1,5,2,3:c#ui.text.style.TextOverflow,4)279@12355L234:BasicText.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r30 & 1
            if (r2 == 0) goto L1a
            r2 = r8 | 6
            r3 = r2
            r2 = r21
            goto L2e
        L1a:
            r2 = r8 & 6
            if (r2 != 0) goto L2b
            r2 = r21
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r8
            goto L2e
        L2b:
            r2 = r21
            r3 = r8
        L2e:
            r4 = r30 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r5 = r8 & 48
            if (r5 != 0) goto L48
            r5 = r22
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L44
            r6 = 32
            goto L46
        L44:
            r6 = 16
        L46:
            r3 = r3 | r6
            goto L4a
        L48:
            r5 = r22
        L4a:
            r6 = r30 & 4
            if (r6 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L64
            r7 = r23
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L60
            r9 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r9 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r9
            goto L66
        L64:
            r7 = r23
        L66:
            r9 = r30 & 8
            if (r9 == 0) goto L6d
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6d:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L80
            r10 = r24
            boolean r11 = r1.changedInstance(r10)
            if (r11 == 0) goto L7c
            r11 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7c:
            r11 = 1024(0x400, float:1.435E-42)
        L7e:
            r3 = r3 | r11
            goto L82
        L80:
            r10 = r24
        L82:
            r11 = r30 & 16
            if (r11 == 0) goto L89
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9c
        L89:
            r12 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9c
            r12 = r25
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L98
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L9a
        L98:
            r13 = 8192(0x2000, float:1.148E-41)
        L9a:
            r3 = r3 | r13
            goto L9e
        L9c:
            r12 = r25
        L9e:
            r13 = r30 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La6
            r3 = r3 | r14
            goto Lb8
        La6:
            r14 = r14 & r8
            if (r14 != 0) goto Lb8
            r14 = r26
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb4
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb6
        Lb4:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb6:
            r3 = r3 | r15
            goto Lba
        Lb8:
            r14 = r26
        Lba:
            r15 = r30 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lc5
            r3 = r3 | r16
            r0 = r27
            goto Ld8
        Lc5:
            r16 = r8 & r16
            r0 = r27
            if (r16 != 0) goto Ld8
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Ld4
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld6
        Ld4:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld6:
            r3 = r3 | r17
        Ld8:
            r17 = 599187(0x92493, float:8.3964E-40)
            r0 = r3 & r17
            r2 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r2) goto Lf5
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le9
            goto Lf5
        Le9:
            r1.skipToGroupEnd()
            r2 = r5
            r3 = r7
            r4 = r10
            r5 = r12
            r6 = r14
            r7 = r27
            goto L16f
        Lf5:
            if (r4 == 0) goto Lfc
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto Lfd
        Lfc:
            r0 = r5
        Lfd:
            if (r6 == 0) goto L106
            androidx.compose.ui.text.TextStyle$Companion r2 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r2 = r2.getDefault()
            r7 = r2
        L106:
            if (r9 == 0) goto L10a
            r2 = 0
            goto L10b
        L10a:
            r2 = r10
        L10b:
            if (r11 == 0) goto L114
            androidx.compose.ui.text.style.TextOverflow$Companion r4 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r4 = r4.m6237getClipgIe3tQ8()
            goto L115
        L114:
            r4 = r12
        L115:
            if (r13 == 0) goto L119
            r5 = 1
            goto L11a
        L119:
            r5 = r14
        L11a:
            if (r15 == 0) goto L120
            r6 = 2147483647(0x7fffffff, float:NaN)
            goto L122
        L120:
            r6 = r27
        L122:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L131
            r9 = -1
            java.lang.String r10 = "androidx.compose.foundation.text.BasicText (BasicText.kt:278)"
            r11 = 1022429478(0x3cf10926, float:0.029423308)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r3, r9, r10)
        L131:
            r9 = r3 & 14
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r9 = r9 | r10
            r10 = r3 & 112(0x70, float:1.57E-43)
            r9 = r9 | r10
            r10 = r3 & 896(0x380, float:1.256E-42)
            r9 = r9 | r10
            r10 = r3 & 7168(0x1c00, float:1.0045E-41)
            r9 = r9 | r10
            r10 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r3
            r9 = r9 | r10
            r10 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r3
            r9 = r9 | r10
            r10 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r10
            r19 = r9 | r3
            r20 = 256(0x100, float:3.59E-43)
            r16 = 1
            r17 = 0
            r9 = r21
            r10 = r0
            r11 = r7
            r12 = r2
            r13 = r4
            r14 = r5
            r15 = r6
            r18 = r1
            m977BasicTextVhcvRP8(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L169
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L169:
            r3 = r7
            r7 = r6
            r6 = r5
            r5 = r4
            r4 = r2
            r2 = r0
        L16f:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L186
            androidx.compose.foundation.text.BasicTextKt$BasicText$4 r11 = new androidx.compose.foundation.text.BasicTextKt$BasicText$4
            r0 = r11
            r1 = r21
            r8 = r29
            r9 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L186:
            return
    }

    /* renamed from: BasicText-RWo7tUw  reason: not valid java name */
    public static final void m975BasicTextRWo7tUw(androidx.compose.ui.text.AnnotatedString r52, androidx.compose.ui.Modifier r53, androidx.compose.ui.text.TextStyle r54, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r55, int r56, boolean r57, int r58, int r59, java.util.Map<java.lang.String, androidx.compose.foundation.text.InlineTextContent> r60, androidx.compose.ui.graphics.ColorProducer r61, androidx.compose.runtime.Composer r62, int r63, int r64) {
            r14 = r52
            r15 = r63
            r13 = r64
            r0 = -1064305212(0xffffffffc08ffdc4, float:-4.4997272)
            r1 = r62
            androidx.compose.runtime.Composer r12 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(BasicText)P(9,4,8,5,6:c#ui.text.style.TextOverflow,7,2,3,1)196@9257L7:BasicText.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r13 & 1
            if (r1 == 0) goto L1b
            r1 = r15 | 6
            goto L2b
        L1b:
            r1 = r15 & 6
            if (r1 != 0) goto L2a
            boolean r1 = r12.changed(r14)
            if (r1 == 0) goto L27
            r1 = 4
            goto L28
        L27:
            r1 = 2
        L28:
            r1 = r1 | r15
            goto L2b
        L2a:
            r1 = r15
        L2b:
            r4 = r13 & 2
            if (r4 == 0) goto L32
            r1 = r1 | 48
            goto L45
        L32:
            r5 = r15 & 48
            if (r5 != 0) goto L45
            r5 = r53
            boolean r6 = r12.changed(r5)
            if (r6 == 0) goto L41
            r6 = 32
            goto L43
        L41:
            r6 = 16
        L43:
            r1 = r1 | r6
            goto L47
        L45:
            r5 = r53
        L47:
            r6 = r13 & 4
            if (r6 == 0) goto L4e
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L61
        L4e:
            r7 = r15 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L61
            r7 = r54
            boolean r8 = r12.changed(r7)
            if (r8 == 0) goto L5d
            r8 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r8 = 128(0x80, float:1.8E-43)
        L5f:
            r1 = r1 | r8
            goto L63
        L61:
            r7 = r54
        L63:
            r8 = r13 & 8
            if (r8 == 0) goto L6a
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7d
        L6a:
            r9 = r15 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7d
            r9 = r55
            boolean r10 = r12.changedInstance(r9)
            if (r10 == 0) goto L79
            r10 = 2048(0x800, float:2.87E-42)
            goto L7b
        L79:
            r10 = 1024(0x400, float:1.435E-42)
        L7b:
            r1 = r1 | r10
            goto L7f
        L7d:
            r9 = r55
        L7f:
            r10 = r13 & 16
            if (r10 == 0) goto L86
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L86:
            r11 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9a
            r11 = r56
            boolean r16 = r12.changed(r11)
            if (r16 == 0) goto L95
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L95:
            r16 = 8192(0x2000, float:1.148E-41)
        L97:
            r1 = r1 | r16
            goto L9c
        L9a:
            r11 = r56
        L9c:
            r16 = r13 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto La7
            r1 = r1 | r17
            r3 = r57
            goto Lba
        La7:
            r17 = r15 & r17
            r3 = r57
            if (r17 != 0) goto Lba
            boolean r17 = r12.changed(r3)
            if (r17 == 0) goto Lb6
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r1 = r1 | r17
        Lba:
            r17 = r13 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto Lc5
            r1 = r1 | r18
            r2 = r58
            goto Ld8
        Lc5:
            r18 = r15 & r18
            r2 = r58
            if (r18 != 0) goto Ld8
            boolean r19 = r12.changed(r2)
            if (r19 == 0) goto Ld4
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto Ld6
        Ld4:
            r19 = 524288(0x80000, float:7.34684E-40)
        Ld6:
            r1 = r1 | r19
        Ld8:
            r0 = r13 & 128(0x80, float:1.8E-43)
            r20 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le3
            r1 = r1 | r20
            r2 = r59
            goto Lf6
        Le3:
            r20 = r15 & r20
            r2 = r59
            if (r20 != 0) goto Lf6
            boolean r20 = r12.changed(r2)
            if (r20 == 0) goto Lf2
            r20 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf4
        Lf2:
            r20 = 4194304(0x400000, float:5.877472E-39)
        Lf4:
            r1 = r1 | r20
        Lf6:
            r2 = r13 & 256(0x100, float:3.59E-43)
            r20 = 100663296(0x6000000, float:2.4074124E-35)
            if (r2 == 0) goto L101
            r1 = r1 | r20
            r3 = r60
            goto L114
        L101:
            r20 = r15 & r20
            r3 = r60
            if (r20 != 0) goto L114
            boolean r20 = r12.changedInstance(r3)
            if (r20 == 0) goto L110
            r20 = 67108864(0x4000000, float:1.5046328E-36)
            goto L112
        L110:
            r20 = 33554432(0x2000000, float:9.403955E-38)
        L112:
            r1 = r1 | r20
        L114:
            r3 = r13 & 512(0x200, float:7.17E-43)
            r20 = 805306368(0x30000000, float:4.656613E-10)
            if (r3 == 0) goto L11f
            r1 = r1 | r20
            r5 = r61
            goto L132
        L11f:
            r20 = r15 & r20
            r5 = r61
            if (r20 != 0) goto L132
            boolean r20 = r12.changedInstance(r5)
            if (r20 == 0) goto L12e
            r20 = 536870912(0x20000000, float:1.0842022E-19)
            goto L130
        L12e:
            r20 = 268435456(0x10000000, float:2.524355E-29)
        L130:
            r1 = r1 | r20
        L132:
            r20 = 306783379(0x12492493, float:6.34695E-28)
            r5 = r1 & r20
            r7 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r7) goto L158
            boolean r5 = r12.getSkipping()
            if (r5 != 0) goto L143
            goto L158
        L143:
            r12.skipToGroupEnd()
            r2 = r53
            r3 = r54
            r6 = r57
            r7 = r58
            r8 = r59
            r48 = r60
            r10 = r61
            r5 = r11
            r4 = r12
            goto L494
        L158:
            if (r4 == 0) goto L161
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            r43 = r4
            goto L163
        L161:
            r43 = r53
        L163:
            if (r6 == 0) goto L16e
            androidx.compose.ui.text.TextStyle$Companion r4 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r4 = r4.getDefault()
            r44 = r4
            goto L170
        L16e:
            r44 = r54
        L170:
            if (r8 == 0) goto L175
            r45 = 0
            goto L177
        L175:
            r45 = r9
        L177:
            if (r10 == 0) goto L182
            androidx.compose.ui.text.style.TextOverflow$Companion r5 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r5 = r5.m6237getClipgIe3tQ8()
            r46 = r5
            goto L184
        L182:
            r46 = r11
        L184:
            if (r16 == 0) goto L189
            r47 = 1
            goto L18b
        L189:
            r47 = r57
        L18b:
            if (r17 == 0) goto L192
            r6 = 2147483647(0x7fffffff, float:NaN)
            r11 = r6
            goto L194
        L192:
            r11 = r58
        L194:
            if (r0 == 0) goto L198
            r10 = 1
            goto L19a
        L198:
            r10 = r59
        L19a:
            if (r2 == 0) goto L1a3
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            r48 = r0
            goto L1a5
        L1a3:
            r48 = r60
        L1a5:
            if (r3 == 0) goto L1aa
            r49 = 0
            goto L1ac
        L1aa:
            r49 = r61
        L1ac:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1bb
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.BasicText (BasicText.kt:191)"
            r3 = -1064305212(0xffffffffc08ffdc4, float:-4.4997272)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r0, r2)
        L1bb:
            androidx.compose.foundation.text.HeightInLinesModifierKt.validateMinMaxLines(r10, r11)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.foundation.text.selection.SelectionRegistrarKt.getLocalSelectionRegistrar()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r3)
            java.lang.Object r0 = r12.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.foundation.text.selection.SelectionRegistrar r0 = (androidx.compose.foundation.text.selection.SelectionRegistrar) r0
            java.lang.String r6 = "CC(remember):BasicText.kt#9igjgp"
            if (r0 == 0) goto L291
            r7 = -1584983428(0xffffffffa187127c, float:-9.152849E-19)
            r12.startReplaceGroup(r7)
            java.lang.String r7 = "198@9393L7,200@9539L69,200@9456L152,203@9617L234"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r7)
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.getLocalTextSelectionColors()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r3)
            java.lang.Object r7 = r12.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.foundation.text.selection.TextSelectionColors r7 = (androidx.compose.foundation.text.selection.TextSelectionColors) r7
            long r7 = r7.m1409getBackgroundColor0d7_KjU()
            java.lang.Object[] r9 = new java.lang.Object[]{r0}
            androidx.compose.runtime.saveable.Saver r16 = selectionIdSaver(r0)
            r5 = -328216839(0xffffffffec6fcef9, float:-1.1596427E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r5, r6)
            boolean r5 = r12.changedInstance(r0)
            java.lang.Object r4 = r12.rememberedValue()
            if (r5 != 0) goto L21a
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto L224
        L21a:
            androidx.compose.foundation.text.BasicTextKt$BasicText$selectionController$selectableId$2$1 r4 = new androidx.compose.foundation.text.BasicTextKt$BasicText$selectionController$selectableId$2$1
            r4.<init>(r0)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r12.updateRememberedValue(r4)
        L224:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r5 = 0
            r20 = 4
            r21 = 0
            r53 = r9
            r54 = r16
            r55 = r21
            r56 = r4
            r57 = r12
            r58 = r5
            r59 = r20
            java.lang.Object r4 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r53, r54, r55, r56, r57, r58, r59)
            java.lang.Number r4 = (java.lang.Number) r4
            long r4 = r4.longValue()
            r9 = -328214178(0xffffffffec6fd95e, float:-1.159839E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r9, r6)
            boolean r9 = r12.changed(r4)
            boolean r16 = r12.changed(r0)
            r9 = r9 | r16
            boolean r16 = r12.changed(r7)
            r9 = r9 | r16
            java.lang.Object r2 = r12.rememberedValue()
            if (r9 != 0) goto L26a
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r2 != r9) goto L286
        L26a:
            androidx.compose.foundation.text.modifiers.SelectionController r2 = new androidx.compose.foundation.text.modifiers.SelectionController
            r9 = 8
            r20 = 0
            r21 = 0
            r53 = r2
            r54 = r4
            r56 = r0
            r57 = r7
            r59 = r21
            r60 = r9
            r61 = r20
            r53.<init>(r54, r56, r57, r59, r60, r61)
            r12.updateRememberedValue(r2)
        L286:
            androidx.compose.foundation.text.modifiers.SelectionController r2 = (androidx.compose.foundation.text.modifiers.SelectionController) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r12.endReplaceGroup()
            r50 = r2
            goto L29c
        L291:
            r0 = -1584467526(0xffffffffa18ef1ba, float:-9.686279E-19)
            r12.startReplaceGroup(r0)
            r12.endReplaceGroup()
            r50 = 0
        L29c:
            boolean r0 = androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt.hasInlineContent(r52)
            boolean r2 = androidx.compose.foundation.text.modifiers.TextAnnotatedStringNodeKt.hasLinks(r52)
            if (r0 != 0) goto L3b2
            if (r2 != 0) goto L3b2
            r0 = -1584294453(0xffffffffa19195cb, float:-9.865232E-19)
            r12.startReplaceGroup(r0)
            java.lang.String r0 = "229@10603L7,217@10089L814"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r0)
            r41 = 131071(0x1ffff, float:1.8367E-40)
            r42 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r38 = 0
            r40 = 0
            r20 = r43
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.m4001graphicsLayerAp8cVGQ$default(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r34, r35, r36, r38, r40, r41, r42)
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalFontFamilyResolver()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r3)
            java.lang.Object r1 = r12.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r8 = r1
            androidx.compose.ui.text.font.FontFamily$Resolver r8 = (androidx.compose.ui.text.font.FontFamily.Resolver) r8
            r16 = 0
            r17 = 0
            r9 = 0
            r1 = r52
            r2 = r44
            r3 = r45
            r4 = r46
            r5 = r47
            r6 = r11
            r7 = r10
            r34 = r10
            r10 = r16
            r35 = r11
            r11 = r50
            r51 = r12
            r12 = r49
            r13 = r17
            androidx.compose.ui.Modifier r0 = m980textModifiercFh6CEA(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            androidx.compose.foundation.text.EmptyMeasurePolicy r1 = androidx.compose.foundation.text.EmptyMeasurePolicy.INSTANCE
            androidx.compose.ui.layout.MeasurePolicy r1 = (androidx.compose.ui.layout.MeasurePolicy) r1
            r2 = 544976794(0x207baf9a, float:2.1318629E-19)
            java.lang.String r3 = "CC(Layout)P(1)125@4862L23,128@5013L385:Layout.kt#80mrfh"
            r4 = r51
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r2, r3)
            r2 = 0
            int r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r4, r2)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r4, r0)
            androidx.compose.runtime.CompositionLocalMap r3 = r4.getCurrentCompositionLocalMap()
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = 1405779621(0x53ca7ea5, float:1.7394163E12)
            java.lang.String r7 = "CC(ReusableComposeNode):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r6, r7)
            androidx.compose.runtime.Applier r6 = r4.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L34d
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L34d:
            r4.startReusableNode()
            boolean r6 = r4.getInserting()
            if (r6 == 0) goto L35a
            r4.createNode(r5)
            goto L35d
        L35a:
            r4.useNode()
        L35d:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r3, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetCompositeKeyHash()
            boolean r1 = r5.getInserting()
            if (r1 != 0) goto L396
            java.lang.Object r1 = r5.rememberedValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L3a4
        L396:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r5.updateRememberedValue(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r5.apply(r1, r0)
        L3a4:
            r4.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r4.endReplaceGroup()
            goto L47b
        L3b2:
            r34 = r10
            r35 = r11
            r4 = r12
            r2 = -1583391888(0xffffffffa19f5b70, float:-1.0798462E-18)
            r4.startReplaceGroup(r2)
            java.lang.String r2 = "241@11076L39,254@11574L7,257@11697L256,243@11125L838"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r2)
            r2 = -328167685(0xffffffffec708efb, float:-1.1632696E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r2, r6)
            r2 = r1 & 14
            r5 = 4
            if (r2 != r5) goto L3cf
            r5 = 1
            goto L3d0
        L3cf:
            r5 = 0
        L3d0:
            java.lang.Object r2 = r4.rememberedValue()
            if (r5 != 0) goto L3de
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r2 != r5) goto L3e7
        L3de:
            r2 = 2
            r5 = 0
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r14, r5, r2, r5)
            r4.updateRememberedValue(r2)
        L3e7:
            androidx.compose.runtime.MutableState r2 = (androidx.compose.runtime.MutableState) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.ui.text.AnnotatedString r17 = BasicText_RWo7tUw$lambda$5(r2)
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalFontFamilyResolver()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            r7 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r7, r3)
            java.lang.Object r3 = r4.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r26 = r3
            androidx.compose.ui.text.font.FontFamily$Resolver r26 = (androidx.compose.ui.text.font.FontFamily.Resolver) r26
            r3 = -328147596(0xffffffffec70dd74, float:-1.1647519E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r6)
            boolean r3 = r4.changed(r2)
            java.lang.Object r5 = r4.rememberedValue()
            if (r3 != 0) goto L41f
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto L42a
        L41f:
            androidx.compose.foundation.text.BasicTextKt$BasicText$2$1 r3 = new androidx.compose.foundation.text.BasicTextKt$BasicText$2$1
            r3.<init>(r2)
            r5 = r3
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r4.updateRememberedValue(r5)
        L42a:
            r29 = r5
            kotlin.jvm.functions.Function1 r29 = (kotlin.jvm.functions.Function1) r29
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            int r2 = r1 >> 3
            r2 = r2 & 910(0x38e, float:1.275E-42)
            int r3 = r1 >> 12
            r5 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r5
            r2 = r2 | r3
            int r3 = r1 << 9
            r5 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r5
            r2 = r2 | r3
            int r3 = r1 << 6
            r5 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r3
            r2 = r2 | r5
            r5 = 29360128(0x1c00000, float:7.052966E-38)
            r5 = r5 & r3
            r2 = r2 | r5
            r5 = 234881024(0xe000000, float:1.5777218E-30)
            r5 = r5 & r3
            r2 = r2 | r5
            r5 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r3 & r5
            r31 = r2 | r3
            int r1 = r1 >> 21
            r1 = r1 & 896(0x380, float:1.256E-42)
            r32 = r1
            r33 = 0
            r16 = r43
            r18 = r45
            r19 = r0
            r20 = r48
            r21 = r44
            r22 = r46
            r23 = r47
            r24 = r35
            r25 = r34
            r27 = r50
            r28 = r49
            r30 = r4
            m978LayoutWithLinksAndInlineContentvOo2fZY(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r4.endReplaceGroup()
        L47b:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L484
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L484:
            r8 = r34
            r7 = r35
            r2 = r43
            r3 = r44
            r9 = r45
            r5 = r46
            r6 = r47
            r10 = r49
        L494:
            androidx.compose.runtime.ScopeUpdateScope r13 = r4.endRestartGroup()
            if (r13 == 0) goto L4b1
            androidx.compose.foundation.text.BasicTextKt$BasicText$3 r16 = new androidx.compose.foundation.text.BasicTextKt$BasicText$3
            r0 = r16
            r1 = r52
            r4 = r9
            r9 = r48
            r11 = r63
            r12 = r64
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r13.updateScope(r0)
        L4b1:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compat")
    /* renamed from: BasicText-VhcvRP8  reason: not valid java name */
    public static final /* synthetic */ void m976BasicTextVhcvRP8(androidx.compose.ui.text.AnnotatedString r26, androidx.compose.ui.Modifier r27, androidx.compose.ui.text.TextStyle r28, kotlin.jvm.functions.Function1 r29, int r30, boolean r31, int r32, int r33, java.util.Map r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
            r10 = r36
            r11 = r37
            r0 = 851408699(0x32bf773b, float:2.2289546E-8)
            r1 = r35
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(BasicText)P(8,3,7,4,5:c#ui.text.style.TextOverflow,6,1,2)341@14269L240:BasicText.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r11 & 1
            if (r2 == 0) goto L1c
            r2 = r10 | 6
            r3 = r2
            r2 = r26
            goto L30
        L1c:
            r2 = r10 & 6
            if (r2 != 0) goto L2d
            r2 = r26
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r10
            goto L30
        L2d:
            r2 = r26
            r3 = r10
        L30:
            r4 = r11 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r5 = r10 & 48
            if (r5 != 0) goto L4a
            r5 = r27
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 32
            goto L48
        L46:
            r6 = 16
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r27
        L4c:
            r6 = r11 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r28
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L62
            r8 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r8 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r8
            goto L68
        L66:
            r7 = r28
        L68:
            r8 = r11 & 8
            if (r8 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r9 = r10 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L82
            r9 = r29
            boolean r12 = r1.changedInstance(r9)
            if (r12 == 0) goto L7e
            r12 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r12 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r12
            goto L84
        L82:
            r9 = r29
        L84:
            r12 = r11 & 16
            if (r12 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r13 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9e
            r13 = r30
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L9a
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r14 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r14
            goto La0
        L9e:
            r13 = r30
        La0:
            r14 = r11 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto La8
            r3 = r3 | r15
            goto Lbb
        La8:
            r15 = r15 & r10
            if (r15 != 0) goto Lbb
            r15 = r31
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Lb6
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r16
            goto Lbd
        Lbb:
            r15 = r31
        Lbd:
            r16 = r11 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc8
            r3 = r3 | r17
            r0 = r32
            goto Ldb
        Lc8:
            r17 = r10 & r17
            r0 = r32
            if (r17 != 0) goto Ldb
            boolean r18 = r1.changed(r0)
            if (r18 == 0) goto Ld7
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ld9
        Ld7:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ld9:
            r3 = r3 | r18
        Ldb:
            r0 = r11 & 128(0x80, float:1.8E-43)
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le6
            r3 = r3 | r18
            r2 = r33
            goto Lf9
        Le6:
            r18 = r10 & r18
            r2 = r33
            if (r18 != 0) goto Lf9
            boolean r18 = r1.changed(r2)
            if (r18 == 0) goto Lf5
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf7
        Lf5:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lf7:
            r3 = r3 | r18
        Lf9:
            r2 = r11 & 256(0x100, float:3.59E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r2 == 0) goto L104
            r3 = r3 | r18
            r5 = r34
            goto L117
        L104:
            r18 = r10 & r18
            r5 = r34
            if (r18 != 0) goto L117
            boolean r18 = r1.changedInstance(r5)
            if (r18 == 0) goto L113
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L115
        L113:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L115:
            r3 = r3 | r18
        L117:
            r18 = 38347923(0x2492493, float:1.4777644E-37)
            r5 = r3 & r18
            r7 = 38347922(0x2492492, float:1.4777643E-37)
            if (r5 != r7) goto L13a
            boolean r5 = r1.getSkipping()
            if (r5 != 0) goto L128
            goto L13a
        L128:
            r1.skipToGroupEnd()
            r2 = r27
            r3 = r28
            r7 = r32
            r8 = r33
            r4 = r9
            r5 = r13
            r6 = r15
            r9 = r34
            goto L1b8
        L13a:
            if (r4 == 0) goto L141
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L143
        L141:
            r4 = r27
        L143:
            if (r6 == 0) goto L14c
            androidx.compose.ui.text.TextStyle$Companion r5 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r5 = r5.getDefault()
            goto L14e
        L14c:
            r5 = r28
        L14e:
            if (r8 == 0) goto L152
            r6 = 0
            goto L153
        L152:
            r6 = r9
        L153:
            if (r12 == 0) goto L15c
            androidx.compose.ui.text.style.TextOverflow$Companion r7 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r7 = r7.m6237getClipgIe3tQ8()
            goto L15d
        L15c:
            r7 = r13
        L15d:
            r8 = 1
            if (r14 == 0) goto L162
            r9 = r8
            goto L163
        L162:
            r9 = r15
        L163:
            if (r16 == 0) goto L16b
            r12 = 2147483647(0x7fffffff, float:NaN)
            r25 = r12
            goto L16d
        L16b:
            r25 = r32
        L16d:
            if (r0 == 0) goto L170
            goto L172
        L170:
            r8 = r33
        L172:
            if (r2 == 0) goto L179
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            goto L17b
        L179:
            r0 = r34
        L17b:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L18a
            r2 = -1
            java.lang.String r12 = "androidx.compose.foundation.text.BasicText (BasicText.kt:341)"
            r13 = 851408699(0x32bf773b, float:2.2289546E-8)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r3, r2, r12)
        L18a:
            r2 = 268435454(0xffffffe, float:2.5243546E-29)
            r23 = r3 & r2
            r24 = 512(0x200, float:7.17E-43)
            r21 = 0
            r12 = r26
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r9
            r18 = r25
            r19 = r8
            r20 = r0
            r22 = r1
            m975BasicTextRWo7tUw(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1b0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1b0:
            r2 = r4
            r3 = r5
            r4 = r6
            r5 = r7
            r6 = r9
            r7 = r25
            r9 = r0
        L1b8:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L1cf
            androidx.compose.foundation.text.BasicTextKt$BasicText$7 r13 = new androidx.compose.foundation.text.BasicTextKt$BasicText$7
            r0 = r13
            r1 = r26
            r10 = r36
            r11 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L1cf:
            return
    }

    /* renamed from: BasicText-VhcvRP8  reason: not valid java name */
    public static final void m977BasicTextVhcvRP8(java.lang.String r42, androidx.compose.ui.Modifier r43, androidx.compose.ui.text.TextStyle r44, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r45, int r46, boolean r47, int r48, int r49, androidx.compose.ui.graphics.ColorProducer r50, androidx.compose.runtime.Composer r51, int r52, int r53) {
            r10 = r52
            r11 = r53
            r0 = -1186827822(0xffffffffb94271d2, float:-1.8543683E-4)
            r1 = r51
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(BasicText)P(8,3,7,4,5:c#ui.text.style.TextOverflow,6,1,2)101@5004L7,151@6858L41:BasicText.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r11 & 1
            if (r2 == 0) goto L1c
            r2 = r10 | 6
            r3 = r2
            r2 = r42
            goto L30
        L1c:
            r2 = r10 & 6
            if (r2 != 0) goto L2d
            r2 = r42
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r10
            goto L30
        L2d:
            r2 = r42
            r3 = r10
        L30:
            r4 = r11 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r5 = r10 & 48
            if (r5 != 0) goto L4a
            r5 = r43
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 32
            goto L48
        L46:
            r6 = 16
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r43
        L4c:
            r6 = r11 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r44
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L62
            r8 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r8 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r8
            goto L68
        L66:
            r7 = r44
        L68:
            r8 = r11 & 8
            if (r8 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r9 = r10 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L82
            r9 = r45
            boolean r12 = r1.changedInstance(r9)
            if (r12 == 0) goto L7e
            r12 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r12 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r12
            goto L84
        L82:
            r9 = r45
        L84:
            r12 = r11 & 16
            if (r12 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r13 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9e
            r13 = r46
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L9a
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r14 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r14
            goto La0
        L9e:
            r13 = r46
        La0:
            r14 = r11 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto La8
            r3 = r3 | r15
            goto Lbb
        La8:
            r15 = r15 & r10
            if (r15 != 0) goto Lbb
            r15 = r47
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Lb6
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r16
            goto Lbd
        Lbb:
            r15 = r47
        Lbd:
            r16 = r11 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc8
            r3 = r3 | r17
            r0 = r48
            goto Ldb
        Lc8:
            r17 = r10 & r17
            r0 = r48
            if (r17 != 0) goto Ldb
            boolean r18 = r1.changed(r0)
            if (r18 == 0) goto Ld7
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ld9
        Ld7:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ld9:
            r3 = r3 | r18
        Ldb:
            r0 = r11 & 128(0x80, float:1.8E-43)
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le6
            r3 = r3 | r18
            r2 = r49
            goto Lf9
        Le6:
            r18 = r10 & r18
            r2 = r49
            if (r18 != 0) goto Lf9
            boolean r18 = r1.changed(r2)
            if (r18 == 0) goto Lf5
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf7
        Lf5:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lf7:
            r3 = r3 | r18
        Lf9:
            r2 = r11 & 256(0x100, float:3.59E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r2 == 0) goto L104
            r3 = r3 | r18
            r5 = r50
            goto L117
        L104:
            r18 = r10 & r18
            r5 = r50
            if (r18 != 0) goto L117
            boolean r18 = r1.changedInstance(r5)
            if (r18 == 0) goto L113
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L115
        L113:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L115:
            r3 = r3 | r18
        L117:
            r18 = 38347923(0x2492493, float:1.4777644E-37)
            r5 = r3 & r18
            r7 = 38347922(0x2492492, float:1.4777643E-37)
            if (r5 != r7) goto L13a
            boolean r5 = r1.getSkipping()
            if (r5 != 0) goto L128
            goto L13a
        L128:
            r1.skipToGroupEnd()
            r2 = r43
            r3 = r44
            r7 = r48
            r8 = r49
            r4 = r9
            r5 = r13
            r6 = r15
            r9 = r50
            goto L3fe
        L13a:
            if (r4 == 0) goto L141
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L143
        L141:
            r4 = r43
        L143:
            if (r6 == 0) goto L14c
            androidx.compose.ui.text.TextStyle$Companion r5 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r5 = r5.getDefault()
            goto L14e
        L14c:
            r5 = r44
        L14e:
            r6 = 0
            if (r8 == 0) goto L152
            r9 = r6
        L152:
            if (r12 == 0) goto L15b
            androidx.compose.ui.text.style.TextOverflow$Companion r7 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r7 = r7.m6237getClipgIe3tQ8()
            goto L15c
        L15b:
            r7 = r13
        L15c:
            r8 = 1
            if (r14 == 0) goto L162
            r41 = r8
            goto L164
        L162:
            r41 = r15
        L164:
            if (r16 == 0) goto L16b
            r12 = 2147483647(0x7fffffff, float:NaN)
            r15 = r12
            goto L16d
        L16b:
            r15 = r48
        L16d:
            if (r0 == 0) goto L170
            goto L172
        L170:
            r8 = r49
        L172:
            if (r2 == 0) goto L176
            r0 = r6
            goto L178
        L176:
            r0 = r50
        L178:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L187
            r2 = -1
            java.lang.String r12 = "androidx.compose.foundation.text.BasicText (BasicText.kt:96)"
            r13 = -1186827822(0xffffffffb94271d2, float:-1.8543683E-4)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r3, r2, r12)
        L187:
            androidx.compose.foundation.text.HeightInLinesModifierKt.validateMinMaxLines(r8, r15)
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.foundation.text.selection.SelectionRegistrarKt.getLocalSelectionRegistrar()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r12 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r12)
            java.lang.Object r2 = r1.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.foundation.text.selection.SelectionRegistrar r2 = (androidx.compose.foundation.text.selection.SelectionRegistrar) r2
            if (r2 == 0) goto L25d
            r6 = -1589202404(0xffffffffa146b21c, float:-6.7320735E-19)
            r1.startReplaceGroup(r6)
            java.lang.String r6 = "103@5140L7,105@5286L69,105@5203L152,108@5364L234"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r6)
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.getLocalTextSelectionColors()
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r12)
            java.lang.Object r6 = r1.consume(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.foundation.text.selection.TextSelectionColors r6 = (androidx.compose.foundation.text.selection.TextSelectionColors) r6
            long r13 = r6.m1409getBackgroundColor0d7_KjU()
            java.lang.Object[] r6 = new java.lang.Object[]{r2}
            androidx.compose.runtime.saveable.Saver r16 = selectionIdSaver(r2)
            r3 = -328352935(0xffffffffec6dbb59, float:-1.1496006E27)
            java.lang.String r10 = "CC(remember):BasicText.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r10)
            boolean r3 = r1.changedInstance(r2)
            java.lang.Object r11 = r1.rememberedValue()
            if (r3 != 0) goto L1e6
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r11 != r3) goto L1f1
        L1e6:
            androidx.compose.foundation.text.BasicTextKt$BasicText$selectionController$selectableId$1$1 r3 = new androidx.compose.foundation.text.BasicTextKt$BasicText$selectionController$selectableId$1$1
            r3.<init>(r2)
            r11 = r3
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            r1.updateRememberedValue(r11)
        L1f1:
            r3 = r11
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r11 = 0
            r18 = 4
            r19 = 0
            r43 = r6
            r44 = r16
            r45 = r19
            r46 = r3
            r47 = r1
            r48 = r11
            r49 = r18
            java.lang.Object r3 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r43, r44, r45, r46, r47, r48, r49)
            java.lang.Number r3 = (java.lang.Number) r3
            r11 = r7
            long r6 = r3.longValue()
            r3 = -328350274(0xffffffffec6dc5be, float:-1.1497969E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r10)
            boolean r3 = r1.changed(r6)
            boolean r10 = r1.changed(r2)
            r3 = r3 | r10
            boolean r10 = r1.changed(r13)
            r3 = r3 | r10
            java.lang.Object r10 = r1.rememberedValue()
            if (r3 != 0) goto L237
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r10 != r3) goto L253
        L237:
            androidx.compose.foundation.text.modifiers.SelectionController r10 = new androidx.compose.foundation.text.modifiers.SelectionController
            r3 = 8
            r16 = 0
            r18 = 0
            r43 = r10
            r44 = r6
            r46 = r2
            r47 = r13
            r49 = r18
            r50 = r3
            r51 = r16
            r43.<init>(r44, r46, r47, r49, r50, r51)
            r1.updateRememberedValue(r10)
        L253:
            androidx.compose.foundation.text.modifiers.SelectionController r10 = (androidx.compose.foundation.text.modifiers.SelectionController) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endReplaceGroup()
            r6 = r10
            goto L267
        L25d:
            r11 = r7
            r2 = -1588686502(0xffffffffa14e915a, float:-6.9987886E-19)
            r1.startReplaceGroup(r2)
            r1.endReplaceGroup()
        L267:
            if (r6 != 0) goto L2dc
            if (r9 == 0) goto L26d
            goto L2dc
        L26d:
            r2 = -1587866335(0xffffffffa15b1521, float:-7.422805E-19)
            r1.startReplaceGroup(r2)
            java.lang.String r2 = "143@6671L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r39 = 131071(0x1ffff, float:1.8367E-40)
            r40 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r36 = 0
            r38 = 0
            r18 = r4
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.m4001graphicsLayerAp8cVGQ$default(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r31, r32, r33, r34, r36, r38, r39, r40)
            androidx.compose.foundation.text.modifiers.TextStringSimpleElement r3 = new androidx.compose.foundation.text.modifiers.TextStringSimpleElement
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalFontFamilyResolver()
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            r7 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r7, r12)
            java.lang.Object r6 = r1.consume(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.text.font.FontFamily$Resolver r6 = (androidx.compose.ui.text.font.FontFamily.Resolver) r6
            r21 = 0
            r12 = r3
            r13 = r42
            r14 = r5
            r7 = r15
            r15 = r6
            r16 = r11
            r17 = r41
            r18 = r7
            r19 = r8
            r20 = r0
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21)
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.ui.Modifier r2 = r2.then(r3)
            r1.endReplaceGroup()
            goto L35c
        L2dc:
            r7 = r15
            r2 = -1588564052(0xffffffffa1506fac, float:-7.062094E-19)
            r1.startReplaceGroup(r2)
            java.lang.String r2 = "130@6178L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r39 = 131071(0x1ffff, float:1.8367E-40)
            r40 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r36 = 0
            r38 = 0
            r18 = r4
            androidx.compose.ui.Modifier r18 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.m4001graphicsLayerAp8cVGQ$default(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r31, r32, r33, r34, r36, r38, r39, r40)
            androidx.compose.ui.text.AnnotatedString r19 = new androidx.compose.ui.text.AnnotatedString
            r2 = 6
            r3 = 0
            r10 = 0
            r13 = 0
            r43 = r19
            r44 = r42
            r45 = r10
            r46 = r13
            r47 = r2
            r48 = r3
            r43.<init>(r44, r45, r46, r47, r48)
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalFontFamilyResolver()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r12)
            java.lang.Object r2 = r1.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r26 = r2
            androidx.compose.ui.text.font.FontFamily$Resolver r26 = (androidx.compose.ui.text.font.FontFamily.Resolver) r26
            r28 = 0
            r27 = 0
            r20 = r5
            r21 = r9
            r22 = r11
            r23 = r41
            r24 = r7
            r25 = r8
            r29 = r6
            r30 = r0
            androidx.compose.ui.Modifier r2 = m980textModifiercFh6CEA(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r1.endReplaceGroup()
        L35c:
            androidx.compose.foundation.text.EmptyMeasurePolicy r3 = androidx.compose.foundation.text.EmptyMeasurePolicy.INSTANCE
            androidx.compose.ui.layout.MeasurePolicy r3 = (androidx.compose.ui.layout.MeasurePolicy) r3
            r6 = 544976794(0x207baf9a, float:2.1318629E-19)
            java.lang.String r10 = "CC(Layout)P(1)125@4862L23,128@5013L385:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r6, r10)
            r6 = 0
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r6)
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r2)
            androidx.compose.runtime.CompositionLocalMap r10 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r13 = 1405779621(0x53ca7ea5, float:1.7394163E12)
            java.lang.String r14 = "CC(ReusableComposeNode):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r13, r14)
            androidx.compose.runtime.Applier r13 = r1.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L38e
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L38e:
            r1.startReusableNode()
            boolean r13 = r1.getInserting()
            if (r13 == 0) goto L39b
            r1.createNode(r12)
            goto L39e
        L39b:
            r1.useNode()
        L39e:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r3, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r10, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r2, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r3 = r12.getInserting()
            if (r3 != 0) goto L3d7
            java.lang.Object r3 = r12.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r6)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r10)
            if (r3 != 0) goto L3e5
        L3d7:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r12.updateRememberedValue(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r12.apply(r3, r2)
        L3e5:
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L3f7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3f7:
            r2 = r4
            r3 = r5
            r4 = r9
            r5 = r11
            r6 = r41
            r9 = r0
        L3fe:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L415
            androidx.compose.foundation.text.BasicTextKt$BasicText$1 r13 = new androidx.compose.foundation.text.BasicTextKt$BasicText$1
            r0 = r13
            r1 = r42
            r10 = r52
            r11 = r53
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L415:
            return
    }

    private static final androidx.compose.ui.text.AnnotatedString BasicText_RWo7tUw$lambda$5(androidx.compose.runtime.MutableState<androidx.compose.ui.text.AnnotatedString> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.AnnotatedString r0 = (androidx.compose.ui.text.AnnotatedString) r0
            return r0
    }

    private static final void BasicText_RWo7tUw$lambda$6(androidx.compose.runtime.MutableState<androidx.compose.ui.text.AnnotatedString> r0, androidx.compose.ui.text.AnnotatedString r1) {
            r0.setValue(r1)
            return
    }

    /* renamed from: LayoutWithLinksAndInlineContent-vOo2fZY  reason: not valid java name */
    private static final void m978LayoutWithLinksAndInlineContentvOo2fZY(androidx.compose.ui.Modifier r42, androidx.compose.ui.text.AnnotatedString r43, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r44, boolean r45, java.util.Map<java.lang.String, androidx.compose.foundation.text.InlineTextContent> r46, androidx.compose.ui.text.TextStyle r47, int r48, boolean r49, int r50, int r51, androidx.compose.ui.text.font.FontFamily.Resolver r52, androidx.compose.foundation.text.modifiers.SelectionController r53, androidx.compose.ui.graphics.ColorProducer r54, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode.TextSubstitutionValue, kotlin.Unit> r55, androidx.compose.runtime.Composer r56, int r57, int r58, int r59) {
            r2 = r43
            r3 = r44
            r4 = r45
            r15 = r57
            r14 = r58
            r13 = r59
            r0 = 645129368(0x2673e498, float:8.4617363E-16)
            r1 = r56
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r5 = "C(LayoutWithLinksAndInlineContent)P(6,13,8,2,3,12,9:c#ui.text.style.TextOverflow,11,4,5,1,10)578@22283L117,565@21843L1459:BasicText.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r5)
            r5 = r13 & 1
            if (r5 == 0) goto L24
            r5 = r15 | 6
            r8 = r5
            r5 = r42
            goto L38
        L24:
            r5 = r15 & 6
            if (r5 != 0) goto L35
            r5 = r42
            boolean r8 = r1.changed(r5)
            if (r8 == 0) goto L32
            r8 = 4
            goto L33
        L32:
            r8 = 2
        L33:
            r8 = r8 | r15
            goto L38
        L35:
            r5 = r42
            r8 = r15
        L38:
            r9 = r13 & 2
            if (r9 == 0) goto L3f
            r8 = r8 | 48
            goto L4f
        L3f:
            r9 = r15 & 48
            if (r9 != 0) goto L4f
            boolean r9 = r1.changed(r2)
            if (r9 == 0) goto L4c
            r9 = 32
            goto L4e
        L4c:
            r9 = 16
        L4e:
            r8 = r8 | r9
        L4f:
            r9 = r13 & 4
            if (r9 == 0) goto L56
            r8 = r8 | 384(0x180, float:5.38E-43)
            goto L66
        L56:
            r9 = r15 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L66
            boolean r9 = r1.changedInstance(r3)
            if (r9 == 0) goto L63
            r9 = 256(0x100, float:3.59E-43)
            goto L65
        L63:
            r9 = 128(0x80, float:1.8E-43)
        L65:
            r8 = r8 | r9
        L66:
            r9 = r13 & 8
            r16 = 2048(0x800, float:2.87E-42)
            r17 = 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L71
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            goto L81
        L71:
            r9 = r15 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L81
            boolean r9 = r1.changed(r4)
            if (r9 == 0) goto L7e
            r9 = r16
            goto L80
        L7e:
            r9 = r17
        L80:
            r8 = r8 | r9
        L81:
            r9 = r13 & 16
            if (r9 == 0) goto L88
            r8 = r8 | 24576(0x6000, float:3.4438E-41)
            goto L9c
        L88:
            r10 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L9c
            r10 = r46
            boolean r19 = r1.changedInstance(r10)
            if (r19 == 0) goto L97
            r19 = 16384(0x4000, float:2.2959E-41)
            goto L99
        L97:
            r19 = 8192(0x2000, float:1.148E-41)
        L99:
            r8 = r8 | r19
            goto L9e
        L9c:
            r10 = r46
        L9e:
            r19 = r13 & 32
            r20 = 196608(0x30000, float:2.75506E-40)
            if (r19 == 0) goto La9
            r8 = r8 | r20
            r12 = r47
            goto Lbc
        La9:
            r19 = r15 & r20
            r12 = r47
            if (r19 != 0) goto Lbc
            boolean r20 = r1.changed(r12)
            if (r20 == 0) goto Lb8
            r20 = 131072(0x20000, float:1.83671E-40)
            goto Lba
        Lb8:
            r20 = 65536(0x10000, float:9.1835E-41)
        Lba:
            r8 = r8 | r20
        Lbc:
            r20 = r13 & 64
            r21 = 1572864(0x180000, float:2.204052E-39)
            if (r20 == 0) goto Lc7
            r8 = r8 | r21
            r6 = r48
            goto Lda
        Lc7:
            r20 = r15 & r21
            r6 = r48
            if (r20 != 0) goto Lda
            boolean r20 = r1.changed(r6)
            if (r20 == 0) goto Ld6
            r20 = 1048576(0x100000, float:1.469368E-39)
            goto Ld8
        Ld6:
            r20 = 524288(0x80000, float:7.34684E-40)
        Ld8:
            r8 = r8 | r20
        Lda:
            r7 = r13 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto Le2
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r8 = r8 | r7
            goto Lf7
        Le2:
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r7 = r7 & r15
            if (r7 != 0) goto Lf7
            r7 = r49
            boolean r21 = r1.changed(r7)
            if (r21 == 0) goto Lf2
            r21 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf4
        Lf2:
            r21 = 4194304(0x400000, float:5.877472E-39)
        Lf4:
            r8 = r8 | r21
            goto Lf9
        Lf7:
            r7 = r49
        Lf9:
            r11 = r13 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L101
            r11 = 100663296(0x6000000, float:2.4074124E-35)
            r8 = r8 | r11
            goto L116
        L101:
            r11 = 100663296(0x6000000, float:2.4074124E-35)
            r11 = r11 & r15
            if (r11 != 0) goto L116
            r11 = r50
            boolean r22 = r1.changed(r11)
            if (r22 == 0) goto L111
            r22 = 67108864(0x4000000, float:1.5046328E-36)
            goto L113
        L111:
            r22 = 33554432(0x2000000, float:9.403955E-38)
        L113:
            r8 = r8 | r22
            goto L118
        L116:
            r11 = r50
        L118:
            r0 = r13 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L120
            r0 = 805306368(0x30000000, float:4.656613E-10)
            r8 = r8 | r0
            goto L135
        L120:
            r0 = 805306368(0x30000000, float:4.656613E-10)
            r0 = r0 & r15
            if (r0 != 0) goto L135
            r0 = r51
            boolean r23 = r1.changed(r0)
            if (r23 == 0) goto L130
            r23 = 536870912(0x20000000, float:1.0842022E-19)
            goto L132
        L130:
            r23 = 268435456(0x10000000, float:2.524355E-29)
        L132:
            r8 = r8 | r23
            goto L137
        L135:
            r0 = r51
        L137:
            r0 = r13 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L142
            r0 = r14 | 6
            r23 = r0
            r0 = r52
            goto L15a
        L142:
            r0 = r14 & 6
            if (r0 != 0) goto L156
            r0 = r52
            boolean r23 = r1.changedInstance(r0)
            if (r23 == 0) goto L151
            r23 = 4
            goto L153
        L151:
            r23 = 2
        L153:
            r23 = r14 | r23
            goto L15a
        L156:
            r0 = r52
            r23 = r14
        L15a:
            r0 = r13 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L161
            r23 = r23 | 48
            goto L177
        L161:
            r0 = r14 & 48
            if (r0 != 0) goto L175
            r0 = r53
            boolean r24 = r1.changedInstance(r0)
            if (r24 == 0) goto L170
            r18 = 32
            goto L172
        L170:
            r18 = 16
        L172:
            r23 = r23 | r18
            goto L177
        L175:
            r0 = r53
        L177:
            r0 = r23
            r5 = r13 & 4096(0x1000, float:5.74E-42)
            if (r5 == 0) goto L180
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L194
        L180:
            r5 = r14 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L194
            r5 = r54
            boolean r18 = r1.changedInstance(r5)
            if (r18 == 0) goto L18f
            r19 = 256(0x100, float:3.59E-43)
            goto L191
        L18f:
            r19 = 128(0x80, float:1.8E-43)
        L191:
            r0 = r0 | r19
            goto L196
        L194:
            r5 = r54
        L196:
            r5 = r13 & 8192(0x2000, float:1.148E-41)
            if (r5 == 0) goto L19d
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L1af
        L19d:
            r5 = r14 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L1af
            r5 = r55
            boolean r18 = r1.changedInstance(r5)
            if (r18 == 0) goto L1aa
            goto L1ac
        L1aa:
            r16 = r17
        L1ac:
            r0 = r0 | r16
            goto L1b1
        L1af:
            r5 = r55
        L1b1:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r5 = r8 & r16
            r6 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r6) goto L1ce
            r5 = r0 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r5 != r6) goto L1ce
            boolean r5 = r1.getSkipping()
            if (r5 != 0) goto L1c8
            goto L1ce
        L1c8:
            r1.skipToGroupEnd()
            r5 = r10
            goto L568
        L1ce:
            if (r9 == 0) goto L1d5
            java.util.Map r5 = kotlin.collections.MapsKt.emptyMap()
            goto L1d6
        L1d5:
            r5 = r10
        L1d6:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L1e4
            java.lang.String r6 = "androidx.compose.foundation.text.LayoutWithLinksAndInlineContent (BasicText.kt:536)"
            r9 = 645129368(0x2673e498, float:8.4617363E-16)
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r8, r0, r6)
        L1e4:
            boolean r0 = androidx.compose.foundation.text.modifiers.TextAnnotatedStringNodeKt.hasLinks(r43)
            java.lang.String r10 = "CC(remember):BasicText.kt#9igjgp"
            r39 = 1
            if (r0 == 0) goto L228
            r0 = -619323167(0xffffffffdb15e0e1, float:-4.218703E16)
            r1.startReplaceGroup(r0)
            java.lang.String r0 = "539@20954L38"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r0)
            r0 = -297072527(0xffffffffee4b0871, float:-1.5708916E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r10)
            r0 = r8 & 112(0x70, float:1.57E-43)
            r6 = 32
            if (r0 != r6) goto L208
            r0 = r39
            goto L209
        L208:
            r0 = 0
        L209:
            java.lang.Object r6 = r1.rememberedValue()
            if (r0 != 0) goto L217
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r6 != r0) goto L21f
        L217:
            androidx.compose.foundation.text.TextLinkScope r6 = new androidx.compose.foundation.text.TextLinkScope
            r6.<init>(r2)
            r1.updateRememberedValue(r6)
        L21f:
            androidx.compose.foundation.text.TextLinkScope r6 = (androidx.compose.foundation.text.TextLinkScope) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endReplaceGroup()
            goto L232
        L228:
            r0 = -619265198(0xffffffffdb16c352, float:-4.2436003E16)
            r1.startReplaceGroup(r0)
            r1.endReplaceGroup()
            r6 = 0
        L232:
            boolean r0 = androidx.compose.foundation.text.modifiers.TextAnnotatedStringNodeKt.hasLinks(r43)
            if (r0 == 0) goto L27a
            r0 = -619074547(0xffffffffdb19ac0d, float:-4.3254843E16)
            r1.startReplaceGroup(r0)
            java.lang.String r0 = "545@21203L90"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r0)
            r0 = -297064507(0xffffffffee4b27c5, float:-1.5718384E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r10)
            r0 = r8 & 112(0x70, float:1.57E-43)
            r9 = 32
            if (r0 != r9) goto L252
            r0 = r39
            goto L253
        L252:
            r0 = 0
        L253:
            boolean r9 = r1.changed(r6)
            r0 = r0 | r9
            java.lang.Object r9 = r1.rememberedValue()
            if (r0 != 0) goto L266
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r9 != r0) goto L271
        L266:
            androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$styledText$1$1 r0 = new androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$styledText$1$1
            r0.<init>(r6, r2)
            r9 = r0
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            r1.updateRememberedValue(r9)
        L271:
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endReplaceGroup()
            goto L2b6
        L27a:
            r0 = -618966357(0xffffffffdb1b52ab, float:-4.3719516E16)
            r1.startReplaceGroup(r0)
            java.lang.String r0 = "548@21307L8"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r0)
            r0 = -297061261(0xffffffffee4b3473, float:-1.5722216E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r10)
            r0 = r8 & 112(0x70, float:1.57E-43)
            r9 = 32
            if (r0 != r9) goto L294
            r0 = r39
            goto L295
        L294:
            r0 = 0
        L295:
            java.lang.Object r9 = r1.rememberedValue()
            if (r0 != 0) goto L2a3
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r9 != r0) goto L2ae
        L2a3:
            androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$styledText$2$1 r0 = new androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$styledText$2$1
            r0.<init>(r2)
            r9 = r0
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            r1.updateRememberedValue(r9)
        L2ae:
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endReplaceGroup()
        L2b6:
            if (r4 == 0) goto L2bf
            kotlin.Pair r0 = androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt.resolveInlineContent(r2, r5)
            r40 = r5
            goto L2c7
        L2bf:
            kotlin.Pair r0 = new kotlin.Pair
            r40 = r5
            r5 = 0
            r0.<init>(r5, r5)
        L2c7:
            java.lang.Object r5 = r0.component1()
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r0 = r0.component2()
            java.util.List r0 = (java.util.List) r0
            if (r4 == 0) goto L308
            r7 = -618671702(0xffffffffdb1fd1aa, float:-4.498505E16)
            r1.startReplaceGroup(r7)
            java.lang.String r7 = "558@21610L61"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r7)
            r7 = -297051512(0xffffffffee4b5a88, float:-1.5733726E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r7, r10)
            java.lang.Object r7 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r16 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r16.getEmpty()
            if (r7 != r11) goto L2fc
            r7 = 2
            r11 = 0
            androidx.compose.runtime.MutableState r7 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r11, r11, r7, r11)
            r1.updateRememberedValue(r7)
            goto L2ff
        L2fc:
            r56 = r7
            r11 = 0
        L2ff:
            androidx.compose.runtime.MutableState r7 = (androidx.compose.runtime.MutableState) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endReplaceGroup()
            goto L313
        L308:
            r11 = 0
            r7 = -618591630(0xffffffffdb210a72, float:-4.5328956E16)
            r1.startReplaceGroup(r7)
            r1.endReplaceGroup()
            r7 = r11
        L313:
            if (r4 == 0) goto L34d
            r11 = -618506565(0xffffffffdb2256bb, float:-4.5694307E16)
            r1.startReplaceGroup(r11)
            java.lang.String r11 = "562@21777L44"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r11)
            r11 = -297046185(0xffffffffee4b6f57, float:-1.5740015E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r10)
            boolean r11 = r1.changed(r7)
            java.lang.Object r12 = r1.rememberedValue()
            if (r11 != 0) goto L338
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L343
        L338:
            androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$onPlaceholderLayout$1$1 r11 = new androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$onPlaceholderLayout$1$1
            r11.<init>(r7)
            r12 = r11
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            r1.updateRememberedValue(r12)
        L343:
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endReplaceGroup()
            r11 = r12
            goto L356
        L34d:
            r12 = -618442830(0xffffffffdb234fb2, float:-4.5968047E16)
            r1.startReplaceGroup(r12)
            r1.endReplaceGroup()
        L356:
            r37 = 131071(0x1ffff, float:1.8367E-40)
            r38 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r34 = 0
            r36 = 0
            r16 = r42
            androidx.compose.ui.Modifier r20 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.m4001graphicsLayerAp8cVGQ$default(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r29, r30, r31, r32, r34, r36, r37, r38)
            java.lang.Object r9 = r9.invoke()
            r21 = r9
            androidx.compose.ui.text.AnnotatedString r21 = (androidx.compose.ui.text.AnnotatedString) r21
            r9 = -297029920(0xffffffffee4baee0, float:-1.5759217E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r10)
            boolean r9 = r1.changedInstance(r6)
            r12 = r8 & 896(0x380, float:1.256E-42)
            r13 = 256(0x100, float:3.59E-43)
            if (r12 != r13) goto L39c
            goto L39e
        L39c:
            r39 = 0
        L39e:
            r9 = r9 | r39
            java.lang.Object r12 = r1.rememberedValue()
            if (r9 != 0) goto L3ae
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r12 != r9) goto L3b9
        L3ae:
            androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$2$1 r9 = new androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$2$1
            r9.<init>(r6, r3)
            r12 = r9
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            r1.updateRememberedValue(r12)
        L3b9:
            r23 = r12
            kotlin.jvm.functions.Function1 r23 = (kotlin.jvm.functions.Function1) r23
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r22 = r47
            r24 = r48
            r25 = r49
            r26 = r50
            r27 = r51
            r28 = r52
            r29 = r5
            r30 = r11
            r31 = r53
            r32 = r54
            r33 = r55
            androidx.compose.ui.Modifier r5 = m980textModifiercFh6CEA(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            if (r4 != 0) goto L41a
            r7 = -617362851(0xffffffffdb33ca5d, float:-5.060652E16)
            r1.startReplaceGroup(r7)
            java.lang.String r7 = "595@22992L55"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r7)
            r7 = -297007294(0xffffffffee4c0742, float:-1.5785929E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r7, r10)
            boolean r7 = r1.changedInstance(r6)
            java.lang.Object r9 = r1.rememberedValue()
            if (r7 != 0) goto L3ff
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r9 != r7) goto L40a
        L3ff:
            androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$3$1 r7 = new androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$3$1
            r7.<init>(r6)
            r9 = r7
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            r1.updateRememberedValue(r9)
        L40a:
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.foundation.text.LinksTextMeasurePolicy r7 = new androidx.compose.foundation.text.LinksTextMeasurePolicy
            r7.<init>(r9)
            r1.endReplaceGroup()
            androidx.compose.ui.layout.MeasurePolicy r7 = (androidx.compose.ui.layout.MeasurePolicy) r7
            goto L47f
        L41a:
            r9 = -617202116(0xffffffffdb363e3c, float:-5.1296873E16)
            r1.startReplaceGroup(r9)
            java.lang.String r9 = "599@23147L55,600@23233L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r9)
            r9 = -297002334(0xffffffffee4c1aa2, float:-1.5791785E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r10)
            boolean r9 = r1.changedInstance(r6)
            java.lang.Object r11 = r1.rememberedValue()
            if (r9 != 0) goto L43d
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r11 != r9) goto L448
        L43d:
            androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$4$1 r9 = new androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$4$1
            r9.<init>(r6)
            r11 = r9
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            r1.updateRememberedValue(r11)
        L448:
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r9 = -296999598(0xffffffffee4c2552, float:-1.5795015E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r10)
            boolean r9 = r1.changed(r7)
            java.lang.Object r10 = r1.rememberedValue()
            if (r9 != 0) goto L465
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L470
        L465:
            androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$5$1 r9 = new androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$5$1
            r9.<init>(r7)
            r10 = r9
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            r1.updateRememberedValue(r10)
        L470:
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.foundation.text.TextMeasurePolicy r7 = new androidx.compose.foundation.text.TextMeasurePolicy
            r7.<init>(r11, r10)
            r1.endReplaceGroup()
            androidx.compose.ui.layout.MeasurePolicy r7 = (androidx.compose.ui.layout.MeasurePolicy) r7
        L47f:
            r9 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r10 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r10)
            r9 = 0
            int r10 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r9)
            androidx.compose.runtime.CompositionLocalMap r9 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r11.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r13 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r12, r13)
            androidx.compose.runtime.Applier r12 = r1.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto L4ad
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L4ad:
            r1.startReusableNode()
            boolean r12 = r1.getInserting()
            if (r12 == 0) goto L4ba
            r1.createNode(r11)
            goto L4bd
        L4ba:
            r1.useNode()
        L4bd:
            androidx.compose.runtime.Composer r11 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r7, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r9, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r9 = r11.getInserting()
            if (r9 != 0) goto L4ed
            java.lang.Object r9 = r11.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r12)
            if (r9 != 0) goto L4fb
        L4ed:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r11.updateRememberedValue(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r11.apply(r9, r7)
        L4fb:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r5, r7)
            r5 = -515487512(0xffffffffe14648e8, float:-2.286068E20)
            java.lang.String r7 = "C:BasicText.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r5, r7)
            if (r6 != 0) goto L518
            r5 = -515480539(0xffffffffe1466425, float:-2.2872947E20)
            r1.startReplaceGroup(r5)
            r1.endReplaceGroup()
            goto L52c
        L518:
            r5 = 537560924(0x200a875c, float:1.1733841E-19)
            r1.startReplaceGroup(r5)
            java.lang.String r5 = "567@21894L18"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r5)
            r5 = 0
            r6.LinksComposables(r1, r5)
            r1.endReplaceGroup()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L52c:
            if (r0 != 0) goto L538
            r0 = -515428893(0xffffffffe1472de3, float:-2.2963803E20)
            r1.startReplaceGroup(r0)
            r1.endReplaceGroup()
            goto L551
        L538:
            r5 = -515428892(0xffffffffe1472de4, float:-2.2963805E20)
            r1.startReplaceGroup(r5)
            java.lang.String r5 = "*569@21966L48"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r5)
            int r5 = r8 >> 3
            r5 = r5 & 14
            androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt.InlineChildren(r2, r0, r1, r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.endReplaceGroup()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L551:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L566
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L566:
            r5 = r40
        L568:
            androidx.compose.runtime.ScopeUpdateScope r13 = r1.endRestartGroup()
            if (r13 == 0) goto L5a0
            androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$6 r18 = new androidx.compose.foundation.text.BasicTextKt$LayoutWithLinksAndInlineContent$6
            r0 = r18
            r1 = r42
            r2 = r43
            r3 = r44
            r4 = r45
            r6 = r47
            r7 = r48
            r8 = r49
            r9 = r50
            r10 = r51
            r11 = r52
            r12 = r53
            r41 = r13
            r13 = r54
            r14 = r55
            r15 = r57
            r16 = r58
            r17 = r59
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r0 = r18
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r41
            r1.updateScope(r0)
        L5a0:
            return
    }

    public static final /* synthetic */ void access$BasicText_RWo7tUw$lambda$6(androidx.compose.runtime.MutableState r0, androidx.compose.ui.text.AnnotatedString r1) {
            BasicText_RWo7tUw$lambda$6(r0, r1)
            return
    }

    /* renamed from: access$LayoutWithLinksAndInlineContent-vOo2fZY  reason: not valid java name */
    public static final /* synthetic */ void m979access$LayoutWithLinksAndInlineContentvOo2fZY(androidx.compose.ui.Modifier r0, androidx.compose.ui.text.AnnotatedString r1, kotlin.jvm.functions.Function1 r2, boolean r3, java.util.Map r4, androidx.compose.ui.text.TextStyle r5, int r6, boolean r7, int r8, int r9, androidx.compose.ui.text.font.FontFamily.Resolver r10, androidx.compose.foundation.text.modifiers.SelectionController r11, androidx.compose.ui.graphics.ColorProducer r12, kotlin.jvm.functions.Function1 r13, androidx.compose.runtime.Composer r14, int r15, int r16, int r17) {
            m978LayoutWithLinksAndInlineContentvOo2fZY(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
    }

    public static final /* synthetic */ java.util.List access$measureWithTextRangeMeasureConstraints(java.util.List r0, kotlin.jvm.functions.Function0 r1) {
            java.util.List r0 = measureWithTextRangeMeasureConstraints(r0, r1)
            return r0
    }

    private static final java.util.List<kotlin.Pair<androidx.compose.ui.layout.Placeable, kotlin.jvm.functions.Function0<androidx.compose.ui.unit.IntOffset>>> measureWithTextRangeMeasureConstraints(java.util.List<? extends androidx.compose.ui.layout.Measurable> r10, kotlin.jvm.functions.Function0<java.lang.Boolean> r11) {
            java.lang.Object r11 = r11.invoke()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L69
            androidx.compose.foundation.text.TextRangeLayoutMeasureScope r11 = new androidx.compose.foundation.text.TextRangeLayoutMeasureScope
            r11.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.size()
            r0.<init>(r1)
            int r1 = r10.size()
            r2 = 0
        L1f:
            if (r2 >= r1) goto L66
            java.lang.Object r3 = r10.get(r2)
            androidx.compose.ui.layout.Measurable r3 = (androidx.compose.ui.layout.Measurable) r3
            java.lang.Object r4 = r3.getParentData()
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
            androidx.compose.foundation.text.TextRangeLayoutModifier r4 = (androidx.compose.foundation.text.TextRangeLayoutModifier) r4
            androidx.compose.foundation.text.TextRangeScopeMeasurePolicy r4 = r4.getMeasurePolicy()
            androidx.compose.foundation.text.TextRangeLayoutMeasureResult r4 = r4.measure(r11)
            androidx.compose.ui.unit.Constraints$Companion r5 = androidx.compose.ui.unit.Constraints.Companion
            int r6 = r4.getWidth()
            int r7 = r4.getWidth()
            int r8 = r4.getHeight()
            int r9 = r4.getHeight()
            long r5 = r5.m6261fitPrioritizingWidthZbe2FdA(r6, r7, r8, r9)
            androidx.compose.ui.layout.Placeable r3 = r3.mo5175measureBRTryo0(r5)
            kotlin.Pair r5 = new kotlin.Pair
            kotlin.jvm.functions.Function0 r4 = r4.getPlace()
            r5.<init>(r3, r4)
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            r3.add(r5)
            int r2 = r2 + 1
            goto L1f
        L66:
            java.util.List r0 = (java.util.List) r0
            goto L6a
        L69:
            r0 = 0
        L6a:
            return r0
    }

    private static final androidx.compose.runtime.saveable.Saver<java.lang.Long, java.lang.Long> selectionIdSaver(androidx.compose.foundation.text.selection.SelectionRegistrar r1) {
            androidx.compose.foundation.text.BasicTextKt$selectionIdSaver$1 r0 = new androidx.compose.foundation.text.BasicTextKt$selectionIdSaver$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.foundation.text.BasicTextKt$selectionIdSaver$2 r1 = androidx.compose.foundation.text.BasicTextKt$selectionIdSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r1 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            return r1
    }

    /* renamed from: textModifier-cFh6CEA  reason: not valid java name */
    private static final androidx.compose.ui.Modifier m980textModifiercFh6CEA(androidx.compose.ui.Modifier r17, androidx.compose.ui.text.AnnotatedString r18, androidx.compose.ui.text.TextStyle r19, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r20, int r21, boolean r22, int r23, int r24, androidx.compose.ui.text.font.FontFamily.Resolver r25, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r26, kotlin.jvm.functions.Function1<? super java.util.List<androidx.compose.ui.geometry.Rect>, kotlin.Unit> r27, androidx.compose.foundation.text.modifiers.SelectionController r28, androidx.compose.ui.graphics.ColorProducer r29, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode.TextSubstitutionValue, kotlin.Unit> r30) {
            r0 = r17
            if (r28 != 0) goto L36
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement r16 = new androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement
            r12 = 0
            r15 = 0
            r1 = r16
            r2 = r18
            r3 = r19
            r4 = r25
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r26
            r11 = r27
            r13 = r29
            r14 = r30
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r0 = r0.then(r1)
            r1 = r16
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r0 = r0.then(r1)
            return r0
        L36:
            androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement r15 = new androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement
            r14 = 0
            r1 = r15
            r2 = r18
            r3 = r19
            r4 = r25
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r26
            r11 = r27
            r12 = r28
            r13 = r29
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            androidx.compose.ui.Modifier r1 = r28.getModifier()
            androidx.compose.ui.Modifier r0 = r0.then(r1)
            androidx.compose.ui.Modifier r15 = (androidx.compose.ui.Modifier) r15
            androidx.compose.ui.Modifier r0 = r0.then(r15)
            return r0
    }
}
