package androidx.compose.ui.graphics;
/* compiled from: PathEffect.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/graphics/PathEffect;", "", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface PathEffect {
    public static final androidx.compose.ui.graphics.PathEffect.Companion Companion = null;

    /* compiled from: PathEffect.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\tJ0\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/graphics/PathEffect$Companion;", "", "()V", "chainPathEffect", "Landroidx/compose/ui/graphics/PathEffect;", "outer", "inner", "cornerPathEffect", "radius", "", "dashPathEffect", "intervals", "", "phase", "stampedPathEffect", "shape", "Landroidx/compose/ui/graphics/Path;", "advance", "style", "Landroidx/compose/ui/graphics/StampedPathEffectStyle;", "stampedPathEffect-7aD1DOk", "(Landroidx/compose/ui/graphics/Path;FFI)Landroidx/compose/ui/graphics/PathEffect;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.graphics.PathEffect.Companion $$INSTANCE = null;

        static {
                androidx.compose.ui.graphics.PathEffect$Companion r0 = new androidx.compose.ui.graphics.PathEffect$Companion
                r0.<init>()
                androidx.compose.ui.graphics.PathEffect.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ androidx.compose.ui.graphics.PathEffect dashPathEffect$default(androidx.compose.ui.graphics.PathEffect.Companion r0, float[] r1, float r2, int r3, java.lang.Object r4) {
                r3 = r3 & 2
                if (r3 == 0) goto L5
                r2 = 0
            L5:
                androidx.compose.ui.graphics.PathEffect r0 = r0.dashPathEffect(r1, r2)
                return r0
        }

        public final androidx.compose.ui.graphics.PathEffect chainPathEffect(androidx.compose.ui.graphics.PathEffect r1, androidx.compose.ui.graphics.PathEffect r2) {
                r0 = this;
                androidx.compose.ui.graphics.PathEffect r1 = androidx.compose.ui.graphics.AndroidPathEffect_androidKt.actualChainPathEffect(r1, r2)
                return r1
        }

        public final androidx.compose.ui.graphics.PathEffect cornerPathEffect(float r1) {
                r0 = this;
                androidx.compose.ui.graphics.PathEffect r1 = androidx.compose.ui.graphics.AndroidPathEffect_androidKt.actualCornerPathEffect(r1)
                return r1
        }

        public final androidx.compose.ui.graphics.PathEffect dashPathEffect(float[] r1, float r2) {
                r0 = this;
                androidx.compose.ui.graphics.PathEffect r1 = androidx.compose.ui.graphics.AndroidPathEffect_androidKt.actualDashPathEffect(r1, r2)
                return r1
        }

        /* renamed from: stampedPathEffect-7aD1DOk  reason: not valid java name */
        public final androidx.compose.ui.graphics.PathEffect m4114stampedPathEffect7aD1DOk(androidx.compose.ui.graphics.Path r1, float r2, float r3, int r4) {
                r0 = this;
                androidx.compose.ui.graphics.PathEffect r1 = androidx.compose.ui.graphics.AndroidPathEffect_androidKt.m3736actualStampedPathEffect7aD1DOk(r1, r2, r3, r4)
                return r1
        }
    }

    static {
            androidx.compose.ui.graphics.PathEffect$Companion r0 = androidx.compose.ui.graphics.PathEffect.Companion.$$INSTANCE
            androidx.compose.ui.graphics.PathEffect.Companion = r0
            return
    }
}
