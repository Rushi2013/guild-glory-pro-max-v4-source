package androidx.compose.material3;
/* compiled from: CalendarLocale.android.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/material3/Locale24;", "", "()V", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Locale24 {
    public static final androidx.compose.material3.Locale24.Companion Companion = null;

    /* compiled from: CalendarLocale.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/Locale24$Companion;", "", "()V", "defaultLocale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "(Landroidx/compose/runtime/Composer;I)Ljava/util/Locale;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.util.Locale defaultLocale(androidx.compose.runtime.Composer r4, int r5) {
                r3 = this;
                java.lang.String r0 = "C(defaultLocale)44@1519L7:CalendarLocale.android.kt#uh7d8r"
                r1 = 317587697(0x12ee00f1, float:1.5020144E-27)
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r0 == 0) goto L14
                r0 = -1
                java.lang.String r2 = "androidx.compose.material3.Locale24.Companion.defaultLocale (CalendarLocale.android.kt:43)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
            L14:
                androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration()
                androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
                r0 = 2023513938(0x789c5f52, float:2.5372864E34)
                java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r0, r1)
                java.lang.Object r5 = r4.consume(r5)
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
                android.content.res.Configuration r5 = (android.content.res.Configuration) r5
                android.os.LocaleList r5 = r5.getLocales()
                r0 = 0
                java.util.Locale r5 = r5.get(r0)
                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r0 == 0) goto L3d
                androidx.compose.runtime.ComposerKt.traceEventEnd()
            L3d:
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
                return r5
        }
    }

    static {
            androidx.compose.material3.Locale24$Companion r0 = new androidx.compose.material3.Locale24$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.Locale24.Companion = r0
            return
    }

    public Locale24() {
            r0 = this;
            r0.<init>()
            return
    }
}
