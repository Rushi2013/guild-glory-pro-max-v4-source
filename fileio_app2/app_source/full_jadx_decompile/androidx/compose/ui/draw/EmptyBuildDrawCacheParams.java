package androidx.compose.ui.draw;
/* compiled from: DrawModifier.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u00020\fX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/draw/EmptyBuildDrawCacheParams;", "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "()V", "density", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "()J", "J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class EmptyBuildDrawCacheParams implements androidx.compose.ui.draw.BuildDrawCacheParams {
    public static final androidx.compose.ui.draw.EmptyBuildDrawCacheParams INSTANCE = null;
    private static final androidx.compose.ui.unit.Density density = null;
    private static final androidx.compose.ui.unit.LayoutDirection layoutDirection = null;
    private static final long size = 0;

    static {
            androidx.compose.ui.draw.EmptyBuildDrawCacheParams r0 = new androidx.compose.ui.draw.EmptyBuildDrawCacheParams
            r0.<init>()
            androidx.compose.ui.draw.EmptyBuildDrawCacheParams.INSTANCE = r0
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3676getUnspecifiedNHjbRc()
            androidx.compose.ui.draw.EmptyBuildDrawCacheParams.size = r0
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            androidx.compose.ui.draw.EmptyBuildDrawCacheParams.layoutDirection = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            androidx.compose.ui.unit.Density r0 = androidx.compose.ui.unit.DensityKt.Density(r0, r0)
            androidx.compose.ui.draw.EmptyBuildDrawCacheParams.density = r0
            return
    }

    private EmptyBuildDrawCacheParams() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = androidx.compose.ui.draw.EmptyBuildDrawCacheParams.density
            return r0
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.draw.EmptyBuildDrawCacheParams.layoutDirection
            return r0
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    /* renamed from: getSize-NH-jbRc */
    public long mo3487getSizeNHjbRc() {
            r2 = this;
            long r0 = androidx.compose.ui.draw.EmptyBuildDrawCacheParams.size
            return r0
    }
}
