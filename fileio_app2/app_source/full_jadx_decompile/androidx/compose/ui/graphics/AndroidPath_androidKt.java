package androidx.compose.ui.graphics;
/* compiled from: AndroidPath.android.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\r\u0010\u0006\u001a\u00020\u0007*\u00020\u0001H\u0086\b\u001a\n\u0010\b\u001a\u00020\u0001*\u00020\u0007\u001a\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Path", "Landroidx/compose/ui/graphics/Path;", "throwIllegalStateException", "", "message", "", "asAndroidPath", "Landroid/graphics/Path;", "asComposePath", "toPlatformPathDirection", "Landroid/graphics/Path$Direction;", "Landroidx/compose/ui/graphics/Path$Direction;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPath_androidKt {

    /* compiled from: AndroidPath.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.graphics.Path$Direction[] r0 = androidx.compose.ui.graphics.Path.Direction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.graphics.Path$Direction r1 = androidx.compose.ui.graphics.Path.Direction.CounterClockwise     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.graphics.Path$Direction r1 = androidx.compose.ui.graphics.Path.Direction.Clockwise     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.graphics.AndroidPath_androidKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final androidx.compose.ui.graphics.Path Path() {
            androidx.compose.ui.graphics.AndroidPath r0 = new androidx.compose.ui.graphics.AndroidPath
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2, r1)
            androidx.compose.ui.graphics.Path r0 = (androidx.compose.ui.graphics.Path) r0
            return r0
    }

    public static final /* synthetic */ android.graphics.Path.Direction access$toPlatformPathDirection(androidx.compose.ui.graphics.Path.Direction r0) {
            android.graphics.Path$Direction r0 = toPlatformPathDirection(r0)
            return r0
    }

    public static final android.graphics.Path asAndroidPath(androidx.compose.ui.graphics.Path r1) {
            boolean r0 = r1 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r0 == 0) goto Lb
            androidx.compose.ui.graphics.AndroidPath r1 = (androidx.compose.ui.graphics.AndroidPath) r1
            android.graphics.Path r1 = r1.getInternalPath()
            return r1
        Lb:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Unable to obtain android.graphics.Path"
            r1.<init>(r0)
            throw r1
    }

    public static final androidx.compose.ui.graphics.Path asComposePath(android.graphics.Path r1) {
            androidx.compose.ui.graphics.AndroidPath r0 = new androidx.compose.ui.graphics.AndroidPath
            r0.<init>(r1)
            androidx.compose.ui.graphics.Path r0 = (androidx.compose.ui.graphics.Path) r0
            return r0
    }

    public static final void throwIllegalStateException(java.lang.String r1) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }

    private static final android.graphics.Path.Direction toPlatformPathDirection(androidx.compose.ui.graphics.Path.Direction r1) {
            int[] r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L17
            r0 = 2
            if (r1 != r0) goto L11
            android.graphics.Path$Direction r1 = android.graphics.Path.Direction.CW
            goto L19
        L11:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L17:
            android.graphics.Path$Direction r1 = android.graphics.Path.Direction.CCW
        L19:
            return r1
    }
}
