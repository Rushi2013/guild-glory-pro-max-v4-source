package androidx.compose.foundation.text.selection;
/* compiled from: SelectionMagnifier.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SelectionMagnifierKt$animatedSelectionMagnifier$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.ui.Modifier> {
    final /* synthetic */ kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset> $magnifierCenter;
    final /* synthetic */ kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>, androidx.compose.ui.Modifier> $platformMagnifier;

    SelectionMagnifierKt$animatedSelectionMagnifier$1(kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset> r1, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>, ? extends androidx.compose.ui.Modifier> r2) {
            r0 = this;
            r0.$magnifierCenter = r1
            r0.$platformMagnifier = r2
            r1 = 3
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ long access$invoke$lambda$0(androidx.compose.runtime.State r2) {
            long r0 = invoke$lambda$0(r2)
            return r0
    }

    private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> r2) {
            java.lang.Object r2 = r2.getValue()
            androidx.compose.ui.geometry.Offset r2 = (androidx.compose.ui.geometry.Offset) r2
            long r0 = r2.m3609unboximpl()
            return r0
    }

    public final androidx.compose.ui.Modifier invoke(androidx.compose.ui.Modifier r3, androidx.compose.runtime.Composer r4, int r5) {
            r2 = this;
            r3 = 759876635(0x2d4acc1b, float:1.1527691E-11)
            r4.startReplaceGroup(r3)
            java.lang.String r0 = "C65@2502L70,66@2611L18:SelectionMagnifier.kt#eksfi3"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L17
            r0 = -1
            java.lang.String r1 = "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:65)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r5, r0, r1)
        L17:
            kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset> r3 = r2.$magnifierCenter
            r5 = 0
            androidx.compose.runtime.State r3 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.access$rememberAnimatedMagnifierPosition(r3, r4, r5)
            kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>, androidx.compose.ui.Modifier> r5 = r2.$platformMagnifier
            r0 = -1667324977(0xffffffff9c9ea3cf, float:-1.0497906E-21)
            java.lang.String r1 = "CC(remember):SelectionMagnifier.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r0, r1)
            boolean r0 = r4.changed(r3)
            java.lang.Object r1 = r4.rememberedValue()
            if (r0 != 0) goto L3a
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L45
        L3a:
            androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1$1$1 r0 = new androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1$1$1
            r0.<init>(r3)
            r1 = r0
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r4.updateRememberedValue(r1)
        L45:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            java.lang.Object r3 = r5.invoke(r1)
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L59
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L59:
            r4.endReplaceGroup()
            return r3
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier invoke(androidx.compose.ui.Modifier r1, androidx.compose.runtime.Composer r2, java.lang.Integer r3) {
            r0 = this;
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.runtime.Composer r2 = (androidx.compose.runtime.Composer) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            androidx.compose.ui.Modifier r1 = r0.invoke(r1, r2, r3)
            return r1
    }
}
