package androidx.compose.ui.graphics;
/* compiled from: Brush.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0012\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\u000b\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/graphics/ShaderBrush;", "Landroidx/compose/ui/graphics/Brush;", "()V", "createdSize", "Landroidx/compose/ui/geometry/Size;", "J", "internalShader", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "applyTo", "", "size", "p", "Landroidx/compose/ui/graphics/Paint;", "alpha", "", "applyTo-Pq9zytI", "(JLandroidx/compose/ui/graphics/Paint;F)V", "createShader", "createShader-uvyYCjk", "(J)Landroid/graphics/Shader;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class ShaderBrush extends androidx.compose.ui.graphics.Brush {
    private long createdSize;
    private android.graphics.Shader internalShader;

    public ShaderBrush() {
            r2 = this;
            r0 = 0
            r2.<init>(r0)
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3676getUnspecifiedNHjbRc()
            r2.createdSize = r0
            return
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* renamed from: applyTo-Pq9zytI */
    public final void mo3787applyToPq9zytI(long r4, androidx.compose.ui.graphics.Paint r6, float r7) {
            r3 = this;
            android.graphics.Shader r0 = r3.internalShader
            if (r0 == 0) goto Lc
            long r1 = r3.createdSize
            boolean r1 = androidx.compose.ui.geometry.Size.m3664equalsimpl0(r1, r4)
            if (r1 != 0) goto L26
        Lc:
            boolean r0 = androidx.compose.ui.geometry.Size.m3670isEmptyimpl(r4)
            if (r0 == 0) goto L1e
            r0 = 0
            r3.internalShader = r0
            androidx.compose.ui.geometry.Size$Companion r4 = androidx.compose.ui.geometry.Size.Companion
            long r4 = r4.m3676getUnspecifiedNHjbRc()
            r3.createdSize = r4
            goto L26
        L1e:
            android.graphics.Shader r0 = r3.mo3809createShaderuvyYCjk(r4)
            r3.internalShader = r0
            r3.createdSize = r4
        L26:
            long r4 = r6.mo3713getColor0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3866getBlack0d7_KjU()
            boolean r4 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r4, r1)
            if (r4 != 0) goto L3f
            androidx.compose.ui.graphics.Color$Companion r4 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r4.m3866getBlack0d7_KjU()
            r6.mo3719setColor8_81llA(r4)
        L3f:
            android.graphics.Shader r4 = r6.getShader()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 != 0) goto L4c
            r6.setShader(r0)
        L4c:
            float r4 = r6.getAlpha()
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 != 0) goto L55
            goto L58
        L55:
            r6.setAlpha(r7)
        L58:
            return
    }

    /* renamed from: createShader-uvyYCjk */
    public abstract android.graphics.Shader mo3809createShaderuvyYCjk(long r1);
}
