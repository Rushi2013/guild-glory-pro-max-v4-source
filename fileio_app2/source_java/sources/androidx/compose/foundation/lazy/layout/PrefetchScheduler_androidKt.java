package androidx.compose.foundation.lazy.layout;
/* compiled from: PrefetchScheduler.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0001\u001a\r\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010\u0007\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u00018\u0002X\u0083\u0004¢\u0006\n\n\u0002\u0010\u0004\u0012\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"RobolectricImpl", "androidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt$RobolectricImpl$1", "getRobolectricImpl$annotations", "()V", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt$RobolectricImpl$1;", "rememberDefaultPrefetchScheduler", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PrefetchScheduler_androidKt {
    private static final androidx.compose.foundation.lazy.layout.PrefetchScheduler_androidKt$RobolectricImpl$1 RobolectricImpl = null;

    static {
            java.lang.String r0 = android.os.Build.FINGERPRINT
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "this as java.lang.String).toLowerCase(Locale.ROOT)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r1 = "robolectric"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L1c
            androidx.compose.foundation.lazy.layout.PrefetchScheduler_androidKt$RobolectricImpl$1 r0 = new androidx.compose.foundation.lazy.layout.PrefetchScheduler_androidKt$RobolectricImpl$1
            r0.<init>()
            goto L1d
        L1c:
            r0 = 0
        L1d:
            androidx.compose.foundation.lazy.layout.PrefetchScheduler_androidKt.RobolectricImpl = r0
            return
    }

    private static /* synthetic */ void getRobolectricImpl$annotations() {
            return
    }

    public static final androidx.compose.foundation.lazy.layout.PrefetchScheduler rememberDefaultPrefetchScheduler(androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r0 = "C(rememberDefaultPrefetchScheduler):PrefetchScheduler.android.kt#wow0x6"
            r1 = 1141871251(0x440f9293, float:574.2902)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.layout.rememberDefaultPrefetchScheduler (PrefetchScheduler.android.kt:32)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r0, r2)
        L14:
            androidx.compose.foundation.lazy.layout.PrefetchScheduler_androidKt$RobolectricImpl$1 r4 = androidx.compose.foundation.lazy.layout.PrefetchScheduler_androidKt.RobolectricImpl
            if (r4 == 0) goto L24
            r0 = 1213893039(0x485a89af, float:223782.73)
            r3.startReplaceGroup(r0)
            r3.endReplaceGroup()
            androidx.compose.foundation.lazy.layout.PrefetchScheduler r4 = (androidx.compose.foundation.lazy.layout.PrefetchScheduler) r4
            goto L73
        L24:
            r4 = 1213931944(0x485b21a8, float:224390.62)
            r3.startReplaceGroup(r4)
            java.lang.String r4 = "36@1323L7,37@1339L49"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            java.lang.Object r4 = r3.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            android.view.View r4 = (android.view.View) r4
            r0 = -930670779(0xffffffffc8871745, float:-276666.16)
            java.lang.String r1 = "CC(remember):PrefetchScheduler.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            boolean r0 = r3.changed(r4)
            java.lang.Object r1 = r3.rememberedValue()
            if (r0 != 0) goto L60
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L68
        L60:
            androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler r1 = new androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler
            r1.<init>(r4)
            r3.updateRememberedValue(r1)
        L68:
            androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler r1 = (androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endReplaceGroup()
            r4 = r1
            androidx.compose.foundation.lazy.layout.PrefetchScheduler r4 = (androidx.compose.foundation.lazy.layout.PrefetchScheduler) r4
        L73:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L7c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r4
    }
}
