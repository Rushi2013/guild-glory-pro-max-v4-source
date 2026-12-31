package androidx.compose.material3.tokens;
/* compiled from: BottomAppBarTokens.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0019\u0010\f\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/tokens/BottomAppBarTokens;", "", "()V", "ContainerColor", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "getContainerColor", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ContainerElevation", "Landroidx/compose/ui/unit/Dp;", "getContainerElevation-D9Ej5fM", "()F", "F", "ContainerHeight", "getContainerHeight-D9Ej5fM", "ContainerShape", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "getContainerShape", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BottomAppBarTokens {
    public static final int $stable = 0;
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens ContainerColor = null;
    private static final float ContainerElevation = 0.0f;
    private static final float ContainerHeight = 0.0f;
    private static final androidx.compose.material3.tokens.ShapeKeyTokens ContainerShape = null;
    public static final androidx.compose.material3.tokens.BottomAppBarTokens INSTANCE = null;

    static {
            androidx.compose.material3.tokens.BottomAppBarTokens r0 = new androidx.compose.material3.tokens.BottomAppBarTokens
            r0.<init>()
            androidx.compose.material3.tokens.BottomAppBarTokens.INSTANCE = r0
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r0 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainer
            androidx.compose.material3.tokens.BottomAppBarTokens.ContainerColor = r0
            androidx.compose.material3.tokens.ElevationTokens r0 = androidx.compose.material3.tokens.ElevationTokens.INSTANCE
            float r0 = r0.m2855getLevel2D9Ej5fM()
            androidx.compose.material3.tokens.BottomAppBarTokens.ContainerElevation = r0
            r0 = 4635329916471083008(0x4054000000000000, double:80.0)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.tokens.BottomAppBarTokens.ContainerHeight = r0
            androidx.compose.material3.tokens.ShapeKeyTokens r0 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerNone
            androidx.compose.material3.tokens.BottomAppBarTokens.ContainerShape = r0
            return
    }

    private BottomAppBarTokens() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.tokens.ColorSchemeKeyTokens getContainerColor() {
            r1 = this;
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r0 = androidx.compose.material3.tokens.BottomAppBarTokens.ContainerColor
            return r0
    }

    /* renamed from: getContainerElevation-D9Ej5fM  reason: not valid java name */
    public final float m2696getContainerElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.tokens.BottomAppBarTokens.ContainerElevation
            return r0
    }

    /* renamed from: getContainerHeight-D9Ej5fM  reason: not valid java name */
    public final float m2697getContainerHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.tokens.BottomAppBarTokens.ContainerHeight
            return r0
    }

    public final androidx.compose.material3.tokens.ShapeKeyTokens getContainerShape() {
            r1 = this;
            androidx.compose.material3.tokens.ShapeKeyTokens r0 = androidx.compose.material3.tokens.BottomAppBarTokens.ContainerShape
            return r0
    }
}
