package androidx.compose.foundation.draganddrop;
/* compiled from: AndroidDragAndDropSource.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class DragSourceNodeWithDefaultPainter$cacheDrawScopeDragShadowCallback$1$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult> {
    DragSourceNodeWithDefaultPainter$cacheDrawScopeDragShadowCallback$1$1(java.lang.Object r8) {
            r7 = this;
            java.lang.Class<androidx.compose.foundation.draganddrop.CacheDrawScopeDragShadowCallback> r3 = androidx.compose.foundation.draganddrop.CacheDrawScopeDragShadowCallback.class
            java.lang.String r5 = "cachePicture(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;"
            r6 = 0
            r1 = 1
            java.lang.String r4 = "cachePicture"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final androidx.compose.ui.draw.DrawResult invoke2(androidx.compose.ui.draw.CacheDrawScope r2) {
            r1 = this;
            java.lang.Object r0 = r1.receiver
            androidx.compose.foundation.draganddrop.CacheDrawScopeDragShadowCallback r0 = (androidx.compose.foundation.draganddrop.CacheDrawScopeDragShadowCallback) r0
            androidx.compose.ui.draw.DrawResult r2 = r0.cachePicture(r2)
            return r2
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope r1) {
            r0 = this;
            androidx.compose.ui.draw.CacheDrawScope r1 = (androidx.compose.ui.draw.CacheDrawScope) r1
            androidx.compose.ui.draw.DrawResult r1 = r0.invoke2(r1)
            return r1
    }
}
