package androidx.compose.ui.graphics;
/* compiled from: ColorFilter.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0013\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/ColorFilter;", "", "nativeColorFilter", "Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/NativeColorFilter;", "(Landroid/graphics/ColorFilter;)V", "getNativeColorFilter$ui_graphics_release", "()Landroid/graphics/ColorFilter;", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class ColorFilter {
    public static final androidx.compose.ui.graphics.ColorFilter.Companion Companion = null;
    private final android.graphics.ColorFilter nativeColorFilter;

    /* compiled from: ColorFilter.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ$\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/ColorFilter$Companion;", "", "()V", "colorMatrix", "Landroidx/compose/ui/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/ColorMatrix;", "colorMatrix-jHG-Opc", "([F)Landroidx/compose/ui/graphics/ColorFilter;", "lighting", "multiply", "Landroidx/compose/ui/graphics/Color;", "add", "lighting--OWjLjI", "(JJ)Landroidx/compose/ui/graphics/ColorFilter;", "tint", "color", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "tint-xETnrds", "(JI)Landroidx/compose/ui/graphics/ColorFilter;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: tint-xETnrds$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.ColorFilter m3881tintxETnrds$default(androidx.compose.ui.graphics.ColorFilter.Companion r0, long r1, int r3, int r4, java.lang.Object r5) {
                r4 = r4 & 2
                if (r4 == 0) goto La
                androidx.compose.ui.graphics.BlendMode$Companion r3 = androidx.compose.ui.graphics.BlendMode.Companion
                int r3 = r3.m3780getSrcIn0nO6VwU()
            La:
                androidx.compose.ui.graphics.ColorFilter r0 = r0.m3884tintxETnrds(r1, r3)
                return r0
        }

        /* renamed from: colorMatrix-jHG-Opc  reason: not valid java name */
        public final androidx.compose.ui.graphics.ColorFilter m3882colorMatrixjHGOpc(float[] r3) {
                r2 = this;
                androidx.compose.ui.graphics.ColorMatrixColorFilter r0 = new androidx.compose.ui.graphics.ColorMatrixColorFilter
                r1 = 0
                r0.<init>(r3, r1)
                androidx.compose.ui.graphics.ColorFilter r0 = (androidx.compose.ui.graphics.ColorFilter) r0
                return r0
        }

        /* renamed from: lighting--OWjLjI  reason: not valid java name */
        public final androidx.compose.ui.graphics.ColorFilter m3883lightingOWjLjI(long r8, long r10) {
                r7 = this;
                androidx.compose.ui.graphics.LightingColorFilter r6 = new androidx.compose.ui.graphics.LightingColorFilter
                r5 = 0
                r0 = r6
                r1 = r8
                r3 = r10
                r0.<init>(r1, r3, r5)
                androidx.compose.ui.graphics.ColorFilter r6 = (androidx.compose.ui.graphics.ColorFilter) r6
                return r6
        }

        /* renamed from: tint-xETnrds  reason: not valid java name */
        public final androidx.compose.ui.graphics.ColorFilter m3884tintxETnrds(long r3, int r5) {
                r2 = this;
                androidx.compose.ui.graphics.BlendModeColorFilter r0 = new androidx.compose.ui.graphics.BlendModeColorFilter
                r1 = 0
                r0.<init>(r3, r5, r1)
                androidx.compose.ui.graphics.ColorFilter r0 = (androidx.compose.ui.graphics.ColorFilter) r0
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.ColorFilter$Companion r0 = new androidx.compose.ui.graphics.ColorFilter$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.ColorFilter.Companion = r0
            return
    }

    public ColorFilter(android.graphics.ColorFilter r1) {
            r0 = this;
            r0.<init>()
            r0.nativeColorFilter = r1
            return
    }

    public final android.graphics.ColorFilter getNativeColorFilter$ui_graphics_release() {
            r1 = this;
            android.graphics.ColorFilter r0 = r1.nativeColorFilter
            return r0
    }
}
