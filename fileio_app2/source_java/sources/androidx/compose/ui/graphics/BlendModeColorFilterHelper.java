package androidx.compose.ui.graphics;
/* compiled from: AndroidColorFilter.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/graphics/BlendModeColorFilterHelper;", "", "()V", "BlendModeColorFilter", "Landroid/graphics/BlendModeColorFilter;", "color", "Landroidx/compose/ui/graphics/Color;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "BlendModeColorFilter-xETnrds", "(JI)Landroid/graphics/BlendModeColorFilter;", "createBlendModeColorFilter", "Landroidx/compose/ui/graphics/BlendModeColorFilter;", "androidBlendModeColorFilter", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BlendModeColorFilterHelper {
    public static final androidx.compose.ui.graphics.BlendModeColorFilterHelper INSTANCE = null;

    static {
            androidx.compose.ui.graphics.BlendModeColorFilterHelper r0 = new androidx.compose.ui.graphics.BlendModeColorFilterHelper
            r0.<init>()
            androidx.compose.ui.graphics.BlendModeColorFilterHelper.INSTANCE = r0
            return
    }

    private BlendModeColorFilterHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: BlendModeColorFilter-xETnrds  reason: not valid java name */
    public final android.graphics.BlendModeColorFilter m3786BlendModeColorFilterxETnrds(long r2, int r4) {
            r1 = this;
            android.graphics.BlendModeColorFilter r0 = new android.graphics.BlendModeColorFilter
            int r2 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r2)
            android.graphics.BlendMode r3 = androidx.compose.ui.graphics.AndroidBlendMode_androidKt.m3691toAndroidBlendModes9anfk8(r4)
            r0.<init>(r2, r3)
            return r0
    }

    public final androidx.compose.ui.graphics.BlendModeColorFilter createBlendModeColorFilter(android.graphics.BlendModeColorFilter r8) {
            r7 = this;
            androidx.compose.ui.graphics.BlendModeColorFilter r6 = new androidx.compose.ui.graphics.BlendModeColorFilter
            int r0 = r8.getColor()
            long r1 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            android.graphics.BlendMode r0 = r8.getMode()
            int r3 = androidx.compose.ui.graphics.AndroidBlendMode_androidKt.toComposeBlendMode(r0)
            r4 = r8
            android.graphics.ColorFilter r4 = (android.graphics.ColorFilter) r4
            r5 = 0
            r0 = r6
            r0.<init>(r1, r3, r4, r5)
            return r6
    }
}
