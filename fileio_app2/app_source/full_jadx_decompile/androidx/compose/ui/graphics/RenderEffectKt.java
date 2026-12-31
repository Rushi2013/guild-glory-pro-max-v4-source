package androidx.compose.ui.graphics;
/* compiled from: RenderEffect.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a,\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"BlurEffect", "Landroidx/compose/ui/graphics/BlurEffect;", "radiusX", "", "radiusY", "edgeTreatment", "Landroidx/compose/ui/graphics/TileMode;", "BlurEffect-3YTHUZs", "(FFI)Landroidx/compose/ui/graphics/BlurEffect;", "OffsetEffect", "Landroidx/compose/ui/graphics/OffsetEffect;", "offsetX", "offsetY", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RenderEffectKt {
    /* renamed from: BlurEffect-3YTHUZs  reason: not valid java name */
    public static final androidx.compose.ui.graphics.BlurEffect m4148BlurEffect3YTHUZs(float r7, float r8, int r9) {
            androidx.compose.ui.graphics.BlurEffect r6 = new androidx.compose.ui.graphics.BlurEffect
            r1 = 0
            r5 = 0
            r0 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    /* renamed from: BlurEffect-3YTHUZs$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.graphics.BlurEffect m4149BlurEffect3YTHUZs$default(float r0, float r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 4
            if (r3 == 0) goto La
            androidx.compose.ui.graphics.TileMode$Companion r2 = androidx.compose.ui.graphics.TileMode.Companion
            int r2 = r2.m4213getClamp3opZhB0()
        La:
            androidx.compose.ui.graphics.BlurEffect r0 = m4148BlurEffect3YTHUZs(r0, r1, r2)
            return r0
    }

    public static final androidx.compose.ui.graphics.OffsetEffect OffsetEffect(float r2, float r3) {
            androidx.compose.ui.graphics.OffsetEffect r0 = new androidx.compose.ui.graphics.OffsetEffect
            r1 = 0
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r3)
            r0.<init>(r1, r2, r1)
            return r0
    }
}
