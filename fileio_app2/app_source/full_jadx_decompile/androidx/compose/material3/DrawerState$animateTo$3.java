package androidx.compose.material3;
/* compiled from: NavigationDrawer.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/material3/internal/AnchoredDragScope;", "anchors", "Landroidx/compose/material3/internal/DraggableAnchors;", "Landroidx/compose/material3/DrawerValue;", "latestTarget"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.DrawerState$animateTo$3", f = "NavigationDrawer.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DrawerState$animateTo$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function4<androidx.compose.material3.internal.AnchoredDragScope, androidx.compose.material3.internal.DraggableAnchors<androidx.compose.material3.DrawerValue>, androidx.compose.material3.DrawerValue, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.core.AnimationSpec<java.lang.Float> $animationSpec;
    final /* synthetic */ float $velocity;
    private /* synthetic */ java.lang.Object L$0;
    /* synthetic */ java.lang.Object L$1;
    /* synthetic */ java.lang.Object L$2;
    int label;
    final /* synthetic */ androidx.compose.material3.DrawerState this$0;


    DrawerState$animateTo$3(androidx.compose.material3.DrawerState r1, float r2, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r3, kotlin.coroutines.Continuation<? super androidx.compose.material3.DrawerState$animateTo$3> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$velocity = r2
            r0.$animationSpec = r3
            r1 = 4
            r0.<init>(r1, r4)
            return
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.material3.internal.AnchoredDragScope r5, androidx.compose.material3.internal.DraggableAnchors<androidx.compose.material3.DrawerValue> r6, androidx.compose.material3.DrawerValue r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r4 = this;
            androidx.compose.material3.DrawerState$animateTo$3 r0 = new androidx.compose.material3.DrawerState$animateTo$3
            androidx.compose.material3.DrawerState r1 = r4.this$0
            float r2 = r4.$velocity
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r3 = r4.$animationSpec
            r0.<init>(r1, r2, r3, r8)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            java.lang.Object r5 = r0.invokeSuspend(r5)
            return r5
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.material3.internal.AnchoredDragScope r1, androidx.compose.material3.internal.DraggableAnchors<androidx.compose.material3.DrawerValue> r2, androidx.compose.material3.DrawerValue r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r0 = this;
            androidx.compose.material3.internal.AnchoredDragScope r1 = (androidx.compose.material3.internal.AnchoredDragScope) r1
            androidx.compose.material3.internal.DraggableAnchors r2 = (androidx.compose.material3.internal.DraggableAnchors) r2
            androidx.compose.material3.DrawerValue r3 = (androidx.compose.material3.DrawerValue) r3
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r1 = r0.invoke2(r1, r2, r3, r4)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6a
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L17:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            androidx.compose.material3.internal.AnchoredDragScope r11 = (androidx.compose.material3.internal.AnchoredDragScope) r11
            java.lang.Object r1 = r10.L$1
            androidx.compose.material3.internal.DraggableAnchors r1 = (androidx.compose.material3.internal.DraggableAnchors) r1
            java.lang.Object r3 = r10.L$2
            androidx.compose.material3.DrawerValue r3 = (androidx.compose.material3.DrawerValue) r3
            float r5 = r1.positionOf(r3)
            boolean r1 = java.lang.Float.isNaN(r5)
            if (r1 != 0) goto L6a
            kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
            r1.<init>()
            androidx.compose.material3.DrawerState r3 = r10.this$0
            float r3 = r3.getCurrentOffset()
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 == 0) goto L43
            r3 = 0
            goto L49
        L43:
            androidx.compose.material3.DrawerState r3 = r10.this$0
            float r3 = r3.getCurrentOffset()
        L49:
            r1.element = r3
            float r4 = r1.element
            float r6 = r10.$velocity
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r7 = r10.$animationSpec
            androidx.compose.material3.DrawerState$animateTo$3$1 r3 = new androidx.compose.material3.DrawerState$animateTo$3$1
            r3.<init>(r11, r1)
            r8 = r3
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r9 = r10
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r11 = 0
            r10.L$0 = r11
            r10.L$1 = r11
            r10.label = r2
            java.lang.Object r11 = androidx.compose.animation.core.SuspendAnimationKt.animate(r4, r5, r6, r7, r8, r9)
            if (r11 != r0) goto L6a
            return r0
        L6a:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
    }
}
