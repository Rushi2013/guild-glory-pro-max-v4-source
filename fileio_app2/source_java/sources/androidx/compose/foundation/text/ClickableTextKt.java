package androidx.compose.foundation.text;
/* compiled from: ClickableText.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008c\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001av\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001e\u0010\u0017\u001a\u00020\f*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"ClickableText", "", "text", "Landroidx/compose/ui/text/AnnotatedString;", "onHover", "Lkotlin/Function1;", "", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Landroidx/compose/ui/text/TextStyle;", "softWrap", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "maxLines", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "onClick", "ClickableText-03UYbkw", "(Landroidx/compose/ui/text/AnnotatedString;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ClickableText-4YKlhWE", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "containsWithinBounds", "Landroidx/compose/ui/text/MultiParagraph;", "positionOffset", "Landroidx/compose/ui/geometry/Offset;", "containsWithinBounds-Uv8p0NA", "(Landroidx/compose/ui/text/MultiParagraph;J)Z", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ClickableTextKt {
    @kotlin.Deprecated(message = "Use Text or BasicText and pass an AnnotatedString that contains a LinkAnnotation")
    /* renamed from: ClickableText-03UYbkw  reason: not valid java name */
    public static final void m981ClickableText03UYbkw(androidx.compose.ui.text.AnnotatedString r26, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.ui.Modifier r28, androidx.compose.ui.text.TextStyle r29, boolean r30, int r31, int r32, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r33, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
            r2 = r27
            r9 = r34
            r10 = r36
            r11 = r37
            r0 = 1020774372(0x3cd7c7e4, float:0.026340432)
            r1 = r35
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(ClickableText)P(8,3,1,7,6,5:c#ui.text.style.TextOverflow!1,4)163@7538L52,164@7616L24,171@7916L413,193@8556L76,186@8335L303:ClickableText.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r11 & 1
            if (r3 == 0) goto L20
            r3 = r10 | 6
            r5 = r3
            r3 = r26
            goto L34
        L20:
            r3 = r10 & 6
            if (r3 != 0) goto L31
            r3 = r26
            boolean r5 = r1.changed(r3)
            if (r5 == 0) goto L2e
            r5 = 4
            goto L2f
        L2e:
            r5 = 2
        L2f:
            r5 = r5 | r10
            goto L34
        L31:
            r3 = r26
            r5 = r10
        L34:
            r6 = r11 & 2
            if (r6 == 0) goto L3b
            r5 = r5 | 48
            goto L4b
        L3b:
            r6 = r10 & 48
            if (r6 != 0) goto L4b
            boolean r6 = r1.changedInstance(r2)
            if (r6 == 0) goto L48
            r6 = 32
            goto L4a
        L48:
            r6 = 16
        L4a:
            r5 = r5 | r6
        L4b:
            r6 = r11 & 4
            if (r6 == 0) goto L52
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L65
        L52:
            r8 = r10 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L65
            r8 = r28
            boolean r12 = r1.changed(r8)
            if (r12 == 0) goto L61
            r12 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r12 = 128(0x80, float:1.8E-43)
        L63:
            r5 = r5 | r12
            goto L67
        L65:
            r8 = r28
        L67:
            r12 = r11 & 8
            if (r12 == 0) goto L6e
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L81
        L6e:
            r13 = r10 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L81
            r13 = r29
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L7d
            r14 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7d:
            r14 = 1024(0x400, float:1.435E-42)
        L7f:
            r5 = r5 | r14
            goto L83
        L81:
            r13 = r29
        L83:
            r14 = r11 & 16
            if (r14 == 0) goto L8a
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8a:
            r15 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L9e
            r15 = r30
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto L99
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L9b
        L99:
            r16 = 8192(0x2000, float:1.148E-41)
        L9b:
            r5 = r5 | r16
            goto La0
        L9e:
            r15 = r30
        La0:
            r16 = r11 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto Lab
            r5 = r5 | r17
            r7 = r31
            goto Lbe
        Lab:
            r17 = r10 & r17
            r7 = r31
            if (r17 != 0) goto Lbe
            boolean r17 = r1.changed(r7)
            if (r17 == 0) goto Lba
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lbc
        Lba:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lbc:
            r5 = r5 | r17
        Lbe:
            r17 = r11 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto Lc9
            r5 = r5 | r18
            r4 = r32
            goto Ldc
        Lc9:
            r18 = r10 & r18
            r4 = r32
            if (r18 != 0) goto Ldc
            boolean r19 = r1.changed(r4)
            if (r19 == 0) goto Ld8
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto Lda
        Ld8:
            r19 = 524288(0x80000, float:7.34684E-40)
        Lda:
            r5 = r5 | r19
        Ldc:
            r0 = r11 & 128(0x80, float:1.8E-43)
            r20 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le7
            r5 = r5 | r20
            r3 = r33
            goto Lfa
        Le7:
            r20 = r10 & r20
            r3 = r33
            if (r20 != 0) goto Lfa
            boolean r21 = r1.changedInstance(r3)
            if (r21 == 0) goto Lf6
            r21 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf8
        Lf6:
            r21 = 4194304(0x400000, float:5.877472E-39)
        Lf8:
            r5 = r5 | r21
        Lfa:
            r3 = r11 & 256(0x100, float:3.59E-43)
            r21 = 100663296(0x6000000, float:2.4074124E-35)
            if (r3 == 0) goto L103
            r5 = r5 | r21
            goto L113
        L103:
            r3 = r10 & r21
            if (r3 != 0) goto L113
            boolean r3 = r1.changedInstance(r9)
            if (r3 == 0) goto L110
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            goto L112
        L110:
            r3 = 33554432(0x2000000, float:9.403955E-38)
        L112:
            r5 = r5 | r3
        L113:
            r3 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r3 & r5
            r4 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r4) goto L130
            boolean r3 = r1.getSkipping()
            if (r3 != 0) goto L123
            goto L130
        L123:
            r1.skipToGroupEnd()
            r6 = r7
            r3 = r8
            r4 = r13
            r5 = r15
            r7 = r32
            r8 = r33
            goto L293
        L130:
            if (r6 == 0) goto L137
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r8 = r3
        L137:
            if (r12 == 0) goto L140
            androidx.compose.ui.text.TextStyle$Companion r3 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r3 = r3.getDefault()
            goto L141
        L140:
            r3 = r13
        L141:
            if (r14 == 0) goto L145
            r6 = 1
            goto L146
        L145:
            r6 = r15
        L146:
            if (r16 == 0) goto L14e
            androidx.compose.ui.text.style.TextOverflow$Companion r7 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r7 = r7.m6237getClipgIe3tQ8()
        L14e:
            if (r17 == 0) goto L156
            r12 = 2147483647(0x7fffffff, float:NaN)
            r25 = r12
            goto L158
        L156:
            r25 = r32
        L158:
            if (r0 == 0) goto L15f
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$4 r0 = androidx.compose.foundation.text.ClickableTextKt$ClickableText$4.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L161
        L15f:
            r0 = r33
        L161:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L170
            r12 = -1
            java.lang.String r13 = "androidx.compose.foundation.text.ClickableText (ClickableText.kt:162)"
            r14 = 1020774372(0x3cd7c7e4, float:0.026340432)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r5, r12, r13)
        L170:
            r12 = 1498188796(0x594c8bfc, float:3.5984256E15)
            java.lang.String r13 = "CC(remember):ClickableText.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r12, r13)
            java.lang.Object r12 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r12 != r14) goto L18d
            r12 = 0
            r14 = 2
            androidx.compose.runtime.MutableState r12 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r12, r12, r14, r12)
            r1.updateRememberedValue(r12)
        L18d:
            androidx.compose.runtime.MutableState r12 = (androidx.compose.runtime.MutableState) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r14 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r15 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r15)
            r14 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r15 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r15)
            java.lang.Object r14 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r15.getEmpty()
            if (r14 != r15) goto L1bf
            kotlin.coroutines.EmptyCoroutineContext r14 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r14 = (kotlin.coroutines.CoroutineContext) r14
            kotlinx.coroutines.CoroutineScope r14 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r14, r1)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r15 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r15.<init>(r14)
            r1.updateRememberedValue(r15)
            r14 = r15
        L1bf:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r14 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            kotlinx.coroutines.CoroutineScope r14 = r14.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier$Companion r15 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r15 = (androidx.compose.ui.Modifier) r15
            r4 = 1498201253(0x594cbca5, float:3.6017695E15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r4, r13)
            boolean r4 = r1.changedInstance(r14)
            r10 = r5 & 112(0x70, float:1.57E-43)
            r17 = 0
            r11 = 32
            if (r10 != r11) goto L1e3
            r10 = 1
            goto L1e5
        L1e3:
            r10 = r17
        L1e5:
            r4 = r4 | r10
            r10 = 234881024(0xe000000, float:1.5777218E-30)
            r10 = r10 & r5
            r11 = 67108864(0x4000000, float:1.5046328E-36)
            if (r10 != r11) goto L1ef
            r10 = 1
            goto L1f1
        L1ef:
            r10 = r17
        L1f1:
            r4 = r4 | r10
            java.lang.Object r10 = r1.rememberedValue()
            if (r4 != 0) goto L200
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r10 != r4) goto L218
        L200:
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1 r4 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1
            r10 = 0
            r28 = r4
            r29 = r14
            r30 = r27
            r31 = r12
            r32 = r34
            r33 = r10
            r28.<init>(r29, r30, r31, r32, r33)
            r10 = r4
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r1.updateRememberedValue(r10)
        L218:
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r15, r9, r2, r10)
            androidx.compose.ui.Modifier r4 = r8.then(r4)
            r10 = 1498221396(0x594d0b54, float:3.6071766E15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r13)
            r10 = 29360128(0x1c00000, float:7.052966E-38)
            r10 = r10 & r5
            r11 = 8388608(0x800000, float:1.1754944E-38)
            if (r10 != r11) goto L235
            r16 = 1
            goto L237
        L235:
            r16 = r17
        L237:
            java.lang.Object r10 = r1.rememberedValue()
            if (r16 != 0) goto L245
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r10 != r11) goto L24f
        L245:
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1 r10 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$5$1
            r10.<init>(r12, r0)
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r1.updateRememberedValue(r10)
        L24f:
            r15 = r10
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r10 = r5 & 14
            int r11 = r5 >> 3
            r12 = r11 & 896(0x380, float:1.256E-42)
            r10 = r10 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r12
            r10 = r10 | r11
            int r11 = r5 << 3
            r12 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r12
            r10 = r10 | r11
            r11 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r11
            r23 = r10 | r5
            r24 = 896(0x380, float:1.256E-42)
            r19 = 0
            r20 = 0
            r21 = 0
            r12 = r26
            r13 = r4
            r14 = r3
            r16 = r7
            r17 = r6
            r18 = r25
            r22 = r1
            androidx.compose.foundation.text.BasicTextKt.m975BasicTextRWo7tUw(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28c:
            r4 = r3
            r5 = r6
            r6 = r7
            r3 = r8
            r7 = r25
            r8 = r0
        L293:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L2ae
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$6 r13 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$6
            r0 = r13
            r1 = r26
            r2 = r27
            r9 = r34
            r10 = r36
            r11 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L2ae:
            return
    }

    @kotlin.Deprecated(message = "Use Text or BasicText and pass an AnnotatedString that contains a LinkAnnotation")
    /* renamed from: ClickableText-4YKlhWE  reason: not valid java name */
    public static final void m982ClickableText4YKlhWE(androidx.compose.ui.text.AnnotatedString r24, androidx.compose.ui.Modifier r25, androidx.compose.ui.text.TextStyle r26, boolean r27, int r28, int r29, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r30, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r8 = r31
            r9 = r33
            r10 = r34
            r0 = -246609449(0xfffffffff14d09d7, float:-1.0153012E30)
            r1 = r32
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ClickableText)P(7,1,6,5,4:c#ui.text.style.TextOverflow!1,3)84@3976L52,85@4085L184,100@4490L76,93@4275L297:ClickableText.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r10 & 1
            if (r2 == 0) goto L1e
            r2 = r9 | 6
            r4 = r2
            r2 = r24
            goto L32
        L1e:
            r2 = r9 & 6
            if (r2 != 0) goto L2f
            r2 = r24
            boolean r4 = r1.changed(r2)
            if (r4 == 0) goto L2c
            r4 = 4
            goto L2d
        L2c:
            r4 = 2
        L2d:
            r4 = r4 | r9
            goto L32
        L2f:
            r2 = r24
            r4 = r9
        L32:
            r5 = r10 & 2
            if (r5 == 0) goto L39
            r4 = r4 | 48
            goto L4c
        L39:
            r6 = r9 & 48
            if (r6 != 0) goto L4c
            r6 = r25
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L48
            r7 = 32
            goto L4a
        L48:
            r7 = 16
        L4a:
            r4 = r4 | r7
            goto L4e
        L4c:
            r6 = r25
        L4e:
            r7 = r10 & 4
            if (r7 == 0) goto L55
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L68
        L55:
            r11 = r9 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L68
            r11 = r26
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L64
            r12 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r12 = 128(0x80, float:1.8E-43)
        L66:
            r4 = r4 | r12
            goto L6a
        L68:
            r11 = r26
        L6a:
            r12 = r10 & 8
            if (r12 == 0) goto L71
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L84
        L71:
            r13 = r9 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L84
            r13 = r27
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L80
            r14 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r14 = 1024(0x400, float:1.435E-42)
        L82:
            r4 = r4 | r14
            goto L86
        L84:
            r13 = r27
        L86:
            r14 = r10 & 16
            if (r14 == 0) goto L8d
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto La1
        L8d:
            r15 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto La1
            r15 = r28
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto L9c
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L9e
        L9c:
            r16 = 8192(0x2000, float:1.148E-41)
        L9e:
            r4 = r4 | r16
            goto La3
        La1:
            r15 = r28
        La3:
            r16 = r10 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto Lae
            r4 = r4 | r17
            r3 = r29
            goto Lc1
        Lae:
            r17 = r9 & r17
            r3 = r29
            if (r17 != 0) goto Lc1
            boolean r17 = r1.changed(r3)
            if (r17 == 0) goto Lbd
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lbf
        Lbd:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lbf:
            r4 = r4 | r17
        Lc1:
            r17 = r10 & 64
            r19 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto Lcc
            r4 = r4 | r19
            r0 = r30
            goto Ldf
        Lcc:
            r19 = r9 & r19
            r0 = r30
            if (r19 != 0) goto Ldf
            boolean r20 = r1.changedInstance(r0)
            if (r20 == 0) goto Ldb
            r20 = 1048576(0x100000, float:1.469368E-39)
            goto Ldd
        Ldb:
            r20 = 524288(0x80000, float:7.34684E-40)
        Ldd:
            r4 = r4 | r20
        Ldf:
            r0 = r10 & 128(0x80, float:1.8E-43)
            r20 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le8
            r4 = r4 | r20
            goto Lf8
        Le8:
            r0 = r9 & r20
            if (r0 != 0) goto Lf8
            boolean r0 = r1.changedInstance(r8)
            if (r0 == 0) goto Lf5
            r0 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf7
        Lf5:
            r0 = 4194304(0x400000, float:5.877472E-39)
        Lf7:
            r4 = r4 | r0
        Lf8:
            r0 = 4793491(0x492493, float:6.717112E-39)
            r0 = r0 & r4
            r2 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r2) goto L114
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L108
            goto L114
        L108:
            r1.skipToGroupEnd()
            r7 = r30
            r2 = r6
            r4 = r13
            r5 = r15
            r6 = r3
            r3 = r11
            goto L216
        L114:
            if (r5 == 0) goto L11b
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r6 = r0
        L11b:
            if (r7 == 0) goto L124
            androidx.compose.ui.text.TextStyle$Companion r0 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r0 = r0.getDefault()
            goto L125
        L124:
            r0 = r11
        L125:
            if (r12 == 0) goto L129
            r5 = 1
            goto L12a
        L129:
            r5 = r13
        L12a:
            if (r14 == 0) goto L133
            androidx.compose.ui.text.style.TextOverflow$Companion r7 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r7 = r7.m6237getClipgIe3tQ8()
            goto L134
        L133:
            r7 = r15
        L134:
            if (r16 == 0) goto L139
            r3 = 2147483647(0x7fffffff, float:NaN)
        L139:
            if (r17 == 0) goto L141
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$1 r11 = androidx.compose.foundation.text.ClickableTextKt$ClickableText$1.INSTANCE
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r15 = r11
            goto L143
        L141:
            r15 = r30
        L143:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L152
            r11 = -1
            java.lang.String r12 = "androidx.compose.foundation.text.ClickableText (ClickableText.kt:83)"
            r13 = -246609449(0xfffffffff14d09d7, float:-1.0153012E30)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r4, r11, r12)
        L152:
            r11 = 1498074812(0x594acebc, float:3.5678283E15)
            java.lang.String r12 = "CC(remember):ClickableText.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r12)
            java.lang.Object r11 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            r14 = 0
            if (r11 != r13) goto L16f
            r13 = 2
            androidx.compose.runtime.MutableState r11 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r14, r14, r13, r14)
            r1.updateRememberedValue(r11)
        L16f:
            androidx.compose.runtime.MutableState r11 = (androidx.compose.runtime.MutableState) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier$Companion r13 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r13 = (androidx.compose.ui.Modifier) r13
            r2 = 1498078432(0x594adce0, float:3.5688E15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r2, r12)
            r2 = 29360128(0x1c00000, float:7.052966E-38)
            r2 = r2 & r4
            r16 = 0
            r14 = 8388608(0x800000, float:1.1754944E-38)
            if (r2 != r14) goto L189
            r2 = 1
            goto L18b
        L189:
            r2 = r16
        L18b:
            java.lang.Object r14 = r1.rememberedValue()
            if (r2 != 0) goto L199
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r14 != r2) goto L1a5
        L199:
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1 r2 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1
            r14 = 0
            r2.<init>(r11, r8, r14)
            r14 = r2
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r1.updateRememberedValue(r14)
        L1a5:
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r13, r8, r14)
            androidx.compose.ui.Modifier r2 = r6.then(r2)
            r13 = 1498091284(0x594b0f14, float:3.57225E15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r13, r12)
            r12 = 3670016(0x380000, float:5.142788E-39)
            r13 = r4 & r12
            r14 = 1048576(0x100000, float:1.469368E-39)
            if (r13 != r14) goto L1c2
            r16 = 1
        L1c2:
            java.lang.Object r13 = r1.rememberedValue()
            if (r16 != 0) goto L1d0
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r13 != r14) goto L1da
        L1d0:
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1 r13 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$2$1
            r13.<init>(r11, r15)
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r1.updateRememberedValue(r13)
        L1da:
            r14 = r13
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r11 = 58254(0xe38e, float:8.1631E-41)
            r11 = r11 & r4
            r13 = 458752(0x70000, float:6.42848E-40)
            int r16 = r4 << 6
            r13 = r16 & r13
            r11 = r11 | r13
            int r4 = r4 << 3
            r4 = r4 & r12
            r22 = r11 | r4
            r23 = 896(0x380, float:1.256E-42)
            r18 = 0
            r19 = 0
            r20 = 0
            r11 = r24
            r12 = r2
            r13 = r0
            r2 = r15
            r15 = r7
            r16 = r5
            r17 = r3
            r21 = r1
            androidx.compose.foundation.text.BasicTextKt.m975BasicTextRWo7tUw(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L210
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L210:
            r4 = r5
            r5 = r7
            r7 = r2
            r2 = r6
            r6 = r3
            r3 = r0
        L216:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L22f
            androidx.compose.foundation.text.ClickableTextKt$ClickableText$3 r12 = new androidx.compose.foundation.text.ClickableTextKt$ClickableText$3
            r0 = r12
            r1 = r24
            r8 = r31
            r9 = r33
            r10 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L22f:
            return
    }

    private static final java.lang.Integer ClickableText_03UYbkw$getOffset(androidx.compose.runtime.MutableState<androidx.compose.ui.text.TextLayoutResult> r2, long r3) {
            java.lang.Object r2 = r2.getValue()
            androidx.compose.ui.text.TextLayoutResult r2 = (androidx.compose.ui.text.TextLayoutResult) r2
            r0 = 0
            if (r2 == 0) goto L21
            androidx.compose.ui.text.MultiParagraph r2 = r2.getMultiParagraph()
            if (r2 == 0) goto L21
            boolean r1 = m983containsWithinBoundsUv8p0NA(r2, r3)
            if (r1 == 0) goto L16
            goto L17
        L16:
            r2 = r0
        L17:
            if (r2 == 0) goto L21
            int r2 = r2.m5650getOffsetForPositionk4lQ0M(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
        L21:
            return r0
    }

    public static final /* synthetic */ java.lang.Integer access$ClickableText_03UYbkw$getOffset(androidx.compose.runtime.MutableState r0, long r1) {
            java.lang.Integer r0 = ClickableText_03UYbkw$getOffset(r0, r1)
            return r0
    }

    /* renamed from: containsWithinBounds-Uv8p0NA  reason: not valid java name */
    private static final boolean m983containsWithinBoundsUv8p0NA(androidx.compose.ui.text.MultiParagraph r2, long r3) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            r4 = 0
            int r1 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r1 <= 0) goto L23
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 < 0) goto L23
            float r4 = r2.getWidth()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 > 0) goto L23
            float r2 = r2.getHeight()
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 > 0) goto L23
            r2 = 1
            goto L24
        L23:
            r2 = 0
        L24:
            return r2
    }
}
