package androidx.compose.foundation.text.selection;
/* compiled from: TextFieldSelectionManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TextFieldSelectionManager_androidKt$textFieldMagnifier$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.ui.Modifier> {
    final /* synthetic */ androidx.compose.foundation.text.selection.TextFieldSelectionManager $manager;

    TextFieldSelectionManager_androidKt$textFieldMagnifier$1(androidx.compose.foundation.text.selection.TextFieldSelectionManager r1) {
            r0 = this;
            r0.$manager = r1
            r1 = 3
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ long access$invoke$lambda$1(androidx.compose.runtime.MutableState r2) {
            long r0 = invoke$lambda$1(r2)
            return r0
    }

    public static final /* synthetic */ void access$invoke$lambda$2(androidx.compose.runtime.MutableState r0, long r1) {
            invoke$lambda$2(r0, r1)
            return
    }

    private static final long invoke$lambda$1(androidx.compose.runtime.MutableState<androidx.compose.ui.unit.IntSize> r2) {
            androidx.compose.runtime.State r2 = (androidx.compose.runtime.State) r2
            java.lang.Object r2 = r2.getValue()
            androidx.compose.ui.unit.IntSize r2 = (androidx.compose.ui.unit.IntSize) r2
            long r0 = r2.m6473unboximpl()
            return r0
    }

    private static final void invoke$lambda$2(androidx.compose.runtime.MutableState<androidx.compose.ui.unit.IntSize> r0, long r1) {
            androidx.compose.ui.unit.IntSize r1 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            r0.setValue(r1)
            return
    }

    public final androidx.compose.ui.Modifier invoke(androidx.compose.ui.Modifier r6, androidx.compose.runtime.Composer r7, int r8) {
            r5 = this;
            r0 = 1980580247(0x760d4197, float:7.162541E32)
            r7.startReplaceGroup(r0)
            java.lang.String r1 = "C48@2080L7,49@2117L41,51@2225L96,54@2355L503:TextFieldSelectionManager.android.kt#eksfi3"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:48)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r1, r2)
        L17:
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            java.lang.Object r8 = r7.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.ui.unit.Density r8 = (androidx.compose.ui.unit.Density) r8
            r0 = 1684878850(0x646d3602, float:1.750308E22)
            java.lang.String r1 = "CC(remember):TextFieldSelectionManager.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            java.lang.Object r0 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L55
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r2 = r0.m6474getZeroYbymL2g()
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m6461boximpl(r2)
            r2 = 2
            r3 = 0
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r3, r2, r3)
            r7.updateRememberedValue(r0)
        L55:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r2 = 1684882361(0x646d43b9, float:1.7507033E22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r1)
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r2 = r5.$manager
            boolean r2 = r7.changedInstance(r2)
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r3 = r5.$manager
            java.lang.Object r4 = r7.rememberedValue()
            if (r2 != 0) goto L76
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L81
        L76:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$1$1 r2 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$1$1
            r2.<init>(r3, r0)
            r4 = r2
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r7.updateRememberedValue(r4)
        L81:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r2 = 1684886928(0x646d5590, float:1.7512175E22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r1)
            boolean r1 = r7.changed(r8)
            java.lang.Object r2 = r7.rememberedValue()
            if (r1 != 0) goto L9e
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto La9
        L9e:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1 r1 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1
            r1.<init>(r8, r0)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r7.updateRememberedValue(r2)
        La9:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.ui.Modifier r6 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.animatedSelectionMagnifier(r6, r4, r2)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Lbb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lbb:
            r7.endReplaceGroup()
            return r6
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
