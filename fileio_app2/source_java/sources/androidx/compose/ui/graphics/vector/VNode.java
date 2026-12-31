package androidx.compose.ui.graphics.vector;
/* compiled from: Vector.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u0005J\f\u0010\u000b\u001a\u00020\u0005*\u00020\fH&R(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0090\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/graphics/vector/VNode;", "", "()V", "invalidateListener", "Lkotlin/Function1;", "", "getInvalidateListener$ui_release", "()Lkotlin/jvm/functions/Function1;", "setInvalidateListener$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "invalidate", "draw", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "Landroidx/compose/ui/graphics/vector/PathComponent;", "Landroidx/compose/ui/graphics/vector/VectorComponent;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class VNode {
    public static final int $stable = 8;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.vector.VNode, kotlin.Unit> invalidateListener;

    static {
            return
    }

    private VNode() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ VNode(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void draw(androidx.compose.ui.graphics.drawscope.DrawScope r1);

    public kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.vector.VNode, kotlin.Unit> getInvalidateListener$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.vector.VNode, kotlin.Unit> r0 = r1.invalidateListener
            return r0
    }

    public final void invalidate() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.getInvalidateListener$ui_release()
            if (r0 == 0) goto L9
            r0.invoke(r1)
        L9:
            return
    }

    public void setInvalidateListener$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.vector.VNode, kotlin.Unit> r1) {
            r0 = this;
            r0.invalidateListener = r1
            return
    }
}
