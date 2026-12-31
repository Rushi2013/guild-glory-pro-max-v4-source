package androidx.compose.animation;
/* compiled from: AnimatedContent.kt */
@kotlin.Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a´\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001f\b\u0002\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2%\b\u0002\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000721\u0010\u0013\u001a-\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u0017\u001aP\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2>\b\u0002\u0010\u001c\u001a8\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0 0\u0014\u001a¬\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020!2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001f\b\u0002\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2%\b\u0002\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000721\u0010\u0013\u001a-\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\"\u001a\u0015\u0010#\u001a\u00020\t*\u00020$2\u0006\u0010%\u001a\u00020&H\u0086\u0004\u001a\u0015\u0010'\u001a\u00020\t*\u00020$2\u0006\u0010%\u001a\u00020&H\u0087\u0004¨\u0006("}, d2 = {"AnimatedContent", "", "S", "targetState", "modifier", "Landroidx/compose/ui/Modifier;", "transitionSpec", "Lkotlin/Function1;", "Landroidx/compose/animation/AnimatedContentTransitionScope;", "Landroidx/compose/animation/ContentTransform;", "Lkotlin/ExtensionFunctionType;", "contentAlignment", "Landroidx/compose/ui/Alignment;", "label", "", "contentKey", "Lkotlin/ParameterName;", "name", "", "content", "Lkotlin/Function2;", "Landroidx/compose/animation/AnimatedContentScope;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Alignment;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "SizeTransform", "Landroidx/compose/animation/SizeTransform;", "clip", "", "sizeAnimationSpec", "Landroidx/compose/ui/unit/IntSize;", "initialSize", "targetSize", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/animation/core/Transition;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Alignment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "togetherWith", "Landroidx/compose/animation/EnterTransition;", "exit", "Landroidx/compose/animation/ExitTransition;", "with", "animation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimatedContentKt {
    public static final <S> void AnimatedContent(androidx.compose.animation.core.Transition<S> r20, androidx.compose.ui.Modifier r21, kotlin.jvm.functions.Function1<? super androidx.compose.animation.AnimatedContentTransitionScope<S>, androidx.compose.animation.ContentTransform> r22, androidx.compose.ui.Alignment r23, kotlin.jvm.functions.Function1<? super S, ? extends java.lang.Object> r24, kotlin.jvm.functions.Function4<? super androidx.compose.animation.AnimatedContentScope, ? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r7 = r20
            r8 = r27
            r0 = -114689412(0xfffffffff929fa7c, float:-5.516116E34)
            r1 = r26
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(AnimatedContent)P(3,4,1,2)714@34537L7,715@34565L106,719@34759L51,720@34832L69,808@39387L58,809@39479L45,819@39798L52,810@39529L327:AnimatedContent.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r28 & r1
            if (r1 == 0) goto L1b
            r1 = r8 | 6
            goto L2b
        L1b:
            r1 = r8 & 6
            if (r1 != 0) goto L2a
            boolean r1 = r9.changed(r7)
            if (r1 == 0) goto L27
            r1 = 4
            goto L28
        L27:
            r1 = 2
        L28:
            r1 = r1 | r8
            goto L2b
        L2a:
            r1 = r8
        L2b:
            r3 = r28 & 1
            if (r3 == 0) goto L32
            r1 = r1 | 48
            goto L45
        L32:
            r4 = r8 & 48
            if (r4 != 0) goto L45
            r4 = r21
            boolean r5 = r9.changed(r4)
            if (r5 == 0) goto L41
            r5 = 32
            goto L43
        L41:
            r5 = 16
        L43:
            r1 = r1 | r5
            goto L47
        L45:
            r4 = r21
        L47:
            r5 = r28 & 2
            if (r5 == 0) goto L4e
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L61
        L4e:
            r6 = r8 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L61
            r6 = r22
            boolean r10 = r9.changedInstance(r6)
            if (r10 == 0) goto L5d
            r10 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r10 = 128(0x80, float:1.8E-43)
        L5f:
            r1 = r1 | r10
            goto L63
        L61:
            r6 = r22
        L63:
            r10 = r28 & 4
            if (r10 == 0) goto L6a
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7d
        L6a:
            r11 = r8 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L7d
            r11 = r23
            boolean r12 = r9.changed(r11)
            if (r12 == 0) goto L79
            r12 = 2048(0x800, float:2.87E-42)
            goto L7b
        L79:
            r12 = 1024(0x400, float:1.435E-42)
        L7b:
            r1 = r1 | r12
            goto L7f
        L7d:
            r11 = r23
        L7f:
            r12 = r28 & 8
            if (r12 == 0) goto L86
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L99
        L86:
            r13 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L99
            r13 = r24
            boolean r14 = r9.changedInstance(r13)
            if (r14 == 0) goto L95
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L95:
            r14 = 8192(0x2000, float:1.148E-41)
        L97:
            r1 = r1 | r14
            goto L9b
        L99:
            r13 = r24
        L9b:
            r14 = r28 & 16
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto La3
            r1 = r1 | r15
            goto Lb6
        La3:
            r14 = r8 & r15
            if (r14 != 0) goto Lb6
            r14 = r25
            boolean r15 = r9.changedInstance(r14)
            if (r15 == 0) goto Lb2
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb2:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r1 = r1 | r15
            goto Lb8
        Lb6:
            r14 = r25
        Lb8:
            r15 = 74899(0x12493, float:1.04956E-40)
            r15 = r15 & r1
            r2 = 74898(0x12492, float:1.04954E-40)
            if (r15 != r2) goto Ld1
            boolean r2 = r9.getSkipping()
            if (r2 != 0) goto Lc8
            goto Ld1
        Lc8:
            r9.skipToGroupEnd()
            r2 = r4
            r3 = r6
            r4 = r11
            r5 = r13
            goto L433
        Ld1:
            if (r3 == 0) goto Ld9
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r15 = r2
            goto Lda
        Ld9:
            r15 = r4
        Lda:
            if (r5 == 0) goto Le1
            androidx.compose.animation.AnimatedContentKt$AnimatedContent$4 r2 = androidx.compose.animation.AnimatedContentKt$AnimatedContent$4.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r6 = r2
        Le1:
            if (r10 == 0) goto Lea
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
            r11 = r2
        Lea:
            if (r12 == 0) goto Lf1
            androidx.compose.animation.AnimatedContentKt$AnimatedContent$5 r2 = androidx.compose.animation.AnimatedContentKt$AnimatedContent$5.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r13 = r2
        Lf1:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r3 = -1
            if (r2 == 0) goto Lfd
            java.lang.String r2 = "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:713)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r2)
        Lfd:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r4)
            java.lang.Object r0 = r9.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.ui.unit.LayoutDirection r0 = (androidx.compose.ui.unit.LayoutDirection) r0
            r2 = -801903883(0xffffffffd033eaf5, float:-1.2074079E10)
            java.lang.String r10 = "CC(remember):AnimatedContent.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r10)
            r1 = r1 & 14
            r5 = 1
            r2 = 4
            if (r1 != r2) goto L124
            r2 = r5
            goto L125
        L124:
            r2 = 0
        L125:
            java.lang.Object r4 = r9.rememberedValue()
            if (r2 != 0) goto L133
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L13b
        L133:
            androidx.compose.animation.AnimatedContentTransitionScopeImpl r4 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl
            r4.<init>(r7, r11, r0)
            r9.updateRememberedValue(r4)
        L13b:
            androidx.compose.animation.AnimatedContentTransitionScopeImpl r4 = (androidx.compose.animation.AnimatedContentTransitionScopeImpl) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r2 = -801897730(0xffffffffd03402fe, float:-1.208038E10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r10)
            r2 = 4
            if (r1 != r2) goto L14b
            r2 = r5
            goto L14c
        L14b:
            r2 = 0
        L14c:
            java.lang.Object r3 = r9.rememberedValue()
            if (r2 != 0) goto L15a
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L169
        L15a:
            java.lang.Object r2 = r20.getCurrentState()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            androidx.compose.runtime.snapshots.SnapshotStateList r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf(r2)
            r9.updateRememberedValue(r3)
        L169:
            androidx.compose.runtime.snapshots.SnapshotStateList r3 = (androidx.compose.runtime.snapshots.SnapshotStateList) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r2 = -801895376(0xffffffffd0340c30, float:-1.208279E10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r10)
            r2 = 4
            if (r1 != r2) goto L179
            r1 = r5
            goto L17a
        L179:
            r1 = 0
        L17a:
            java.lang.Object r2 = r9.rememberedValue()
            if (r1 != 0) goto L188
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L18f
        L188:
            androidx.collection.MutableScatterMap r2 = androidx.collection.ScatterMapKt.mutableScatterMapOf()
            r9.updateRememberedValue(r2)
        L18f:
            androidx.collection.MutableScatterMap r2 = (androidx.collection.MutableScatterMap) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            java.lang.Object r1 = r20.getCurrentState()
            boolean r1 = r3.contains(r1)
            if (r1 != 0) goto L1a8
            r3.clear()
            java.lang.Object r1 = r20.getCurrentState()
            r3.add(r1)
        L1a8:
            java.lang.Object r1 = r20.getCurrentState()
            java.lang.Object r12 = r20.getTargetState()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r12)
            if (r1 == 0) goto L1ee
            int r1 = r3.size()
            if (r1 != r5) goto L1cb
            r1 = 0
            java.lang.Object r12 = r3.get(r1)
            java.lang.Object r1 = r20.getCurrentState()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
            if (r1 != 0) goto L1d5
        L1cb:
            r3.clear()
            java.lang.Object r1 = r20.getCurrentState()
            r3.add(r1)
        L1d5:
            int r1 = r2.getSize()
            if (r1 != r5) goto L1e5
            java.lang.Object r1 = r20.getCurrentState()
            boolean r1 = r2.containsKey(r1)
            if (r1 == 0) goto L1e8
        L1e5:
            r2.clear()
        L1e8:
            r4.setContentAlignment(r11)
            r4.setLayoutDirection$animation_release(r0)
        L1ee:
            java.lang.Object r0 = r20.getCurrentState()
            java.lang.Object r1 = r20.getTargetState()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L243
            java.lang.Object r0 = r20.getTargetState()
            boolean r0 = r3.contains(r0)
            if (r0 != 0) goto L243
            r0 = r3
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L20e:
            boolean r12 = r0.hasNext()
            if (r12 == 0) goto L230
            java.lang.Object r12 = r0.next()
            java.lang.Object r12 = r13.invoke(r12)
            java.lang.Object r5 = r20.getTargetState()
            java.lang.Object r5 = r13.invoke(r5)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r5)
            if (r5 == 0) goto L22c
            r0 = -1
            goto L232
        L22c:
            int r1 = r1 + 1
            r5 = 1
            goto L20e
        L230:
            r0 = -1
            r1 = -1
        L232:
            if (r1 != r0) goto L23c
            java.lang.Object r0 = r20.getTargetState()
            r3.add(r0)
            goto L243
        L23c:
            java.lang.Object r0 = r20.getTargetState()
            r3.set(r1, r0)
        L243:
            java.lang.Object r0 = r20.getTargetState()
            boolean r0 = r2.containsKey(r0)
            if (r0 == 0) goto L26c
            java.lang.Object r0 = r20.getCurrentState()
            boolean r0 = r2.containsKey(r0)
            if (r0 != 0) goto L258
            goto L26c
        L258:
            r0 = 915535767(0x3691f797, float:4.35016E-6)
            r9.startReplaceGroup(r0)
            r9.endReplaceGroup()
            r8 = r2
            r17 = r3
            r24 = r4
            r19 = r6
            r23 = r11
            goto L2d1
        L26c:
            r0 = 912931457(0x366a3a81, float:3.490277E-6)
            r9.startReplaceGroup(r0)
            java.lang.String r0 = "*756@36778L2565"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r0)
            r2.clear()
            r12 = r3
            java.util.List r12 = (java.util.List) r12
            int r5 = r12.size()
            r1 = 0
        L282:
            if (r1 >= r5) goto L2c5
            java.lang.Object r0 = r12.get(r1)
            androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1 r7 = new androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1
            r21 = r0
            r0 = r7
            r16 = r1
            r1 = r20
            r8 = r2
            r2 = r21
            r17 = r3
            r3 = r6
            r24 = r4
            r18 = r5
            r23 = r11
            r11 = 1
            r5 = r17
            r19 = r6
            r6 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = 54
            r1 = 885640742(0x34c9ce26, float:3.758916E-7)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r11, r7, r9, r0)
            r1 = r21
            r8.set(r1, r0)
            int r1 = r16 + 1
            r7 = r20
            r11 = r23
            r2 = r8
            r3 = r17
            r5 = r18
            r6 = r19
            r8 = r27
            goto L282
        L2c5:
            r8 = r2
            r17 = r3
            r24 = r4
            r19 = r6
            r23 = r11
            r9.endReplaceGroup()
        L2d1:
            androidx.compose.animation.core.Transition$Segment r0 = r20.getSegment()
            r1 = -801749627(0xffffffffd0364585, float:-1.2232037E10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r10)
            r4 = r24
            boolean r1 = r9.changed(r4)
            boolean r0 = r9.changed(r0)
            r0 = r0 | r1
            java.lang.Object r1 = r9.rememberedValue()
            if (r0 != 0) goto L2f8
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L2f5
            goto L2f8
        L2f5:
            r2 = r19
            goto L304
        L2f8:
            r2 = r19
            java.lang.Object r0 = r2.invoke(r4)
            r1 = r0
            androidx.compose.animation.ContentTransform r1 = (androidx.compose.animation.ContentTransform) r1
            r9.updateRememberedValue(r1)
        L304:
            androidx.compose.animation.ContentTransform r1 = (androidx.compose.animation.ContentTransform) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r0 = 0
            androidx.compose.ui.Modifier r1 = r4.createSizeAnimationModifier$animation_release(r1, r9, r0)
            androidx.compose.ui.Modifier r0 = r15.then(r1)
            r1 = -801736481(0xffffffffd03678df, float:-1.2245499E10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r10)
            java.lang.Object r1 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r1 != r3) goto L32c
            androidx.compose.animation.AnimatedContentMeasurePolicy r1 = new androidx.compose.animation.AnimatedContentMeasurePolicy
            r1.<init>(r4)
            r9.updateRememberedValue(r1)
        L32c:
            androidx.compose.animation.AnimatedContentMeasurePolicy r1 = (androidx.compose.animation.AnimatedContentMeasurePolicy) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r3, r4)
            r3 = 0
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r9, r3)
            androidx.compose.runtime.CompositionLocalMap r3 = r9.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r9, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r7 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r6, r7)
            androidx.compose.runtime.Applier r6 = r9.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L35f
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L35f:
            r9.startReusableNode()
            boolean r6 = r9.getInserting()
            if (r6 == 0) goto L36c
            r9.createNode(r5)
            goto L36f
        L36c:
            r9.useNode()
        L36f:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r9)
            androidx.compose.ui.layout.MeasurePolicy r1 = (androidx.compose.ui.layout.MeasurePolicy) r1
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r3, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r3 = r5.getInserting()
            if (r3 != 0) goto L3a1
            java.lang.Object r3 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r3 != 0) goto L3af
        L3a1:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r5.updateRememberedValue(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r5.apply(r3, r1)
        L3af:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r1)
            r0 = 1023567688(0x3d026748, float:0.031836778)
            java.lang.String r1 = "C:AnimatedContent.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            r0 = -1491001814(0xffffffffa7211e2a, float:-2.235959E-15)
            r9.startReplaceGroup(r0)
            java.lang.String r0 = ""
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r0)
            r3 = r17
            java.util.List r3 = (java.util.List) r3
            int r1 = r3.size()
            r4 = 0
        L3d4:
            if (r4 >= r1) goto L416
            java.lang.Object r5 = r3.get(r4)
            r6 = 1908315325(0x71be94bd, float:1.8874229E30)
            java.lang.Object r7 = r13.invoke(r5)
            r9.startMovableGroup(r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r0)
            java.lang.Object r5 = r8.get(r5)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            if (r5 != 0) goto L3fa
            r5 = -971711888(0xffffffffc614da70, float:-9526.609)
            r9.startReplaceGroup(r5)
            r9.endReplaceGroup()
            r6 = 0
            goto L410
        L3fa:
            r6 = 1908317105(0x71be9bb1, float:1.8876919E30)
            r9.startReplaceGroup(r6)
            java.lang.String r6 = "815@39722L8"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r6)
            r6 = 0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r5.invoke(r9, r7)
            r9.endReplaceGroup()
        L410:
            r9.endMovableGroup()
            int r4 = r4 + 1
            goto L3d4
        L416:
            r9.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r9.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L42e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L42e:
            r4 = r23
            r3 = r2
            r5 = r13
            r2 = r15
        L433:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto L44c
            androidx.compose.animation.AnimatedContentKt$AnimatedContent$9 r10 = new androidx.compose.animation.AnimatedContentKt$AnimatedContent$9
            r0 = r10
            r1 = r20
            r6 = r25
            r7 = r27
            r8 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L44c:
            return
    }

    public static final <S> void AnimatedContent(S r18, androidx.compose.ui.Modifier r19, kotlin.jvm.functions.Function1<? super androidx.compose.animation.AnimatedContentTransitionScope<S>, androidx.compose.animation.ContentTransform> r20, androidx.compose.ui.Alignment r21, java.lang.String r22, kotlin.jvm.functions.Function1<? super S, ? extends java.lang.Object> r23, kotlin.jvm.functions.Function4<? super androidx.compose.animation.AnimatedContentScope, ? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r1 = r18
            r8 = r26
            r0 = 2132720749(0x7f1ebc6d, float:2.1099639E38)
            r2 = r25
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(AnimatedContent)P(5,4,6,1,3,2)141@7507L58,142@7581L136:AnimatedContent.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r27 & 1
            if (r3 == 0) goto L19
            r3 = r8 | 6
            goto L32
        L19:
            r3 = r8 & 6
            if (r3 != 0) goto L31
            r3 = r8 & 8
            if (r3 != 0) goto L26
            boolean r3 = r2.changed(r1)
            goto L2a
        L26:
            boolean r3 = r2.changedInstance(r1)
        L2a:
            if (r3 == 0) goto L2e
            r3 = 4
            goto L2f
        L2e:
            r3 = 2
        L2f:
            r3 = r3 | r8
            goto L32
        L31:
            r3 = r8
        L32:
            r4 = r27 & 2
            if (r4 == 0) goto L39
            r3 = r3 | 48
            goto L4c
        L39:
            r5 = r8 & 48
            if (r5 != 0) goto L4c
            r5 = r19
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L48
            r6 = 32
            goto L4a
        L48:
            r6 = 16
        L4a:
            r3 = r3 | r6
            goto L4e
        L4c:
            r5 = r19
        L4e:
            r6 = r27 & 4
            if (r6 == 0) goto L55
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L68
        L55:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L68
            r7 = r20
            boolean r9 = r2.changedInstance(r7)
            if (r9 == 0) goto L64
            r9 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r9 = 128(0x80, float:1.8E-43)
        L66:
            r3 = r3 | r9
            goto L6a
        L68:
            r7 = r20
        L6a:
            r9 = r27 & 8
            if (r9 == 0) goto L71
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L84
        L71:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L84
            r10 = r21
            boolean r11 = r2.changed(r10)
            if (r11 == 0) goto L80
            r11 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r11 = 1024(0x400, float:1.435E-42)
        L82:
            r3 = r3 | r11
            goto L86
        L84:
            r10 = r21
        L86:
            r11 = r27 & 16
            if (r11 == 0) goto L8d
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto La0
        L8d:
            r12 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto La0
            r12 = r22
            boolean r13 = r2.changed(r12)
            if (r13 == 0) goto L9c
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L9e
        L9c:
            r13 = 8192(0x2000, float:1.148E-41)
        L9e:
            r3 = r3 | r13
            goto La2
        La0:
            r12 = r22
        La2:
            r13 = r27 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto Laa
            r3 = r3 | r14
            goto Lbc
        Laa:
            r14 = r14 & r8
            if (r14 != 0) goto Lbc
            r14 = r23
            boolean r15 = r2.changedInstance(r14)
            if (r15 == 0) goto Lb8
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lba
        Lb8:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lba:
            r3 = r3 | r15
            goto Lbe
        Lbc:
            r14 = r23
        Lbe:
            r15 = r27 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lc7
            r3 = r3 | r16
            goto Ldb
        Lc7:
            r15 = r8 & r16
            if (r15 != 0) goto Ldb
            r15 = r24
            boolean r16 = r2.changedInstance(r15)
            if (r16 == 0) goto Ld6
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld8
        Ld6:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld8:
            r3 = r3 | r16
            goto Ldd
        Ldb:
            r15 = r24
        Ldd:
            r16 = 599187(0x92493, float:8.3964E-40)
            r0 = r3 & r16
            r5 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r5) goto Lf8
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto Lee
            goto Lf8
        Lee:
            r2.skipToGroupEnd()
            r3 = r19
            r4 = r10
            r5 = r12
            r6 = r14
            goto L15f
        Lf8:
            if (r4 == 0) goto Lff
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L101
        Lff:
            r0 = r19
        L101:
            if (r6 == 0) goto L108
            androidx.compose.animation.AnimatedContentKt$AnimatedContent$1 r4 = androidx.compose.animation.AnimatedContentKt$AnimatedContent$1.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r7 = r4
        L108:
            if (r9 == 0) goto L111
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r4.getTopStart()
            goto L112
        L111:
            r4 = r10
        L112:
            if (r11 == 0) goto L117
            java.lang.String r5 = "AnimatedContent"
            goto L118
        L117:
            r5 = r12
        L118:
            if (r13 == 0) goto L11f
            androidx.compose.animation.AnimatedContentKt$AnimatedContent$2 r6 = androidx.compose.animation.AnimatedContentKt$AnimatedContent$2.INSTANCE
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            goto L120
        L11f:
            r6 = r14
        L120:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L12f
            r9 = -1
            java.lang.String r10 = "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)"
            r11 = 2132720749(0x7f1ebc6d, float:2.1099639E38)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r3, r9, r10)
        L12f:
            r9 = r3 & 14
            int r10 = r3 >> 9
            r10 = r10 & 112(0x70, float:1.57E-43)
            r9 = r9 | r10
            r10 = 0
            androidx.compose.animation.core.Transition r9 = androidx.compose.animation.core.TransitionKt.updateTransition(r1, r5, r2, r9, r10)
            r10 = r3 & 8176(0x1ff0, float:1.1457E-41)
            int r3 = r3 >> 3
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r3
            r10 = r10 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r11
            r16 = r10 | r3
            r17 = 0
            r10 = r0
            r11 = r7
            r12 = r4
            r13 = r6
            r14 = r24
            r15 = r2
            AnimatedContent(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L15e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L15e:
            r3 = r0
        L15f:
            androidx.compose.runtime.ScopeUpdateScope r10 = r2.endRestartGroup()
            if (r10 == 0) goto L17a
            androidx.compose.animation.AnimatedContentKt$AnimatedContent$3 r11 = new androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
            r0 = r11
            r1 = r18
            r2 = r3
            r3 = r7
            r7 = r24
            r8 = r26
            r9 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L17a:
            return
    }

    public static final androidx.compose.animation.SizeTransform SizeTransform(boolean r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.IntSize, ? extends androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize>> r2) {
            androidx.compose.animation.SizeTransformImpl r0 = new androidx.compose.animation.SizeTransformImpl
            r0.<init>(r1, r2)
            androidx.compose.animation.SizeTransform r0 = (androidx.compose.animation.SizeTransform) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.SizeTransform SizeTransform$default(boolean r0, kotlin.jvm.functions.Function2 r1, int r2, java.lang.Object r3) {
            r3 = r2 & 1
            if (r3 == 0) goto L5
            r0 = 1
        L5:
            r2 = r2 & 2
            if (r2 == 0) goto Ld
            androidx.compose.animation.AnimatedContentKt$SizeTransform$1 r1 = androidx.compose.animation.AnimatedContentKt$SizeTransform$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
        Ld:
            androidx.compose.animation.SizeTransform r0 = SizeTransform(r0, r1)
            return r0
    }

    public static final androidx.compose.animation.ContentTransform togetherWith(androidx.compose.animation.EnterTransition r8, androidx.compose.animation.ExitTransition r9) {
            androidx.compose.animation.ContentTransform r7 = new androidx.compose.animation.ContentTransform
            r5 = 12
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @kotlin.Deprecated(message = "Infix fun EnterTransition.with(ExitTransition) has been renamed to togetherWith", replaceWith = @kotlin.ReplaceWith(expression = "togetherWith(exit)", imports = {}))
    public static final androidx.compose.animation.ContentTransform with(androidx.compose.animation.EnterTransition r8, androidx.compose.animation.ExitTransition r9) {
            androidx.compose.animation.ContentTransform r7 = new androidx.compose.animation.ContentTransform
            r5 = 12
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }
}
