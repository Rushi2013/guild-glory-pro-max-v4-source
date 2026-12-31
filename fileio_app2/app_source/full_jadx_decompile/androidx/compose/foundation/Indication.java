package androidx.compose.foundation;
/* compiled from: Indication.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¢\u0006\u0002\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/Indication;", "", "rememberUpdatedInstance", "Landroidx/compose/foundation/IndicationInstance;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/IndicationInstance;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface Indication {
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "rememberUpdatedInstance has been deprecated - implementers should instead implement IndicationNodeFactory#create for improved performance and efficiency. Callers should check if the Indication is an IndicationNodeFactory, and call that API instead. For a migration guide and background information, please visit developer.android.com")
    default androidx.compose.foundation.IndicationInstance rememberUpdatedInstance(androidx.compose.foundation.interaction.InteractionSource r3, androidx.compose.runtime.Composer r4, int r5) {
            r2 = this;
            r3 = 1257603829(0x4af582f5, float:8044922.5)
            r4.startReplaceGroup(r3)
            java.lang.String r0 = "C(rememberUpdatedInstance):Indication.kt#71ulvw"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L17
            r0 = -1
            java.lang.String r1 = "androidx.compose.foundation.Indication.rememberUpdatedInstance (Indication.kt:75)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r5, r0, r1)
        L17:
            androidx.compose.foundation.NoIndicationInstance r3 = androidx.compose.foundation.NoIndicationInstance.INSTANCE
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L22
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L22:
            r4.endReplaceGroup()
            androidx.compose.foundation.IndicationInstance r3 = (androidx.compose.foundation.IndicationInstance) r3
            return r3
    }
}
