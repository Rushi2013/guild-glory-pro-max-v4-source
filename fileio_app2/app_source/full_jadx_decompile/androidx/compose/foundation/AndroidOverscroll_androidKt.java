package androidx.compose.foundation;
/* compiled from: AndroidOverscroll.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"rememberOverscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/OverscrollEffect;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidOverscroll_androidKt {
    public static final androidx.compose.foundation.OverscrollEffect rememberOverscrollEffect(androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r0 = "C(rememberOverscrollEffect)64@2834L7,65@2888L7:AndroidOverscroll.android.kt#71ulvw"
            r1 = -1476348564(0xffffffffa800b56c, float:-7.144767E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.rememberOverscrollEffect (AndroidOverscroll.android.kt:63)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r0, r2)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            java.lang.Object r4 = r3.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            android.content.Context r4 = (android.content.Context) r4
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.foundation.OverscrollConfiguration_androidKt.getLocalOverscrollConfiguration()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            java.lang.Object r0 = r3.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.OverscrollConfiguration r0 = (androidx.compose.foundation.OverscrollConfiguration) r0
            if (r0 == 0) goto L7c
            r1 = 1586021609(0x5e88c4e9, float:4.927629E18)
            r3.startReplaceGroup(r1)
            java.lang.String r1 = "67@2937L80"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r1)
            r1 = 1852277609(0x6e678369, float:1.7912476E28)
            java.lang.String r2 = "CC(remember):AndroidOverscroll.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r2)
            boolean r1 = r3.changed(r4)
            boolean r2 = r3.changed(r0)
            r1 = r1 | r2
            java.lang.Object r2 = r3.rememberedValue()
            if (r1 != 0) goto L69
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L71
        L69:
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r2 = new androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect
            r2.<init>(r4, r0)
            r3.updateRememberedValue(r2)
        L71:
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r2 = (androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endReplaceGroup()
            androidx.compose.foundation.OverscrollEffect r2 = (androidx.compose.foundation.OverscrollEffect) r2
            goto L8a
        L7c:
            r4 = 1586120933(0x5e8a48e5, float:4.982233E18)
            r3.startReplaceGroup(r4)
            r3.endReplaceGroup()
            androidx.compose.foundation.NoOpOverscrollEffect r4 = androidx.compose.foundation.NoOpOverscrollEffect.INSTANCE
            r2 = r4
            androidx.compose.foundation.OverscrollEffect r2 = (androidx.compose.foundation.OverscrollEffect) r2
        L8a:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L93
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L93:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r2
    }
}
