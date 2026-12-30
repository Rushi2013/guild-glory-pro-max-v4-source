.class public abstract LF1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LB0/e;


# static fields
.field public static d:Lf0/e; = null

.field public static e:Lf0/e; = null

.field public static f:Lf0/e; = null

.field public static g:Lf0/e; = null

.field public static h:Lf0/e; = null

.field public static final i:I = 0x10301


# direct methods
.method public static A(Landroid/os/Looper;)Landroid/os/Handler;
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, LQ0/f;->a(Landroid/os/Looper;)Landroid/os/Handler;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    :try_start_0
    const-class v0, Landroid/os/Handler;

    .line 13
    .line 14
    const-class v1, Landroid/os/Looper;

    .line 15
    .line 16
    const-class v2, Landroid/os/Handler$Callback;

    .line 17
    .line 18
    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 19
    .line 20
    filled-new-array {v1, v2, v3}, [Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    filled-new-array {p0, v2, v1}, [Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroid/os/Handler;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    return-object v0

    .line 42
    :catch_0
    move-exception p0

    .line 43
    goto :goto_0

    .line 44
    :catch_1
    move-exception v0

    .line 45
    goto :goto_1

    .line 46
    :catch_2
    move-exception v0

    .line 47
    goto :goto_1

    .line 48
    :catch_3
    move-exception v0

    .line 49
    goto :goto_1

    .line 50
    :goto_0
    invoke-virtual {p0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    instance-of v0, p0, Ljava/lang/RuntimeException;

    .line 55
    .line 56
    if-nez v0, :cond_2

    .line 57
    .line 58
    instance-of v0, p0, Ljava/lang/Error;

    .line 59
    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    check-cast p0, Ljava/lang/Error;

    .line 63
    .line 64
    throw p0

    .line 65
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 66
    .line 67
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    throw v0

    .line 71
    :cond_2
    check-cast p0, Ljava/lang/RuntimeException;

    .line 72
    .line 73
    throw p0

    .line 74
    :goto_1
    const-string v1, "HandlerCompat"

    .line 75
    .line 76
    const-string v2, "Unable to invoke Handler(Looper, Callback, boolean) constructor"

    .line 77
    .line 78
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 79
    .line 80
    .line 81
    new-instance v0, Landroid/os/Handler;

    .line 82
    .line 83
    invoke-direct {v0, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 84
    .line 85
    .line 86
    return-object v0
.end method

.method public static final B(IIII)J
    .locals 8

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    if-ne p3, v0, :cond_0

    .line 5
    .line 6
    move v1, p2

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v1, p3

    .line 9
    :goto_0
    invoke-static {v1}, LF1/a;->o(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    move v0, p0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move v0, p1

    .line 18
    :goto_1
    invoke-static {v0}, LF1/a;->o(I)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    add-int/2addr v2, v3

    .line 23
    const/16 v4, 0x1f

    .line 24
    .line 25
    if-gt v2, v4, :cond_6

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    add-int/2addr p1, v0

    .line 29
    shr-int/lit8 v1, p1, 0x1f

    .line 30
    .line 31
    not-int v1, v1

    .line 32
    and-int/2addr p1, v1

    .line 33
    add-int/2addr p3, v0

    .line 34
    shr-int/lit8 v1, p3, 0x1f

    .line 35
    .line 36
    not-int v1, v1

    .line 37
    and-int/2addr p3, v1

    .line 38
    const/16 v1, 0xd

    .line 39
    .line 40
    const/4 v2, 0x3

    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v5, 0x2

    .line 43
    if-eq v3, v1, :cond_5

    .line 44
    .line 45
    const/16 v1, 0x12

    .line 46
    .line 47
    if-eq v3, v1, :cond_4

    .line 48
    .line 49
    const/16 v1, 0xf

    .line 50
    .line 51
    if-eq v3, v1, :cond_3

    .line 52
    .line 53
    const/16 v1, 0x10

    .line 54
    .line 55
    if-eq v3, v1, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    move v4, v5

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    move v4, v0

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    move v4, v2

    .line 63
    :cond_5
    :goto_2
    and-int/lit8 v1, v4, 0x1

    .line 64
    .line 65
    shl-int/2addr v1, v0

    .line 66
    and-int/lit8 v3, v4, 0x2

    .line 67
    .line 68
    shr-int/lit8 v0, v3, 0x1

    .line 69
    .line 70
    mul-int/2addr v0, v2

    .line 71
    add-int/2addr v0, v1

    .line 72
    add-int/lit8 v1, v0, 0xf

    .line 73
    .line 74
    add-int/lit8 v0, v0, 0x2e

    .line 75
    .line 76
    int-to-long v2, v4

    .line 77
    int-to-long v6, p0

    .line 78
    shl-long v4, v6, v5

    .line 79
    .line 80
    or-long/2addr v2, v4

    .line 81
    int-to-long p0, p1

    .line 82
    const/16 v4, 0x21

    .line 83
    .line 84
    shl-long/2addr p0, v4

    .line 85
    or-long/2addr p0, v2

    .line 86
    int-to-long v2, p2

    .line 87
    shl-long v1, v2, v1

    .line 88
    .line 89
    or-long/2addr p0, v1

    .line 90
    int-to-long p2, p3

    .line 91
    shl-long/2addr p2, v0

    .line 92
    or-long/2addr p0, p2

    .line 93
    return-wide p0

    .line 94
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 95
    .line 96
    new-instance p1, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    const-string p2, "Can\'t represent a width of "

    .line 99
    .line 100
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string p2, " and height of "

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string p2, " in Constraints"

    .line 115
    .line 116
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw p0
.end method

.method public static final C(Landroid/content/Context;)LE0/f;
    .locals 4

    .line 1
    new-instance v0, LE0/f;

    .line 2
    .line 3
    new-instance v1, LE0/a;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2}, LE0/a;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v3, 0x1f

    .line 15
    .line 16
    if-lt v2, v3, :cond_0

    .line 17
    .line 18
    sget-object v2, LE0/m;->a:LE0/m;

    .line 19
    .line 20
    invoke-virtual {v2, p0}, LE0/m;->a(Landroid/content/Context;)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    :goto_0
    new-instance v2, LE0/b;

    .line 27
    .line 28
    invoke-direct {v2, p0}, LE0/b;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v0, v1, v2}, LE0/f;-><init>(LE0/a;LE0/b;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public static final D(LW/c;F)LA/Z;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v3, p1

    .line 4
    .line 5
    float-to-double v1, v3

    .line 6
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    double-to-float v1, v1

    .line 11
    float-to-int v1, v1

    .line 12
    mul-int/lit8 v1, v1, 0x2

    .line 13
    .line 14
    sget-object v2, La/a;->a:LA/Z;

    .line 15
    .line 16
    sget-object v4, La/a;->b:LZ/c;

    .line 17
    .line 18
    sget-object v5, La/a;->c:Lb0/b;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    iget-object v6, v2, LA/Z;->e:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v6, Landroid/graphics/Bitmap;

    .line 27
    .line 28
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    if-gt v1, v7, :cond_1

    .line 33
    .line 34
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-le v1, v6, :cond_0

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    move-object v7, v2

    .line 42
    move-object v8, v4

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    :goto_1
    const/4 v2, 0x1

    .line 45
    invoke-static {v1, v1, v2}, LZ/J;->f(III)LA/Z;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    sput-object v2, La/a;->a:LA/Z;

    .line 50
    .line 51
    invoke-static {v2}, LZ/J;->a(LA/Z;)LZ/c;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    sput-object v4, La/a;->b:LZ/c;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :goto_2
    if-nez v5, :cond_2

    .line 59
    .line 60
    new-instance v1, Lb0/b;

    .line 61
    .line 62
    invoke-direct {v1}, Lb0/b;-><init>()V

    .line 63
    .line 64
    .line 65
    sput-object v1, La/a;->c:Lb0/b;

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_2
    move-object v1, v5

    .line 69
    :goto_3
    iget-object v2, v0, LW/c;->d:LW/a;

    .line 70
    .line 71
    invoke-interface {v2}, LW/a;->getLayoutDirection()LL0/k;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    iget-object v4, v7, LA/Z;->e:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v4, Landroid/graphics/Bitmap;

    .line 78
    .line 79
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    int-to-float v5, v5

    .line 84
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    int-to-float v4, v4

    .line 89
    invoke-static {v5, v4}, LY/d;->E(FF)J

    .line 90
    .line 91
    .line 92
    move-result-wide v4

    .line 93
    iget-object v15, v1, Lb0/b;->d:Lb0/a;

    .line 94
    .line 95
    iget-object v6, v15, Lb0/a;->a:LL0/b;

    .line 96
    .line 97
    iget-object v14, v15, Lb0/a;->b:LL0/k;

    .line 98
    .line 99
    iget-object v12, v15, Lb0/a;->c:LZ/p;

    .line 100
    .line 101
    iget-wide v10, v15, Lb0/a;->d:J

    .line 102
    .line 103
    iput-object v0, v15, Lb0/a;->a:LL0/b;

    .line 104
    .line 105
    iput-object v2, v15, Lb0/a;->b:LL0/k;

    .line 106
    .line 107
    iput-object v8, v15, Lb0/a;->c:LZ/p;

    .line 108
    .line 109
    iput-wide v4, v15, Lb0/a;->d:J

    .line 110
    .line 111
    invoke-virtual {v8}, LZ/c;->h()V

    .line 112
    .line 113
    .line 114
    sget-wide v4, LZ/t;->b:J

    .line 115
    .line 116
    invoke-interface {v1}, Lb0/d;->g()J

    .line 117
    .line 118
    .line 119
    move-result-wide v16

    .line 120
    const/16 v0, 0x3a

    .line 121
    .line 122
    move-object v9, v1

    .line 123
    move-wide/from16 v18, v10

    .line 124
    .line 125
    move-wide v10, v4

    .line 126
    move-object v4, v12

    .line 127
    move-wide/from16 v12, v16

    .line 128
    .line 129
    move-object v5, v14

    .line 130
    move v14, v0

    .line 131
    invoke-static/range {v9 .. v14}, Lb0/d;->K(Lb0/d;JJI)V

    .line 132
    .line 133
    .line 134
    const-wide v16, 0xff000000L

    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    invoke-static/range {v16 .. v17}, LZ/J;->d(J)J

    .line 140
    .line 141
    .line 142
    move-result-wide v10

    .line 143
    invoke-static {v3, v3}, LY/d;->E(FF)J

    .line 144
    .line 145
    .line 146
    move-result-wide v12

    .line 147
    const/16 v14, 0x78

    .line 148
    .line 149
    invoke-static/range {v9 .. v14}, Lb0/d;->K(Lb0/d;JJI)V

    .line 150
    .line 151
    .line 152
    invoke-static/range {v16 .. v17}, LZ/J;->d(J)J

    .line 153
    .line 154
    .line 155
    move-result-wide v9

    .line 156
    invoke-static {v3, v3}, LY/d;->z(FF)J

    .line 157
    .line 158
    .line 159
    move-result-wide v11

    .line 160
    const/16 v13, 0x78

    .line 161
    .line 162
    move-object v0, v1

    .line 163
    move-wide v1, v9

    .line 164
    move/from16 v3, p1

    .line 165
    .line 166
    move-object v10, v4

    .line 167
    move-object v9, v5

    .line 168
    move-wide v4, v11

    .line 169
    move-object v11, v6

    .line 170
    move v6, v13

    .line 171
    invoke-static/range {v0 .. v6}, Lb0/d;->Y(Lb0/d;JFJI)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v8}, LZ/c;->b()V

    .line 175
    .line 176
    .line 177
    iput-object v11, v15, Lb0/a;->a:LL0/b;

    .line 178
    .line 179
    iput-object v9, v15, Lb0/a;->b:LL0/k;

    .line 180
    .line 181
    iput-object v10, v15, Lb0/a;->c:LZ/p;

    .line 182
    .line 183
    move-wide/from16 v0, v18

    .line 184
    .line 185
    iput-wide v0, v15, Lb0/a;->d:J

    .line 186
    .line 187
    return-object v7
.end method

.method public static final E(II)Z
    .locals 0

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    :goto_0
    return p0
.end method

.method public static final F(II)Z
    .locals 0

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    :goto_0
    return p0
.end method

.method public static final G(F)F
    .locals 4

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    const-wide v2, 0x1ffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    and-long/2addr v0, v2

    .line 12
    const/4 v2, 0x3

    .line 13
    int-to-long v2, v2

    .line 14
    div-long/2addr v0, v2

    .line 15
    long-to-int v0, v0

    .line 16
    const v1, 0x2a510554

    .line 17
    .line 18
    .line 19
    add-int/2addr v0, v1

    .line 20
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    mul-float v1, v0, v0

    .line 25
    .line 26
    div-float v1, p0, v1

    .line 27
    .line 28
    sub-float v1, v0, v1

    .line 29
    .line 30
    const v2, 0x3eaaaaab

    .line 31
    .line 32
    .line 33
    mul-float/2addr v1, v2

    .line 34
    sub-float/2addr v0, v1

    .line 35
    mul-float v1, v0, v0

    .line 36
    .line 37
    div-float/2addr p0, v1

    .line 38
    sub-float p0, v0, p0

    .line 39
    .line 40
    mul-float/2addr p0, v2

    .line 41
    sub-float/2addr v0, p0

    .line 42
    return v0
.end method

.method public static final H()Lf0/e;
    .locals 11

    .line 1
    sget-object v0, LF1/a;->d:Lf0/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lf0/d;

    .line 7
    .line 8
    const-string v1, "Rounded.ArrowForward"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lf0/d;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget v1, Lf0/y;->a:I

    .line 14
    .line 15
    new-instance v1, LZ/Q;

    .line 16
    .line 17
    sget-wide v2, LZ/t;->b:J

    .line 18
    .line 19
    invoke-direct {v1, v2, v3}, LZ/Q;-><init>(J)V

    .line 20
    .line 21
    .line 22
    new-instance v2, LG/R0;

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-direct {v2, v3}, LG/R0;-><init>(I)V

    .line 26
    .line 27
    .line 28
    const/high16 v3, 0x40a00000    # 5.0f

    .line 29
    .line 30
    const/high16 v4, 0x41500000    # 13.0f

    .line 31
    .line 32
    invoke-virtual {v2, v3, v4}, LG/R0;->h(FF)V

    .line 33
    .line 34
    .line 35
    const v4, 0x4132b852    # 11.17f

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v4}, LG/R0;->e(F)V

    .line 39
    .line 40
    .line 41
    const v4, -0x3f63d70a    # -4.88f

    .line 42
    .line 43
    .line 44
    const v5, 0x409c28f6    # 4.88f

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v4, v5}, LG/R0;->g(FF)V

    .line 48
    .line 49
    .line 50
    const v7, -0x413851ec    # -0.39f

    .line 51
    .line 52
    .line 53
    const v8, 0x3f83d70a    # 1.03f

    .line 54
    .line 55
    .line 56
    const v5, -0x413851ec    # -0.39f

    .line 57
    .line 58
    .line 59
    const v6, 0x3ec7ae14    # 0.39f

    .line 60
    .line 61
    .line 62
    const/4 v9, 0x0

    .line 63
    const v10, 0x3fb5c28f    # 1.42f

    .line 64
    .line 65
    .line 66
    move-object v4, v2

    .line 67
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 68
    .line 69
    .line 70
    const v7, 0x3f828f5c    # 1.02f

    .line 71
    .line 72
    .line 73
    const v8, 0x3ec7ae14    # 0.39f

    .line 74
    .line 75
    .line 76
    const v5, 0x3ec7ae14    # 0.39f

    .line 77
    .line 78
    .line 79
    const v9, 0x3fb47ae1    # 1.41f

    .line 80
    .line 81
    .line 82
    const/4 v10, 0x0

    .line 83
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 84
    .line 85
    .line 86
    const v4, 0x40d2e148    # 6.59f

    .line 87
    .line 88
    .line 89
    const v5, -0x3f2d1eb8    # -6.59f

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2, v4, v5}, LG/R0;->g(FF)V

    .line 93
    .line 94
    .line 95
    const v7, 0x3ec7ae14    # 0.39f

    .line 96
    .line 97
    .line 98
    const v8, -0x407d70a4    # -1.02f

    .line 99
    .line 100
    .line 101
    const v5, 0x3ec7ae14    # 0.39f

    .line 102
    .line 103
    .line 104
    const v6, -0x413851ec    # -0.39f

    .line 105
    .line 106
    .line 107
    const/4 v9, 0x0

    .line 108
    const v10, -0x404b851f    # -1.41f

    .line 109
    .line 110
    .line 111
    move-object v4, v2

    .line 112
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 113
    .line 114
    .line 115
    const v4, -0x3f2d70a4    # -6.58f

    .line 116
    .line 117
    .line 118
    const v5, -0x3f2ccccd    # -6.6f

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v4, v5}, LG/R0;->g(FF)V

    .line 122
    .line 123
    .line 124
    const v7, -0x407d70a4    # -1.02f

    .line 125
    .line 126
    .line 127
    const v8, -0x413851ec    # -0.39f

    .line 128
    .line 129
    .line 130
    const v5, -0x413851ec    # -0.39f

    .line 131
    .line 132
    .line 133
    const v9, -0x404b851f    # -1.41f

    .line 134
    .line 135
    .line 136
    const/4 v10, 0x0

    .line 137
    move-object v4, v2

    .line 138
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 139
    .line 140
    .line 141
    const v7, -0x413851ec    # -0.39f

    .line 142
    .line 143
    .line 144
    const v8, 0x3f828f5c    # 1.02f

    .line 145
    .line 146
    .line 147
    const v6, 0x3ec7ae14    # 0.39f

    .line 148
    .line 149
    .line 150
    const/4 v9, 0x0

    .line 151
    const v10, 0x3fb47ae1    # 1.41f

    .line 152
    .line 153
    .line 154
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 155
    .line 156
    .line 157
    const v4, 0x41815c29    # 16.17f

    .line 158
    .line 159
    .line 160
    const/high16 v5, 0x41300000    # 11.0f

    .line 161
    .line 162
    invoke-virtual {v2, v4, v5}, LG/R0;->f(FF)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v2, v3}, LG/R0;->d(F)V

    .line 166
    .line 167
    .line 168
    const/high16 v7, -0x40800000    # -1.0f

    .line 169
    .line 170
    const v8, 0x3ee66666    # 0.45f

    .line 171
    .line 172
    .line 173
    const v5, -0x40f33333    # -0.55f

    .line 174
    .line 175
    .line 176
    const/4 v6, 0x0

    .line 177
    const/high16 v9, -0x40800000    # -1.0f

    .line 178
    .line 179
    const/high16 v10, 0x3f800000    # 1.0f

    .line 180
    .line 181
    move-object v4, v2

    .line 182
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 183
    .line 184
    .line 185
    const v3, 0x3ee66666    # 0.45f

    .line 186
    .line 187
    .line 188
    const/high16 v4, 0x3f800000    # 1.0f

    .line 189
    .line 190
    invoke-virtual {v2, v3, v4, v4, v4}, LG/R0;->i(FFFF)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v2}, LG/R0;->a()V

    .line 194
    .line 195
    .line 196
    iget-object v2, v2, LG/R0;->d:Ljava/util/ArrayList;

    .line 197
    .line 198
    invoke-static {v0, v2, v1}, Lf0/d;->a(Lf0/d;Ljava/util/ArrayList;LZ/Q;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0}, Lf0/d;->b()Lf0/e;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    sput-object v0, LF1/a;->d:Lf0/e;

    .line 206
    .line 207
    return-object v0
.end method

.method public static final I()Lf0/e;
    .locals 13

    .line 1
    sget-object v0, LF1/a;->e:Lf0/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lf0/d;

    .line 7
    .line 8
    const-string v1, "Rounded.Close"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lf0/d;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget v1, Lf0/y;->a:I

    .line 14
    .line 15
    new-instance v1, LZ/Q;

    .line 16
    .line 17
    sget-wide v2, LZ/t;->b:J

    .line 18
    .line 19
    invoke-direct {v1, v2, v3}, LZ/Q;-><init>(J)V

    .line 20
    .line 21
    .line 22
    new-instance v2, LG/R0;

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-direct {v2, v3}, LG/R0;-><init>(I)V

    .line 26
    .line 27
    .line 28
    const v3, 0x41926666    # 18.3f

    .line 29
    .line 30
    .line 31
    const v4, 0x40b6b852    # 5.71f

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v3, v4}, LG/R0;->h(FF)V

    .line 35
    .line 36
    .line 37
    const v7, -0x407d70a4    # -1.02f

    .line 38
    .line 39
    .line 40
    const v8, -0x413851ec    # -0.39f

    .line 41
    .line 42
    .line 43
    const v5, -0x413851ec    # -0.39f

    .line 44
    .line 45
    .line 46
    const v6, -0x413851ec    # -0.39f

    .line 47
    .line 48
    .line 49
    const v9, -0x404b851f    # -1.41f

    .line 50
    .line 51
    .line 52
    const/4 v10, 0x0

    .line 53
    move-object v4, v2

    .line 54
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 55
    .line 56
    .line 57
    const/high16 v3, 0x41400000    # 12.0f

    .line 58
    .line 59
    const v11, 0x412970a4    # 10.59f

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v3, v11}, LG/R0;->f(FF)V

    .line 63
    .line 64
    .line 65
    const v4, 0x40e3851f    # 7.11f

    .line 66
    .line 67
    .line 68
    const v12, 0x40b66666    # 5.7f

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v4, v12}, LG/R0;->f(FF)V

    .line 72
    .line 73
    .line 74
    move-object v4, v2

    .line 75
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 76
    .line 77
    .line 78
    const v7, -0x413851ec    # -0.39f

    .line 79
    .line 80
    .line 81
    const v8, 0x3f828f5c    # 1.02f

    .line 82
    .line 83
    .line 84
    const v6, 0x3ec7ae14    # 0.39f

    .line 85
    .line 86
    .line 87
    const/4 v9, 0x0

    .line 88
    const v10, 0x3fb47ae1    # 1.41f

    .line 89
    .line 90
    .line 91
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2, v11, v3}, LG/R0;->f(FF)V

    .line 95
    .line 96
    .line 97
    const v4, 0x41871eb8    # 16.89f

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2, v12, v4}, LG/R0;->f(FF)V

    .line 101
    .line 102
    .line 103
    move-object v4, v2

    .line 104
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 105
    .line 106
    .line 107
    const v7, 0x3f828f5c    # 1.02f

    .line 108
    .line 109
    .line 110
    const v8, 0x3ec7ae14    # 0.39f

    .line 111
    .line 112
    .line 113
    const v5, 0x3ec7ae14    # 0.39f

    .line 114
    .line 115
    .line 116
    const v9, 0x3fb47ae1    # 1.41f

    .line 117
    .line 118
    .line 119
    const/4 v10, 0x0

    .line 120
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 121
    .line 122
    .line 123
    const v11, 0x41568f5c    # 13.41f

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2, v3, v11}, LG/R0;->f(FF)V

    .line 127
    .line 128
    .line 129
    const v12, 0x409c7ae1    # 4.89f

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v12, v12}, LG/R0;->g(FF)V

    .line 133
    .line 134
    .line 135
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 136
    .line 137
    .line 138
    const v7, 0x3ec7ae14    # 0.39f

    .line 139
    .line 140
    .line 141
    const v8, -0x407d70a4    # -1.02f

    .line 142
    .line 143
    .line 144
    const v6, -0x413851ec    # -0.39f

    .line 145
    .line 146
    .line 147
    const/4 v9, 0x0

    .line 148
    const v10, -0x404b851f    # -1.41f

    .line 149
    .line 150
    .line 151
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v2, v11, v3}, LG/R0;->f(FF)V

    .line 155
    .line 156
    .line 157
    const v3, -0x3f63851f    # -4.89f

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2, v12, v3}, LG/R0;->g(FF)V

    .line 161
    .line 162
    .line 163
    const v7, 0x3ec28f5c    # 0.38f

    .line 164
    .line 165
    .line 166
    const v5, 0x3ec28f5c    # 0.38f

    .line 167
    .line 168
    .line 169
    const v6, -0x413d70a4    # -0.38f

    .line 170
    .line 171
    .line 172
    const v10, -0x404ccccd    # -1.4f

    .line 173
    .line 174
    .line 175
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2}, LG/R0;->a()V

    .line 179
    .line 180
    .line 181
    iget-object v2, v2, LG/R0;->d:Ljava/util/ArrayList;

    .line 182
    .line 183
    invoke-static {v0, v2, v1}, Lf0/d;->a(Lf0/d;Ljava/util/ArrayList;LZ/Q;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0}, Lf0/d;->b()Lf0/e;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    sput-object v0, LF1/a;->e:Lf0/e;

    .line 191
    .line 192
    return-object v0
.end method

.method public static final J()Lf0/e;
    .locals 18

    .line 1
    sget-object v0, LF1/a;->f:Lf0/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lf0/d;

    .line 7
    .line 8
    const-string v1, "Rounded.Dns"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lf0/d;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget v1, Lf0/y;->a:I

    .line 14
    .line 15
    new-instance v1, LZ/Q;

    .line 16
    .line 17
    sget-wide v2, LZ/t;->b:J

    .line 18
    .line 19
    invoke-direct {v1, v2, v3}, LZ/Q;-><init>(J)V

    .line 20
    .line 21
    .line 22
    new-instance v2, LG/R0;

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-direct {v2, v3}, LG/R0;-><init>(I)V

    .line 26
    .line 27
    .line 28
    const/high16 v3, 0x41980000    # 19.0f

    .line 29
    .line 30
    const/high16 v4, 0x41500000    # 13.0f

    .line 31
    .line 32
    invoke-virtual {v2, v3, v4}, LG/R0;->h(FF)V

    .line 33
    .line 34
    .line 35
    const/high16 v11, 0x40a00000    # 5.0f

    .line 36
    .line 37
    invoke-virtual {v2, v11}, LG/R0;->d(F)V

    .line 38
    .line 39
    .line 40
    const/high16 v7, -0x40000000    # -2.0f

    .line 41
    .line 42
    const v8, 0x3f666666    # 0.9f

    .line 43
    .line 44
    .line 45
    const v5, -0x40733333    # -1.1f

    .line 46
    .line 47
    .line 48
    const/4 v6, 0x0

    .line 49
    const/high16 v9, -0x40000000    # -2.0f

    .line 50
    .line 51
    const/high16 v10, 0x40000000    # 2.0f

    .line 52
    .line 53
    move-object v4, v2

    .line 54
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 55
    .line 56
    .line 57
    const/high16 v12, 0x40800000    # 4.0f

    .line 58
    .line 59
    invoke-virtual {v2, v12}, LG/R0;->k(F)V

    .line 60
    .line 61
    .line 62
    const v7, 0x3f666666    # 0.9f

    .line 63
    .line 64
    .line 65
    const/high16 v8, 0x40000000    # 2.0f

    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    const v6, 0x3f8ccccd    # 1.1f

    .line 69
    .line 70
    .line 71
    const/high16 v9, 0x40000000    # 2.0f

    .line 72
    .line 73
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 74
    .line 75
    .line 76
    const/high16 v13, 0x41600000    # 14.0f

    .line 77
    .line 78
    invoke-virtual {v2, v13}, LG/R0;->e(F)V

    .line 79
    .line 80
    .line 81
    const/high16 v7, 0x40000000    # 2.0f

    .line 82
    .line 83
    const v8, -0x4099999a    # -0.9f

    .line 84
    .line 85
    .line 86
    const v5, 0x3f8ccccd    # 1.1f

    .line 87
    .line 88
    .line 89
    const/4 v6, 0x0

    .line 90
    const/high16 v10, -0x40000000    # -2.0f

    .line 91
    .line 92
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 93
    .line 94
    .line 95
    const/high16 v4, -0x3f800000    # -4.0f

    .line 96
    .line 97
    invoke-virtual {v2, v4}, LG/R0;->k(F)V

    .line 98
    .line 99
    .line 100
    const v7, -0x4099999a    # -0.9f

    .line 101
    .line 102
    .line 103
    const/high16 v8, -0x40000000    # -2.0f

    .line 104
    .line 105
    const/4 v5, 0x0

    .line 106
    const v6, -0x40733333    # -1.1f

    .line 107
    .line 108
    .line 109
    const/high16 v9, -0x40000000    # -2.0f

    .line 110
    .line 111
    move-object v4, v2

    .line 112
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2}, LG/R0;->a()V

    .line 116
    .line 117
    .line 118
    const/high16 v14, 0x40e00000    # 7.0f

    .line 119
    .line 120
    invoke-virtual {v2, v14, v3}, LG/R0;->h(FF)V

    .line 121
    .line 122
    .line 123
    const/high16 v7, -0x40000000    # -2.0f

    .line 124
    .line 125
    const v8, -0x4099999a    # -0.9f

    .line 126
    .line 127
    .line 128
    const v5, -0x40733333    # -1.1f

    .line 129
    .line 130
    .line 131
    const/4 v6, 0x0

    .line 132
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 133
    .line 134
    .line 135
    const v15, 0x3f666666    # 0.9f

    .line 136
    .line 137
    .line 138
    const/high16 v9, 0x40000000    # 2.0f

    .line 139
    .line 140
    invoke-virtual {v2, v15, v10, v9, v10}, LG/R0;->i(FFFF)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2, v9, v15, v9, v9}, LG/R0;->i(FFFF)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v2, v8, v9, v10, v9}, LG/R0;->i(FFFF)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v2}, LG/R0;->a()V

    .line 150
    .line 151
    .line 152
    const/high16 v4, 0x40400000    # 3.0f

    .line 153
    .line 154
    invoke-virtual {v2, v3, v4}, LG/R0;->h(FF)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2, v11}, LG/R0;->d(F)V

    .line 158
    .line 159
    .line 160
    const v3, 0x3f666666    # 0.9f

    .line 161
    .line 162
    .line 163
    const/high16 v16, -0x40000000    # -2.0f

    .line 164
    .line 165
    const/high16 v17, 0x40000000    # 2.0f

    .line 166
    .line 167
    move-object v4, v2

    .line 168
    move v8, v3

    .line 169
    move v3, v9

    .line 170
    move/from16 v9, v16

    .line 171
    .line 172
    move/from16 v10, v17

    .line 173
    .line 174
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2, v12}, LG/R0;->k(F)V

    .line 178
    .line 179
    .line 180
    const v7, 0x3f666666    # 0.9f

    .line 181
    .line 182
    .line 183
    const/high16 v8, 0x40000000    # 2.0f

    .line 184
    .line 185
    const/4 v5, 0x0

    .line 186
    const v6, 0x3f8ccccd    # 1.1f

    .line 187
    .line 188
    .line 189
    const/high16 v9, 0x40000000    # 2.0f

    .line 190
    .line 191
    const/high16 v10, 0x40000000    # 2.0f

    .line 192
    .line 193
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v2, v13}, LG/R0;->e(F)V

    .line 197
    .line 198
    .line 199
    const/high16 v7, 0x40000000    # 2.0f

    .line 200
    .line 201
    const v8, -0x4099999a    # -0.9f

    .line 202
    .line 203
    .line 204
    const v5, 0x3f8ccccd    # 1.1f

    .line 205
    .line 206
    .line 207
    const/4 v6, 0x0

    .line 208
    const/high16 v10, -0x40000000    # -2.0f

    .line 209
    .line 210
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v2, v11}, LG/R0;->j(F)V

    .line 214
    .line 215
    .line 216
    const v7, -0x4099999a    # -0.9f

    .line 217
    .line 218
    .line 219
    const/high16 v8, -0x40000000    # -2.0f

    .line 220
    .line 221
    const/4 v5, 0x0

    .line 222
    const v6, -0x40733333    # -1.1f

    .line 223
    .line 224
    .line 225
    const/high16 v9, -0x40000000    # -2.0f

    .line 226
    .line 227
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2}, LG/R0;->a()V

    .line 231
    .line 232
    .line 233
    const/high16 v4, 0x41100000    # 9.0f

    .line 234
    .line 235
    invoke-virtual {v2, v14, v4}, LG/R0;->h(FF)V

    .line 236
    .line 237
    .line 238
    const/high16 v7, -0x40000000    # -2.0f

    .line 239
    .line 240
    const v8, -0x4099999a    # -0.9f

    .line 241
    .line 242
    .line 243
    const v5, -0x40733333    # -1.1f

    .line 244
    .line 245
    .line 246
    const/4 v6, 0x0

    .line 247
    move-object v4, v2

    .line 248
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 249
    .line 250
    .line 251
    const/high16 v4, -0x40000000    # -2.0f

    .line 252
    .line 253
    invoke-virtual {v2, v15, v4, v3, v4}, LG/R0;->i(FFFF)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v2, v3, v15, v3, v3}, LG/R0;->i(FFFF)V

    .line 257
    .line 258
    .line 259
    const v5, -0x4099999a    # -0.9f

    .line 260
    .line 261
    .line 262
    invoke-virtual {v2, v5, v3, v4, v3}, LG/R0;->i(FFFF)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v2}, LG/R0;->a()V

    .line 266
    .line 267
    .line 268
    iget-object v2, v2, LG/R0;->d:Ljava/util/ArrayList;

    .line 269
    .line 270
    invoke-static {v0, v2, v1}, Lf0/d;->a(Lf0/d;Ljava/util/ArrayList;LZ/Q;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v0}, Lf0/d;->b()Lf0/e;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    sput-object v0, LF1/a;->f:Lf0/e;

    .line 278
    .line 279
    return-object v0
.end method

.method public static final K(Landroid/text/Layout;ILandroid/graphics/Paint;)F
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineLeft(I)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, LA0/I;->a:LA0/G;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisCount(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-lez v1, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphDirection(I)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v3, 0x1

    .line 19
    if-ne v1, v3, :cond_2

    .line 20
    .line 21
    cmpg-float v1, v0, v2

    .line 22
    .line 23
    if-gez v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineStart(I)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisStart(I)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    add-int/2addr v2, v1

    .line 34
    invoke-virtual {p0, v2}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    sub-float/2addr v1, v0

    .line 39
    const-string v2, "\u2026"

    .line 40
    .line 41
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    add-float/2addr p2, v1

    .line 46
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphAlignment(I)Landroid/text/Layout$Alignment;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-nez p1, :cond_0

    .line 51
    .line 52
    const/4 p1, -0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    sget-object v1, LC0/d;->a:[I

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    aget p1, v1, p1

    .line 61
    .line 62
    :goto_0
    if-ne p1, v3, :cond_1

    .line 63
    .line 64
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    int-to-float p0, p0

    .line 73
    sub-float/2addr p0, p2

    .line 74
    const/high16 p2, 0x40000000    # 2.0f

    .line 75
    .line 76
    div-float/2addr p0, p2

    .line 77
    :goto_1
    add-float/2addr p0, p1

    .line 78
    goto :goto_2

    .line 79
    :cond_1
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    int-to-float p0, p0

    .line 88
    sub-float/2addr p0, p2

    .line 89
    goto :goto_1

    .line 90
    :goto_2
    return p0

    .line 91
    :cond_2
    return v2
.end method

.method public static final L(Landroid/text/Layout;ILandroid/graphics/Paint;)F
    .locals 3

    .line 1
    sget-object v0, LA0/I;->a:LA0/G;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisCount(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphDirection(I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, -0x1

    .line 14
    if-ne v0, v1, :cond_2

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    int-to-float v0, v0

    .line 21
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    cmpg-float v0, v0, v2

    .line 26
    .line 27
    if-gez v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineStart(I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisStart(I)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    add-int/2addr v2, v0

    .line 38
    invoke-virtual {p0, v2}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    sub-float/2addr v2, v0

    .line 47
    const-string v0, "\u2026"

    .line 48
    .line 49
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    add-float/2addr p2, v2

    .line 54
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphAlignment(I)Landroid/text/Layout$Alignment;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-nez v0, :cond_0

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    sget-object v1, LC0/d;->a:[I

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    aget v1, v1, v0

    .line 68
    .line 69
    :goto_0
    const/4 v0, 0x1

    .line 70
    if-ne v1, v0, :cond_1

    .line 71
    .line 72
    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    int-to-float v0, v0

    .line 77
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    sub-float/2addr v0, p1

    .line 82
    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    int-to-float p0, p0

    .line 87
    sub-float/2addr p0, p2

    .line 88
    const/high16 p1, 0x40000000    # 2.0f

    .line 89
    .line 90
    div-float/2addr p0, p1

    .line 91
    :goto_1
    sub-float/2addr v0, p0

    .line 92
    goto :goto_2

    .line 93
    :cond_1
    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    int-to-float v0, v0

    .line 98
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    sub-float/2addr v0, p1

    .line 103
    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    int-to-float p0, p0

    .line 108
    sub-float/2addr p0, p2

    .line 109
    goto :goto_1

    .line 110
    :goto_2
    return v0

    .line 111
    :cond_2
    const/4 p0, 0x0

    .line 112
    return p0
.end method

.method public static final M()Lf0/e;
    .locals 22

    .line 1
    const v0, 0x418370a4    # 16.43f

    .line 2
    .line 3
    .line 4
    const/high16 v1, 0x41c00000    # 24.0f

    .line 5
    .line 6
    const/high16 v2, 0x40600000    # 3.5f

    .line 7
    .line 8
    const/high16 v3, 0x40000000    # 2.0f

    .line 9
    .line 10
    const v4, 0x3f666666    # 0.9f

    .line 11
    .line 12
    .line 13
    const/high16 v5, -0x40000000    # -2.0f

    .line 14
    .line 15
    const/high16 v6, 0x41500000    # 13.0f

    .line 16
    .line 17
    const/high16 v7, 0x41880000    # 17.0f

    .line 18
    .line 19
    const/high16 v8, 0x41900000    # 18.0f

    .line 20
    .line 21
    const/high16 v9, 0x41400000    # 12.0f

    .line 22
    .line 23
    const/4 v10, 0x0

    .line 24
    sget-object v11, LF1/a;->g:Lf0/e;

    .line 25
    .line 26
    if-eqz v11, :cond_0

    .line 27
    .line 28
    return-object v11

    .line 29
    :cond_0
    new-instance v11, Lf0/d;

    .line 30
    .line 31
    const-string v12, "Rounded.Groups"

    .line 32
    .line 33
    invoke-direct {v11, v12}, Lf0/d;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget v12, Lf0/y;->a:I

    .line 37
    .line 38
    new-instance v12, LZ/Q;

    .line 39
    .line 40
    sget-wide v13, LZ/t;->b:J

    .line 41
    .line 42
    invoke-direct {v12, v13, v14}, LZ/Q;-><init>(J)V

    .line 43
    .line 44
    .line 45
    new-instance v13, LG/R0;

    .line 46
    .line 47
    const/4 v14, 0x1

    .line 48
    invoke-direct {v13, v14}, LG/R0;-><init>(I)V

    .line 49
    .line 50
    .line 51
    const/high16 v14, 0x414c0000    # 12.75f

    .line 52
    .line 53
    invoke-virtual {v13, v9, v14}, LG/R0;->h(FF)V

    .line 54
    .line 55
    .line 56
    const v18, 0x40447ae1    # 3.07f

    .line 57
    .line 58
    .line 59
    const v19, 0x3ec7ae14    # 0.39f

    .line 60
    .line 61
    .line 62
    const v20, 0x4087ae14    # 4.24f

    .line 63
    .line 64
    .line 65
    const v21, 0x3f666666    # 0.9f

    .line 66
    .line 67
    .line 68
    const v16, 0x3fd0a3d7    # 1.63f

    .line 69
    .line 70
    .line 71
    const/16 v17, 0x0

    .line 72
    .line 73
    move-object v15, v13

    .line 74
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 75
    .line 76
    .line 77
    const v18, 0x3fe147ae    # 1.76f

    .line 78
    .line 79
    .line 80
    const v19, 0x3fc7ae14    # 1.56f

    .line 81
    .line 82
    .line 83
    const v20, 0x3fe147ae    # 1.76f

    .line 84
    .line 85
    .line 86
    const v21, 0x402eb852    # 2.73f

    .line 87
    .line 88
    .line 89
    const v16, 0x3f8a3d71    # 1.08f

    .line 90
    .line 91
    .line 92
    const v17, 0x3ef5c28f    # 0.48f

    .line 93
    .line 94
    .line 95
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v13, v8, v7}, LG/R0;->f(FF)V

    .line 99
    .line 100
    .line 101
    const v18, -0x4119999a    # -0.45f

    .line 102
    .line 103
    .line 104
    const/high16 v19, 0x3f800000    # 1.0f

    .line 105
    .line 106
    const/high16 v20, -0x40800000    # -1.0f

    .line 107
    .line 108
    const/high16 v21, 0x3f800000    # 1.0f

    .line 109
    .line 110
    const/16 v16, 0x0

    .line 111
    .line 112
    const v17, 0x3f0ccccd    # 0.55f

    .line 113
    .line 114
    .line 115
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 116
    .line 117
    .line 118
    const/high16 v14, 0x40e00000    # 7.0f

    .line 119
    .line 120
    invoke-virtual {v13, v14}, LG/R0;->d(F)V

    .line 121
    .line 122
    .line 123
    const/high16 v18, -0x40800000    # -1.0f

    .line 124
    .line 125
    const v19, -0x4119999a    # -0.45f

    .line 126
    .line 127
    .line 128
    const/high16 v21, -0x40800000    # -1.0f

    .line 129
    .line 130
    const v16, -0x40f33333    # -0.55f

    .line 131
    .line 132
    .line 133
    const/16 v17, 0x0

    .line 134
    .line 135
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 136
    .line 137
    .line 138
    const v14, -0x40e3d70a    # -0.61f

    .line 139
    .line 140
    .line 141
    invoke-virtual {v13, v10, v14}, LG/R0;->g(FF)V

    .line 142
    .line 143
    .line 144
    const v18, 0x3f2e147b    # 0.68f

    .line 145
    .line 146
    .line 147
    const v19, -0x3fef5c29    # -2.26f

    .line 148
    .line 149
    .line 150
    const v20, 0x3fe147ae    # 1.76f

    .line 151
    .line 152
    .line 153
    const v21, -0x3fd147ae    # -2.73f

    .line 154
    .line 155
    .line 156
    const/16 v16, 0x0

    .line 157
    .line 158
    const v17, -0x4068f5c3    # -1.18f

    .line 159
    .line 160
    .line 161
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 162
    .line 163
    .line 164
    const v18, 0x4125eb85    # 10.37f

    .line 165
    .line 166
    .line 167
    const/high16 v19, 0x414c0000    # 12.75f

    .line 168
    .line 169
    const/high16 v20, 0x41400000    # 12.0f

    .line 170
    .line 171
    const/high16 v21, 0x414c0000    # 12.75f

    .line 172
    .line 173
    const v16, 0x410ee148    # 8.93f

    .line 174
    .line 175
    .line 176
    const v17, 0x41523d71    # 13.14f

    .line 177
    .line 178
    .line 179
    invoke-virtual/range {v15 .. v21}, LG/R0;->b(FFFFFF)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v13}, LG/R0;->a()V

    .line 183
    .line 184
    .line 185
    const/high16 v14, 0x40800000    # 4.0f

    .line 186
    .line 187
    invoke-virtual {v13, v14, v6}, LG/R0;->h(FF)V

    .line 188
    .line 189
    .line 190
    const/high16 v18, 0x40000000    # 2.0f

    .line 191
    .line 192
    const v19, -0x4099999a    # -0.9f

    .line 193
    .line 194
    .line 195
    const/high16 v20, 0x40000000    # 2.0f

    .line 196
    .line 197
    const/high16 v21, -0x40000000    # -2.0f

    .line 198
    .line 199
    const v16, 0x3f8ccccd    # 1.1f

    .line 200
    .line 201
    .line 202
    const/16 v17, 0x0

    .line 203
    .line 204
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 205
    .line 206
    .line 207
    const v18, -0x4099999a    # -0.9f

    .line 208
    .line 209
    .line 210
    const/high16 v19, -0x40000000    # -2.0f

    .line 211
    .line 212
    const/high16 v20, -0x40000000    # -2.0f

    .line 213
    .line 214
    const/16 v16, 0x0

    .line 215
    .line 216
    const v17, -0x40733333    # -1.1f

    .line 217
    .line 218
    .line 219
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v13, v5, v4, v5, v3}, LG/R0;->i(FFFF)V

    .line 223
    .line 224
    .line 225
    const v18, 0x4039999a    # 2.9f

    .line 226
    .line 227
    .line 228
    const/high16 v19, 0x41500000    # 13.0f

    .line 229
    .line 230
    const/high16 v20, 0x40800000    # 4.0f

    .line 231
    .line 232
    const/high16 v21, 0x41500000    # 13.0f

    .line 233
    .line 234
    const/high16 v16, 0x40000000    # 2.0f

    .line 235
    .line 236
    const v17, 0x4141999a    # 12.1f

    .line 237
    .line 238
    .line 239
    invoke-virtual/range {v15 .. v21}, LG/R0;->b(FFFFFF)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v13}, LG/R0;->a()V

    .line 243
    .line 244
    .line 245
    const v14, 0x40a428f6    # 5.13f

    .line 246
    .line 247
    .line 248
    const v15, 0x4161999a    # 14.1f

    .line 249
    .line 250
    .line 251
    invoke-virtual {v13, v14, v15}, LG/R0;->h(FF)V

    .line 252
    .line 253
    .line 254
    const v18, 0x408c7ae1    # 4.39f

    .line 255
    .line 256
    .line 257
    const/high16 v19, 0x41600000    # 14.0f

    .line 258
    .line 259
    const/high16 v21, 0x41600000    # 14.0f

    .line 260
    .line 261
    const v16, 0x409851ec    # 4.76f

    .line 262
    .line 263
    .line 264
    const v17, 0x4160a3d7    # 14.04f

    .line 265
    .line 266
    .line 267
    move-object v15, v13

    .line 268
    invoke-virtual/range {v15 .. v21}, LG/R0;->b(FFFFFF)V

    .line 269
    .line 270
    .line 271
    const v18, -0x4008f5c3    # -1.93f

    .line 272
    .line 273
    .line 274
    const v19, 0x3e570a3d    # 0.21f

    .line 275
    .line 276
    .line 277
    const v20, -0x3fce147b    # -2.78f

    .line 278
    .line 279
    .line 280
    const v21, 0x3f147ae1    # 0.58f

    .line 281
    .line 282
    .line 283
    const v16, -0x40828f5c    # -0.99f

    .line 284
    .line 285
    .line 286
    const/16 v17, 0x0

    .line 287
    .line 288
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 289
    .line 290
    .line 291
    const/16 v18, 0x0

    .line 292
    .line 293
    const v19, 0x4179eb85    # 15.62f

    .line 294
    .line 295
    .line 296
    const/16 v20, 0x0

    .line 297
    .line 298
    const v21, 0x418370a4    # 16.43f

    .line 299
    .line 300
    .line 301
    const v16, 0x3ef5c28f    # 0.48f

    .line 302
    .line 303
    .line 304
    const v17, 0x416e6666    # 14.9f

    .line 305
    .line 306
    .line 307
    invoke-virtual/range {v15 .. v21}, LG/R0;->b(FFFFFF)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v13, v10, v7}, LG/R0;->f(FF)V

    .line 311
    .line 312
    .line 313
    const v18, 0x3ee66666    # 0.45f

    .line 314
    .line 315
    .line 316
    const/high16 v19, 0x3f800000    # 1.0f

    .line 317
    .line 318
    const/high16 v20, 0x3f800000    # 1.0f

    .line 319
    .line 320
    const/high16 v21, 0x3f800000    # 1.0f

    .line 321
    .line 322
    const/16 v16, 0x0

    .line 323
    .line 324
    const v17, 0x3f0ccccd    # 0.55f

    .line 325
    .line 326
    .line 327
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v13, v2, v10}, LG/R0;->g(FF)V

    .line 331
    .line 332
    .line 333
    const v7, -0x4031eb85    # -1.61f

    .line 334
    .line 335
    .line 336
    invoke-virtual {v13, v7}, LG/R0;->k(F)V

    .line 337
    .line 338
    .line 339
    const v18, 0x40975c29    # 4.73f

    .line 340
    .line 341
    .line 342
    const v19, 0x416c7ae1    # 14.78f

    .line 343
    .line 344
    .line 345
    const v20, 0x40a428f6    # 5.13f

    .line 346
    .line 347
    .line 348
    const v21, 0x4161999a    # 14.1f

    .line 349
    .line 350
    .line 351
    const/high16 v16, 0x40900000    # 4.5f

    .line 352
    .line 353
    const v17, 0x4178f5c3    # 15.56f

    .line 354
    .line 355
    .line 356
    invoke-virtual/range {v15 .. v21}, LG/R0;->b(FFFFFF)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v13}, LG/R0;->a()V

    .line 360
    .line 361
    .line 362
    const/high16 v7, 0x41a00000    # 20.0f

    .line 363
    .line 364
    invoke-virtual {v13, v7, v6}, LG/R0;->h(FF)V

    .line 365
    .line 366
    .line 367
    const/high16 v18, 0x40000000    # 2.0f

    .line 368
    .line 369
    const v19, -0x4099999a    # -0.9f

    .line 370
    .line 371
    .line 372
    const/high16 v20, 0x40000000    # 2.0f

    .line 373
    .line 374
    const/high16 v21, -0x40000000    # -2.0f

    .line 375
    .line 376
    const v16, 0x3f8ccccd    # 1.1f

    .line 377
    .line 378
    .line 379
    const/16 v17, 0x0

    .line 380
    .line 381
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 382
    .line 383
    .line 384
    const v18, -0x4099999a    # -0.9f

    .line 385
    .line 386
    .line 387
    const/high16 v19, -0x40000000    # -2.0f

    .line 388
    .line 389
    const/high16 v20, -0x40000000    # -2.0f

    .line 390
    .line 391
    const/16 v16, 0x0

    .line 392
    .line 393
    const v17, -0x40733333    # -1.1f

    .line 394
    .line 395
    .line 396
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v13, v5, v4, v5, v3}, LG/R0;->i(FFFF)V

    .line 400
    .line 401
    .line 402
    const v18, 0x41973333    # 18.9f

    .line 403
    .line 404
    .line 405
    const/high16 v19, 0x41500000    # 13.0f

    .line 406
    .line 407
    const/high16 v20, 0x41a00000    # 20.0f

    .line 408
    .line 409
    const/high16 v21, 0x41500000    # 13.0f

    .line 410
    .line 411
    const/high16 v16, 0x41900000    # 18.0f

    .line 412
    .line 413
    const v17, 0x4141999a    # 12.1f

    .line 414
    .line 415
    .line 416
    invoke-virtual/range {v15 .. v21}, LG/R0;->b(FFFFFF)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v13}, LG/R0;->a()V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v13, v1, v0}, LG/R0;->h(FF)V

    .line 423
    .line 424
    .line 425
    const v18, -0x410a3d71    # -0.48f

    .line 426
    .line 427
    .line 428
    const v19, -0x403c28f6    # -1.53f

    .line 429
    .line 430
    .line 431
    const v20, -0x4063d70a    # -1.22f

    .line 432
    .line 433
    .line 434
    const v21, -0x40133333    # -1.85f

    .line 435
    .line 436
    .line 437
    const/16 v16, 0x0

    .line 438
    .line 439
    const v17, -0x40b0a3d7    # -0.81f

    .line 440
    .line 441
    .line 442
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 443
    .line 444
    .line 445
    const v18, 0x41a7eb85    # 20.99f

    .line 446
    .line 447
    .line 448
    const/high16 v19, 0x41600000    # 14.0f

    .line 449
    .line 450
    const/high16 v20, 0x41a00000    # 20.0f

    .line 451
    .line 452
    const/high16 v21, 0x41600000    # 14.0f

    .line 453
    .line 454
    const v16, 0x41af70a4    # 21.93f

    .line 455
    .line 456
    .line 457
    const v17, 0x41635c29    # 14.21f

    .line 458
    .line 459
    .line 460
    invoke-virtual/range {v15 .. v21}, LG/R0;->b(FFFFFF)V

    .line 461
    .line 462
    .line 463
    const v18, -0x40bd70a4    # -0.76f

    .line 464
    .line 465
    .line 466
    const v19, 0x3d23d70a    # 0.04f

    .line 467
    .line 468
    .line 469
    const v20, -0x406f5c29    # -1.13f

    .line 470
    .line 471
    .line 472
    const v21, 0x3dcccccd    # 0.1f

    .line 473
    .line 474
    .line 475
    const v16, -0x413851ec    # -0.39f

    .line 476
    .line 477
    .line 478
    const/16 v17, 0x0

    .line 479
    .line 480
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 481
    .line 482
    .line 483
    const v18, 0x3f2147ae    # 0.63f

    .line 484
    .line 485
    .line 486
    const v19, 0x3fbae148    # 1.46f

    .line 487
    .line 488
    .line 489
    const v20, 0x3f2147ae    # 0.63f

    .line 490
    .line 491
    .line 492
    const v21, 0x40128f5c    # 2.29f

    .line 493
    .line 494
    .line 495
    const v16, 0x3ecccccd    # 0.4f

    .line 496
    .line 497
    .line 498
    const v17, 0x3f2e147b    # 0.68f

    .line 499
    .line 500
    .line 501
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v13, v8}, LG/R0;->j(F)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v13, v2, v10}, LG/R0;->g(FF)V

    .line 508
    .line 509
    .line 510
    const/high16 v18, 0x3f800000    # 1.0f

    .line 511
    .line 512
    const v19, -0x4119999a    # -0.45f

    .line 513
    .line 514
    .line 515
    const/high16 v20, 0x3f800000    # 1.0f

    .line 516
    .line 517
    const/high16 v21, -0x40800000    # -1.0f

    .line 518
    .line 519
    const v16, 0x3f0ccccd    # 0.55f

    .line 520
    .line 521
    .line 522
    const/16 v17, 0x0

    .line 523
    .line 524
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v13, v1, v0}, LG/R0;->f(FF)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v13}, LG/R0;->a()V

    .line 531
    .line 532
    .line 533
    const/high16 v0, 0x40c00000    # 6.0f

    .line 534
    .line 535
    invoke-virtual {v13, v9, v0}, LG/R0;->h(FF)V

    .line 536
    .line 537
    .line 538
    const/high16 v18, 0x40400000    # 3.0f

    .line 539
    .line 540
    const v19, 0x3fab851f    # 1.34f

    .line 541
    .line 542
    .line 543
    const/high16 v20, 0x40400000    # 3.0f

    .line 544
    .line 545
    const/high16 v21, 0x40400000    # 3.0f

    .line 546
    .line 547
    const v16, 0x3fd47ae1    # 1.66f

    .line 548
    .line 549
    .line 550
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 551
    .line 552
    .line 553
    const v18, -0x40547ae1    # -1.34f

    .line 554
    .line 555
    .line 556
    const/high16 v19, 0x40400000    # 3.0f

    .line 557
    .line 558
    const/high16 v20, -0x3fc00000    # -3.0f

    .line 559
    .line 560
    const/16 v16, 0x0

    .line 561
    .line 562
    const v17, 0x3fd47ae1    # 1.66f

    .line 563
    .line 564
    .line 565
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 566
    .line 567
    .line 568
    const v0, -0x40547ae1    # -1.34f

    .line 569
    .line 570
    .line 571
    const/high16 v1, -0x3fc00000    # -3.0f

    .line 572
    .line 573
    invoke-virtual {v13, v1, v0, v1, v1}, LG/R0;->i(FFFF)V

    .line 574
    .line 575
    .line 576
    const v18, 0x412570a4    # 10.34f

    .line 577
    .line 578
    .line 579
    const/high16 v19, 0x40c00000    # 6.0f

    .line 580
    .line 581
    const/high16 v20, 0x41400000    # 12.0f

    .line 582
    .line 583
    const/high16 v21, 0x40c00000    # 6.0f

    .line 584
    .line 585
    const/high16 v16, 0x41100000    # 9.0f

    .line 586
    .line 587
    const v17, 0x40eae148    # 7.34f

    .line 588
    .line 589
    .line 590
    invoke-virtual/range {v15 .. v21}, LG/R0;->b(FFFFFF)V

    .line 591
    .line 592
    .line 593
    invoke-virtual {v13}, LG/R0;->a()V

    .line 594
    .line 595
    .line 596
    iget-object v0, v13, LG/R0;->d:Ljava/util/ArrayList;

    .line 597
    .line 598
    invoke-static {v11, v0, v12}, Lf0/d;->a(Lf0/d;Ljava/util/ArrayList;LZ/Q;)V

    .line 599
    .line 600
    .line 601
    invoke-virtual {v11}, Lf0/d;->b()Lf0/e;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    sput-object v0, LF1/a;->g:Lf0/e;

    .line 606
    .line 607
    return-object v0
.end method

.method public static final N(D)J
    .locals 2

    .line 1
    const-wide v0, 0x100000000L

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    double-to-float p0, p0

    .line 7
    invoke-static {p0, v0, v1}, LF1/a;->V(FJ)J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method public static final O(I)J
    .locals 2

    .line 1
    const-wide v0, 0x100000000L

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    int-to-float p0, p0

    .line 7
    invoke-static {p0, v0, v1}, LF1/a;->V(FJ)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public static final P(Lk0/i;)Z
    .locals 5

    .line 1
    iget-object p0, p0, Lk0/i;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    check-cast v3, Lk0/s;

    .line 16
    .line 17
    iget v3, v3, Lk0/s;->i:I

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    invoke-static {v3, v4}, Lk0/q;->e(II)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v1, 0x1

    .line 31
    :goto_1
    return v1
.end method

.method public static final Q(J)Z
    .locals 2

    .line 1
    sget-object v0, LL0/m;->b:[LL0/n;

    .line 2
    .line 3
    const-wide v0, 0xff00000000L

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    and-long/2addr p0, v0

    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    cmp-long p0, p0, v0

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    :goto_0
    return p0
.end method

.method public static R(Lkotlin/jvm/functions/Function2;)LK1/g;
    .locals 1

    .line 1
    new-instance v0, LK1/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0, v0}, LY/h;->l(Lkotlin/jvm/functions/Function2;Lv1/d;Lv1/d;)Lv1/d;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iput-object p0, v0, LK1/g;->f:Lv1/d;

    .line 11
    .line 12
    return-object v0
.end method

.method public static S(Landroid/content/Context;Landroid/net/Uri;)Ljava/nio/MappedByteBuffer;
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    :try_start_0
    const-string v1, "r"

    .line 7
    .line 8
    invoke-virtual {p0, p1, v1, v0}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-nez p0, :cond_1

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    :cond_0
    return-object v0

    .line 20
    :cond_1
    :try_start_1
    new-instance p1, Ljava/io/FileInputStream;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {p1, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    .line 28
    .line 29
    :try_start_2
    invoke-virtual {p1}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->size()J

    .line 34
    .line 35
    .line 36
    move-result-wide v6

    .line 37
    sget-object v3, Ljava/nio/channels/FileChannel$MapMode;->READ_ONLY:Ljava/nio/channels/FileChannel$MapMode;

    .line 38
    .line 39
    const-wide/16 v4, 0x0

    .line 40
    .line 41
    invoke-virtual/range {v2 .. v7}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    .line 42
    .line 43
    .line 44
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 45
    :try_start_3
    invoke-virtual {p1}, Ljava/io/FileInputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 46
    .line 47
    .line 48
    :try_start_4
    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 49
    .line 50
    .line 51
    return-object v1

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_1

    .line 54
    :catchall_1
    move-exception v1

    .line 55
    :try_start_5
    invoke-virtual {p1}, Ljava/io/FileInputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catchall_2
    move-exception p1

    .line 60
    :try_start_6
    invoke-virtual {v1, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 64
    :goto_1
    :try_start_7
    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :catchall_3
    move-exception p0

    .line 69
    :try_start_8
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    :goto_2
    throw p1
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0

    .line 73
    :catch_0
    return-object v0
.end method

.method public static final U(IIJ)J
    .locals 4

    .line 1
    invoke-static {p2, p3}, LL0/a;->j(J)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr v0, p0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-gez v0, :cond_0

    .line 8
    .line 9
    move v0, v1

    .line 10
    :cond_0
    invoke-static {p2, p3}, LL0/a;->h(J)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const v3, 0x7fffffff

    .line 15
    .line 16
    .line 17
    if-ne v2, v3, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    add-int/2addr v2, p0

    .line 21
    if-gez v2, :cond_2

    .line 22
    .line 23
    move v2, v1

    .line 24
    :cond_2
    :goto_0
    invoke-static {p2, p3}, LL0/a;->i(J)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    add-int/2addr p0, p1

    .line 29
    if-gez p0, :cond_3

    .line 30
    .line 31
    move p0, v1

    .line 32
    :cond_3
    invoke-static {p2, p3}, LL0/a;->g(J)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-ne p2, v3, :cond_4

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_4
    add-int/2addr p2, p1

    .line 40
    if-gez p2, :cond_5

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_5
    move v1, p2

    .line 44
    :goto_1
    move p2, v1

    .line 45
    :goto_2
    invoke-static {v0, v2, p0, p2}, LF1/a;->a(IIII)J

    .line 46
    .line 47
    .line 48
    move-result-wide p0

    .line 49
    return-wide p0
.end method

.method public static final V(FJ)J
    .locals 4

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    int-to-long v0, p0

    .line 6
    const-wide v2, 0xffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    and-long/2addr v0, v2

    .line 12
    or-long p0, p1, v0

    .line 13
    .line 14
    sget-object p2, LL0/m;->b:[LL0/n;

    .line 15
    .line 16
    return-wide p0
.end method

.method public static Z(D)I
    .locals 2

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Double;->isNaN(D)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    const-wide v0, 0x41dfffffffc00000L    # 2.147483647E9

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    cmpl-double v0, p0, v0

    .line 13
    .line 14
    if-lez v0, :cond_0

    .line 15
    .line 16
    const p0, 0x7fffffff

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-wide/high16 v0, -0x3e20000000000000L    # -2.147483648E9

    .line 21
    .line 22
    cmpg-double v0, p0, v0

    .line 23
    .line 24
    if-gez v0, :cond_1

    .line 25
    .line 26
    const/high16 p0, -0x80000000

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    .line 30
    .line 31
    .line 32
    move-result-wide p0

    .line 33
    long-to-int p0, p0

    .line 34
    :goto_0
    return p0

    .line 35
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    const-string p1, "Cannot round NaN value."

    .line 38
    .line 39
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p0
.end method

.method public static final a(IIII)J
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-lt p1, p0, :cond_0

    .line 4
    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    const/16 v3, 0x29

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    if-eqz v2, :cond_5

    .line 12
    .line 13
    if-lt p3, p2, :cond_1

    .line 14
    .line 15
    move v2, v1

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move v2, v0

    .line 18
    :goto_1
    if-eqz v2, :cond_4

    .line 19
    .line 20
    if-ltz p0, :cond_2

    .line 21
    .line 22
    if-ltz p2, :cond_2

    .line 23
    .line 24
    move v0, v1

    .line 25
    :cond_2
    if-eqz v0, :cond_3

    .line 26
    .line 27
    invoke-static {p0, p1, p2, p3}, LF1/a;->B(IIII)J

    .line 28
    .line 29
    .line 30
    move-result-wide p0

    .line 31
    return-wide p0

    .line 32
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string p3, "minWidth("

    .line 35
    .line 36
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p0, ") and minHeight("

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string p0, ") must be >= 0"

    .line 51
    .line 52
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {p0}, LF1/a;->g0(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v4

    .line 63
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    const-string p1, "maxHeight("

    .line 66
    .line 67
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string p1, ") must be >= than minHeight("

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {p0}, LF1/a;->g0(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw v4

    .line 92
    :cond_5
    new-instance p2, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    const-string p3, "maxWidth("

    .line 95
    .line 96
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string p1, ") must be >= than minWidth("

    .line 103
    .line 104
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-static {p0}, LF1/a;->g0(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw v4
.end method

.method public static a0(F)I
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string v0, "Cannot round NaN value."

    .line 15
    .line 16
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method public static synthetic b(III)J
    .locals 2

    .line 1
    and-int/lit8 v0, p2, 0x2

    .line 2
    .line 3
    const v1, 0x7fffffff

    .line 4
    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move p0, v1

    .line 9
    :cond_0
    and-int/lit8 p2, p2, 0x8

    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    move p1, v1

    .line 14
    :cond_1
    const/4 p2, 0x0

    .line 15
    invoke-static {p2, p0, p2, p1}, LF1/a;->a(IIII)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    return-wide p0
.end method

.method public static final b0(Landroid/text/Spannable;JII)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x10

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/text/style/ForegroundColorSpan;

    .line 8
    .line 9
    invoke-static {p1, p2}, LZ/J;->B(J)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-direct {v0, p1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 14
    .line 15
    .line 16
    const/16 p1, 0x21

    .line 17
    .line 18
    invoke-interface {p0, v0, p3, p4, p1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public static final c(LA/o;LS/d;LO/o;LG/p;I)V
    .locals 11

    .line 1
    const v0, 0x1c5fd74b

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p4, 0x6

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    and-int/lit8 v0, p4, 0x8

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p3, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p3, p0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    :goto_0
    if-eqz v0, :cond_1

    .line 26
    .line 27
    move v0, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v0, 0x2

    .line 30
    :goto_1
    or-int/2addr v0, p4

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move v0, p4

    .line 33
    :goto_2
    and-int/lit8 v2, p4, 0x30

    .line 34
    .line 35
    const/16 v3, 0x20

    .line 36
    .line 37
    if-nez v2, :cond_4

    .line 38
    .line 39
    invoke-virtual {p3, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_3

    .line 44
    .line 45
    move v2, v3

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    const/16 v2, 0x10

    .line 48
    .line 49
    :goto_3
    or-int/2addr v0, v2

    .line 50
    :cond_4
    and-int/lit16 v2, p4, 0x180

    .line 51
    .line 52
    if-nez v2, :cond_6

    .line 53
    .line 54
    invoke-virtual {p3, p2}, LG/p;->h(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_5

    .line 59
    .line 60
    const/16 v2, 0x100

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_5
    const/16 v2, 0x80

    .line 64
    .line 65
    :goto_4
    or-int/2addr v0, v2

    .line 66
    :cond_6
    and-int/lit16 v2, v0, 0x93

    .line 67
    .line 68
    const/16 v4, 0x92

    .line 69
    .line 70
    if-ne v2, v4, :cond_8

    .line 71
    .line 72
    invoke-virtual {p3}, LG/p;->B()Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_7

    .line 77
    .line 78
    goto :goto_5

    .line 79
    :cond_7
    invoke-virtual {p3}, LG/p;->P()V

    .line 80
    .line 81
    .line 82
    goto :goto_7

    .line 83
    :cond_8
    :goto_5
    and-int/lit8 v2, v0, 0x70

    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    const/4 v5, 0x1

    .line 87
    if-ne v2, v3, :cond_9

    .line 88
    .line 89
    move v2, v5

    .line 90
    goto :goto_6

    .line 91
    :cond_9
    move v2, v4

    .line 92
    :goto_6
    and-int/lit8 v3, v0, 0xe

    .line 93
    .line 94
    if-eq v3, v1, :cond_a

    .line 95
    .line 96
    and-int/lit8 v1, v0, 0x8

    .line 97
    .line 98
    if-eqz v1, :cond_b

    .line 99
    .line 100
    invoke-virtual {p3, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_b

    .line 105
    .line 106
    :cond_a
    move v4, v5

    .line 107
    :cond_b
    or-int v1, v2, v4

    .line 108
    .line 109
    invoke-virtual {p3}, LG/p;->K()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    if-nez v1, :cond_c

    .line 114
    .line 115
    sget-object v1, LG/l;->a:LG/W;

    .line 116
    .line 117
    if-ne v2, v1, :cond_d

    .line 118
    .line 119
    :cond_c
    new-instance v2, LA/n;

    .line 120
    .line 121
    invoke-direct {v2, p1, p0}, LA/n;-><init>(LS/d;LA/o;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p3, v2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_d
    move-object v3, v2

    .line 128
    check-cast v3, LA/n;

    .line 129
    .line 130
    new-instance v1, LO0/F;

    .line 131
    .line 132
    const/4 v7, 0x1

    .line 133
    const/4 v9, 0x1

    .line 134
    const/4 v5, 0x0

    .line 135
    const/4 v6, 0x1

    .line 136
    const/4 v8, 0x1

    .line 137
    const/4 v10, 0x0

    .line 138
    move-object v4, v1

    .line 139
    invoke-direct/range {v4 .. v10}, LO0/F;-><init>(ZZZIZZ)V

    .line 140
    .line 141
    .line 142
    shl-int/lit8 v0, v0, 0x3

    .line 143
    .line 144
    and-int/lit16 v0, v0, 0x1c00

    .line 145
    .line 146
    or-int/lit16 v8, v0, 0x180

    .line 147
    .line 148
    const/4 v9, 0x2

    .line 149
    const/4 v4, 0x0

    .line 150
    move-object v5, v1

    .line 151
    move-object v6, p2

    .line 152
    move-object v7, p3

    .line 153
    invoke-static/range {v3 .. v9}, LO0/o;->a(LO0/E;Lkotlin/jvm/functions/Function0;LO0/F;LO/o;LG/p;II)V

    .line 154
    .line 155
    .line 156
    :goto_7
    invoke-virtual {p3}, LG/p;->t()LG/s0;

    .line 157
    .line 158
    .line 159
    move-result-object p3

    .line 160
    if-eqz p3, :cond_e

    .line 161
    .line 162
    new-instance v6, LA/a;

    .line 163
    .line 164
    const/4 v5, 0x0

    .line 165
    move-object v0, v6

    .line 166
    move-object v1, p0

    .line 167
    move-object v2, p1

    .line 168
    move-object v3, p2

    .line 169
    move v4, p4

    .line 170
    invoke-direct/range {v0 .. v5}, LA/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;II)V

    .line 171
    .line 172
    .line 173
    iput-object v6, p3, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 174
    .line 175
    :cond_e
    return-void
.end method

.method public static final c0(Landroid/text/Spannable;JLL0/b;II)V
    .locals 6

    .line 1
    invoke-static {p1, p2}, LL0/m;->b(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x100000000L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1, v2, v3}, LL0/n;->a(JJ)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/16 v3, 0x21

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    new-instance v0, Landroid/text/style/AbsoluteSizeSpan;

    .line 19
    .line 20
    invoke-interface {p3, p1, p2}, LL0/b;->I(J)F

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-static {p1}, LF1/a;->a0(F)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const/4 p2, 0x0

    .line 29
    invoke-direct {v0, p1, p2}, Landroid/text/style/AbsoluteSizeSpan;-><init>(IZ)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p0, v0, p4, p5, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const-wide v4, 0x200000000L

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    invoke-static {v0, v1, v4, v5}, LL0/n;->a(JJ)Z

    .line 42
    .line 43
    .line 44
    move-result p3

    .line 45
    if-eqz p3, :cond_1

    .line 46
    .line 47
    new-instance p3, Landroid/text/style/RelativeSizeSpan;

    .line 48
    .line 49
    invoke-static {p1, p2}, LL0/m;->c(J)F

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    invoke-direct {p3, p1}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p0, p3, p4, p5, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 57
    .line 58
    .line 59
    :cond_1
    :goto_0
    return-void
.end method

.method public static final d(LA/o;ZLK0/f;ZJLS/q;LG/p;I)V
    .locals 17

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move/from16 v8, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    move/from16 v10, p3

    .line 8
    .line 9
    move-object/from16 v11, p6

    .line 10
    .line 11
    move-object/from16 v12, p7

    .line 12
    .line 13
    move/from16 v13, p8

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    const v1, -0x324ab118

    .line 17
    .line 18
    .line 19
    invoke-virtual {v12, v1}, LG/p;->W(I)LG/p;

    .line 20
    .line 21
    .line 22
    and-int/lit8 v1, v13, 0x6

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    and-int/lit8 v1, v13, 0x8

    .line 28
    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v12, v7}, LG/p;->f(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v12, v7}, LG/p;->h(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    :goto_0
    if-eqz v1, :cond_1

    .line 41
    .line 42
    move v1, v2

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/4 v1, 0x2

    .line 45
    :goto_1
    or-int/2addr v1, v13

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    move v1, v13

    .line 48
    :goto_2
    and-int/lit8 v3, v13, 0x30

    .line 49
    .line 50
    if-nez v3, :cond_4

    .line 51
    .line 52
    invoke-virtual {v12, v8}, LG/p;->g(Z)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_3

    .line 57
    .line 58
    const/16 v3, 0x20

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    const/16 v3, 0x10

    .line 62
    .line 63
    :goto_3
    or-int/2addr v1, v3

    .line 64
    :cond_4
    and-int/lit16 v3, v13, 0x180

    .line 65
    .line 66
    if-nez v3, :cond_6

    .line 67
    .line 68
    invoke-virtual {v12, v9}, LG/p;->f(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_5

    .line 73
    .line 74
    const/16 v3, 0x100

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_5
    const/16 v3, 0x80

    .line 78
    .line 79
    :goto_4
    or-int/2addr v1, v3

    .line 80
    :cond_6
    and-int/lit16 v3, v13, 0xc00

    .line 81
    .line 82
    if-nez v3, :cond_8

    .line 83
    .line 84
    invoke-virtual {v12, v10}, LG/p;->g(Z)Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_7

    .line 89
    .line 90
    const/16 v3, 0x800

    .line 91
    .line 92
    goto :goto_5

    .line 93
    :cond_7
    const/16 v3, 0x400

    .line 94
    .line 95
    :goto_5
    or-int/2addr v1, v3

    .line 96
    :cond_8
    and-int/lit16 v3, v13, 0x6000

    .line 97
    .line 98
    if-nez v3, :cond_9

    .line 99
    .line 100
    or-int/lit16 v1, v1, 0x2000

    .line 101
    .line 102
    :cond_9
    const/high16 v3, 0x30000

    .line 103
    .line 104
    and-int/2addr v3, v13

    .line 105
    if-nez v3, :cond_b

    .line 106
    .line 107
    invoke-virtual {v12, v11}, LG/p;->f(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_a

    .line 112
    .line 113
    const/high16 v3, 0x20000

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_a
    const/high16 v3, 0x10000

    .line 117
    .line 118
    :goto_6
    or-int/2addr v1, v3

    .line 119
    :cond_b
    const v3, 0x12493

    .line 120
    .line 121
    .line 122
    and-int/2addr v3, v1

    .line 123
    const v5, 0x12492

    .line 124
    .line 125
    .line 126
    if-ne v3, v5, :cond_d

    .line 127
    .line 128
    invoke-virtual/range {p7 .. p7}, LG/p;->B()Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-nez v3, :cond_c

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_c
    invoke-virtual/range {p7 .. p7}, LG/p;->P()V

    .line 136
    .line 137
    .line 138
    move-wide/from16 v5, p4

    .line 139
    .line 140
    goto/16 :goto_11

    .line 141
    .line 142
    :cond_d
    :goto_7
    invoke-virtual/range {p7 .. p7}, LG/p;->R()V

    .line 143
    .line 144
    .line 145
    and-int/lit8 v3, v13, 0x1

    .line 146
    .line 147
    const v5, -0xe001

    .line 148
    .line 149
    .line 150
    if-eqz v3, :cond_f

    .line 151
    .line 152
    invoke-virtual/range {p7 .. p7}, LG/p;->z()Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    if-eqz v3, :cond_e

    .line 157
    .line 158
    goto :goto_8

    .line 159
    :cond_e
    invoke-virtual/range {p7 .. p7}, LG/p;->P()V

    .line 160
    .line 161
    .line 162
    and-int/2addr v1, v5

    .line 163
    move-wide/from16 v14, p4

    .line 164
    .line 165
    goto :goto_9

    .line 166
    :cond_f
    :goto_8
    and-int/2addr v1, v5

    .line 167
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    move-wide v14, v5

    .line 173
    :goto_9
    invoke-virtual/range {p7 .. p7}, LG/p;->q()V

    .line 174
    .line 175
    .line 176
    sget-object v3, LK0/f;->e:LK0/f;

    .line 177
    .line 178
    sget-object v5, LK0/f;->d:LK0/f;

    .line 179
    .line 180
    const/4 v6, 0x0

    .line 181
    if-eqz v8, :cond_13

    .line 182
    .line 183
    sget v16, LA/G;->a:F

    .line 184
    .line 185
    if-ne v9, v5, :cond_10

    .line 186
    .line 187
    if-eqz v10, :cond_11

    .line 188
    .line 189
    :cond_10
    if-ne v9, v3, :cond_12

    .line 190
    .line 191
    if-eqz v10, :cond_12

    .line 192
    .line 193
    :cond_11
    move v3, v0

    .line 194
    goto :goto_a

    .line 195
    :cond_12
    move v3, v6

    .line 196
    :goto_a
    move v5, v3

    .line 197
    goto :goto_c

    .line 198
    :cond_13
    sget v16, LA/G;->a:F

    .line 199
    .line 200
    if-ne v9, v5, :cond_14

    .line 201
    .line 202
    if-eqz v10, :cond_15

    .line 203
    .line 204
    :cond_14
    if-ne v9, v3, :cond_16

    .line 205
    .line 206
    if-eqz v10, :cond_16

    .line 207
    .line 208
    :cond_15
    move v3, v0

    .line 209
    goto :goto_b

    .line 210
    :cond_16
    move v3, v6

    .line 211
    :goto_b
    if-nez v3, :cond_17

    .line 212
    .line 213
    move v5, v0

    .line 214
    goto :goto_c

    .line 215
    :cond_17
    move v5, v6

    .line 216
    :goto_c
    if-eqz v5, :cond_18

    .line 217
    .line 218
    sget-object v3, LS/a;->b:LS/f;

    .line 219
    .line 220
    goto :goto_d

    .line 221
    :cond_18
    sget-object v3, LS/a;->a:LS/f;

    .line 222
    .line 223
    :goto_d
    and-int/lit8 v4, v1, 0xe

    .line 224
    .line 225
    if-eq v4, v2, :cond_1a

    .line 226
    .line 227
    and-int/lit8 v2, v1, 0x8

    .line 228
    .line 229
    if-eqz v2, :cond_19

    .line 230
    .line 231
    invoke-virtual {v12, v7}, LG/p;->h(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    if-eqz v2, :cond_19

    .line 236
    .line 237
    goto :goto_e

    .line 238
    :cond_19
    move v2, v6

    .line 239
    goto :goto_f

    .line 240
    :cond_1a
    :goto_e
    move v2, v0

    .line 241
    :goto_f
    and-int/lit8 v1, v1, 0x70

    .line 242
    .line 243
    const/16 v0, 0x20

    .line 244
    .line 245
    if-ne v1, v0, :cond_1b

    .line 246
    .line 247
    const/4 v0, 0x1

    .line 248
    goto :goto_10

    .line 249
    :cond_1b
    move v0, v6

    .line 250
    :goto_10
    or-int/2addr v0, v2

    .line 251
    invoke-virtual {v12, v5}, LG/p;->g(Z)Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    or-int/2addr v0, v1

    .line 256
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    if-nez v0, :cond_1c

    .line 261
    .line 262
    sget-object v0, LG/l;->a:LG/W;

    .line 263
    .line 264
    if-ne v1, v0, :cond_1d

    .line 265
    .line 266
    :cond_1c
    new-instance v1, LA/f;

    .line 267
    .line 268
    invoke-direct {v1, v7, v8, v5}, LA/f;-><init>(LA/o;ZZ)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v12, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    :cond_1d
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 275
    .line 276
    invoke-static {v11, v1}, Lx0/j;->a(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    .line 277
    .line 278
    .line 279
    move-result-object v6

    .line 280
    sget-object v0, Lr0/m0;->q:LG/T0;

    .line 281
    .line 282
    invoke-virtual {v12, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    move-object v1, v0

    .line 287
    check-cast v1, Lr0/W0;

    .line 288
    .line 289
    new-instance v2, LA/d;

    .line 290
    .line 291
    move-object v0, v2

    .line 292
    move-object v9, v2

    .line 293
    move-object v8, v3

    .line 294
    move-wide v2, v14

    .line 295
    move v10, v4

    .line 296
    move v4, v5

    .line 297
    move-object v5, v6

    .line 298
    move-object/from16 v6, p0

    .line 299
    .line 300
    invoke-direct/range {v0 .. v6}, LA/d;-><init>(Lr0/W0;JZLS/q;LA/o;)V

    .line 301
    .line 302
    .line 303
    const v0, 0x10b320d1

    .line 304
    .line 305
    .line 306
    invoke-static {v0, v9, v12}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    or-int/lit16 v1, v10, 0x180

    .line 311
    .line 312
    invoke-static {v7, v8, v0, v12, v1}, LF1/a;->c(LA/o;LS/d;LO/o;LG/p;I)V

    .line 313
    .line 314
    .line 315
    move-wide v5, v14

    .line 316
    :goto_11
    invoke-virtual/range {p7 .. p7}, LG/p;->t()LG/s0;

    .line 317
    .line 318
    .line 319
    move-result-object v9

    .line 320
    if-eqz v9, :cond_1e

    .line 321
    .line 322
    new-instance v10, LA/e;

    .line 323
    .line 324
    move-object v0, v10

    .line 325
    move-object/from16 v1, p0

    .line 326
    .line 327
    move/from16 v2, p1

    .line 328
    .line 329
    move-object/from16 v3, p2

    .line 330
    .line 331
    move/from16 v4, p3

    .line 332
    .line 333
    move-object/from16 v7, p6

    .line 334
    .line 335
    move/from16 v8, p8

    .line 336
    .line 337
    invoke-direct/range {v0 .. v8}, LA/e;-><init>(LA/o;ZLK0/f;ZJLS/q;I)V

    .line 338
    .line 339
    .line 340
    iput-object v10, v9, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 341
    .line 342
    :cond_1e
    return-void
.end method

.method public static final d0(LH/D;II)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    shl-int/2addr v0, p1

    .line 3
    iget v1, p0, LH/D;->o:I

    .line 4
    .line 5
    and-int v2, v1, v0

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    or-int/2addr v0, v1

    .line 10
    iput v0, p0, LH/D;->o:I

    .line 11
    .line 12
    iget-object v0, p0, LH/D;->k:[I

    .line 13
    .line 14
    iget v1, p0, LH/D;->l:I

    .line 15
    .line 16
    invoke-virtual {p0}, LH/D;->U()LH/C;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget p0, p0, LH/C;->a:I

    .line 21
    .line 22
    sub-int/2addr v1, p0

    .line 23
    add-int/2addr v1, p1

    .line 24
    aput p2, v0, v1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v0, "Already pushed argument "

    .line 30
    .line 31
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, LH/D;->U()LH/C;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0, p1}, LH/C;->b(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, LG/d;->S(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const/4 p0, 0x0

    .line 53
    throw p0
.end method

.method public static final e(LS/q;Lkotlin/jvm/functions/Function0;ZLG/p;I)V
    .locals 3

    .line 1
    const v0, 0x7ddd909a

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p4, 0x6

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p3, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x2

    .line 20
    :goto_0
    or-int/2addr v0, p4

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, p4

    .line 23
    :goto_1
    and-int/lit8 v1, p4, 0x30

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p3, p1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/16 v1, 0x10

    .line 37
    .line 38
    :goto_2
    or-int/2addr v0, v1

    .line 39
    :cond_3
    and-int/lit16 v1, p4, 0x180

    .line 40
    .line 41
    if-nez v1, :cond_5

    .line 42
    .line 43
    invoke-virtual {p3, p2}, LG/p;->g(Z)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    const/16 v1, 0x100

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    const/16 v1, 0x80

    .line 53
    .line 54
    :goto_3
    or-int/2addr v0, v1

    .line 55
    :cond_5
    and-int/lit16 v0, v0, 0x93

    .line 56
    .line 57
    const/16 v1, 0x92

    .line 58
    .line 59
    if-ne v0, v1, :cond_7

    .line 60
    .line 61
    invoke-virtual {p3}, LG/p;->B()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_6

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_6
    invoke-virtual {p3}, LG/p;->P()V

    .line 69
    .line 70
    .line 71
    goto :goto_5

    .line 72
    :cond_7
    :goto_4
    sget v0, LA/G;->a:F

    .line 73
    .line 74
    sget v1, LA/G;->b:F

    .line 75
    .line 76
    invoke-static {p0, v0, v1}, Landroidx/compose/foundation/layout/b;->p(LS/q;FF)LS/q;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    new-instance v1, LA/j;

    .line 81
    .line 82
    invoke-direct {v1, p1, p2}, LA/j;-><init>(Lkotlin/jvm/functions/Function0;Z)V

    .line 83
    .line 84
    .line 85
    sget-object v2, Lr0/n;->k:Lr0/n;

    .line 86
    .line 87
    invoke-static {v0, v2, v1}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {p3, v0}, Lr/c;->a(LG/p;LS/q;)V

    .line 92
    .line 93
    .line 94
    :goto_5
    invoke-virtual {p3}, LG/p;->t()LG/s0;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    if-eqz p3, :cond_8

    .line 99
    .line 100
    new-instance v0, LA/g;

    .line 101
    .line 102
    invoke-direct {v0, p0, p1, p2, p4}, LA/g;-><init>(LS/q;Lkotlin/jvm/functions/Function0;ZI)V

    .line 103
    .line 104
    .line 105
    iput-object v0, p3, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 106
    .line 107
    :cond_8
    return-void
.end method

.method public static final e0(LH/D;ILjava/lang/Object;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    shl-int/2addr v0, p1

    .line 3
    iget v1, p0, LH/D;->p:I

    .line 4
    .line 5
    and-int v2, v1, v0

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    or-int/2addr v0, v1

    .line 10
    iput v0, p0, LH/D;->p:I

    .line 11
    .line 12
    iget-object v0, p0, LH/D;->m:[Ljava/lang/Object;

    .line 13
    .line 14
    iget v1, p0, LH/D;->n:I

    .line 15
    .line 16
    invoke-virtual {p0}, LH/D;->U()LH/C;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget p0, p0, LH/C;->b:I

    .line 21
    .line 22
    sub-int/2addr v1, p0

    .line 23
    add-int/2addr v1, p1

    .line 24
    aput-object p2, v0, v1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v0, "Already pushed argument "

    .line 30
    .line 31
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, LH/D;->U()LH/C;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0, p1}, LH/C;->c(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, LG/d;->S(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const/4 p0, 0x0

    .line 53
    throw p0
.end method

.method public static final f(LS/q;LO/o;LG/p;I)V
    .locals 7

    .line 1
    const v0, -0x7d7b3e30

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p3, 0x6

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x2

    .line 20
    :goto_0
    or-int/2addr v0, p3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, p3

    .line 23
    :goto_1
    and-int/lit8 v1, p3, 0x30

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p2, p1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/16 v1, 0x10

    .line 37
    .line 38
    :goto_2
    or-int/2addr v0, v1

    .line 39
    :cond_3
    and-int/lit8 v1, v0, 0x13

    .line 40
    .line 41
    const/16 v2, 0x12

    .line 42
    .line 43
    if-ne v1, v2, :cond_5

    .line 44
    .line 45
    invoke-virtual {p2}, LG/p;->B()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_4

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    invoke-virtual {p2}, LG/p;->P()V

    .line 53
    .line 54
    .line 55
    goto :goto_5

    .line 56
    :cond_5
    :goto_3
    sget-object v1, LA/T;->a:LA/T;

    .line 57
    .line 58
    shr-int/lit8 v2, v0, 0x3

    .line 59
    .line 60
    and-int/lit8 v2, v2, 0xe

    .line 61
    .line 62
    or-int/lit16 v2, v2, 0x180

    .line 63
    .line 64
    shl-int/lit8 v0, v0, 0x3

    .line 65
    .line 66
    and-int/lit8 v0, v0, 0x70

    .line 67
    .line 68
    or-int/2addr v0, v2

    .line 69
    iget v2, p2, LG/p;->P:I

    .line 70
    .line 71
    invoke-virtual {p2}, LG/p;->m()LG/n0;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-static {p2, p0}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    sget-object v5, Lq0/j;->c:Lq0/i;

    .line 80
    .line 81
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    sget-object v5, Lq0/i;->b:Lq0/n;

    .line 85
    .line 86
    shl-int/lit8 v0, v0, 0x6

    .line 87
    .line 88
    and-int/lit16 v0, v0, 0x380

    .line 89
    .line 90
    or-int/lit8 v0, v0, 0x6

    .line 91
    .line 92
    invoke-virtual {p2}, LG/p;->Y()V

    .line 93
    .line 94
    .line 95
    iget-boolean v6, p2, LG/p;->O:Z

    .line 96
    .line 97
    if-eqz v6, :cond_6

    .line 98
    .line 99
    invoke-virtual {p2, v5}, LG/p;->l(Lq0/n;)V

    .line 100
    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_6
    invoke-virtual {p2}, LG/p;->h0()V

    .line 104
    .line 105
    .line 106
    :goto_4
    sget-object v5, Lq0/i;->e:Lq0/h;

    .line 107
    .line 108
    invoke-static {p2, v1, v5}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 109
    .line 110
    .line 111
    sget-object v1, Lq0/i;->d:Lq0/h;

    .line 112
    .line 113
    invoke-static {p2, v3, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 114
    .line 115
    .line 116
    sget-object v1, Lq0/i;->f:Lq0/h;

    .line 117
    .line 118
    iget-boolean v3, p2, LG/p;->O:Z

    .line 119
    .line 120
    if-nez v3, :cond_7

    .line 121
    .line 122
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-static {v3, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-nez v3, :cond_8

    .line 135
    .line 136
    :cond_7
    invoke-static {v2, p2, v2, v1}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 137
    .line 138
    .line 139
    :cond_8
    sget-object v1, Lq0/i;->c:Lq0/h;

    .line 140
    .line 141
    invoke-static {p2, v4, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 142
    .line 143
    .line 144
    shr-int/lit8 v0, v0, 0x6

    .line 145
    .line 146
    and-int/lit8 v0, v0, 0xe

    .line 147
    .line 148
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {p1, p2, v0}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    const/4 v0, 0x1

    .line 156
    invoke-virtual {p2, v0}, LG/p;->p(Z)V

    .line 157
    .line 158
    .line 159
    :goto_5
    invoke-virtual {p2}, LG/p;->t()LG/s0;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    if-eqz p2, :cond_9

    .line 164
    .line 165
    new-instance v0, LA/U;

    .line 166
    .line 167
    const/4 v1, 0x0

    .line 168
    invoke-direct {v0, p0, p1, p3, v1}, LA/U;-><init>(LS/q;LO/o;II)V

    .line 169
    .line 170
    .line 171
    iput-object v0, p2, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 172
    .line 173
    :cond_9
    return-void
.end method

.method public static f0(Lkotlin/jvm/functions/Function2;LM1/a;LM1/a;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {p0, p1, p2}, LY/h;->l(Lkotlin/jvm/functions/Function2;Lv1/d;Lv1/d;)Lv1/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LY/h;->w(Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {p0, p1, v0}, LR1/a;->h(Lv1/d;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    invoke-static {p0}, LY/d;->O(Ljava/lang/Throwable;)Lr1/i;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p2, p1}, LM1/a;->r(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method

.method public static final g0(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public static final h(Lk0/A;Lx1/a;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, LA/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LA/w;

    .line 7
    .line 8
    iget v1, v0, LA/w;->i:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LA/w;->i:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LA/w;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lx1/c;-><init>(Lv1/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LA/w;->h:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 28
    .line 29
    iget v2, v0, LA/w;->i:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LA/w;->g:Lk0/A;

    .line 37
    .line 38
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :goto_1
    sget-object p1, Lk0/j;->e:Lk0/j;

    .line 54
    .line 55
    iput-object p0, v0, LA/w;->g:Lk0/A;

    .line 56
    .line 57
    iput v3, v0, LA/w;->i:I

    .line 58
    .line 59
    invoke-virtual {p0, p1, v0}, Lk0/A;->a(Lk0/j;Lx1/a;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-ne p1, v1, :cond_3

    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_3
    :goto_2
    check-cast p1, Lk0/i;

    .line 67
    .line 68
    iget-object v2, p1, Lk0/i;->a:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    const/4 v5, 0x0

    .line 75
    :goto_3
    if-ge v5, v4, :cond_5

    .line 76
    .line 77
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    check-cast v6, Lk0/s;

    .line 82
    .line 83
    invoke-static {v6}, Lk0/q;->a(Lk0/s;)Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-nez v6, :cond_4

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_5
    move-object v1, p1

    .line 94
    :goto_4
    return-object v1
.end method

.method public static h0(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, LF1/a;->F(II)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string p0, "Hyphens.None"

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x2

    .line 12
    invoke-static {p0, v0}, LF1/a;->F(II)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const-string p0, "Hyphens.Auto"

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/high16 v0, -0x80000000

    .line 22
    .line 23
    invoke-static {p0, v0}, LF1/a;->F(II)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    const-string p0, "Hyphens.Unspecified"

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    const-string p0, "Invalid"

    .line 33
    .line 34
    :goto_0
    return-object p0
.end method

.method public static final i(I)I
    .locals 3

    .line 1
    const/16 v0, 0x1fff

    .line 2
    .line 3
    if-ge p0, v0, :cond_0

    .line 4
    .line 5
    const p0, 0x3fffe

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 v0, 0x7fff

    .line 10
    .line 11
    if-ge p0, v0, :cond_1

    .line 12
    .line 13
    const p0, 0xfffe

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const v0, 0xffff

    .line 18
    .line 19
    .line 20
    if-ge p0, v0, :cond_2

    .line 21
    .line 22
    const/16 p0, 0x7ffe

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    const v0, 0x3ffff

    .line 26
    .line 27
    .line 28
    if-ge p0, v0, :cond_3

    .line 29
    .line 30
    const/16 p0, 0x1ffe

    .line 31
    .line 32
    :goto_0
    return p0

    .line 33
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 34
    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v2, "Can\'t represent a size of "

    .line 38
    .line 39
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string p0, " in Constraints"

    .line 46
    .line 47
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0
.end method

.method public static i0(I)Ljava/lang/String;
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "LineBreak(strategy="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    and-int/lit16 v1, p0, 0xff

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-static {v1, v2}, La/a;->y(II)Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const/4 v4, 0x3

    .line 16
    const-string v5, "Invalid"

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v7, 0x2

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const-string v1, "Strategy.Simple"

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {v1, v7}, La/a;->y(II)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    const-string v1, "Strategy.HighQuality"

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-static {v1, v4}, La/a;->y(II)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    const-string v1, "Strategy.Balanced"

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-static {v1, v6}, La/a;->y(II)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    const-string v1, "Strategy.Unspecified"

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    move-object v1, v5

    .line 53
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v1, ", strictness="

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    shr-int/lit8 v1, p0, 0x8

    .line 62
    .line 63
    and-int/lit16 v1, v1, 0xff

    .line 64
    .line 65
    invoke-static {v1, v2}, Li0/c;->o(II)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_4

    .line 70
    .line 71
    const-string v1, "Strictness.None"

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_4
    invoke-static {v1, v7}, Li0/c;->o(II)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_5

    .line 79
    .line 80
    const-string v1, "Strictness.Loose"

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_5
    invoke-static {v1, v4}, Li0/c;->o(II)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_6

    .line 88
    .line 89
    const-string v1, "Strictness.Normal"

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_6
    const/4 v3, 0x4

    .line 93
    invoke-static {v1, v3}, Li0/c;->o(II)Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-eqz v3, :cond_7

    .line 98
    .line 99
    const-string v1, "Strictness.Strict"

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_7
    invoke-static {v1, v6}, Li0/c;->o(II)Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_8

    .line 107
    .line 108
    const-string v1, "Strictness.Unspecified"

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_8
    move-object v1, v5

    .line 112
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v1, ", wordBreak="

    .line 116
    .line 117
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    shr-int/lit8 p0, p0, 0x10

    .line 121
    .line 122
    and-int/lit16 p0, p0, 0xff

    .line 123
    .line 124
    if-ne p0, v2, :cond_9

    .line 125
    .line 126
    const-string v5, "WordBreak.None"

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_9
    if-ne p0, v7, :cond_a

    .line 130
    .line 131
    const-string v5, "WordBreak.Phrase"

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_a
    if-nez p0, :cond_b

    .line 135
    .line 136
    const-string v5, "WordBreak.Unspecified"

    .line 137
    .line 138
    :cond_b
    :goto_2
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const/16 p0, 0x29

    .line 142
    .line 143
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0
.end method

.method public static final j0(JJ)J
    .locals 4

    .line 1
    invoke-static {p0, p1}, Lz0/F;->e(J)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1}, Lz0/F;->d(J)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p2, p3}, Lz0/F;->e(J)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {p0, p1}, Lz0/F;->d(J)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_3

    .line 18
    .line 19
    invoke-static {p0, p1}, Lz0/F;->e(J)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {p2, p3}, Lz0/F;->d(J)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-ge v2, v3, :cond_3

    .line 28
    .line 29
    invoke-static {p2, p3}, Lz0/F;->e(J)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-static {p0, p1}, Lz0/F;->e(J)I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-gt v2, v3, :cond_0

    .line 38
    .line 39
    invoke-static {p0, p1}, Lz0/F;->d(J)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    invoke-static {p2, p3}, Lz0/F;->d(J)I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-gt v2, v3, :cond_0

    .line 48
    .line 49
    invoke-static {p2, p3}, Lz0/F;->e(J)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    move v1, v0

    .line 54
    goto :goto_1

    .line 55
    :cond_0
    invoke-static {p0, p1}, Lz0/F;->e(J)I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    invoke-static {p2, p3}, Lz0/F;->e(J)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-gt v2, v3, :cond_1

    .line 64
    .line 65
    invoke-static {p2, p3}, Lz0/F;->d(J)I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    invoke-static {p0, p1}, Lz0/F;->d(J)I

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-gt v2, p0, :cond_1

    .line 74
    .line 75
    invoke-static {p2, p3}, Lz0/F;->c(J)I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    :goto_0
    sub-int/2addr v1, p0

    .line 80
    goto :goto_1

    .line 81
    :cond_1
    invoke-static {p2, p3}, Lz0/F;->e(J)I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    invoke-static {p2, p3}, Lz0/F;->d(J)I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-ge v0, p1, :cond_2

    .line 90
    .line 91
    if-gt p0, v0, :cond_2

    .line 92
    .line 93
    invoke-static {p2, p3}, Lz0/F;->e(J)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    invoke-static {p2, p3}, Lz0/F;->c(J)I

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    goto :goto_0

    .line 102
    :cond_2
    invoke-static {p2, p3}, Lz0/F;->e(J)I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    goto :goto_1

    .line 107
    :cond_3
    invoke-static {p2, p3}, Lz0/F;->e(J)I

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    if-le v1, p0, :cond_4

    .line 112
    .line 113
    invoke-static {p2, p3}, Lz0/F;->c(J)I

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    sub-int/2addr v0, p0

    .line 118
    invoke-static {p2, p3}, Lz0/F;->c(J)I

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    goto :goto_0

    .line 123
    :cond_4
    :goto_1
    invoke-static {v0, v1}, LY/f;->e(II)J

    .line 124
    .line 125
    .line 126
    move-result-wide p0

    .line 127
    return-wide p0
.end method

.method public static final m(Lk0/A;LA/Z;LA/l;Lk0/i;Lx1/a;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    move-object/from16 v2, p3

    .line 8
    .line 9
    move-object/from16 v3, p4

    .line 10
    .line 11
    const/4 v8, 0x0

    .line 12
    const/4 v9, 0x1

    .line 13
    instance-of v4, v3, LA/x;

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    move-object v4, v3

    .line 18
    check-cast v4, LA/x;

    .line 19
    .line 20
    iget v5, v4, LA/x;->j:I

    .line 21
    .line 22
    const/high16 v6, -0x80000000

    .line 23
    .line 24
    and-int v10, v5, v6

    .line 25
    .line 26
    if-eqz v10, :cond_0

    .line 27
    .line 28
    sub-int/2addr v5, v6

    .line 29
    iput v5, v4, LA/x;->j:I

    .line 30
    .line 31
    :goto_0
    move-object v10, v4

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    new-instance v4, LA/x;

    .line 34
    .line 35
    invoke-direct {v4, v3}, Lx1/c;-><init>(Lv1/d;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :goto_1
    iget-object v3, v10, LA/x;->i:Ljava/lang/Object;

    .line 40
    .line 41
    sget-object v11, Lw1/a;->d:Lw1/a;

    .line 42
    .line 43
    iget v4, v10, LA/x;->j:I

    .line 44
    .line 45
    const/4 v12, 0x2

    .line 46
    if-eqz v4, :cond_5

    .line 47
    .line 48
    if-eq v4, v9, :cond_2

    .line 49
    .line 50
    if-ne v4, v12, :cond_1

    .line 51
    .line 52
    iget-object v0, v10, LA/x;->h:LA/Z;

    .line 53
    .line 54
    iget-object v1, v10, LA/x;->g:Lk0/A;

    .line 55
    .line 56
    invoke-static {v3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    move-object v7, v0

    .line 60
    move-object v0, v1

    .line 61
    move v2, v8

    .line 62
    goto/16 :goto_a

    .line 63
    .line 64
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 67
    .line 68
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw v0

    .line 72
    :cond_2
    iget-object v0, v10, LA/x;->h:LA/Z;

    .line 73
    .line 74
    iget-object v1, v10, LA/x;->g:Lk0/A;

    .line 75
    .line 76
    invoke-static {v3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    check-cast v3, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_4

    .line 86
    .line 87
    iget-object v1, v1, Lk0/A;->h:Lk0/C;

    .line 88
    .line 89
    iget-object v1, v1, Lk0/C;->v:Lk0/i;

    .line 90
    .line 91
    iget-object v1, v1, Lk0/i;->a:Ljava/lang/Object;

    .line 92
    .line 93
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    :goto_2
    if-ge v8, v2, :cond_4

    .line 98
    .line 99
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    check-cast v3, Lk0/s;

    .line 104
    .line 105
    invoke-static {v3}, Lk0/q;->b(Lk0/s;)Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_3

    .line 110
    .line 111
    invoke-virtual {v3}, Lk0/s;->a()V

    .line 112
    .line 113
    .line 114
    :cond_3
    add-int/2addr v8, v9

    .line 115
    goto :goto_2

    .line 116
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    goto/16 :goto_c

    .line 120
    .line 121
    :cond_5
    invoke-static {v3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-object v3, v1, LA/l;->f:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v3, Lk0/s;

    .line 127
    .line 128
    iget-object v4, v2, Lk0/i;->a:Ljava/lang/Object;

    .line 129
    .line 130
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    check-cast v4, Lk0/s;

    .line 135
    .line 136
    if-eqz v3, :cond_8

    .line 137
    .line 138
    iget-wide v5, v4, Lk0/s;->b:J

    .line 139
    .line 140
    iget-wide v13, v3, Lk0/s;->b:J

    .line 141
    .line 142
    sub-long/2addr v5, v13

    .line 143
    iget-object v13, v1, LA/l;->e:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v13, Lr0/W0;

    .line 146
    .line 147
    invoke-interface {v13}, Lr0/W0;->e()J

    .line 148
    .line 149
    .line 150
    move-result-wide v14

    .line 151
    cmp-long v5, v5, v14

    .line 152
    .line 153
    if-gez v5, :cond_8

    .line 154
    .line 155
    sget v5, Lp/C;->a:F

    .line 156
    .line 157
    iget v5, v3, Lk0/s;->i:I

    .line 158
    .line 159
    invoke-static {v5, v12}, Lk0/q;->e(II)Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    if-eqz v5, :cond_6

    .line 164
    .line 165
    invoke-interface {v13}, Lr0/W0;->a()F

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    sget v6, Lp/C;->a:F

    .line 170
    .line 171
    mul-float/2addr v5, v6

    .line 172
    goto :goto_3

    .line 173
    :cond_6
    invoke-interface {v13}, Lr0/W0;->a()F

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    :goto_3
    iget-wide v13, v3, Lk0/s;->c:J

    .line 178
    .line 179
    iget-wide v8, v4, Lk0/s;->c:J

    .line 180
    .line 181
    invoke-static {v13, v14, v8, v9}, LY/c;->g(JJ)J

    .line 182
    .line 183
    .line 184
    move-result-wide v8

    .line 185
    invoke-static {v8, v9}, LY/c;->c(J)F

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    cmpg-float v3, v3, v5

    .line 190
    .line 191
    if-gez v3, :cond_7

    .line 192
    .line 193
    iget v3, v1, LA/l;->d:I

    .line 194
    .line 195
    const/4 v5, 0x1

    .line 196
    add-int/2addr v3, v5

    .line 197
    iput v3, v1, LA/l;->d:I

    .line 198
    .line 199
    goto :goto_5

    .line 200
    :cond_7
    const/4 v5, 0x1

    .line 201
    goto :goto_4

    .line 202
    :cond_8
    move v5, v9

    .line 203
    :goto_4
    iput v5, v1, LA/l;->d:I

    .line 204
    .line 205
    :goto_5
    iput-object v4, v1, LA/l;->f:Ljava/lang/Object;

    .line 206
    .line 207
    iget-object v2, v2, Lk0/i;->a:Ljava/lang/Object;

    .line 208
    .line 209
    const/4 v3, 0x0

    .line 210
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    move-object v8, v2

    .line 215
    check-cast v8, Lk0/s;

    .line 216
    .line 217
    iget v1, v1, LA/l;->d:I

    .line 218
    .line 219
    if-eq v1, v5, :cond_a

    .line 220
    .line 221
    if-eq v1, v12, :cond_9

    .line 222
    .line 223
    sget-object v1, LA/t;->f:LA/s;

    .line 224
    .line 225
    :goto_6
    move-object v9, v1

    .line 226
    goto :goto_7

    .line 227
    :cond_9
    sget-object v1, LA/t;->e:LA/s;

    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_a
    sget-object v1, LA/t;->d:LA/s;

    .line 231
    .line 232
    goto :goto_6

    .line 233
    :goto_7
    iget-wide v1, v8, Lk0/s;->c:J

    .line 234
    .line 235
    iget-object v3, v7, LA/Z;->e:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast v3, LA/b0;

    .line 238
    .line 239
    invoke-virtual {v3}, LA/b0;->h()Z

    .line 240
    .line 241
    .line 242
    move-result v4

    .line 243
    if-eqz v4, :cond_e

    .line 244
    .line 245
    invoke-virtual {v3}, LA/b0;->j()LF0/y;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    iget-object v4, v4, LF0/y;->a:Lz0/f;

    .line 250
    .line 251
    iget-object v4, v4, Lz0/f;->a:Ljava/lang/String;

    .line 252
    .line 253
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    if-nez v4, :cond_b

    .line 258
    .line 259
    goto :goto_8

    .line 260
    :cond_b
    iget-object v4, v3, LA/b0;->d:Lw/Q;

    .line 261
    .line 262
    if-eqz v4, :cond_e

    .line 263
    .line 264
    invoke-virtual {v4}, Lw/Q;->d()Lw/p0;

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    if-nez v4, :cond_c

    .line 269
    .line 270
    goto :goto_8

    .line 271
    :cond_c
    iget-object v4, v3, LA/b0;->i:LX/p;

    .line 272
    .line 273
    if-eqz v4, :cond_d

    .line 274
    .line 275
    sget-object v5, LX/i;->i:LX/i;

    .line 276
    .line 277
    invoke-virtual {v4, v5}, LX/p;->a(Lkotlin/jvm/functions/Function1;)Z

    .line 278
    .line 279
    .line 280
    :cond_d
    iput-wide v1, v3, LA/b0;->l:J

    .line 281
    .line 282
    const/4 v1, -0x1

    .line 283
    iput v1, v3, LA/b0;->q:I

    .line 284
    .line 285
    const/4 v1, 0x1

    .line 286
    invoke-virtual {v3, v1}, LA/b0;->f(Z)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v3}, LA/b0;->j()LF0/y;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    iget-wide v3, v3, LA/b0;->l:J

    .line 294
    .line 295
    const/4 v5, 0x1

    .line 296
    move-object/from16 v1, p1

    .line 297
    .line 298
    move-object v6, v9

    .line 299
    invoke-virtual/range {v1 .. v6}, LA/Z;->D(LF0/y;JZLA/s;)V

    .line 300
    .line 301
    .line 302
    const/4 v5, 0x1

    .line 303
    goto :goto_9

    .line 304
    :cond_e
    :goto_8
    const/4 v5, 0x0

    .line 305
    :goto_9
    if-eqz v5, :cond_12

    .line 306
    .line 307
    new-instance v1, LA/y;

    .line 308
    .line 309
    const/4 v2, 0x0

    .line 310
    invoke-direct {v1, v7, v2, v9}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    iput-object v0, v10, LA/x;->g:Lk0/A;

    .line 314
    .line 315
    iput-object v7, v10, LA/x;->h:LA/Z;

    .line 316
    .line 317
    iput v12, v10, LA/x;->j:I

    .line 318
    .line 319
    iget-wide v3, v8, Lk0/s;->a:J

    .line 320
    .line 321
    invoke-static {v0, v3, v4, v1, v10}, Lp/C;->c(Lk0/A;JLkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    if-ne v3, v11, :cond_f

    .line 326
    .line 327
    goto :goto_d

    .line 328
    :cond_f
    :goto_a
    check-cast v3, Ljava/lang/Boolean;

    .line 329
    .line 330
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 331
    .line 332
    .line 333
    move-result v1

    .line 334
    if-eqz v1, :cond_11

    .line 335
    .line 336
    iget-object v0, v0, Lk0/A;->h:Lk0/C;

    .line 337
    .line 338
    iget-object v0, v0, Lk0/C;->v:Lk0/i;

    .line 339
    .line 340
    iget-object v0, v0, Lk0/i;->a:Ljava/lang/Object;

    .line 341
    .line 342
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 343
    .line 344
    .line 345
    move-result v1

    .line 346
    move v8, v2

    .line 347
    :goto_b
    if-ge v8, v1, :cond_11

    .line 348
    .line 349
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    check-cast v2, Lk0/s;

    .line 354
    .line 355
    invoke-static {v2}, Lk0/q;->b(Lk0/s;)Z

    .line 356
    .line 357
    .line 358
    move-result v3

    .line 359
    if-eqz v3, :cond_10

    .line 360
    .line 361
    invoke-virtual {v2}, Lk0/s;->a()V

    .line 362
    .line 363
    .line 364
    :cond_10
    const/4 v2, 0x1

    .line 365
    add-int/2addr v8, v2

    .line 366
    goto :goto_b

    .line 367
    :cond_11
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 368
    .line 369
    .line 370
    :cond_12
    :goto_c
    sget-object v11, Lr1/m;->a:Lr1/m;

    .line 371
    .line 372
    :goto_d
    return-object v11
.end method

.method public static final n(Lk0/A;Lw/Z;Lk0/i;Lx1/a;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    instance-of v2, p3, LA/B;

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    move-object v2, p3

    .line 8
    check-cast v2, LA/B;

    .line 9
    .line 10
    iget v3, v2, LA/B;->k:I

    .line 11
    .line 12
    const/high16 v4, -0x80000000

    .line 13
    .line 14
    and-int v5, v3, v4

    .line 15
    .line 16
    if-eqz v5, :cond_0

    .line 17
    .line 18
    sub-int/2addr v3, v4

    .line 19
    iput v3, v2, LA/B;->k:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v2, LA/B;

    .line 23
    .line 24
    invoke-direct {v2, p3}, Lx1/c;-><init>(Lv1/d;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p3, v2, LA/B;->j:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v3, Lw1/a;->d:Lw1/a;

    .line 30
    .line 31
    iget v4, v2, LA/B;->k:I

    .line 32
    .line 33
    const/4 v5, 0x2

    .line 34
    if-eqz v4, :cond_3

    .line 35
    .line 36
    if-eq v4, v0, :cond_2

    .line 37
    .line 38
    if-ne v4, v5, :cond_1

    .line 39
    .line 40
    iget-object p1, v2, LA/B;->h:Lw/Z;

    .line 41
    .line 42
    iget-object p0, v2, LA/B;->g:Lk0/A;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto/16 :goto_4

    .line 48
    .line 49
    :catch_0
    move-exception p0

    .line 50
    goto/16 :goto_8

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    iget-object p0, v2, LA/B;->i:Lk0/s;

    .line 61
    .line 62
    iget-object p1, v2, LA/B;->h:Lw/Z;

    .line 63
    .line 64
    iget-object p2, v2, LA/B;->g:Lk0/A;

    .line 65
    .line 66
    :try_start_1
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 67
    .line 68
    .line 69
    move-object v10, p2

    .line 70
    move-object p2, p0

    .line 71
    move-object p0, v10

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :try_start_2
    iget-object p2, p2, Lk0/i;->a:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-static {p2}, Ls1/l;->P(Ljava/util/List;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    check-cast p2, Lk0/s;

    .line 83
    .line 84
    iget-wide v6, p2, Lk0/s;->a:J

    .line 85
    .line 86
    iput-object p0, v2, LA/B;->g:Lk0/A;

    .line 87
    .line 88
    iput-object p1, v2, LA/B;->h:Lw/Z;

    .line 89
    .line 90
    iput-object p2, v2, LA/B;->i:Lk0/s;

    .line 91
    .line 92
    iput v0, v2, LA/B;->k:I

    .line 93
    .line 94
    invoke-static {p0, v6, v7, v2}, Lp/C;->b(Lk0/A;JLx1/c;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    if-ne p3, v3, :cond_4

    .line 99
    .line 100
    goto/16 :goto_7

    .line 101
    .line 102
    :cond_4
    :goto_1
    check-cast p3, Lk0/s;

    .line 103
    .line 104
    if-eqz p3, :cond_b

    .line 105
    .line 106
    iget-wide v6, p3, Lk0/s;->c:J

    .line 107
    .line 108
    invoke-virtual {p0}, Lk0/A;->d()Lr0/W0;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    iget v8, p2, Lk0/s;->i:I

    .line 113
    .line 114
    sget v9, Lp/C;->a:F

    .line 115
    .line 116
    invoke-static {v8, v5}, Lk0/q;->e(II)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-eqz v8, :cond_5

    .line 121
    .line 122
    invoke-interface {v4}, Lr0/W0;->a()F

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    sget v8, Lp/C;->a:F

    .line 127
    .line 128
    mul-float/2addr v4, v8

    .line 129
    goto :goto_2

    .line 130
    :cond_5
    invoke-interface {v4}, Lr0/W0;->a()F

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    :goto_2
    iget-wide v8, p2, Lk0/s;->c:J

    .line 135
    .line 136
    invoke-static {v8, v9, v6, v7}, LY/c;->g(JJ)J

    .line 137
    .line 138
    .line 139
    move-result-wide v8

    .line 140
    invoke-static {v8, v9}, LY/c;->c(J)F

    .line 141
    .line 142
    .line 143
    move-result p2

    .line 144
    cmpg-float p2, p2, v4

    .line 145
    .line 146
    if-gez p2, :cond_6

    .line 147
    .line 148
    move p2, v0

    .line 149
    goto :goto_3

    .line 150
    :cond_6
    move p2, v1

    .line 151
    :goto_3
    if-eqz p2, :cond_b

    .line 152
    .line 153
    invoke-interface {p1, v6, v7}, Lw/Z;->c(J)V

    .line 154
    .line 155
    .line 156
    iget-wide p2, p3, Lk0/s;->a:J

    .line 157
    .line 158
    new-instance v4, LA/C;

    .line 159
    .line 160
    invoke-direct {v4, p1, v1}, LA/C;-><init>(Lw/Z;I)V

    .line 161
    .line 162
    .line 163
    iput-object p0, v2, LA/B;->g:Lk0/A;

    .line 164
    .line 165
    iput-object p1, v2, LA/B;->h:Lw/Z;

    .line 166
    .line 167
    const/4 v6, 0x0

    .line 168
    iput-object v6, v2, LA/B;->i:Lk0/s;

    .line 169
    .line 170
    iput v5, v2, LA/B;->k:I

    .line 171
    .line 172
    invoke-static {p0, p2, p3, v4, v2}, Lp/C;->c(Lk0/A;JLkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p3

    .line 176
    if-ne p3, v3, :cond_7

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_7
    :goto_4
    check-cast p3, Ljava/lang/Boolean;

    .line 180
    .line 181
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 182
    .line 183
    .line 184
    move-result p2

    .line 185
    if-eqz p2, :cond_a

    .line 186
    .line 187
    iget-object p0, p0, Lk0/A;->h:Lk0/C;

    .line 188
    .line 189
    iget-object p0, p0, Lk0/C;->v:Lk0/i;

    .line 190
    .line 191
    iget-object p0, p0, Lk0/i;->a:Ljava/lang/Object;

    .line 192
    .line 193
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 194
    .line 195
    .line 196
    move-result p2

    .line 197
    :goto_5
    if-ge v1, p2, :cond_9

    .line 198
    .line 199
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p3

    .line 203
    check-cast p3, Lk0/s;

    .line 204
    .line 205
    invoke-static {p3}, Lk0/q;->b(Lk0/s;)Z

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-eqz v2, :cond_8

    .line 210
    .line 211
    invoke-virtual {p3}, Lk0/s;->a()V

    .line 212
    .line 213
    .line 214
    :cond_8
    add-int/2addr v1, v0

    .line 215
    goto :goto_5

    .line 216
    :cond_9
    invoke-interface {p1}, Lw/Z;->a()V

    .line 217
    .line 218
    .line 219
    goto :goto_6

    .line 220
    :cond_a
    invoke-interface {p1}, Lw/Z;->onCancel()V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 221
    .line 222
    .line 223
    :cond_b
    :goto_6
    sget-object v3, Lr1/m;->a:Lr1/m;

    .line 224
    .line 225
    :goto_7
    return-object v3

    .line 226
    :goto_8
    invoke-interface {p1}, Lw/Z;->onCancel()V

    .line 227
    .line 228
    .line 229
    throw p0
.end method

.method public static final o(I)I
    .locals 1

    .line 1
    const/16 v0, 0x1fff

    .line 2
    .line 3
    if-ge p0, v0, :cond_0

    .line 4
    .line 5
    const/16 p0, 0xd

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/16 v0, 0x7fff

    .line 9
    .line 10
    if-ge p0, v0, :cond_1

    .line 11
    .line 12
    const/16 p0, 0xf

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const v0, 0xffff

    .line 16
    .line 17
    .line 18
    if-ge p0, v0, :cond_2

    .line 19
    .line 20
    const/16 p0, 0x10

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    const v0, 0x3ffff

    .line 24
    .line 25
    .line 26
    if-ge p0, v0, :cond_3

    .line 27
    .line 28
    const/16 p0, 0x12

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_3
    const/16 p0, 0xff

    .line 32
    .line 33
    :goto_0
    return p0
.end method

.method public static s(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 5
    .line 6
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static final t(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    invoke-static {p1, p0}, LY/f;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    :goto_0
    return-void
.end method

.method public static u(Ljava/io/Closeable;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    :cond_0
    return-void
.end method

.method public static final v(JJ)J
    .locals 3

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    shr-long v0, p2, v0

    .line 4
    .line 5
    long-to-int v0, v0

    .line 6
    invoke-static {p0, p1}, LL0/a;->j(J)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-static {p0, p1}, LL0/a;->h(J)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-static {v0, v1, v2}, La/a;->u(III)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const-wide v1, 0xffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    and-long/2addr p2, v1

    .line 24
    long-to-int p2, p2

    .line 25
    invoke-static {p0, p1}, LL0/a;->i(J)I

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    invoke-static {p0, p1}, LL0/a;->g(J)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    invoke-static {p2, p3, p0}, La/a;->u(III)I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-static {v0, p0}, Li0/c;->c(II)J

    .line 38
    .line 39
    .line 40
    move-result-wide p0

    .line 41
    return-wide p0
.end method

.method public static final w(JJ)J
    .locals 5

    .line 1
    invoke-static {p2, p3}, LL0/a;->j(J)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1}, LL0/a;->j(J)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p0, p1}, LL0/a;->h(J)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v0, v1, v2}, La/a;->u(III)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p2, p3}, LL0/a;->h(J)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-static {p0, p1}, LL0/a;->j(J)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-static {p0, p1}, LL0/a;->h(J)I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-static {v1, v2, v3}, La/a;->u(III)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-static {p2, p3}, LL0/a;->i(J)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    invoke-static {p0, p1}, LL0/a;->i(J)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-static {p0, p1}, LL0/a;->g(J)I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    invoke-static {v2, v3, v4}, La/a;->u(III)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-static {p2, p3}, LL0/a;->g(J)I

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    invoke-static {p0, p1}, LL0/a;->i(J)I

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    invoke-static {p0, p1}, LL0/a;->g(J)I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    invoke-static {p2, p3, p0}, La/a;->u(III)I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    invoke-static {v0, v1, v2, p0}, LF1/a;->a(IIII)J

    .line 66
    .line 67
    .line 68
    move-result-wide p0

    .line 69
    return-wide p0
.end method

.method public static final x(JI)I
    .locals 1

    .line 1
    invoke-static {p0, p1}, LL0/a;->i(J)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1}, LL0/a;->g(J)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p2, v0, p0}, La/a;->u(III)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final y(JI)I
    .locals 1

    .line 1
    invoke-static {p0, p1}, LL0/a;->j(J)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1}, LL0/a;->h(J)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p2, v0, p0}, La/a;->u(III)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static z(Ljava/io/File;Ljava/io/InputStream;)Z
    .locals 5

    .line 1
    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskWrites()Landroid/os/StrictMode$ThreadPolicy;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :try_start_0
    new-instance v3, Ljava/io/FileOutputStream;

    .line 8
    .line 9
    invoke-direct {v3, p0, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    .line 11
    .line 12
    const/16 p0, 0x400

    .line 13
    .line 14
    :try_start_1
    new-array p0, p0, [B

    .line 15
    .line 16
    :goto_0
    invoke-virtual {p1, p0}, Ljava/io/InputStream;->read([B)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v4, -0x1

    .line 21
    if-eq v2, v4, :cond_0

    .line 22
    .line 23
    invoke-virtual {v3, p0, v1, v2}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    move-object v2, v3

    .line 29
    goto :goto_2

    .line 30
    :catch_0
    move-exception p0

    .line 31
    move-object v2, v3

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    invoke-static {v3}, LF1/a;->u(Ljava/io/Closeable;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :catchall_1
    move-exception p0

    .line 42
    goto :goto_2

    .line 43
    :catch_1
    move-exception p0

    .line 44
    :goto_1
    :try_start_2
    const-string p1, "TypefaceCompatUtil"

    .line 45
    .line 46
    new-instance v3, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v4, "Error copying resource contents to temp file: "

    .line 52
    .line 53
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 68
    .line 69
    .line 70
    invoke-static {v2}, LF1/a;->u(Ljava/io/Closeable;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 74
    .line 75
    .line 76
    return v1

    .line 77
    :goto_2
    invoke-static {v2}, LF1/a;->u(Ljava/io/Closeable;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 81
    .line 82
    .line 83
    throw p0
.end method


# virtual methods
.method public abstract T(I)I
.end method

.method public abstract W(I)I
.end method

.method public abstract X(LP0/f;LP0/f;)V
.end method

.method public abstract Y(LP0/f;Ljava/lang/Thread;)V
.end method

.method public g(I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF1/a;->W(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public j(I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF1/a;->T(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public k(I)I
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, LF1/a;->T(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, LF1/a;->T(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ne v1, v0, :cond_1

    .line 14
    .line 15
    move p1, v0

    .line 16
    :cond_1
    return p1
.end method

.method public l(I)I
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, LF1/a;->W(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, LF1/a;->W(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ne v1, v0, :cond_1

    .line 14
    .line 15
    move p1, v0

    .line 16
    :cond_1
    return p1
.end method

.method public abstract p(LP0/g;LP0/c;)Z
.end method

.method public abstract q(LP0/g;Ljava/lang/Object;Ljava/lang/Object;)Z
.end method

.method public abstract r(LP0/g;LP0/f;LP0/f;)Z
.end method
