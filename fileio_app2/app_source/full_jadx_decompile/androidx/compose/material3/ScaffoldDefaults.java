package androidx.compose.material3;
/* compiled from: Scaffold.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/ScaffoldDefaults;", "", "()V", "contentWindowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getContentWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScaffoldDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.ScaffoldDefaults INSTANCE = null;

    static {
            androidx.compose.material3.ScaffoldDefaults r0 = new androidx.compose.material3.ScaffoldDefaults
            r0.<init>()
            androidx.compose.material3.ScaffoldDefaults.INSTANCE = r0
            return
    }

    private ScaffoldDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.foundation.layout.WindowInsets getContentWindowInsets(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C292@13799L29:Scaffold.kt#uh7d8r"
            r1 = 757124140(0x2d20cc2c, float:9.140282E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ScaffoldDefaults.<get-contentWindowInsets> (Scaffold.kt:292)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.foundation.layout.WindowInsets$Companion r5 = androidx.compose.foundation.layout.WindowInsets.Companion
            r0 = 6
            androidx.compose.foundation.layout.WindowInsets r5 = androidx.compose.material3.internal.SystemBarsDefaultInsets_androidKt.getSystemBarsForVisualComponents(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L24
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L24:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }
}
