package androidx.compose.material3;
/* compiled from: Label.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\b\u001a^\u0010\t\u001a\u00020\u00012\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00032\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"HandleInteractions", "", "enabled", "", "state", "Landroidx/compose/material3/TooltipState;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(ZLandroidx/compose/material3/TooltipState;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;I)V", "Label", "label", "Lkotlin/Function1;", "Landroidx/compose/material3/TooltipScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "isPersistent", "content", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LabelKt {
    private static final void HandleInteractions(boolean r6, androidx.compose.material3.TooltipState r7, androidx.compose.foundation.interaction.MutableInteractionSource r8, androidx.compose.runtime.Composer r9, int r10) {
            r0 = -627258109(0xffffffffda9ccd03, float:-2.2067755E16)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            java.lang.String r1 = "C(HandleInteractions)P(!1,2)110@4384L587,110@4350L621:Label.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r10 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r9.changed(r6)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r10
            goto L1c
        L1b:
            r1 = r10
        L1c:
            r2 = r10 & 48
            r3 = 32
            if (r2 != 0) goto L36
            r2 = r10 & 64
            if (r2 != 0) goto L2b
            boolean r2 = r9.changed(r7)
            goto L2f
        L2b:
            boolean r2 = r9.changedInstance(r7)
        L2f:
            if (r2 == 0) goto L33
            r2 = r3
            goto L35
        L33:
            r2 = 16
        L35:
            r1 = r1 | r2
        L36:
            r2 = r10 & 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L47
            boolean r2 = r9.changed(r8)
            if (r2 == 0) goto L44
            r2 = r4
            goto L46
        L44:
            r2 = 128(0x80, float:1.8E-43)
        L46:
            r1 = r1 | r2
        L47:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r2 != r5) goto L58
            boolean r2 = r9.getSkipping()
            if (r2 != 0) goto L54
            goto L58
        L54:
            r9.skipToGroupEnd()
            goto Lb7
        L58:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L64
            r2 = -1
            java.lang.String r5 = "androidx.compose.material3.HandleInteractions (Label.kt:108)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r5)
        L64:
            if (r6 == 0) goto Lae
            r0 = 354570583(0x15225157, float:3.2779805E-26)
            java.lang.String r2 = "CC(remember):Label.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r2)
            r0 = r1 & 896(0x380, float:1.256E-42)
            r2 = 1
            r5 = 0
            if (r0 != r4) goto L76
            r0 = r2
            goto L77
        L76:
            r0 = r5
        L77:
            r4 = r1 & 112(0x70, float:1.57E-43)
            if (r4 == r3) goto L87
            r3 = r1 & 64
            if (r3 == 0) goto L86
            boolean r3 = r9.changedInstance(r7)
            if (r3 == 0) goto L86
            goto L87
        L86:
            r2 = r5
        L87:
            r0 = r0 | r2
            java.lang.Object r2 = r9.rememberedValue()
            if (r0 != 0) goto L96
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto La2
        L96:
            androidx.compose.material3.LabelKt$HandleInteractions$1$1 r0 = new androidx.compose.material3.LabelKt$HandleInteractions$1$1
            r2 = 0
            r0.<init>(r8, r7, r2)
            r2 = r0
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r9.updateRememberedValue(r2)
        La2:
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            int r0 = r1 >> 6
            r0 = r0 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r8, r2, r9, r0)
        Lae:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb7:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto Lc7
            androidx.compose.material3.LabelKt$HandleInteractions$2 r0 = new androidx.compose.material3.LabelKt$HandleInteractions$2
            r0.<init>(r6, r7, r8, r10)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r9.updateScope(r0)
        Lc7:
            return
    }

    public static final void Label(kotlin.jvm.functions.Function3<? super androidx.compose.material3.TooltipScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.ui.Modifier r22, androidx.compose.foundation.interaction.MutableInteractionSource r23, boolean r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r1 = r21
            r5 = r25
            r6 = r27
            r0 = -544399326(0xffffffffdf8d2022, float:-2.033833E19)
            r2 = r26
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(Label)P(3,4,1,2)74@3254L38,79@3493L33,80@3543L52,82@3646L103,88@3835L17,86@3755L249,95@4009L127:Label.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r28 & 1
            r4 = 2
            if (r3 == 0) goto L1c
            r3 = r6 | 6
            goto L2c
        L1c:
            r3 = r6 & 6
            if (r3 != 0) goto L2b
            boolean r3 = r2.changedInstance(r1)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = r4
        L29:
            r3 = r3 | r6
            goto L2c
        L2b:
            r3 = r6
        L2c:
            r7 = r28 & 2
            if (r7 == 0) goto L33
            r3 = r3 | 48
            goto L46
        L33:
            r8 = r6 & 48
            if (r8 != 0) goto L46
            r8 = r22
            boolean r9 = r2.changed(r8)
            if (r9 == 0) goto L42
            r9 = 32
            goto L44
        L42:
            r9 = 16
        L44:
            r3 = r3 | r9
            goto L48
        L46:
            r8 = r22
        L48:
            r9 = r28 & 4
            if (r9 == 0) goto L4f
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r10 = r6 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L62
            r10 = r23
            boolean r11 = r2.changed(r10)
            if (r11 == 0) goto L5e
            r11 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r11 = 128(0x80, float:1.8E-43)
        L60:
            r3 = r3 | r11
            goto L64
        L62:
            r10 = r23
        L64:
            r11 = r28 & 8
            if (r11 == 0) goto L6b
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r12 = r6 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L7e
            r12 = r24
            boolean r13 = r2.changed(r12)
            if (r13 == 0) goto L7a
            r13 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r13 = 1024(0x400, float:1.435E-42)
        L7c:
            r3 = r3 | r13
            goto L80
        L7e:
            r12 = r24
        L80:
            r13 = r28 & 16
            if (r13 == 0) goto L87
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L87:
            r13 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L97
            boolean r13 = r2.changedInstance(r5)
            if (r13 == 0) goto L94
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r13 = 8192(0x2000, float:1.148E-41)
        L96:
            r3 = r3 | r13
        L97:
            r13 = r3 & 9363(0x2493, float:1.312E-41)
            r14 = 9362(0x2492, float:1.3119E-41)
            if (r13 != r14) goto Lab
            boolean r13 = r2.getSkipping()
            if (r13 != 0) goto La4
            goto Lab
        La4:
            r2.skipToGroupEnd()
            r3 = r10
            r4 = r12
            goto L1ff
        Lab:
            if (r7 == 0) goto Lb4
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            r17 = r7
            goto Lb6
        Lb4:
            r17 = r8
        Lb6:
            r13 = 0
            if (r9 == 0) goto Lbc
            r18 = r13
            goto Lbe
        Lbc:
            r18 = r10
        Lbe:
            r15 = 0
            if (r11 == 0) goto Lc4
            r19 = r15
            goto Lc6
        Lc4:
            r19 = r12
        Lc6:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Ld2
            r7 = -1
            java.lang.String r8 = "androidx.compose.material3.Label (Label.kt:70)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r7, r8)
        Ld2:
            r0 = 519104973(0x1ef0e9cd, float:2.5507686E-20)
            r2.startReplaceGroup(r0)
            java.lang.String r0 = "72@3116L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r0)
            java.lang.String r0 = "CC(remember):Label.kt#9igjgp"
            if (r18 != 0) goto L101
            r7 = 519105624(0x1ef0ec58, float:2.5508738E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r7, r0)
            java.lang.Object r7 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r7 != r8) goto Lfa
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r2.updateRememberedValue(r7)
        Lfa:
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = (androidx.compose.foundation.interaction.MutableInteractionSource) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r14 = r7
            goto L103
        L101:
            r14 = r18
        L103:
            r2.endReplaceGroup()
            androidx.compose.material3.TooltipDefaults r7 = androidx.compose.material3.TooltipDefaults.INSTANCE
            r8 = 0
            r9 = 48
            r12 = 1
            androidx.compose.ui.window.PopupPositionProvider r16 = r7.m2521rememberPlainTooltipPositionProviderkHDZbjc(r8, r2, r9, r12)
            if (r19 == 0) goto L144
            r7 = -1087377900(0xffffffffbf2fee14, float:-0.68722653)
            r2.startReplaceGroup(r7)
            java.lang.String r7 = "76@3335L29"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r7)
            r7 = 519112622(0x1ef107ae, float:2.5520044E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r7, r0)
            java.lang.Object r7 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r7 != r8) goto L138
            androidx.compose.material3.LabelStateImpl r7 = new androidx.compose.material3.LabelStateImpl
            r8 = 3
            r7.<init>(r15, r15, r8, r13)
            r2.updateRememberedValue(r7)
        L138:
            androidx.compose.material3.LabelStateImpl r7 = (androidx.compose.material3.LabelStateImpl) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endReplaceGroup()
            androidx.compose.material3.TooltipState r7 = (androidx.compose.material3.TooltipState) r7
            r15 = r12
            goto L164
        L144:
            r7 = 519114025(0x1ef10d29, float:2.552231E-20)
            r2.startReplaceGroup(r7)
            java.lang.String r7 = "77@3378L56"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r7)
            androidx.compose.foundation.MutatorMutex r9 = new androidx.compose.foundation.MutatorMutex
            r9.<init>()
            r11 = 0
            r20 = 3
            r7 = 0
            r8 = 0
            r10 = r2
            r15 = r12
            r12 = r20
            androidx.compose.material3.TooltipState r7 = androidx.compose.material3.internal.BasicTooltipKt.rememberBasicTooltipState(r7, r8, r9, r10, r11, r12)
            r2.endReplaceGroup()
        L164:
            r12 = r7
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r8 = 519117682(0x1ef11b72, float:2.5528219E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r0)
            java.lang.Object r8 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r8 != r9) goto L183
            androidx.compose.runtime.MutableState r8 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r13, r13, r4, r13)
            r2.updateRememberedValue(r8)
        L183:
            androidx.compose.runtime.MutableState r8 = (androidx.compose.runtime.MutableState) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r7.element = r8
            r4 = 519119301(0x1ef121c5, float:2.5530834E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r0)
            java.lang.Object r0 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r0 != r4) goto L1ab
            androidx.compose.material3.TooltipScopeImpl r0 = new androidx.compose.material3.TooltipScopeImpl
            androidx.compose.material3.LabelKt$Label$scope$1$1 r4 = new androidx.compose.material3.LabelKt$Label$scope$1$1
            r4.<init>(r7)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r0.<init>(r4)
            r2.updateRememberedValue(r0)
        L1ab:
            androidx.compose.material3.TooltipScopeImpl r0 = (androidx.compose.material3.TooltipScopeImpl) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.material3.LabelKt$Label$wrappedContent$1 r4 = new androidx.compose.material3.LabelKt$Label$wrappedContent$1
            r4.<init>(r7, r5)
            r7 = 1950723216(0x7445ac90, float:6.2645414E31)
            r8 = 54
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r15, r4, r2, r8)
            r13 = r4
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            androidx.compose.material3.LabelKt$Label$1 r4 = new androidx.compose.material3.LabelKt$Label$1
            r4.<init>(r1, r0)
            r0 = 784196780(0x2ebde4ac, float:8.635345E-11)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r15, r4, r2, r8)
            r8 = r0
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            int r0 = r3 << 6
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r3 = 1794096(0x1b6030, float:2.514064E-39)
            r15 = r0 | r3
            r0 = 0
            r11 = 0
            r3 = 0
            r7 = r16
            r9 = r12
            r10 = r17
            r4 = r12
            r12 = r3
            r3 = r14
            r14 = r2
            r16 = r0
            androidx.compose.material3.internal.BasicTooltip_androidKt.BasicTooltipBox(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0 = r19 ^ 1
            r7 = 0
            HandleInteractions(r0, r4, r3, r2, r7)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1f9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1f9:
            r8 = r17
            r3 = r18
            r4 = r19
        L1ff:
            androidx.compose.runtime.ScopeUpdateScope r9 = r2.endRestartGroup()
            if (r9 == 0) goto L219
            androidx.compose.material3.LabelKt$Label$2 r10 = new androidx.compose.material3.LabelKt$Label$2
            r0 = r10
            r1 = r21
            r2 = r8
            r5 = r25
            r6 = r27
            r7 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L219:
            return
    }

    public static final /* synthetic */ void access$HandleInteractions(boolean r0, androidx.compose.material3.TooltipState r1, androidx.compose.foundation.interaction.MutableInteractionSource r2, androidx.compose.runtime.Composer r3, int r4) {
            HandleInteractions(r0, r1, r2, r3, r4)
            return
    }
}
