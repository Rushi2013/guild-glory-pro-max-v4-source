package androidx.activity;
/* compiled from: ImmLeaksCleaner.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0004\u000b\f\r\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/activity/ImmLeaksCleaner;", "Landroidx/lifecycle/LifecycleEventObserver;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "onStateChanged", "", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "Cleaner", "Companion", "FailedInitialization", "ValidCleaner", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ImmLeaksCleaner implements androidx.lifecycle.LifecycleEventObserver {
    public static final androidx.activity.ImmLeaksCleaner.Companion Companion = null;
    private static final kotlin.Lazy<androidx.activity.ImmLeaksCleaner.Cleaner> cleaner$delegate = null;
    private final android.app.Activity activity;

    /* compiled from: ImmLeaksCleaner.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\f\u0010\u000b\u001a\u00020\f*\u00020\u0004H&R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Landroidx/activity/ImmLeaksCleaner$Cleaner;", "", "()V", "lock", "Landroid/view/inputmethod/InputMethodManager;", "getLock", "(Landroid/view/inputmethod/InputMethodManager;)Ljava/lang/Object;", "servedView", "Landroid/view/View;", "getServedView", "(Landroid/view/inputmethod/InputMethodManager;)Landroid/view/View;", "clearNextServedView", "", "Landroidx/activity/ImmLeaksCleaner$FailedInitialization;", "Landroidx/activity/ImmLeaksCleaner$ValidCleaner;", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static abstract class Cleaner {
        private Cleaner() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Cleaner(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract boolean clearNextServedView(android.view.inputmethod.InputMethodManager r1);

        public abstract java.lang.Object getLock(android.view.inputmethod.InputMethodManager r1);

        public abstract android.view.View getServedView(android.view.inputmethod.InputMethodManager r1);
    }

    /* compiled from: ImmLeaksCleaner.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/activity/ImmLeaksCleaner$Companion;", "", "()V", "cleaner", "Landroidx/activity/ImmLeaksCleaner$Cleaner;", "getCleaner", "()Landroidx/activity/ImmLeaksCleaner$Cleaner;", "cleaner$delegate", "Lkotlin/Lazy;", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.activity.ImmLeaksCleaner.Cleaner getCleaner() {
                r1 = this;
                kotlin.Lazy r0 = androidx.activity.ImmLeaksCleaner.access$getCleaner$delegate$cp()
                java.lang.Object r0 = r0.getValue()
                androidx.activity.ImmLeaksCleaner$Cleaner r0 = (androidx.activity.ImmLeaksCleaner.Cleaner) r0
                return r0
        }
    }

    /* compiled from: ImmLeaksCleaner.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\f\u001a\u00020\r*\u00020\u0005H\u0016R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Landroidx/activity/ImmLeaksCleaner$FailedInitialization;", "Landroidx/activity/ImmLeaksCleaner$Cleaner;", "()V", "lock", "", "Landroid/view/inputmethod/InputMethodManager;", "getLock", "(Landroid/view/inputmethod/InputMethodManager;)Ljava/lang/Object;", "servedView", "Landroid/view/View;", "getServedView", "(Landroid/view/inputmethod/InputMethodManager;)Landroid/view/View;", "clearNextServedView", "", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class FailedInitialization extends androidx.activity.ImmLeaksCleaner.Cleaner {
        public static final androidx.activity.ImmLeaksCleaner.FailedInitialization INSTANCE = null;

        static {
                androidx.activity.ImmLeaksCleaner$FailedInitialization r0 = new androidx.activity.ImmLeaksCleaner$FailedInitialization
                r0.<init>()
                androidx.activity.ImmLeaksCleaner.FailedInitialization.INSTANCE = r0
                return
        }

        private FailedInitialization() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        @Override // androidx.activity.ImmLeaksCleaner.Cleaner
        public boolean clearNextServedView(android.view.inputmethod.InputMethodManager r2) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r2 = 0
                return r2
        }

        @Override // androidx.activity.ImmLeaksCleaner.Cleaner
        public java.lang.Object getLock(android.view.inputmethod.InputMethodManager r2) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r2 = 0
                return r2
        }

        @Override // androidx.activity.ImmLeaksCleaner.Cleaner
        public android.view.View getServedView(android.view.inputmethod.InputMethodManager r2) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r2 = 0
                return r2
        }
    }

    /* compiled from: ImmLeaksCleaner.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\f\u0010\u0010\u001a\u00020\u0011*\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Landroidx/activity/ImmLeaksCleaner$ValidCleaner;", "Landroidx/activity/ImmLeaksCleaner$Cleaner;", "hField", "Ljava/lang/reflect/Field;", "servedViewField", "nextServedViewField", "(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)V", "lock", "", "Landroid/view/inputmethod/InputMethodManager;", "getLock", "(Landroid/view/inputmethod/InputMethodManager;)Ljava/lang/Object;", "servedView", "Landroid/view/View;", "getServedView", "(Landroid/view/inputmethod/InputMethodManager;)Landroid/view/View;", "clearNextServedView", "", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ValidCleaner extends androidx.activity.ImmLeaksCleaner.Cleaner {
        private final java.lang.reflect.Field hField;
        private final java.lang.reflect.Field nextServedViewField;
        private final java.lang.reflect.Field servedViewField;

        public ValidCleaner(java.lang.reflect.Field r2, java.lang.reflect.Field r3, java.lang.reflect.Field r4) {
                r1 = this;
                java.lang.String r0 = "hField"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                java.lang.String r0 = "servedViewField"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                java.lang.String r0 = "nextServedViewField"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                r0 = 0
                r1.<init>(r0)
                r1.hField = r2
                r1.servedViewField = r3
                r1.nextServedViewField = r4
                return
        }

        @Override // androidx.activity.ImmLeaksCleaner.Cleaner
        public boolean clearNextServedView(android.view.inputmethod.InputMethodManager r3) {
                r2 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                java.lang.reflect.Field r0 = r2.nextServedViewField     // Catch: java.lang.IllegalAccessException -> Ld
                r1 = 0
                r0.set(r3, r1)     // Catch: java.lang.IllegalAccessException -> Ld
                r3 = 1
                goto Le
            Ld:
                r3 = 0
            Le:
                return r3
        }

        @Override // androidx.activity.ImmLeaksCleaner.Cleaner
        public java.lang.Object getLock(android.view.inputmethod.InputMethodManager r2) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                java.lang.reflect.Field r0 = r1.hField     // Catch: java.lang.IllegalAccessException -> Lc
                java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.IllegalAccessException -> Lc
                goto Ld
            Lc:
                r2 = 0
            Ld:
                return r2
        }

        @Override // androidx.activity.ImmLeaksCleaner.Cleaner
        public android.view.View getServedView(android.view.inputmethod.InputMethodManager r3) {
                r2 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                r0 = 0
                java.lang.reflect.Field r1 = r2.servedViewField     // Catch: java.lang.Throwable -> Lf
                java.lang.Object r3 = r1.get(r3)     // Catch: java.lang.Throwable -> Lf
                android.view.View r3 = (android.view.View) r3     // Catch: java.lang.Throwable -> Lf
                r0 = r3
            Lf:
                return r0
        }
    }

    static {
            androidx.activity.ImmLeaksCleaner$Companion r0 = new androidx.activity.ImmLeaksCleaner$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.activity.ImmLeaksCleaner.Companion = r0
            androidx.activity.ImmLeaksCleaner$Companion$cleaner$2 r0 = androidx.activity.ImmLeaksCleaner$Companion$cleaner$2.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            androidx.activity.ImmLeaksCleaner.cleaner$delegate = r0
            return
    }

    public ImmLeaksCleaner(android.app.Activity r2) {
            r1 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.<init>()
            r1.activity = r2
            return
    }

    public static final /* synthetic */ kotlin.Lazy access$getCleaner$delegate$cp() {
            kotlin.Lazy<androidx.activity.ImmLeaksCleaner$Cleaner> r0 = androidx.activity.ImmLeaksCleaner.cleaner$delegate
            return r0
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(androidx.lifecycle.LifecycleOwner r3, androidx.lifecycle.Lifecycle.Event r4) {
            r2 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r3 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            androidx.lifecycle.Lifecycle$Event r3 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY
            if (r4 == r3) goto L10
            return
        L10:
            android.app.Activity r3 = r2.activity
            java.lang.String r4 = "input_method"
            java.lang.Object r3 = r3.getSystemService(r4)
            java.lang.String r4 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            android.view.inputmethod.InputMethodManager r3 = (android.view.inputmethod.InputMethodManager) r3
            androidx.activity.ImmLeaksCleaner$Companion r4 = androidx.activity.ImmLeaksCleaner.Companion
            androidx.activity.ImmLeaksCleaner$Cleaner r4 = r4.getCleaner()
            java.lang.Object r0 = r4.getLock(r3)
            if (r0 != 0) goto L2c
            return
        L2c:
            monitor-enter(r0)
            android.view.View r1 = r4.getServedView(r3)     // Catch: java.lang.Throwable -> L48
            if (r1 != 0) goto L35
            monitor-exit(r0)
            return
        L35:
            boolean r1 = r1.isAttachedToWindow()     // Catch: java.lang.Throwable -> L48
            if (r1 == 0) goto L3d
            monitor-exit(r0)
            return
        L3d:
            boolean r4 = r4.clearNextServedView(r3)     // Catch: java.lang.Throwable -> L48
            monitor-exit(r0)
            if (r4 == 0) goto L47
            r3.isActive()
        L47:
            return
        L48:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }
}
