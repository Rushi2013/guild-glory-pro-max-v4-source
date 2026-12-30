package com.github.megatronking.stringfog;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class StringFogWrapper implements com.github.megatronking.stringfog.IStringFog {
    private final com.github.megatronking.stringfog.IStringFog mStringFogImpl;

    public StringFogWrapper(java.lang.String r6) {
            r5 = this;
            r5.<init>()
            java.lang.Class r0 = java.lang.Class.forName(r6)     // Catch: java.lang.NoSuchMethodException -> L1a java.lang.reflect.InvocationTargetException -> L1c java.lang.IllegalAccessException -> L1e java.lang.InstantiationException -> L3c java.lang.ClassNotFoundException -> L5a
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L1a java.lang.reflect.InvocationTargetException -> L1c java.lang.IllegalAccessException -> L1e java.lang.InstantiationException -> L3c java.lang.ClassNotFoundException -> L5a
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r2)     // Catch: java.lang.NoSuchMethodException -> L1a java.lang.reflect.InvocationTargetException -> L1c java.lang.IllegalAccessException -> L1e java.lang.InstantiationException -> L3c java.lang.ClassNotFoundException -> L5a
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.NoSuchMethodException -> L1a java.lang.reflect.InvocationTargetException -> L1c java.lang.IllegalAccessException -> L1e java.lang.InstantiationException -> L3c java.lang.ClassNotFoundException -> L5a
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.NoSuchMethodException -> L1a java.lang.reflect.InvocationTargetException -> L1c java.lang.IllegalAccessException -> L1e java.lang.InstantiationException -> L3c java.lang.ClassNotFoundException -> L5a
            com.github.megatronking.stringfog.IStringFog r0 = (com.github.megatronking.stringfog.IStringFog) r0     // Catch: java.lang.NoSuchMethodException -> L1a java.lang.reflect.InvocationTargetException -> L1c java.lang.IllegalAccessException -> L1e java.lang.InstantiationException -> L3c java.lang.ClassNotFoundException -> L5a
            r5.mStringFogImpl = r0     // Catch: java.lang.NoSuchMethodException -> L1a java.lang.reflect.InvocationTargetException -> L1c java.lang.IllegalAccessException -> L1e java.lang.InstantiationException -> L3c java.lang.ClassNotFoundException -> L5a
            return
        L1a:
            r0 = move-exception
            goto L1f
        L1c:
            r0 = move-exception
            goto L1f
        L1e:
            r0 = move-exception
        L1f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r0.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Stringfog implementation class create instance failed: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L3c:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r0.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Stringfog implementation class new instance failed: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L5a:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Stringfog implementation class not found: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    @Override // com.github.megatronking.stringfog.IStringFog
    public java.lang.String decrypt(byte[] r2, byte[] r3) {
            r1 = this;
            com.github.megatronking.stringfog.IStringFog r0 = r1.mStringFogImpl
            if (r0 != 0) goto La
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2)
            goto L10
        La:
            com.github.megatronking.stringfog.IStringFog r0 = r1.mStringFogImpl
            java.lang.String r0 = r0.decrypt(r2, r3)
        L10:
            return r0
    }

    @Override // com.github.megatronking.stringfog.IStringFog
    public byte[] encrypt(java.lang.String r2, byte[] r3) {
            r1 = this;
            com.github.megatronking.stringfog.IStringFog r0 = r1.mStringFogImpl
            if (r0 != 0) goto L9
            byte[] r0 = r2.getBytes()
            goto Lf
        L9:
            com.github.megatronking.stringfog.IStringFog r0 = r1.mStringFogImpl
            byte[] r0 = r0.encrypt(r2, r3)
        Lf:
            return r0
    }

    @Override // com.github.megatronking.stringfog.IStringFog
    public boolean shouldFog(java.lang.String r2) {
            r1 = this;
            com.github.megatronking.stringfog.IStringFog r0 = r1.mStringFogImpl
            if (r0 == 0) goto Le
            com.github.megatronking.stringfog.IStringFog r0 = r1.mStringFogImpl
            boolean r0 = r0.shouldFog(r2)
            if (r0 == 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
    }
}
