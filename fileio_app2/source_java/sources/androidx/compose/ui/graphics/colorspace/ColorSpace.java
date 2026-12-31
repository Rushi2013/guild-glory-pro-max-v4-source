package androidx.compose.ui.graphics.colorspace;
/* compiled from: ColorSpace.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 72\u00020\u0001:\u00017B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0007J\u0012\u0010\u0019\u001a\u00020\u001a2\b\b\u0001\u0010\u001f\u001a\u00020\u001aH'J\u0012\u0010 \u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020\bH&J\u0012\u0010\"\u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020\bH&J\b\u0010#\u001a\u00020\bH\u0016J\b\u0010$\u001a\u00020\u0003H\u0016J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001cH\u0010¢\u0006\u0002\b*J \u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u001cH\u0007J\u0012\u0010+\u001a\u00020\u001a2\b\b\u0001\u0010\u001f\u001a\u00020\u001aH'J%\u0010/\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001cH\u0010¢\u0006\u0002\b0J=\u00101\u001a\u0002022\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001c2\u0006\u00104\u001a\u00020\u0000H\u0010ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b5\u00106R\u0011\u0010\n\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "", "name", "", "model", "Landroidx/compose/ui/graphics/colorspace/ColorModel;", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "id", "", "(Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V", "componentCount", "getComponentCount", "()I", "getId$ui_graphics_release", "isSrgb", "", "()Z", "isWideGamut", "getModel-xdoWZVw", "()J", "J", "getName", "()Ljava/lang/String;", "equals", "other", "fromXyz", "", "x", "", "y", "z", "v", "getMaxValue", "component", "getMinValue", "hashCode", "toString", "toXy", "", "v0", "v1", "v2", "toXy$ui_graphics_release", "toXyz", "r", "g", "b", "toZ", "toZ$ui_graphics_release", "xyzaToColor", "Landroidx/compose/ui/graphics/Color;", "a", "colorSpace", "xyzaToColor-JlNiLsg$ui_graphics_release", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class ColorSpace {
    public static final androidx.compose.ui.graphics.colorspace.ColorSpace.Companion Companion = null;
    public static final int MaxId = 63;
    public static final int MinId = -1;
    private final int id;
    private final long model;
    private final java.lang.String name;

    /* compiled from: ColorSpace.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/ColorSpace$Companion;", "", "()V", "MaxId", "", "MinId", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
    }

    static {
            androidx.compose.ui.graphics.colorspace.ColorSpace$Companion r0 = new androidx.compose.ui.graphics.colorspace.ColorSpace$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.colorspace.ColorSpace.Companion = r0
            return
    }

    private ColorSpace(java.lang.String r7, long r8) {
            r6 = this;
            r4 = -1
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r4, r5)
            return
    }

    private ColorSpace(java.lang.String r1, long r2, int r4) {
            r0 = this;
            r0.<init>()
            r0.name = r1
            r0.model = r2
            r0.id = r4
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 == 0) goto L21
            r1 = -1
            if (r4 < r1) goto L19
            r1 = 63
            if (r4 > r1) goto L19
            return
        L19:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The id must be between -1 and 63"
            r1.<init>(r2)
            throw r1
        L21:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The name of a color space cannot be null and must contain at least 1 character"
            r1.<init>(r2)
            throw r1
    }

    public /* synthetic */ ColorSpace(java.lang.String r1, long r2, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r4)
            return
    }

    public /* synthetic */ ColorSpace(java.lang.String r1, long r2, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            r5 = 1
            return r5
        L4:
            r0 = 0
            if (r5 == 0) goto L2e
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r2 = r5.getClass()
            if (r1 == r2) goto L12
            goto L2e
        L12:
            androidx.compose.ui.graphics.colorspace.ColorSpace r5 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r5
            int r1 = r4.id
            int r2 = r5.id
            if (r1 == r2) goto L1b
            return r0
        L1b:
            java.lang.String r1 = r4.name
            java.lang.String r2 = r5.name
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L26
            goto L2e
        L26:
            long r0 = r4.model
            long r2 = r5.model
            boolean r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m4247equalsimpl0(r0, r2)
        L2e:
            return r0
    }

    public final float[] fromXyz(float r3, float r4, float r5) {
            r2 = this;
            long r0 = r2.model
            int r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m4248getComponentCountimpl(r0)
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 1
            r0[r3] = r4
            r3 = 2
            r0[r3] = r5
            float[] r3 = r2.fromXyz(r0)
            return r3
    }

    public abstract float[] fromXyz(float[] r1);

    public final int getComponentCount() {
            r2 = this;
            long r0 = r2.model
            int r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m4248getComponentCountimpl(r0)
            return r0
    }

    public final int getId$ui_graphics_release() {
            r1 = this;
            int r0 = r1.id
            return r0
    }

    public abstract float getMaxValue(int r1);

    public abstract float getMinValue(int r1);

    /* renamed from: getModel-xdoWZVw  reason: not valid java name */
    public final long m4256getModelxdoWZVw() {
            r2 = this;
            long r0 = r2.model
            return r0
    }

    public final java.lang.String getName() {
            r1 = this;
            java.lang.String r0 = r1.name
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.name
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.model
            int r1 = androidx.compose.ui.graphics.colorspace.ColorModel.m4249hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.id
            int r0 = r0 + r1
            return r0
    }

    public boolean isSrgb() {
            r1 = this;
            r0 = 0
            return r0
    }

    public abstract boolean isWideGamut();

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.name
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " (id="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.id
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", model="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.model
            java.lang.String r1 = androidx.compose.ui.graphics.colorspace.ColorModel.m4250toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public long toXy$ui_graphics_release(float r5, float r6, float r7) {
            r4 = this;
            float[] r5 = r4.toXyz(r5, r6, r7)
            r6 = 0
            r6 = r5[r6]
            r7 = 1
            r5 = r5[r7]
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r6 = (long) r6
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r0 = (long) r5
            r5 = 32
            long r5 = r6 << r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r5 = r5 | r0
            return r5
    }

    public final float[] toXyz(float r3, float r4, float r5) {
            r2 = this;
            r0 = 3
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 1
            r0[r3] = r4
            r3 = 2
            r0[r3] = r5
            float[] r3 = r2.toXyz(r0)
            return r3
    }

    public abstract float[] toXyz(float[] r1);

    public float toZ$ui_graphics_release(float r1, float r2, float r3) {
            r0 = this;
            float[] r1 = r0.toXyz(r1, r2, r3)
            r2 = 2
            r1 = r1[r2]
            return r1
    }

    /* renamed from: xyzaToColor-JlNiLsg$ui_graphics_release  reason: not valid java name */
    public long mo4257xyzaToColorJlNiLsg$ui_graphics_release(float r2, float r3, float r4, float r5, androidx.compose.ui.graphics.colorspace.ColorSpace r6) {
            r1 = this;
            float[] r2 = r1.fromXyz(r2, r3, r4)
            r3 = 0
            r3 = r2[r3]
            r4 = 1
            r4 = r2[r4]
            r0 = 2
            r2 = r2[r0]
            long r2 = androidx.compose.ui.graphics.ColorKt.Color(r3, r4, r2, r5, r6)
            return r2
    }
}
