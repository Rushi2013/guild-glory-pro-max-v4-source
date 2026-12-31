package androidx.compose.material3;
/* compiled from: Divider.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/material3/DividerDefaults;", "", "()V", "Thickness", "Landroidx/compose/ui/unit/Dp;", "getThickness-D9Ej5fM", "()F", "F", "color", "Landroidx/compose/ui/graphics/Color;", "getColor", "(Landroidx/compose/runtime/Composer;I)J", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DividerDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.DividerDefaults INSTANCE = null;
    private static final float Thickness = 0.0f;

    static {
            androidx.compose.material3.DividerDefaults r0 = new androidx.compose.material3.DividerDefaults
            r0.<init>()
            androidx.compose.material3.DividerDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.DividerTokens r0 = androidx.compose.material3.tokens.DividerTokens.INSTANCE
            float r0 = r0.m2838getThicknessD9Ej5fM()
            androidx.compose.material3.DividerDefaults.Thickness = r0
            return
    }

    private DividerDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final long getColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C118@4183L5:Divider.kt#uh7d8r"
            r1 = 77461041(0x49df631, float:3.7136614E-36)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.DividerDefaults.<get-color> (Divider.kt:118)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.DividerTokens r5 = androidx.compose.material3.tokens.DividerTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getThickness-D9Ej5fM  reason: not valid java name */
    public final float m1750getThicknessD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.DividerDefaults.Thickness
            return r0
    }
}
