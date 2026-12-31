package androidx.compose.foundation.layout;
/* compiled from: ContextualFlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0084\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r21\u0010\u000e\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0002\u0010\u0016\u001a\u0084\u0001\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u001921\u0010\u000e\u001a-\u0012\u0004\u0012\u00020\u001a\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0002\u0010\u001b\u001a¥\u0001\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010#\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00010%¢\u0006\u0002\b\u00140$2;\u0010&\u001a7\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110'¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0014H\u0001¢\u0006\u0002\u0010)\u001a¥\u0001\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010#\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00010%¢\u0006\u0002\b\u00140$2;\u0010&\u001a7\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110'¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0014H\u0001¢\u0006\u0002\u0010+¨\u0006,"}, d2 = {"ContextualFlowColumn", "", "itemCount", "", "modifier", "Landroidx/compose/ui/Modifier;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "maxItemsInEachColumn", "maxLines", "overflow", "Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "content", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/ContextualFlowColumnScope;", "Lkotlin/ParameterName;", "name", "index", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/ContextualFlowColumnOverflow;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "ContextualFlowRow", "maxItemsInEachRow", "Landroidx/compose/foundation/layout/ContextualFlowRowOverflow;", "Landroidx/compose/foundation/layout/ContextualFlowRowScope;", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/ContextualFlowRowOverflow;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "contextualColumnMeasureHelper", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "maxItemsInMainAxis", "overflowState", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "overflowComposables", "", "Lkotlin/Function0;", "getComposable", "Landroidx/compose/foundation/layout/FlowLineInfo;", "info", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;ILjava/util/List;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "contextualRowMeasurementHelper", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;ILjava/util/List;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextualFlowLayoutKt {
    public static final void ContextualFlowColumn(int r21, androidx.compose.ui.Modifier r22, androidx.compose.foundation.layout.Arrangement.Vertical r23, androidx.compose.foundation.layout.Arrangement.Horizontal r24, int r25, int r26, androidx.compose.foundation.layout.ContextualFlowColumnOverflow r27, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.ContextualFlowColumnScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            r8 = r28
            r9 = r30
            r10 = r31
            r0 = -588476895(0xffffffffdcec8e21, float:-5.3267494E17)
            r1 = r29
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ContextualFlowColumn)P(2,5,7,1,3,4,6)149@6671L65,152@6782L193,165@7201L270,157@7000L471,175@7477L90:ContextualFlowLayout.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r10 & 1
            if (r2 == 0) goto L1e
            r2 = r9 | 6
            r3 = r2
            r2 = r21
            goto L32
        L1e:
            r2 = r9 & 6
            if (r2 != 0) goto L2f
            r2 = r21
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2c
            r3 = 4
            goto L2d
        L2c:
            r3 = 2
        L2d:
            r3 = r3 | r9
            goto L32
        L2f:
            r2 = r21
            r3 = r9
        L32:
            r4 = r10 & 2
            if (r4 == 0) goto L39
            r3 = r3 | 48
            goto L4c
        L39:
            r5 = r9 & 48
            if (r5 != 0) goto L4c
            r5 = r22
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L48
            r6 = 32
            goto L4a
        L48:
            r6 = 16
        L4a:
            r3 = r3 | r6
            goto L4e
        L4c:
            r5 = r22
        L4e:
            r6 = r10 & 4
            if (r6 == 0) goto L55
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L68
        L55:
            r7 = r9 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L68
            r7 = r23
            boolean r11 = r1.changed(r7)
            if (r11 == 0) goto L64
            r11 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r11 = 128(0x80, float:1.8E-43)
        L66:
            r3 = r3 | r11
            goto L6a
        L68:
            r7 = r23
        L6a:
            r11 = r10 & 8
            if (r11 == 0) goto L71
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L84
        L71:
            r12 = r9 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L84
            r12 = r24
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L80
            r13 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r13 = 1024(0x400, float:1.435E-42)
        L82:
            r3 = r3 | r13
            goto L86
        L84:
            r12 = r24
        L86:
            r13 = r10 & 16
            if (r13 == 0) goto L8d
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto La0
        L8d:
            r14 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto La0
            r14 = r25
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto L9c
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L9e
        L9c:
            r15 = 8192(0x2000, float:1.148E-41)
        L9e:
            r3 = r3 | r15
            goto La2
        La0:
            r14 = r25
        La2:
            r15 = r10 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r15 == 0) goto Lad
            r3 = r3 | r16
            r0 = r26
            goto Lc0
        Lad:
            r16 = r9 & r16
            r0 = r26
            if (r16 != 0) goto Lc0
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Lbc
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lbe
        Lbc:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lbe:
            r3 = r3 | r17
        Lc0:
            r17 = r10 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto Lcb
            r3 = r3 | r18
            r0 = r27
            goto Lde
        Lcb:
            r18 = r9 & r18
            r0 = r27
            if (r18 != 0) goto Lde
            boolean r18 = r1.changed(r0)
            if (r18 == 0) goto Lda
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ldc
        Lda:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ldc:
            r3 = r3 | r18
        Lde:
            r0 = r10 & 128(0x80, float:1.8E-43)
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le7
            r3 = r3 | r18
            goto Lf7
        Le7:
            r0 = r9 & r18
            if (r0 != 0) goto Lf7
            boolean r0 = r1.changedInstance(r8)
            if (r0 == 0) goto Lf4
            r0 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf6
        Lf4:
            r0 = 4194304(0x400000, float:5.877472E-39)
        Lf6:
            r3 = r3 | r0
        Lf7:
            r0 = 4793491(0x492493, float:6.717112E-39)
            r0 = r0 & r3
            r2 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r2) goto L114
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L107
            goto L114
        L107:
            r1.skipToGroupEnd()
            r6 = r26
            r2 = r5
            r3 = r7
            r4 = r12
            r5 = r14
            r7 = r27
            goto L202
        L114:
            if (r4 == 0) goto L11b
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r5 = r0
        L11b:
            if (r6 == 0) goto L124
            androidx.compose.foundation.layout.Arrangement r0 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = r0.getTop()
            r7 = r0
        L124:
            if (r11 == 0) goto L12d
            androidx.compose.foundation.layout.Arrangement r0 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = r0.getStart()
            goto L12e
        L12d:
            r0 = r12
        L12e:
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r13 == 0) goto L135
            r4 = r2
            goto L136
        L135:
            r4 = r14
        L136:
            if (r15 == 0) goto L139
            goto L13b
        L139:
            r2 = r26
        L13b:
            if (r17 == 0) goto L144
            androidx.compose.foundation.layout.ContextualFlowColumnOverflow$Companion r6 = androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Companion
            androidx.compose.foundation.layout.ContextualFlowColumnOverflow r6 = r6.getClip()
            goto L146
        L144:
            r6 = r27
        L146:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L155
            r11 = -1
            java.lang.String r12 = "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:148)"
            r13 = -588476895(0xffffffffdcec8e21, float:-5.3267494E17)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r3, r11, r12)
        L155:
            r11 = -1055927072(0xffffffffc10fd4e0, float:-8.989471)
            java.lang.String r12 = "CC(remember):ContextualFlowLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r12)
            r11 = 3670016(0x380000, float:5.142788E-39)
            r11 = r11 & r3
            r13 = 1
            r14 = 1048576(0x100000, float:1.469368E-39)
            if (r11 != r14) goto L167
            r14 = r13
            goto L168
        L167:
            r14 = 0
        L168:
            java.lang.Object r15 = r1.rememberedValue()
            if (r14 != 0) goto L176
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r15 != r14) goto L17d
        L176:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r15 = r6.createOverflowState$foundation_layout_release()
            r1.updateRememberedValue(r15)
        L17d:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r15 = (androidx.compose.foundation.layout.FlowLayoutOverflowState) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r14 = -1055923392(0xffffffffc10fe340, float:-8.992981)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r12)
            r12 = 1048576(0x100000, float:1.469368E-39)
            if (r11 != r12) goto L18e
            r11 = r13
            goto L18f
        L18e:
            r11 = 0
        L18f:
            java.lang.Object r12 = r1.rememberedValue()
            if (r11 != 0) goto L19d
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L1ab
        L19d:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r12 = r11
            java.util.List r12 = (java.util.List) r12
            r6.addOverflowComposables$foundation_layout_release(r15, r12)
            r1.updateRememberedValue(r12)
        L1ab:
            r17 = r12
            java.util.List r17 = (java.util.List) r17
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1 r11 = new androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1
            r11.<init>(r8)
            r12 = 54
            r14 = 302435318(0x1206cbf6, float:4.2534346E-28)
            androidx.compose.runtime.internal.ComposableLambda r11 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r13, r11, r1, r12)
            r19 = r11
            kotlin.jvm.functions.Function4 r19 = (kotlin.jvm.functions.Function4) r19
            int r11 = r3 >> 6
            r12 = r11 & 14
            r12 = r12 | r18
            r13 = r11 & 112(0x70, float:1.57E-43)
            r12 = r12 | r13
            r13 = r11 & 896(0x380, float:1.256E-42)
            r12 = r12 | r13
            r11 = r11 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r12
            int r12 = r3 << 15
            r13 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r13
            r20 = r11 | r12
            r11 = r7
            r12 = r0
            r13 = r4
            r14 = r2
            r23 = r0
            r0 = 0
            r16 = r21
            r18 = r19
            r19 = r1
            kotlin.jvm.functions.Function2 r11 = contextualColumnMeasureHelper(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            int r3 = r3 >> 3
            r3 = r3 & 14
            androidx.compose.ui.layout.SubcomposeLayoutKt.SubcomposeLayout(r5, r11, r1, r3, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1fb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1fb:
            r3 = r7
            r7 = r6
            r6 = r2
            r2 = r5
            r5 = r4
            r4 = r23
        L202:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L21b
            androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1 r12 = new androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowColumn$1
            r0 = r12
            r1 = r21
            r8 = r28
            r9 = r30
            r10 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L21b:
            return
    }

    public static final void ContextualFlowRow(int r21, androidx.compose.ui.Modifier r22, androidx.compose.foundation.layout.Arrangement.Horizontal r23, androidx.compose.foundation.layout.Arrangement.Vertical r24, int r25, int r26, androidx.compose.foundation.layout.ContextualFlowRowOverflow r27, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.ContextualFlowRowScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            r8 = r28
            r9 = r30
            r10 = r31
            r0 = -341770689(0xffffffffeba0fe3f, float:-3.8925755E26)
            r1 = r29
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ContextualFlowRow)P(2,5,1,7,3,4,6)74@3434L65,77@3545L193,90@3961L267,82@3763L465,99@4233L90:ContextualFlowLayout.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r10 & 1
            if (r2 == 0) goto L1e
            r2 = r9 | 6
            r3 = r2
            r2 = r21
            goto L32
        L1e:
            r2 = r9 & 6
            if (r2 != 0) goto L2f
            r2 = r21
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2c
            r3 = 4
            goto L2d
        L2c:
            r3 = 2
        L2d:
            r3 = r3 | r9
            goto L32
        L2f:
            r2 = r21
            r3 = r9
        L32:
            r4 = r10 & 2
            if (r4 == 0) goto L39
            r3 = r3 | 48
            goto L4c
        L39:
            r5 = r9 & 48
            if (r5 != 0) goto L4c
            r5 = r22
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L48
            r6 = 32
            goto L4a
        L48:
            r6 = 16
        L4a:
            r3 = r3 | r6
            goto L4e
        L4c:
            r5 = r22
        L4e:
            r6 = r10 & 4
            if (r6 == 0) goto L55
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L68
        L55:
            r7 = r9 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L68
            r7 = r23
            boolean r11 = r1.changed(r7)
            if (r11 == 0) goto L64
            r11 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r11 = 128(0x80, float:1.8E-43)
        L66:
            r3 = r3 | r11
            goto L6a
        L68:
            r7 = r23
        L6a:
            r11 = r10 & 8
            if (r11 == 0) goto L71
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L84
        L71:
            r12 = r9 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L84
            r12 = r24
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L80
            r13 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r13 = 1024(0x400, float:1.435E-42)
        L82:
            r3 = r3 | r13
            goto L86
        L84:
            r12 = r24
        L86:
            r13 = r10 & 16
            if (r13 == 0) goto L8d
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto La0
        L8d:
            r14 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto La0
            r14 = r25
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto L9c
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L9e
        L9c:
            r15 = 8192(0x2000, float:1.148E-41)
        L9e:
            r3 = r3 | r15
            goto La2
        La0:
            r14 = r25
        La2:
            r15 = r10 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r15 == 0) goto Lad
            r3 = r3 | r16
            r0 = r26
            goto Lc0
        Lad:
            r16 = r9 & r16
            r0 = r26
            if (r16 != 0) goto Lc0
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Lbc
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lbe
        Lbc:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lbe:
            r3 = r3 | r17
        Lc0:
            r17 = r10 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto Lcb
            r3 = r3 | r18
            r0 = r27
            goto Lde
        Lcb:
            r18 = r9 & r18
            r0 = r27
            if (r18 != 0) goto Lde
            boolean r18 = r1.changed(r0)
            if (r18 == 0) goto Lda
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ldc
        Lda:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ldc:
            r3 = r3 | r18
        Lde:
            r0 = r10 & 128(0x80, float:1.8E-43)
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le7
            r3 = r3 | r18
            goto Lf7
        Le7:
            r0 = r9 & r18
            if (r0 != 0) goto Lf7
            boolean r0 = r1.changedInstance(r8)
            if (r0 == 0) goto Lf4
            r0 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf6
        Lf4:
            r0 = 4194304(0x400000, float:5.877472E-39)
        Lf6:
            r3 = r3 | r0
        Lf7:
            r0 = 4793491(0x492493, float:6.717112E-39)
            r0 = r0 & r3
            r2 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r2) goto L114
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L107
            goto L114
        L107:
            r1.skipToGroupEnd()
            r6 = r26
            r2 = r5
            r3 = r7
            r4 = r12
            r5 = r14
            r7 = r27
            goto L202
        L114:
            if (r4 == 0) goto L11b
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r5 = r0
        L11b:
            if (r6 == 0) goto L124
            androidx.compose.foundation.layout.Arrangement r0 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = r0.getStart()
            r7 = r0
        L124:
            if (r11 == 0) goto L12d
            androidx.compose.foundation.layout.Arrangement r0 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = r0.getTop()
            goto L12e
        L12d:
            r0 = r12
        L12e:
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r13 == 0) goto L135
            r4 = r2
            goto L136
        L135:
            r4 = r14
        L136:
            if (r15 == 0) goto L139
            goto L13b
        L139:
            r2 = r26
        L13b:
            if (r17 == 0) goto L144
            androidx.compose.foundation.layout.ContextualFlowRowOverflow$Companion r6 = androidx.compose.foundation.layout.ContextualFlowRowOverflow.Companion
            androidx.compose.foundation.layout.ContextualFlowRowOverflow r6 = r6.getClip()
            goto L146
        L144:
            r6 = r27
        L146:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L155
            r11 = -1
            java.lang.String r12 = "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:73)"
            r13 = -341770689(0xffffffffeba0fe3f, float:-3.8925755E26)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r3, r11, r12)
        L155:
            r11 = 1235053714(0x499d6c92, float:1289618.2)
            java.lang.String r12 = "CC(remember):ContextualFlowLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r12)
            r11 = 3670016(0x380000, float:5.142788E-39)
            r11 = r11 & r3
            r13 = 1
            r14 = 1048576(0x100000, float:1.469368E-39)
            if (r11 != r14) goto L167
            r14 = r13
            goto L168
        L167:
            r14 = 0
        L168:
            java.lang.Object r15 = r1.rememberedValue()
            if (r14 != 0) goto L176
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r15 != r14) goto L17d
        L176:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r15 = r6.createOverflowState$foundation_layout_release()
            r1.updateRememberedValue(r15)
        L17d:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r15 = (androidx.compose.foundation.layout.FlowLayoutOverflowState) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r14 = 1235057394(0x499d7af2, float:1290078.2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r12)
            r12 = 1048576(0x100000, float:1.469368E-39)
            if (r11 != r12) goto L18e
            r11 = r13
            goto L18f
        L18e:
            r11 = 0
        L18f:
            java.lang.Object r12 = r1.rememberedValue()
            if (r11 != 0) goto L19d
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L1ab
        L19d:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r12 = r11
            java.util.List r12 = (java.util.List) r12
            r6.addOverflowComposables$foundation_layout_release(r15, r12)
            r1.updateRememberedValue(r12)
        L1ab:
            r17 = r12
            java.util.List r17 = (java.util.List) r17
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1 r11 = new androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1
            r11.<init>(r8)
            r12 = 54
            r14 = -8464804(0xffffffffff7ed65c, float:-3.3873693E38)
            androidx.compose.runtime.internal.ComposableLambda r11 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r13, r11, r1, r12)
            r19 = r11
            kotlin.jvm.functions.Function4 r19 = (kotlin.jvm.functions.Function4) r19
            int r11 = r3 >> 6
            r12 = r11 & 14
            r12 = r12 | r18
            r13 = r11 & 112(0x70, float:1.57E-43)
            r12 = r12 | r13
            r13 = r11 & 896(0x380, float:1.256E-42)
            r12 = r12 | r13
            r11 = r11 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r12
            int r12 = r3 << 15
            r13 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r13
            r20 = r11 | r12
            r11 = r7
            r12 = r0
            r13 = r4
            r14 = r2
            r23 = r0
            r0 = 0
            r16 = r21
            r18 = r19
            r19 = r1
            kotlin.jvm.functions.Function2 r11 = contextualRowMeasurementHelper(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            int r3 = r3 >> 3
            r3 = r3 & 14
            androidx.compose.ui.layout.SubcomposeLayoutKt.SubcomposeLayout(r5, r11, r1, r3, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1fb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1fb:
            r3 = r7
            r7 = r6
            r6 = r2
            r2 = r5
            r5 = r4
            r4 = r23
        L202:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L21b
            androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1 r12 = new androidx.compose.foundation.layout.ContextualFlowLayoutKt$ContextualFlowRow$1
            r0 = r12
            r1 = r21
            r8 = r28
            r9 = r30
            r10 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L21b:
            return
    }

    public static final kotlin.jvm.functions.Function2<androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> contextualColumnMeasureHelper(androidx.compose.foundation.layout.Arrangement.Vertical r20, androidx.compose.foundation.layout.Arrangement.Horizontal r21, int r22, int r23, androidx.compose.foundation.layout.FlowLayoutOverflowState r24, int r25, java.util.List<? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r26, kotlin.jvm.functions.Function4<? super java.lang.Integer, ? super androidx.compose.foundation.layout.FlowLineInfo, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.Composer r28, int r29) {
            r0 = r28
            r1 = r29
            java.lang.String r2 = "C(contextualColumnMeasureHelper)P(7,1,3,4,6,2,5)383@15228L850:ContextualFlowLayout.kt#2w3rfo"
            r3 = 1009762916(0x3c2fc264, float:0.010727499)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L18
            r2 = -1
            java.lang.String r4 = "androidx.compose.foundation.layout.contextualColumnMeasureHelper (ContextualFlowLayout.kt:382)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L18:
            r2 = -1978242771(0xffffffff8a16692d, float:-7.242019E-33)
            java.lang.String r3 = "CC(remember):ContextualFlowLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            r2 = r1 & 14
            r2 = r2 ^ 6
            r3 = 4
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L32
            r2 = r20
            boolean r6 = r0.changed(r2)
            if (r6 != 0) goto L38
            goto L34
        L32:
            r2 = r20
        L34:
            r6 = r1 & 6
            if (r6 != r3) goto L3a
        L38:
            r3 = r5
            goto L3b
        L3a:
            r3 = r4
        L3b:
            r6 = r1 & 112(0x70, float:1.57E-43)
            r6 = r6 ^ 48
            r7 = 32
            r8 = r21
            if (r6 <= r7) goto L4b
            boolean r6 = r0.changed(r8)
            if (r6 != 0) goto L4f
        L4b:
            r6 = r1 & 48
            if (r6 != r7) goto L51
        L4f:
            r6 = r5
            goto L52
        L51:
            r6 = r4
        L52:
            r3 = r3 | r6
            r6 = r1 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            r7 = 256(0x100, float:3.59E-43)
            r15 = r22
            if (r6 <= r7) goto L63
            boolean r6 = r0.changed(r15)
            if (r6 != 0) goto L67
        L63:
            r6 = r1 & 384(0x180, float:5.38E-43)
            if (r6 != r7) goto L69
        L67:
            r6 = r5
            goto L6a
        L69:
            r6 = r4
        L6a:
            r3 = r3 | r6
            r6 = r1 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 ^ 3072(0xc00, float:4.305E-42)
            r7 = 2048(0x800, float:2.87E-42)
            r14 = r23
            if (r6 <= r7) goto L7b
            boolean r6 = r0.changed(r14)
            if (r6 != 0) goto L7f
        L7b:
            r6 = r1 & 3072(0xc00, float:4.305E-42)
            if (r6 != r7) goto L81
        L7f:
            r6 = r5
            goto L82
        L81:
            r6 = r4
        L82:
            r3 = r3 | r6
            r13 = r24
            boolean r6 = r0.changed(r13)
            r3 = r3 | r6
            r6 = 458752(0x70000, float:6.42848E-40)
            r6 = r6 & r1
            r7 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 ^ r7
            r9 = 131072(0x20000, float:1.83671E-40)
            r12 = r25
            if (r6 <= r9) goto L9c
            boolean r6 = r0.changed(r12)
            if (r6 != 0) goto La0
        L9c:
            r6 = r1 & r7
            if (r6 != r9) goto La2
        La0:
            r6 = r5
            goto La3
        La2:
            r6 = r4
        La3:
            r3 = r3 | r6
            r6 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r6 & r1
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r6 = r6 ^ r7
            r9 = 8388608(0x800000, float:1.1754944E-38)
            r11 = r27
            if (r6 <= r9) goto Lb6
            boolean r6 = r0.changed(r11)
            if (r6 != 0) goto Lb9
        Lb6:
            r1 = r1 & r7
            if (r1 != r9) goto Lba
        Lb9:
            r4 = r5
        Lba:
            r1 = r3 | r4
            java.lang.Object r3 = r28.rememberedValue()
            if (r1 != 0) goto Lca
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto Lf8
        Lca:
            float r10 = r20.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.CrossAxisAlignment r1 = androidx.compose.foundation.layout.FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START()
            float r3 = r21.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.FlowMeasureLazyPolicy r4 = new androidx.compose.foundation.layout.FlowMeasureLazyPolicy
            r7 = 0
            r19 = 0
            r6 = r4
            r8 = r21
            r9 = r20
            r11 = r1
            r12 = r3
            r13 = r25
            r14 = r23
            r15 = r22
            r16 = r24
            r17 = r26
            r18 = r27
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            kotlin.jvm.functions.Function2 r3 = r4.getMeasurePolicy()
            r0.updateRememberedValue(r3)
        Lf8:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L106
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L106:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            return r3
    }

    public static final kotlin.jvm.functions.Function2<androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> contextualRowMeasurementHelper(androidx.compose.foundation.layout.Arrangement.Horizontal r20, androidx.compose.foundation.layout.Arrangement.Vertical r21, int r22, int r23, androidx.compose.foundation.layout.FlowLayoutOverflowState r24, int r25, java.util.List<? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r26, kotlin.jvm.functions.Function4<? super java.lang.Integer, ? super androidx.compose.foundation.layout.FlowLineInfo, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.Composer r28, int r29) {
            r0 = r28
            r1 = r29
            java.lang.String r2 = "C(contextualRowMeasurementHelper)P(1,7,3,4,6,2,5)343@13891L847:ContextualFlowLayout.kt#2w3rfo"
            r3 = -43351224(0xfffffffffd6a8348, float:-1.9482563E37)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L18
            r2 = -1
            java.lang.String r4 = "androidx.compose.foundation.layout.contextualRowMeasurementHelper (ContextualFlowLayout.kt:342)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L18:
            r2 = 1138967354(0x43e3433a, float:454.5252)
            java.lang.String r3 = "CC(remember):ContextualFlowLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            r2 = r1 & 14
            r2 = r2 ^ 6
            r3 = 4
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L32
            r2 = r20
            boolean r6 = r0.changed(r2)
            if (r6 != 0) goto L38
            goto L34
        L32:
            r2 = r20
        L34:
            r6 = r1 & 6
            if (r6 != r3) goto L3a
        L38:
            r3 = r5
            goto L3b
        L3a:
            r3 = r4
        L3b:
            r6 = r1 & 112(0x70, float:1.57E-43)
            r6 = r6 ^ 48
            r7 = 32
            r9 = r21
            if (r6 <= r7) goto L4b
            boolean r6 = r0.changed(r9)
            if (r6 != 0) goto L4f
        L4b:
            r6 = r1 & 48
            if (r6 != r7) goto L51
        L4f:
            r6 = r5
            goto L52
        L51:
            r6 = r4
        L52:
            r3 = r3 | r6
            r6 = r1 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            r7 = 256(0x100, float:3.59E-43)
            r15 = r22
            if (r6 <= r7) goto L63
            boolean r6 = r0.changed(r15)
            if (r6 != 0) goto L67
        L63:
            r6 = r1 & 384(0x180, float:5.38E-43)
            if (r6 != r7) goto L69
        L67:
            r6 = r5
            goto L6a
        L69:
            r6 = r4
        L6a:
            r3 = r3 | r6
            r6 = r1 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 ^ 3072(0xc00, float:4.305E-42)
            r7 = 2048(0x800, float:2.87E-42)
            r14 = r23
            if (r6 <= r7) goto L7b
            boolean r6 = r0.changed(r14)
            if (r6 != 0) goto L7f
        L7b:
            r6 = r1 & 3072(0xc00, float:4.305E-42)
            if (r6 != r7) goto L81
        L7f:
            r6 = r5
            goto L82
        L81:
            r6 = r4
        L82:
            r3 = r3 | r6
            r13 = r24
            boolean r6 = r0.changed(r13)
            r3 = r3 | r6
            r6 = 458752(0x70000, float:6.42848E-40)
            r6 = r6 & r1
            r7 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 ^ r7
            r8 = 131072(0x20000, float:1.83671E-40)
            r12 = r25
            if (r6 <= r8) goto L9c
            boolean r6 = r0.changed(r12)
            if (r6 != 0) goto La0
        L9c:
            r6 = r1 & r7
            if (r6 != r8) goto La2
        La0:
            r6 = r5
            goto La3
        La2:
            r6 = r4
        La3:
            r3 = r3 | r6
            r6 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r6 & r1
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r6 = r6 ^ r7
            r8 = 8388608(0x800000, float:1.1754944E-38)
            r11 = r27
            if (r6 <= r8) goto Lb6
            boolean r6 = r0.changed(r11)
            if (r6 != 0) goto Lb9
        Lb6:
            r1 = r1 & r7
            if (r1 != r8) goto Lba
        Lb9:
            r4 = r5
        Lba:
            r1 = r3 | r4
            java.lang.Object r3 = r28.rememberedValue()
            if (r1 != 0) goto Lca
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto Lf8
        Lca:
            float r10 = r20.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.CrossAxisAlignment r1 = androidx.compose.foundation.layout.FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP()
            float r3 = r21.mo567getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.FlowMeasureLazyPolicy r4 = new androidx.compose.foundation.layout.FlowMeasureLazyPolicy
            r7 = 1
            r19 = 0
            r6 = r4
            r8 = r20
            r9 = r21
            r11 = r1
            r12 = r3
            r13 = r25
            r14 = r23
            r15 = r22
            r16 = r24
            r17 = r26
            r18 = r27
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            kotlin.jvm.functions.Function2 r3 = r4.getMeasurePolicy()
            r0.updateRememberedValue(r3)
        Lf8:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L106
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L106:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            return r3
    }
}
