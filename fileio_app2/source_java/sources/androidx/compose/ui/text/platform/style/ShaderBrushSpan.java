package androidx.compose.ui.text.platform.style;
/* compiled from: ShaderBrushSpan.android.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/text/platform/style/ShaderBrushSpan;", "Landroid/text/style/CharacterStyle;", "Landroid/text/style/UpdateAppearance;", "shaderBrush", "Landroidx/compose/ui/graphics/ShaderBrush;", "alpha", "", "(Landroidx/compose/ui/graphics/ShaderBrush;F)V", "getAlpha", "()F", "getShaderBrush", "()Landroidx/compose/ui/graphics/ShaderBrush;", "shaderState", "Landroidx/compose/runtime/State;", "Landroid/graphics/Shader;", "<set-?>", "Landroidx/compose/ui/geometry/Size;", "size", "getSize-NH-jbRc", "()J", "setSize-uvyYCjk", "(J)V", "size$delegate", "Landroidx/compose/runtime/MutableState;", "updateDrawState", "", "textPaint", "Landroid/text/TextPaint;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ShaderBrushSpan extends android.text.style.CharacterStyle implements android.text.style.UpdateAppearance {
    public static final int $stable = 0;
    private final float alpha;
    private final androidx.compose.ui.graphics.ShaderBrush shaderBrush;
    private final androidx.compose.runtime.State<android.graphics.Shader> shaderState;
    private final androidx.compose.runtime.MutableState size$delegate;

    static {
            return
    }

    public ShaderBrushSpan(androidx.compose.ui.graphics.ShaderBrush r2, float r3) {
            r1 = this;
            r1.<init>()
            r1.shaderBrush = r2
            r1.alpha = r3
            androidx.compose.ui.geometry.Size$Companion r2 = androidx.compose.ui.geometry.Size.Companion
            long r2 = r2.m3676getUnspecifiedNHjbRc()
            androidx.compose.ui.geometry.Size r2 = androidx.compose.ui.geometry.Size.m3656boximpl(r2)
            r3 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r0, r3)
            r1.size$delegate = r2
            androidx.compose.ui.text.platform.style.ShaderBrushSpan$shaderState$1 r2 = new androidx.compose.ui.text.platform.style.ShaderBrushSpan$shaderState$1
            r2.<init>(r1)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.runtime.State r2 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r2)
            r1.shaderState = r2
            return
    }

    public final float getAlpha() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    public final androidx.compose.ui.graphics.ShaderBrush getShaderBrush() {
            r1 = this;
            androidx.compose.ui.graphics.ShaderBrush r0 = r1.shaderBrush
            return r0
    }

    /* renamed from: getSize-NH-jbRc  reason: not valid java name */
    public final long m6070getSizeNHjbRc() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.size$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Size r0 = (androidx.compose.ui.geometry.Size) r0
            long r0 = r0.m3673unboximpl()
            return r0
    }

    /* renamed from: setSize-uvyYCjk  reason: not valid java name */
    public final void m6071setSizeuvyYCjk(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.size$delegate
            androidx.compose.ui.geometry.Size r2 = androidx.compose.ui.geometry.Size.m3656boximpl(r2)
            r0.setValue(r2)
            return
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(android.text.TextPaint r2) {
            r1 = this;
            float r0 = r1.alpha
            androidx.compose.ui.text.platform.AndroidTextPaint_androidKt.setAlpha(r2, r0)
            androidx.compose.runtime.State<android.graphics.Shader> r0 = r1.shaderState
            java.lang.Object r0 = r0.getValue()
            android.graphics.Shader r0 = (android.graphics.Shader) r0
            r2.setShader(r0)
            return
    }
}
