package androidx.compose.ui.text.android;
/* compiled from: StaticLayoutFactory.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0017J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/android/StaticLayoutFactoryDefault;", "Landroidx/compose/ui/text/android/StaticLayoutFactoryImpl;", "()V", "create", "Landroid/text/StaticLayout;", "params", "Landroidx/compose/ui/text/android/StaticLayoutParams;", "isFallbackLineSpacingEnabled", "", "layout", "useFallbackLineSpacing", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StaticLayoutFactoryDefault implements androidx.compose.ui.text.android.StaticLayoutFactoryImpl {
    public static final androidx.compose.ui.text.android.StaticLayoutFactoryDefault.Companion Companion = null;
    private static boolean isInitialized;
    private static java.lang.reflect.Constructor<android.text.StaticLayout> staticLayoutConstructor;

    /* compiled from: StaticLayoutFactory.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/android/StaticLayoutFactoryDefault$Companion;", "", "()V", "isInitialized", "", "staticLayoutConstructor", "Ljava/lang/reflect/Constructor;", "Landroid/text/StaticLayout;", "getStaticLayoutConstructor", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static final /* synthetic */ java.lang.reflect.Constructor access$getStaticLayoutConstructor(androidx.compose.ui.text.android.StaticLayoutFactoryDefault.Companion r0) {
                java.lang.reflect.Constructor r0 = r0.getStaticLayoutConstructor()
                return r0
        }

        private final java.lang.reflect.Constructor<android.text.StaticLayout> getStaticLayoutConstructor() {
                r5 = this;
                boolean r0 = androidx.compose.ui.text.android.StaticLayoutFactoryDefault.access$isInitialized$cp()
                if (r0 == 0) goto Lb
                java.lang.reflect.Constructor r0 = androidx.compose.ui.text.android.StaticLayoutFactoryDefault.access$getStaticLayoutConstructor$cp()
                return r0
            Lb:
                r0 = 1
                androidx.compose.ui.text.android.StaticLayoutFactoryDefault.access$setInitialized$cp(r0)
                java.lang.Class<android.text.StaticLayout> r1 = android.text.StaticLayout.class
                r2 = 13
                java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
                r4 = 0
                r2[r4] = r3     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class r3 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L62
                r2[r0] = r3     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class r0 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L62
                r3 = 2
                r2[r3] = r0     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class<android.text.TextPaint> r0 = android.text.TextPaint.class
                r3 = 3
                r2[r3] = r0     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class r0 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L62
                r3 = 4
                r2[r3] = r0     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class<android.text.Layout$Alignment> r0 = android.text.Layout.Alignment.class
                r3 = 5
                r2[r3] = r0     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class<android.text.TextDirectionHeuristic> r0 = android.text.TextDirectionHeuristic.class
                r3 = 6
                r2[r3] = r0     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class r0 = java.lang.Float.TYPE     // Catch: java.lang.NoSuchMethodException -> L62
                r3 = 7
                r2[r3] = r0     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class r0 = java.lang.Float.TYPE     // Catch: java.lang.NoSuchMethodException -> L62
                r3 = 8
                r2[r3] = r0     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class r0 = java.lang.Boolean.TYPE     // Catch: java.lang.NoSuchMethodException -> L62
                r3 = 9
                r2[r3] = r0     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class<android.text.TextUtils$TruncateAt> r0 = android.text.TextUtils.TruncateAt.class
                r3 = 10
                r2[r3] = r0     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class r0 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L62
                r3 = 11
                r2[r3] = r0     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.Class r0 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L62
                r3 = 12
                r2[r3] = r0     // Catch: java.lang.NoSuchMethodException -> L62
                java.lang.reflect.Constructor r0 = r1.getConstructor(r2)     // Catch: java.lang.NoSuchMethodException -> L62
                androidx.compose.ui.text.android.StaticLayoutFactoryDefault.access$setStaticLayoutConstructor$cp(r0)     // Catch: java.lang.NoSuchMethodException -> L62
                goto L6e
            L62:
                r0 = 0
                androidx.compose.ui.text.android.StaticLayoutFactoryDefault.access$setStaticLayoutConstructor$cp(r0)
                java.lang.String r0 = "StaticLayoutFactory"
                java.lang.String r1 = "unable to collect necessary constructor."
                android.util.Log.e(r0, r1)
            L6e:
                java.lang.reflect.Constructor r0 = androidx.compose.ui.text.android.StaticLayoutFactoryDefault.access$getStaticLayoutConstructor$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.android.StaticLayoutFactoryDefault$Companion r0 = new androidx.compose.ui.text.android.StaticLayoutFactoryDefault$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.android.StaticLayoutFactoryDefault.Companion = r0
            return
    }

    public StaticLayoutFactoryDefault() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.reflect.Constructor access$getStaticLayoutConstructor$cp() {
            java.lang.reflect.Constructor<android.text.StaticLayout> r0 = androidx.compose.ui.text.android.StaticLayoutFactoryDefault.staticLayoutConstructor
            return r0
    }

    public static final /* synthetic */ boolean access$isInitialized$cp() {
            boolean r0 = androidx.compose.ui.text.android.StaticLayoutFactoryDefault.isInitialized
            return r0
    }

    public static final /* synthetic */ void access$setInitialized$cp(boolean r0) {
            androidx.compose.ui.text.android.StaticLayoutFactoryDefault.isInitialized = r0
            return
    }

    public static final /* synthetic */ void access$setStaticLayoutConstructor$cp(java.lang.reflect.Constructor r0) {
            androidx.compose.ui.text.android.StaticLayoutFactoryDefault.staticLayoutConstructor = r0
            return
    }

    @Override // androidx.compose.ui.text.android.StaticLayoutFactoryImpl
    public android.text.StaticLayout create(androidx.compose.ui.text.android.StaticLayoutParams r18) {
            r17 = this;
            java.lang.String r0 = "unable to call constructor"
            java.lang.String r1 = "StaticLayoutFactory"
            androidx.compose.ui.text.android.StaticLayoutFactoryDefault$Companion r2 = androidx.compose.ui.text.android.StaticLayoutFactoryDefault.Companion
            java.lang.reflect.Constructor r2 = androidx.compose.ui.text.android.StaticLayoutFactoryDefault.Companion.access$getStaticLayoutConstructor(r2)
            r3 = 0
            if (r2 == 0) goto L7f
            java.lang.CharSequence r4 = r18.getText()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            int r5 = r18.getStart()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            int r6 = r18.getEnd()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            android.text.TextPaint r7 = r18.getPaint()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            int r8 = r18.getWidth()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            android.text.Layout$Alignment r9 = r18.getAlignment()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            android.text.TextDirectionHeuristic r10 = r18.getTextDir()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            float r11 = r18.getLineSpacingMultiplier()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            java.lang.Float r11 = java.lang.Float.valueOf(r11)     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            float r12 = r18.getLineSpacingExtra()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            java.lang.Float r12 = java.lang.Float.valueOf(r12)     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            boolean r13 = r18.getIncludePadding()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            android.text.TextUtils$TruncateAt r14 = r18.getEllipsize()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            int r15 = r18.getEllipsizedWidth()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            int r16 = r18.getMaxLines()     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16}     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            java.lang.Object r2 = r2.newInstance(r4)     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            android.text.StaticLayout r2 = (android.text.StaticLayout) r2     // Catch: java.lang.reflect.InvocationTargetException -> L6e java.lang.InstantiationException -> L74 java.lang.IllegalAccessException -> L7a
            r3 = r2
            goto L7f
        L6e:
            androidx.compose.ui.text.android.StaticLayoutFactoryDefault.staticLayoutConstructor = r3
            android.util.Log.e(r1, r0)
            goto L7f
        L74:
            androidx.compose.ui.text.android.StaticLayoutFactoryDefault.staticLayoutConstructor = r3
            android.util.Log.e(r1, r0)
            goto L7f
        L7a:
            androidx.compose.ui.text.android.StaticLayoutFactoryDefault.staticLayoutConstructor = r3
            android.util.Log.e(r1, r0)
        L7f:
            if (r3 == 0) goto L82
            return r3
        L82:
            android.text.StaticLayout r0 = new android.text.StaticLayout
            java.lang.CharSequence r5 = r18.getText()
            int r6 = r18.getStart()
            int r7 = r18.getEnd()
            android.text.TextPaint r8 = r18.getPaint()
            int r9 = r18.getWidth()
            android.text.Layout$Alignment r10 = r18.getAlignment()
            float r11 = r18.getLineSpacingMultiplier()
            float r12 = r18.getLineSpacingExtra()
            boolean r13 = r18.getIncludePadding()
            android.text.TextUtils$TruncateAt r14 = r18.getEllipsize()
            int r15 = r18.getEllipsizedWidth()
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r0
    }

    @Override // androidx.compose.ui.text.android.StaticLayoutFactoryImpl
    public boolean isFallbackLineSpacingEnabled(android.text.StaticLayout r1, boolean r2) {
            r0 = this;
            r1 = 0
            return r1
    }
}
