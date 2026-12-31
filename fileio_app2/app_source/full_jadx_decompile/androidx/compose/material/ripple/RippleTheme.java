package androidx.compose.material.ripple;
/* compiled from: RippleTheme.kt */
@kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com")
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\u0015\u0010\u0002\u001a\u00020\u0003H'ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0007H'¢\u0006\u0002\u0010\bø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/material/ripple/RippleTheme;", "", "defaultColor", "Landroidx/compose/ui/graphics/Color;", "defaultColor-WaAFU9c", "(Landroidx/compose/runtime/Composer;I)J", "rippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/ripple/RippleAlpha;", "Companion", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface RippleTheme {
    public static final androidx.compose.material.ripple.RippleTheme.Companion Companion = null;

    /* compiled from: RippleTheme.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"Landroidx/compose/material/ripple/RippleTheme$Companion;", "", "()V", "defaultRippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "contentColor", "Landroidx/compose/ui/graphics/Color;", "lightTheme", "", "defaultRippleAlpha-DxMtmZc", "(JZ)Landroidx/compose/material/ripple/RippleAlpha;", "defaultRippleColor", "defaultRippleColor-5vOe2sY", "(JZ)J", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.material.ripple.RippleTheme.Companion $$INSTANCE = null;

        static {
                androidx.compose.material.ripple.RippleTheme$Companion r0 = new androidx.compose.material.ripple.RippleTheme$Companion
                r0.<init>()
                androidx.compose.material.ripple.RippleTheme.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "The default ripple alpha varies between design system versions: this function technically implements the default used by the material library, but is not used by the material3 library. To remove confusion and link the defaults more strongly to the design system library, these default values have been moved to the material and material3 libraries. For material, use MaterialRippleThemeDefaults#rippleAlpha. For material3, use MaterialRippleThemeDefaults#RippleAlpha.")
        /* renamed from: defaultRippleAlpha-DxMtmZc  reason: not valid java name */
        public final androidx.compose.material.ripple.RippleAlpha m1428defaultRippleAlphaDxMtmZc(long r3, boolean r5) {
                r2 = this;
                if (r5 == 0) goto L17
                float r3 = androidx.compose.ui.graphics.ColorKt.m3892luminance8_81llA(r3)
                double r3 = (double) r3
                r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 <= 0) goto L12
                androidx.compose.material.ripple.RippleAlpha r3 = androidx.compose.material.ripple.RippleThemeKt.access$getLightThemeHighContrastRippleAlpha$p()
                goto L1b
            L12:
                androidx.compose.material.ripple.RippleAlpha r3 = androidx.compose.material.ripple.RippleThemeKt.access$getLightThemeLowContrastRippleAlpha$p()
                goto L1b
            L17:
                androidx.compose.material.ripple.RippleAlpha r3 = androidx.compose.material.ripple.RippleThemeKt.access$getDarkThemeRippleAlpha$p()
            L1b:
                return r3
        }

        @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "The default ripple color varies between design system versions: this function technically implements the default used by the material library, but is not used by the material3 library. To remove confusion and link the defaults more strongly to the design system library, these default values have been moved to the material and material3 libraries. For material, use MaterialRippleThemeDefaults#rippleColor. For material3, use content color directly.")
        /* renamed from: defaultRippleColor-5vOe2sY  reason: not valid java name */
        public final long m1429defaultRippleColor5vOe2sY(long r5, boolean r7) {
                r4 = this;
                float r0 = androidx.compose.ui.graphics.ColorKt.m3892luminance8_81llA(r5)
                if (r7 != 0) goto L13
                double r0 = (double) r0
                r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r7 >= 0) goto L13
                androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
                long r5 = r5.m3877getWhite0d7_KjU()
            L13:
                return r5
        }
    }

    static {
            androidx.compose.material.ripple.RippleTheme$Companion r0 = androidx.compose.material.ripple.RippleTheme.Companion.$$INSTANCE
            androidx.compose.material.ripple.RippleTheme.Companion = r0
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com")
    /* renamed from: defaultColor-WaAFU9c */
    long mo1416defaultColorWaAFU9c(androidx.compose.runtime.Composer r1, int r2);

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com")
    androidx.compose.material.ripple.RippleAlpha rippleAlpha(androidx.compose.runtime.Composer r1, int r2);
}
