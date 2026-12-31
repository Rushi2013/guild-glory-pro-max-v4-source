package androidx.compose.material3;
/* compiled from: Ripple.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/RippleConfiguration;", "", "color", "Landroidx/compose/ui/graphics/Color;", "rippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "(JLandroidx/compose/material/ripple/RippleAlpha;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getColor-0d7_KjU", "()J", "J", "getRippleAlpha", "()Landroidx/compose/material/ripple/RippleAlpha;", "equals", "", "other", "hashCode", "", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RippleConfiguration {
    public static final int $stable = 0;
    private final long color;
    private final androidx.compose.material.ripple.RippleAlpha rippleAlpha;

    static {
            return
    }

    private RippleConfiguration(long r1, androidx.compose.material.ripple.RippleAlpha r3) {
            r0 = this;
            r0.<init>()
            r0.color = r1
            r0.rippleAlpha = r3
            return
    }

    public /* synthetic */ RippleConfiguration(long r1, androidx.compose.material.ripple.RippleAlpha r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto La
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
        La:
            r4 = r4 & 2
            r5 = 0
            if (r4 == 0) goto L10
            r3 = r5
        L10:
            r0.<init>(r1, r3, r5)
            return
    }

    public /* synthetic */ RippleConfiguration(long r1, androidx.compose.material.ripple.RippleAlpha r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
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
            boolean r1 = r8 instanceof androidx.compose.material3.RippleConfiguration
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.color
            androidx.compose.material3.RippleConfiguration r8 = (androidx.compose.material3.RippleConfiguration) r8
            long r5 = r8.color
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.material.ripple.RippleAlpha r1 = r7.rippleAlpha
            androidx.compose.material.ripple.RippleAlpha r8 = r8.rippleAlpha
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L22
            return r2
        L22:
            return r0
    }

    /* renamed from: getColor-0d7_KjU  reason: not valid java name */
    public final long m2082getColor0d7_KjU() {
            r2 = this;
            long r0 = r2.color
            return r0
    }

    public final androidx.compose.material.ripple.RippleAlpha getRippleAlpha() {
            r1 = this;
            androidx.compose.material.ripple.RippleAlpha r0 = r1.rippleAlpha
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.color
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            androidx.compose.material.ripple.RippleAlpha r1 = r2.rippleAlpha
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RippleConfiguration(color="
            r0.<init>(r1)
            long r1 = r3.color
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", rippleAlpha="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.material.ripple.RippleAlpha r1 = r3.rippleAlpha
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
