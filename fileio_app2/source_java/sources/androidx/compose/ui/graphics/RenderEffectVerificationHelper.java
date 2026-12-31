package androidx.compose.ui.graphics;
/* compiled from: AndroidRenderEffect.android.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ$\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/graphics/RenderEffectVerificationHelper;", "", "()V", "createBlurEffect", "Landroid/graphics/RenderEffect;", "inputRenderEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "radiusX", "", "radiusY", "edgeTreatment", "Landroidx/compose/ui/graphics/TileMode;", "createBlurEffect-8A-3gB4", "(Landroidx/compose/ui/graphics/RenderEffect;FFI)Landroid/graphics/RenderEffect;", "createOffsetEffect", "offset", "Landroidx/compose/ui/geometry/Offset;", "createOffsetEffect-Uv8p0NA", "(Landroidx/compose/ui/graphics/RenderEffect;J)Landroid/graphics/RenderEffect;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class RenderEffectVerificationHelper {
    public static final androidx.compose.ui.graphics.RenderEffectVerificationHelper INSTANCE = null;

    static {
            androidx.compose.ui.graphics.RenderEffectVerificationHelper r0 = new androidx.compose.ui.graphics.RenderEffectVerificationHelper
            r0.<init>()
            androidx.compose.ui.graphics.RenderEffectVerificationHelper.INSTANCE = r0
            return
    }

    private RenderEffectVerificationHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: createBlurEffect-8A-3gB4  reason: not valid java name */
    public final android.graphics.RenderEffect m4150createBlurEffect8A3gB4(androidx.compose.ui.graphics.RenderEffect r1, float r2, float r3, int r4) {
            r0 = this;
            if (r1 != 0) goto Lb
            android.graphics.Shader$TileMode r1 = androidx.compose.ui.graphics.AndroidTileMode_androidKt.m3745toAndroidTileMode0vamqd0(r4)
            android.graphics.RenderEffect r1 = android.graphics.RenderEffect.createBlurEffect(r2, r3, r1)
            goto L17
        Lb:
            android.graphics.RenderEffect r1 = r1.asAndroidRenderEffect()
            android.graphics.Shader$TileMode r4 = androidx.compose.ui.graphics.AndroidTileMode_androidKt.m3745toAndroidTileMode0vamqd0(r4)
            android.graphics.RenderEffect r1 = android.graphics.RenderEffect.createBlurEffect(r2, r3, r1, r4)
        L17:
            return r1
    }

    /* renamed from: createOffsetEffect-Uv8p0NA  reason: not valid java name */
    public final android.graphics.RenderEffect m4151createOffsetEffectUv8p0NA(androidx.compose.ui.graphics.RenderEffect r2, long r3) {
            r1 = this;
            if (r2 != 0) goto Lf
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            android.graphics.RenderEffect r2 = android.graphics.RenderEffect.createOffsetEffect(r2, r3)
            goto L1f
        Lf:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            android.graphics.RenderEffect r2 = r2.asAndroidRenderEffect()
            android.graphics.RenderEffect r2 = android.graphics.RenderEffect.createOffsetEffect(r0, r3, r2)
        L1f:
            return r2
    }
}
