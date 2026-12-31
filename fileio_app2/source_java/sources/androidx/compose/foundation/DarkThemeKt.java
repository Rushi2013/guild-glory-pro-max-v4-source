package androidx.compose.foundation;
/* compiled from: DarkTheme.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"isSystemInDarkTheme", "", "(Landroidx/compose/runtime/Composer;I)Z", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DarkThemeKt {
    public static final boolean isSystemInDarkTheme(androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r0 = "C(isSystemInDarkTheme)40@1721L22:DarkTheme.kt#71ulvw"
            r1 = -1100791446(0xffffffffbe63416a, float:-0.22192922)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.isSystemInDarkTheme (DarkTheme.kt:40)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r0, r2)
        L14:
            r4 = 0
            boolean r4 = androidx.compose.foundation.DarkTheme_androidKt._isSystemInDarkTheme(r3, r4)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L22
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L22:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r4
    }
}
