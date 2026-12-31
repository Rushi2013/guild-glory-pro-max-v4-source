package androidx.compose.ui.graphics;
/* compiled from: AndroidTileMode.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u0004H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0007\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/TileModeVerificationHelper;", "", "()V", "getComposeTileModeDecal", "Landroidx/compose/ui/graphics/TileMode;", "getComposeTileModeDecal-3opZhB0", "()I", "getFrameworkTileModeDecal", "Landroid/graphics/Shader$TileMode;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TileModeVerificationHelper {
    public static final androidx.compose.ui.graphics.TileModeVerificationHelper INSTANCE = null;

    static {
            androidx.compose.ui.graphics.TileModeVerificationHelper r0 = new androidx.compose.ui.graphics.TileModeVerificationHelper
            r0.<init>()
            androidx.compose.ui.graphics.TileModeVerificationHelper.INSTANCE = r0
            return
    }

    private TileModeVerificationHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: getComposeTileModeDecal-3opZhB0  reason: not valid java name */
    public final int m4217getComposeTileModeDecal3opZhB0() {
            r1 = this;
            androidx.compose.ui.graphics.TileMode$Companion r0 = androidx.compose.ui.graphics.TileMode.Companion
            int r0 = r0.m4214getDecal3opZhB0()
            return r0
    }

    public final android.graphics.Shader.TileMode getFrameworkTileModeDecal() {
            r1 = this;
            android.graphics.Shader$TileMode r0 = android.graphics.Shader.TileMode.DECAL
            return r0
    }
}
