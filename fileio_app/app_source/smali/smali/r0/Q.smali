.class public abstract Lr0/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/V0;


# static fields
.field public static final a:[Ljava/lang/Class;

.field public static final b:LY/e;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 7

    .line 1
    const-class v5, Landroid/util/Size;

    .line 2
    .line 3
    const-class v6, Landroid/util/SizeF;

    .line 4
    .line 5
    const-class v0, Ljava/io/Serializable;

    .line 6
    .line 7
    const-class v1, Landroid/os/Parcelable;

    .line 8
    .line 9
    const-class v2, Ljava/lang/String;

    .line 10
    .line 11
    const-class v3, Landroid/util/SparseArray;

    .line 12
    .line 13
    const-class v4, Landroid/os/Binder;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lr0/Q;->a:[Ljava/lang/Class;

    .line 20
    .line 21
    new-instance v0, LY/e;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    const/high16 v2, 0x41200000    # 10.0f

    .line 25
    .line 26
    invoke-direct {v0, v1, v1, v2, v2}, LY/e;-><init>(FFFF)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lr0/Q;->b:LY/e;

    .line 30
    .line 31
    return-void
.end method

.method public static final a(Lx0/m;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lx0/m;->i()Lx0/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lx0/p;->i:Lx0/s;

    .line 6
    .line 7
    iget-object p0, p0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    xor-int/lit8 p0, p0, 0x1

    .line 14
    .line 15
    return p0
.end method

.method public static final b(Lx0/m;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lx0/m;->c:Lq0/D;

    .line 2
    .line 3
    iget-object p0, p0, Lq0/D;->u:LL0/k;

    .line 4
    .line 5
    sget-object v0, LL0/k;->e:LL0/k;

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    :goto_0
    return p0
.end method

.method public static final c(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    instance-of v0, p0, LQ/q;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    check-cast p0, LQ/q;

    .line 8
    .line 9
    invoke-interface {p0}, LQ/q;->d()LG/M0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v3, LG/W;->f:LG/W;

    .line 14
    .line 15
    if-eq v0, v3, :cond_1

    .line 16
    .line 17
    invoke-interface {p0}, LQ/q;->d()LG/M0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v3, LG/W;->i:LG/W;

    .line 22
    .line 23
    if-eq v0, v3, :cond_1

    .line 24
    .line 25
    invoke-interface {p0}, LQ/q;->d()LG/M0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v3, LG/W;->g:LG/W;

    .line 30
    .line 31
    if-ne v0, v3, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return v2

    .line 35
    :cond_1
    :goto_0
    invoke-interface {p0}, LG/S0;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-nez p0, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    invoke-static {p0}, Lr0/Q;->c(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    :goto_1
    return v1

    .line 47
    :cond_3
    instance-of v0, p0, Lr1/c;

    .line 48
    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    instance-of v0, p0, Ljava/io/Serializable;

    .line 52
    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    return v2

    .line 56
    :cond_4
    sget-object v0, Lr0/Q;->a:[Ljava/lang/Class;

    .line 57
    .line 58
    move v3, v2

    .line 59
    :goto_2
    const/4 v4, 0x7

    .line 60
    if-ge v3, v4, :cond_6

    .line 61
    .line 62
    aget-object v4, v0, v3

    .line 63
    .line 64
    invoke-virtual {v4, p0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_5

    .line 69
    .line 70
    return v1

    .line 71
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_6
    return v2
.end method

.method public static final d([FI[FI)F
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    mul-int/2addr p1, v0

    .line 3
    aget v1, p0, p1

    .line 4
    .line 5
    aget v2, p2, p3

    .line 6
    .line 7
    mul-float/2addr v1, v2

    .line 8
    add-int/lit8 v2, p1, 0x1

    .line 9
    .line 10
    aget v2, p0, v2

    .line 11
    .line 12
    add-int/2addr v0, p3

    .line 13
    aget v0, p2, v0

    .line 14
    .line 15
    mul-float/2addr v2, v0

    .line 16
    add-float/2addr v2, v1

    .line 17
    add-int/lit8 v0, p1, 0x2

    .line 18
    .line 19
    aget v0, p0, v0

    .line 20
    .line 21
    const/16 v1, 0x8

    .line 22
    .line 23
    add-int/2addr v1, p3

    .line 24
    aget v1, p2, v1

    .line 25
    .line 26
    mul-float/2addr v0, v1

    .line 27
    add-float/2addr v0, v2

    .line 28
    add-int/lit8 p1, p1, 0x3

    .line 29
    .line 30
    aget p0, p0, p1

    .line 31
    .line 32
    const/16 p1, 0xc

    .line 33
    .line 34
    add-int/2addr p1, p3

    .line 35
    aget p1, p2, p1

    .line 36
    .line 37
    mul-float/2addr p0, p1

    .line 38
    add-float/2addr p0, v0

    .line 39
    return p0
.end method

.method public static final e(Lx0/n;)Lj/r;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lx0/n;->a()Lx0/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lj/j;->a:Lj/r;

    .line 6
    .line 7
    new-instance v0, Lj/r;

    .line 8
    .line 9
    invoke-direct {v0}, Lj/r;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lx0/m;->c:Lq0/D;

    .line 13
    .line 14
    invoke-virtual {v1}, Lq0/D;->E()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v1}, Lq0/D;->D()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0}, Lx0/m;->e()LY/e;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v2, Landroid/graphics/Region;

    .line 32
    .line 33
    iget v3, v1, LY/e;->a:F

    .line 34
    .line 35
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    iget v4, v1, LY/e;->b:F

    .line 40
    .line 41
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    iget v5, v1, LY/e;->c:F

    .line 46
    .line 47
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    iget v1, v1, LY/e;->d:F

    .line 52
    .line 53
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-direct {v2, v3, v4, v5, v1}, Landroid/graphics/Region;-><init>(IIII)V

    .line 58
    .line 59
    .line 60
    new-instance v1, Landroid/graphics/Region;

    .line 61
    .line 62
    invoke-direct {v1}, Landroid/graphics/Region;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-static {v2, p0, v0, p0, v1}, Lr0/Q;->f(Landroid/graphics/Region;Lx0/m;Lj/r;Lx0/m;Landroid/graphics/Region;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    :goto_0
    return-object v0
.end method

.method public static final f(Landroid/graphics/Region;Lx0/m;Lj/r;Lx0/m;Landroid/graphics/Region;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    iget-object v5, v3, Lx0/m;->c:Lq0/D;

    .line 12
    .line 13
    invoke-virtual {v5}, Lq0/D;->E()Z

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    const/4 v6, 0x1

    .line 18
    iget-object v8, v3, Lx0/m;->c:Lq0/D;

    .line 19
    .line 20
    if-eqz v5, :cond_1

    .line 21
    .line 22
    invoke-virtual {v8}, Lq0/D;->D()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v5, 0x0

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    move v5, v6

    .line 32
    :goto_1
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Region;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v9

    .line 36
    iget v10, v1, Lx0/m;->g:I

    .line 37
    .line 38
    iget v11, v3, Lx0/m;->g:I

    .line 39
    .line 40
    if-eqz v9, :cond_2

    .line 41
    .line 42
    if-ne v11, v10, :cond_3

    .line 43
    .line 44
    :cond_2
    if-eqz v5, :cond_4

    .line 45
    .line 46
    iget-boolean v5, v3, Lx0/m;->e:Z

    .line 47
    .line 48
    if-nez v5, :cond_4

    .line 49
    .line 50
    :cond_3
    return-void

    .line 51
    :cond_4
    iget-object v5, v3, Lx0/m;->d:Lx0/i;

    .line 52
    .line 53
    iget-boolean v9, v5, Lx0/i;->e:Z

    .line 54
    .line 55
    iget-object v12, v3, Lx0/m;->a:LS/p;

    .line 56
    .line 57
    if-eqz v9, :cond_5

    .line 58
    .line 59
    invoke-static {v8}, LY/h;->u(Lq0/D;)Lq0/m0;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    if-eqz v8, :cond_5

    .line 64
    .line 65
    move-object v12, v8

    .line 66
    :cond_5
    check-cast v12, LS/p;

    .line 67
    .line 68
    iget-object v8, v12, LS/p;->d:LS/p;

    .line 69
    .line 70
    sget-object v9, Lx0/h;->b:Lx0/s;

    .line 71
    .line 72
    iget-object v5, v5, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 73
    .line 74
    invoke-virtual {v5, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    if-nez v5, :cond_6

    .line 79
    .line 80
    const/4 v5, 0x0

    .line 81
    :cond_6
    if-eqz v5, :cond_7

    .line 82
    .line 83
    move v5, v6

    .line 84
    goto :goto_2

    .line 85
    :cond_7
    const/4 v5, 0x0

    .line 86
    :goto_2
    iget-object v9, v8, LS/p;->d:LS/p;

    .line 87
    .line 88
    iget-boolean v9, v9, LS/p;->p:Z

    .line 89
    .line 90
    sget-object v12, LY/e;->e:LY/e;

    .line 91
    .line 92
    if-nez v9, :cond_8

    .line 93
    .line 94
    goto/16 :goto_4

    .line 95
    .line 96
    :cond_8
    const/16 v9, 0x8

    .line 97
    .line 98
    if-nez v5, :cond_9

    .line 99
    .line 100
    invoke-static {v8, v9}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-static {v5}, Lo0/S;->g(Lo0/p;)Lo0/p;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    invoke-interface {v7, v5, v6}, Lo0/p;->W(Lo0/p;Z)LY/e;

    .line 109
    .line 110
    .line 111
    move-result-object v12

    .line 112
    goto/16 :goto_4

    .line 113
    .line 114
    :cond_9
    invoke-static {v8, v9}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    invoke-virtual {v5}, Lq0/Z;->I0()LS/p;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    iget-boolean v8, v8, LS/p;->p:Z

    .line 123
    .line 124
    if-nez v8, :cond_a

    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_a
    invoke-static {v5}, Lo0/S;->g(Lo0/p;)Lo0/p;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    iget-object v9, v5, Lq0/Z;->B:LY/b;

    .line 132
    .line 133
    if-nez v9, :cond_b

    .line 134
    .line 135
    new-instance v9, LY/b;

    .line 136
    .line 137
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 138
    .line 139
    .line 140
    const/4 v13, 0x0

    .line 141
    iput v13, v9, LY/b;->a:F

    .line 142
    .line 143
    iput v13, v9, LY/b;->b:F

    .line 144
    .line 145
    iput v13, v9, LY/b;->c:F

    .line 146
    .line 147
    iput v13, v9, LY/b;->d:F

    .line 148
    .line 149
    iput-object v9, v5, Lq0/Z;->B:LY/b;

    .line 150
    .line 151
    :cond_b
    invoke-virtual {v5}, Lq0/Z;->H0()J

    .line 152
    .line 153
    .line 154
    move-result-wide v13

    .line 155
    invoke-virtual {v5, v13, v14}, Lq0/Z;->y0(J)J

    .line 156
    .line 157
    .line 158
    move-result-wide v13

    .line 159
    invoke-static {v13, v14}, LY/i;->d(J)F

    .line 160
    .line 161
    .line 162
    move-result v15

    .line 163
    neg-float v15, v15

    .line 164
    iput v15, v9, LY/b;->a:F

    .line 165
    .line 166
    invoke-static {v13, v14}, LY/i;->b(J)F

    .line 167
    .line 168
    .line 169
    move-result v15

    .line 170
    neg-float v15, v15

    .line 171
    iput v15, v9, LY/b;->b:F

    .line 172
    .line 173
    invoke-virtual {v5}, Lo0/M;->Z()I

    .line 174
    .line 175
    .line 176
    move-result v15

    .line 177
    int-to-float v15, v15

    .line 178
    invoke-static {v13, v14}, LY/i;->d(J)F

    .line 179
    .line 180
    .line 181
    move-result v16

    .line 182
    add-float v15, v16, v15

    .line 183
    .line 184
    iput v15, v9, LY/b;->c:F

    .line 185
    .line 186
    iget-wide v6, v5, Lo0/M;->f:J

    .line 187
    .line 188
    const-wide v17, 0xffffffffL

    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    and-long v6, v6, v17

    .line 194
    .line 195
    long-to-int v6, v6

    .line 196
    int-to-float v6, v6

    .line 197
    invoke-static {v13, v14}, LY/i;->b(J)F

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    add-float/2addr v7, v6

    .line 202
    iput v7, v9, LY/b;->d:F

    .line 203
    .line 204
    :goto_3
    if-eq v5, v8, :cond_d

    .line 205
    .line 206
    const/4 v6, 0x1

    .line 207
    const/4 v7, 0x0

    .line 208
    invoke-virtual {v5, v9, v7, v6}, Lq0/Z;->W0(LY/b;ZZ)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v9}, LY/b;->b()Z

    .line 212
    .line 213
    .line 214
    move-result v6

    .line 215
    if-eqz v6, :cond_c

    .line 216
    .line 217
    goto :goto_4

    .line 218
    :cond_c
    iget-object v5, v5, Lq0/Z;->q:Lq0/Z;

    .line 219
    .line 220
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_d
    new-instance v12, LY/e;

    .line 225
    .line 226
    iget v5, v9, LY/b;->a:F

    .line 227
    .line 228
    iget v6, v9, LY/b;->b:F

    .line 229
    .line 230
    iget v7, v9, LY/b;->c:F

    .line 231
    .line 232
    iget v8, v9, LY/b;->d:F

    .line 233
    .line 234
    invoke-direct {v12, v5, v6, v7, v8}, LY/e;-><init>(FFFF)V

    .line 235
    .line 236
    .line 237
    :goto_4
    iget v5, v12, LY/e;->a:F

    .line 238
    .line 239
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 240
    .line 241
    .line 242
    move-result v5

    .line 243
    iget v6, v12, LY/e;->b:F

    .line 244
    .line 245
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 246
    .line 247
    .line 248
    move-result v6

    .line 249
    iget v7, v12, LY/e;->c:F

    .line 250
    .line 251
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 252
    .line 253
    .line 254
    move-result v7

    .line 255
    iget v8, v12, LY/e;->d:F

    .line 256
    .line 257
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 258
    .line 259
    .line 260
    move-result v8

    .line 261
    invoke-virtual {v4, v5, v6, v7, v8}, Landroid/graphics/Region;->set(IIII)Z

    .line 262
    .line 263
    .line 264
    const/4 v9, -0x1

    .line 265
    if-ne v11, v10, :cond_e

    .line 266
    .line 267
    move v11, v9

    .line 268
    :cond_e
    sget-object v10, Landroid/graphics/Region$Op;->INTERSECT:Landroid/graphics/Region$Op;

    .line 269
    .line 270
    invoke-virtual {v4, v0, v10}, Landroid/graphics/Region;->op(Landroid/graphics/Region;Landroid/graphics/Region$Op;)Z

    .line 271
    .line 272
    .line 273
    move-result v10

    .line 274
    if-eqz v10, :cond_10

    .line 275
    .line 276
    new-instance v10, Lr0/R0;

    .line 277
    .line 278
    invoke-virtual/range {p4 .. p4}, Landroid/graphics/Region;->getBounds()Landroid/graphics/Rect;

    .line 279
    .line 280
    .line 281
    move-result-object v12

    .line 282
    invoke-direct {v10, v3, v12}, Lr0/R0;-><init>(Lx0/m;Landroid/graphics/Rect;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v2, v11, v10}, Lj/r;->h(ILjava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    const/4 v10, 0x4

    .line 289
    const/4 v11, 0x1

    .line 290
    invoke-static {v3, v11, v10}, Lx0/m;->h(Lx0/m;ZI)Ljava/util/List;

    .line 291
    .line 292
    .line 293
    move-result-object v10

    .line 294
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 295
    .line 296
    .line 297
    move-result v12

    .line 298
    sub-int/2addr v12, v11

    .line 299
    :goto_5
    if-ge v9, v12, :cond_f

    .line 300
    .line 301
    invoke-interface {v10, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v11

    .line 305
    check-cast v11, Lx0/m;

    .line 306
    .line 307
    invoke-static {v0, v1, v2, v11, v4}, Lr0/Q;->f(Landroid/graphics/Region;Lx0/m;Lj/r;Lx0/m;Landroid/graphics/Region;)V

    .line 308
    .line 309
    .line 310
    add-int/lit8 v12, v12, -0x1

    .line 311
    .line 312
    goto :goto_5

    .line 313
    :cond_f
    invoke-static/range {p3 .. p3}, Lr0/Q;->i(Lx0/m;)Z

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    if-eqz v1, :cond_13

    .line 318
    .line 319
    sget-object v9, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    .line 320
    .line 321
    move-object/from16 v0, p0

    .line 322
    .line 323
    move v1, v5

    .line 324
    move v2, v6

    .line 325
    move v3, v7

    .line 326
    move v4, v8

    .line 327
    move-object v5, v9

    .line 328
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Region;->op(IIIILandroid/graphics/Region$Op;)Z

    .line 329
    .line 330
    .line 331
    goto :goto_7

    .line 332
    :cond_10
    iget-boolean v0, v3, Lx0/m;->e:Z

    .line 333
    .line 334
    if-eqz v0, :cond_12

    .line 335
    .line 336
    invoke-virtual/range {p3 .. p3}, Lx0/m;->j()Lx0/m;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    if-eqz v0, :cond_11

    .line 341
    .line 342
    iget-object v1, v0, Lx0/m;->c:Lq0/D;

    .line 343
    .line 344
    if-eqz v1, :cond_11

    .line 345
    .line 346
    invoke-virtual {v1}, Lq0/D;->E()Z

    .line 347
    .line 348
    .line 349
    move-result v1

    .line 350
    const/4 v4, 0x1

    .line 351
    if-ne v1, v4, :cond_11

    .line 352
    .line 353
    invoke-virtual {v0}, Lx0/m;->e()LY/e;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    goto :goto_6

    .line 358
    :cond_11
    sget-object v0, Lr0/Q;->b:LY/e;

    .line 359
    .line 360
    :goto_6
    new-instance v1, Lr0/R0;

    .line 361
    .line 362
    new-instance v4, Landroid/graphics/Rect;

    .line 363
    .line 364
    iget v5, v0, LY/e;->a:F

    .line 365
    .line 366
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 367
    .line 368
    .line 369
    move-result v5

    .line 370
    iget v6, v0, LY/e;->b:F

    .line 371
    .line 372
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 373
    .line 374
    .line 375
    move-result v6

    .line 376
    iget v7, v0, LY/e;->c:F

    .line 377
    .line 378
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 379
    .line 380
    .line 381
    move-result v7

    .line 382
    iget v0, v0, LY/e;->d:F

    .line 383
    .line 384
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 385
    .line 386
    .line 387
    move-result v0

    .line 388
    invoke-direct {v4, v5, v6, v7, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 389
    .line 390
    .line 391
    invoke-direct {v1, v3, v4}, Lr0/R0;-><init>(Lx0/m;Landroid/graphics/Rect;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v2, v11, v1}, Lj/r;->h(ILjava/lang/Object;)V

    .line 395
    .line 396
    .line 397
    goto :goto_7

    .line 398
    :cond_12
    if-ne v11, v9, :cond_13

    .line 399
    .line 400
    new-instance v0, Lr0/R0;

    .line 401
    .line 402
    invoke-virtual/range {p4 .. p4}, Landroid/graphics/Region;->getBounds()Landroid/graphics/Rect;

    .line 403
    .line 404
    .line 405
    move-result-object v1

    .line 406
    invoke-direct {v0, v3, v1}, Lr0/R0;-><init>(Lx0/m;Landroid/graphics/Rect;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v2, v11, v0}, Lj/r;->h(ILjava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    :cond_13
    :goto_7
    return-void
.end method

.method public static final g(Lx0/i;)Lz0/D;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lx0/h;->a:Lx0/s;

    .line 7
    .line 8
    iget-object p0, p0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    move-object p0, v1

    .line 18
    :cond_0
    check-cast p0, Lx0/a;

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    iget-object p0, p0, Lx0/a;->b:Lr1/c;

    .line 23
    .line 24
    check-cast p0, Lkotlin/jvm/functions/Function1;

    .line 25
    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Ljava/lang/Boolean;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    move-object v1, p0

    .line 46
    check-cast v1, Lz0/D;

    .line 47
    .line 48
    :cond_1
    return-object v1
.end method

.method public static final h([F[F)Z
    .locals 44

    .line 1
    const/4 v0, 0x0

    .line 2
    aget v1, p0, v0

    .line 3
    .line 4
    const/4 v2, 0x1

    .line 5
    aget v3, p0, v2

    .line 6
    .line 7
    const/4 v4, 0x2

    .line 8
    aget v5, p0, v4

    .line 9
    .line 10
    const/4 v6, 0x3

    .line 11
    aget v7, p0, v6

    .line 12
    .line 13
    const/4 v8, 0x4

    .line 14
    aget v9, p0, v8

    .line 15
    .line 16
    const/4 v10, 0x5

    .line 17
    aget v11, p0, v10

    .line 18
    .line 19
    const/4 v12, 0x6

    .line 20
    aget v13, p0, v12

    .line 21
    .line 22
    const/4 v14, 0x7

    .line 23
    aget v15, p0, v14

    .line 24
    .line 25
    const/16 v16, 0x8

    .line 26
    .line 27
    aget v14, p0, v16

    .line 28
    .line 29
    const/16 v17, 0x9

    .line 30
    .line 31
    aget v12, p0, v17

    .line 32
    .line 33
    const/16 v18, 0xa

    .line 34
    .line 35
    aget v19, p0, v18

    .line 36
    .line 37
    const/16 v20, 0xb

    .line 38
    .line 39
    aget v21, p0, v20

    .line 40
    .line 41
    const/16 v22, 0xc

    .line 42
    .line 43
    aget v10, p0, v22

    .line 44
    .line 45
    const/16 v23, 0xd

    .line 46
    .line 47
    aget v24, p0, v23

    .line 48
    .line 49
    const/16 v25, 0xe

    .line 50
    .line 51
    aget v26, p0, v25

    .line 52
    .line 53
    const/16 v27, 0xf

    .line 54
    .line 55
    aget v28, p0, v27

    .line 56
    .line 57
    mul-float v29, v1, v11

    .line 58
    .line 59
    mul-float v30, v3, v9

    .line 60
    .line 61
    sub-float v29, v29, v30

    .line 62
    .line 63
    mul-float v30, v1, v13

    .line 64
    .line 65
    mul-float v31, v5, v9

    .line 66
    .line 67
    sub-float v30, v30, v31

    .line 68
    .line 69
    mul-float v31, v1, v15

    .line 70
    .line 71
    mul-float v32, v7, v9

    .line 72
    .line 73
    sub-float v31, v31, v32

    .line 74
    .line 75
    mul-float v32, v3, v13

    .line 76
    .line 77
    mul-float v33, v5, v11

    .line 78
    .line 79
    sub-float v32, v32, v33

    .line 80
    .line 81
    mul-float v33, v3, v15

    .line 82
    .line 83
    mul-float v34, v7, v11

    .line 84
    .line 85
    sub-float v33, v33, v34

    .line 86
    .line 87
    mul-float v34, v5, v15

    .line 88
    .line 89
    mul-float v35, v7, v13

    .line 90
    .line 91
    sub-float v34, v34, v35

    .line 92
    .line 93
    mul-float v35, v14, v24

    .line 94
    .line 95
    mul-float v36, v12, v10

    .line 96
    .line 97
    sub-float v35, v35, v36

    .line 98
    .line 99
    mul-float v36, v14, v26

    .line 100
    .line 101
    mul-float v37, v19, v10

    .line 102
    .line 103
    sub-float v36, v36, v37

    .line 104
    .line 105
    mul-float v37, v14, v28

    .line 106
    .line 107
    mul-float v38, v21, v10

    .line 108
    .line 109
    sub-float v37, v37, v38

    .line 110
    .line 111
    mul-float v38, v12, v26

    .line 112
    .line 113
    mul-float v39, v19, v24

    .line 114
    .line 115
    sub-float v38, v38, v39

    .line 116
    .line 117
    mul-float v39, v12, v28

    .line 118
    .line 119
    mul-float v40, v21, v24

    .line 120
    .line 121
    sub-float v39, v39, v40

    .line 122
    .line 123
    mul-float v40, v19, v28

    .line 124
    .line 125
    mul-float v41, v21, v26

    .line 126
    .line 127
    sub-float v40, v40, v41

    .line 128
    .line 129
    mul-float v41, v29, v40

    .line 130
    .line 131
    mul-float v42, v30, v39

    .line 132
    .line 133
    sub-float v41, v41, v42

    .line 134
    .line 135
    mul-float v42, v31, v38

    .line 136
    .line 137
    add-float v42, v42, v41

    .line 138
    .line 139
    mul-float v41, v32, v37

    .line 140
    .line 141
    add-float v41, v41, v42

    .line 142
    .line 143
    mul-float v42, v33, v36

    .line 144
    .line 145
    sub-float v41, v41, v42

    .line 146
    .line 147
    mul-float v42, v34, v35

    .line 148
    .line 149
    add-float v42, v42, v41

    .line 150
    .line 151
    const/16 v41, 0x0

    .line 152
    .line 153
    cmpg-float v41, v42, v41

    .line 154
    .line 155
    if-nez v41, :cond_0

    .line 156
    .line 157
    return v0

    .line 158
    :cond_0
    const/high16 v41, 0x3f800000    # 1.0f

    .line 159
    .line 160
    div-float v41, v41, v42

    .line 161
    .line 162
    mul-float v42, v11, v40

    .line 163
    .line 164
    mul-float v43, v13, v39

    .line 165
    .line 166
    sub-float v42, v42, v43

    .line 167
    .line 168
    mul-float v43, v15, v38

    .line 169
    .line 170
    add-float v43, v43, v42

    .line 171
    .line 172
    mul-float v43, v43, v41

    .line 173
    .line 174
    aput v43, p1, v0

    .line 175
    .line 176
    neg-float v0, v3

    .line 177
    mul-float v0, v0, v40

    .line 178
    .line 179
    mul-float v42, v5, v39

    .line 180
    .line 181
    add-float v42, v42, v0

    .line 182
    .line 183
    mul-float v0, v7, v38

    .line 184
    .line 185
    sub-float v42, v42, v0

    .line 186
    .line 187
    mul-float v42, v42, v41

    .line 188
    .line 189
    aput v42, p1, v2

    .line 190
    .line 191
    mul-float v0, v24, v34

    .line 192
    .line 193
    mul-float v42, v26, v33

    .line 194
    .line 195
    sub-float v0, v0, v42

    .line 196
    .line 197
    mul-float v42, v28, v32

    .line 198
    .line 199
    add-float v42, v42, v0

    .line 200
    .line 201
    mul-float v42, v42, v41

    .line 202
    .line 203
    aput v42, p1, v4

    .line 204
    .line 205
    neg-float v0, v12

    .line 206
    mul-float v0, v0, v34

    .line 207
    .line 208
    mul-float v4, v19, v33

    .line 209
    .line 210
    add-float/2addr v4, v0

    .line 211
    mul-float v0, v21, v32

    .line 212
    .line 213
    sub-float/2addr v4, v0

    .line 214
    mul-float v4, v4, v41

    .line 215
    .line 216
    aput v4, p1, v6

    .line 217
    .line 218
    neg-float v0, v9

    .line 219
    mul-float v4, v0, v40

    .line 220
    .line 221
    mul-float v6, v13, v37

    .line 222
    .line 223
    add-float/2addr v6, v4

    .line 224
    mul-float v4, v15, v36

    .line 225
    .line 226
    sub-float/2addr v6, v4

    .line 227
    mul-float v6, v6, v41

    .line 228
    .line 229
    aput v6, p1, v8

    .line 230
    .line 231
    mul-float v40, v40, v1

    .line 232
    .line 233
    mul-float v4, v5, v37

    .line 234
    .line 235
    sub-float v40, v40, v4

    .line 236
    .line 237
    mul-float v4, v7, v36

    .line 238
    .line 239
    add-float v4, v4, v40

    .line 240
    .line 241
    mul-float v4, v4, v41

    .line 242
    .line 243
    const/4 v6, 0x5

    .line 244
    aput v4, p1, v6

    .line 245
    .line 246
    neg-float v4, v10

    .line 247
    mul-float v6, v4, v34

    .line 248
    .line 249
    mul-float v8, v26, v31

    .line 250
    .line 251
    add-float/2addr v8, v6

    .line 252
    mul-float v6, v28, v30

    .line 253
    .line 254
    sub-float/2addr v8, v6

    .line 255
    mul-float v8, v8, v41

    .line 256
    .line 257
    const/4 v6, 0x6

    .line 258
    aput v8, p1, v6

    .line 259
    .line 260
    mul-float v34, v34, v14

    .line 261
    .line 262
    mul-float v6, v19, v31

    .line 263
    .line 264
    sub-float v34, v34, v6

    .line 265
    .line 266
    mul-float v6, v21, v30

    .line 267
    .line 268
    add-float v6, v6, v34

    .line 269
    .line 270
    mul-float v6, v6, v41

    .line 271
    .line 272
    const/4 v8, 0x7

    .line 273
    aput v6, p1, v8

    .line 274
    .line 275
    mul-float v9, v9, v39

    .line 276
    .line 277
    mul-float v6, v11, v37

    .line 278
    .line 279
    sub-float/2addr v9, v6

    .line 280
    mul-float v15, v15, v35

    .line 281
    .line 282
    add-float/2addr v15, v9

    .line 283
    mul-float v15, v15, v41

    .line 284
    .line 285
    aput v15, p1, v16

    .line 286
    .line 287
    neg-float v6, v1

    .line 288
    mul-float v6, v6, v39

    .line 289
    .line 290
    mul-float v37, v37, v3

    .line 291
    .line 292
    add-float v37, v37, v6

    .line 293
    .line 294
    mul-float v7, v7, v35

    .line 295
    .line 296
    sub-float v37, v37, v7

    .line 297
    .line 298
    mul-float v37, v37, v41

    .line 299
    .line 300
    aput v37, p1, v17

    .line 301
    .line 302
    mul-float v10, v10, v33

    .line 303
    .line 304
    mul-float v6, v24, v31

    .line 305
    .line 306
    sub-float/2addr v10, v6

    .line 307
    mul-float v28, v28, v29

    .line 308
    .line 309
    add-float v28, v28, v10

    .line 310
    .line 311
    mul-float v28, v28, v41

    .line 312
    .line 313
    aput v28, p1, v18

    .line 314
    .line 315
    neg-float v6, v14

    .line 316
    mul-float v6, v6, v33

    .line 317
    .line 318
    mul-float v31, v31, v12

    .line 319
    .line 320
    add-float v31, v31, v6

    .line 321
    .line 322
    mul-float v21, v21, v29

    .line 323
    .line 324
    sub-float v31, v31, v21

    .line 325
    .line 326
    mul-float v31, v31, v41

    .line 327
    .line 328
    aput v31, p1, v20

    .line 329
    .line 330
    mul-float v0, v0, v38

    .line 331
    .line 332
    mul-float v11, v11, v36

    .line 333
    .line 334
    add-float/2addr v11, v0

    .line 335
    mul-float v13, v13, v35

    .line 336
    .line 337
    sub-float/2addr v11, v13

    .line 338
    mul-float v11, v11, v41

    .line 339
    .line 340
    aput v11, p1, v22

    .line 341
    .line 342
    mul-float v1, v1, v38

    .line 343
    .line 344
    mul-float v3, v3, v36

    .line 345
    .line 346
    sub-float/2addr v1, v3

    .line 347
    mul-float v5, v5, v35

    .line 348
    .line 349
    add-float/2addr v5, v1

    .line 350
    mul-float v5, v5, v41

    .line 351
    .line 352
    aput v5, p1, v23

    .line 353
    .line 354
    mul-float v4, v4, v32

    .line 355
    .line 356
    mul-float v24, v24, v30

    .line 357
    .line 358
    add-float v24, v24, v4

    .line 359
    .line 360
    mul-float v26, v26, v29

    .line 361
    .line 362
    sub-float v24, v24, v26

    .line 363
    .line 364
    mul-float v24, v24, v41

    .line 365
    .line 366
    aput v24, p1, v25

    .line 367
    .line 368
    mul-float v14, v14, v32

    .line 369
    .line 370
    mul-float v12, v12, v30

    .line 371
    .line 372
    sub-float/2addr v14, v12

    .line 373
    mul-float v19, v19, v29

    .line 374
    .line 375
    add-float v19, v19, v14

    .line 376
    .line 377
    mul-float v19, v19, v41

    .line 378
    .line 379
    aput v19, p1, v27

    .line 380
    .line 381
    return v2
.end method

.method public static final i(Lx0/m;)Z
    .locals 1

    .line 1
    invoke-static {p0}, Lr0/Q;->l(Lx0/m;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget-object p0, p0, Lx0/m;->d:Lx0/i;

    .line 8
    .line 9
    iget-boolean v0, p0, Lx0/i;->e:Z

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    iget-object p0, p0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/lang/Iterable;

    .line 20
    .line 21
    instance-of v0, p0, Ljava/util/Collection;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    move-object v0, p0

    .line 26
    check-cast v0, Ljava/util/Collection;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lx0/s;

    .line 50
    .line 51
    iget-boolean v0, v0, Lx0/s;->c:Z

    .line 52
    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    :cond_2
    const/4 p0, 0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 58
    :goto_1
    return p0
.end method

.method public static final j(LZ/H;FFLZ/I;LZ/I;)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    instance-of v5, v0, LZ/F;

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    if-eqz v5, :cond_1

    .line 15
    .line 16
    check-cast v0, LZ/F;

    .line 17
    .line 18
    iget-object v0, v0, LZ/F;->a:LY/e;

    .line 19
    .line 20
    iget v3, v0, LY/e;->a:F

    .line 21
    .line 22
    cmpg-float v3, v3, v1

    .line 23
    .line 24
    if-gtz v3, :cond_9

    .line 25
    .line 26
    iget v3, v0, LY/e;->c:F

    .line 27
    .line 28
    cmpg-float v1, v1, v3

    .line 29
    .line 30
    if-gez v1, :cond_9

    .line 31
    .line 32
    iget v1, v0, LY/e;->b:F

    .line 33
    .line 34
    cmpg-float v1, v1, v2

    .line 35
    .line 36
    if-gtz v1, :cond_9

    .line 37
    .line 38
    iget v0, v0, LY/e;->d:F

    .line 39
    .line 40
    cmpg-float v0, v2, v0

    .line 41
    .line 42
    if-gez v0, :cond_9

    .line 43
    .line 44
    :cond_0
    const/4 v6, 0x1

    .line 45
    goto/16 :goto_2

    .line 46
    .line 47
    :cond_1
    instance-of v5, v0, LZ/G;

    .line 48
    .line 49
    if-eqz v5, :cond_8

    .line 50
    .line 51
    check-cast v0, LZ/G;

    .line 52
    .line 53
    iget-object v0, v0, LZ/G;->a:LY/g;

    .line 54
    .line 55
    iget v5, v0, LY/g;->a:F

    .line 56
    .line 57
    cmpg-float v8, v1, v5

    .line 58
    .line 59
    if-ltz v8, :cond_9

    .line 60
    .line 61
    iget v8, v0, LY/g;->c:F

    .line 62
    .line 63
    cmpl-float v9, v1, v8

    .line 64
    .line 65
    if-gez v9, :cond_9

    .line 66
    .line 67
    iget v9, v0, LY/g;->b:F

    .line 68
    .line 69
    cmpg-float v10, v2, v9

    .line 70
    .line 71
    if-ltz v10, :cond_9

    .line 72
    .line 73
    iget v10, v0, LY/g;->d:F

    .line 74
    .line 75
    cmpl-float v11, v2, v10

    .line 76
    .line 77
    if-ltz v11, :cond_2

    .line 78
    .line 79
    goto/16 :goto_2

    .line 80
    .line 81
    :cond_2
    iget-wide v11, v0, LY/g;->e:J

    .line 82
    .line 83
    invoke-static {v11, v12}, LY/a;->b(J)F

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    iget-wide v13, v0, LY/g;->f:J

    .line 88
    .line 89
    invoke-static {v13, v14}, LY/a;->b(J)F

    .line 90
    .line 91
    .line 92
    move-result v15

    .line 93
    add-float/2addr v15, v6

    .line 94
    invoke-virtual {v0}, LY/g;->b()F

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    cmpg-float v6, v15, v6

    .line 99
    .line 100
    if-gtz v6, :cond_6

    .line 101
    .line 102
    move/from16 p0, v8

    .line 103
    .line 104
    iget-wide v7, v0, LY/g;->h:J

    .line 105
    .line 106
    invoke-static {v7, v8}, LY/a;->b(J)F

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    iget-wide v3, v0, LY/g;->g:J

    .line 111
    .line 112
    invoke-static {v3, v4}, LY/a;->b(J)F

    .line 113
    .line 114
    .line 115
    move-result v16

    .line 116
    add-float v16, v16, v6

    .line 117
    .line 118
    invoke-virtual {v0}, LY/g;->b()F

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    cmpg-float v6, v16, v6

    .line 123
    .line 124
    if-gtz v6, :cond_6

    .line 125
    .line 126
    invoke-static {v11, v12}, LY/a;->c(J)F

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    invoke-static {v7, v8}, LY/a;->c(J)F

    .line 131
    .line 132
    .line 133
    move-result v16

    .line 134
    add-float v16, v16, v6

    .line 135
    .line 136
    invoke-virtual {v0}, LY/g;->a()F

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    cmpg-float v6, v16, v6

    .line 141
    .line 142
    if-gtz v6, :cond_6

    .line 143
    .line 144
    invoke-static {v13, v14}, LY/a;->c(J)F

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    invoke-static {v3, v4}, LY/a;->c(J)F

    .line 149
    .line 150
    .line 151
    move-result v16

    .line 152
    add-float v16, v16, v6

    .line 153
    .line 154
    invoke-virtual {v0}, LY/g;->a()F

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    cmpg-float v6, v16, v6

    .line 159
    .line 160
    if-gtz v6, :cond_6

    .line 161
    .line 162
    invoke-static {v11, v12}, LY/a;->b(J)F

    .line 163
    .line 164
    .line 165
    move-result v6

    .line 166
    add-float/2addr v6, v5

    .line 167
    invoke-static {v11, v12}, LY/a;->c(J)F

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    add-float/2addr v11, v9

    .line 172
    invoke-static {v13, v14}, LY/a;->b(J)F

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    sub-float v12, p0, v12

    .line 177
    .line 178
    invoke-static {v13, v14}, LY/a;->c(J)F

    .line 179
    .line 180
    .line 181
    move-result v13

    .line 182
    add-float/2addr v9, v13

    .line 183
    invoke-static {v3, v4}, LY/a;->b(J)F

    .line 184
    .line 185
    .line 186
    move-result v13

    .line 187
    sub-float v13, p0, v13

    .line 188
    .line 189
    invoke-static {v3, v4}, LY/a;->c(J)F

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    sub-float v14, v10, v3

    .line 194
    .line 195
    invoke-static {v7, v8}, LY/a;->c(J)F

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    sub-float/2addr v10, v3

    .line 200
    invoke-static {v7, v8}, LY/a;->b(J)F

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    add-float v4, v3, v5

    .line 205
    .line 206
    cmpg-float v3, v1, v6

    .line 207
    .line 208
    if-gez v3, :cond_3

    .line 209
    .line 210
    cmpg-float v3, v2, v11

    .line 211
    .line 212
    if-gez v3, :cond_3

    .line 213
    .line 214
    iget-wide v3, v0, LY/g;->e:J

    .line 215
    .line 216
    move/from16 v0, p1

    .line 217
    .line 218
    move/from16 v1, p2

    .line 219
    .line 220
    move-wide v2, v3

    .line 221
    move v4, v6

    .line 222
    move v5, v11

    .line 223
    invoke-static/range {v0 .. v5}, Lr0/Q;->m(FFJFF)Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    :goto_0
    move v6, v0

    .line 228
    goto/16 :goto_2

    .line 229
    .line 230
    :cond_3
    cmpg-float v3, v1, v4

    .line 231
    .line 232
    if-gez v3, :cond_4

    .line 233
    .line 234
    cmpl-float v3, v2, v10

    .line 235
    .line 236
    if-lez v3, :cond_4

    .line 237
    .line 238
    iget-wide v5, v0, LY/g;->h:J

    .line 239
    .line 240
    move/from16 v0, p1

    .line 241
    .line 242
    move/from16 v1, p2

    .line 243
    .line 244
    move-wide v2, v5

    .line 245
    move v5, v10

    .line 246
    invoke-static/range {v0 .. v5}, Lr0/Q;->m(FFJFF)Z

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    goto :goto_0

    .line 251
    :cond_4
    cmpl-float v3, v1, v12

    .line 252
    .line 253
    if-lez v3, :cond_5

    .line 254
    .line 255
    cmpg-float v3, v2, v9

    .line 256
    .line 257
    if-gez v3, :cond_5

    .line 258
    .line 259
    iget-wide v3, v0, LY/g;->f:J

    .line 260
    .line 261
    move/from16 v0, p1

    .line 262
    .line 263
    move/from16 v1, p2

    .line 264
    .line 265
    move-wide v2, v3

    .line 266
    move v4, v12

    .line 267
    move v5, v9

    .line 268
    invoke-static/range {v0 .. v5}, Lr0/Q;->m(FFJFF)Z

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    goto :goto_0

    .line 273
    :cond_5
    cmpl-float v3, v1, v13

    .line 274
    .line 275
    if-lez v3, :cond_0

    .line 276
    .line 277
    cmpl-float v3, v2, v14

    .line 278
    .line 279
    if-lez v3, :cond_0

    .line 280
    .line 281
    iget-wide v3, v0, LY/g;->g:J

    .line 282
    .line 283
    move/from16 v0, p1

    .line 284
    .line 285
    move/from16 v1, p2

    .line 286
    .line 287
    move-wide v2, v3

    .line 288
    move v4, v13

    .line 289
    move v5, v14

    .line 290
    invoke-static/range {v0 .. v5}, Lr0/Q;->m(FFJFF)Z

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    goto :goto_0

    .line 295
    :cond_6
    move-object/from16 v3, p4

    .line 296
    .line 297
    if-nez v3, :cond_7

    .line 298
    .line 299
    invoke-static {}, LZ/J;->h()LZ/i;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    goto :goto_1

    .line 304
    :cond_7
    move-object v4, v3

    .line 305
    :goto_1
    invoke-static {v4, v0}, LZ/I;->a(LZ/I;LY/g;)V

    .line 306
    .line 307
    .line 308
    move-object/from16 v5, p3

    .line 309
    .line 310
    invoke-static {v4, v1, v2, v5, v3}, Lr0/Q;->k(LZ/I;FFLZ/I;LZ/I;)Z

    .line 311
    .line 312
    .line 313
    move-result v6

    .line 314
    goto :goto_2

    .line 315
    :cond_8
    move-object v5, v3

    .line 316
    move-object v3, v4

    .line 317
    instance-of v4, v0, LZ/E;

    .line 318
    .line 319
    if-eqz v4, :cond_a

    .line 320
    .line 321
    check-cast v0, LZ/E;

    .line 322
    .line 323
    iget-object v0, v0, LZ/E;->a:LZ/i;

    .line 324
    .line 325
    invoke-static {v0, v1, v2, v5, v3}, Lr0/Q;->k(LZ/I;FFLZ/I;LZ/I;)Z

    .line 326
    .line 327
    .line 328
    move-result v6

    .line 329
    :cond_9
    :goto_2
    return v6

    .line 330
    :cond_a
    new-instance v0, LM1/o;

    .line 331
    .line 332
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 333
    .line 334
    .line 335
    throw v0
.end method

.method public static final k(LZ/I;FFLZ/I;LZ/I;)Z
    .locals 4

    .line 1
    new-instance v0, LY/e;

    .line 2
    .line 3
    const v1, 0x3ba3d70a    # 0.005f

    .line 4
    .line 5
    .line 6
    sub-float v2, p1, v1

    .line 7
    .line 8
    sub-float v3, p2, v1

    .line 9
    .line 10
    add-float/2addr p1, v1

    .line 11
    add-float/2addr p2, v1

    .line 12
    invoke-direct {v0, v2, v3, p1, p2}, LY/e;-><init>(FFFF)V

    .line 13
    .line 14
    .line 15
    if-nez p3, :cond_0

    .line 16
    .line 17
    invoke-static {}, LZ/J;->h()LZ/i;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    :cond_0
    move-object p1, p3

    .line 22
    check-cast p1, LZ/i;

    .line 23
    .line 24
    iget p2, v0, LY/e;->a:F

    .line 25
    .line 26
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_7

    .line 31
    .line 32
    iget v1, v0, LY/e;->b:F

    .line 33
    .line 34
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_7

    .line 39
    .line 40
    iget v2, v0, LY/e;->c:F

    .line 41
    .line 42
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_7

    .line 47
    .line 48
    iget v0, v0, LY/e;->d:F

    .line 49
    .line 50
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_7

    .line 55
    .line 56
    iget-object v3, p1, LZ/i;->b:Landroid/graphics/RectF;

    .line 57
    .line 58
    if-nez v3, :cond_1

    .line 59
    .line 60
    new-instance v3, Landroid/graphics/RectF;

    .line 61
    .line 62
    invoke-direct {v3}, Landroid/graphics/RectF;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object v3, p1, LZ/i;->b:Landroid/graphics/RectF;

    .line 66
    .line 67
    :cond_1
    iget-object v3, p1, LZ/i;->b:Landroid/graphics/RectF;

    .line 68
    .line 69
    invoke-static {v3}, LD1/i;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, p2, v1, v2, v0}, Landroid/graphics/RectF;->set(FFFF)V

    .line 73
    .line 74
    .line 75
    iget-object p2, p1, LZ/i;->b:Landroid/graphics/RectF;

    .line 76
    .line 77
    invoke-static {p2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const/4 v0, 0x1

    .line 81
    invoke-static {v0}, Lm/g;->c(I)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_3

    .line 86
    .line 87
    if-ne v1, v0, :cond_2

    .line 88
    .line 89
    sget-object v0, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    new-instance p0, LM1/o;

    .line 93
    .line 94
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 95
    .line 96
    .line 97
    throw p0

    .line 98
    :cond_3
    sget-object v0, Landroid/graphics/Path$Direction;->CCW:Landroid/graphics/Path$Direction;

    .line 99
    .line 100
    :goto_0
    iget-object p1, p1, LZ/i;->a:Landroid/graphics/Path;

    .line 101
    .line 102
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Path;->addRect(Landroid/graphics/RectF;Landroid/graphics/Path$Direction;)V

    .line 103
    .line 104
    .line 105
    if-nez p4, :cond_4

    .line 106
    .line 107
    invoke-static {}, LZ/J;->h()LZ/i;

    .line 108
    .line 109
    .line 110
    move-result-object p4

    .line 111
    :cond_4
    check-cast p4, LZ/i;

    .line 112
    .line 113
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    sget-object p1, Landroid/graphics/Path$Op;->INTERSECT:Landroid/graphics/Path$Op;

    .line 117
    .line 118
    instance-of p2, p0, LZ/i;

    .line 119
    .line 120
    const-string v0, "Unable to obtain android.graphics.Path"

    .line 121
    .line 122
    if-eqz p2, :cond_6

    .line 123
    .line 124
    check-cast p0, LZ/i;

    .line 125
    .line 126
    iget-object p0, p0, LZ/i;->a:Landroid/graphics/Path;

    .line 127
    .line 128
    instance-of p2, p3, LZ/i;

    .line 129
    .line 130
    if-eqz p2, :cond_5

    .line 131
    .line 132
    move-object p2, p3

    .line 133
    check-cast p2, LZ/i;

    .line 134
    .line 135
    iget-object p2, p2, LZ/i;->a:Landroid/graphics/Path;

    .line 136
    .line 137
    iget-object v0, p4, LZ/i;->a:Landroid/graphics/Path;

    .line 138
    .line 139
    invoke-virtual {v0, p0, p2, p1}, Landroid/graphics/Path;->op(Landroid/graphics/Path;Landroid/graphics/Path;Landroid/graphics/Path$Op;)Z

    .line 140
    .line 141
    .line 142
    iget-object p0, p4, LZ/i;->a:Landroid/graphics/Path;

    .line 143
    .line 144
    invoke-virtual {p0}, Landroid/graphics/Path;->isEmpty()Z

    .line 145
    .line 146
    .line 147
    move-result p0

    .line 148
    invoke-virtual {p4}, LZ/i;->b()V

    .line 149
    .line 150
    .line 151
    check-cast p3, LZ/i;

    .line 152
    .line 153
    invoke-virtual {p3}, LZ/i;->b()V

    .line 154
    .line 155
    .line 156
    xor-int/lit8 p0, p0, 0x1

    .line 157
    .line 158
    return p0

    .line 159
    :cond_5
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 160
    .line 161
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw p0

    .line 165
    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 166
    .line 167
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p0

    .line 171
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 172
    .line 173
    const-string p1, "Invalid rectangle, make sure no value is NaN"

    .line 174
    .line 175
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p0
.end method

.method public static final l(Lx0/m;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lx0/m;->c()Lq0/Z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/Z;->P0()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    if-nez v0, :cond_1

    .line 15
    .line 16
    sget-object v0, Lx0/p;->m:Lx0/s;

    .line 17
    .line 18
    iget-object p0, p0, Lx0/m;->d:Lx0/i;

    .line 19
    .line 20
    iget-object p0, p0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 21
    .line 22
    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_1

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    :cond_1
    return v1
.end method

.method public static final m(FFJFF)Z
    .locals 0

    .line 1
    sub-float/2addr p0, p4

    .line 2
    sub-float/2addr p1, p5

    .line 3
    invoke-static {p2, p3}, LY/a;->b(J)F

    .line 4
    .line 5
    .line 6
    move-result p4

    .line 7
    invoke-static {p2, p3}, LY/a;->c(J)F

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    mul-float/2addr p0, p0

    .line 12
    mul-float/2addr p4, p4

    .line 13
    div-float/2addr p0, p4

    .line 14
    mul-float/2addr p1, p1

    .line 15
    mul-float/2addr p2, p2

    .line 16
    div-float/2addr p1, p2

    .line 17
    add-float/2addr p1, p0

    .line 18
    const/high16 p0, 0x3f800000    # 1.0f

    .line 19
    .line 20
    cmpg-float p0, p1, p0

    .line 21
    .line 22
    if-gtz p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    :goto_0
    return p0
.end method

.method public static final n([F[F)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v1, v2, v0, v2}, Lr0/Q;->d([FI[FI)F

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v4, 0x1

    .line 11
    invoke-static {v1, v2, v0, v4}, Lr0/Q;->d([FI[FI)F

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    const/4 v6, 0x2

    .line 16
    invoke-static {v1, v2, v0, v6}, Lr0/Q;->d([FI[FI)F

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    const/4 v8, 0x3

    .line 21
    invoke-static {v1, v2, v0, v8}, Lr0/Q;->d([FI[FI)F

    .line 22
    .line 23
    .line 24
    move-result v9

    .line 25
    invoke-static {v1, v4, v0, v2}, Lr0/Q;->d([FI[FI)F

    .line 26
    .line 27
    .line 28
    move-result v10

    .line 29
    invoke-static {v1, v4, v0, v4}, Lr0/Q;->d([FI[FI)F

    .line 30
    .line 31
    .line 32
    move-result v11

    .line 33
    invoke-static {v1, v4, v0, v6}, Lr0/Q;->d([FI[FI)F

    .line 34
    .line 35
    .line 36
    move-result v12

    .line 37
    invoke-static {v1, v4, v0, v8}, Lr0/Q;->d([FI[FI)F

    .line 38
    .line 39
    .line 40
    move-result v13

    .line 41
    invoke-static {v1, v6, v0, v2}, Lr0/Q;->d([FI[FI)F

    .line 42
    .line 43
    .line 44
    move-result v14

    .line 45
    invoke-static {v1, v6, v0, v4}, Lr0/Q;->d([FI[FI)F

    .line 46
    .line 47
    .line 48
    move-result v15

    .line 49
    invoke-static {v1, v6, v0, v6}, Lr0/Q;->d([FI[FI)F

    .line 50
    .line 51
    .line 52
    move-result v16

    .line 53
    invoke-static {v1, v6, v0, v8}, Lr0/Q;->d([FI[FI)F

    .line 54
    .line 55
    .line 56
    move-result v17

    .line 57
    invoke-static {v1, v8, v0, v2}, Lr0/Q;->d([FI[FI)F

    .line 58
    .line 59
    .line 60
    move-result v18

    .line 61
    invoke-static {v1, v8, v0, v4}, Lr0/Q;->d([FI[FI)F

    .line 62
    .line 63
    .line 64
    move-result v19

    .line 65
    invoke-static {v1, v8, v0, v6}, Lr0/Q;->d([FI[FI)F

    .line 66
    .line 67
    .line 68
    move-result v20

    .line 69
    invoke-static {v1, v8, v0, v8}, Lr0/Q;->d([FI[FI)F

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    aput v3, v0, v2

    .line 74
    .line 75
    aput v5, v0, v4

    .line 76
    .line 77
    aput v7, v0, v6

    .line 78
    .line 79
    aput v9, v0, v8

    .line 80
    .line 81
    const/4 v2, 0x4

    .line 82
    aput v10, v0, v2

    .line 83
    .line 84
    const/4 v2, 0x5

    .line 85
    aput v11, v0, v2

    .line 86
    .line 87
    const/4 v2, 0x6

    .line 88
    aput v12, v0, v2

    .line 89
    .line 90
    const/4 v2, 0x7

    .line 91
    aput v13, v0, v2

    .line 92
    .line 93
    const/16 v2, 0x8

    .line 94
    .line 95
    aput v14, v0, v2

    .line 96
    .line 97
    const/16 v2, 0x9

    .line 98
    .line 99
    aput v15, v0, v2

    .line 100
    .line 101
    const/16 v2, 0xa

    .line 102
    .line 103
    aput v16, v0, v2

    .line 104
    .line 105
    const/16 v2, 0xb

    .line 106
    .line 107
    aput v17, v0, v2

    .line 108
    .line 109
    const/16 v2, 0xc

    .line 110
    .line 111
    aput v18, v0, v2

    .line 112
    .line 113
    const/16 v2, 0xd

    .line 114
    .line 115
    aput v19, v0, v2

    .line 116
    .line 117
    const/16 v2, 0xe

    .line 118
    .line 119
    aput v20, v0, v2

    .line 120
    .line 121
    const/16 v2, 0xf

    .line 122
    .line 123
    aput v1, v0, v2

    .line 124
    .line 125
    return-void
.end method

.method public static final o(Lr0/g0;I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lr0/g0;->getLayoutNodeToHolder()Ljava/util/HashMap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Iterable;

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v1, v0

    .line 26
    check-cast v1, Ljava/util/Map$Entry;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lq0/D;

    .line 33
    .line 34
    iget v1, v1, Lq0/D;->e:I

    .line 35
    .line 36
    if-ne v1, p1, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v0, 0x0

    .line 40
    :goto_0
    check-cast v0, Ljava/util/Map$Entry;

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-nez p0, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    new-instance p0, Ljava/lang/ClassCastException;

    .line 52
    .line 53
    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_3
    :goto_1
    return-void
.end method

.method public static final p(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->isAnonymousClass()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const/16 v0, 0x40

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    const/4 v0, 0x1

    .line 54
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    const-string v0, "%07x"

    .line 59
    .line 60
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
.end method

.method public static final q(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lx0/f;->a(II)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string p0, "android.widget.Button"

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    invoke-static {p0, v0}, Lx0/f;->a(II)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const-string p0, "android.widget.CheckBox"

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x3

    .line 22
    invoke-static {p0, v0}, Lx0/f;->a(II)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    const-string p0, "android.widget.RadioButton"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 v0, 0x5

    .line 32
    invoke-static {p0, v0}, Lx0/f;->a(II)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    const-string p0, "android.widget.ImageView"

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    const/4 v0, 0x6

    .line 42
    invoke-static {p0, v0}, Lx0/f;->a(II)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_4

    .line 47
    .line 48
    const-string p0, "android.widget.Spinner"

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_4
    const/4 p0, 0x0

    .line 52
    :goto_0
    return-object p0
.end method

.method public static r(Landroid/view/View;)V
    .locals 10

    .line 1
    const-class v0, Ljava/lang/String;

    .line 2
    .line 3
    const-class v1, Ljava/lang/Class;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    :try_start_0
    sget-boolean v3, Lr0/Y0;->v:Z

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    if-nez v3, :cond_3

    .line 10
    .line 11
    sput-boolean v2, Lr0/Y0;->v:Z

    .line 12
    .line 13
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    const/16 v5, 0x1c

    .line 16
    .line 17
    const-string v6, "mRecreateDisplayList"

    .line 18
    .line 19
    const-string v7, "updateDisplayListIfDirty"

    .line 20
    .line 21
    const-class v8, Landroid/view/View;

    .line 22
    .line 23
    if-ge v3, v5, :cond_0

    .line 24
    .line 25
    :try_start_1
    invoke-virtual {v8, v7, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lr0/Y0;->t:Ljava/lang/reflect/Method;

    .line 30
    .line 31
    invoke-virtual {v8, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lr0/Y0;->u:Ljava/lang/reflect/Field;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const-string v3, "getDeclaredMethod"

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    new-array v9, v5, [Ljava/lang/Class;

    .line 42
    .line 43
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    filled-new-array {v0, v9}, [Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    move-result-object v9

    .line 51
    invoke-virtual {v1, v3, v9}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    new-array v5, v5, [Ljava/lang/Class;

    .line 56
    .line 57
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {v3, v8, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Ljava/lang/reflect/Method;

    .line 66
    .line 67
    sput-object v3, Lr0/Y0;->t:Ljava/lang/reflect/Method;

    .line 68
    .line 69
    const-string v3, "getDeclaredField"

    .line 70
    .line 71
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v1, v3, v0}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v0, v8, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Ljava/lang/reflect/Field;

    .line 88
    .line 89
    sput-object v0, Lr0/Y0;->u:Ljava/lang/reflect/Field;

    .line 90
    .line 91
    :goto_0
    sget-object v0, Lr0/Y0;->t:Ljava/lang/reflect/Method;

    .line 92
    .line 93
    if-nez v0, :cond_1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_1
    invoke-virtual {v0, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 97
    .line 98
    .line 99
    :goto_1
    sget-object v0, Lr0/Y0;->u:Ljava/lang/reflect/Field;

    .line 100
    .line 101
    if-nez v0, :cond_2

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_2
    invoke-virtual {v0, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 105
    .line 106
    .line 107
    :cond_3
    :goto_2
    sget-object v0, Lr0/Y0;->u:Ljava/lang/reflect/Field;

    .line 108
    .line 109
    if-eqz v0, :cond_4

    .line 110
    .line 111
    invoke-virtual {v0, p0, v2}, Ljava/lang/reflect/Field;->setBoolean(Ljava/lang/Object;Z)V

    .line 112
    .line 113
    .line 114
    :cond_4
    sget-object v0, Lr0/Y0;->t:Ljava/lang/reflect/Method;

    .line 115
    .line 116
    if-eqz v0, :cond_5

    .line 117
    .line 118
    invoke-virtual {v0, p0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 119
    .line 120
    .line 121
    goto :goto_3

    .line 122
    :catchall_0
    sput-boolean v2, Lr0/Y0;->w:Z

    .line 123
    .line 124
    :cond_5
    :goto_3
    return-void
.end method
