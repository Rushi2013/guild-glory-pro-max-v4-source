package androidx.compose.ui.input.rotary;
/* compiled from: RotaryInputModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0005H\u0016R(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/input/rotary/RotaryInputNode;", "Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "onEvent", "Lkotlin/Function1;", "Landroidx/compose/ui/input/rotary/RotaryScrollEvent;", "", "onPreEvent", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "setOnEvent", "(Lkotlin/jvm/functions/Function1;)V", "getOnPreEvent", "setOnPreEvent", "onPreRotaryScrollEvent", "event", "onRotaryScrollEvent", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class RotaryInputNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.input.rotary.RotaryInputModifierNode {
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> onEvent;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> onPreEvent;

    public RotaryInputNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r2) {
            r0 = this;
            r0.<init>()
            r0.onEvent = r1
            r0.onPreEvent = r2
            return
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> getOnEvent() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r1.onEvent
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> getOnPreEvent() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r1.onPreEvent
            return r0
    }

    @Override // androidx.compose.ui.input.rotary.RotaryInputModifierNode
    public boolean onPreRotaryScrollEvent(androidx.compose.ui.input.rotary.RotaryScrollEvent r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r1.onPreEvent
            if (r0 == 0) goto Lf
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
    }

    @Override // androidx.compose.ui.input.rotary.RotaryInputModifierNode
    public boolean onRotaryScrollEvent(androidx.compose.ui.input.rotary.RotaryScrollEvent r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r1.onEvent
            if (r0 == 0) goto Lf
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
    }

    public final void setOnEvent(kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r1) {
            r0 = this;
            r0.onEvent = r1
            return
    }

    public final void setOnPreEvent(kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r1) {
            r0 = this;
            r0.onPreEvent = r1
            return
    }
}
