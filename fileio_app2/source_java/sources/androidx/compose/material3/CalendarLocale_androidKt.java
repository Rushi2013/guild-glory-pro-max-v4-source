package androidx.compose.material3;
/* compiled from: CalendarLocale.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002H\u0001¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"defaultLocale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "(Landroidx/compose/runtime/Composer;I)Ljava/util/Locale;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CalendarLocale_androidKt {
    public static final java.util.Locale defaultLocale(androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r0 = "C(defaultLocale):CalendarLocale.android.kt#uh7d8r"
            r1 = -1612326743(0xffffffff9fe5d8a9, float:-9.7343707E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.defaultLocale (CalendarLocale.android.kt:30)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r0, r2)
        L14:
            r4 = -1190822718(0xffffffffb9057cc2, float:-1.2730344E-4)
            r3.startReplaceGroup(r4)
            java.lang.String r4 = "32@1187L15"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            androidx.compose.material3.Locale24$Companion r4 = androidx.compose.material3.Locale24.Companion
            r0 = 6
            java.util.Locale r4 = r4.defaultLocale(r3, r0)
            r3.endReplaceGroup()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L32
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L32:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r4
    }
}
