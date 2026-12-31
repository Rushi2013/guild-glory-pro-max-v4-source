package androidx.compose.foundation.interaction;
/* compiled from: DragInteraction.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"collectIsDraggedAsState", "Landroidx/compose/runtime/State;", "", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DragInteractionKt {
    public static final androidx.compose.runtime.State<java.lang.Boolean> collectIsDraggedAsState(androidx.compose.foundation.interaction.InteractionSource r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(collectIsDraggedAsState)80@2766L34,81@2826L492,81@2805L513:DragInteraction.kt#ywyzhk"
            r1 = 101276833(0x6095ca1, float:2.583489E-35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.interaction.collectIsDraggedAsState (DragInteraction.kt:79)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            r0 = -1150053971(0xffffffffbb7391ad, float:-0.0037165687)
            java.lang.String r1 = "CC(remember):DragInteraction.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            java.lang.Object r0 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r3 = 0
            r4 = 0
            if (r0 != r2) goto L36
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r2 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r4, r2, r4)
            r7.updateRememberedValue(r0)
        L36:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r2 = -1150051593(0xffffffffbb739af7, float:-0.0037171224)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r1)
            r1 = r8 & 14
            r2 = r1 ^ 6
            r5 = 4
            if (r2 <= r5) goto L4e
            boolean r2 = r7.changed(r6)
            if (r2 != 0) goto L52
        L4e:
            r8 = r8 & 6
            if (r8 != r5) goto L53
        L52:
            r3 = 1
        L53:
            java.lang.Object r8 = r7.rememberedValue()
            if (r3 != 0) goto L61
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r8 != r2) goto L6b
        L61:
            androidx.compose.foundation.interaction.DragInteractionKt$collectIsDraggedAsState$1$1 r8 = new androidx.compose.foundation.interaction.DragInteractionKt$collectIsDraggedAsState$1$1
            r8.<init>(r6, r0, r4)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateRememberedValue(r8)
        L6b:
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r6, r8, r7, r1)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L7c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            return r0
    }
}
