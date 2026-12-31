package androidx.compose.ui.graphics;
/* compiled from: AndroidTileMode.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0002*\u00020\u0006¢\u0006\u0002\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, d2 = {"isSupported", "", "Landroidx/compose/ui/graphics/TileMode;", "isSupported-0vamqd0", "(I)Z", "toAndroidTileMode", "Landroid/graphics/Shader$TileMode;", "toAndroidTileMode-0vamqd0", "(I)Landroid/graphics/Shader$TileMode;", "toComposeTileMode", "(Landroid/graphics/Shader$TileMode;)I", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidTileMode_androidKt {

    /* compiled from: AndroidTileMode.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                android.graphics.Shader$TileMode[] r0 = android.graphics.Shader.TileMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.MIRROR     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.REPEAT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.graphics.AndroidTileMode_androidKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* renamed from: isSupported-0vamqd0  reason: not valid java name */
    public static final boolean m3744isSupported0vamqd0(int r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 >= r1) goto L15
            androidx.compose.ui.graphics.TileMode$Companion r0 = androidx.compose.ui.graphics.TileMode.Companion
            int r0 = r0.m4214getDecal3opZhB0()
            boolean r2 = androidx.compose.ui.graphics.TileMode.m4209equalsimpl0(r2, r0)
            if (r2 != 0) goto L13
            goto L15
        L13:
            r2 = 0
            goto L16
        L15:
            r2 = 1
        L16:
            return r2
    }

    /* renamed from: toAndroidTileMode-0vamqd0  reason: not valid java name */
    public static final android.graphics.Shader.TileMode m3745toAndroidTileMode0vamqd0(int r1) {
            androidx.compose.ui.graphics.TileMode$Companion r0 = androidx.compose.ui.graphics.TileMode.Companion
            int r0 = r0.m4213getClamp3opZhB0()
            boolean r0 = androidx.compose.ui.graphics.TileMode.m4209equalsimpl0(r1, r0)
            if (r0 == 0) goto Lf
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
            goto L4b
        Lf:
            androidx.compose.ui.graphics.TileMode$Companion r0 = androidx.compose.ui.graphics.TileMode.Companion
            int r0 = r0.m4216getRepeated3opZhB0()
            boolean r0 = androidx.compose.ui.graphics.TileMode.m4209equalsimpl0(r1, r0)
            if (r0 == 0) goto L1e
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.REPEAT
            goto L4b
        L1e:
            androidx.compose.ui.graphics.TileMode$Companion r0 = androidx.compose.ui.graphics.TileMode.Companion
            int r0 = r0.m4215getMirror3opZhB0()
            boolean r0 = androidx.compose.ui.graphics.TileMode.m4209equalsimpl0(r1, r0)
            if (r0 == 0) goto L2d
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.MIRROR
            goto L4b
        L2d:
            androidx.compose.ui.graphics.TileMode$Companion r0 = androidx.compose.ui.graphics.TileMode.Companion
            int r0 = r0.m4214getDecal3opZhB0()
            boolean r1 = androidx.compose.ui.graphics.TileMode.m4209equalsimpl0(r1, r0)
            if (r1 == 0) goto L49
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r1 < r0) goto L46
            androidx.compose.ui.graphics.TileModeVerificationHelper r1 = androidx.compose.ui.graphics.TileModeVerificationHelper.INSTANCE
            android.graphics.Shader$TileMode r1 = r1.getFrameworkTileModeDecal()
            goto L4b
        L46:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
            goto L4b
        L49:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
        L4b:
            return r1
    }

    public static final int toComposeTileMode(android.graphics.Shader.TileMode r2) {
            int[] r0 = androidx.compose.ui.graphics.AndroidTileMode_androidKt.WhenMappings.$EnumSwitchMapping$0
            int r1 = r2.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L37
            r1 = 2
            if (r0 == r1) goto L30
            r1 = 3
            if (r0 == r1) goto L29
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L22
            android.graphics.Shader$TileMode r0 = android.graphics.Shader.TileMode.DECAL
            if (r2 != r0) goto L22
            androidx.compose.ui.graphics.TileModeVerificationHelper r2 = androidx.compose.ui.graphics.TileModeVerificationHelper.INSTANCE
            int r2 = r2.m4217getComposeTileModeDecal3opZhB0()
            goto L3d
        L22:
            androidx.compose.ui.graphics.TileMode$Companion r2 = androidx.compose.ui.graphics.TileMode.Companion
            int r2 = r2.m4213getClamp3opZhB0()
            goto L3d
        L29:
            androidx.compose.ui.graphics.TileMode$Companion r2 = androidx.compose.ui.graphics.TileMode.Companion
            int r2 = r2.m4216getRepeated3opZhB0()
            goto L3d
        L30:
            androidx.compose.ui.graphics.TileMode$Companion r2 = androidx.compose.ui.graphics.TileMode.Companion
            int r2 = r2.m4215getMirror3opZhB0()
            goto L3d
        L37:
            androidx.compose.ui.graphics.TileMode$Companion r2 = androidx.compose.ui.graphics.TileMode.Companion
            int r2 = r2.m4213getClamp3opZhB0()
        L3d:
            return r2
    }
}
