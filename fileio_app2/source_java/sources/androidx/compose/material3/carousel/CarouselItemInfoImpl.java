package androidx.compose.material3.carousel;
/* compiled from: CarouselState.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R+\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R+\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0011R+\u0010 \u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u0017\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\u0015¨\u0006$"}, d2 = {"Landroidx/compose/material3/carousel/CarouselItemInfoImpl;", "Landroidx/compose/material3/carousel/CarouselItemInfo;", "()V", "maskRect", "Landroidx/compose/ui/geometry/Rect;", "getMaskRect", "()Landroidx/compose/ui/geometry/Rect;", "<set-?>", "maskRectState", "getMaskRectState", "setMaskRectState", "(Landroidx/compose/ui/geometry/Rect;)V", "maskRectState$delegate", "Landroidx/compose/runtime/MutableState;", "maxSize", "", "getMaxSize", "()F", "maxSizeState", "getMaxSizeState", "setMaxSizeState", "(F)V", "maxSizeState$delegate", "Landroidx/compose/runtime/MutableFloatState;", "minSize", "getMinSize", "minSizeState", "getMinSizeState", "setMinSizeState", "minSizeState$delegate", "size", "getSize", "sizeState", "getSizeState", "setSizeState", "sizeState$delegate", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CarouselItemInfoImpl implements androidx.compose.material3.carousel.CarouselItemInfo {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState maskRectState$delegate;
    private final androidx.compose.runtime.MutableFloatState maxSizeState$delegate;
    private final androidx.compose.runtime.MutableFloatState minSizeState$delegate;
    private final androidx.compose.runtime.MutableFloatState sizeState$delegate;

    static {
            return
    }

    public CarouselItemInfoImpl() {
            r3 = this;
            r3.<init>()
            r0 = 0
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r0)
            r3.sizeState$delegate = r1
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r0)
            r3.minSizeState$delegate = r1
            androidx.compose.runtime.MutableFloatState r0 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r0)
            r3.maxSizeState$delegate = r0
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
            r1 = 0
            r2 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r1)
            r3.maskRectState$delegate = r0
            return
    }

    @Override // androidx.compose.material3.carousel.CarouselItemInfo
    public androidx.compose.ui.geometry.Rect getMaskRect() {
            r1 = this;
            androidx.compose.ui.geometry.Rect r0 = r1.getMaskRectState()
            return r0
    }

    public final androidx.compose.ui.geometry.Rect getMaskRectState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.maskRectState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Rect r0 = (androidx.compose.ui.geometry.Rect) r0
            return r0
    }

    @Override // androidx.compose.material3.carousel.CarouselItemInfo
    public float getMaxSize() {
            r1 = this;
            float r0 = r1.getMaxSizeState()
            return r0
    }

    public final float getMaxSizeState() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.maxSizeState$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    @Override // androidx.compose.material3.carousel.CarouselItemInfo
    public float getMinSize() {
            r1 = this;
            float r0 = r1.getMinSizeState()
            return r0
    }

    public final float getMinSizeState() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.minSizeState$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    @Override // androidx.compose.material3.carousel.CarouselItemInfo
    public float getSize() {
            r1 = this;
            float r0 = r1.getSizeState()
            return r0
    }

    public final float getSizeState() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.sizeState$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final void setMaskRectState(androidx.compose.ui.geometry.Rect r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.maskRectState$delegate
            r0.setValue(r2)
            return
    }

    public final void setMaxSizeState(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.maxSizeState$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void setMinSizeState(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.minSizeState$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void setSizeState(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.sizeState$delegate
            r0.setFloatValue(r2)
            return
    }
}
