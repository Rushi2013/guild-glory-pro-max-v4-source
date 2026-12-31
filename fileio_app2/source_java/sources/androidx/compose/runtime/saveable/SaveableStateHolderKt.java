package androidx.compose.runtime.saveable;
/* compiled from: SaveableStateHolder.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"rememberSaveableStateHolder", "Landroidx/compose/runtime/saveable/SaveableStateHolder;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/saveable/SaveableStateHolder;", "runtime-saveable_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SaveableStateHolderKt {
    public static final androidx.compose.runtime.saveable.SaveableStateHolder rememberSaveableStateHolder(androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(rememberSaveableStateHolder):SaveableStateHolder.kt#r2ddri"
            r1 = 15454635(0xebd1ab, float:2.1656556E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.saveable.rememberSaveableStateHolder (SaveableStateHolder.kt:60)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            r8 = -796080049(0xffffffffd08cc84f, float:-1.8895501E10)
            r7.startReplaceGroup(r8)
            java.lang.String r8 = "*60@2434L111,65@2619L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r8)
            r8 = 0
            java.lang.Object[] r0 = new java.lang.Object[r8]
            androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion r8 = androidx.compose.runtime.saveable.SaveableStateHolderImpl.Companion
            androidx.compose.runtime.saveable.Saver r1 = r8.getSaver()
            androidx.compose.runtime.saveable.SaveableStateHolderKt$rememberSaveableStateHolder$1 r8 = androidx.compose.runtime.saveable.SaveableStateHolderKt$rememberSaveableStateHolder$1.INSTANCE
            r3 = r8
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 4
            r2 = 0
            r4 = r7
            java.lang.Object r8 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.runtime.saveable.SaveableStateHolderImpl r8 = (androidx.compose.runtime.saveable.SaveableStateHolderImpl) r8
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r2)
            java.lang.Object r0 = r7.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = (androidx.compose.runtime.saveable.SaveableStateRegistry) r0
            r8.setParentSaveableStateRegistry(r0)
            r7.endReplaceGroup()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L5e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5e:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.saveable.SaveableStateHolder r8 = (androidx.compose.runtime.saveable.SaveableStateHolder) r8
            return r8
    }
}
