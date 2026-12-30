.class public final Landroidx/compose/foundation/lazy/layout/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lj/z;

.field public b:Lt/t;

.field public final c:Lj/C;

.field public final d:Ljava/util/ArrayList;

.field public final e:Ljava/util/ArrayList;

.field public final f:Ljava/util/ArrayList;

.field public final g:Ljava/util/ArrayList;

.field public final h:Ljava/util/ArrayList;

.field public final i:LS/q;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lj/F;->a:[J

    .line 5
    .line 6
    new-instance v0, Lj/z;

    .line 7
    .line 8
    invoke-direct {v0}, Lj/z;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/a;->a:Lj/z;

    .line 12
    .line 13
    sget v0, Lj/G;->a:I

    .line 14
    .line 15
    new-instance v0, Lj/C;

    .line 16
    .line 17
    invoke-direct {v0}, Lj/C;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/a;->c:Lj/C;

    .line 21
    .line 22
    new-instance v0, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/a;->d:Ljava/util/ArrayList;

    .line 28
    .line 29
    new-instance v0, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/a;->e:Ljava/util/ArrayList;

    .line 35
    .line 36
    new-instance v0, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/a;->f:Ljava/util/ArrayList;

    .line 42
    .line 43
    new-instance v0, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/a;->g:Ljava/util/ArrayList;

    .line 49
    .line 50
    new-instance v0, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/a;->h:Ljava/util/ArrayList;

    .line 56
    .line 57
    new-instance v0, Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;

    .line 58
    .line 59
    invoke-direct {v0, p0}, Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;-><init>(Landroidx/compose/foundation/lazy/layout/a;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/a;->i:LS/q;

    .line 63
    .line 64
    return-void
.end method

.method public static e([ILs/m;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    aget v1, p0, v0

    .line 6
    .line 7
    iget p1, p1, Ls/m;->m:I

    .line 8
    .line 9
    add-int/2addr v1, p1

    .line 10
    aput v1, p0, v0

    .line 11
    .line 12
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/a;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-gtz v1, :cond_0

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    return-wide v0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, LA/m;->m(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    throw v0
.end method

.method public final b(IILjava/util/ArrayList;LA/l;Ls/j;ZZII)V
    .locals 29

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
    iget-object v5, v0, Landroidx/compose/foundation/lazy/layout/a;->b:Lt/t;

    .line 12
    .line 13
    iput-object v4, v0, Landroidx/compose/foundation/lazy/layout/a;->b:Lt/t;

    .line 14
    .line 15
    invoke-virtual/range {p3 .. p3}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    const/4 v8, 0x0

    .line 20
    :goto_0
    if-ge v8, v6, :cond_1

    .line 21
    .line 22
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v9

    .line 26
    check-cast v9, Ls/m;

    .line 27
    .line 28
    iget-object v10, v9, Ls/m;->b:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v10

    .line 34
    const/4 v11, 0x0

    .line 35
    :goto_1
    if-ge v11, v10, :cond_0

    .line 36
    .line 37
    iget-object v12, v9, Ls/m;->b:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {v12, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v12

    .line 43
    check-cast v12, Lo0/M;

    .line 44
    .line 45
    invoke-virtual {v12}, Lo0/M;->t()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    add-int/lit8 v11, v11, 0x1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    add-int/lit8 v8, v8, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    iget-object v6, v0, Landroidx/compose/foundation/lazy/layout/a;->a:Lj/z;

    .line 55
    .line 56
    iget v8, v6, Lj/z;->e:I

    .line 57
    .line 58
    if-nez v8, :cond_2

    .line 59
    .line 60
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/foundation/lazy/layout/a;->c()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    invoke-static/range {p3 .. p3}, Ls1/l;->Q(Ljava/util/List;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    check-cast v8, Ls/m;

    .line 69
    .line 70
    if-nez p6, :cond_4

    .line 71
    .line 72
    if-nez p7, :cond_3

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    const/4 v9, 0x0

    .line 76
    goto :goto_3

    .line 77
    :cond_4
    :goto_2
    const/4 v9, 0x1

    .line 78
    :goto_3
    iget-object v10, v6, Lj/z;->b:[Ljava/lang/Object;

    .line 79
    .line 80
    iget-object v11, v6, Lj/z;->a:[J

    .line 81
    .line 82
    array-length v12, v11

    .line 83
    add-int/lit8 v12, v12, -0x2

    .line 84
    .line 85
    const-wide/16 v15, 0xff

    .line 86
    .line 87
    const/16 v17, 0x7

    .line 88
    .line 89
    iget-object v8, v0, Landroidx/compose/foundation/lazy/layout/a;->c:Lj/C;

    .line 90
    .line 91
    const-wide v18, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    move-object v14, v8

    .line 97
    if-ltz v12, :cond_8

    .line 98
    .line 99
    const/4 v13, 0x0

    .line 100
    :goto_4
    aget-wide v7, v11, v13

    .line 101
    .line 102
    not-long v1, v7

    .line 103
    shl-long v1, v1, v17

    .line 104
    .line 105
    and-long/2addr v1, v7

    .line 106
    and-long v1, v1, v18

    .line 107
    .line 108
    cmp-long v1, v1, v18

    .line 109
    .line 110
    if-eqz v1, :cond_7

    .line 111
    .line 112
    sub-int v1, v13, v12

    .line 113
    .line 114
    not-int v1, v1

    .line 115
    ushr-int/lit8 v1, v1, 0x1f

    .line 116
    .line 117
    const/16 v2, 0x8

    .line 118
    .line 119
    rsub-int/lit8 v1, v1, 0x8

    .line 120
    .line 121
    const/4 v2, 0x0

    .line 122
    :goto_5
    if-ge v2, v1, :cond_6

    .line 123
    .line 124
    and-long v22, v7, v15

    .line 125
    .line 126
    const-wide/16 v20, 0x80

    .line 127
    .line 128
    cmp-long v22, v22, v20

    .line 129
    .line 130
    if-gez v22, :cond_5

    .line 131
    .line 132
    shl-int/lit8 v22, v13, 0x3

    .line 133
    .line 134
    add-int v22, v22, v2

    .line 135
    .line 136
    aget-object v15, v10, v22

    .line 137
    .line 138
    invoke-virtual {v14, v15}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    :cond_5
    const/16 v15, 0x8

    .line 142
    .line 143
    shr-long/2addr v7, v15

    .line 144
    add-int/lit8 v2, v2, 0x1

    .line 145
    .line 146
    const-wide/16 v15, 0xff

    .line 147
    .line 148
    goto :goto_5

    .line 149
    :cond_6
    const/16 v15, 0x8

    .line 150
    .line 151
    if-ne v1, v15, :cond_8

    .line 152
    .line 153
    :cond_7
    if-eq v13, v12, :cond_8

    .line 154
    .line 155
    add-int/lit8 v13, v13, 0x1

    .line 156
    .line 157
    move/from16 v1, p1

    .line 158
    .line 159
    move/from16 v2, p2

    .line 160
    .line 161
    const-wide/16 v15, 0xff

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_8
    invoke-virtual/range {p3 .. p3}, Ljava/util/ArrayList;->size()I

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    const/4 v2, 0x0

    .line 169
    :goto_6
    if-ge v2, v1, :cond_a

    .line 170
    .line 171
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    check-cast v7, Ls/m;

    .line 176
    .line 177
    iget-object v8, v7, Ls/m;->h:Ljava/lang/Object;

    .line 178
    .line 179
    invoke-virtual {v14, v8}, Lj/C;->j(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    iget-object v8, v7, Ls/m;->b:Ljava/util/List;

    .line 183
    .line 184
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 185
    .line 186
    .line 187
    move-result v8

    .line 188
    const/4 v10, 0x0

    .line 189
    :goto_7
    if-ge v10, v8, :cond_9

    .line 190
    .line 191
    iget-object v11, v7, Ls/m;->b:Ljava/util/List;

    .line 192
    .line 193
    invoke-interface {v11, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v11

    .line 197
    check-cast v11, Lo0/M;

    .line 198
    .line 199
    invoke-virtual {v11}, Lo0/M;->t()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    add-int/lit8 v10, v10, 0x1

    .line 203
    .line 204
    goto :goto_7

    .line 205
    :cond_9
    iget-object v7, v7, Ls/m;->h:Ljava/lang/Object;

    .line 206
    .line 207
    iget-object v8, v0, Landroidx/compose/foundation/lazy/layout/a;->a:Lj/z;

    .line 208
    .line 209
    invoke-virtual {v8, v7}, Lj/z;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    check-cast v7, Lt/n;

    .line 214
    .line 215
    add-int/lit8 v2, v2, 0x1

    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_a
    const/4 v2, 0x0

    .line 219
    filled-new-array {v2}, [I

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    iget-object v2, v0, Landroidx/compose/foundation/lazy/layout/a;->e:Ljava/util/ArrayList;

    .line 224
    .line 225
    iget-object v7, v0, Landroidx/compose/foundation/lazy/layout/a;->d:Ljava/util/ArrayList;

    .line 226
    .line 227
    const/4 v8, 0x0

    .line 228
    if-eqz v9, :cond_10

    .line 229
    .line 230
    if-eqz v5, :cond_10

    .line 231
    .line 232
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 233
    .line 234
    .line 235
    move-result v10

    .line 236
    if-nez v10, :cond_d

    .line 237
    .line 238
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 239
    .line 240
    .line 241
    move-result v10

    .line 242
    const/4 v11, 0x1

    .line 243
    if-le v10, v11, :cond_b

    .line 244
    .line 245
    new-instance v10, Lt/o;

    .line 246
    .line 247
    const/4 v12, 0x1

    .line 248
    invoke-direct {v10, v5, v12}, Lt/o;-><init>(Lt/t;I)V

    .line 249
    .line 250
    .line 251
    invoke-static {v7, v10}, Ls1/q;->L(Ljava/util/List;Ljava/util/Comparator;)V

    .line 252
    .line 253
    .line 254
    :cond_b
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 255
    .line 256
    .line 257
    move-result v10

    .line 258
    if-gtz v10, :cond_c

    .line 259
    .line 260
    const/4 v10, 0x0

    .line 261
    invoke-static {v1, v10, v11, v10}, Ljava/util/Arrays;->fill([IIII)V

    .line 262
    .line 263
    .line 264
    goto :goto_8

    .line 265
    :cond_c
    const/4 v10, 0x0

    .line 266
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    check-cast v2, Ls/m;

    .line 271
    .line 272
    invoke-static {v1, v2}, Landroidx/compose/foundation/lazy/layout/a;->e([ILs/m;)I

    .line 273
    .line 274
    .line 275
    iget-object v1, v2, Ls/m;->h:Ljava/lang/Object;

    .line 276
    .line 277
    invoke-virtual {v6, v1}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    invoke-static {v1}, LA/m;->m(Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v2, v10}, Ls/m;->a(I)J

    .line 288
    .line 289
    .line 290
    throw v8

    .line 291
    :cond_d
    :goto_8
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 292
    .line 293
    .line 294
    move-result v10

    .line 295
    if-nez v10, :cond_10

    .line 296
    .line 297
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 298
    .line 299
    .line 300
    move-result v10

    .line 301
    const/4 v11, 0x1

    .line 302
    if-le v10, v11, :cond_e

    .line 303
    .line 304
    new-instance v10, Lt/o;

    .line 305
    .line 306
    const/4 v12, 0x0

    .line 307
    invoke-direct {v10, v5, v12}, Lt/o;-><init>(Lt/t;I)V

    .line 308
    .line 309
    .line 310
    invoke-static {v2, v10}, Ls1/q;->L(Ljava/util/List;Ljava/util/Comparator;)V

    .line 311
    .line 312
    .line 313
    :cond_e
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 314
    .line 315
    .line 316
    move-result v5

    .line 317
    if-gtz v5, :cond_f

    .line 318
    .line 319
    const/4 v5, 0x0

    .line 320
    invoke-static {v1, v5, v11, v5}, Ljava/util/Arrays;->fill([IIII)V

    .line 321
    .line 322
    .line 323
    goto :goto_9

    .line 324
    :cond_f
    const/4 v5, 0x0

    .line 325
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    check-cast v2, Ls/m;

    .line 330
    .line 331
    invoke-static {v1, v2}, Landroidx/compose/foundation/lazy/layout/a;->e([ILs/m;)I

    .line 332
    .line 333
    .line 334
    iget-object v1, v2, Ls/m;->h:Ljava/lang/Object;

    .line 335
    .line 336
    invoke-virtual {v6, v1}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 341
    .line 342
    .line 343
    invoke-static {v1}, LA/m;->m(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v2, v5}, Ls/m;->a(I)J

    .line 347
    .line 348
    .line 349
    throw v8

    .line 350
    :cond_10
    :goto_9
    iget-object v5, v14, Lj/C;->b:[Ljava/lang/Object;

    .line 351
    .line 352
    iget-object v10, v14, Lj/C;->a:[J

    .line 353
    .line 354
    array-length v11, v10

    .line 355
    add-int/lit8 v11, v11, -0x2

    .line 356
    .line 357
    iget-object v12, v0, Landroidx/compose/foundation/lazy/layout/a;->g:Ljava/util/ArrayList;

    .line 358
    .line 359
    iget-object v13, v0, Landroidx/compose/foundation/lazy/layout/a;->f:Ljava/util/ArrayList;

    .line 360
    .line 361
    if-ltz v11, :cond_14

    .line 362
    .line 363
    move/from16 v16, v9

    .line 364
    .line 365
    const/4 v15, 0x0

    .line 366
    :goto_a
    aget-wide v8, v10, v15

    .line 367
    .line 368
    move-object/from16 v22, v2

    .line 369
    .line 370
    not-long v2, v8

    .line 371
    shl-long v2, v2, v17

    .line 372
    .line 373
    and-long/2addr v2, v8

    .line 374
    and-long v2, v2, v18

    .line 375
    .line 376
    cmp-long v2, v2, v18

    .line 377
    .line 378
    if-eqz v2, :cond_13

    .line 379
    .line 380
    sub-int v2, v15, v11

    .line 381
    .line 382
    not-int v2, v2

    .line 383
    ushr-int/lit8 v2, v2, 0x1f

    .line 384
    .line 385
    const/16 v3, 0x8

    .line 386
    .line 387
    rsub-int/lit8 v2, v2, 0x8

    .line 388
    .line 389
    move-wide/from16 v25, v8

    .line 390
    .line 391
    const/4 v8, 0x0

    .line 392
    :goto_b
    if-ge v8, v2, :cond_12

    .line 393
    .line 394
    const-wide/16 v23, 0xff

    .line 395
    .line 396
    and-long v27, v25, v23

    .line 397
    .line 398
    const-wide/16 v20, 0x80

    .line 399
    .line 400
    cmp-long v9, v27, v20

    .line 401
    .line 402
    if-ltz v9, :cond_11

    .line 403
    .line 404
    shr-long v25, v25, v3

    .line 405
    .line 406
    add-int/lit8 v8, v8, 0x1

    .line 407
    .line 408
    const/16 v3, 0x8

    .line 409
    .line 410
    goto :goto_b

    .line 411
    :cond_11
    shl-int/lit8 v1, v15, 0x3

    .line 412
    .line 413
    add-int/2addr v1, v8

    .line 414
    aget-object v1, v5, v1

    .line 415
    .line 416
    invoke-virtual {v6, v1}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 421
    .line 422
    .line 423
    invoke-static {v2}, LA/m;->m(Ljava/lang/Object;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v4, v1}, LA/l;->b(Ljava/lang/Object;)I

    .line 427
    .line 428
    .line 429
    const/4 v1, 0x0

    .line 430
    throw v1

    .line 431
    :cond_12
    const-wide/16 v20, 0x80

    .line 432
    .line 433
    const-wide/16 v23, 0xff

    .line 434
    .line 435
    if-ne v2, v3, :cond_15

    .line 436
    .line 437
    goto :goto_c

    .line 438
    :cond_13
    const/16 v3, 0x8

    .line 439
    .line 440
    const-wide/16 v20, 0x80

    .line 441
    .line 442
    const-wide/16 v23, 0xff

    .line 443
    .line 444
    :goto_c
    if-eq v15, v11, :cond_15

    .line 445
    .line 446
    add-int/lit8 v15, v15, 0x1

    .line 447
    .line 448
    move-object/from16 v3, p3

    .line 449
    .line 450
    move-object/from16 v2, v22

    .line 451
    .line 452
    goto :goto_a

    .line 453
    :cond_14
    move-object/from16 v22, v2

    .line 454
    .line 455
    move/from16 v16, v9

    .line 456
    .line 457
    :cond_15
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 458
    .line 459
    .line 460
    move-result v2

    .line 461
    const-wide v8, 0xffffffffL

    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    if-nez v2, :cond_1a

    .line 467
    .line 468
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 469
    .line 470
    .line 471
    move-result v2

    .line 472
    const/4 v3, 0x1

    .line 473
    if-le v2, v3, :cond_16

    .line 474
    .line 475
    new-instance v2, Lt/p;

    .line 476
    .line 477
    const/4 v3, 0x1

    .line 478
    invoke-direct {v2, v4, v3}, Lt/p;-><init>(LA/l;I)V

    .line 479
    .line 480
    .line 481
    invoke-static {v13, v2}, Ls1/q;->L(Ljava/util/List;Ljava/util/Comparator;)V

    .line 482
    .line 483
    .line 484
    :cond_16
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 485
    .line 486
    .line 487
    move-result v2

    .line 488
    const/4 v3, 0x0

    .line 489
    :goto_d
    if-ge v3, v2, :cond_19

    .line 490
    .line 491
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v5

    .line 495
    check-cast v5, Ls/m;

    .line 496
    .line 497
    iget-object v10, v5, Ls/m;->h:Ljava/lang/Object;

    .line 498
    .line 499
    invoke-virtual {v6, v10}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v10

    .line 503
    invoke-static {v10}, LD1/i;->b(Ljava/lang/Object;)V

    .line 504
    .line 505
    .line 506
    invoke-static {v10}, LA/m;->m(Ljava/lang/Object;)V

    .line 507
    .line 508
    .line 509
    invoke-static {v1, v5}, Landroidx/compose/foundation/lazy/layout/a;->e([ILs/m;)I

    .line 510
    .line 511
    .line 512
    move-result v10

    .line 513
    if-eqz p6, :cond_18

    .line 514
    .line 515
    invoke-static/range {p3 .. p3}, Ls1/l;->P(Ljava/util/List;)Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v11

    .line 519
    check-cast v11, Ls/m;

    .line 520
    .line 521
    const/4 v15, 0x0

    .line 522
    invoke-virtual {v11, v15}, Ls/m;->a(I)J

    .line 523
    .line 524
    .line 525
    move-result-wide v17

    .line 526
    move-object v11, v14

    .line 527
    and-long v14, v17, v8

    .line 528
    .line 529
    long-to-int v14, v14

    .line 530
    sub-int/2addr v14, v10

    .line 531
    move/from16 v10, p1

    .line 532
    .line 533
    move/from16 v15, p2

    .line 534
    .line 535
    invoke-virtual {v5, v14, v10, v15}, Ls/m;->c(III)V

    .line 536
    .line 537
    .line 538
    if-nez v16, :cond_17

    .line 539
    .line 540
    add-int/lit8 v3, v3, 0x1

    .line 541
    .line 542
    move-object v14, v11

    .line 543
    goto :goto_d

    .line 544
    :cond_17
    const/4 v3, 0x1

    .line 545
    invoke-virtual {v0, v5, v3}, Landroidx/compose/foundation/lazy/layout/a;->d(Ls/m;Z)V

    .line 546
    .line 547
    .line 548
    const/4 v1, 0x0

    .line 549
    throw v1

    .line 550
    :cond_18
    const/4 v1, 0x0

    .line 551
    throw v1

    .line 552
    :cond_19
    move/from16 v10, p1

    .line 553
    .line 554
    move/from16 v15, p2

    .line 555
    .line 556
    move-object v11, v14

    .line 557
    const/4 v2, 0x0

    .line 558
    const/4 v3, 0x1

    .line 559
    invoke-static {v1, v2, v3, v2}, Ljava/util/Arrays;->fill([IIII)V

    .line 560
    .line 561
    .line 562
    goto :goto_e

    .line 563
    :cond_1a
    move/from16 v10, p1

    .line 564
    .line 565
    move/from16 v15, p2

    .line 566
    .line 567
    move-object v11, v14

    .line 568
    const/4 v3, 0x1

    .line 569
    :goto_e
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 570
    .line 571
    .line 572
    move-result v2

    .line 573
    if-nez v2, :cond_1e

    .line 574
    .line 575
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 576
    .line 577
    .line 578
    move-result v2

    .line 579
    if-le v2, v3, :cond_1b

    .line 580
    .line 581
    new-instance v2, Lt/p;

    .line 582
    .line 583
    const/4 v3, 0x0

    .line 584
    invoke-direct {v2, v4, v3}, Lt/p;-><init>(LA/l;I)V

    .line 585
    .line 586
    .line 587
    invoke-static {v12, v2}, Ls1/q;->L(Ljava/util/List;Ljava/util/Comparator;)V

    .line 588
    .line 589
    .line 590
    :cond_1b
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 591
    .line 592
    .line 593
    move-result v2

    .line 594
    const/4 v3, 0x0

    .line 595
    :goto_f
    if-ge v3, v2, :cond_1e

    .line 596
    .line 597
    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 598
    .line 599
    .line 600
    move-result-object v4

    .line 601
    check-cast v4, Ls/m;

    .line 602
    .line 603
    iget-object v5, v4, Ls/m;->h:Ljava/lang/Object;

    .line 604
    .line 605
    invoke-virtual {v6, v5}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v5

    .line 609
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 610
    .line 611
    .line 612
    invoke-static {v5}, LA/m;->m(Ljava/lang/Object;)V

    .line 613
    .line 614
    .line 615
    invoke-static {v1, v4}, Landroidx/compose/foundation/lazy/layout/a;->e([ILs/m;)I

    .line 616
    .line 617
    .line 618
    move-result v5

    .line 619
    if-eqz p6, :cond_1d

    .line 620
    .line 621
    invoke-static/range {p3 .. p3}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object v14

    .line 625
    check-cast v14, Ls/m;

    .line 626
    .line 627
    const/4 v8, 0x0

    .line 628
    invoke-virtual {v14, v8}, Ls/m;->a(I)J

    .line 629
    .line 630
    .line 631
    move-result-wide v19

    .line 632
    move-object/from16 p7, v1

    .line 633
    .line 634
    move/from16 p4, v2

    .line 635
    .line 636
    const-wide v8, 0xffffffffL

    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    and-long v1, v19, v8

    .line 642
    .line 643
    long-to-int v1, v1

    .line 644
    add-int/2addr v1, v5

    .line 645
    invoke-virtual {v4, v1, v10, v15}, Ls/m;->c(III)V

    .line 646
    .line 647
    .line 648
    if-nez v16, :cond_1c

    .line 649
    .line 650
    add-int/lit8 v3, v3, 0x1

    .line 651
    .line 652
    move/from16 v2, p4

    .line 653
    .line 654
    move-object/from16 v1, p7

    .line 655
    .line 656
    goto :goto_f

    .line 657
    :cond_1c
    const/4 v1, 0x1

    .line 658
    invoke-virtual {v0, v4, v1}, Landroidx/compose/foundation/lazy/layout/a;->d(Ls/m;Z)V

    .line 659
    .line 660
    .line 661
    const/4 v1, 0x0

    .line 662
    throw v1

    .line 663
    :cond_1d
    const/4 v1, 0x0

    .line 664
    throw v1

    .line 665
    :cond_1e
    invoke-static {v13}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 666
    .line 667
    .line 668
    move-object/from16 v1, p3

    .line 669
    .line 670
    const/4 v2, 0x0

    .line 671
    invoke-virtual {v1, v2, v13}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 672
    .line 673
    .line 674
    invoke-virtual {v1, v12}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 675
    .line 676
    .line 677
    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    .line 678
    .line 679
    .line 680
    invoke-virtual/range {v22 .. v22}, Ljava/util/ArrayList;->clear()V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v13}, Ljava/util/ArrayList;->clear()V

    .line 684
    .line 685
    .line 686
    invoke-virtual {v12}, Ljava/util/ArrayList;->clear()V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v11}, Lj/C;->b()V

    .line 690
    .line 691
    .line 692
    return-void
.end method

.method public final c()V
    .locals 15

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/a;->a:Lj/z;

    .line 2
    .line 3
    iget v1, v0, Lj/z;->e:I

    .line 4
    .line 5
    if-eqz v1, :cond_4

    .line 6
    .line 7
    iget-object v1, v0, Lj/z;->c:[Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v2, v0, Lj/z;->a:[J

    .line 10
    .line 11
    array-length v3, v2

    .line 12
    add-int/lit8 v3, v3, -0x2

    .line 13
    .line 14
    if-ltz v3, :cond_3

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    move v5, v4

    .line 18
    :goto_0
    aget-wide v6, v2, v5

    .line 19
    .line 20
    not-long v8, v6

    .line 21
    const/4 v10, 0x7

    .line 22
    shl-long/2addr v8, v10

    .line 23
    and-long/2addr v8, v6

    .line 24
    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    and-long/2addr v8, v10

    .line 30
    cmp-long v8, v8, v10

    .line 31
    .line 32
    if-eqz v8, :cond_2

    .line 33
    .line 34
    sub-int v8, v5, v3

    .line 35
    .line 36
    not-int v8, v8

    .line 37
    ushr-int/lit8 v8, v8, 0x1f

    .line 38
    .line 39
    const/16 v9, 0x8

    .line 40
    .line 41
    rsub-int/lit8 v8, v8, 0x8

    .line 42
    .line 43
    move v10, v4

    .line 44
    :goto_1
    if-ge v10, v8, :cond_1

    .line 45
    .line 46
    const-wide/16 v11, 0xff

    .line 47
    .line 48
    and-long/2addr v11, v6

    .line 49
    const-wide/16 v13, 0x80

    .line 50
    .line 51
    cmp-long v11, v11, v13

    .line 52
    .line 53
    if-ltz v11, :cond_0

    .line 54
    .line 55
    shr-long/2addr v6, v9

    .line 56
    add-int/lit8 v10, v10, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_0
    shl-int/lit8 v0, v5, 0x3

    .line 60
    .line 61
    add-int/2addr v0, v10

    .line 62
    aget-object v0, v1, v0

    .line 63
    .line 64
    invoke-static {v0}, LA/m;->m(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    throw v0

    .line 69
    :cond_1
    if-ne v8, v9, :cond_3

    .line 70
    .line 71
    :cond_2
    if-eq v5, v3, :cond_3

    .line 72
    .line 73
    add-int/lit8 v5, v5, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    invoke-virtual {v0}, Lj/z;->a()V

    .line 77
    .line 78
    .line 79
    :cond_4
    sget-object v0, Lt/g;->e:Lt/g;

    .line 80
    .line 81
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/a;->b:Lt/t;

    .line 82
    .line 83
    return-void
.end method

.method public final d(Ls/m;Z)V
    .locals 0

    .line 1
    iget-object p1, p1, Ls/m;->h:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object p2, p0, Landroidx/compose/foundation/lazy/layout/a;->a:Lj/z;

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, LA/m;->m(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    throw p1
.end method
