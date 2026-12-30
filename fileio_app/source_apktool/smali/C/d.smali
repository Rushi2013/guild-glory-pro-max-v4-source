.class public final LC/d;
.super LC/y;
.source "SourceFile"


# instance fields
.field public final A:Lj/z;


# direct methods
.method public constructor <init>(Lq/i;ZFLA/Z;LD/J;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LC/y;-><init>(Lq/i;ZFLA/Z;LD/J;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lj/z;

    .line 5
    .line 6
    invoke-direct {p1}, Lj/z;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LC/d;->A:Lj/z;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final p0()V
    .locals 1

    .line 1
    iget-object v0, p0, LC/d;->A:Lj/z;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj/z;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final w0(Lq/k;JF)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LC/d;->A:Lj/z;

    .line 6
    .line 7
    iget-object v3, v2, Lj/z;->b:[Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, v2, Lj/z;->c:[Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v5, v2, Lj/z;->a:[J

    .line 12
    .line 13
    array-length v6, v5

    .line 14
    add-int/lit8 v6, v6, -0x2

    .line 15
    .line 16
    if-ltz v6, :cond_6

    .line 17
    .line 18
    const/4 v8, 0x0

    .line 19
    :goto_0
    aget-wide v9, v5, v8

    .line 20
    .line 21
    not-long v11, v9

    .line 22
    const/4 v13, 0x7

    .line 23
    shl-long/2addr v11, v13

    .line 24
    and-long/2addr v11, v9

    .line 25
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    and-long/2addr v11, v13

    .line 31
    cmp-long v11, v11, v13

    .line 32
    .line 33
    if-eqz v11, :cond_5

    .line 34
    .line 35
    sub-int v11, v8, v6

    .line 36
    .line 37
    not-int v11, v11

    .line 38
    ushr-int/lit8 v11, v11, 0x1f

    .line 39
    .line 40
    const/16 v12, 0x8

    .line 41
    .line 42
    rsub-int/lit8 v11, v11, 0x8

    .line 43
    .line 44
    const/4 v13, 0x0

    .line 45
    :goto_1
    if-ge v13, v11, :cond_4

    .line 46
    .line 47
    const-wide/16 v14, 0xff

    .line 48
    .line 49
    and-long/2addr v14, v9

    .line 50
    const-wide/16 v16, 0x80

    .line 51
    .line 52
    cmp-long v14, v14, v16

    .line 53
    .line 54
    if-gez v14, :cond_3

    .line 55
    .line 56
    shl-int/lit8 v14, v8, 0x3

    .line 57
    .line 58
    add-int/2addr v14, v13

    .line 59
    aget-object v15, v3, v14

    .line 60
    .line 61
    aget-object v14, v4, v14

    .line 62
    .line 63
    check-cast v14, LC/p;

    .line 64
    .line 65
    check-cast v15, Lq/k;

    .line 66
    .line 67
    sget-object v15, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 68
    .line 69
    iget-object v7, v14, LC/p;->k:LG/j0;

    .line 70
    .line 71
    invoke-virtual {v7, v15}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    sget-object v7, Lr1/m;->a:Lr1/m;

    .line 75
    .line 76
    :goto_2
    iget-object v15, v14, LC/p;->i:LM1/k;

    .line 77
    .line 78
    invoke-virtual {v15}, LM1/d0;->Q()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v12

    .line 82
    invoke-virtual {v15, v12, v7}, LM1/d0;->d0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v12

    .line 86
    sget-object v15, LM1/x;->d:LR1/u;

    .line 87
    .line 88
    if-ne v12, v15, :cond_0

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_0
    sget-object v15, LM1/x;->e:LR1/u;

    .line 92
    .line 93
    if-ne v12, v15, :cond_1

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_1
    sget-object v15, LM1/x;->f:LR1/u;

    .line 97
    .line 98
    if-eq v12, v15, :cond_2

    .line 99
    .line 100
    :goto_3
    const/16 v7, 0x8

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_2
    const/16 v12, 0x8

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_3
    move v7, v12

    .line 107
    :goto_4
    shr-long/2addr v9, v7

    .line 108
    add-int/lit8 v13, v13, 0x1

    .line 109
    .line 110
    move v12, v7

    .line 111
    goto :goto_1

    .line 112
    :cond_4
    move v7, v12

    .line 113
    if-ne v11, v7, :cond_6

    .line 114
    .line 115
    :cond_5
    if-eq v8, v6, :cond_6

    .line 116
    .line 117
    add-int/lit8 v8, v8, 0x1

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_6
    const/4 v3, 0x0

    .line 121
    iget-boolean v4, v0, LC/y;->r:Z

    .line 122
    .line 123
    if-eqz v4, :cond_7

    .line 124
    .line 125
    iget-wide v5, v1, Lq/k;->a:J

    .line 126
    .line 127
    new-instance v7, LY/c;

    .line 128
    .line 129
    invoke-direct {v7, v5, v6}, LY/c;-><init>(J)V

    .line 130
    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_7
    move-object v7, v3

    .line 134
    :goto_5
    new-instance v5, LC/p;

    .line 135
    .line 136
    move/from16 v6, p4

    .line 137
    .line 138
    invoke-direct {v5, v7, v6, v4}, LC/p;-><init>(LY/c;FZ)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2, v1, v5}, Lj/z;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual/range {p0 .. p0}, LS/p;->k0()LM1/w;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    new-instance v4, LC/c;

    .line 149
    .line 150
    invoke-direct {v4, v5, v0, v1, v3}, LC/c;-><init>(LC/p;LC/d;Lq/k;Lv1/d;)V

    .line 151
    .line 152
    .line 153
    const/4 v1, 0x3

    .line 154
    const/4 v5, 0x0

    .line 155
    invoke-static {v2, v3, v5, v4, v1}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 156
    .line 157
    .line 158
    invoke-static/range {p0 .. p0}, Lq0/f;->m(Lq0/o;)V

    .line 159
    .line 160
    .line 161
    return-void
.end method

.method public final x0(Lq0/F;)V
    .locals 35

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, LC/y;->u:LD/J;

    .line 4
    .line 5
    invoke-virtual {v2}, LD/J;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    check-cast v2, LC/h;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    iget v2, v2, LC/h;->d:F

    .line 13
    .line 14
    cmpg-float v3, v2, v3

    .line 15
    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    goto/16 :goto_7

    .line 19
    .line 20
    :cond_0
    iget-object v3, v1, LC/d;->A:Lj/z;

    .line 21
    .line 22
    iget-object v4, v3, Lj/z;->b:[Ljava/lang/Object;

    .line 23
    .line 24
    iget-object v5, v3, Lj/z;->c:[Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v3, v3, Lj/z;->a:[J

    .line 27
    .line 28
    array-length v6, v3

    .line 29
    add-int/lit8 v6, v6, -0x2

    .line 30
    .line 31
    if-ltz v6, :cond_9

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    :goto_0
    aget-wide v9, v3, v8

    .line 35
    .line 36
    not-long v11, v9

    .line 37
    const/4 v13, 0x7

    .line 38
    shl-long/2addr v11, v13

    .line 39
    and-long/2addr v11, v9

    .line 40
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    and-long/2addr v11, v13

    .line 46
    cmp-long v11, v11, v13

    .line 47
    .line 48
    if-eqz v11, :cond_8

    .line 49
    .line 50
    sub-int v11, v8, v6

    .line 51
    .line 52
    not-int v11, v11

    .line 53
    ushr-int/lit8 v11, v11, 0x1f

    .line 54
    .line 55
    const/16 v12, 0x8

    .line 56
    .line 57
    rsub-int/lit8 v11, v11, 0x8

    .line 58
    .line 59
    const/4 v13, 0x0

    .line 60
    :goto_1
    if-ge v13, v11, :cond_7

    .line 61
    .line 62
    const-wide/16 v14, 0xff

    .line 63
    .line 64
    and-long/2addr v14, v9

    .line 65
    const-wide/16 v16, 0x80

    .line 66
    .line 67
    cmp-long v14, v14, v16

    .line 68
    .line 69
    if-gez v14, :cond_6

    .line 70
    .line 71
    shl-int/lit8 v14, v8, 0x3

    .line 72
    .line 73
    add-int/2addr v14, v13

    .line 74
    aget-object v15, v4, v14

    .line 75
    .line 76
    aget-object v14, v5, v14

    .line 77
    .line 78
    check-cast v14, LC/p;

    .line 79
    .line 80
    check-cast v15, Lq/k;

    .line 81
    .line 82
    iget-object v15, v1, LC/y;->t:LA/Z;

    .line 83
    .line 84
    move/from16 v17, v8

    .line 85
    .line 86
    invoke-virtual {v15}, LA/Z;->u()J

    .line 87
    .line 88
    .line 89
    move-result-wide v7

    .line 90
    invoke-static {v2, v7, v8}, LZ/t;->b(FJ)J

    .line 91
    .line 92
    .line 93
    move-result-wide v7

    .line 94
    iget-object v15, v14, LC/p;->d:Ljava/lang/Float;

    .line 95
    .line 96
    move-object/from16 v12, p1

    .line 97
    .line 98
    iget-object v0, v12, Lq0/F;->d:Lb0/b;

    .line 99
    .line 100
    if-nez v15, :cond_1

    .line 101
    .line 102
    invoke-interface {v0}, Lb0/d;->g()J

    .line 103
    .line 104
    .line 105
    move-result-wide v18

    .line 106
    sget v15, LC/q;->a:F

    .line 107
    .line 108
    invoke-static/range {v18 .. v19}, LY/i;->d(J)F

    .line 109
    .line 110
    .line 111
    move-result v15

    .line 112
    invoke-static/range {v18 .. v19}, LY/i;->b(J)F

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    invoke-static {v15, v1}, Ljava/lang/Math;->max(FF)F

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    const v15, 0x3e99999a    # 0.3f

    .line 121
    .line 122
    .line 123
    mul-float/2addr v1, v15

    .line 124
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    iput-object v1, v14, LC/p;->d:Ljava/lang/Float;

    .line 129
    .line 130
    :cond_1
    iget-object v1, v14, LC/p;->a:LY/c;

    .line 131
    .line 132
    move v15, v2

    .line 133
    if-nez v1, :cond_2

    .line 134
    .line 135
    invoke-interface {v0}, Lb0/d;->v()J

    .line 136
    .line 137
    .line 138
    move-result-wide v1

    .line 139
    move-object/from16 v25, v3

    .line 140
    .line 141
    new-instance v3, LY/c;

    .line 142
    .line 143
    invoke-direct {v3, v1, v2}, LY/c;-><init>(J)V

    .line 144
    .line 145
    .line 146
    iput-object v3, v14, LC/p;->a:LY/c;

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_2
    move-object/from16 v25, v3

    .line 150
    .line 151
    :goto_2
    iget-object v1, v14, LC/p;->e:LY/c;

    .line 152
    .line 153
    if-nez v1, :cond_3

    .line 154
    .line 155
    invoke-interface {v0}, Lb0/d;->g()J

    .line 156
    .line 157
    .line 158
    move-result-wide v1

    .line 159
    invoke-static {v1, v2}, LY/i;->d(J)F

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    const/high16 v2, 0x40000000    # 2.0f

    .line 164
    .line 165
    div-float/2addr v1, v2

    .line 166
    invoke-interface {v0}, Lb0/d;->g()J

    .line 167
    .line 168
    .line 169
    move-result-wide v18

    .line 170
    invoke-static/range {v18 .. v19}, LY/i;->b(J)F

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    div-float/2addr v3, v2

    .line 175
    invoke-static {v1, v3}, LY/d;->z(FF)J

    .line 176
    .line 177
    .line 178
    move-result-wide v1

    .line 179
    new-instance v3, LY/c;

    .line 180
    .line 181
    invoke-direct {v3, v1, v2}, LY/c;-><init>(J)V

    .line 182
    .line 183
    .line 184
    iput-object v3, v14, LC/p;->e:LY/c;

    .line 185
    .line 186
    :cond_3
    iget-object v1, v14, LC/p;->k:LG/j0;

    .line 187
    .line 188
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    check-cast v1, Ljava/lang/Boolean;

    .line 193
    .line 194
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    if-eqz v1, :cond_4

    .line 199
    .line 200
    iget-object v1, v14, LC/p;->j:LG/j0;

    .line 201
    .line 202
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    check-cast v1, Ljava/lang/Boolean;

    .line 207
    .line 208
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-nez v1, :cond_4

    .line 213
    .line 214
    const/high16 v1, 0x3f800000    # 1.0f

    .line 215
    .line 216
    goto :goto_3

    .line 217
    :cond_4
    iget-object v1, v14, LC/p;->f:Lm/d;

    .line 218
    .line 219
    invoke-virtual {v1}, Lm/d;->d()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    check-cast v1, Ljava/lang/Number;

    .line 224
    .line 225
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    :goto_3
    iget-object v2, v14, LC/p;->d:Ljava/lang/Float;

    .line 230
    .line 231
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 235
    .line 236
    .line 237
    move-result v2

    .line 238
    iget-object v3, v14, LC/p;->g:Lm/d;

    .line 239
    .line 240
    invoke-virtual {v3}, Lm/d;->d()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    check-cast v3, Ljava/lang/Number;

    .line 245
    .line 246
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    move-object/from16 v26, v4

    .line 251
    .line 252
    move-object/from16 v27, v5

    .line 253
    .line 254
    const/4 v4, 0x1

    .line 255
    int-to-float v5, v4

    .line 256
    sub-float v4, v5, v3

    .line 257
    .line 258
    mul-float/2addr v4, v2

    .line 259
    iget v2, v14, LC/p;->b:F

    .line 260
    .line 261
    mul-float/2addr v3, v2

    .line 262
    add-float v21, v3, v4

    .line 263
    .line 264
    iget-object v2, v14, LC/p;->a:LY/c;

    .line 265
    .line 266
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    iget-wide v2, v2, LY/c;->a:J

    .line 270
    .line 271
    invoke-static {v2, v3}, LY/c;->d(J)F

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    iget-object v3, v14, LC/p;->e:LY/c;

    .line 276
    .line 277
    invoke-static {v3}, LD1/i;->b(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    iget-wide v3, v3, LY/c;->a:J

    .line 281
    .line 282
    invoke-static {v3, v4}, LY/c;->d(J)F

    .line 283
    .line 284
    .line 285
    move-result v3

    .line 286
    iget-object v4, v14, LC/p;->h:Lm/d;

    .line 287
    .line 288
    invoke-virtual {v4}, Lm/d;->d()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v18

    .line 292
    check-cast v18, Ljava/lang/Number;

    .line 293
    .line 294
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Number;->floatValue()F

    .line 295
    .line 296
    .line 297
    move-result v18

    .line 298
    sub-float v19, v5, v18

    .line 299
    .line 300
    mul-float v19, v19, v2

    .line 301
    .line 302
    mul-float v18, v18, v3

    .line 303
    .line 304
    add-float v2, v18, v19

    .line 305
    .line 306
    iget-object v3, v14, LC/p;->a:LY/c;

    .line 307
    .line 308
    invoke-static {v3}, LD1/i;->b(Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    move/from16 v28, v11

    .line 312
    .line 313
    iget-wide v11, v3, LY/c;->a:J

    .line 314
    .line 315
    invoke-static {v11, v12}, LY/c;->e(J)F

    .line 316
    .line 317
    .line 318
    move-result v3

    .line 319
    iget-object v11, v14, LC/p;->e:LY/c;

    .line 320
    .line 321
    invoke-static {v11}, LD1/i;->b(Ljava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    iget-wide v11, v11, LY/c;->a:J

    .line 325
    .line 326
    invoke-static {v11, v12}, LY/c;->e(J)F

    .line 327
    .line 328
    .line 329
    move-result v11

    .line 330
    invoke-virtual {v4}, Lm/d;->d()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v4

    .line 334
    check-cast v4, Ljava/lang/Number;

    .line 335
    .line 336
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 337
    .line 338
    .line 339
    move-result v4

    .line 340
    sub-float/2addr v5, v4

    .line 341
    mul-float/2addr v5, v3

    .line 342
    mul-float/2addr v4, v11

    .line 343
    add-float/2addr v4, v5

    .line 344
    invoke-static {v2, v4}, LY/d;->z(FF)J

    .line 345
    .line 346
    .line 347
    move-result-wide v22

    .line 348
    invoke-static {v7, v8}, LZ/t;->d(J)F

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    mul-float/2addr v2, v1

    .line 353
    invoke-static {v2, v7, v8}, LZ/t;->b(FJ)J

    .line 354
    .line 355
    .line 356
    move-result-wide v19

    .line 357
    iget-boolean v1, v14, LC/p;->c:Z

    .line 358
    .line 359
    if-eqz v1, :cond_5

    .line 360
    .line 361
    invoke-interface {v0}, Lb0/d;->g()J

    .line 362
    .line 363
    .line 364
    move-result-wide v1

    .line 365
    invoke-static {v1, v2}, LY/i;->d(J)F

    .line 366
    .line 367
    .line 368
    move-result v32

    .line 369
    invoke-interface {v0}, Lb0/d;->g()J

    .line 370
    .line 371
    .line 372
    move-result-wide v1

    .line 373
    invoke-static {v1, v2}, LY/i;->b(J)F

    .line 374
    .line 375
    .line 376
    move-result v33

    .line 377
    iget-object v1, v0, Lb0/b;->e:LF0/n;

    .line 378
    .line 379
    invoke-virtual {v1}, LF0/n;->p()J

    .line 380
    .line 381
    .line 382
    move-result-wide v2

    .line 383
    invoke-virtual {v1}, LF0/n;->h()LZ/p;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    invoke-interface {v0}, LZ/p;->h()V

    .line 388
    .line 389
    .line 390
    :try_start_0
    iget-object v0, v1, LF0/n;->b:Ljava/lang/Object;

    .line 391
    .line 392
    check-cast v0, LA/Z;

    .line 393
    .line 394
    iget-object v0, v0, LA/Z;->e:Ljava/lang/Object;

    .line 395
    .line 396
    check-cast v0, LF0/n;

    .line 397
    .line 398
    invoke-virtual {v0}, LF0/n;->h()LZ/p;

    .line 399
    .line 400
    .line 401
    move-result-object v29

    .line 402
    const/16 v31, 0x0

    .line 403
    .line 404
    const/16 v34, 0x1

    .line 405
    .line 406
    const/16 v30, 0x0

    .line 407
    .line 408
    invoke-interface/range {v29 .. v34}, LZ/p;->p(FFFFI)V

    .line 409
    .line 410
    .line 411
    const/16 v24, 0x78

    .line 412
    .line 413
    move-object/from16 v18, p1

    .line 414
    .line 415
    invoke-static/range {v18 .. v24}, Lb0/d;->Y(Lb0/d;JFJI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 416
    .line 417
    .line 418
    invoke-virtual {v1}, LF0/n;->h()LZ/p;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    invoke-interface {v0}, LZ/p;->b()V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v1, v2, v3}, LF0/n;->A(J)V

    .line 426
    .line 427
    .line 428
    goto :goto_4

    .line 429
    :catchall_0
    move-exception v0

    .line 430
    invoke-virtual {v1}, LF0/n;->h()LZ/p;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    invoke-interface {v4}, LZ/p;->b()V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v1, v2, v3}, LF0/n;->A(J)V

    .line 438
    .line 439
    .line 440
    throw v0

    .line 441
    :cond_5
    const/16 v24, 0x78

    .line 442
    .line 443
    move-object/from16 v18, p1

    .line 444
    .line 445
    invoke-static/range {v18 .. v24}, Lb0/d;->Y(Lb0/d;JFJI)V

    .line 446
    .line 447
    .line 448
    :goto_4
    const/16 v0, 0x8

    .line 449
    .line 450
    goto :goto_5

    .line 451
    :cond_6
    move v15, v2

    .line 452
    move-object/from16 v25, v3

    .line 453
    .line 454
    move-object/from16 v26, v4

    .line 455
    .line 456
    move-object/from16 v27, v5

    .line 457
    .line 458
    move/from16 v17, v8

    .line 459
    .line 460
    move/from16 v28, v11

    .line 461
    .line 462
    move v0, v12

    .line 463
    :goto_5
    shr-long/2addr v9, v0

    .line 464
    const/4 v1, 0x1

    .line 465
    add-int/2addr v13, v1

    .line 466
    move-object/from16 v1, p0

    .line 467
    .line 468
    move v12, v0

    .line 469
    move v2, v15

    .line 470
    move/from16 v8, v17

    .line 471
    .line 472
    move-object/from16 v3, v25

    .line 473
    .line 474
    move-object/from16 v4, v26

    .line 475
    .line 476
    move-object/from16 v5, v27

    .line 477
    .line 478
    move/from16 v11, v28

    .line 479
    .line 480
    goto/16 :goto_1

    .line 481
    .line 482
    :cond_7
    move v15, v2

    .line 483
    move-object/from16 v25, v3

    .line 484
    .line 485
    move-object/from16 v26, v4

    .line 486
    .line 487
    move-object/from16 v27, v5

    .line 488
    .line 489
    move/from16 v17, v8

    .line 490
    .line 491
    move v0, v12

    .line 492
    const/4 v1, 0x1

    .line 493
    move v12, v11

    .line 494
    if-ne v12, v0, :cond_9

    .line 495
    .line 496
    move/from16 v7, v17

    .line 497
    .line 498
    goto :goto_6

    .line 499
    :cond_8
    move v15, v2

    .line 500
    move-object/from16 v25, v3

    .line 501
    .line 502
    move-object/from16 v26, v4

    .line 503
    .line 504
    move-object/from16 v27, v5

    .line 505
    .line 506
    const/4 v1, 0x1

    .line 507
    move v7, v8

    .line 508
    :goto_6
    if-eq v7, v6, :cond_9

    .line 509
    .line 510
    add-int/lit8 v8, v7, 0x1

    .line 511
    .line 512
    move-object/from16 v1, p0

    .line 513
    .line 514
    move v2, v15

    .line 515
    move-object/from16 v3, v25

    .line 516
    .line 517
    move-object/from16 v4, v26

    .line 518
    .line 519
    move-object/from16 v5, v27

    .line 520
    .line 521
    goto/16 :goto_0

    .line 522
    .line 523
    :cond_9
    :goto_7
    return-void
.end method

.method public final z0(Lq/k;)V
    .locals 3

    .line 1
    iget-object v0, p0, LC/d;->A:Lj/z;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LC/p;

    .line 8
    .line 9
    if-eqz p1, :cond_3

    .line 10
    .line 11
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v1, p1, LC/p;->k:LG/j0;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 19
    .line 20
    :cond_0
    iget-object v1, p1, LC/p;->i:LM1/k;

    .line 21
    .line 22
    invoke-virtual {v1}, LM1/d0;->Q()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2, v0}, LM1/d0;->d0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, LM1/x;->d:LR1/u;

    .line 31
    .line 32
    if-ne v1, v2, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    sget-object v2, LM1/x;->e:LR1/u;

    .line 36
    .line 37
    if-ne v1, v2, :cond_2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    sget-object v2, LM1/x;->f:LR1/u;

    .line 41
    .line 42
    if-eq v1, v2, :cond_0

    .line 43
    .line 44
    :cond_3
    :goto_0
    return-void
.end method
