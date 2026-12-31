package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutItemContentFactory.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0016B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J0\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\u0002\b\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u00060\fR\u00020\u00000\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;", "", "saveableStateHolder", "Landroidx/compose/runtime/saveable/SaveableStateHolder;", "itemProvider", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "(Landroidx/compose/runtime/saveable/SaveableStateHolder;Lkotlin/jvm/functions/Function0;)V", "getItemProvider", "()Lkotlin/jvm/functions/Function0;", "lambdasCache", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent;", "getContent", "", "Landroidx/compose/runtime/Composable;", "index", "", "key", "contentType", "(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;", "getContentType", "CachedItemContent", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutItemContentFactory {
    public static final int $stable = 8;
    private final kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> itemProvider;
    private final java.util.Map<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent> lambdasCache;
    private final androidx.compose.runtime.saveable.SaveableStateHolder saveableStateHolder;

    /* compiled from: LazyLayoutItemContentFactory.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0002¢\u0006\u0002\u0010\u000eR\u001d\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u001c\u0010\f\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent;", "", "index", "", "key", "contentType", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;ILjava/lang/Object;Ljava/lang/Object;)V", "_content", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/jvm/functions/Function2;", "content", "getContent", "()Lkotlin/jvm/functions/Function2;", "getContentType", "()Ljava/lang/Object;", "<set-?>", "getIndex", "()I", "getKey", "createContentLambda", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class CachedItemContent {
        private kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> _content;
        private final java.lang.Object contentType;
        private int index;
        private final java.lang.Object key;
        final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory this$0;

        public CachedItemContent(androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r1, int r2, java.lang.Object r3, java.lang.Object r4) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.key = r3
                r0.contentType = r4
                r0.index = r2
                return
        }

        public static final /* synthetic */ void access$setIndex$p(androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent r0, int r1) {
                r0.index = r1
                return
        }

        public static final /* synthetic */ void access$set_content$p(androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent r0, kotlin.jvm.functions.Function2 r1) {
                r0._content = r1
                return
        }

        private final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> createContentLambda() {
                r3 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1 r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1
                androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r1 = r3.this$0
                r0.<init>(r1, r3)
                r1 = 1403994769(0x53af4291, float:1.5054722E12)
                r2 = 1
                androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r1, r2, r0)
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                return r0
        }

        public final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> getContent() {
                r1 = this;
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r0 = r1._content
                if (r0 != 0) goto La
                kotlin.jvm.functions.Function2 r0 = r1.createContentLambda()
                r1._content = r0
            La:
                return r0
        }

        public final java.lang.Object getContentType() {
                r1 = this;
                java.lang.Object r0 = r1.contentType
                return r0
        }

        public final int getIndex() {
                r1 = this;
                int r0 = r1.index
                return r0
        }

        public final java.lang.Object getKey() {
                r1 = this;
                java.lang.Object r0 = r1.key
                return r0
        }
    }

    static {
            return
    }

    public LazyLayoutItemContentFactory(androidx.compose.runtime.saveable.SaveableStateHolder r1, kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r2) {
            r0 = this;
            r0.<init>()
            r0.saveableStateHolder = r1
            r0.itemProvider = r2
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r0.lambdasCache = r1
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.SaveableStateHolder access$getSaveableStateHolder$p(androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r0) {
            androidx.compose.runtime.saveable.SaveableStateHolder r0 = r0.saveableStateHolder
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> getContent(int r3, java.lang.Object r4, java.lang.Object r5) {
            r2 = this;
            java.util.Map<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent> r0 = r2.lambdasCache
            java.lang.Object r0 = r0.get(r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent) r0
            if (r0 == 0) goto L1f
            int r1 = r0.getIndex()
            if (r1 != r3) goto L1f
            java.lang.Object r1 = r0.getContentType()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r1 == 0) goto L1f
            kotlin.jvm.functions.Function2 r3 = r0.getContent()
            goto L2d
        L1f:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent
            r0.<init>(r2, r3, r4, r5)
            java.util.Map<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent> r3 = r2.lambdasCache
            r3.put(r4, r0)
            kotlin.jvm.functions.Function2 r3 = r0.getContent()
        L2d:
            return r3
    }

    public final java.lang.Object getContentType(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.util.Map<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent> r1 = r3.lambdasCache
            java.lang.Object r1 = r1.get(r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory$CachedItemContent r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent) r1
            if (r1 == 0) goto L13
            java.lang.Object r0 = r1.getContentType()
            goto L26
        L13:
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r1 = r3.itemProvider
            java.lang.Object r1 = r1.invoke()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider) r1
            int r4 = r1.getIndex(r4)
            r2 = -1
            if (r4 == r2) goto L26
            java.lang.Object r0 = r1.getContentType(r4)
        L26:
            return r0
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> getItemProvider() {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r0 = r1.itemProvider
            return r0
    }
}
