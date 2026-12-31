package androidx.compose.ui.graphics;
/* compiled from: Shadow.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"lerp", "Landroidx/compose/ui/graphics/Shadow;", "start", "stop", "fraction", "", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ShadowKt {
    public static final androidx.compose.ui.graphics.Shadow lerp(androidx.compose.ui.graphics.Shadow r8, androidx.compose.ui.graphics.Shadow r9, float r10) {
            androidx.compose.ui.graphics.Shadow r7 = new androidx.compose.ui.graphics.Shadow
            long r0 = r8.m4165getColor0d7_KjU()
            long r2 = r9.m4165getColor0d7_KjU()
            long r1 = androidx.compose.ui.graphics.ColorKt.m3891lerpjxsXWHM(r0, r2, r10)
            long r3 = r8.m4166getOffsetF1C5BW0()
            long r5 = r9.m4166getOffsetF1C5BW0()
            long r3 = androidx.compose.ui.geometry.OffsetKt.m3622lerpWko1d7g(r3, r5, r10)
            float r8 = r8.getBlurRadius()
            float r9 = r9.getBlurRadius()
            float r5 = androidx.compose.ui.util.MathHelpersKt.lerp(r8, r9, r10)
            r6 = 0
            r0 = r7
            r0.<init>(r1, r3, r5, r6)
            return r7
    }
}
