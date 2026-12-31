package androidx.compose.material.ripple;
/* compiled from: CommonRipple.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material.ripple.CommonRippleNode$addRipple$2", f = "CommonRipple.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CommonRippleNode$addRipple$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.interaction.PressInteraction.Press $interaction;
    final /* synthetic */ androidx.compose.material.ripple.RippleAnimation $rippleAnimation;
    int label;
    final /* synthetic */ androidx.compose.material.ripple.CommonRippleNode this$0;

    CommonRippleNode$addRipple$2(androidx.compose.material.ripple.RippleAnimation r1, androidx.compose.material.ripple.CommonRippleNode r2, androidx.compose.foundation.interaction.PressInteraction.Press r3, kotlin.coroutines.Continuation<? super androidx.compose.material.ripple.CommonRippleNode$addRipple$2> r4) {
            r0 = this;
            r0.$rippleAnimation = r1
            r0.this$0 = r2
            r0.$interaction = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.material.ripple.CommonRippleNode$addRipple$2 r4 = new androidx.compose.material.ripple.CommonRippleNode$addRipple$2
            androidx.compose.material.ripple.RippleAnimation r0 = r3.$rippleAnimation
            androidx.compose.material.ripple.CommonRippleNode r1 = r3.this$0
            androidx.compose.foundation.interaction.PressInteraction$Press r2 = r3.$interaction
            r4.<init>(r0, r1, r2, r5)
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.material.ripple.CommonRippleNode$addRipple$2 r1 = (androidx.compose.material.ripple.CommonRippleNode$addRipple$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Throwable -> Lf
            goto L2a
        Lf:
            r4 = move-exception
            goto L3f
        L11:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L19:
            kotlin.ResultKt.throwOnFailure(r4)
            androidx.compose.material.ripple.RippleAnimation r4 = r3.$rippleAnimation     // Catch: java.lang.Throwable -> Lf
            r1 = r3
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Throwable -> Lf
            r3.label = r2     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r4 = r4.animate(r1)     // Catch: java.lang.Throwable -> Lf
            if (r4 != r0) goto L2a
            return r0
        L2a:
            androidx.compose.material.ripple.CommonRippleNode r4 = r3.this$0
            androidx.collection.MutableScatterMap r4 = androidx.compose.material.ripple.CommonRippleNode.access$getRipples$p(r4)
            androidx.compose.foundation.interaction.PressInteraction$Press r0 = r3.$interaction
            r4.remove(r0)
            androidx.compose.material.ripple.CommonRippleNode r4 = r3.this$0
            androidx.compose.ui.node.DrawModifierNode r4 = (androidx.compose.ui.node.DrawModifierNode) r4
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L3f:
            androidx.compose.material.ripple.CommonRippleNode r0 = r3.this$0
            androidx.collection.MutableScatterMap r0 = androidx.compose.material.ripple.CommonRippleNode.access$getRipples$p(r0)
            androidx.compose.foundation.interaction.PressInteraction$Press r1 = r3.$interaction
            r0.remove(r1)
            androidx.compose.material.ripple.CommonRippleNode r0 = r3.this$0
            androidx.compose.ui.node.DrawModifierNode r0 = (androidx.compose.ui.node.DrawModifierNode) r0
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r0)
            throw r4
    }
}
