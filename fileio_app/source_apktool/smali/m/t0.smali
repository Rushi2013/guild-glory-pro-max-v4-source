.class public final Lm/t0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm/p0;


# instance fields
.field public final d:Lj/q;

.field public final e:Lj/r;

.field public final f:I

.field public final g:LA/s;

.field public h:[I

.field public i:[F

.field public j:Lm/o;

.field public k:Lm/o;

.field public l:Lm/o;

.field public m:Lm/o;

.field public n:[F

.field public o:[F

.field public p:LA/Z;


# direct methods
.method public constructor <init>(Lj/q;Lj/r;ILA/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm/t0;->d:Lj/q;

    .line 5
    .line 6
    iput-object p2, p0, Lm/t0;->e:Lj/r;

    .line 7
    .line 8
    iput p3, p0, Lm/t0;->f:I

    .line 9
    .line 10
    iput-object p4, p0, Lm/t0;->g:LA/s;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c(I)I
    .locals 5

    .line 1
    iget-object v0, p0, Lm/t0;->d:Lj/q;

    .line 2
    .line 3
    iget v1, v0, Lj/q;->b:I

    .line 4
    .line 5
    if-ltz v1, :cond_4

    .line 6
    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-gt v2, v1, :cond_1

    .line 11
    .line 12
    add-int v3, v2, v1

    .line 13
    .line 14
    ushr-int/lit8 v3, v3, 0x1

    .line 15
    .line 16
    invoke-virtual {v0, v3}, Lj/q;->c(I)I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-ge v4, p1, :cond_0

    .line 21
    .line 22
    add-int/lit8 v2, v3, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    if-le v4, p1, :cond_2

    .line 26
    .line 27
    add-int/lit8 v1, v3, -0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    neg-int v3, v2

    .line 33
    :cond_2
    const/4 p1, -0x1

    .line 34
    if-ge v3, p1, :cond_3

    .line 35
    .line 36
    add-int/lit8 v3, v3, 0x2

    .line 37
    .line 38
    neg-int v3, v3

    .line 39
    :cond_3
    return v3

    .line 40
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v0, "fromIndex(0) > toIndex("

    .line 43
    .line 44
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const/16 v0, 0x29

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0
.end method

.method public final d(JLm/o;Lm/o;Lm/o;)Lm/o;
    .locals 17

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v7, p5

    .line 4
    .line 5
    const-wide/32 v8, 0xf4240

    .line 6
    .line 7
    .line 8
    div-long v0, p1, v8

    .line 9
    .line 10
    const/4 v10, 0x0

    .line 11
    int-to-long v2, v10

    .line 12
    sub-long v11, v0, v2

    .line 13
    .line 14
    iget v0, v6, Lm/t0;->f:I

    .line 15
    .line 16
    int-to-long v0, v0

    .line 17
    const-wide/16 v13, 0x0

    .line 18
    .line 19
    move-wide v15, v0

    .line 20
    invoke-static/range {v11 .. v16}, La/a;->v(JJJ)J

    .line 21
    .line 22
    .line 23
    move-result-wide v11

    .line 24
    const-wide/16 v0, 0x0

    .line 25
    .line 26
    cmp-long v0, v11, v0

    .line 27
    .line 28
    if-gez v0, :cond_0

    .line 29
    .line 30
    return-object v7

    .line 31
    :cond_0
    move-object/from16 v13, p3

    .line 32
    .line 33
    move-object/from16 v14, p4

    .line 34
    .line 35
    invoke-virtual {v6, v13, v14, v7}, Lm/t0;->g(Lm/o;Lm/o;Lm/o;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, v6, Lm/t0;->p:LA/Z;

    .line 39
    .line 40
    const/4 v15, 0x0

    .line 41
    const-string v16, "velocityVector"

    .line 42
    .line 43
    if-eqz v0, :cond_f

    .line 44
    .line 45
    long-to-int v0, v11

    .line 46
    invoke-virtual {v6, v0}, Lm/t0;->c(I)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    invoke-virtual {v6, v1, v0, v10}, Lm/t0;->e(IIZ)F

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iget-object v1, v6, Lm/t0;->p:LA/Z;

    .line 55
    .line 56
    if-eqz v1, :cond_e

    .line 57
    .line 58
    iget-object v2, v6, Lm/t0;->o:[F

    .line 59
    .line 60
    const-string v3, "slopeArray"

    .line 61
    .line 62
    if-eqz v2, :cond_d

    .line 63
    .line 64
    iget-object v1, v1, LA/Z;->e:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v1, [[Lm/q;

    .line 67
    .line 68
    aget-object v4, v1, v10

    .line 69
    .line 70
    aget-object v4, v4, v10

    .line 71
    .line 72
    iget v4, v4, Lm/q;->a:F

    .line 73
    .line 74
    cmpg-float v5, v0, v4

    .line 75
    .line 76
    const/4 v7, 0x1

    .line 77
    if-gez v5, :cond_1

    .line 78
    .line 79
    move v0, v4

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    array-length v4, v1

    .line 82
    sub-int/2addr v4, v7

    .line 83
    aget-object v4, v1, v4

    .line 84
    .line 85
    aget-object v4, v4, v10

    .line 86
    .line 87
    iget v4, v4, Lm/q;->b:F

    .line 88
    .line 89
    cmpl-float v4, v0, v4

    .line 90
    .line 91
    if-lez v4, :cond_2

    .line 92
    .line 93
    array-length v0, v1

    .line 94
    sub-int/2addr v0, v7

    .line 95
    aget-object v0, v1, v0

    .line 96
    .line 97
    aget-object v0, v0, v10

    .line 98
    .line 99
    iget v0, v0, Lm/q;->b:F

    .line 100
    .line 101
    :cond_2
    :goto_0
    array-length v4, v1

    .line 102
    move v5, v10

    .line 103
    move v8, v5

    .line 104
    :goto_1
    if-ge v5, v4, :cond_7

    .line 105
    .line 106
    move v9, v10

    .line 107
    move v11, v9

    .line 108
    :goto_2
    array-length v12, v2

    .line 109
    if-ge v9, v12, :cond_5

    .line 110
    .line 111
    aget-object v12, v1, v5

    .line 112
    .line 113
    aget-object v12, v12, v11

    .line 114
    .line 115
    iget v13, v12, Lm/q;->b:F

    .line 116
    .line 117
    cmpg-float v13, v0, v13

    .line 118
    .line 119
    if-gtz v13, :cond_4

    .line 120
    .line 121
    iget-boolean v8, v12, Lm/q;->r:Z

    .line 122
    .line 123
    if-eqz v8, :cond_3

    .line 124
    .line 125
    iget v8, v12, Lm/q;->n:F

    .line 126
    .line 127
    aput v8, v2, v9

    .line 128
    .line 129
    add-int/lit8 v8, v9, 0x1

    .line 130
    .line 131
    iget v12, v12, Lm/q;->o:F

    .line 132
    .line 133
    aput v12, v2, v8

    .line 134
    .line 135
    :goto_3
    move v8, v7

    .line 136
    goto :goto_4

    .line 137
    :cond_3
    invoke-virtual {v12, v0}, Lm/q;->c(F)V

    .line 138
    .line 139
    .line 140
    aget-object v8, v1, v5

    .line 141
    .line 142
    aget-object v8, v8, v11

    .line 143
    .line 144
    invoke-virtual {v8}, Lm/q;->a()F

    .line 145
    .line 146
    .line 147
    move-result v8

    .line 148
    aput v8, v2, v9

    .line 149
    .line 150
    add-int/lit8 v8, v9, 0x1

    .line 151
    .line 152
    aget-object v12, v1, v5

    .line 153
    .line 154
    aget-object v12, v12, v11

    .line 155
    .line 156
    invoke-virtual {v12}, Lm/q;->b()F

    .line 157
    .line 158
    .line 159
    move-result v12

    .line 160
    aput v12, v2, v8

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_4
    :goto_4
    add-int/lit8 v9, v9, 0x2

    .line 164
    .line 165
    add-int/lit8 v11, v11, 0x1

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_5
    if-eqz v8, :cond_6

    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_6
    add-int/lit8 v5, v5, 0x1

    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_7
    :goto_5
    iget-object v0, v6, Lm/t0;->o:[F

    .line 175
    .line 176
    if-eqz v0, :cond_c

    .line 177
    .line 178
    array-length v0, v0

    .line 179
    :goto_6
    if-ge v10, v0, :cond_a

    .line 180
    .line 181
    iget-object v1, v6, Lm/t0;->k:Lm/o;

    .line 182
    .line 183
    if-eqz v1, :cond_9

    .line 184
    .line 185
    iget-object v2, v6, Lm/t0;->o:[F

    .line 186
    .line 187
    if-eqz v2, :cond_8

    .line 188
    .line 189
    aget v2, v2, v10

    .line 190
    .line 191
    invoke-virtual {v1, v2, v10}, Lm/o;->e(FI)V

    .line 192
    .line 193
    .line 194
    add-int/lit8 v10, v10, 0x1

    .line 195
    .line 196
    goto :goto_6

    .line 197
    :cond_8
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    throw v15

    .line 201
    :cond_9
    invoke-static/range {v16 .. v16}, LD1/i;->h(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw v15

    .line 205
    :cond_a
    iget-object v0, v6, Lm/t0;->k:Lm/o;

    .line 206
    .line 207
    if-eqz v0, :cond_b

    .line 208
    .line 209
    return-object v0

    .line 210
    :cond_b
    invoke-static/range {v16 .. v16}, LD1/i;->h(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    throw v15

    .line 214
    :cond_c
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    throw v15

    .line 218
    :cond_d
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    throw v15

    .line 222
    :cond_e
    const-string v0, "arcSpline"

    .line 223
    .line 224
    invoke-static {v0}, LD1/i;->h(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw v15

    .line 228
    :cond_f
    const-wide/16 v0, 0x1

    .line 229
    .line 230
    sub-long v0, v11, v0

    .line 231
    .line 232
    mul-long v1, v0, v8

    .line 233
    .line 234
    move-object/from16 v0, p0

    .line 235
    .line 236
    move-object/from16 v3, p3

    .line 237
    .line 238
    move-object/from16 v4, p4

    .line 239
    .line 240
    move-object/from16 v5, p5

    .line 241
    .line 242
    invoke-virtual/range {v0 .. v5}, Lm/t0;->f(JLm/o;Lm/o;Lm/o;)Lm/o;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    mul-long v1, v11, v8

    .line 247
    .line 248
    move-object/from16 v0, p0

    .line 249
    .line 250
    move-object/from16 v3, p3

    .line 251
    .line 252
    move-object/from16 v4, p4

    .line 253
    .line 254
    move-object v8, v5

    .line 255
    move-object/from16 v5, p5

    .line 256
    .line 257
    invoke-virtual/range {v0 .. v5}, Lm/t0;->f(JLm/o;Lm/o;Lm/o;)Lm/o;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-virtual {v8}, Lm/o;->b()I

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    :goto_7
    if-ge v10, v1, :cond_11

    .line 266
    .line 267
    iget-object v2, v6, Lm/t0;->k:Lm/o;

    .line 268
    .line 269
    if-eqz v2, :cond_10

    .line 270
    .line 271
    invoke-virtual {v8, v10}, Lm/o;->a(I)F

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    invoke-virtual {v0, v10}, Lm/o;->a(I)F

    .line 276
    .line 277
    .line 278
    move-result v4

    .line 279
    sub-float/2addr v3, v4

    .line 280
    const/high16 v4, 0x447a0000    # 1000.0f

    .line 281
    .line 282
    mul-float/2addr v3, v4

    .line 283
    invoke-virtual {v2, v3, v10}, Lm/o;->e(FI)V

    .line 284
    .line 285
    .line 286
    add-int/lit8 v10, v10, 0x1

    .line 287
    .line 288
    goto :goto_7

    .line 289
    :cond_10
    invoke-static/range {v16 .. v16}, LD1/i;->h(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    throw v15

    .line 293
    :cond_11
    iget-object v0, v6, Lm/t0;->k:Lm/o;

    .line 294
    .line 295
    if-eqz v0, :cond_12

    .line 296
    .line 297
    return-object v0

    .line 298
    :cond_12
    invoke-static/range {v16 .. v16}, LD1/i;->h(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    throw v15
.end method

.method public final e(IIZ)F
    .locals 4

    .line 1
    iget-object v0, p0, Lm/t0;->d:Lj/q;

    .line 2
    .line 3
    iget v1, v0, Lj/q;->b:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    const-wide/16 v2, 0x3e8

    .line 8
    .line 9
    if-lt p1, v1, :cond_0

    .line 10
    .line 11
    int-to-float p1, p2

    .line 12
    :goto_0
    long-to-float p2, v2

    .line 13
    div-float/2addr p1, p2

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-virtual {v0, p1}, Lj/q;->c(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-int/lit8 p1, p1, 0x1

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lj/q;->c(I)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-ne p2, v1, :cond_1

    .line 26
    .line 27
    int-to-float p1, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    sub-int/2addr p1, v1

    .line 30
    iget-object v0, p0, Lm/t0;->e:Lj/r;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lj/r;->e(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lm/s0;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    iget-object v0, v0, Lm/s0;->b:Lm/w;

    .line 41
    .line 42
    if-nez v0, :cond_3

    .line 43
    .line 44
    :cond_2
    iget-object v0, p0, Lm/t0;->g:LA/s;

    .line 45
    .line 46
    :cond_3
    sub-int/2addr p2, v1

    .line 47
    int-to-float p2, p2

    .line 48
    int-to-float p1, p1

    .line 49
    div-float/2addr p2, p1

    .line 50
    invoke-interface {v0, p2}, Lm/w;->a(F)F

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p3, :cond_4

    .line 55
    .line 56
    return p2

    .line 57
    :cond_4
    mul-float/2addr p1, p2

    .line 58
    int-to-float p2, v1

    .line 59
    add-float/2addr p1, p2

    .line 60
    goto :goto_0
.end method

.method public final f(JLm/o;Lm/o;Lm/o;)Lm/o;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const-wide/32 v4, 0xf4240

    .line 9
    .line 10
    .line 11
    div-long v4, p1, v4

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    int-to-long v7, v6

    .line 15
    sub-long v9, v4, v7

    .line 16
    .line 17
    iget v4, v0, Lm/t0;->f:I

    .line 18
    .line 19
    int-to-long v13, v4

    .line 20
    const-wide/16 v11, 0x0

    .line 21
    .line 22
    invoke-static/range {v9 .. v14}, La/a;->v(JJJ)J

    .line 23
    .line 24
    .line 25
    move-result-wide v7

    .line 26
    long-to-int v5, v7

    .line 27
    iget-object v7, v0, Lm/t0;->e:Lj/r;

    .line 28
    .line 29
    invoke-virtual {v7, v5}, Lj/r;->b(I)Z

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    if-eqz v8, :cond_0

    .line 34
    .line 35
    invoke-virtual {v7, v5}, Lj/r;->e(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    check-cast v1, Lm/s0;

    .line 43
    .line 44
    iget-object v1, v1, Lm/s0;->a:Lm/o;

    .line 45
    .line 46
    return-object v1

    .line 47
    :cond_0
    if-lt v5, v4, :cond_1

    .line 48
    .line 49
    return-object v2

    .line 50
    :cond_1
    if-gtz v5, :cond_2

    .line 51
    .line 52
    return-object v1

    .line 53
    :cond_2
    move-object/from16 v4, p5

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2, v4}, Lm/t0;->g(Lm/o;Lm/o;Lm/o;)V

    .line 56
    .line 57
    .line 58
    iget-object v4, v0, Lm/t0;->p:LA/Z;

    .line 59
    .line 60
    const-string v9, "valueVector"

    .line 61
    .line 62
    if-eqz v4, :cond_13

    .line 63
    .line 64
    invoke-virtual {v0, v5}, Lm/t0;->c(I)I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {v0, v1, v5, v6}, Lm/t0;->e(IIZ)F

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    iget-object v2, v0, Lm/t0;->p:LA/Z;

    .line 73
    .line 74
    if-eqz v2, :cond_12

    .line 75
    .line 76
    iget-object v4, v0, Lm/t0;->n:[F

    .line 77
    .line 78
    const-string v5, "posArray"

    .line 79
    .line 80
    if-eqz v4, :cond_11

    .line 81
    .line 82
    iget-object v2, v2, LA/Z;->e:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v2, [[Lm/q;

    .line 85
    .line 86
    aget-object v7, v2, v6

    .line 87
    .line 88
    aget-object v7, v7, v6

    .line 89
    .line 90
    iget v7, v7, Lm/q;->a:F

    .line 91
    .line 92
    cmpg-float v10, v1, v7

    .line 93
    .line 94
    if-ltz v10, :cond_8

    .line 95
    .line 96
    array-length v10, v2

    .line 97
    sub-int/2addr v10, v3

    .line 98
    aget-object v10, v2, v10

    .line 99
    .line 100
    aget-object v10, v10, v6

    .line 101
    .line 102
    iget v10, v10, Lm/q;->b:F

    .line 103
    .line 104
    cmpl-float v10, v1, v10

    .line 105
    .line 106
    if-lez v10, :cond_3

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_3
    array-length v7, v2

    .line 110
    move v10, v6

    .line 111
    move v11, v10

    .line 112
    :goto_0
    if-ge v10, v7, :cond_b

    .line 113
    .line 114
    move v12, v6

    .line 115
    move v13, v12

    .line 116
    :goto_1
    array-length v14, v4

    .line 117
    if-ge v12, v14, :cond_6

    .line 118
    .line 119
    aget-object v14, v2, v10

    .line 120
    .line 121
    aget-object v14, v14, v13

    .line 122
    .line 123
    iget v15, v14, Lm/q;->b:F

    .line 124
    .line 125
    cmpg-float v15, v1, v15

    .line 126
    .line 127
    if-gtz v15, :cond_5

    .line 128
    .line 129
    iget-boolean v11, v14, Lm/q;->r:Z

    .line 130
    .line 131
    if-eqz v11, :cond_4

    .line 132
    .line 133
    iget v11, v14, Lm/q;->a:F

    .line 134
    .line 135
    sub-float v15, v1, v11

    .line 136
    .line 137
    iget v8, v14, Lm/q;->k:F

    .line 138
    .line 139
    mul-float/2addr v15, v8

    .line 140
    iget v6, v14, Lm/q;->e:F

    .line 141
    .line 142
    iget v3, v14, Lm/q;->c:F

    .line 143
    .line 144
    sub-float/2addr v6, v3

    .line 145
    mul-float/2addr v6, v15

    .line 146
    add-float/2addr v6, v3

    .line 147
    aput v6, v4, v12

    .line 148
    .line 149
    const/4 v3, 0x1

    .line 150
    add-int/lit8 v6, v12, 0x1

    .line 151
    .line 152
    sub-float v3, v1, v11

    .line 153
    .line 154
    mul-float/2addr v3, v8

    .line 155
    iget v8, v14, Lm/q;->f:F

    .line 156
    .line 157
    iget v11, v14, Lm/q;->d:F

    .line 158
    .line 159
    sub-float/2addr v8, v11

    .line 160
    mul-float/2addr v8, v3

    .line 161
    add-float/2addr v8, v11

    .line 162
    aput v8, v4, v6

    .line 163
    .line 164
    :goto_2
    const/4 v11, 0x1

    .line 165
    goto :goto_3

    .line 166
    :cond_4
    invoke-virtual {v14, v1}, Lm/q;->c(F)V

    .line 167
    .line 168
    .line 169
    aget-object v3, v2, v10

    .line 170
    .line 171
    aget-object v3, v3, v13

    .line 172
    .line 173
    iget v6, v3, Lm/q;->l:F

    .line 174
    .line 175
    iget v8, v3, Lm/q;->h:F

    .line 176
    .line 177
    mul-float/2addr v6, v8

    .line 178
    iget v8, v3, Lm/q;->n:F

    .line 179
    .line 180
    add-float/2addr v6, v8

    .line 181
    aput v6, v4, v12

    .line 182
    .line 183
    const/4 v6, 0x1

    .line 184
    add-int/lit8 v8, v12, 0x1

    .line 185
    .line 186
    iget v6, v3, Lm/q;->m:F

    .line 187
    .line 188
    iget v11, v3, Lm/q;->i:F

    .line 189
    .line 190
    mul-float/2addr v6, v11

    .line 191
    iget v3, v3, Lm/q;->o:F

    .line 192
    .line 193
    add-float/2addr v6, v3

    .line 194
    aput v6, v4, v8

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_5
    :goto_3
    add-int/lit8 v12, v12, 0x2

    .line 198
    .line 199
    const/4 v3, 0x1

    .line 200
    add-int/2addr v13, v3

    .line 201
    const/4 v6, 0x0

    .line 202
    goto :goto_1

    .line 203
    :cond_6
    if-eqz v11, :cond_7

    .line 204
    .line 205
    goto/16 :goto_8

    .line 206
    .line 207
    :cond_7
    add-int/2addr v10, v3

    .line 208
    const/4 v6, 0x0

    .line 209
    goto :goto_0

    .line 210
    :cond_8
    :goto_4
    array-length v6, v2

    .line 211
    sub-int/2addr v6, v3

    .line 212
    aget-object v6, v2, v6

    .line 213
    .line 214
    const/4 v8, 0x0

    .line 215
    aget-object v6, v6, v8

    .line 216
    .line 217
    iget v6, v6, Lm/q;->b:F

    .line 218
    .line 219
    cmpl-float v6, v1, v6

    .line 220
    .line 221
    if-lez v6, :cond_9

    .line 222
    .line 223
    array-length v6, v2

    .line 224
    sub-int/2addr v6, v3

    .line 225
    array-length v7, v2

    .line 226
    sub-int/2addr v7, v3

    .line 227
    aget-object v3, v2, v7

    .line 228
    .line 229
    aget-object v3, v3, v8

    .line 230
    .line 231
    iget v7, v3, Lm/q;->b:F

    .line 232
    .line 233
    goto :goto_5

    .line 234
    :cond_9
    move v6, v8

    .line 235
    :goto_5
    sub-float/2addr v1, v7

    .line 236
    move v3, v8

    .line 237
    move v10, v3

    .line 238
    :goto_6
    array-length v11, v4

    .line 239
    if-ge v3, v11, :cond_b

    .line 240
    .line 241
    aget-object v11, v2, v6

    .line 242
    .line 243
    aget-object v11, v11, v10

    .line 244
    .line 245
    iget-boolean v12, v11, Lm/q;->r:Z

    .line 246
    .line 247
    if-eqz v12, :cond_a

    .line 248
    .line 249
    iget v12, v11, Lm/q;->a:F

    .line 250
    .line 251
    sub-float v13, v7, v12

    .line 252
    .line 253
    iget v14, v11, Lm/q;->k:F

    .line 254
    .line 255
    mul-float/2addr v13, v14

    .line 256
    iget v15, v11, Lm/q;->e:F

    .line 257
    .line 258
    iget v8, v11, Lm/q;->c:F

    .line 259
    .line 260
    sub-float/2addr v15, v8

    .line 261
    mul-float/2addr v15, v13

    .line 262
    add-float/2addr v15, v8

    .line 263
    iget v8, v11, Lm/q;->n:F

    .line 264
    .line 265
    mul-float/2addr v8, v1

    .line 266
    add-float/2addr v8, v15

    .line 267
    aput v8, v4, v3

    .line 268
    .line 269
    const/4 v8, 0x1

    .line 270
    add-int/lit8 v13, v3, 0x1

    .line 271
    .line 272
    sub-float v8, v7, v12

    .line 273
    .line 274
    mul-float/2addr v8, v14

    .line 275
    iget v12, v11, Lm/q;->f:F

    .line 276
    .line 277
    iget v14, v11, Lm/q;->d:F

    .line 278
    .line 279
    sub-float/2addr v12, v14

    .line 280
    mul-float/2addr v12, v8

    .line 281
    add-float/2addr v12, v14

    .line 282
    iget v8, v11, Lm/q;->o:F

    .line 283
    .line 284
    mul-float/2addr v8, v1

    .line 285
    add-float/2addr v8, v12

    .line 286
    aput v8, v4, v13

    .line 287
    .line 288
    goto :goto_7

    .line 289
    :cond_a
    invoke-virtual {v11, v7}, Lm/q;->c(F)V

    .line 290
    .line 291
    .line 292
    aget-object v8, v2, v6

    .line 293
    .line 294
    aget-object v8, v8, v10

    .line 295
    .line 296
    iget v11, v8, Lm/q;->l:F

    .line 297
    .line 298
    iget v12, v8, Lm/q;->h:F

    .line 299
    .line 300
    mul-float/2addr v11, v12

    .line 301
    iget v12, v8, Lm/q;->n:F

    .line 302
    .line 303
    add-float/2addr v11, v12

    .line 304
    invoke-virtual {v8}, Lm/q;->a()F

    .line 305
    .line 306
    .line 307
    move-result v8

    .line 308
    mul-float/2addr v8, v1

    .line 309
    add-float/2addr v8, v11

    .line 310
    aput v8, v4, v3

    .line 311
    .line 312
    const/4 v8, 0x1

    .line 313
    add-int/lit8 v11, v3, 0x1

    .line 314
    .line 315
    aget-object v8, v2, v6

    .line 316
    .line 317
    aget-object v8, v8, v10

    .line 318
    .line 319
    iget v12, v8, Lm/q;->m:F

    .line 320
    .line 321
    iget v13, v8, Lm/q;->i:F

    .line 322
    .line 323
    mul-float/2addr v12, v13

    .line 324
    iget v13, v8, Lm/q;->o:F

    .line 325
    .line 326
    add-float/2addr v12, v13

    .line 327
    invoke-virtual {v8}, Lm/q;->b()F

    .line 328
    .line 329
    .line 330
    move-result v8

    .line 331
    mul-float/2addr v8, v1

    .line 332
    add-float/2addr v8, v12

    .line 333
    aput v8, v4, v11

    .line 334
    .line 335
    :goto_7
    add-int/lit8 v3, v3, 0x2

    .line 336
    .line 337
    const/4 v8, 0x1

    .line 338
    add-int/2addr v10, v8

    .line 339
    const/4 v8, 0x0

    .line 340
    goto :goto_6

    .line 341
    :cond_b
    :goto_8
    iget-object v1, v0, Lm/t0;->n:[F

    .line 342
    .line 343
    if-eqz v1, :cond_10

    .line 344
    .line 345
    array-length v1, v1

    .line 346
    const/4 v6, 0x0

    .line 347
    :goto_9
    if-ge v6, v1, :cond_e

    .line 348
    .line 349
    iget-object v2, v0, Lm/t0;->j:Lm/o;

    .line 350
    .line 351
    if-eqz v2, :cond_d

    .line 352
    .line 353
    iget-object v3, v0, Lm/t0;->n:[F

    .line 354
    .line 355
    if-eqz v3, :cond_c

    .line 356
    .line 357
    aget v3, v3, v6

    .line 358
    .line 359
    invoke-virtual {v2, v3, v6}, Lm/o;->e(FI)V

    .line 360
    .line 361
    .line 362
    const/4 v2, 0x1

    .line 363
    add-int/2addr v6, v2

    .line 364
    goto :goto_9

    .line 365
    :cond_c
    invoke-static {v5}, LD1/i;->h(Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    const/4 v1, 0x0

    .line 369
    throw v1

    .line 370
    :cond_d
    const/4 v1, 0x0

    .line 371
    invoke-static {v9}, LD1/i;->h(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    throw v1

    .line 375
    :cond_e
    const/4 v1, 0x0

    .line 376
    iget-object v2, v0, Lm/t0;->j:Lm/o;

    .line 377
    .line 378
    if-eqz v2, :cond_f

    .line 379
    .line 380
    return-object v2

    .line 381
    :cond_f
    invoke-static {v9}, LD1/i;->h(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    throw v1

    .line 385
    :cond_10
    const/4 v1, 0x0

    .line 386
    invoke-static {v5}, LD1/i;->h(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    throw v1

    .line 390
    :cond_11
    const/4 v1, 0x0

    .line 391
    invoke-static {v5}, LD1/i;->h(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    throw v1

    .line 395
    :cond_12
    const/4 v1, 0x0

    .line 396
    const-string v2, "arcSpline"

    .line 397
    .line 398
    invoke-static {v2}, LD1/i;->h(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    throw v1

    .line 402
    :cond_13
    invoke-virtual {v0, v5}, Lm/t0;->c(I)I

    .line 403
    .line 404
    .line 405
    move-result v3

    .line 406
    const/4 v4, 0x1

    .line 407
    invoke-virtual {v0, v3, v5, v4}, Lm/t0;->e(IIZ)F

    .line 408
    .line 409
    .line 410
    move-result v5

    .line 411
    iget-object v4, v0, Lm/t0;->d:Lj/q;

    .line 412
    .line 413
    invoke-virtual {v4, v3}, Lj/q;->c(I)I

    .line 414
    .line 415
    .line 416
    move-result v6

    .line 417
    invoke-virtual {v7, v6}, Lj/r;->b(I)Z

    .line 418
    .line 419
    .line 420
    move-result v8

    .line 421
    if-eqz v8, :cond_14

    .line 422
    .line 423
    invoke-virtual {v7, v6}, Lj/r;->e(I)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    check-cast v1, Lm/s0;

    .line 431
    .line 432
    iget-object v1, v1, Lm/s0;->a:Lm/o;

    .line 433
    .line 434
    :cond_14
    const/4 v6, 0x1

    .line 435
    add-int/2addr v3, v6

    .line 436
    invoke-virtual {v4, v3}, Lj/q;->c(I)I

    .line 437
    .line 438
    .line 439
    move-result v3

    .line 440
    invoke-virtual {v7, v3}, Lj/r;->b(I)Z

    .line 441
    .line 442
    .line 443
    move-result v4

    .line 444
    if-eqz v4, :cond_15

    .line 445
    .line 446
    invoke-virtual {v7, v3}, Lj/r;->e(I)Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    move-result-object v2

    .line 450
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    check-cast v2, Lm/s0;

    .line 454
    .line 455
    iget-object v2, v2, Lm/s0;->a:Lm/o;

    .line 456
    .line 457
    :cond_15
    iget-object v3, v0, Lm/t0;->j:Lm/o;

    .line 458
    .line 459
    if-eqz v3, :cond_19

    .line 460
    .line 461
    invoke-virtual {v3}, Lm/o;->b()I

    .line 462
    .line 463
    .line 464
    move-result v3

    .line 465
    const/4 v6, 0x0

    .line 466
    :goto_a
    if-ge v6, v3, :cond_17

    .line 467
    .line 468
    iget-object v4, v0, Lm/t0;->j:Lm/o;

    .line 469
    .line 470
    if-eqz v4, :cond_16

    .line 471
    .line 472
    invoke-virtual {v1, v6}, Lm/o;->a(I)F

    .line 473
    .line 474
    .line 475
    move-result v7

    .line 476
    invoke-virtual {v2, v6}, Lm/o;->a(I)F

    .line 477
    .line 478
    .line 479
    move-result v8

    .line 480
    sget-object v10, Lm/n0;->a:Ly/s;

    .line 481
    .line 482
    const/4 v10, 0x1

    .line 483
    int-to-float v11, v10

    .line 484
    sub-float/2addr v11, v5

    .line 485
    mul-float/2addr v11, v7

    .line 486
    mul-float/2addr v8, v5

    .line 487
    add-float/2addr v8, v11

    .line 488
    invoke-virtual {v4, v8, v6}, Lm/o;->e(FI)V

    .line 489
    .line 490
    .line 491
    add-int/2addr v6, v10

    .line 492
    goto :goto_a

    .line 493
    :cond_16
    invoke-static {v9}, LD1/i;->h(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    const/4 v1, 0x0

    .line 497
    throw v1

    .line 498
    :cond_17
    const/4 v1, 0x0

    .line 499
    iget-object v2, v0, Lm/t0;->j:Lm/o;

    .line 500
    .line 501
    if-eqz v2, :cond_18

    .line 502
    .line 503
    return-object v2

    .line 504
    :cond_18
    invoke-static {v9}, LD1/i;->h(Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    throw v1

    .line 508
    :cond_19
    const/4 v1, 0x0

    .line 509
    invoke-static {v9}, LD1/i;->h(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    throw v1
.end method

.method public final g(Lm/o;Lm/o;Lm/o;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lm/t0;->p:LA/Z;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    iget-object v3, p0, Lm/t0;->j:Lm/o;

    .line 11
    .line 12
    iget-object v4, p0, Lm/t0;->e:Lj/r;

    .line 13
    .line 14
    iget-object v5, p0, Lm/t0;->d:Lj/q;

    .line 15
    .line 16
    if-nez v3, :cond_5

    .line 17
    .line 18
    invoke-virtual {p1}, Lm/o;->c()Lm/o;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iput-object v3, p0, Lm/t0;->j:Lm/o;

    .line 23
    .line 24
    invoke-virtual {p3}, Lm/o;->c()Lm/o;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    iput-object p3, p0, Lm/t0;->k:Lm/o;

    .line 29
    .line 30
    iget p3, v5, Lj/q;->b:I

    .line 31
    .line 32
    new-array v3, p3, [F

    .line 33
    .line 34
    move v6, v1

    .line 35
    :goto_1
    if-ge v6, p3, :cond_1

    .line 36
    .line 37
    invoke-virtual {v5, v6}, Lj/q;->c(I)I

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    int-to-float v7, v7

    .line 42
    const-wide/16 v8, 0x3e8

    .line 43
    .line 44
    long-to-float v8, v8

    .line 45
    div-float/2addr v7, v8

    .line 46
    aput v7, v3, v6

    .line 47
    .line 48
    add-int/lit8 v6, v6, 0x1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    iput-object v3, p0, Lm/t0;->i:[F

    .line 52
    .line 53
    iget p3, v5, Lj/q;->b:I

    .line 54
    .line 55
    new-array v3, p3, [I

    .line 56
    .line 57
    move v6, v1

    .line 58
    :goto_2
    if-ge v6, p3, :cond_4

    .line 59
    .line 60
    invoke-virtual {v5, v6}, Lj/q;->c(I)I

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    invoke-virtual {v4, v7}, Lj/r;->e(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    check-cast v7, Lm/s0;

    .line 69
    .line 70
    if-eqz v7, :cond_2

    .line 71
    .line 72
    iget v7, v7, Lm/s0;->c:I

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_2
    move v7, v1

    .line 76
    :goto_3
    if-nez v7, :cond_3

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_3
    move v0, v2

    .line 80
    :goto_4
    aput v7, v3, v6

    .line 81
    .line 82
    add-int/lit8 v6, v6, 0x1

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_4
    iput-object v3, p0, Lm/t0;->h:[I

    .line 86
    .line 87
    :cond_5
    if-nez v0, :cond_6

    .line 88
    .line 89
    return-void

    .line 90
    :cond_6
    iget-object p3, p0, Lm/t0;->p:LA/Z;

    .line 91
    .line 92
    const/4 v0, 0x0

    .line 93
    if-eqz p3, :cond_9

    .line 94
    .line 95
    iget-object p3, p0, Lm/t0;->l:Lm/o;

    .line 96
    .line 97
    if-eqz p3, :cond_8

    .line 98
    .line 99
    invoke-virtual {p3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result p3

    .line 103
    if-eqz p3, :cond_9

    .line 104
    .line 105
    iget-object p3, p0, Lm/t0;->m:Lm/o;

    .line 106
    .line 107
    if-eqz p3, :cond_7

    .line 108
    .line 109
    invoke-virtual {p3, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p3

    .line 113
    if-nez p3, :cond_11

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_7
    const-string p1, "lastTargetValue"

    .line 117
    .line 118
    invoke-static {p1}, LD1/i;->h(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw v0

    .line 122
    :cond_8
    const-string p1, "lastInitialValue"

    .line 123
    .line 124
    invoke-static {p1}, LD1/i;->h(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw v0

    .line 128
    :cond_9
    :goto_5
    iput-object p1, p0, Lm/t0;->l:Lm/o;

    .line 129
    .line 130
    iput-object p2, p0, Lm/t0;->m:Lm/o;

    .line 131
    .line 132
    invoke-virtual {p1}, Lm/o;->b()I

    .line 133
    .line 134
    .line 135
    move-result p3

    .line 136
    rem-int/lit8 p3, p3, 0x2

    .line 137
    .line 138
    invoke-virtual {p1}, Lm/o;->b()I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    add-int/2addr v2, p3

    .line 143
    new-array p3, v2, [F

    .line 144
    .line 145
    iput-object p3, p0, Lm/t0;->n:[F

    .line 146
    .line 147
    new-array p3, v2, [F

    .line 148
    .line 149
    iput-object p3, p0, Lm/t0;->o:[F

    .line 150
    .line 151
    iget p3, v5, Lj/q;->b:I

    .line 152
    .line 153
    new-array v3, p3, [[F

    .line 154
    .line 155
    move v6, v1

    .line 156
    :goto_6
    if-ge v6, p3, :cond_10

    .line 157
    .line 158
    invoke-virtual {v5, v6}, Lj/q;->c(I)I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    if-nez v7, :cond_c

    .line 163
    .line 164
    invoke-virtual {v4, v7}, Lj/r;->b(I)Z

    .line 165
    .line 166
    .line 167
    move-result v8

    .line 168
    if-nez v8, :cond_a

    .line 169
    .line 170
    new-array v7, v2, [F

    .line 171
    .line 172
    move v8, v1

    .line 173
    :goto_7
    if-ge v8, v2, :cond_f

    .line 174
    .line 175
    invoke-virtual {p1, v8}, Lm/o;->a(I)F

    .line 176
    .line 177
    .line 178
    move-result v9

    .line 179
    aput v9, v7, v8

    .line 180
    .line 181
    add-int/lit8 v8, v8, 0x1

    .line 182
    .line 183
    goto :goto_7

    .line 184
    :cond_a
    new-array v8, v2, [F

    .line 185
    .line 186
    invoke-virtual {v4, v7}, Lj/r;->e(I)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    invoke-static {v7}, LD1/i;->b(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    check-cast v7, Lm/s0;

    .line 194
    .line 195
    move v9, v1

    .line 196
    :goto_8
    if-ge v9, v2, :cond_b

    .line 197
    .line 198
    iget-object v10, v7, Lm/s0;->a:Lm/o;

    .line 199
    .line 200
    invoke-virtual {v10, v9}, Lm/o;->a(I)F

    .line 201
    .line 202
    .line 203
    move-result v10

    .line 204
    aput v10, v8, v9

    .line 205
    .line 206
    add-int/lit8 v9, v9, 0x1

    .line 207
    .line 208
    goto :goto_8

    .line 209
    :cond_b
    move-object v7, v8

    .line 210
    goto :goto_c

    .line 211
    :cond_c
    iget v8, p0, Lm/t0;->f:I

    .line 212
    .line 213
    if-ne v7, v8, :cond_e

    .line 214
    .line 215
    invoke-virtual {v4, v7}, Lj/r;->b(I)Z

    .line 216
    .line 217
    .line 218
    move-result v8

    .line 219
    if-nez v8, :cond_d

    .line 220
    .line 221
    new-array v7, v2, [F

    .line 222
    .line 223
    move v8, v1

    .line 224
    :goto_9
    if-ge v8, v2, :cond_f

    .line 225
    .line 226
    invoke-virtual {p2, v8}, Lm/o;->a(I)F

    .line 227
    .line 228
    .line 229
    move-result v9

    .line 230
    aput v9, v7, v8

    .line 231
    .line 232
    add-int/lit8 v8, v8, 0x1

    .line 233
    .line 234
    goto :goto_9

    .line 235
    :cond_d
    new-array v8, v2, [F

    .line 236
    .line 237
    invoke-virtual {v4, v7}, Lj/r;->e(I)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v7

    .line 241
    invoke-static {v7}, LD1/i;->b(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    check-cast v7, Lm/s0;

    .line 245
    .line 246
    move v9, v1

    .line 247
    :goto_a
    if-ge v9, v2, :cond_b

    .line 248
    .line 249
    iget-object v10, v7, Lm/s0;->a:Lm/o;

    .line 250
    .line 251
    invoke-virtual {v10, v9}, Lm/o;->a(I)F

    .line 252
    .line 253
    .line 254
    move-result v10

    .line 255
    aput v10, v8, v9

    .line 256
    .line 257
    add-int/lit8 v9, v9, 0x1

    .line 258
    .line 259
    goto :goto_a

    .line 260
    :cond_e
    new-array v8, v2, [F

    .line 261
    .line 262
    invoke-virtual {v4, v7}, Lj/r;->e(I)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v7

    .line 266
    invoke-static {v7}, LD1/i;->b(Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    check-cast v7, Lm/s0;

    .line 270
    .line 271
    move v9, v1

    .line 272
    :goto_b
    if-ge v9, v2, :cond_b

    .line 273
    .line 274
    iget-object v10, v7, Lm/s0;->a:Lm/o;

    .line 275
    .line 276
    invoke-virtual {v10, v9}, Lm/o;->a(I)F

    .line 277
    .line 278
    .line 279
    move-result v10

    .line 280
    aput v10, v8, v9

    .line 281
    .line 282
    add-int/lit8 v9, v9, 0x1

    .line 283
    .line 284
    goto :goto_b

    .line 285
    :cond_f
    :goto_c
    aput-object v7, v3, v6

    .line 286
    .line 287
    add-int/lit8 v6, v6, 0x1

    .line 288
    .line 289
    goto/16 :goto_6

    .line 290
    .line 291
    :cond_10
    new-instance p1, LA/Z;

    .line 292
    .line 293
    iget-object p2, p0, Lm/t0;->h:[I

    .line 294
    .line 295
    if-eqz p2, :cond_13

    .line 296
    .line 297
    iget-object p3, p0, Lm/t0;->i:[F

    .line 298
    .line 299
    if-eqz p3, :cond_12

    .line 300
    .line 301
    invoke-direct {p1, p2, p3, v3}, LA/Z;-><init>([I[F[[F)V

    .line 302
    .line 303
    .line 304
    iput-object p1, p0, Lm/t0;->p:LA/Z;

    .line 305
    .line 306
    :cond_11
    return-void

    .line 307
    :cond_12
    const-string p1, "times"

    .line 308
    .line 309
    invoke-static {p1}, LD1/i;->h(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    throw v0

    .line 313
    :cond_13
    const-string p1, "modes"

    .line 314
    .line 315
    invoke-static {p1}, LD1/i;->h(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    throw v0
.end method

.method public final j()I
    .locals 1

    .line 1
    iget v0, p0, Lm/t0;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public final l()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
