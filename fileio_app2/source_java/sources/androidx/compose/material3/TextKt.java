package androidx.compose.material3;
/* compiled from: Text.kt */
@kotlin.Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u000b\u001aæ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001aÜ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001aÆ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020*2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001aÒ\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020*2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\u0016\b\u0002\u0010,\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0006\u0018\u00010-2\b\b\u0002\u0010/\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00106\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00067"}, d2 = {"LocalTextStyle", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/text/TextStyle;", "getLocalTextStyle", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "ProvideTextStyle", "", "value", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Text", "text", "Landroidx/compose/ui/text/AnnotatedString;", "modifier", "Landroidx/compose/ui/Modifier;", "color", "Landroidx/compose/ui/graphics/Color;", "fontSize", "Landroidx/compose/ui/unit/TextUnit;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "letterSpacing", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "lineHeight", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "inlineContent", "", "", "Landroidx/compose/foundation/text/InlineTextContent;", "onTextLayout", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "style", "Text-IbK3jfQ", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "Text--4IGK_g", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "Text-fLXpl1I", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.text.TextStyle> LocalTextStyle = null;

    static {
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            androidx.compose.material3.TextKt$LocalTextStyle$1 r1 = androidx.compose.material3.TextKt$LocalTextStyle$1.INSTANCE
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.compositionLocalOf(r0, r1)
            androidx.compose.material3.TextKt.LocalTextStyle = r0
            return
    }

    public static final void ProvideTextStyle(androidx.compose.ui.text.TextStyle r5, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6, androidx.compose.runtime.Composer r7, int r8) {
            r0 = -460300127(0xffffffffe49060a1, float:-2.1306352E22)
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            java.lang.String r1 = "C(ProvideTextStyle)P(1)347@14710L7,348@14735L80:Text.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            r1 = r8 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r7.changed(r5)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r8
            goto L1c
        L1b:
            r1 = r8
        L1c:
            r2 = r8 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r7.changedInstance(r6)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L3d
            boolean r2 = r7.getSkipping()
            if (r2 != 0) goto L39
            goto L3d
        L39:
            r7.skipToGroupEnd()
            goto L78
        L3d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L49
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.ProvideTextStyle (Text.kt:346)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L49:
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.text.TextStyle> r0 = androidx.compose.material3.TextKt.LocalTextStyle
            r2 = r0
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r3, r4)
            java.lang.Object r2 = r7.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.ui.text.TextStyle r2 = (androidx.compose.ui.text.TextStyle) r2
            androidx.compose.ui.text.TextStyle r2 = r2.merge(r5)
            androidx.compose.runtime.ProvidedValue r0 = r0.provides(r2)
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r6, r7, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L78:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto L88
            androidx.compose.material3.TextKt$ProvideTextStyle$1 r0 = new androidx.compose.material3.TextKt$ProvideTextStyle$1
            r0.<init>(r5, r6, r8)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r7.updateScope(r0)
        L88:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    /* renamed from: Text--4IGK_g  reason: not valid java name */
    public static final /* synthetic */ void m2372Text4IGK_g(androidx.compose.ui.text.AnnotatedString r56, androidx.compose.ui.Modifier r57, long r58, long r60, androidx.compose.ui.text.font.FontStyle r62, androidx.compose.ui.text.font.FontWeight r63, androidx.compose.ui.text.font.FontFamily r64, long r65, androidx.compose.ui.text.style.TextDecoration r67, androidx.compose.ui.text.style.TextAlign r68, long r69, int r71, boolean r72, int r73, java.util.Map r74, kotlin.jvm.functions.Function1 r75, androidx.compose.ui.text.TextStyle r76, androidx.compose.runtime.Composer r77, int r78, int r79, int r80) {
            r14 = r78
            r15 = r79
            r13 = r80
            r0 = 224529679(0xd620d0f, float:6.9657345E-31)
            r1 = r77
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Text)P(14,9,0:c#ui.graphics.Color,2:c#ui.unit.TextUnit,3:c#ui.text.font.FontStyle,4!1,6:c#ui.unit.TextUnit,16,15:c#ui.text.style.TextAlign,7:c#ui.unit.TextUnit,11:c#ui.text.style.TextOverflow,12,8)304@13393L7,306@13409L345:Text.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r13 & 1
            if (r2 == 0) goto L1e
            r2 = r14 | 6
            r5 = r2
            r2 = r56
            goto L32
        L1e:
            r2 = r14 & 6
            if (r2 != 0) goto L2f
            r2 = r56
            boolean r5 = r1.changed(r2)
            if (r5 == 0) goto L2c
            r5 = 4
            goto L2d
        L2c:
            r5 = 2
        L2d:
            r5 = r5 | r14
            goto L32
        L2f:
            r2 = r56
            r5 = r14
        L32:
            r6 = r13 & 2
            if (r6 == 0) goto L39
            r5 = r5 | 48
            goto L4c
        L39:
            r9 = r14 & 48
            if (r9 != 0) goto L4c
            r9 = r57
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L48
            r10 = 32
            goto L4a
        L48:
            r10 = 16
        L4a:
            r5 = r5 | r10
            goto L4e
        L4c:
            r9 = r57
        L4e:
            r10 = r13 & 4
            if (r10 == 0) goto L57
            r5 = r5 | 384(0x180, float:5.38E-43)
            r7 = r58
            goto L6a
        L57:
            r3 = r14 & 384(0x180, float:5.38E-43)
            r7 = r58
            if (r3 != 0) goto L6a
            boolean r17 = r1.changed(r7)
            if (r17 == 0) goto L66
            r17 = 256(0x100, float:3.59E-43)
            goto L68
        L66:
            r17 = 128(0x80, float:1.8E-43)
        L68:
            r5 = r5 | r17
        L6a:
            r17 = r13 & 8
            r18 = 2048(0x800, float:2.87E-42)
            r19 = 1024(0x400, float:1.435E-42)
            if (r17 == 0) goto L77
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            r11 = r60
            goto L8a
        L77:
            r3 = r14 & 3072(0xc00, float:4.305E-42)
            r11 = r60
            if (r3 != 0) goto L8a
            boolean r22 = r1.changed(r11)
            if (r22 == 0) goto L86
            r22 = r18
            goto L88
        L86:
            r22 = r19
        L88:
            r5 = r5 | r22
        L8a:
            r22 = r13 & 16
            r23 = 16384(0x4000, float:2.2959E-41)
            r24 = 8192(0x2000, float:1.148E-41)
            if (r22 == 0) goto L95
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto La9
        L95:
            r3 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto La9
            r3 = r62
            boolean r26 = r1.changed(r3)
            if (r26 == 0) goto La4
            r26 = r23
            goto La6
        La4:
            r26 = r24
        La6:
            r5 = r5 | r26
            goto Lab
        La9:
            r3 = r62
        Lab:
            r26 = r13 & 32
            r27 = 131072(0x20000, float:1.83671E-40)
            r28 = 196608(0x30000, float:2.75506E-40)
            r29 = 65536(0x10000, float:9.1835E-41)
            if (r26 == 0) goto Lba
            r5 = r5 | r28
            r4 = r63
            goto Lcd
        Lba:
            r30 = r14 & r28
            r4 = r63
            if (r30 != 0) goto Lcd
            boolean r31 = r1.changed(r4)
            if (r31 == 0) goto Lc9
            r31 = r27
            goto Lcb
        Lc9:
            r31 = r29
        Lcb:
            r5 = r5 | r31
        Lcd:
            r31 = r13 & 64
            r32 = 1572864(0x180000, float:2.204052E-39)
            if (r31 == 0) goto Ld8
            r5 = r5 | r32
            r0 = r64
            goto Leb
        Ld8:
            r33 = r14 & r32
            r0 = r64
            if (r33 != 0) goto Leb
            boolean r34 = r1.changed(r0)
            if (r34 == 0) goto Le7
            r34 = 1048576(0x100000, float:1.469368E-39)
            goto Le9
        Le7:
            r34 = 524288(0x80000, float:7.34684E-40)
        Le9:
            r5 = r5 | r34
        Leb:
            r0 = r13 & 128(0x80, float:1.8E-43)
            r34 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Lf6
            r5 = r5 | r34
            r2 = r65
            goto L109
        Lf6:
            r34 = r14 & r34
            r2 = r65
            if (r34 != 0) goto L109
            boolean r34 = r1.changed(r2)
            if (r34 == 0) goto L105
            r34 = 8388608(0x800000, float:1.1754944E-38)
            goto L107
        L105:
            r34 = 4194304(0x400000, float:5.877472E-39)
        L107:
            r5 = r5 | r34
        L109:
            r2 = r13 & 256(0x100, float:3.59E-43)
            r3 = 100663296(0x6000000, float:2.4074124E-35)
            if (r2 == 0) goto L111
            r5 = r5 | r3
            goto L124
        L111:
            r3 = r3 & r14
            if (r3 != 0) goto L124
            r3 = r67
            boolean r34 = r1.changed(r3)
            if (r34 == 0) goto L11f
            r34 = 67108864(0x4000000, float:1.5046328E-36)
            goto L121
        L11f:
            r34 = 33554432(0x2000000, float:9.403955E-38)
        L121:
            r5 = r5 | r34
            goto L126
        L124:
            r3 = r67
        L126:
            r3 = r13 & 512(0x200, float:7.17E-43)
            r34 = 805306368(0x30000000, float:4.656613E-10)
            if (r3 == 0) goto L131
            r5 = r5 | r34
            r4 = r68
            goto L144
        L131:
            r34 = r14 & r34
            r4 = r68
            if (r34 != 0) goto L144
            boolean r34 = r1.changed(r4)
            if (r34 == 0) goto L140
            r34 = 536870912(0x20000000, float:1.0842022E-19)
            goto L142
        L140:
            r34 = 268435456(0x10000000, float:2.524355E-29)
        L142:
            r5 = r5 | r34
        L144:
            r4 = r13 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L14d
            r30 = r15 | 6
            r7 = r69
            goto L163
        L14d:
            r34 = r15 & 6
            r7 = r69
            if (r34 != 0) goto L161
            boolean r34 = r1.changed(r7)
            if (r34 == 0) goto L15c
            r30 = 4
            goto L15e
        L15c:
            r30 = 2
        L15e:
            r30 = r15 | r30
            goto L163
        L161:
            r30 = r15
        L163:
            r7 = r13 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L16a
            r30 = r30 | 48
            goto L180
        L16a:
            r8 = r15 & 48
            if (r8 != 0) goto L17e
            r8 = r71
            boolean r34 = r1.changed(r8)
            if (r34 == 0) goto L179
            r16 = 32
            goto L17b
        L179:
            r16 = 16
        L17b:
            r30 = r30 | r16
            goto L180
        L17e:
            r8 = r71
        L180:
            r8 = r30
            r9 = r13 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto L189
            r8 = r8 | 384(0x180, float:5.38E-43)
            goto L19d
        L189:
            r11 = r15 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L19d
            r11 = r72
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L198
            r25 = 256(0x100, float:3.59E-43)
            goto L19a
        L198:
            r25 = 128(0x80, float:1.8E-43)
        L19a:
            r8 = r8 | r25
            goto L19f
        L19d:
            r11 = r72
        L19f:
            r12 = r13 & 8192(0x2000, float:1.148E-41)
            if (r12 == 0) goto L1a6
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            goto L1b8
        L1a6:
            r11 = r15 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L1b8
            r11 = r73
            boolean r16 = r1.changed(r11)
            if (r16 == 0) goto L1b3
            goto L1b5
        L1b3:
            r18 = r19
        L1b5:
            r8 = r8 | r18
            goto L1ba
        L1b8:
            r11 = r73
        L1ba:
            r11 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r11 == 0) goto L1c3
            r8 = r8 | 24576(0x6000, float:3.4438E-41)
            r16 = r11
            goto L1d7
        L1c3:
            r16 = r11
            r11 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L1d7
            r11 = r74
            boolean r18 = r1.changedInstance(r11)
            if (r18 == 0) goto L1d2
            goto L1d4
        L1d2:
            r23 = r24
        L1d4:
            r8 = r8 | r23
            goto L1d9
        L1d7:
            r11 = r74
        L1d9:
            r18 = 32768(0x8000, float:4.5918E-41)
            r18 = r13 & r18
            if (r18 == 0) goto L1e5
            r8 = r8 | r28
            r11 = r75
            goto L1f6
        L1e5:
            r19 = r15 & r28
            r11 = r75
            if (r19 != 0) goto L1f6
            boolean r19 = r1.changedInstance(r11)
            if (r19 == 0) goto L1f2
            goto L1f4
        L1f2:
            r27 = r29
        L1f4:
            r8 = r8 | r27
        L1f6:
            r19 = r15 & r32
            if (r19 != 0) goto L20e
            r19 = r13 & r29
            r11 = r76
            if (r19 != 0) goto L209
            boolean r19 = r1.changed(r11)
            if (r19 == 0) goto L209
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto L20b
        L209:
            r19 = 524288(0x80000, float:7.34684E-40)
        L20b:
            r8 = r8 | r19
            goto L210
        L20e:
            r11 = r76
        L210:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r11 = r5 & r19
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            if (r11 != r15) goto L251
            r11 = 599187(0x92493, float:8.3964E-40)
            r11 = r11 & r8
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r11 != r15) goto L251
            boolean r11 = r1.getSkipping()
            if (r11 != 0) goto L22a
            goto L251
        L22a:
            r1.skipToGroupEnd()
            r2 = r57
            r3 = r58
            r5 = r60
            r7 = r62
            r8 = r63
            r9 = r64
            r10 = r65
            r12 = r67
            r13 = r68
            r14 = r69
            r16 = r71
            r17 = r72
            r18 = r73
            r19 = r74
            r20 = r75
            r21 = r76
            r77 = r1
            goto L3df
        L251:
            r1.startDefaults()
            r11 = r14 & 1
            if (r11 == 0) goto L28d
            boolean r11 = r1.getDefaultsInvalid()
            if (r11 == 0) goto L25f
            goto L28d
        L25f:
            r1.skipToGroupEnd()
            r0 = r13 & r29
            if (r0 == 0) goto L26a
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r8 = r8 & r0
        L26a:
            r6 = r57
            r10 = r58
            r2 = r60
            r0 = r62
            r4 = r63
            r7 = r64
            r12 = r67
            r15 = r68
            r42 = r69
            r44 = r71
            r45 = r72
            r46 = r73
            r47 = r74
            r48 = r75
            r49 = r76
            r13 = r8
            r8 = r65
            goto L355
        L28d:
            if (r6 == 0) goto L294
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto L296
        L294:
            r6 = r57
        L296:
            if (r10 == 0) goto L29f
            androidx.compose.ui.graphics.Color$Companion r10 = androidx.compose.ui.graphics.Color.Companion
            long r10 = r10.m3876getUnspecified0d7_KjU()
            goto L2a1
        L29f:
            r10 = r58
        L2a1:
            if (r17 == 0) goto L2aa
            androidx.compose.ui.unit.TextUnit$Companion r15 = androidx.compose.ui.unit.TextUnit.Companion
            long r19 = r15.m6503getUnspecifiedXSAIIZE()
            goto L2ac
        L2aa:
            r19 = r60
        L2ac:
            r15 = 0
            if (r22 == 0) goto L2b2
            r17 = r15
            goto L2b4
        L2b2:
            r17 = r62
        L2b4:
            if (r26 == 0) goto L2b9
            r21 = r15
            goto L2bb
        L2b9:
            r21 = r63
        L2bb:
            if (r31 == 0) goto L2c0
            r22 = r15
            goto L2c2
        L2c0:
            r22 = r64
        L2c2:
            if (r0 == 0) goto L2cb
            androidx.compose.ui.unit.TextUnit$Companion r0 = androidx.compose.ui.unit.TextUnit.Companion
            long r23 = r0.m6503getUnspecifiedXSAIIZE()
            goto L2cd
        L2cb:
            r23 = r65
        L2cd:
            if (r2 == 0) goto L2d1
            r0 = r15
            goto L2d3
        L2d1:
            r0 = r67
        L2d3:
            if (r3 == 0) goto L2d6
            goto L2d8
        L2d6:
            r15 = r68
        L2d8:
            if (r4 == 0) goto L2e1
            androidx.compose.ui.unit.TextUnit$Companion r2 = androidx.compose.ui.unit.TextUnit.Companion
            long r2 = r2.m6503getUnspecifiedXSAIIZE()
            goto L2e3
        L2e1:
            r2 = r69
        L2e3:
            if (r7 == 0) goto L2ec
            androidx.compose.ui.text.style.TextOverflow$Companion r4 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r4 = r4.m6237getClipgIe3tQ8()
            goto L2ee
        L2ec:
            r4 = r71
        L2ee:
            if (r9 == 0) goto L2f2
            r7 = 1
            goto L2f4
        L2f2:
            r7 = r72
        L2f4:
            if (r12 == 0) goto L2fa
            r9 = 2147483647(0x7fffffff, float:NaN)
            goto L2fc
        L2fa:
            r9 = r73
        L2fc:
            if (r16 == 0) goto L303
            java.util.Map r12 = kotlin.collections.MapsKt.emptyMap()
            goto L305
        L303:
            r12 = r74
        L305:
            if (r18 == 0) goto L30c
            androidx.compose.material3.TextKt$Text$6 r16 = androidx.compose.material3.TextKt$Text$6.INSTANCE
            kotlin.jvm.functions.Function1 r16 = (kotlin.jvm.functions.Function1) r16
            goto L30e
        L30c:
            r16 = r75
        L30e:
            r18 = r13 & r29
            if (r18 == 0) goto L336
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.text.TextStyle> r18 = androidx.compose.material3.TextKt.LocalTextStyle
            r57 = r0
            r0 = r18
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r58 = r2
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r2, r3)
            java.lang.Object r0 = r1.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.text.TextStyle r0 = (androidx.compose.ui.text.TextStyle) r0
            r2 = -3670017(0xffffffffffc7ffff, float:NaN)
            r8 = r8 & r2
            r42 = r58
            r49 = r0
            goto L33e
        L336:
            r57 = r0
            r58 = r2
            r42 = r58
            r49 = r76
        L33e:
            r44 = r4
            r45 = r7
            r13 = r8
            r46 = r9
            r47 = r12
            r48 = r16
            r0 = r17
            r2 = r19
            r4 = r21
            r7 = r22
            r8 = r23
            r12 = r57
        L355:
            r1.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L369
            java.lang.String r14 = "androidx.compose.material3.Text (Text.kt:305)"
            r77 = r1
            r1 = 224529679(0xd620d0f, float:6.9657345E-31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r13, r14)
            goto L36b
        L369:
            r77 = r1
        L36b:
            r1 = 2147483646(0x7ffffffe, float:NaN)
            r39 = r5 & r1
            r1 = r13 & 14
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            r5 = r13 & 112(0x70, float:1.57E-43)
            r1 = r1 | r5
            r5 = r13 & 896(0x380, float:1.256E-42)
            r1 = r1 | r5
            r5 = r13 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r5
            int r5 = r13 << 3
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r5
            r1 = r1 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r5
            r1 = r1 | r13
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            r5 = r5 & r13
            r40 = r1 | r5
            r41 = 0
            r34 = 1
            r16 = r56
            r17 = r6
            r18 = r10
            r20 = r2
            r22 = r0
            r23 = r4
            r24 = r7
            r25 = r8
            r27 = r12
            r28 = r15
            r29 = r42
            r31 = r44
            r32 = r45
            r33 = r46
            r35 = r47
            r36 = r48
            r37 = r49
            r38 = r77
            m2374TextIbK3jfQ(r16, r17, r18, r20, r22, r23, r24, r25, r27, r28, r29, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L3c0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3c0:
            r13 = r15
            r14 = r42
            r16 = r44
            r17 = r45
            r18 = r46
            r19 = r47
            r20 = r48
            r21 = r49
            r51 = r7
            r7 = r0
            r52 = r8
            r8 = r4
            r9 = r51
            r54 = r2
            r2 = r6
            r5 = r54
            r3 = r10
            r10 = r52
        L3df:
            androidx.compose.runtime.ScopeUpdateScope r1 = r77.endRestartGroup()
            if (r1 == 0) goto L3ff
            androidx.compose.material3.TextKt$Text$7 r25 = new androidx.compose.material3.TextKt$Text$7
            r0 = r25
            r50 = r1
            r1 = r56
            r22 = r78
            r23 = r79
            r24 = r80
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r0 = r25
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r50
            r1.updateScope(r0)
        L3ff:
            return
    }

    /* renamed from: Text--4IGK_g  reason: not valid java name */
    public static final void m2373Text4IGK_g(java.lang.String r68, androidx.compose.ui.Modifier r69, long r70, long r72, androidx.compose.ui.text.font.FontStyle r74, androidx.compose.ui.text.font.FontWeight r75, androidx.compose.ui.text.font.FontFamily r76, long r77, androidx.compose.ui.text.style.TextDecoration r79, androidx.compose.ui.text.style.TextAlign r80, long r81, int r83, boolean r84, int r85, int r86, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r87, androidx.compose.ui.text.TextStyle r88, androidx.compose.runtime.Composer r89, int r90, int r91, int r92) {
            r14 = r90
            r15 = r91
            r13 = r92
            r0 = -2055108902(0xffffffff858186da, float:-1.2180638E-35)
            r1 = r89
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Text)P(14,9,0:c#ui.graphics.Color,2:c#ui.unit.TextUnit,3:c#ui.text.font.FontStyle,4!1,5:c#ui.unit.TextUnit,16,15:c#ui.text.style.TextAlign,6:c#ui.unit.TextUnit,11:c#ui.text.style.TextOverflow,12)108@5620L7,113@5732L530:Text.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r13 & 1
            if (r2 == 0) goto L1e
            r2 = r14 | 6
            r5 = r2
            r2 = r68
            goto L32
        L1e:
            r2 = r14 & 6
            if (r2 != 0) goto L2f
            r2 = r68
            boolean r5 = r1.changed(r2)
            if (r5 == 0) goto L2c
            r5 = 4
            goto L2d
        L2c:
            r5 = 2
        L2d:
            r5 = r5 | r14
            goto L32
        L2f:
            r2 = r68
            r5 = r14
        L32:
            r6 = r13 & 2
            if (r6 == 0) goto L39
            r5 = r5 | 48
            goto L4c
        L39:
            r9 = r14 & 48
            if (r9 != 0) goto L4c
            r9 = r69
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L48
            r10 = 32
            goto L4a
        L48:
            r10 = 16
        L4a:
            r5 = r5 | r10
            goto L4e
        L4c:
            r9 = r69
        L4e:
            r10 = r13 & 4
            if (r10 == 0) goto L57
            r5 = r5 | 384(0x180, float:5.38E-43)
            r7 = r70
            goto L6a
        L57:
            r3 = r14 & 384(0x180, float:5.38E-43)
            r7 = r70
            if (r3 != 0) goto L6a
            boolean r17 = r1.changed(r7)
            if (r17 == 0) goto L66
            r17 = 256(0x100, float:3.59E-43)
            goto L68
        L66:
            r17 = 128(0x80, float:1.8E-43)
        L68:
            r5 = r5 | r17
        L6a:
            r17 = r13 & 8
            r18 = 2048(0x800, float:2.87E-42)
            r19 = 1024(0x400, float:1.435E-42)
            if (r17 == 0) goto L77
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            r11 = r72
            goto L8a
        L77:
            r3 = r14 & 3072(0xc00, float:4.305E-42)
            r11 = r72
            if (r3 != 0) goto L8a
            boolean r22 = r1.changed(r11)
            if (r22 == 0) goto L86
            r22 = r18
            goto L88
        L86:
            r22 = r19
        L88:
            r5 = r5 | r22
        L8a:
            r22 = r13 & 16
            r23 = 16384(0x4000, float:2.2959E-41)
            r24 = 8192(0x2000, float:1.148E-41)
            if (r22 == 0) goto L95
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto La9
        L95:
            r3 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto La9
            r3 = r74
            boolean r26 = r1.changed(r3)
            if (r26 == 0) goto La4
            r26 = r23
            goto La6
        La4:
            r26 = r24
        La6:
            r5 = r5 | r26
            goto Lab
        La9:
            r3 = r74
        Lab:
            r26 = r13 & 32
            r27 = 131072(0x20000, float:1.83671E-40)
            r28 = 196608(0x30000, float:2.75506E-40)
            r29 = 65536(0x10000, float:9.1835E-41)
            if (r26 == 0) goto Lba
            r5 = r5 | r28
            r4 = r75
            goto Lcd
        Lba:
            r30 = r14 & r28
            r4 = r75
            if (r30 != 0) goto Lcd
            boolean r31 = r1.changed(r4)
            if (r31 == 0) goto Lc9
            r31 = r27
            goto Lcb
        Lc9:
            r31 = r29
        Lcb:
            r5 = r5 | r31
        Lcd:
            r31 = r13 & 64
            r32 = 1572864(0x180000, float:2.204052E-39)
            if (r31 == 0) goto Ld8
            r5 = r5 | r32
            r0 = r76
            goto Leb
        Ld8:
            r33 = r14 & r32
            r0 = r76
            if (r33 != 0) goto Leb
            boolean r34 = r1.changed(r0)
            if (r34 == 0) goto Le7
            r34 = 1048576(0x100000, float:1.469368E-39)
            goto Le9
        Le7:
            r34 = 524288(0x80000, float:7.34684E-40)
        Le9:
            r5 = r5 | r34
        Leb:
            r0 = r13 & 128(0x80, float:1.8E-43)
            r34 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Lf6
            r5 = r5 | r34
            r2 = r77
            goto L109
        Lf6:
            r34 = r14 & r34
            r2 = r77
            if (r34 != 0) goto L109
            boolean r34 = r1.changed(r2)
            if (r34 == 0) goto L105
            r34 = 8388608(0x800000, float:1.1754944E-38)
            goto L107
        L105:
            r34 = 4194304(0x400000, float:5.877472E-39)
        L107:
            r5 = r5 | r34
        L109:
            r2 = r13 & 256(0x100, float:3.59E-43)
            r3 = 100663296(0x6000000, float:2.4074124E-35)
            if (r2 == 0) goto L111
            r5 = r5 | r3
            goto L124
        L111:
            r3 = r3 & r14
            if (r3 != 0) goto L124
            r3 = r79
            boolean r34 = r1.changed(r3)
            if (r34 == 0) goto L11f
            r34 = 67108864(0x4000000, float:1.5046328E-36)
            goto L121
        L11f:
            r34 = 33554432(0x2000000, float:9.403955E-38)
        L121:
            r5 = r5 | r34
            goto L126
        L124:
            r3 = r79
        L126:
            r3 = r13 & 512(0x200, float:7.17E-43)
            r34 = 805306368(0x30000000, float:4.656613E-10)
            if (r3 == 0) goto L131
            r5 = r5 | r34
            r4 = r80
            goto L144
        L131:
            r34 = r14 & r34
            r4 = r80
            if (r34 != 0) goto L144
            boolean r34 = r1.changed(r4)
            if (r34 == 0) goto L140
            r34 = 536870912(0x20000000, float:1.0842022E-19)
            goto L142
        L140:
            r34 = 268435456(0x10000000, float:2.524355E-29)
        L142:
            r5 = r5 | r34
        L144:
            r4 = r13 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L14d
            r30 = r15 | 6
            r7 = r81
            goto L163
        L14d:
            r34 = r15 & 6
            r7 = r81
            if (r34 != 0) goto L161
            boolean r34 = r1.changed(r7)
            if (r34 == 0) goto L15c
            r30 = 4
            goto L15e
        L15c:
            r30 = 2
        L15e:
            r30 = r15 | r30
            goto L163
        L161:
            r30 = r15
        L163:
            r7 = r13 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L16a
            r30 = r30 | 48
            goto L180
        L16a:
            r8 = r15 & 48
            if (r8 != 0) goto L17e
            r8 = r83
            boolean r34 = r1.changed(r8)
            if (r34 == 0) goto L179
            r16 = 32
            goto L17b
        L179:
            r16 = 16
        L17b:
            r30 = r30 | r16
            goto L180
        L17e:
            r8 = r83
        L180:
            r8 = r30
            r9 = r13 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto L189
            r8 = r8 | 384(0x180, float:5.38E-43)
            goto L19d
        L189:
            r11 = r15 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L19d
            r11 = r84
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L198
            r25 = 256(0x100, float:3.59E-43)
            goto L19a
        L198:
            r25 = 128(0x80, float:1.8E-43)
        L19a:
            r8 = r8 | r25
            goto L19f
        L19d:
            r11 = r84
        L19f:
            r12 = r13 & 8192(0x2000, float:1.148E-41)
            if (r12 == 0) goto L1a6
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            goto L1b8
        L1a6:
            r11 = r15 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L1b8
            r11 = r85
            boolean r16 = r1.changed(r11)
            if (r16 == 0) goto L1b3
            goto L1b5
        L1b3:
            r18 = r19
        L1b5:
            r8 = r8 | r18
            goto L1ba
        L1b8:
            r11 = r85
        L1ba:
            r11 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r11 == 0) goto L1c3
            r8 = r8 | 24576(0x6000, float:3.4438E-41)
            r16 = r11
            goto L1d7
        L1c3:
            r16 = r11
            r11 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L1d7
            r11 = r86
            boolean r18 = r1.changed(r11)
            if (r18 == 0) goto L1d2
            goto L1d4
        L1d2:
            r23 = r24
        L1d4:
            r8 = r8 | r23
            goto L1d9
        L1d7:
            r11 = r86
        L1d9:
            r18 = 32768(0x8000, float:4.5918E-41)
            r18 = r13 & r18
            if (r18 == 0) goto L1e5
            r8 = r8 | r28
            r11 = r87
            goto L1f6
        L1e5:
            r19 = r15 & r28
            r11 = r87
            if (r19 != 0) goto L1f6
            boolean r19 = r1.changedInstance(r11)
            if (r19 == 0) goto L1f2
            goto L1f4
        L1f2:
            r27 = r29
        L1f4:
            r8 = r8 | r27
        L1f6:
            r19 = r15 & r32
            if (r19 != 0) goto L20e
            r19 = r13 & r29
            r11 = r88
            if (r19 != 0) goto L209
            boolean r19 = r1.changed(r11)
            if (r19 == 0) goto L209
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto L20b
        L209:
            r19 = 524288(0x80000, float:7.34684E-40)
        L20b:
            r8 = r8 | r19
            goto L210
        L20e:
            r11 = r88
        L210:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r11 = r5 & r19
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            if (r11 != r15) goto L24f
            r11 = 599187(0x92493, float:8.3964E-40)
            r11 = r11 & r8
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r11 != r15) goto L24f
            boolean r11 = r1.getSkipping()
            if (r11 != 0) goto L22a
            goto L24f
        L22a:
            r1.skipToGroupEnd()
            r2 = r69
            r3 = r70
            r5 = r72
            r7 = r74
            r8 = r75
            r9 = r76
            r10 = r77
            r12 = r79
            r13 = r80
            r14 = r81
            r16 = r83
            r17 = r84
            r18 = r85
            r19 = r86
            r20 = r87
            r21 = r88
            goto L44c
        L24f:
            r1.startDefaults()
            r11 = r14 & 1
            if (r11 == 0) goto L28b
            boolean r11 = r1.getDefaultsInvalid()
            if (r11 == 0) goto L25d
            goto L28b
        L25d:
            r1.skipToGroupEnd()
            r0 = r13 & r29
            if (r0 == 0) goto L268
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r8 = r8 & r0
        L268:
            r6 = r69
            r10 = r70
            r19 = r72
            r17 = r74
            r21 = r75
            r22 = r76
            r23 = r77
            r0 = r79
            r2 = r80
            r3 = r81
            r7 = r83
            r9 = r84
            r12 = r85
            r25 = r86
            r15 = r87
        L286:
            r13 = r8
            r8 = r88
            goto L33e
        L28b:
            if (r6 == 0) goto L292
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto L294
        L292:
            r6 = r69
        L294:
            if (r10 == 0) goto L29d
            androidx.compose.ui.graphics.Color$Companion r10 = androidx.compose.ui.graphics.Color.Companion
            long r10 = r10.m3876getUnspecified0d7_KjU()
            goto L29f
        L29d:
            r10 = r70
        L29f:
            if (r17 == 0) goto L2a8
            androidx.compose.ui.unit.TextUnit$Companion r15 = androidx.compose.ui.unit.TextUnit.Companion
            long r19 = r15.m6503getUnspecifiedXSAIIZE()
            goto L2aa
        L2a8:
            r19 = r72
        L2aa:
            r15 = 0
            if (r22 == 0) goto L2b0
            r17 = r15
            goto L2b2
        L2b0:
            r17 = r74
        L2b2:
            if (r26 == 0) goto L2b7
            r21 = r15
            goto L2b9
        L2b7:
            r21 = r75
        L2b9:
            if (r31 == 0) goto L2be
            r22 = r15
            goto L2c0
        L2be:
            r22 = r76
        L2c0:
            if (r0 == 0) goto L2c9
            androidx.compose.ui.unit.TextUnit$Companion r0 = androidx.compose.ui.unit.TextUnit.Companion
            long r23 = r0.m6503getUnspecifiedXSAIIZE()
            goto L2cb
        L2c9:
            r23 = r77
        L2cb:
            if (r2 == 0) goto L2cf
            r0 = r15
            goto L2d1
        L2cf:
            r0 = r79
        L2d1:
            if (r3 == 0) goto L2d5
            r2 = r15
            goto L2d7
        L2d5:
            r2 = r80
        L2d7:
            if (r4 == 0) goto L2e0
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L2e2
        L2e0:
            r3 = r81
        L2e2:
            if (r7 == 0) goto L2eb
            androidx.compose.ui.text.style.TextOverflow$Companion r7 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r7 = r7.m6237getClipgIe3tQ8()
            goto L2ed
        L2eb:
            r7 = r83
        L2ed:
            r25 = 1
            if (r9 == 0) goto L2f4
            r9 = r25
            goto L2f6
        L2f4:
            r9 = r84
        L2f6:
            if (r12 == 0) goto L2fc
            r12 = 2147483647(0x7fffffff, float:NaN)
            goto L2fe
        L2fc:
            r12 = r85
        L2fe:
            if (r16 == 0) goto L301
            goto L303
        L301:
            r25 = r86
        L303:
            if (r18 == 0) goto L306
            goto L308
        L306:
            r15 = r87
        L308:
            r16 = r13 & r29
            if (r16 == 0) goto L336
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.text.TextStyle> r16 = androidx.compose.material3.TextKt.LocalTextStyle
            r69 = r0
            r0 = r16
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r70 = r2
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            r71 = r3
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r2, r3)
            java.lang.Object r0 = r1.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.text.TextStyle r0 = (androidx.compose.ui.text.TextStyle) r0
            r2 = -3670017(0xffffffffffc7ffff, float:NaN)
            r8 = r8 & r2
            r2 = r70
            r3 = r71
            r13 = r8
            r8 = r0
            r0 = r69
            goto L33e
        L336:
            r69 = r0
            r70 = r2
            r71 = r3
            goto L286
        L33e:
            r1.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L352
            java.lang.String r14 = "androidx.compose.material3.Text (Text.kt:109)"
            r81 = r12
            r12 = -2055108902(0xffffffff858186da, float:-1.2180638E-35)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r5, r13, r14)
            goto L354
        L352:
            r81 = r12
        L354:
            r12 = -1827892941(0xffffffff930c9133, float:-1.7742073E-27)
            r1.startReplaceGroup(r12)
            java.lang.String r12 = ""
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r12)
            r26 = 16
            int r12 = (r10 > r26 ? 1 : (r10 == r26 ? 0 : -1))
            if (r12 == 0) goto L36a
            r82 = r10
            r35 = r82
            goto L3a4
        L36a:
            r12 = -1827892168(0xffffffff930c9438, float:-1.7743562E-27)
            r1.startReplaceGroup(r12)
            java.lang.String r12 = "*111@5715L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r12)
            long r26 = r8.m5814getColor0d7_KjU()
            r28 = 16
            int r12 = (r26 > r28 ? 1 : (r26 == r28 ? 0 : -1))
            if (r12 == 0) goto L382
            r82 = r10
            goto L39f
        L382:
            androidx.compose.runtime.ProvidableCompositionLocal r12 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r12 = (androidx.compose.runtime.CompositionLocal) r12
            r14 = 2023513938(0x789c5f52, float:2.5372864E34)
            r82 = r10
            java.lang.String r10 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r10)
            java.lang.Object r10 = r1.consume(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.graphics.Color r10 = (androidx.compose.ui.graphics.Color) r10
            long r26 = r10.m3850unboximpl()
        L39f:
            r1.endReplaceGroup()
            r35 = r26
        L3a4:
            r1.endReplaceGroup()
            if (r2 == 0) goto L3ae
            int r10 = r2.m6187unboximpl()
            goto L3b4
        L3ae:
            androidx.compose.ui.text.style.TextAlign$Companion r10 = androidx.compose.ui.text.style.TextAlign.Companion
            int r10 = r10.m6194getUnspecifiede0LSkKk()
        L3b4:
            r54 = r10
            r64 = 16609104(0xfd6f50, float:2.3274312E-38)
            r65 = 0
            r41 = 0
            r43 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r52 = 0
            r53 = 0
            r55 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r34 = r8
            r37 = r19
            r39 = r21
            r40 = r17
            r42 = r22
            r44 = r23
            r51 = r0
            r56 = r3
            androidx.compose.ui.text.TextStyle r10 = androidx.compose.ui.text.TextStyle.m5804mergedA7vx0o$default(r34, r35, r37, r39, r40, r41, r42, r43, r44, r46, r47, r48, r49, r51, r52, r53, r54, r55, r56, r58, r59, r60, r61, r62, r63, r64, r65)
            r5 = r5 & 126(0x7e, float:1.77E-43)
            int r11 = r13 >> 6
            r11 = r11 & 7168(0x1c00, float:1.0045E-41)
            r5 = r5 | r11
            int r11 = r13 << 9
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r11
            r5 = r5 | r12
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r11
            r5 = r5 | r12
            r12 = 3670016(0x380000, float:5.142788E-39)
            r12 = r12 & r11
            r5 = r5 | r12
            r12 = 29360128(0x1c00000, float:7.052966E-38)
            r11 = r11 & r12
            r5 = r5 | r11
            r11 = 256(0x100, float:3.59E-43)
            r12 = 0
            r69 = r68
            r70 = r6
            r71 = r10
            r72 = r15
            r73 = r7
            r74 = r9
            r75 = r81
            r76 = r25
            r77 = r12
            r78 = r1
            r79 = r5
            r80 = r11
            androidx.compose.foundation.text.BasicTextKt.m977BasicTextVhcvRP8(r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L42e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L42e:
            r18 = r81
            r12 = r0
            r13 = r2
            r2 = r6
            r16 = r7
            r7 = r17
            r5 = r19
            r10 = r23
            r19 = r25
            r17 = r9
            r20 = r15
            r9 = r22
            r14 = r3
            r3 = r82
            r67 = r21
            r21 = r8
            r8 = r67
        L44c:
            androidx.compose.runtime.ScopeUpdateScope r1 = r1.endRestartGroup()
            if (r1 == 0) goto L46c
            androidx.compose.material3.TextKt$Text$1 r25 = new androidx.compose.material3.TextKt$Text$1
            r0 = r25
            r66 = r1
            r1 = r68
            r22 = r90
            r23 = r91
            r24 = r92
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r0 = r25
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r66
            r1.updateScope(r0)
        L46c:
            return
    }

    /* renamed from: Text-IbK3jfQ  reason: not valid java name */
    public static final void m2374TextIbK3jfQ(androidx.compose.ui.text.AnnotatedString r61, androidx.compose.ui.Modifier r62, long r63, long r65, androidx.compose.ui.text.font.FontStyle r67, androidx.compose.ui.text.font.FontWeight r68, androidx.compose.ui.text.font.FontFamily r69, long r70, androidx.compose.ui.text.style.TextDecoration r72, androidx.compose.ui.text.style.TextAlign r73, long r74, int r76, boolean r77, int r78, int r79, java.util.Map<java.lang.String, androidx.compose.foundation.text.InlineTextContent> r80, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r81, androidx.compose.ui.text.TextStyle r82, androidx.compose.runtime.Composer r83, int r84, int r85, int r86) {
            r14 = r84
            r15 = r85
            r13 = r86
            r0 = 2027001676(0x78d1974c, float:3.4008085E34)
            r1 = r83
            androidx.compose.runtime.Composer r0 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(Text)P(15,10,0:c#ui.graphics.Color,2:c#ui.unit.TextUnit,3:c#ui.text.font.FontStyle,4!1,6:c#ui.unit.TextUnit,17,16:c#ui.text.style.TextAlign,7:c#ui.unit.TextUnit,12:c#ui.text.style.TextOverflow,13,8,9)254@11726L7,258@11837L706:Text.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r1)
            r1 = r13 & 1
            if (r1 == 0) goto L1e
            r1 = r14 | 6
            r4 = r1
            r1 = r61
            goto L32
        L1e:
            r1 = r14 & 6
            if (r1 != 0) goto L2f
            r1 = r61
            boolean r4 = r0.changed(r1)
            if (r4 == 0) goto L2c
            r4 = 4
            goto L2d
        L2c:
            r4 = 2
        L2d:
            r4 = r4 | r14
            goto L32
        L2f:
            r1 = r61
            r4 = r14
        L32:
            r5 = r13 & 2
            if (r5 == 0) goto L39
            r4 = r4 | 48
            goto L4c
        L39:
            r8 = r14 & 48
            if (r8 != 0) goto L4c
            r8 = r62
            boolean r9 = r0.changed(r8)
            if (r9 == 0) goto L48
            r9 = 32
            goto L4a
        L48:
            r9 = 16
        L4a:
            r4 = r4 | r9
            goto L4e
        L4c:
            r8 = r62
        L4e:
            r9 = r13 & 4
            if (r9 == 0) goto L57
            r4 = r4 | 384(0x180, float:5.38E-43)
            r2 = r63
            goto L6a
        L57:
            r12 = r14 & 384(0x180, float:5.38E-43)
            r2 = r63
            if (r12 != 0) goto L6a
            boolean r16 = r0.changed(r2)
            if (r16 == 0) goto L66
            r16 = 256(0x100, float:3.59E-43)
            goto L68
        L66:
            r16 = 128(0x80, float:1.8E-43)
        L68:
            r4 = r4 | r16
        L6a:
            r16 = r13 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L77
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            r7 = r65
            goto L8a
        L77:
            r6 = r14 & 3072(0xc00, float:4.305E-42)
            r7 = r65
            if (r6 != 0) goto L8a
            boolean r20 = r0.changed(r7)
            if (r20 == 0) goto L86
            r20 = r17
            goto L88
        L86:
            r20 = r18
        L88:
            r4 = r4 | r20
        L8a:
            r20 = r13 & 16
            r21 = 16384(0x4000, float:2.2959E-41)
            r22 = 8192(0x2000, float:1.148E-41)
            if (r20 == 0) goto L95
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto La9
        L95:
            r6 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto La9
            r6 = r67
            boolean r24 = r0.changed(r6)
            if (r24 == 0) goto La4
            r24 = r21
            goto La6
        La4:
            r24 = r22
        La6:
            r4 = r4 | r24
            goto Lab
        La9:
            r6 = r67
        Lab:
            r24 = r13 & 32
            r25 = 65536(0x10000, float:9.1835E-41)
            r26 = 196608(0x30000, float:2.75506E-40)
            r27 = 131072(0x20000, float:1.83671E-40)
            if (r24 == 0) goto Lba
            r4 = r4 | r26
            r10 = r68
            goto Lcd
        Lba:
            r28 = r14 & r26
            r10 = r68
            if (r28 != 0) goto Lcd
            boolean r29 = r0.changed(r10)
            if (r29 == 0) goto Lc9
            r29 = r27
            goto Lcb
        Lc9:
            r29 = r25
        Lcb:
            r4 = r4 | r29
        Lcd:
            r29 = r13 & 64
            r30 = 1572864(0x180000, float:2.204052E-39)
            if (r29 == 0) goto Ld8
            r4 = r4 | r30
            r11 = r69
            goto Leb
        Ld8:
            r31 = r14 & r30
            r11 = r69
            if (r31 != 0) goto Leb
            boolean r32 = r0.changed(r11)
            if (r32 == 0) goto Le7
            r32 = 1048576(0x100000, float:1.469368E-39)
            goto Le9
        Le7:
            r32 = 524288(0x80000, float:7.34684E-40)
        Le9:
            r4 = r4 | r32
        Leb:
            r12 = r13 & 128(0x80, float:1.8E-43)
            r33 = 12582912(0xc00000, float:1.7632415E-38)
            if (r12 == 0) goto Lf6
            r4 = r4 | r33
            r1 = r70
            goto L108
        Lf6:
            r34 = r14 & r33
            r1 = r70
            if (r34 != 0) goto L108
            boolean r3 = r0.changed(r1)
            if (r3 == 0) goto L105
            r3 = 8388608(0x800000, float:1.1754944E-38)
            goto L107
        L105:
            r3 = 4194304(0x400000, float:5.877472E-39)
        L107:
            r4 = r4 | r3
        L108:
            r3 = r13 & 256(0x100, float:3.59E-43)
            r34 = 100663296(0x6000000, float:2.4074124E-35)
            if (r3 == 0) goto L113
            r4 = r4 | r34
            r1 = r72
            goto L125
        L113:
            r34 = r14 & r34
            r1 = r72
            if (r34 != 0) goto L125
            boolean r2 = r0.changed(r1)
            if (r2 == 0) goto L122
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            goto L124
        L122:
            r2 = 33554432(0x2000000, float:9.403955E-38)
        L124:
            r4 = r4 | r2
        L125:
            r2 = r13 & 512(0x200, float:7.17E-43)
            r34 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L130
            r4 = r4 | r34
            r1 = r73
            goto L143
        L130:
            r34 = r14 & r34
            r1 = r73
            if (r34 != 0) goto L143
            boolean r34 = r0.changed(r1)
            if (r34 == 0) goto L13f
            r34 = 536870912(0x20000000, float:1.0842022E-19)
            goto L141
        L13f:
            r34 = 268435456(0x10000000, float:2.524355E-29)
        L141:
            r4 = r4 | r34
        L143:
            r1 = r13 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L14c
            r32 = r15 | 6
            r6 = r74
            goto L162
        L14c:
            r34 = r15 & 6
            r6 = r74
            if (r34 != 0) goto L160
            boolean r8 = r0.changed(r6)
            if (r8 == 0) goto L15b
            r32 = 4
            goto L15d
        L15b:
            r32 = 2
        L15d:
            r32 = r15 | r32
            goto L162
        L160:
            r32 = r15
        L162:
            r8 = r13 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L16b
            r32 = r32 | 48
            r6 = r76
            goto L17e
        L16b:
            r34 = r15 & 48
            r6 = r76
            if (r34 != 0) goto L17e
            boolean r7 = r0.changed(r6)
            if (r7 == 0) goto L17a
            r23 = 32
            goto L17c
        L17a:
            r23 = 16
        L17c:
            r32 = r32 | r23
        L17e:
            r7 = r32
            r6 = r13 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L187
            r7 = r7 | 384(0x180, float:5.38E-43)
            goto L19b
        L187:
            r10 = r15 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L19b
            r10 = r77
            boolean r19 = r0.changed(r10)
            if (r19 == 0) goto L196
            r28 = 256(0x100, float:3.59E-43)
            goto L198
        L196:
            r28 = 128(0x80, float:1.8E-43)
        L198:
            r7 = r7 | r28
            goto L19d
        L19b:
            r10 = r77
        L19d:
            r10 = r13 & 8192(0x2000, float:1.148E-41)
            if (r10 == 0) goto L1a4
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            goto L1b6
        L1a4:
            r11 = r15 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L1b6
            r11 = r78
            boolean r19 = r0.changed(r11)
            if (r19 == 0) goto L1b1
            goto L1b3
        L1b1:
            r17 = r18
        L1b3:
            r7 = r7 | r17
            goto L1b8
        L1b6:
            r11 = r78
        L1b8:
            r11 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r11 == 0) goto L1c1
            r7 = r7 | 24576(0x6000, float:3.4438E-41)
            r17 = r11
            goto L1d5
        L1c1:
            r17 = r11
            r11 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L1d5
            r11 = r79
            boolean r18 = r0.changed(r11)
            if (r18 == 0) goto L1d0
            goto L1d2
        L1d0:
            r21 = r22
        L1d2:
            r7 = r7 | r21
            goto L1d7
        L1d5:
            r11 = r79
        L1d7:
            r18 = 32768(0x8000, float:4.5918E-41)
            r18 = r13 & r18
            if (r18 == 0) goto L1e3
            r7 = r7 | r26
            r11 = r80
            goto L1f6
        L1e3:
            r19 = r15 & r26
            r11 = r80
            if (r19 != 0) goto L1f6
            boolean r19 = r0.changedInstance(r11)
            if (r19 == 0) goto L1f2
            r19 = r27
            goto L1f4
        L1f2:
            r19 = r25
        L1f4:
            r7 = r7 | r19
        L1f6:
            r19 = r13 & r25
            if (r19 == 0) goto L1ff
            r7 = r7 | r30
            r11 = r81
            goto L212
        L1ff:
            r21 = r15 & r30
            r11 = r81
            if (r21 != 0) goto L212
            boolean r21 = r0.changedInstance(r11)
            if (r21 == 0) goto L20e
            r21 = 1048576(0x100000, float:1.469368E-39)
            goto L210
        L20e:
            r21 = 524288(0x80000, float:7.34684E-40)
        L210:
            r7 = r7 | r21
        L212:
            r21 = r15 & r33
            if (r21 != 0) goto L22a
            r21 = r13 & r27
            r11 = r82
            if (r21 != 0) goto L225
            boolean r21 = r0.changed(r11)
            if (r21 == 0) goto L225
            r21 = 8388608(0x800000, float:1.1754944E-38)
            goto L227
        L225:
            r21 = 4194304(0x400000, float:5.877472E-39)
        L227:
            r7 = r7 | r21
            goto L22c
        L22a:
            r11 = r82
        L22c:
            r21 = 306783379(0x12492493, float:6.34695E-28)
            r11 = r4 & r21
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            if (r11 != r15) goto L26d
            r11 = 4793491(0x492493, float:6.717112E-39)
            r11 = r11 & r7
            r15 = 4793490(0x492492, float:6.71711E-39)
            if (r11 != r15) goto L26d
            boolean r11 = r0.getSkipping()
            if (r11 != 0) goto L246
            goto L26d
        L246:
            r0.skipToGroupEnd()
            r2 = r62
            r3 = r63
            r5 = r65
            r7 = r67
            r8 = r68
            r9 = r69
            r10 = r70
            r12 = r72
            r13 = r73
            r14 = r74
            r16 = r76
            r17 = r77
            r18 = r78
            r19 = r79
            r20 = r80
            r21 = r81
            r22 = r82
            goto L485
        L26d:
            r0.startDefaults()
            r11 = r14 & 1
            if (r11 == 0) goto L2ab
            boolean r11 = r0.getDefaultsInvalid()
            if (r11 == 0) goto L27b
            goto L2ab
        L27b:
            r0.skipToGroupEnd()
            r1 = r13 & r27
            if (r1 == 0) goto L286
            r1 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r7 = r7 & r1
        L286:
            r5 = r62
            r21 = r63
            r15 = r65
            r11 = r67
            r20 = r68
            r1 = r69
            r2 = r70
            r6 = r72
            r9 = r73
            r10 = r76
            r12 = r77
            r17 = r78
            r18 = r79
            r19 = r80
            r55 = r81
            r56 = r82
            r13 = r7
            r7 = r74
            goto L370
        L2ab:
            if (r5 == 0) goto L2b2
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            goto L2b4
        L2b2:
            r5 = r62
        L2b4:
            if (r9 == 0) goto L2bd
            androidx.compose.ui.graphics.Color$Companion r9 = androidx.compose.ui.graphics.Color.Companion
            long r21 = r9.m3876getUnspecified0d7_KjU()
            goto L2bf
        L2bd:
            r21 = r63
        L2bf:
            if (r16 == 0) goto L2c8
            androidx.compose.ui.unit.TextUnit$Companion r9 = androidx.compose.ui.unit.TextUnit.Companion
            long r15 = r9.m6503getUnspecifiedXSAIIZE()
            goto L2ca
        L2c8:
            r15 = r65
        L2ca:
            r9 = 0
            if (r20 == 0) goto L2cf
            r11 = r9
            goto L2d1
        L2cf:
            r11 = r67
        L2d1:
            if (r24 == 0) goto L2d6
            r20 = r9
            goto L2d8
        L2d6:
            r20 = r68
        L2d8:
            if (r29 == 0) goto L2dd
            r23 = r9
            goto L2df
        L2dd:
            r23 = r69
        L2df:
            if (r12 == 0) goto L2e8
            androidx.compose.ui.unit.TextUnit$Companion r12 = androidx.compose.ui.unit.TextUnit.Companion
            long r24 = r12.m6503getUnspecifiedXSAIIZE()
            goto L2ea
        L2e8:
            r24 = r70
        L2ea:
            if (r3 == 0) goto L2ee
            r3 = r9
            goto L2f0
        L2ee:
            r3 = r72
        L2f0:
            if (r2 == 0) goto L2f3
            goto L2f5
        L2f3:
            r9 = r73
        L2f5:
            if (r1 == 0) goto L2fe
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r1 = r1.m6503getUnspecifiedXSAIIZE()
            goto L300
        L2fe:
            r1 = r74
        L300:
            if (r8 == 0) goto L309
            androidx.compose.ui.text.style.TextOverflow$Companion r8 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r8 = r8.m6237getClipgIe3tQ8()
            goto L30b
        L309:
            r8 = r76
        L30b:
            r12 = 1
            if (r6 == 0) goto L310
            r6 = r12
            goto L312
        L310:
            r6 = r77
        L312:
            if (r10 == 0) goto L318
            r10 = 2147483647(0x7fffffff, float:NaN)
            goto L31a
        L318:
            r10 = r78
        L31a:
            if (r17 == 0) goto L31d
            goto L31f
        L31d:
            r12 = r79
        L31f:
            if (r18 == 0) goto L326
            java.util.Map r17 = kotlin.collections.MapsKt.emptyMap()
            goto L328
        L326:
            r17 = r80
        L328:
            if (r19 == 0) goto L32f
            androidx.compose.material3.TextKt$Text$4 r18 = androidx.compose.material3.TextKt$Text$4.INSTANCE
            kotlin.jvm.functions.Function1 r18 = (kotlin.jvm.functions.Function1) r18
            goto L331
        L32f:
            r18 = r81
        L331:
            r19 = r13 & r27
            if (r19 == 0) goto L357
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.text.TextStyle> r19 = androidx.compose.material3.TextKt.LocalTextStyle
            r62 = r1
            r1 = r19
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            r64 = r3
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            java.lang.Object r1 = r0.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.ui.text.TextStyle r1 = (androidx.compose.ui.text.TextStyle) r1
            r2 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r7 = r7 & r2
            r56 = r1
            goto L35d
        L357:
            r62 = r1
            r64 = r3
            r56 = r82
        L35d:
            r13 = r7
            r19 = r17
            r55 = r18
            r1 = r23
            r2 = r24
            r17 = r10
            r18 = r12
            r12 = r6
            r10 = r8
            r7 = r62
            r6 = r64
        L370:
            r0.endDefaults()
            boolean r23 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r23 == 0) goto L384
            r14 = 2027001676(0x78d1974c, float:3.4008085E34)
            r75 = r12
            java.lang.String r12 = "androidx.compose.material3.Text (Text.kt:255)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r4, r13, r12)
            goto L386
        L384:
            r75 = r12
        L386:
            r12 = -1827697581(0xffffffff930f8c53, float:-1.8118323E-27)
            r0.startReplaceGroup(r12)
            java.lang.String r12 = ""
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r12)
            r23 = 16
            int r12 = (r21 > r23 ? 1 : (r21 == r23 ? 0 : -1))
            if (r12 == 0) goto L39c
            r76 = r10
            r24 = r21
            goto L3d6
        L39c:
            r12 = -1827696808(0xffffffff930f8f58, float:-1.8119811E-27)
            r0.startReplaceGroup(r12)
            java.lang.String r12 = "*256@11820L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r12)
            long r23 = r56.m5814getColor0d7_KjU()
            r25 = 16
            int r12 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
            if (r12 == 0) goto L3b4
            r76 = r10
            goto L3d1
        L3b4:
            androidx.compose.runtime.ProvidableCompositionLocal r12 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r12 = (androidx.compose.runtime.CompositionLocal) r12
            r14 = 2023513938(0x789c5f52, float:2.5372864E34)
            r76 = r10
            java.lang.String r10 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r14, r10)
            java.lang.Object r10 = r0.consume(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.ui.graphics.Color r10 = (androidx.compose.ui.graphics.Color) r10
            long r23 = r10.m3850unboximpl()
        L3d1:
            r0.endReplaceGroup()
            r24 = r23
        L3d6:
            r0.endReplaceGroup()
            if (r9 == 0) goto L3e0
            int r10 = r9.m6187unboximpl()
            goto L3e6
        L3e0:
            androidx.compose.ui.text.style.TextAlign$Companion r10 = androidx.compose.ui.text.style.TextAlign.Companion
            int r10 = r10.m6194getUnspecifiede0LSkKk()
        L3e6:
            r43 = r10
            r53 = 16609104(0xfd6f50, float:2.3274312E-38)
            r54 = 0
            r30 = 0
            r32 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r41 = 0
            r42 = 0
            r44 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r23 = r56
            r26 = r15
            r28 = r20
            r29 = r11
            r31 = r1
            r33 = r2
            r40 = r6
            r45 = r7
            androidx.compose.ui.text.TextStyle r10 = androidx.compose.ui.text.TextStyle.m5804mergedA7vx0o$default(r23, r24, r26, r28, r29, r30, r31, r32, r33, r35, r36, r37, r38, r40, r41, r42, r43, r44, r45, r47, r48, r49, r50, r51, r52, r53, r54)
            r4 = r4 & 126(0x7e, float:1.77E-43)
            int r12 = r13 >> 9
            r12 = r12 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r12
            int r12 = r13 << 9
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r12
            r4 = r4 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r12
            r4 = r4 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r12
            r4 = r4 | r13
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            r13 = r13 & r12
            r4 = r4 | r13
            r13 = 234881024(0xe000000, float:1.5777218E-30)
            r12 = r12 & r13
            r4 = r4 | r12
            r12 = 512(0x200, float:7.17E-43)
            r13 = 0
            r62 = r61
            r63 = r5
            r64 = r10
            r65 = r55
            r66 = r76
            r67 = r75
            r68 = r17
            r69 = r18
            r70 = r19
            r71 = r13
            r72 = r0
            r73 = r4
            r74 = r12
            androidx.compose.foundation.text.BasicTextKt.m975BasicTextRWo7tUw(r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L466
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L466:
            r12 = r6
            r13 = r9
            r9 = r1
            r58 = r17
            r17 = r75
            r59 = r15
            r16 = r76
            r14 = r7
            r7 = r11
            r8 = r20
            r10 = r2
            r2 = r5
            r5 = r59
            r20 = r19
            r3 = r21
            r21 = r55
            r22 = r56
            r19 = r18
            r18 = r58
        L485:
            androidx.compose.runtime.ScopeUpdateScope r1 = r0.endRestartGroup()
            if (r1 == 0) goto L4a5
            androidx.compose.material3.TextKt$Text$5 r26 = new androidx.compose.material3.TextKt$Text$5
            r0 = r26
            r57 = r1
            r1 = r61
            r23 = r84
            r24 = r85
            r25 = r86
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r0 = r26
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r57
            r1.updateScope(r0)
        L4a5:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    /* renamed from: Text-fLXpl1I  reason: not valid java name */
    public static final /* synthetic */ void m2375TextfLXpl1I(java.lang.String r54, androidx.compose.ui.Modifier r55, long r56, long r58, androidx.compose.ui.text.font.FontStyle r60, androidx.compose.ui.text.font.FontWeight r61, androidx.compose.ui.text.font.FontFamily r62, long r63, androidx.compose.ui.text.style.TextDecoration r65, androidx.compose.ui.text.style.TextAlign r66, long r67, int r69, boolean r70, int r71, kotlin.jvm.functions.Function1 r72, androidx.compose.ui.text.TextStyle r73, androidx.compose.runtime.Composer r74, int r75, int r76, int r77) {
            r14 = r75
            r15 = r76
            r13 = r77
            r0 = 1968784669(0x7559451d, float:2.7542241E32)
            r1 = r74
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Text)P(13,8,0:c#ui.graphics.Color,2:c#ui.unit.TextUnit,3:c#ui.text.font.FontStyle,4!1,5:c#ui.unit.TextUnit,15,14:c#ui.text.style.TextAlign,6:c#ui.unit.TextUnit,10:c#ui.text.style.TextOverflow,11)156@7042L7,158@7058L322:Text.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r13 & 1
            if (r2 == 0) goto L1e
            r2 = r14 | 6
            r5 = r2
            r2 = r54
            goto L32
        L1e:
            r2 = r14 & 6
            if (r2 != 0) goto L2f
            r2 = r54
            boolean r5 = r1.changed(r2)
            if (r5 == 0) goto L2c
            r5 = 4
            goto L2d
        L2c:
            r5 = 2
        L2d:
            r5 = r5 | r14
            goto L32
        L2f:
            r2 = r54
            r5 = r14
        L32:
            r6 = r13 & 2
            if (r6 == 0) goto L39
            r5 = r5 | 48
            goto L4c
        L39:
            r9 = r14 & 48
            if (r9 != 0) goto L4c
            r9 = r55
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L48
            r10 = 32
            goto L4a
        L48:
            r10 = 16
        L4a:
            r5 = r5 | r10
            goto L4e
        L4c:
            r9 = r55
        L4e:
            r10 = r13 & 4
            if (r10 == 0) goto L57
            r5 = r5 | 384(0x180, float:5.38E-43)
            r7 = r56
            goto L6a
        L57:
            r3 = r14 & 384(0x180, float:5.38E-43)
            r7 = r56
            if (r3 != 0) goto L6a
            boolean r17 = r1.changed(r7)
            if (r17 == 0) goto L66
            r17 = 256(0x100, float:3.59E-43)
            goto L68
        L66:
            r17 = 128(0x80, float:1.8E-43)
        L68:
            r5 = r5 | r17
        L6a:
            r17 = r13 & 8
            r18 = 2048(0x800, float:2.87E-42)
            r19 = 1024(0x400, float:1.435E-42)
            if (r17 == 0) goto L77
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            r11 = r58
            goto L8a
        L77:
            r3 = r14 & 3072(0xc00, float:4.305E-42)
            r11 = r58
            if (r3 != 0) goto L8a
            boolean r22 = r1.changed(r11)
            if (r22 == 0) goto L86
            r22 = r18
            goto L88
        L86:
            r22 = r19
        L88:
            r5 = r5 | r22
        L8a:
            r22 = r13 & 16
            r23 = 16384(0x4000, float:2.2959E-41)
            r24 = 8192(0x2000, float:1.148E-41)
            if (r22 == 0) goto L95
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto La9
        L95:
            r3 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto La9
            r3 = r60
            boolean r26 = r1.changed(r3)
            if (r26 == 0) goto La4
            r26 = r23
            goto La6
        La4:
            r26 = r24
        La6:
            r5 = r5 | r26
            goto Lab
        La9:
            r3 = r60
        Lab:
            r26 = r13 & 32
            r27 = 65536(0x10000, float:9.1835E-41)
            r28 = 196608(0x30000, float:2.75506E-40)
            if (r26 == 0) goto Lb8
            r5 = r5 | r28
            r4 = r61
            goto Lcb
        Lb8:
            r29 = r14 & r28
            r4 = r61
            if (r29 != 0) goto Lcb
            boolean r30 = r1.changed(r4)
            if (r30 == 0) goto Lc7
            r30 = 131072(0x20000, float:1.83671E-40)
            goto Lc9
        Lc7:
            r30 = r27
        Lc9:
            r5 = r5 | r30
        Lcb:
            r30 = r13 & 64
            r31 = 1572864(0x180000, float:2.204052E-39)
            if (r30 == 0) goto Ld6
            r5 = r5 | r31
            r0 = r62
            goto Le9
        Ld6:
            r31 = r14 & r31
            r0 = r62
            if (r31 != 0) goto Le9
            boolean r32 = r1.changed(r0)
            if (r32 == 0) goto Le5
            r32 = 1048576(0x100000, float:1.469368E-39)
            goto Le7
        Le5:
            r32 = 524288(0x80000, float:7.34684E-40)
        Le7:
            r5 = r5 | r32
        Le9:
            r0 = r13 & 128(0x80, float:1.8E-43)
            r32 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Lf4
            r5 = r5 | r32
            r2 = r63
            goto L107
        Lf4:
            r32 = r14 & r32
            r2 = r63
            if (r32 != 0) goto L107
            boolean r32 = r1.changed(r2)
            if (r32 == 0) goto L103
            r32 = 8388608(0x800000, float:1.1754944E-38)
            goto L105
        L103:
            r32 = 4194304(0x400000, float:5.877472E-39)
        L105:
            r5 = r5 | r32
        L107:
            r2 = r13 & 256(0x100, float:3.59E-43)
            r3 = 100663296(0x6000000, float:2.4074124E-35)
            if (r2 == 0) goto L10f
            r5 = r5 | r3
            goto L122
        L10f:
            r3 = r3 & r14
            if (r3 != 0) goto L122
            r3 = r65
            boolean r32 = r1.changed(r3)
            if (r32 == 0) goto L11d
            r32 = 67108864(0x4000000, float:1.5046328E-36)
            goto L11f
        L11d:
            r32 = 33554432(0x2000000, float:9.403955E-38)
        L11f:
            r5 = r5 | r32
            goto L124
        L122:
            r3 = r65
        L124:
            r3 = r13 & 512(0x200, float:7.17E-43)
            r32 = 805306368(0x30000000, float:4.656613E-10)
            if (r3 == 0) goto L12f
            r5 = r5 | r32
            r4 = r66
            goto L142
        L12f:
            r32 = r14 & r32
            r4 = r66
            if (r32 != 0) goto L142
            boolean r32 = r1.changed(r4)
            if (r32 == 0) goto L13e
            r32 = 536870912(0x20000000, float:1.0842022E-19)
            goto L140
        L13e:
            r32 = 268435456(0x10000000, float:2.524355E-29)
        L140:
            r5 = r5 | r32
        L142:
            r4 = r13 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L14b
            r29 = r15 | 6
            r7 = r67
            goto L161
        L14b:
            r32 = r15 & 6
            r7 = r67
            if (r32 != 0) goto L15f
            boolean r32 = r1.changed(r7)
            if (r32 == 0) goto L15a
            r29 = 4
            goto L15c
        L15a:
            r29 = 2
        L15c:
            r29 = r15 | r29
            goto L161
        L15f:
            r29 = r15
        L161:
            r7 = r13 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L168
            r29 = r29 | 48
            goto L17e
        L168:
            r8 = r15 & 48
            if (r8 != 0) goto L17c
            r8 = r69
            boolean r32 = r1.changed(r8)
            if (r32 == 0) goto L177
            r16 = 32
            goto L179
        L177:
            r16 = 16
        L179:
            r29 = r29 | r16
            goto L17e
        L17c:
            r8 = r69
        L17e:
            r8 = r29
            r9 = r13 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto L187
            r8 = r8 | 384(0x180, float:5.38E-43)
            goto L19b
        L187:
            r11 = r15 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L19b
            r11 = r70
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L196
            r25 = 256(0x100, float:3.59E-43)
            goto L198
        L196:
            r25 = 128(0x80, float:1.8E-43)
        L198:
            r8 = r8 | r25
            goto L19d
        L19b:
            r11 = r70
        L19d:
            r12 = r13 & 8192(0x2000, float:1.148E-41)
            if (r12 == 0) goto L1a4
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            goto L1b6
        L1a4:
            r11 = r15 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L1b6
            r11 = r71
            boolean r16 = r1.changed(r11)
            if (r16 == 0) goto L1b1
            goto L1b3
        L1b1:
            r18 = r19
        L1b3:
            r8 = r8 | r18
            goto L1b8
        L1b6:
            r11 = r71
        L1b8:
            r11 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r11 == 0) goto L1c1
            r8 = r8 | 24576(0x6000, float:3.4438E-41)
            r16 = r11
            goto L1d5
        L1c1:
            r16 = r11
            r11 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L1d5
            r11 = r72
            boolean r18 = r1.changedInstance(r11)
            if (r18 == 0) goto L1d0
            goto L1d2
        L1d0:
            r23 = r24
        L1d2:
            r8 = r8 | r23
            goto L1d7
        L1d5:
            r11 = r72
        L1d7:
            r18 = r15 & r28
            r19 = 32768(0x8000, float:4.5918E-41)
            if (r18 != 0) goto L1ef
            r18 = r13 & r19
            r11 = r73
            if (r18 != 0) goto L1ec
            boolean r18 = r1.changed(r11)
            if (r18 == 0) goto L1ec
            r27 = 131072(0x20000, float:1.83671E-40)
        L1ec:
            r8 = r8 | r27
            goto L1f1
        L1ef:
            r11 = r73
        L1f1:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r11 = r5 & r18
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            if (r11 != r15) goto L230
            r11 = 74899(0x12493, float:1.04956E-40)
            r11 = r11 & r8
            r15 = 74898(0x12492, float:1.04954E-40)
            if (r11 != r15) goto L230
            boolean r11 = r1.getSkipping()
            if (r11 != 0) goto L20b
            goto L230
        L20b:
            r1.skipToGroupEnd()
            r2 = r55
            r3 = r56
            r5 = r58
            r7 = r60
            r8 = r61
            r9 = r62
            r10 = r63
            r12 = r65
            r13 = r66
            r14 = r67
            r16 = r69
            r17 = r70
            r18 = r71
            r19 = r72
            r20 = r73
            r74 = r1
            goto L3a9
        L230:
            r1.startDefaults()
            r11 = r14 & 1
            if (r11 == 0) goto L26a
            boolean r11 = r1.getDefaultsInvalid()
            if (r11 == 0) goto L23e
            goto L26a
        L23e:
            r1.skipToGroupEnd()
            r0 = r13 & r19
            if (r0 == 0) goto L249
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r8 = r8 & r0
        L249:
            r6 = r55
            r10 = r56
            r2 = r58
            r0 = r60
            r4 = r61
            r7 = r62
            r12 = r65
            r15 = r66
            r41 = r67
            r43 = r69
            r44 = r70
            r45 = r71
            r46 = r72
            r47 = r73
            r13 = r8
            r8 = r63
            goto L327
        L26a:
            if (r6 == 0) goto L271
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto L273
        L271:
            r6 = r55
        L273:
            if (r10 == 0) goto L27c
            androidx.compose.ui.graphics.Color$Companion r10 = androidx.compose.ui.graphics.Color.Companion
            long r10 = r10.m3876getUnspecified0d7_KjU()
            goto L27e
        L27c:
            r10 = r56
        L27e:
            if (r17 == 0) goto L287
            androidx.compose.ui.unit.TextUnit$Companion r15 = androidx.compose.ui.unit.TextUnit.Companion
            long r17 = r15.m6503getUnspecifiedXSAIIZE()
            goto L289
        L287:
            r17 = r58
        L289:
            r15 = 0
            if (r22 == 0) goto L28f
            r20 = r15
            goto L291
        L28f:
            r20 = r60
        L291:
            if (r26 == 0) goto L296
            r21 = r15
            goto L298
        L296:
            r21 = r61
        L298:
            if (r30 == 0) goto L29d
            r22 = r15
            goto L29f
        L29d:
            r22 = r62
        L29f:
            if (r0 == 0) goto L2a8
            androidx.compose.ui.unit.TextUnit$Companion r0 = androidx.compose.ui.unit.TextUnit.Companion
            long r23 = r0.m6503getUnspecifiedXSAIIZE()
            goto L2aa
        L2a8:
            r23 = r63
        L2aa:
            if (r2 == 0) goto L2ae
            r0 = r15
            goto L2b0
        L2ae:
            r0 = r65
        L2b0:
            if (r3 == 0) goto L2b3
            goto L2b5
        L2b3:
            r15 = r66
        L2b5:
            if (r4 == 0) goto L2be
            androidx.compose.ui.unit.TextUnit$Companion r2 = androidx.compose.ui.unit.TextUnit.Companion
            long r2 = r2.m6503getUnspecifiedXSAIIZE()
            goto L2c0
        L2be:
            r2 = r67
        L2c0:
            if (r7 == 0) goto L2c9
            androidx.compose.ui.text.style.TextOverflow$Companion r4 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r4 = r4.m6237getClipgIe3tQ8()
            goto L2cb
        L2c9:
            r4 = r69
        L2cb:
            if (r9 == 0) goto L2cf
            r7 = 1
            goto L2d1
        L2cf:
            r7 = r70
        L2d1:
            if (r12 == 0) goto L2d7
            r9 = 2147483647(0x7fffffff, float:NaN)
            goto L2d9
        L2d7:
            r9 = r71
        L2d9:
            if (r16 == 0) goto L2e0
            androidx.compose.material3.TextKt$Text$2 r12 = androidx.compose.material3.TextKt$Text$2.INSTANCE
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            goto L2e2
        L2e0:
            r12 = r72
        L2e2:
            r16 = r13 & r19
            if (r16 == 0) goto L30a
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.text.TextStyle> r16 = androidx.compose.material3.TextKt.LocalTextStyle
            r55 = r0
            r0 = r16
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r56 = r2
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r2, r3)
            java.lang.Object r0 = r1.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.text.TextStyle r0 = (androidx.compose.ui.text.TextStyle) r0
            r2 = -458753(0xfffffffffff8ffff, float:NaN)
            r8 = r8 & r2
            r41 = r56
            r47 = r0
            goto L312
        L30a:
            r55 = r0
            r56 = r2
            r41 = r56
            r47 = r73
        L312:
            r43 = r4
            r44 = r7
            r13 = r8
            r45 = r9
            r46 = r12
            r2 = r17
            r0 = r20
            r4 = r21
            r7 = r22
            r8 = r23
            r12 = r55
        L327:
            r1.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L33b
            java.lang.String r14 = "androidx.compose.material3.Text (Text.kt:157)"
            r74 = r1
            r1 = 1968784669(0x7559451d, float:2.7542241E32)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r13, r14)
            goto L33d
        L33b:
            r74 = r1
        L33d:
            r1 = 2147483646(0x7ffffffe, float:NaN)
            r38 = r5 & r1
            r1 = r13 & 14
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            r5 = r13 & 112(0x70, float:1.57E-43)
            r1 = r1 | r5
            r5 = r13 & 896(0x380, float:1.256E-42)
            r1 = r1 | r5
            r5 = r13 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r5
            int r5 = r13 << 3
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r5
            r1 = r1 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r13
            r39 = r1 | r5
            r40 = 0
            r34 = 1
            r16 = r54
            r17 = r6
            r18 = r10
            r20 = r2
            r22 = r0
            r23 = r4
            r24 = r7
            r25 = r8
            r27 = r12
            r28 = r15
            r29 = r41
            r31 = r43
            r32 = r44
            r33 = r45
            r35 = r46
            r36 = r47
            r37 = r74
            m2373Text4IGK_g(r16, r17, r18, r20, r22, r23, r24, r25, r27, r28, r29, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L38c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L38c:
            r13 = r15
            r14 = r41
            r16 = r43
            r17 = r44
            r18 = r45
            r19 = r46
            r20 = r47
            r49 = r7
            r7 = r0
            r50 = r8
            r8 = r4
            r9 = r49
            r52 = r2
            r2 = r6
            r5 = r52
            r3 = r10
            r10 = r50
        L3a9:
            androidx.compose.runtime.ScopeUpdateScope r1 = r74.endRestartGroup()
            if (r1 == 0) goto L3c9
            androidx.compose.material3.TextKt$Text$3 r24 = new androidx.compose.material3.TextKt$Text$3
            r0 = r24
            r48 = r1
            r1 = r54
            r21 = r75
            r22 = r76
            r23 = r77
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23)
            r0 = r24
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r48
            r1.updateScope(r0)
        L3c9:
            return
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.text.TextStyle> getLocalTextStyle() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.text.TextStyle> r0 = androidx.compose.material3.TextKt.LocalTextStyle
            return r0
    }
}
