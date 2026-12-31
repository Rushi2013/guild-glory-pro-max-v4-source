package androidx.compose.ui.graphics;
/* compiled from: AndroidVertexMode.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0005"}, d2 = {"toAndroidVertexMode", "Landroid/graphics/Canvas$VertexMode;", "Landroidx/compose/ui/graphics/VertexMode;", "toAndroidVertexMode-JOOmi9M", "(I)Landroid/graphics/Canvas$VertexMode;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidVertexMode_androidKt {
    /* renamed from: toAndroidVertexMode-JOOmi9M  reason: not valid java name */
    public static final android.graphics.Canvas.VertexMode m3746toAndroidVertexModeJOOmi9M(int r1) {
            androidx.compose.ui.graphics.VertexMode$Companion r0 = androidx.compose.ui.graphics.VertexMode.Companion
            int r0 = r0.m4241getTrianglesc2xauaI()
            boolean r0 = androidx.compose.ui.graphics.VertexMode.m4235equalsimpl0(r1, r0)
            if (r0 == 0) goto Lf
            android.graphics.Canvas$VertexMode r1 = android.graphics.Canvas.VertexMode.TRIANGLES
            goto L2f
        Lf:
            androidx.compose.ui.graphics.VertexMode$Companion r0 = androidx.compose.ui.graphics.VertexMode.Companion
            int r0 = r0.m4240getTriangleStripc2xauaI()
            boolean r0 = androidx.compose.ui.graphics.VertexMode.m4235equalsimpl0(r1, r0)
            if (r0 == 0) goto L1e
            android.graphics.Canvas$VertexMode r1 = android.graphics.Canvas.VertexMode.TRIANGLE_STRIP
            goto L2f
        L1e:
            androidx.compose.ui.graphics.VertexMode$Companion r0 = androidx.compose.ui.graphics.VertexMode.Companion
            int r0 = r0.m4239getTriangleFanc2xauaI()
            boolean r1 = androidx.compose.ui.graphics.VertexMode.m4235equalsimpl0(r1, r0)
            if (r1 == 0) goto L2d
            android.graphics.Canvas$VertexMode r1 = android.graphics.Canvas.VertexMode.TRIANGLE_FAN
            goto L2f
        L2d:
            android.graphics.Canvas$VertexMode r1 = android.graphics.Canvas.VertexMode.TRIANGLES
        L2f:
            return r1
    }
}
