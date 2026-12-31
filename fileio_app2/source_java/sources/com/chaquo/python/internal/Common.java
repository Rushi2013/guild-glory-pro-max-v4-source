package com.chaquo.python.internal;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public class Common {
    public static final java.lang.String ABI_COMMON = "common";
    public static final java.lang.String ASSET_APP = "app";
    public static final java.lang.String ASSET_BOOTSTRAP = "bootstrap";
    public static final java.lang.String ASSET_BOOTSTRAP_NATIVE = "bootstrap-native";
    public static final java.lang.String ASSET_BUILD_JSON = "build.json";
    public static final java.lang.String ASSET_CACERT = "cacert.pem";
    public static final java.lang.String ASSET_DIR = "chaquopy";
    public static final java.lang.String ASSET_REQUIREMENTS = "requirements";
    public static final java.lang.String ASSET_STDLIB = "stdlib";
    public static final int COMPILE_SDK_VERSION = 34;
    public static final java.lang.String DEFAULT_PYTHON_VERSION = "3.8";
    public static final java.lang.String MIN_AGP_VERSION = "7.0.0";
    public static final int MIN_SDK_VERSION = 21;
    public static final java.lang.String PYTHON_IMPLEMENTATION = "cp";
    public static final java.util.Map<java.lang.String, java.lang.String> PYTHON_VERSIONS = null;
    public static java.util.List<java.lang.String> PYTHON_VERSIONS_SHORT;

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.chaquo.python.internal.Common.PYTHON_VERSIONS = r0
            java.lang.String r1 = "3.8.18"
            java.lang.String r2 = "0"
            r0.put(r1, r2)
            java.lang.String r1 = "3.9.18"
            r0.put(r1, r2)
            java.lang.String r1 = "3.10.13"
            r0.put(r1, r2)
            java.lang.String r1 = "3.11.6"
            r0.put(r1, r2)
            java.lang.String r1 = "3.12.1"
            r0.put(r1, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.chaquo.python.internal.Common.PYTHON_VERSIONS_SHORT = r1
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L31:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4e
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.List<java.lang.String> r2 = com.chaquo.python.internal.Common.PYTHON_VERSIONS_SHORT
            r3 = 46
            int r3 = r1.lastIndexOf(r3)
            r4 = 0
            java.lang.String r1 = r1.substring(r4, r3)
            r2.add(r1)
            goto L31
        L4e:
            return
    }

    public Common() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String assetZip(java.lang.String r1) {
            r0 = 0
            java.lang.String r1 = assetZip(r1, r0)
            return r1
    }

    public static java.lang.String assetZip(java.lang.String r2, java.lang.String r3) {
            java.lang.String r0 = ".imy"
            if (r3 != 0) goto L16
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
        L16:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r2 = r1.append(r2)
            java.lang.String r1 = "-"
            java.lang.StringBuilder r2 = r2.append(r1)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public static java.lang.String findExecutable(java.lang.String r7) throws java.io.FileNotFoundException {
            java.io.File r0 = new java.io.File
            r0.<init>(r7)
            boolean r1 = r0.isAbsolute()
            if (r1 == 0) goto L2d
            boolean r0 = r0.exists()
            if (r0 == 0) goto L12
            return r7
        L12:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "'"
            r1.<init>(r2)
            java.lang.StringBuilder r7 = r1.append(r7)
            java.lang.String r1 = "' does not exist"
            java.lang.StringBuilder r7 = r7.append(r1)
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
        L2d:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "os.name"
            java.lang.String r1 = java.lang.System.getProperty(r1)
            java.lang.String r1 = r1.toLowerCase()
            java.lang.String r2 = "mac"
            boolean r2 = r1.startsWith(r2)
            if (r2 == 0) goto L7d
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.io.IOException -> L68
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.io.IOException -> L68
            java.lang.String r4 = "/etc/paths"
            r3.<init>(r4)     // Catch: java.io.IOException -> L68
            r2.<init>(r3)     // Catch: java.io.IOException -> L68
        L50:
            java.lang.String r3 = r2.readLine()     // Catch: java.lang.Throwable -> L5e
            if (r3 == 0) goto L5a
            r0.add(r3)     // Catch: java.lang.Throwable -> L5e
            goto L50
        L5a:
            r2.close()     // Catch: java.io.IOException -> L68
            goto L7d
        L5e:
            r3 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L63
            goto L67
        L63:
            r2 = move-exception
            r3.addSuppressed(r2)     // Catch: java.io.IOException -> L68
        L67:
            throw r3     // Catch: java.io.IOException -> L68
        L68:
            r2 = move-exception
            java.io.PrintStream r3 = java.lang.System.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Warning: while reading /etc/paths: "
            r4.<init>(r5)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r2 = r2.toString()
            r3.println(r2)
        L7d:
            java.lang.String r2 = "PATH"
            java.lang.String r2 = java.lang.System.getenv(r2)
            java.lang.String r3 = java.io.File.pathSeparator
            java.lang.String[] r2 = r2.split(r3)
            java.util.Collections.addAll(r0, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r3 = ""
            r2.add(r3)
            java.lang.String r3 = "win"
            boolean r1 = r1.startsWith(r3)
            if (r1 == 0) goto La8
            java.lang.String r1 = ".exe"
            r2.add(r1)
            java.lang.String r1 = ".bat"
            r2.add(r1)
        La8:
            java.util.Iterator r0 = r0.iterator()
        Lac:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Le9
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.Iterator r3 = r2.iterator()
        Lbc:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lac
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.io.File r5 = new java.io.File
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r4 = r6.append(r4)
            java.lang.String r4 = r4.toString()
            r5.<init>(r1, r4)
            boolean r4 = r5.exists()
            if (r4 == 0) goto Lbc
            java.lang.String r7 = r5.toString()
            return r7
        Le9:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Couldn't find '"
            r1.<init>(r2)
            java.lang.StringBuilder r7 = r1.append(r7)
            java.lang.String r1 = "' on PATH"
            java.lang.StringBuilder r7 = r7.append(r1)
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
    }

    public static java.lang.String osName() {
            java.lang.String r0 = "os.name"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            r1 = 3
            java.lang.String[] r2 = new java.lang.String[r1]
            java.lang.String r3 = "linux"
            r4 = 0
            r2[r4] = r3
            r3 = 1
            java.lang.String r5 = "mac"
            r2[r3] = r5
            r3 = 2
            java.lang.String r5 = "windows"
            r2[r3] = r5
        L18:
            if (r4 >= r1) goto L2c
            r3 = r2[r4]
            java.util.Locale r5 = java.util.Locale.ENGLISH
            java.lang.String r5 = r0.toLowerCase(r5)
            boolean r5 = r5.startsWith(r3)
            if (r5 == 0) goto L29
            return r3
        L29:
            int r4 = r4 + 1
            goto L18
        L2c:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "unknown os.name: "
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public static java.util.List<java.lang.String> supportedAbis(java.lang.String r4) {
            java.util.List<java.lang.String> r0 = com.chaquo.python.internal.Common.PYTHON_VERSIONS_SHORT
            boolean r0 = r0.contains(r4)
            if (r0 == 0) goto L47
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "arm64-v8a"
            r0.add(r1)
            java.lang.String r1 = "x86_64"
            r0.add(r1)
            r1 = 4
            java.lang.String[] r1 = new java.lang.String[r1]
            r2 = 0
            java.lang.String r3 = "3.8"
            r1[r2] = r3
            r2 = 1
            java.lang.String r3 = "3.9"
            r1[r2] = r3
            r2 = 2
            java.lang.String r3 = "3.10"
            r1[r2] = r3
            r2 = 3
            java.lang.String r3 = "3.11"
            r1[r2] = r3
            java.util.List r1 = java.util.Arrays.asList(r1)
            boolean r4 = r1.contains(r4)
            if (r4 == 0) goto L42
            java.lang.String r4 = "armeabi-v7a"
            r0.add(r4)
            java.lang.String r4 = "x86"
            r0.add(r4)
        L42:
            r4 = 0
            r0.sort(r4)
            return r0
        L47:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown Python version: '"
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = "'"
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }
}
