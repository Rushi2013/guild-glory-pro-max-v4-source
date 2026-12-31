package androidx.compose.animation;
/* compiled from: AnimatedVisibility.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0091\u0001\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0001¢\u0006\u0002\u0010\u001a\u001aa\u0010\u001b\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0002\u0010 \u001a[\u0010\u001b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0002\u0010!\u001ak\u0010\"\u001a\u00020\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0001¢\u0006\u0002\u0010#\u001am\u0010\u001b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0002\u0010$\u001ae\u0010\u001b\u001a\u00020\u0007*\u00020%2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0002\u0010&\u001a_\u0010\u001b\u001a\u00020\u0007*\u00020%2\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0002\u0010'\u001ae\u0010\u001b\u001a\u00020\u0007*\u00020(2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0002\u0010)\u001a_\u0010\u001b\u001a\u00020\u0007*\u00020(2\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0002\u0010*\u001a9\u0010+\u001a\u00020\u0003\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010,\u001a\u0002H\bH\u0003¢\u0006\u0002\u0010-\"\u001e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006.²\u0006\"\u0010/\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0013\"\u0004\b\u0000\u0010\bX\u008a\u0084\u0002²\u0006\u0010\u00100\u001a\u00020\u0001\"\u0004\b\u0000\u0010\bX\u008a\u0084\u0002"}, d2 = {"exitFinished", "", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "getExitFinished", "(Landroidx/compose/animation/core/Transition;)Z", "AnimatedEnterExitImpl", "", "T", "transition", "visible", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enter", "Landroidx/compose/animation/EnterTransition;", "exit", "Landroidx/compose/animation/ExitTransition;", "shouldDisposeBlock", "Lkotlin/Function2;", "onLookaheadMeasured", "Landroidx/compose/animation/OnLookaheadMeasured;", "content", "Landroidx/compose/animation/AnimatedVisibilityScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/OnLookaheadMeasured;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "AnimatedVisibility", "visibleState", "Landroidx/compose/animation/core/MutableTransitionState;", "label", "", "(Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "AnimatedVisibilityImpl", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/ColumnScope;", "(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/foundation/layout/ColumnScope;ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/RowScope;", "(Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/foundation/layout/RowScope;ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "targetEnterExit", "targetState", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/EnterExitState;", "animation_release", "shouldDisposeBlockUpdated", "shouldDisposeAfterExit"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimatedVisibilityKt {
    public static final <T> void AnimatedEnterExitImpl(androidx.compose.animation.core.Transition<T> r23, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r24, androidx.compose.ui.Modifier r25, androidx.compose.animation.EnterTransition r26, androidx.compose.animation.ExitTransition r27, kotlin.jvm.functions.Function2<? super androidx.compose.animation.EnterExitState, ? super androidx.compose.animation.EnterExitState, java.lang.Boolean> r28, androidx.compose.animation.OnLookaheadMeasured r29, kotlin.jvm.functions.Function3<? super androidx.compose.animation.AnimatedVisibilityScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r28
            r0 = r29
            r10 = r30
            r11 = r32
            r12 = r33
            r1 = -891967166(0xffffffffcad5a942, float:-7001249.0)
            r2 = r31
            androidx.compose.runtime.Composer r15 = r2.startRestartGroup(r1)
            java.lang.String r2 = "C(AnimatedEnterExitImpl)P(6,7,3,1,2,5,4):AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r2)
            r2 = r12 & 1
            if (r2 == 0) goto L25
            r2 = r11 | 6
            goto L35
        L25:
            r2 = r11 & 6
            if (r2 != 0) goto L34
            boolean r2 = r15.changed(r6)
            if (r2 == 0) goto L31
            r2 = 4
            goto L32
        L31:
            r2 = 2
        L32:
            r2 = r2 | r11
            goto L35
        L34:
            r2 = r11
        L35:
            r3 = r12 & 2
            if (r3 == 0) goto L3c
            r2 = r2 | 48
            goto L4c
        L3c:
            r3 = r11 & 48
            if (r3 != 0) goto L4c
            boolean r3 = r15.changedInstance(r7)
            if (r3 == 0) goto L49
            r3 = 32
            goto L4b
        L49:
            r3 = 16
        L4b:
            r2 = r2 | r3
        L4c:
            r3 = r12 & 4
            if (r3 == 0) goto L53
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L63
        L53:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L63
            boolean r3 = r15.changed(r8)
            if (r3 == 0) goto L60
            r3 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r3 = 128(0x80, float:1.8E-43)
        L62:
            r2 = r2 | r3
        L63:
            r3 = r12 & 8
            if (r3 == 0) goto L6c
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            r14 = r26
            goto L7e
        L6c:
            r3 = r11 & 3072(0xc00, float:4.305E-42)
            r14 = r26
            if (r3 != 0) goto L7e
            boolean r3 = r15.changed(r14)
            if (r3 == 0) goto L7b
            r3 = 2048(0x800, float:2.87E-42)
            goto L7d
        L7b:
            r3 = 1024(0x400, float:1.435E-42)
        L7d:
            r2 = r2 | r3
        L7e:
            r3 = r12 & 16
            if (r3 == 0) goto L87
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            r5 = r27
            goto L99
        L87:
            r3 = r11 & 24576(0x6000, float:3.4438E-41)
            r5 = r27
            if (r3 != 0) goto L99
            boolean r3 = r15.changed(r5)
            if (r3 == 0) goto L96
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r3 = 8192(0x2000, float:1.148E-41)
        L98:
            r2 = r2 | r3
        L99:
            r3 = r12 & 32
            r4 = 196608(0x30000, float:2.75506E-40)
            if (r3 == 0) goto La1
            r2 = r2 | r4
            goto Lb1
        La1:
            r3 = r11 & r4
            if (r3 != 0) goto Lb1
            boolean r3 = r15.changedInstance(r9)
            if (r3 == 0) goto Lae
            r3 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lae:
            r3 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r2 = r2 | r3
        Lb1:
            r3 = r12 & 64
            r21 = 2097152(0x200000, float:2.938736E-39)
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r3 == 0) goto Lbc
        Lb9:
            r2 = r2 | r16
            goto Ld5
        Lbc:
            r16 = r11 & r16
            if (r16 != 0) goto Ld5
            r16 = r11 & r21
            if (r16 != 0) goto Lc9
            boolean r16 = r15.changed(r0)
            goto Lcd
        Lc9:
            boolean r16 = r15.changedInstance(r0)
        Lcd:
            if (r16 == 0) goto Ld2
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lb9
        Ld2:
            r16 = 524288(0x80000, float:7.34684E-40)
            goto Lb9
        Ld5:
            r4 = r12 & 128(0x80, float:1.8E-43)
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            if (r4 == 0) goto Lde
            r2 = r2 | r16
            goto Lee
        Lde:
            r4 = r11 & r16
            if (r4 != 0) goto Lee
            boolean r4 = r15.changedInstance(r10)
            if (r4 == 0) goto Leb
            r4 = 8388608(0x800000, float:1.1754944E-38)
            goto Led
        Leb:
            r4 = 4194304(0x400000, float:5.877472E-39)
        Led:
            r2 = r2 | r4
        Lee:
            r4 = r2
            r2 = 4793491(0x492493, float:6.717112E-39)
            r2 = r2 & r4
            r13 = 4793490(0x492492, float:6.71711E-39)
            if (r2 != r13) goto L106
            boolean r2 = r15.getSkipping()
            if (r2 != 0) goto Lff
            goto L106
        Lff:
            r15.skipToGroupEnd()
            r11 = r0
            r0 = r15
            goto L407
        L106:
            if (r3 == 0) goto L109
            r0 = 0
        L109:
            r13 = r0
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r2 = -1
            if (r0 == 0) goto L116
            java.lang.String r0 = "androidx.compose.animation.AnimatedEnterExitImpl (AnimatedVisibility.kt:737)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r2, r0)
        L116:
            java.lang.Object r0 = r23.getTargetState()
            java.lang.Object r0 = r7.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L150
            java.lang.Object r0 = r23.getCurrentState()
            java.lang.Object r0 = r7.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L150
            boolean r0 = r23.isSeeking()
            if (r0 != 0) goto L150
            boolean r0 = r23.getHasInitialValueAnimations()
            if (r0 == 0) goto L143
            goto L150
        L143:
            r0 = 1790262234(0x6ab53bda, float:1.0954911E26)
            r15.startReplaceGroup(r0)
            r15.endReplaceGroup()
            r2 = r13
            r0 = r15
            goto L3fd
        L150:
            r0 = 1787977937(0x6a9260d1, float:8.848019E25)
            r15.startReplaceGroup(r0)
            java.lang.String r0 = "741@39659L116,745@39818L40,752@40073L399,747@39898L574"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r0)
            r3 = r4 & 14
            r0 = r3 | 48
            r1 = 1215497572(0x48730564, float:248853.56)
            java.lang.String r2 = "CC(createChildTransition)1813@74138L36,1814@74198L74,1815@74295L39,1816@74346L63:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            r1 = 272027253(0x1036ce75, float:3.605222E-29)
            java.lang.String r2 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            r1 = r0 & 14
            r2 = r1 ^ 6
            r22 = 1
            r11 = 4
            if (r2 <= r11) goto L17e
            boolean r2 = r15.changed(r6)
            if (r2 != 0) goto L182
        L17e:
            r0 = r0 & 6
            if (r0 != r11) goto L185
        L182:
            r0 = r22
            goto L186
        L185:
            r0 = 0
        L186:
            java.lang.Object r2 = r15.rememberedValue()
            if (r0 != 0) goto L194
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L19b
        L194:
            java.lang.Object r2 = r23.getCurrentState()
            r15.updateRememberedValue(r2)
        L19b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            boolean r0 = r23.isSeeking()
            if (r0 == 0) goto L1a8
            java.lang.Object r2 = r23.getCurrentState()
        L1a8:
            r0 = -466616829(0xffffffffe42ffe03, float:-1.2985935E22)
            r15.startReplaceGroup(r0)
            java.lang.String r11 = "C742@39737L28:AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r11)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L1c3
            java.lang.String r11 = "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:742)"
            r17 = r3
            r3 = -1
            r5 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r3, r11)
            goto L1c5
        L1c3:
            r17 = r3
        L1c5:
            r3 = r4 & 126(0x7e, float:1.77E-43)
            androidx.compose.animation.EnterExitState r2 = targetEnterExit(r6, r7, r2, r15, r3)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L1d4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1d4:
            r15.endReplaceGroup()
            java.lang.Object r5 = r23.getTargetState()
            r15.startReplaceGroup(r0)
            java.lang.String r11 = "C742@39737L28:AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r11)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L1f3
            java.lang.String r11 = "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:742)"
            r18 = r4
            r4 = -1
            r12 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r12, r4, r11)
            goto L1f5
        L1f3:
            r18 = r4
        L1f5:
            androidx.compose.animation.EnterExitState r3 = targetEnterExit(r6, r7, r5, r15, r3)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L202
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L202:
            r15.endReplaceGroup()
            r5 = r1 | 3072(0xc00, float:4.305E-42)
            java.lang.String r4 = "EnterExitTransition"
            r0 = r23
            r1 = r2
            r2 = r3
            r11 = r17
            r3 = r4
            r12 = r18
            r6 = 1048576(0x100000, float:1.469368E-39)
            r4 = r15
            androidx.compose.animation.core.Transition r0 = androidx.compose.animation.core.TransitionKt.createChildTransitionInternal(r0, r1, r2, r3, r4, r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            int r1 = r12 >> 15
            r1 = r1 & 14
            androidx.compose.runtime.State r1 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r9, r15, r1)
            java.lang.Object r2 = r0.getCurrentState()
            java.lang.Object r3 = r0.getTargetState()
            java.lang.Object r2 = r9.invoke(r2, r3)
            r3 = 1581710007(0x5e46fab7, float:3.5844934E18)
            java.lang.String r4 = "CC(remember):AnimatedVisibility.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r3, r4)
            boolean r3 = r15.changed(r0)
            boolean r5 = r15.changed(r1)
            r3 = r3 | r5
            java.lang.Object r5 = r15.rememberedValue()
            if (r3 != 0) goto L24f
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto L25b
        L24f:
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1 r3 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1
            r5 = 0
            r3.<init>(r0, r1, r5)
            r5 = r3
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r15.updateRememberedValue(r5)
        L25b:
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r1 = 0
            androidx.compose.runtime.State r2 = androidx.compose.runtime.SnapshotStateKt.produceState(r2, r5, r15, r1)
            boolean r1 = getExitFinished(r0)
            if (r1 == 0) goto L27f
            boolean r1 = AnimatedEnterExitImpl$lambda$4(r2)
            if (r1 != 0) goto L272
            goto L27f
        L272:
            r0 = 1790256282(0x6ab5249a, float:1.0949421E26)
            r15.startReplaceGroup(r0)
            r15.endReplaceGroup()
            r2 = r13
            r0 = r15
            goto L3fa
        L27f:
            r1 = 1788869559(0x6a9ffbb7, float:9.670395E25)
            r15.startReplaceGroup(r1)
            java.lang.String r1 = "768@40570L69,773@40810L47,794@41913L50,769@40652L1325"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            r1 = 1581725581(0x5e47378d, float:3.5887743E18)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r4)
            r1 = 4
            if (r11 != r1) goto L296
            r5 = r22
            goto L297
        L296:
            r5 = 0
        L297:
            java.lang.Object r1 = r15.rememberedValue()
            if (r5 != 0) goto L2a5
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L2ad
        L2a5:
            androidx.compose.animation.AnimatedVisibilityScopeImpl r1 = new androidx.compose.animation.AnimatedVisibilityScopeImpl
            r1.<init>(r0)
            r15.updateRememberedValue(r1)
        L2ad:
            androidx.compose.animation.AnimatedVisibilityScopeImpl r1 = (androidx.compose.animation.AnimatedVisibilityScopeImpl) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            int r2 = r12 >> 6
            r3 = r2 & 112(0x70, float:1.57E-43)
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            r2 = r2 & 896(0x380, float:1.256E-42)
            r19 = r3 | r2
            r20 = 4
            r16 = 0
            java.lang.String r17 = "Built-in"
            r2 = r13
            r13 = r0
            r14 = r26
            r0 = r15
            r15 = r27
            r18 = r0
            androidx.compose.ui.Modifier r3 = androidx.compose.animation.EnterExitTransitionKt.createModifier(r13, r14, r15, r16, r17, r18, r19, r20)
            if (r2 == 0) goto L31d
            r5 = 1789227361(0x6aa57161, float:1.0000409E26)
            r0.startReplaceGroup(r5)
            java.lang.String r5 = "775@40967L849"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r5)
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r11 = 1581739065(0x5e476c39, float:3.5924808E18)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r11, r4)
            r11 = 3670016(0x380000, float:5.142788E-39)
            r11 = r11 & r12
            if (r11 == r6) goto L2f8
            r6 = r12 & r21
            if (r6 == 0) goto L2f6
            boolean r6 = r0.changedInstance(r2)
            if (r6 == 0) goto L2f6
            goto L2f8
        L2f6:
            r22 = 0
        L2f8:
            java.lang.Object r6 = r0.rememberedValue()
            if (r22 != 0) goto L306
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r6 != r11) goto L310
        L306:
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1 r6 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1
            r6.<init>(r2)
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            r0.updateRememberedValue(r6)
        L310:
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.layout.LayoutModifierKt.layout(r5, r6)
            r0.endReplaceGroup()
            goto L32a
        L31d:
            r5 = 1581766416(0x5e47d710, float:3.599999E18)
            r0.startReplaceGroup(r5)
            r0.endReplaceGroup()
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
        L32a:
            androidx.compose.ui.Modifier r3 = r3.then(r5)
            androidx.compose.ui.Modifier r3 = r8.then(r3)
            r5 = 1581768538(0x5e47df5a, float:3.6005823E18)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r5, r4)
            java.lang.Object r4 = r0.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto L34c
            androidx.compose.animation.AnimatedEnterExitMeasurePolicy r4 = new androidx.compose.animation.AnimatedEnterExitMeasurePolicy
            r4.<init>(r1)
            r0.updateRememberedValue(r4)
        L34c:
            androidx.compose.animation.AnimatedEnterExitMeasurePolicy r4 = (androidx.compose.animation.AnimatedEnterExitMeasurePolicy) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.ui.layout.MeasurePolicy r4 = (androidx.compose.ui.layout.MeasurePolicy) r4
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r6 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r5, r6)
            r5 = 0
            int r5 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r0, r5)
            androidx.compose.runtime.CompositionLocalMap r6 = r0.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r0, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r11.getConstructor()
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r14 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r13, r14)
            androidx.compose.runtime.Applier r13 = r0.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L381
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L381:
            r0.startReusableNode()
            boolean r13 = r0.getInserting()
            if (r13 == 0) goto L38e
            r0.createNode(r11)
            goto L391
        L38e:
            r0.useNode()
        L391:
            androidx.compose.runtime.Composer r11 = androidx.compose.runtime.Updater.m3333constructorimpl(r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r4, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r6, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetCompositeKeyHash()
            boolean r6 = r11.getInserting()
            if (r6 != 0) goto L3c1
            java.lang.Object r6 = r11.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r5)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r13)
            if (r6 != 0) goto L3cf
        L3c1:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r11.updateRememberedValue(r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r11.apply(r5, r4)
        L3cf:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r3, r4)
            r3 = 254461613(0xf2ac6ad, float:8.419911E-30)
            java.lang.String r4 = "C770@40694L9:AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r4)
            int r3 = r12 >> 18
            r3 = r3 & 112(0x70, float:1.57E-43)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r10.invoke(r1, r0, r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r0.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r0.endReplaceGroup()
        L3fa:
            r0.endReplaceGroup()
        L3fd:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L406
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L406:
            r11 = r2
        L407:
            androidx.compose.runtime.ScopeUpdateScope r12 = r0.endRestartGroup()
            if (r12 == 0) goto L42b
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$4 r13 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$4
            r0 = r13
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r11
            r8 = r30
            r9 = r32
            r10 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L42b:
            return
    }

    private static final kotlin.jvm.functions.Function2<androidx.compose.animation.EnterExitState, androidx.compose.animation.EnterExitState, java.lang.Boolean> AnimatedEnterExitImpl$lambda$2(androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function2<? super androidx.compose.animation.EnterExitState, ? super androidx.compose.animation.EnterExitState, java.lang.Boolean>> r0) {
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            return r0
    }

    private static final boolean AnimatedEnterExitImpl$lambda$4(androidx.compose.runtime.State<java.lang.Boolean> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public static final void AnimatedVisibility(androidx.compose.animation.core.MutableTransitionState<java.lang.Boolean> r22, androidx.compose.ui.Modifier r23, androidx.compose.animation.EnterTransition r24, androidx.compose.animation.ExitTransition r25, java.lang.String r26, kotlin.jvm.functions.Function3<? super androidx.compose.animation.AnimatedVisibilityScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
            r1 = r22
            r7 = r29
            r0 = -222898426(0xfffffffff2b6d706, float:-7.243036E30)
            r2 = r28
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(AnimatedVisibility)P(5,4,1,2,3)385@20955L39,386@20999L84:AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r30 & 1
            if (r3 == 0) goto L19
            r3 = r7 | 6
            goto L32
        L19:
            r3 = r7 & 6
            if (r3 != 0) goto L31
            r3 = r7 & 8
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
            r3 = r3 | r7
            goto L32
        L31:
            r3 = r7
        L32:
            r4 = r30 & 2
            if (r4 == 0) goto L39
            r3 = r3 | 48
            goto L4c
        L39:
            r5 = r7 & 48
            if (r5 != 0) goto L4c
            r5 = r23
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
            r5 = r23
        L4e:
            r6 = r30 & 4
            if (r6 == 0) goto L55
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L68
        L55:
            r8 = r7 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L68
            r8 = r24
            boolean r9 = r2.changed(r8)
            if (r9 == 0) goto L64
            r9 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r9 = 128(0x80, float:1.8E-43)
        L66:
            r3 = r3 | r9
            goto L6a
        L68:
            r8 = r24
        L6a:
            r9 = r30 & 8
            if (r9 == 0) goto L71
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L84
        L71:
            r10 = r7 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L84
            r10 = r25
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
            r10 = r25
        L86:
            r11 = r30 & 16
            if (r11 == 0) goto L8d
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto La0
        L8d:
            r12 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto La0
            r12 = r26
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
            r12 = r26
        La2:
            r13 = r30 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto Lac
            r3 = r3 | r14
            r15 = r27
            goto Lbe
        Lac:
            r13 = r7 & r14
            r15 = r27
            if (r13 != 0) goto Lbe
            boolean r13 = r2.changedInstance(r15)
            if (r13 == 0) goto Lbb
            r13 = 131072(0x20000, float:1.83671E-40)
            goto Lbd
        Lbb:
            r13 = 65536(0x10000, float:9.1835E-41)
        Lbd:
            r3 = r3 | r13
        Lbe:
            r13 = 74899(0x12493, float:1.04956E-40)
            r13 = r13 & r3
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r13 != r14) goto Ld6
            boolean r13 = r2.getSkipping()
            if (r13 != 0) goto Lce
            goto Ld6
        Lce:
            r2.skipToGroupEnd()
            r4 = r5
            r3 = r8
            r5 = r12
            goto L16c
        Ld6:
            if (r4 == 0) goto Ldd
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto Lde
        Ldd:
            r4 = r5
        Lde:
            r5 = 0
            r13 = 3
            r14 = 0
            if (r6 == 0) goto Lfc
            androidx.compose.animation.EnterTransition r6 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r14, r5, r13, r14)
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.EnterTransition r8 = androidx.compose.animation.EnterExitTransitionKt.expandIn$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.EnterTransition r6 = r6.plus(r8)
            goto Lfd
        Lfc:
            r6 = r8
        Lfd:
            if (r9 == 0) goto L118
            androidx.compose.animation.ExitTransition r5 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r14, r5, r13, r14)
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.ExitTransition r8 = androidx.compose.animation.EnterExitTransitionKt.shrinkOut$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.ExitTransition r5 = r5.plus(r8)
            goto L119
        L118:
            r5 = r10
        L119:
            if (r11 == 0) goto L11f
            java.lang.String r8 = "AnimatedVisibility"
            r14 = r8
            goto L120
        L11f:
            r14 = r12
        L120:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L12c
            r8 = -1
            java.lang.String r9 = "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r8, r9)
        L12c:
            r0 = r1
            androidx.compose.animation.core.TransitionState r0 = (androidx.compose.animation.core.TransitionState) r0
            int r8 = androidx.compose.animation.core.MutableTransitionState.$stable
            r9 = r3 & 14
            r8 = r8 | r9
            int r9 = r3 >> 9
            r9 = r9 & 112(0x70, float:1.57E-43)
            r8 = r8 | r9
            r9 = 0
            androidx.compose.animation.core.Transition r8 = androidx.compose.animation.core.TransitionKt.rememberTransition(r0, r14, r2, r8, r9)
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7 r0 = androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7.INSTANCE
            r9 = r0
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            int r0 = r3 << 3
            r10 = r0 & 896(0x380, float:1.256E-42)
            r10 = r10 | 48
            r11 = r0 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r11
            r0 = r0 | r10
            r10 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r10
            r0 = r0 | r3
            r10 = r4
            r11 = r6
            r12 = r5
            r13 = r27
            r3 = r14
            r14 = r2
            r15 = r0
            AnimatedVisibilityImpl(r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L169
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L169:
            r10 = r5
            r5 = r3
            r3 = r6
        L16c:
            androidx.compose.runtime.ScopeUpdateScope r9 = r2.endRestartGroup()
            if (r9 == 0) goto L187
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8 r11 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
            r0 = r11
            r1 = r22
            r2 = r4
            r4 = r10
            r6 = r27
            r7 = r29
            r8 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r9.updateScope(r11)
        L187:
            return
    }

    public static final <T> void AnimatedVisibility(androidx.compose.animation.core.Transition<T> r23, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r24, androidx.compose.ui.Modifier r25, androidx.compose.animation.EnterTransition r26, androidx.compose.animation.ExitTransition r27, kotlin.jvm.functions.Function3<? super androidx.compose.animation.AnimatedVisibilityScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            r7 = r30
            r0 = 1031950689(0x3d825161, float:0.06363178)
            r1 = r29
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(AnimatedVisibility)P(4,3,1,2)609@34120L79:AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r31 & r2
            if (r2 == 0) goto L1c
            r2 = r7 | 6
            r3 = r2
            r2 = r23
            goto L30
        L1c:
            r2 = r7 & 6
            if (r2 != 0) goto L2d
            r2 = r23
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r7
            goto L30
        L2d:
            r2 = r23
            r3 = r7
        L30:
            r4 = r31 & 1
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r4 = r7 & 48
            if (r4 != 0) goto L4a
            r4 = r24
            boolean r5 = r1.changedInstance(r4)
            if (r5 == 0) goto L46
            r5 = 32
            goto L48
        L46:
            r5 = 16
        L48:
            r3 = r3 | r5
            goto L4c
        L4a:
            r4 = r24
        L4c:
            r5 = r31 & 2
            if (r5 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r6 = r7 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L66
            r6 = r25
            boolean r8 = r1.changed(r6)
            if (r8 == 0) goto L62
            r8 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r8 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r8
            goto L68
        L66:
            r6 = r25
        L68:
            r8 = r31 & 4
            if (r8 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r9 = r7 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L82
            r9 = r26
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L7e
            r10 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r10 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r10
            goto L84
        L82:
            r9 = r26
        L84:
            r10 = r31 & 8
            if (r10 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r11 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9e
            r11 = r27
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L9a
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r12 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r12
            goto La0
        L9e:
            r11 = r27
        La0:
            r12 = r31 & 16
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto Laa
            r3 = r3 | r13
            r15 = r28
            goto Lbc
        Laa:
            r12 = r7 & r13
            r15 = r28
            if (r12 != 0) goto Lbc
            boolean r12 = r1.changedInstance(r15)
            if (r12 == 0) goto Lb9
            r12 = 131072(0x20000, float:1.83671E-40)
            goto Lbb
        Lb9:
            r12 = 65536(0x10000, float:9.1835E-41)
        Lbb:
            r3 = r3 | r12
        Lbc:
            r12 = 74899(0x12493, float:1.04956E-40)
            r12 = r12 & r3
            r13 = 74898(0x12492, float:1.04954E-40)
            if (r12 != r13) goto Ld3
            boolean r12 = r1.getSkipping()
            if (r12 != 0) goto Lcc
            goto Ld3
        Lcc:
            r1.skipToGroupEnd()
            r3 = r6
            r5 = r11
            goto L145
        Ld3:
            if (r5 == 0) goto Lda
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            goto Ldb
        Lda:
            r5 = r6
        Ldb:
            r6 = 3
            r12 = 0
            r13 = 0
            if (r8 == 0) goto Lfb
            androidx.compose.animation.EnterTransition r8 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r13, r12, r6, r13)
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.EnterTransition r9 = androidx.compose.animation.EnterExitTransitionKt.expandIn$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.EnterTransition r8 = r8.plus(r9)
            r16 = r8
            goto Lfd
        Lfb:
            r16 = r9
        Lfd:
            if (r10 == 0) goto L118
            r21 = 15
            r22 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            androidx.compose.animation.ExitTransition r8 = androidx.compose.animation.EnterExitTransitionKt.shrinkOut$default(r17, r18, r19, r20, r21, r22)
            androidx.compose.animation.ExitTransition r6 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r13, r12, r6, r13)
            androidx.compose.animation.ExitTransition r6 = r8.plus(r6)
            goto L119
        L118:
            r6 = r11
        L119:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L125
            r8 = -1
            java.lang.String r9 = "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r8, r9)
        L125:
            r0 = 524286(0x7fffe, float:7.34681E-40)
            r0 = r0 & r3
            r8 = r23
            r9 = r24
            r10 = r5
            r11 = r16
            r12 = r6
            r13 = r28
            r14 = r1
            r15 = r0
            AnimatedVisibilityImpl(r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L141
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L141:
            r3 = r5
            r5 = r6
            r9 = r16
        L145:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L161
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13 r11 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
            r0 = r11
            r1 = r23
            r2 = r24
            r4 = r9
            r6 = r28
            r7 = r30
            r8 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L161:
            return
    }

    public static final void AnimatedVisibility(androidx.compose.foundation.layout.ColumnScope r22, androidx.compose.animation.core.MutableTransitionState<java.lang.Boolean> r23, androidx.compose.ui.Modifier r24, androidx.compose.animation.EnterTransition r25, androidx.compose.animation.ExitTransition r26, java.lang.String r27, kotlin.jvm.functions.Function3<? super androidx.compose.animation.AnimatedVisibilityScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            r2 = r23
            r8 = r30
            r0 = -850656618(0xffffffffcd4c0296, float:-2.139201E8)
            r1 = r29
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(AnimatedVisibility)P(5,4,1,2,3)536@29773L39,537@29817L84:AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r31 & 1
            if (r3 == 0) goto L19
            r3 = r8 | 48
            goto L34
        L19:
            r3 = r8 & 48
            if (r3 != 0) goto L33
            r3 = r8 & 64
            if (r3 != 0) goto L26
            boolean r3 = r1.changed(r2)
            goto L2a
        L26:
            boolean r3 = r1.changedInstance(r2)
        L2a:
            if (r3 == 0) goto L2f
            r3 = 32
            goto L31
        L2f:
            r3 = 16
        L31:
            r3 = r3 | r8
            goto L34
        L33:
            r3 = r8
        L34:
            r4 = r31 & 2
            if (r4 == 0) goto L3b
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L4e
        L3b:
            r5 = r8 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L4e
            r5 = r24
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L4a
            r6 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r6 = 128(0x80, float:1.8E-43)
        L4c:
            r3 = r3 | r6
            goto L50
        L4e:
            r5 = r24
        L50:
            r6 = r31 & 4
            if (r6 == 0) goto L57
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L6a
        L57:
            r7 = r8 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L6a
            r7 = r25
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L66
            r9 = 2048(0x800, float:2.87E-42)
            goto L68
        L66:
            r9 = 1024(0x400, float:1.435E-42)
        L68:
            r3 = r3 | r9
            goto L6c
        L6a:
            r7 = r25
        L6c:
            r9 = r31 & 8
            if (r9 == 0) goto L73
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L86
        L73:
            r10 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L86
            r10 = r26
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L82
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L84
        L82:
            r11 = 8192(0x2000, float:1.148E-41)
        L84:
            r3 = r3 | r11
            goto L88
        L86:
            r10 = r26
        L88:
            r11 = r31 & 16
            r12 = 196608(0x30000, float:2.75506E-40)
            if (r11 == 0) goto L90
            r3 = r3 | r12
            goto La2
        L90:
            r12 = r12 & r8
            if (r12 != 0) goto La2
            r12 = r27
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L9e
            r13 = 131072(0x20000, float:1.83671E-40)
            goto La0
        L9e:
            r13 = 65536(0x10000, float:9.1835E-41)
        La0:
            r3 = r3 | r13
            goto La4
        La2:
            r12 = r27
        La4:
            r13 = r31 & 32
            r14 = 1572864(0x180000, float:2.204052E-39)
            if (r13 == 0) goto Lae
            r3 = r3 | r14
            r15 = r28
            goto Lc0
        Lae:
            r13 = r8 & r14
            r15 = r28
            if (r13 != 0) goto Lc0
            boolean r13 = r1.changedInstance(r15)
            if (r13 == 0) goto Lbd
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto Lbf
        Lbd:
            r13 = 524288(0x80000, float:7.34684E-40)
        Lbf:
            r3 = r3 | r13
        Lc0:
            r13 = 599185(0x92491, float:8.39637E-40)
            r13 = r13 & r3
            r14 = 599184(0x92490, float:8.39636E-40)
            if (r13 != r14) goto Ld9
            boolean r13 = r1.getSkipping()
            if (r13 != 0) goto Ld0
            goto Ld9
        Ld0:
            r1.skipToGroupEnd()
            r3 = r5
            r4 = r7
            r5 = r10
            r6 = r12
            goto L16d
        Ld9:
            if (r4 == 0) goto Le0
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto Le1
        Le0:
            r4 = r5
        Le1:
            r5 = 0
            r13 = 3
            r14 = 0
            if (r6 == 0) goto Lff
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.EnterTransition r6 = androidx.compose.animation.EnterExitTransitionKt.expandVertically$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.EnterTransition r7 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r14, r5, r13, r14)
            androidx.compose.animation.EnterTransition r6 = r6.plus(r7)
            goto L100
        Lff:
            r6 = r7
        L100:
            if (r9 == 0) goto L11b
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.ExitTransition r7 = androidx.compose.animation.EnterExitTransitionKt.shrinkVertically$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.ExitTransition r5 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r14, r5, r13, r14)
            androidx.compose.animation.ExitTransition r5 = r7.plus(r5)
            goto L11c
        L11b:
            r5 = r10
        L11c:
            if (r11 == 0) goto L121
            java.lang.String r7 = "AnimatedVisibility"
            goto L122
        L121:
            r7 = r12
        L122:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L12e
            r9 = -1
            java.lang.String r10 = "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r9, r10)
        L12e:
            r0 = r2
            androidx.compose.animation.core.TransitionState r0 = (androidx.compose.animation.core.TransitionState) r0
            int r9 = androidx.compose.animation.core.MutableTransitionState.$stable
            int r10 = r3 >> 3
            r11 = r10 & 14
            r9 = r9 | r11
            int r11 = r3 >> 12
            r11 = r11 & 112(0x70, float:1.57E-43)
            r9 = r9 | r11
            r11 = 0
            androidx.compose.animation.core.Transition r9 = androidx.compose.animation.core.TransitionKt.rememberTransition(r0, r7, r1, r9, r11)
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11 r0 = androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r11 = r3 & 896(0x380, float:1.256E-42)
            r11 = r11 | 48
            r12 = r3 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r12
            r3 = r3 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r11
            r16 = r3 | r10
            r10 = r0
            r11 = r4
            r12 = r6
            r13 = r5
            r14 = r28
            r15 = r1
            AnimatedVisibilityImpl(r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L16a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L16a:
            r3 = r4
            r4 = r6
            r6 = r7
        L16d:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L188
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12 r11 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
            r0 = r11
            r1 = r22
            r2 = r23
            r7 = r28
            r8 = r30
            r9 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L188:
            return
    }

    public static final void AnimatedVisibility(androidx.compose.foundation.layout.ColumnScope r22, boolean r23, androidx.compose.ui.Modifier r24, androidx.compose.animation.EnterTransition r25, androidx.compose.animation.ExitTransition r26, java.lang.String r27, kotlin.jvm.functions.Function3<? super androidx.compose.animation.AnimatedVisibilityScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            r8 = r30
            r0 = 1766503102(0x694ab2be, float:1.5315444E25)
            r1 = r29
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(AnimatedVisibility)P(5,4,1,2,3)280@15555L32,281@15592L84:AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r31 & 1
            if (r2 == 0) goto L1a
            r2 = r8 | 48
            r3 = r2
            r2 = r23
            goto L30
        L1a:
            r2 = r8 & 48
            if (r2 != 0) goto L2d
            r2 = r23
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L29
            r3 = 32
            goto L2b
        L29:
            r3 = 16
        L2b:
            r3 = r3 | r8
            goto L30
        L2d:
            r2 = r23
            r3 = r8
        L30:
            r4 = r31 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L4a
        L37:
            r5 = r8 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L4a
            r5 = r24
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r6 = 128(0x80, float:1.8E-43)
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r24
        L4c:
            r6 = r31 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L66
        L53:
            r7 = r8 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L66
            r7 = r25
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L62
            r9 = 2048(0x800, float:2.87E-42)
            goto L64
        L62:
            r9 = 1024(0x400, float:1.435E-42)
        L64:
            r3 = r3 | r9
            goto L68
        L66:
            r7 = r25
        L68:
            r9 = r31 & 8
            if (r9 == 0) goto L6f
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L82
        L6f:
            r10 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L82
            r10 = r26
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L7e
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L80
        L7e:
            r11 = 8192(0x2000, float:1.148E-41)
        L80:
            r3 = r3 | r11
            goto L84
        L82:
            r10 = r26
        L84:
            r11 = r31 & 16
            r12 = 196608(0x30000, float:2.75506E-40)
            if (r11 == 0) goto L8c
            r3 = r3 | r12
            goto L9e
        L8c:
            r12 = r12 & r8
            if (r12 != 0) goto L9e
            r12 = r27
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L9a
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L9c
        L9a:
            r13 = 65536(0x10000, float:9.1835E-41)
        L9c:
            r3 = r3 | r13
            goto La0
        L9e:
            r12 = r27
        La0:
            r13 = r31 & 32
            r14 = 1572864(0x180000, float:2.204052E-39)
            if (r13 == 0) goto Laa
            r3 = r3 | r14
            r15 = r28
            goto Lbc
        Laa:
            r13 = r8 & r14
            r15 = r28
            if (r13 != 0) goto Lbc
            boolean r13 = r1.changedInstance(r15)
            if (r13 == 0) goto Lb9
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto Lbb
        Lb9:
            r13 = 524288(0x80000, float:7.34684E-40)
        Lbb:
            r3 = r3 | r13
        Lbc:
            r13 = 599185(0x92491, float:8.39637E-40)
            r13 = r13 & r3
            r14 = 599184(0x92490, float:8.39636E-40)
            if (r13 != r14) goto Ld5
            boolean r13 = r1.getSkipping()
            if (r13 != 0) goto Lcc
            goto Ld5
        Lcc:
            r1.skipToGroupEnd()
            r3 = r5
            r4 = r7
            r5 = r10
            r6 = r12
            goto L167
        Ld5:
            if (r4 == 0) goto Ldc
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto Ldd
        Ldc:
            r4 = r5
        Ldd:
            r5 = 0
            r13 = 3
            r14 = 0
            if (r6 == 0) goto Lfb
            androidx.compose.animation.EnterTransition r6 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r14, r5, r13, r14)
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.EnterTransition r7 = androidx.compose.animation.EnterExitTransitionKt.expandVertically$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.EnterTransition r6 = r6.plus(r7)
            goto Lfc
        Lfb:
            r6 = r7
        Lfc:
            if (r9 == 0) goto L117
            androidx.compose.animation.ExitTransition r5 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r14, r5, r13, r14)
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.ExitTransition r7 = androidx.compose.animation.EnterExitTransitionKt.shrinkVertically$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.ExitTransition r5 = r5.plus(r7)
            goto L118
        L117:
            r5 = r10
        L118:
            if (r11 == 0) goto L11d
            java.lang.String r7 = "AnimatedVisibility"
            goto L11e
        L11d:
            r7 = r12
        L11e:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L12a
            r9 = -1
            java.lang.String r10 = "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r9, r10)
        L12a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r23)
            int r9 = r3 >> 3
            r10 = r9 & 14
            int r11 = r3 >> 12
            r11 = r11 & 112(0x70, float:1.57E-43)
            r10 = r10 | r11
            r11 = 0
            androidx.compose.animation.core.Transition r0 = androidx.compose.animation.core.TransitionKt.updateTransition(r0, r7, r1, r10, r11)
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5 r10 = androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5.INSTANCE
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r11 = r3 & 896(0x380, float:1.256E-42)
            r11 = r11 | 48
            r12 = r3 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r12
            r3 = r3 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r9 = r9 & r11
            r16 = r3 | r9
            r9 = r0
            r11 = r4
            r12 = r6
            r13 = r5
            r14 = r28
            r15 = r1
            AnimatedVisibilityImpl(r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L164
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L164:
            r3 = r4
            r4 = r6
            r6 = r7
        L167:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L182
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6 r11 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
            r0 = r11
            r1 = r22
            r2 = r23
            r7 = r28
            r8 = r30
            r9 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L182:
            return
    }

    public static final void AnimatedVisibility(androidx.compose.foundation.layout.RowScope r22, androidx.compose.animation.core.MutableTransitionState<java.lang.Boolean> r23, androidx.compose.ui.Modifier r24, androidx.compose.animation.EnterTransition r25, androidx.compose.animation.ExitTransition r26, java.lang.String r27, kotlin.jvm.functions.Function3<? super androidx.compose.animation.AnimatedVisibilityScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            r2 = r23
            r8 = r30
            r0 = 836509870(0x31dc20ae, float:6.406558E-9)
            r1 = r29
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(AnimatedVisibility)P(5,4,1,2,3)460@25318L39,461@25362L84:AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r31 & 1
            if (r3 == 0) goto L19
            r3 = r8 | 48
            goto L34
        L19:
            r3 = r8 & 48
            if (r3 != 0) goto L33
            r3 = r8 & 64
            if (r3 != 0) goto L26
            boolean r3 = r1.changed(r2)
            goto L2a
        L26:
            boolean r3 = r1.changedInstance(r2)
        L2a:
            if (r3 == 0) goto L2f
            r3 = 32
            goto L31
        L2f:
            r3 = 16
        L31:
            r3 = r3 | r8
            goto L34
        L33:
            r3 = r8
        L34:
            r4 = r31 & 2
            if (r4 == 0) goto L3b
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L4e
        L3b:
            r5 = r8 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L4e
            r5 = r24
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L4a
            r6 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r6 = 128(0x80, float:1.8E-43)
        L4c:
            r3 = r3 | r6
            goto L50
        L4e:
            r5 = r24
        L50:
            r6 = r31 & 4
            if (r6 == 0) goto L57
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L6a
        L57:
            r7 = r8 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L6a
            r7 = r25
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L66
            r9 = 2048(0x800, float:2.87E-42)
            goto L68
        L66:
            r9 = 1024(0x400, float:1.435E-42)
        L68:
            r3 = r3 | r9
            goto L6c
        L6a:
            r7 = r25
        L6c:
            r9 = r31 & 8
            if (r9 == 0) goto L73
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L86
        L73:
            r10 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L86
            r10 = r26
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L82
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L84
        L82:
            r11 = 8192(0x2000, float:1.148E-41)
        L84:
            r3 = r3 | r11
            goto L88
        L86:
            r10 = r26
        L88:
            r11 = r31 & 16
            r12 = 196608(0x30000, float:2.75506E-40)
            if (r11 == 0) goto L90
            r3 = r3 | r12
            goto La2
        L90:
            r12 = r12 & r8
            if (r12 != 0) goto La2
            r12 = r27
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L9e
            r13 = 131072(0x20000, float:1.83671E-40)
            goto La0
        L9e:
            r13 = 65536(0x10000, float:9.1835E-41)
        La0:
            r3 = r3 | r13
            goto La4
        La2:
            r12 = r27
        La4:
            r13 = r31 & 32
            r14 = 1572864(0x180000, float:2.204052E-39)
            if (r13 == 0) goto Lae
            r3 = r3 | r14
            r15 = r28
            goto Lc0
        Lae:
            r13 = r8 & r14
            r15 = r28
            if (r13 != 0) goto Lc0
            boolean r13 = r1.changedInstance(r15)
            if (r13 == 0) goto Lbd
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto Lbf
        Lbd:
            r13 = 524288(0x80000, float:7.34684E-40)
        Lbf:
            r3 = r3 | r13
        Lc0:
            r13 = 599185(0x92491, float:8.39637E-40)
            r13 = r13 & r3
            r14 = 599184(0x92490, float:8.39636E-40)
            if (r13 != r14) goto Ld9
            boolean r13 = r1.getSkipping()
            if (r13 != 0) goto Ld0
            goto Ld9
        Ld0:
            r1.skipToGroupEnd()
            r3 = r5
            r4 = r7
            r5 = r10
            r6 = r12
            goto L16d
        Ld9:
            if (r4 == 0) goto Le0
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto Le1
        Le0:
            r4 = r5
        Le1:
            r5 = 0
            r13 = 3
            r14 = 0
            if (r6 == 0) goto Lff
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.EnterTransition r6 = androidx.compose.animation.EnterExitTransitionKt.expandHorizontally$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.EnterTransition r7 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r14, r5, r13, r14)
            androidx.compose.animation.EnterTransition r6 = r6.plus(r7)
            goto L100
        Lff:
            r6 = r7
        L100:
            if (r9 == 0) goto L11b
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.ExitTransition r7 = androidx.compose.animation.EnterExitTransitionKt.shrinkHorizontally$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.ExitTransition r5 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r14, r5, r13, r14)
            androidx.compose.animation.ExitTransition r5 = r7.plus(r5)
            goto L11c
        L11b:
            r5 = r10
        L11c:
            if (r11 == 0) goto L121
            java.lang.String r7 = "AnimatedVisibility"
            goto L122
        L121:
            r7 = r12
        L122:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L12e
            r9 = -1
            java.lang.String r10 = "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r9, r10)
        L12e:
            r0 = r2
            androidx.compose.animation.core.TransitionState r0 = (androidx.compose.animation.core.TransitionState) r0
            int r9 = androidx.compose.animation.core.MutableTransitionState.$stable
            int r10 = r3 >> 3
            r11 = r10 & 14
            r9 = r9 | r11
            int r11 = r3 >> 12
            r11 = r11 & 112(0x70, float:1.57E-43)
            r9 = r9 | r11
            r11 = 0
            androidx.compose.animation.core.Transition r9 = androidx.compose.animation.core.TransitionKt.rememberTransition(r0, r7, r1, r9, r11)
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9 r0 = androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r11 = r3 & 896(0x380, float:1.256E-42)
            r11 = r11 | 48
            r12 = r3 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r12
            r3 = r3 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r11
            r16 = r3 | r10
            r10 = r0
            r11 = r4
            r12 = r6
            r13 = r5
            r14 = r28
            r15 = r1
            AnimatedVisibilityImpl(r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L16a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L16a:
            r3 = r4
            r4 = r6
            r6 = r7
        L16d:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L188
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10 r11 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
            r0 = r11
            r1 = r22
            r2 = r23
            r7 = r28
            r8 = r30
            r9 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L188:
            return
    }

    public static final void AnimatedVisibility(androidx.compose.foundation.layout.RowScope r22, boolean r23, androidx.compose.ui.Modifier r24, androidx.compose.animation.EnterTransition r25, androidx.compose.animation.ExitTransition r26, java.lang.String r27, kotlin.jvm.functions.Function3<? super androidx.compose.animation.AnimatedVisibilityScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            r8 = r30
            r0 = -1741346906(0xffffffff983527a6, float:-2.341372E-24)
            r1 = r29
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(AnimatedVisibility)P(5,4,1,2,3)207@11272L32,208@11309L84:AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r31 & 1
            if (r2 == 0) goto L1a
            r2 = r8 | 48
            r3 = r2
            r2 = r23
            goto L30
        L1a:
            r2 = r8 & 48
            if (r2 != 0) goto L2d
            r2 = r23
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L29
            r3 = 32
            goto L2b
        L29:
            r3 = 16
        L2b:
            r3 = r3 | r8
            goto L30
        L2d:
            r2 = r23
            r3 = r8
        L30:
            r4 = r31 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L4a
        L37:
            r5 = r8 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L4a
            r5 = r24
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r6 = 128(0x80, float:1.8E-43)
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r24
        L4c:
            r6 = r31 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L66
        L53:
            r7 = r8 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L66
            r7 = r25
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L62
            r9 = 2048(0x800, float:2.87E-42)
            goto L64
        L62:
            r9 = 1024(0x400, float:1.435E-42)
        L64:
            r3 = r3 | r9
            goto L68
        L66:
            r7 = r25
        L68:
            r9 = r31 & 8
            if (r9 == 0) goto L6f
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L82
        L6f:
            r10 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L82
            r10 = r26
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L7e
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L80
        L7e:
            r11 = 8192(0x2000, float:1.148E-41)
        L80:
            r3 = r3 | r11
            goto L84
        L82:
            r10 = r26
        L84:
            r11 = r31 & 16
            r12 = 196608(0x30000, float:2.75506E-40)
            if (r11 == 0) goto L8c
            r3 = r3 | r12
            goto L9e
        L8c:
            r12 = r12 & r8
            if (r12 != 0) goto L9e
            r12 = r27
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L9a
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L9c
        L9a:
            r13 = 65536(0x10000, float:9.1835E-41)
        L9c:
            r3 = r3 | r13
            goto La0
        L9e:
            r12 = r27
        La0:
            r13 = r31 & 32
            r14 = 1572864(0x180000, float:2.204052E-39)
            if (r13 == 0) goto Laa
            r3 = r3 | r14
            r15 = r28
            goto Lbc
        Laa:
            r13 = r8 & r14
            r15 = r28
            if (r13 != 0) goto Lbc
            boolean r13 = r1.changedInstance(r15)
            if (r13 == 0) goto Lb9
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto Lbb
        Lb9:
            r13 = 524288(0x80000, float:7.34684E-40)
        Lbb:
            r3 = r3 | r13
        Lbc:
            r13 = 599185(0x92491, float:8.39637E-40)
            r13 = r13 & r3
            r14 = 599184(0x92490, float:8.39636E-40)
            if (r13 != r14) goto Ld5
            boolean r13 = r1.getSkipping()
            if (r13 != 0) goto Lcc
            goto Ld5
        Lcc:
            r1.skipToGroupEnd()
            r3 = r5
            r4 = r7
            r5 = r10
            r6 = r12
            goto L167
        Ld5:
            if (r4 == 0) goto Ldc
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto Ldd
        Ldc:
            r4 = r5
        Ldd:
            r5 = 0
            r13 = 3
            r14 = 0
            if (r6 == 0) goto Lfb
            androidx.compose.animation.EnterTransition r6 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r14, r5, r13, r14)
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.EnterTransition r7 = androidx.compose.animation.EnterExitTransitionKt.expandHorizontally$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.EnterTransition r6 = r6.plus(r7)
            goto Lfc
        Lfb:
            r6 = r7
        Lfc:
            if (r9 == 0) goto L117
            androidx.compose.animation.ExitTransition r5 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r14, r5, r13, r14)
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.ExitTransition r7 = androidx.compose.animation.EnterExitTransitionKt.shrinkHorizontally$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.ExitTransition r5 = r5.plus(r7)
            goto L118
        L117:
            r5 = r10
        L118:
            if (r11 == 0) goto L11d
            java.lang.String r7 = "AnimatedVisibility"
            goto L11e
        L11d:
            r7 = r12
        L11e:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L12a
            r9 = -1
            java.lang.String r10 = "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r9, r10)
        L12a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r23)
            int r9 = r3 >> 3
            r10 = r9 & 14
            int r11 = r3 >> 12
            r11 = r11 & 112(0x70, float:1.57E-43)
            r10 = r10 | r11
            r11 = 0
            androidx.compose.animation.core.Transition r0 = androidx.compose.animation.core.TransitionKt.updateTransition(r0, r7, r1, r10, r11)
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3 r10 = androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3.INSTANCE
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r11 = r3 & 896(0x380, float:1.256E-42)
            r11 = r11 | 48
            r12 = r3 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r12
            r3 = r3 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r9 = r9 & r11
            r16 = r3 | r9
            r9 = r0
            r11 = r4
            r12 = r6
            r13 = r5
            r14 = r28
            r15 = r1
            AnimatedVisibilityImpl(r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L164
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L164:
            r3 = r4
            r4 = r6
            r6 = r7
        L167:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L182
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4 r11 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
            r0 = r11
            r1 = r22
            r2 = r23
            r7 = r28
            r8 = r30
            r9 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L182:
            return
    }

    public static final void AnimatedVisibility(boolean r22, androidx.compose.ui.Modifier r23, androidx.compose.animation.EnterTransition r24, androidx.compose.animation.ExitTransition r25, java.lang.String r26, kotlin.jvm.functions.Function3<? super androidx.compose.animation.AnimatedVisibilityScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
            r7 = r29
            r0 = 2088733774(0x7c7f8c4e, float:5.3075257E36)
            r1 = r28
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(AnimatedVisibility)P(5,4,1,2,3)132@6967L32,133@7004L84:AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r30 & 1
            if (r2 == 0) goto L1a
            r2 = r7 | 6
            r3 = r2
            r2 = r22
            goto L2e
        L1a:
            r2 = r7 & 6
            if (r2 != 0) goto L2b
            r2 = r22
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r7
            goto L2e
        L2b:
            r2 = r22
            r3 = r7
        L2e:
            r4 = r30 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r5 = r7 & 48
            if (r5 != 0) goto L48
            r5 = r23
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
            r5 = r23
        L4a:
            r6 = r30 & 4
            if (r6 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r8 = r7 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L64
            r8 = r24
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L60
            r9 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r9 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r9
            goto L66
        L64:
            r8 = r24
        L66:
            r9 = r30 & 8
            if (r9 == 0) goto L6d
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6d:
            r10 = r7 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L80
            r10 = r25
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L7c
            r11 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7c:
            r11 = 1024(0x400, float:1.435E-42)
        L7e:
            r3 = r3 | r11
            goto L82
        L80:
            r10 = r25
        L82:
            r11 = r30 & 16
            if (r11 == 0) goto L89
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9c
        L89:
            r12 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9c
            r12 = r26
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
            r12 = r26
        L9e:
            r13 = r30 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La8
            r3 = r3 | r14
            r15 = r27
            goto Lba
        La8:
            r13 = r7 & r14
            r15 = r27
            if (r13 != 0) goto Lba
            boolean r13 = r1.changedInstance(r15)
            if (r13 == 0) goto Lb7
            r13 = 131072(0x20000, float:1.83671E-40)
            goto Lb9
        Lb7:
            r13 = 65536(0x10000, float:9.1835E-41)
        Lb9:
            r3 = r3 | r13
        Lba:
            r13 = 74899(0x12493, float:1.04956E-40)
            r13 = r13 & r3
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r13 != r14) goto Ld2
            boolean r13 = r1.getSkipping()
            if (r13 != 0) goto Lca
            goto Ld2
        Lca:
            r1.skipToGroupEnd()
            r4 = r5
            r3 = r8
            r5 = r12
            goto L166
        Ld2:
            if (r4 == 0) goto Ld9
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto Lda
        Ld9:
            r4 = r5
        Lda:
            r5 = 0
            r13 = 3
            r14 = 0
            if (r6 == 0) goto Lf8
            androidx.compose.animation.EnterTransition r6 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r14, r5, r13, r14)
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.EnterTransition r8 = androidx.compose.animation.EnterExitTransitionKt.expandIn$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.EnterTransition r6 = r6.plus(r8)
            goto Lf9
        Lf8:
            r6 = r8
        Lf9:
            if (r9 == 0) goto L114
            r20 = 15
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.animation.ExitTransition r8 = androidx.compose.animation.EnterExitTransitionKt.shrinkOut$default(r16, r17, r18, r19, r20, r21)
            androidx.compose.animation.ExitTransition r5 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r14, r5, r13, r14)
            androidx.compose.animation.ExitTransition r5 = r8.plus(r5)
            goto L115
        L114:
            r5 = r10
        L115:
            if (r11 == 0) goto L11b
            java.lang.String r8 = "AnimatedVisibility"
            r14 = r8
            goto L11c
        L11b:
            r14 = r12
        L11c:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L128
            r8 = -1
            java.lang.String r9 = "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r8, r9)
        L128:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r22)
            r8 = r3 & 14
            int r9 = r3 >> 9
            r9 = r9 & 112(0x70, float:1.57E-43)
            r8 = r8 | r9
            r9 = 0
            androidx.compose.animation.core.Transition r8 = androidx.compose.animation.core.TransitionKt.updateTransition(r0, r14, r1, r8, r9)
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1 r0 = androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1.INSTANCE
            r9 = r0
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            int r0 = r3 << 3
            r10 = r0 & 896(0x380, float:1.256E-42)
            r10 = r10 | 48
            r11 = r0 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r11
            r0 = r0 | r10
            r10 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r10
            r0 = r0 | r3
            r10 = r4
            r11 = r6
            r12 = r5
            r13 = r27
            r3 = r14
            r14 = r1
            r15 = r0
            AnimatedVisibilityImpl(r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L163
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L163:
            r10 = r5
            r5 = r3
            r3 = r6
        L166:
            androidx.compose.runtime.ScopeUpdateScope r9 = r1.endRestartGroup()
            if (r9 == 0) goto L181
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2 r11 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
            r0 = r11
            r1 = r22
            r2 = r4
            r4 = r10
            r6 = r27
            r7 = r29
            r8 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r9.updateScope(r11)
        L181:
            return
    }

    public static final <T> void AnimatedVisibilityImpl(androidx.compose.animation.core.Transition<T> r18, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r19, androidx.compose.ui.Modifier r20, androidx.compose.animation.EnterTransition r21, androidx.compose.animation.ExitTransition r22, kotlin.jvm.functions.Function3<? super androidx.compose.animation.AnimatedVisibilityScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.Composer r24, int r25) {
            r11 = r18
            r12 = r19
            r13 = r20
            r14 = r25
            r0 = 429978603(0x19a0f3eb, float:1.664213E-23)
            r1 = r24
            androidx.compose.runtime.Composer r15 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(AnimatedVisibilityImpl)P(4,5,3,1,2)697@38299L415,694@38181L703:AnimatedVisibility.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            r1 = r14 & 6
            r2 = 4
            if (r1 != 0) goto L26
            boolean r1 = r15.changed(r11)
            if (r1 == 0) goto L23
            r1 = r2
            goto L24
        L23:
            r1 = 2
        L24:
            r1 = r1 | r14
            goto L27
        L26:
            r1 = r14
        L27:
            r3 = r14 & 48
            r4 = 32
            if (r3 != 0) goto L38
            boolean r3 = r15.changedInstance(r12)
            if (r3 == 0) goto L35
            r3 = r4
            goto L37
        L35:
            r3 = 16
        L37:
            r1 = r1 | r3
        L38:
            r3 = r14 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L48
            boolean r3 = r15.changed(r13)
            if (r3 == 0) goto L45
            r3 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r3 = 128(0x80, float:1.8E-43)
        L47:
            r1 = r1 | r3
        L48:
            r3 = r14 & 3072(0xc00, float:4.305E-42)
            r10 = r21
            if (r3 != 0) goto L5a
            boolean r3 = r15.changed(r10)
            if (r3 == 0) goto L57
            r3 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r3 = 1024(0x400, float:1.435E-42)
        L59:
            r1 = r1 | r3
        L5a:
            r3 = r14 & 24576(0x6000, float:3.4438E-41)
            r9 = r22
            if (r3 != 0) goto L6c
            boolean r3 = r15.changed(r9)
            if (r3 == 0) goto L69
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r3 = 8192(0x2000, float:1.148E-41)
        L6b:
            r1 = r1 | r3
        L6c:
            r3 = 196608(0x30000, float:2.75506E-40)
            r5 = r14 & r3
            r8 = r23
            if (r5 != 0) goto L80
            boolean r5 = r15.changedInstance(r8)
            if (r5 == 0) goto L7d
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L7f
        L7d:
            r5 = 65536(0x10000, float:9.1835E-41)
        L7f:
            r1 = r1 | r5
        L80:
            r5 = 74899(0x12493, float:1.04956E-40)
            r5 = r5 & r1
            r6 = 74898(0x12492, float:1.04954E-40)
            if (r5 != r6) goto L95
            boolean r5 = r15.getSkipping()
            if (r5 != 0) goto L90
            goto L95
        L90:
            r15.skipToGroupEnd()
            goto L110
        L95:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto La1
            r5 = -1
            java.lang.String r6 = "androidx.compose.animation.AnimatedVisibilityImpl (AnimatedVisibility.kt:693)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r5, r6)
        La1:
            r0 = 689212639(0x29148cdf, float:3.2984788E-14)
            java.lang.String r5 = "CC(remember):AnimatedVisibility.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r5)
            r0 = r1 & 112(0x70, float:1.57E-43)
            r5 = 1
            r6 = 0
            if (r0 != r4) goto Lb1
            r4 = r5
            goto Lb2
        Lb1:
            r4 = r6
        Lb2:
            r7 = r1 & 14
            if (r7 != r2) goto Lb7
            goto Lb8
        Lb7:
            r5 = r6
        Lb8:
            r2 = r4 | r5
            java.lang.Object r4 = r15.rememberedValue()
            if (r2 != 0) goto Lc8
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto Ld3
        Lc8:
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1 r2 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1
            r2.<init>(r12, r11)
            r4 = r2
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            r15.updateRememberedValue(r4)
        Ld3:
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.layout.LayoutModifierKt.layout(r13, r4)
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$2 r4 = androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$2.INSTANCE
            r5 = r4
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r3 = r3 | r7
            r0 = r0 | r3
            r3 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r1
            r0 = r0 | r3
            r3 = 29360128(0x1c00000, float:7.052966E-38)
            int r1 = r1 << 6
            r1 = r1 & r3
            r16 = r0 | r1
            r17 = 64
            r6 = 0
            r0 = r18
            r1 = r19
            r3 = r21
            r4 = r22
            r7 = r23
            r8 = r15
            r9 = r16
            r10 = r17
            AnimatedEnterExitImpl(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L110
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L110:
            androidx.compose.runtime.ScopeUpdateScope r8 = r15.endRestartGroup()
            if (r8 == 0) goto L12f
            androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$3 r9 = new androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$3
            r0 = r9
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L12f:
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function2 access$AnimatedEnterExitImpl$lambda$2(androidx.compose.runtime.State r0) {
            kotlin.jvm.functions.Function2 r0 = AnimatedEnterExitImpl$lambda$2(r0)
            return r0
    }

    public static final /* synthetic */ boolean access$getExitFinished(androidx.compose.animation.core.Transition r0) {
            boolean r0 = getExitFinished(r0)
            return r0
    }

    private static final boolean getExitFinished(androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> r2) {
            java.lang.Object r0 = r2.getCurrentState()
            androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.PostExit
            if (r0 != r1) goto L12
            java.lang.Object r2 = r2.getTargetState()
            androidx.compose.animation.EnterExitState r0 = androidx.compose.animation.EnterExitState.PostExit
            if (r2 != r0) goto L12
            r2 = 1
            goto L13
        L12:
            r2 = 0
        L13:
            return r2
    }

    private static final <T> androidx.compose.animation.EnterExitState targetEnterExit(androidx.compose.animation.core.Transition<T> r3, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r4, T r5, androidx.compose.runtime.Composer r6, int r7) {
            java.lang.String r0 = "C(targetEnterExit)P(1):AnimatedVisibility.kt#xbi5r1"
            r1 = 361571134(0x158d233e, float:5.700505E-26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.targetEnterExit (AnimatedVisibility.kt:855)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            r7 = -902048200(0xffffffffca3bd638, float:-3077518.0)
            r6.startMovableGroup(r7, r3)
            java.lang.String r7 = ""
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r7)
            boolean r7 = r3.isSeeking()
            if (r7 == 0) goto L54
            r7 = 2101296683(0x7d3f3e2b, float:1.5887834E37)
            r6.startReplaceGroup(r7)
            r6.endReplaceGroup()
            java.lang.Object r5 = r4.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L3e
            androidx.compose.animation.EnterExitState r3 = androidx.compose.animation.EnterExitState.Visible
            goto Lc1
        L3e:
            java.lang.Object r3 = r3.getCurrentState()
            java.lang.Object r3 = r4.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L51
            androidx.compose.animation.EnterExitState r3 = androidx.compose.animation.EnterExitState.PostExit
            goto Lc1
        L51:
            androidx.compose.animation.EnterExitState r3 = androidx.compose.animation.EnterExitState.PreEnter
            goto Lc1
        L54:
            r7 = 2101530516(0x7d42cf94, float:1.6184252E37)
            r6.startReplaceGroup(r7)
            java.lang.String r7 = "868@44365L34"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r7)
            r7 = -902039492(0xffffffffca3bf83c, float:-3079695.0)
            java.lang.String r0 = "CC(remember):AnimatedVisibility.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r7, r0)
            java.lang.Object r7 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r7 != r0) goto L81
            r7 = 0
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r0 = 2
            r1 = 0
            androidx.compose.runtime.MutableState r7 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r7, r1, r0, r1)
            r6.updateRememberedValue(r7)
        L81:
            androidx.compose.runtime.MutableState r7 = (androidx.compose.runtime.MutableState) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            java.lang.Object r3 = r3.getCurrentState()
            java.lang.Object r3 = r4.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L9e
            r3 = 1
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r7.setValue(r3)
        L9e:
            java.lang.Object r3 = r4.invoke(r5)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Lad
            androidx.compose.animation.EnterExitState r3 = androidx.compose.animation.EnterExitState.Visible
            goto Lbe
        Lad:
            java.lang.Object r3 = r7.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Lbc
            androidx.compose.animation.EnterExitState r3 = androidx.compose.animation.EnterExitState.PostExit
            goto Lbe
        Lbc:
            androidx.compose.animation.EnterExitState r3 = androidx.compose.animation.EnterExitState.PreEnter
        Lbe:
            r6.endReplaceGroup()
        Lc1:
            r6.endMovableGroup()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto Lcd
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lcd:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            return r3
    }
}
