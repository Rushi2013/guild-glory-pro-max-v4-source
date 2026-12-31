package androidx.compose.ui.graphics;
/* compiled from: ColorFilter.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B#\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/graphics/LightingColorFilter;", "Landroidx/compose/ui/graphics/ColorFilter;", "multiply", "Landroidx/compose/ui/graphics/Color;", "add", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "nativeColorFilter", "Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/NativeColorFilter;", "(JJLandroid/graphics/ColorFilter;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAdd-0d7_KjU", "()J", "J", "getMultiply-0d7_KjU", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LightingColorFilter extends androidx.compose.ui.graphics.ColorFilter {
    private final long add;
    private final long multiply;

    private LightingColorFilter(long r8, long r10) {
            r7 = this;
            android.graphics.ColorFilter r5 = androidx.compose.ui.graphics.AndroidColorFilter_androidKt.m3705actualLightingColorFilterOWjLjI(r8, r10)
            r6 = 0
            r0 = r7
            r1 = r8
            r3 = r10
            r0.<init>(r1, r3, r5, r6)
            return
    }

    private LightingColorFilter(long r1, long r3, android.graphics.ColorFilter r5) {
            r0 = this;
            r0.<init>(r5)
            r0.multiply = r1
            r0.add = r3
            return
    }

    public /* synthetic */ LightingColorFilter(long r1, long r3, android.graphics.ColorFilter r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r3, r5)
            return
    }

    public /* synthetic */ LightingColorFilter(long r1, long r3, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r3)
            return
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.LightingColorFilter
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.multiply
            androidx.compose.ui.graphics.LightingColorFilter r8 = (androidx.compose.ui.graphics.LightingColorFilter) r8
            long r5 = r8.multiply
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.add
            long r5 = r8.add
            boolean r8 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r8 != 0) goto L22
            return r2
        L22:
            return r0
    }

    /* renamed from: getAdd-0d7_KjU  reason: not valid java name */
    public final long m4067getAdd0d7_KjU() {
            r2 = this;
            long r0 = r2.add
            return r0
    }

    /* renamed from: getMultiply-0d7_KjU  reason: not valid java name */
    public final long m4068getMultiply0d7_KjU() {
            r2 = this;
            long r0 = r2.multiply
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.multiply
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.add
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LightingColorFilter(multiply="
            r0.<init>(r1)
            long r1 = r3.multiply
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", add="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.add
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
