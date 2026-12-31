package androidx.compose.material3.internal;
/* compiled from: SystemBarsDefaultInsets.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"systemBarsForVisualComponents", "Landroidx/compose/foundation/layout/WindowInsets;", "Landroidx/compose/foundation/layout/WindowInsets$Companion;", "getSystemBarsForVisualComponents", "(Landroidx/compose/foundation/layout/WindowInsets$Companion;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SystemBarsDefaultInsets_androidKt {
    public static final androidx.compose.foundation.layout.WindowInsets getSystemBarsForVisualComponents(androidx.compose.foundation.layout.WindowInsets.Companion r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C23@925L10:SystemBarsDefaultInsets.android.kt#mqatfk"
            r1 = 2011811170(0x77e9cd62, float:9.484147E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.internal.<get-systemBarsForVisualComponents> (SystemBarsDefaultInsets.android.kt:23)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r5 = r5 & 14
            androidx.compose.foundation.layout.WindowInsets r3 = androidx.compose.foundation.layout.WindowInsets_androidKt.getSystemBars(r3, r4, r5)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L23
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L23:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r3
    }
}
