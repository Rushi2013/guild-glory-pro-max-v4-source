.class public final Lr0/v0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq0/e0;


# instance fields
.field public d:Lc0/b;

.field public final e:LZ/A;

.field public final f:Lr0/w;

.field public g:LD/z;

.field public h:LA/K;

.field public i:J

.field public j:Z

.field public final k:[F

.field public l:[F

.field public m:Z

.field public n:LL0/b;

.field public o:LL0/k;

.field public final p:Lb0/b;

.field public q:I

.field public r:J

.field public s:LZ/H;

.field public t:LZ/i;

.field public u:LZ/g;

.field public v:Z

.field public final w:LA/h0;


# direct methods
.method public constructor <init>(Lc0/b;LZ/A;Lr0/w;LD/z;LA/K;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/v0;->d:Lc0/b;

    .line 5
    .line 6
    iput-object p2, p0, Lr0/v0;->e:LZ/A;

    .line 7
    .line 8
    iput-object p3, p0, Lr0/v0;->f:Lr0/w;

    .line 9
    .line 10
    iput-object p4, p0, Lr0/v0;->g:LD/z;

    .line 11
    .line 12
    iput-object p5, p0, Lr0/v0;->h:LA/K;

    .line 13
    .line 14
    const p1, 0x7fffffff

    .line 15
    .line 16
    .line 17
    invoke-static {p1, p1}, Li0/c;->c(II)J

    .line 18
    .line 19
    .line 20
    move-result-wide p1

    .line 21
    iput-wide p1, p0, Lr0/v0;->i:J

    .line 22
    .line 23
    invoke-static {}, LZ/D;->a()[F

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lr0/v0;->k:[F

    .line 28
    .line 29
    invoke-static {}, La/a;->b()LL0/c;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lr0/v0;->n:LL0/b;

    .line 34
    .line 35
    sget-object p1, LL0/k;->d:LL0/k;

    .line 36
    .line 37
    iput-object p1, p0, Lr0/v0;->o:LL0/k;

    .line 38
    .line 39
    new-instance p1, Lb0/b;

    .line 40
    .line 41
    invoke-direct {p1}, Lb0/b;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lr0/v0;->p:Lb0/b;

    .line 45
    .line 46
    sget-wide p1, LZ/T;->b:J

    .line 47
    .line 48
    iput-wide p1, p0, Lr0/v0;->r:J

    .line 49
    .line 50
    new-instance p1, LA/h0;

    .line 51
    .line 52
    const/16 p2, 0x1d

    .line 53
    .line 54
    invoke-direct {p1, p2, p0}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lr0/v0;->w:LA/h0;

    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final a(LZ/p;Lc0/b;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 6
    .line 7
    const-wide v3, 0xffffffffL

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    const/16 v5, 0x20

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    invoke-static/range {p1 .. p1}, LZ/d;->a(LZ/p;)Landroid/graphics/Canvas;

    .line 16
    .line 17
    .line 18
    move-result-object v9

    .line 19
    invoke-virtual {v9}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 20
    .line 21
    .line 22
    move-result v10

    .line 23
    if-eqz v10, :cond_16

    .line 24
    .line 25
    invoke-virtual/range {p0 .. p0}, Lr0/v0;->g()V

    .line 26
    .line 27
    .line 28
    iget-object v9, v0, Lr0/v0;->d:Lc0/b;

    .line 29
    .line 30
    iget-object v9, v9, Lc0/b;->a:Lc0/d;

    .line 31
    .line 32
    invoke-interface {v9}, Lc0/d;->A()F

    .line 33
    .line 34
    .line 35
    move-result v9

    .line 36
    cmpl-float v9, v9, v8

    .line 37
    .line 38
    if-lez v9, :cond_0

    .line 39
    .line 40
    const/4 v9, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v9, 0x0

    .line 43
    :goto_0
    iput-boolean v9, v0, Lr0/v0;->v:Z

    .line 44
    .line 45
    iget-object v9, v0, Lr0/v0;->p:Lb0/b;

    .line 46
    .line 47
    iget-object v10, v9, Lb0/b;->e:LF0/n;

    .line 48
    .line 49
    invoke-virtual {v10, v1}, LF0/n;->w(LZ/p;)V

    .line 50
    .line 51
    .line 52
    move-object/from16 v1, p2

    .line 53
    .line 54
    iput-object v1, v10, LF0/n;->a:Ljava/lang/Object;

    .line 55
    .line 56
    iget-object v1, v0, Lr0/v0;->d:Lc0/b;

    .line 57
    .line 58
    invoke-interface {v9}, Lb0/d;->S()LF0/n;

    .line 59
    .line 60
    .line 61
    move-result-object v10

    .line 62
    invoke-virtual {v10}, LF0/n;->h()LZ/p;

    .line 63
    .line 64
    .line 65
    move-result-object v10

    .line 66
    invoke-interface {v9}, Lb0/d;->S()LF0/n;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    iget-object v9, v9, LF0/n;->a:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v9, Lc0/b;

    .line 73
    .line 74
    iget-boolean v11, v1, Lc0/b;->r:Z

    .line 75
    .line 76
    if-eqz v11, :cond_1

    .line 77
    .line 78
    goto/16 :goto_e

    .line 79
    .line 80
    :cond_1
    invoke-virtual {v1}, Lc0/b;->a()V

    .line 81
    .line 82
    .line 83
    iget-object v11, v1, Lc0/b;->a:Lc0/d;

    .line 84
    .line 85
    invoke-interface {v11}, Lc0/d;->l()Z

    .line 86
    .line 87
    .line 88
    move-result v12

    .line 89
    if-nez v12, :cond_2

    .line 90
    .line 91
    :try_start_0
    invoke-virtual {v1}, Lc0/b;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    .line 93
    .line 94
    :catchall_0
    :cond_2
    invoke-interface {v11}, Lc0/d;->A()F

    .line 95
    .line 96
    .line 97
    move-result v12

    .line 98
    cmpl-float v8, v12, v8

    .line 99
    .line 100
    if-lez v8, :cond_3

    .line 101
    .line 102
    const/4 v8, 0x1

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    const/4 v8, 0x0

    .line 105
    :goto_1
    if-eqz v8, :cond_4

    .line 106
    .line 107
    invoke-interface {v10}, LZ/p;->o()V

    .line 108
    .line 109
    .line 110
    :cond_4
    invoke-static {v10}, LZ/d;->a(LZ/p;)Landroid/graphics/Canvas;

    .line 111
    .line 112
    .line 113
    move-result-object v12

    .line 114
    invoke-virtual {v12}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 115
    .line 116
    .line 117
    move-result v13

    .line 118
    if-nez v13, :cond_8

    .line 119
    .line 120
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    .line 121
    .line 122
    .line 123
    move/from16 p1, v8

    .line 124
    .line 125
    iget-wide v7, v1, Lc0/b;->s:J

    .line 126
    .line 127
    shr-long v14, v7, v5

    .line 128
    .line 129
    long-to-int v14, v14

    .line 130
    int-to-float v14, v14

    .line 131
    and-long/2addr v7, v3

    .line 132
    long-to-int v7, v7

    .line 133
    int-to-float v7, v7

    .line 134
    move v15, v7

    .line 135
    iget-wide v6, v1, Lc0/b;->t:J

    .line 136
    .line 137
    move-object/from16 v22, v9

    .line 138
    .line 139
    shr-long v8, v6, v5

    .line 140
    .line 141
    long-to-int v5, v8

    .line 142
    int-to-float v5, v5

    .line 143
    add-float v19, v14, v5

    .line 144
    .line 145
    and-long/2addr v3, v6

    .line 146
    long-to-int v3, v3

    .line 147
    int-to-float v3, v3

    .line 148
    add-float v20, v15, v3

    .line 149
    .line 150
    invoke-interface {v11}, Lc0/d;->a()F

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    invoke-interface {v11}, Lc0/d;->G()I

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    cmpg-float v2, v3, v2

    .line 159
    .line 160
    if-ltz v2, :cond_6

    .line 161
    .line 162
    const/4 v2, 0x3

    .line 163
    invoke-static {v4, v2}, LZ/J;->m(II)Z

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    if-eqz v2, :cond_6

    .line 168
    .line 169
    invoke-interface {v11}, Lc0/d;->L()I

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    const/4 v5, 0x1

    .line 174
    invoke-static {v2, v5}, LY/h;->n(II)Z

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    if-eqz v2, :cond_5

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_5
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    .line 182
    .line 183
    .line 184
    :goto_2
    move v2, v15

    .line 185
    goto :goto_4

    .line 186
    :cond_6
    :goto_3
    iget-object v2, v1, Lc0/b;->o:LZ/g;

    .line 187
    .line 188
    if-nez v2, :cond_7

    .line 189
    .line 190
    invoke-static {}, LZ/J;->g()LZ/g;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    iput-object v2, v1, Lc0/b;->o:LZ/g;

    .line 195
    .line 196
    :cond_7
    invoke-virtual {v2, v3}, LZ/g;->c(F)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v2, v4}, LZ/g;->d(I)V

    .line 200
    .line 201
    .line 202
    const/4 v3, 0x0

    .line 203
    invoke-virtual {v2, v3}, LZ/g;->f(LZ/l;)V

    .line 204
    .line 205
    .line 206
    iget-object v2, v2, LZ/g;->a:Landroid/graphics/Paint;

    .line 207
    .line 208
    move-object/from16 v16, v12

    .line 209
    .line 210
    move/from16 v17, v14

    .line 211
    .line 212
    move/from16 v18, v15

    .line 213
    .line 214
    move-object/from16 v21, v2

    .line 215
    .line 216
    invoke-virtual/range {v16 .. v21}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    .line 217
    .line 218
    .line 219
    goto :goto_2

    .line 220
    :goto_4
    invoke-virtual {v12, v14, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 221
    .line 222
    .line 223
    invoke-interface {v11}, Lc0/d;->s()Landroid/graphics/Matrix;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    invoke-virtual {v12, v2}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 228
    .line 229
    .line 230
    goto :goto_5

    .line 231
    :cond_8
    move/from16 p1, v8

    .line 232
    .line 233
    move-object/from16 v22, v9

    .line 234
    .line 235
    :goto_5
    if-nez v13, :cond_9

    .line 236
    .line 237
    iget-boolean v2, v1, Lc0/b;->v:Z

    .line 238
    .line 239
    if-eqz v2, :cond_9

    .line 240
    .line 241
    const/4 v2, 0x1

    .line 242
    goto :goto_6

    .line 243
    :cond_9
    const/4 v2, 0x0

    .line 244
    :goto_6
    if-eqz v2, :cond_d

    .line 245
    .line 246
    invoke-interface {v10}, LZ/p;->h()V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v1}, Lc0/b;->c()LZ/H;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    instance-of v4, v3, LZ/F;

    .line 254
    .line 255
    if-eqz v4, :cond_a

    .line 256
    .line 257
    invoke-virtual {v3}, LZ/H;->a()LY/e;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    invoke-static {v10, v3}, LZ/p;->l(LZ/p;LY/e;)V

    .line 262
    .line 263
    .line 264
    goto :goto_8

    .line 265
    :cond_a
    instance-of v4, v3, LZ/G;

    .line 266
    .line 267
    if-eqz v4, :cond_c

    .line 268
    .line 269
    iget-object v4, v1, Lc0/b;->m:LZ/i;

    .line 270
    .line 271
    if-eqz v4, :cond_b

    .line 272
    .line 273
    iget-object v5, v4, LZ/i;->a:Landroid/graphics/Path;

    .line 274
    .line 275
    invoke-virtual {v5}, Landroid/graphics/Path;->rewind()V

    .line 276
    .line 277
    .line 278
    goto :goto_7

    .line 279
    :cond_b
    invoke-static {}, LZ/J;->h()LZ/i;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    iput-object v4, v1, Lc0/b;->m:LZ/i;

    .line 284
    .line 285
    :goto_7
    check-cast v3, LZ/G;

    .line 286
    .line 287
    iget-object v3, v3, LZ/G;->a:LY/g;

    .line 288
    .line 289
    invoke-static {v4, v3}, LZ/I;->a(LZ/I;LY/g;)V

    .line 290
    .line 291
    .line 292
    const/4 v5, 0x1

    .line 293
    invoke-interface {v10, v4, v5}, LZ/p;->k(LZ/I;I)V

    .line 294
    .line 295
    .line 296
    goto :goto_8

    .line 297
    :cond_c
    const/4 v5, 0x1

    .line 298
    instance-of v4, v3, LZ/E;

    .line 299
    .line 300
    if-eqz v4, :cond_d

    .line 301
    .line 302
    check-cast v3, LZ/E;

    .line 303
    .line 304
    iget-object v3, v3, LZ/E;->a:LZ/i;

    .line 305
    .line 306
    invoke-interface {v10, v3, v5}, LZ/p;->k(LZ/I;I)V

    .line 307
    .line 308
    .line 309
    :cond_d
    :goto_8
    if-eqz v22, :cond_13

    .line 310
    .line 311
    move-object/from16 v9, v22

    .line 312
    .line 313
    iget-object v3, v9, Lc0/b;->q:LC/F;

    .line 314
    .line 315
    iget-boolean v4, v3, LC/F;->a:Z

    .line 316
    .line 317
    if-eqz v4, :cond_12

    .line 318
    .line 319
    iget-object v4, v3, LC/F;->d:Ljava/lang/Object;

    .line 320
    .line 321
    check-cast v4, Lj/C;

    .line 322
    .line 323
    if-eqz v4, :cond_e

    .line 324
    .line 325
    invoke-virtual {v4, v1}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    goto :goto_9

    .line 329
    :cond_e
    iget-object v4, v3, LC/F;->b:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v4, Lc0/b;

    .line 332
    .line 333
    if-eqz v4, :cond_f

    .line 334
    .line 335
    sget v4, Lj/G;->a:I

    .line 336
    .line 337
    new-instance v4, Lj/C;

    .line 338
    .line 339
    invoke-direct {v4}, Lj/C;-><init>()V

    .line 340
    .line 341
    .line 342
    iget-object v5, v3, LC/F;->b:Ljava/lang/Object;

    .line 343
    .line 344
    check-cast v5, Lc0/b;

    .line 345
    .line 346
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v4, v5}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    invoke-virtual {v4, v1}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    iput-object v4, v3, LC/F;->d:Ljava/lang/Object;

    .line 356
    .line 357
    const/4 v4, 0x0

    .line 358
    iput-object v4, v3, LC/F;->b:Ljava/lang/Object;

    .line 359
    .line 360
    goto :goto_9

    .line 361
    :cond_f
    iput-object v1, v3, LC/F;->b:Ljava/lang/Object;

    .line 362
    .line 363
    :goto_9
    iget-object v4, v3, LC/F;->e:Ljava/lang/Object;

    .line 364
    .line 365
    check-cast v4, Lj/C;

    .line 366
    .line 367
    if-eqz v4, :cond_10

    .line 368
    .line 369
    invoke-virtual {v4, v1}, Lj/C;->j(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v3

    .line 373
    const/4 v4, 0x1

    .line 374
    xor-int/lit8 v7, v3, 0x1

    .line 375
    .line 376
    goto :goto_a

    .line 377
    :cond_10
    const/4 v4, 0x1

    .line 378
    iget-object v5, v3, LC/F;->c:Ljava/lang/Object;

    .line 379
    .line 380
    check-cast v5, Lc0/b;

    .line 381
    .line 382
    if-eq v5, v1, :cond_11

    .line 383
    .line 384
    move v7, v4

    .line 385
    goto :goto_a

    .line 386
    :cond_11
    const/4 v5, 0x0

    .line 387
    iput-object v5, v3, LC/F;->c:Ljava/lang/Object;

    .line 388
    .line 389
    const/4 v7, 0x0

    .line 390
    :goto_a
    if-eqz v7, :cond_13

    .line 391
    .line 392
    iget v3, v1, Lc0/b;->p:I

    .line 393
    .line 394
    add-int/2addr v3, v4

    .line 395
    iput v3, v1, Lc0/b;->p:I

    .line 396
    .line 397
    goto :goto_b

    .line 398
    :cond_12
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 399
    .line 400
    const-string v2, "Only add dependencies during a tracking"

    .line 401
    .line 402
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    throw v1

    .line 406
    :cond_13
    :goto_b
    invoke-interface {v11, v10}, Lc0/d;->v(LZ/p;)V

    .line 407
    .line 408
    .line 409
    if-eqz v2, :cond_14

    .line 410
    .line 411
    invoke-interface {v10}, LZ/p;->b()V

    .line 412
    .line 413
    .line 414
    :cond_14
    if-eqz p1, :cond_15

    .line 415
    .line 416
    invoke-interface {v10}, LZ/p;->j()V

    .line 417
    .line 418
    .line 419
    :cond_15
    if-nez v13, :cond_1e

    .line 420
    .line 421
    invoke-virtual {v12}, Landroid/graphics/Canvas;->restore()V

    .line 422
    .line 423
    .line 424
    goto/16 :goto_e

    .line 425
    .line 426
    :cond_16
    iget-object v6, v0, Lr0/v0;->d:Lc0/b;

    .line 427
    .line 428
    iget-wide v10, v6, Lc0/b;->s:J

    .line 429
    .line 430
    shr-long v12, v10, v5

    .line 431
    .line 432
    long-to-int v7, v12

    .line 433
    int-to-float v7, v7

    .line 434
    and-long/2addr v10, v3

    .line 435
    long-to-int v10, v10

    .line 436
    int-to-float v15, v10

    .line 437
    iget-wide v10, v0, Lr0/v0;->i:J

    .line 438
    .line 439
    shr-long v12, v10, v5

    .line 440
    .line 441
    long-to-int v5, v12

    .line 442
    int-to-float v5, v5

    .line 443
    add-float v12, v7, v5

    .line 444
    .line 445
    and-long/2addr v3, v10

    .line 446
    long-to-int v3, v3

    .line 447
    int-to-float v3, v3

    .line 448
    add-float v13, v15, v3

    .line 449
    .line 450
    iget-object v3, v6, Lc0/b;->a:Lc0/d;

    .line 451
    .line 452
    invoke-interface {v3}, Lc0/d;->a()F

    .line 453
    .line 454
    .line 455
    move-result v3

    .line 456
    cmpg-float v2, v3, v2

    .line 457
    .line 458
    if-gez v2, :cond_18

    .line 459
    .line 460
    iget-object v2, v0, Lr0/v0;->u:LZ/g;

    .line 461
    .line 462
    if-nez v2, :cond_17

    .line 463
    .line 464
    invoke-static {}, LZ/J;->g()LZ/g;

    .line 465
    .line 466
    .line 467
    move-result-object v2

    .line 468
    iput-object v2, v0, Lr0/v0;->u:LZ/g;

    .line 469
    .line 470
    :cond_17
    iget-object v3, v0, Lr0/v0;->d:Lc0/b;

    .line 471
    .line 472
    iget-object v3, v3, Lc0/b;->a:Lc0/d;

    .line 473
    .line 474
    invoke-interface {v3}, Lc0/d;->a()F

    .line 475
    .line 476
    .line 477
    move-result v3

    .line 478
    invoke-virtual {v2, v3}, LZ/g;->c(F)V

    .line 479
    .line 480
    .line 481
    iget-object v14, v2, LZ/g;->a:Landroid/graphics/Paint;

    .line 482
    .line 483
    move v10, v7

    .line 484
    move v11, v15

    .line 485
    invoke-virtual/range {v9 .. v14}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    .line 486
    .line 487
    .line 488
    goto :goto_c

    .line 489
    :cond_18
    invoke-interface/range {p1 .. p1}, LZ/p;->h()V

    .line 490
    .line 491
    .line 492
    :goto_c
    invoke-interface {v1, v7, v15}, LZ/p;->q(FF)V

    .line 493
    .line 494
    .line 495
    invoke-virtual/range {p0 .. p0}, Lr0/v0;->n()[F

    .line 496
    .line 497
    .line 498
    move-result-object v2

    .line 499
    invoke-interface {v1, v2}, LZ/p;->n([F)V

    .line 500
    .line 501
    .line 502
    iget-object v2, v0, Lr0/v0;->d:Lc0/b;

    .line 503
    .line 504
    iget-boolean v3, v2, Lc0/b;->v:Z

    .line 505
    .line 506
    if-eqz v3, :cond_1c

    .line 507
    .line 508
    if-eqz v3, :cond_1c

    .line 509
    .line 510
    invoke-virtual {v2}, Lc0/b;->c()LZ/H;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    instance-of v3, v2, LZ/F;

    .line 515
    .line 516
    if-eqz v3, :cond_19

    .line 517
    .line 518
    check-cast v2, LZ/F;

    .line 519
    .line 520
    iget-object v2, v2, LZ/F;->a:LY/e;

    .line 521
    .line 522
    invoke-static {v1, v2}, LZ/p;->l(LZ/p;LY/e;)V

    .line 523
    .line 524
    .line 525
    goto :goto_d

    .line 526
    :cond_19
    instance-of v3, v2, LZ/G;

    .line 527
    .line 528
    if-eqz v3, :cond_1b

    .line 529
    .line 530
    iget-object v3, v0, Lr0/v0;->t:LZ/i;

    .line 531
    .line 532
    if-nez v3, :cond_1a

    .line 533
    .line 534
    invoke-static {}, LZ/J;->h()LZ/i;

    .line 535
    .line 536
    .line 537
    move-result-object v3

    .line 538
    iput-object v3, v0, Lr0/v0;->t:LZ/i;

    .line 539
    .line 540
    :cond_1a
    invoke-virtual {v3}, LZ/i;->b()V

    .line 541
    .line 542
    .line 543
    check-cast v2, LZ/G;

    .line 544
    .line 545
    iget-object v2, v2, LZ/G;->a:LY/g;

    .line 546
    .line 547
    invoke-static {v3, v2}, LZ/I;->a(LZ/I;LY/g;)V

    .line 548
    .line 549
    .line 550
    const/4 v4, 0x1

    .line 551
    invoke-interface {v1, v3, v4}, LZ/p;->k(LZ/I;I)V

    .line 552
    .line 553
    .line 554
    goto :goto_d

    .line 555
    :cond_1b
    const/4 v4, 0x1

    .line 556
    instance-of v3, v2, LZ/E;

    .line 557
    .line 558
    if-eqz v3, :cond_1c

    .line 559
    .line 560
    check-cast v2, LZ/E;

    .line 561
    .line 562
    iget-object v2, v2, LZ/E;->a:LZ/i;

    .line 563
    .line 564
    invoke-interface {v1, v2, v4}, LZ/p;->k(LZ/I;I)V

    .line 565
    .line 566
    .line 567
    :cond_1c
    :goto_d
    iget-object v2, v0, Lr0/v0;->g:LD/z;

    .line 568
    .line 569
    if-eqz v2, :cond_1d

    .line 570
    .line 571
    const/4 v3, 0x0

    .line 572
    invoke-virtual {v2, v1, v3}, LD/z;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 573
    .line 574
    .line 575
    :cond_1d
    invoke-interface/range {p1 .. p1}, LZ/p;->b()V

    .line 576
    .line 577
    .line 578
    :cond_1e
    :goto_e
    return-void
.end method

.method public final b(LZ/L;)V
    .locals 14

    .line 1
    iget v0, p1, LZ/L;->d:I

    .line 2
    .line 3
    iget v1, p0, Lr0/v0;->q:I

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iget-object v1, p1, LZ/L;->w:LL0/k;

    .line 7
    .line 8
    iput-object v1, p0, Lr0/v0;->o:LL0/k;

    .line 9
    .line 10
    iget-object v1, p1, LZ/L;->v:LL0/b;

    .line 11
    .line 12
    iput-object v1, p0, Lr0/v0;->n:LL0/b;

    .line 13
    .line 14
    and-int/lit16 v1, v0, 0x1000

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-wide v2, p1, LZ/L;->q:J

    .line 19
    .line 20
    iput-wide v2, p0, Lr0/v0;->r:J

    .line 21
    .line 22
    :cond_0
    and-int/lit8 v2, v0, 0x1

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 27
    .line 28
    iget v3, p1, LZ/L;->e:F

    .line 29
    .line 30
    iget-object v2, v2, Lc0/b;->a:Lc0/d;

    .line 31
    .line 32
    invoke-interface {v2}, Lc0/d;->r()F

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    cmpg-float v4, v4, v3

    .line 37
    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-interface {v2, v3}, Lc0/d;->m(F)V

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_0
    and-int/lit8 v2, v0, 0x2

    .line 45
    .line 46
    if-eqz v2, :cond_4

    .line 47
    .line 48
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 49
    .line 50
    iget v3, p1, LZ/L;->f:F

    .line 51
    .line 52
    iget-object v2, v2, Lc0/b;->a:Lc0/d;

    .line 53
    .line 54
    invoke-interface {v2}, Lc0/d;->C()F

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    cmpg-float v4, v4, v3

    .line 59
    .line 60
    if-nez v4, :cond_3

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-interface {v2, v3}, Lc0/d;->e(F)V

    .line 64
    .line 65
    .line 66
    :cond_4
    :goto_1
    and-int/lit8 v2, v0, 0x4

    .line 67
    .line 68
    if-eqz v2, :cond_6

    .line 69
    .line 70
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 71
    .line 72
    iget v3, p1, LZ/L;->g:F

    .line 73
    .line 74
    iget-object v2, v2, Lc0/b;->a:Lc0/d;

    .line 75
    .line 76
    invoke-interface {v2}, Lc0/d;->a()F

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    cmpg-float v4, v4, v3

    .line 81
    .line 82
    if-nez v4, :cond_5

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_5
    invoke-interface {v2, v3}, Lc0/d;->d(F)V

    .line 86
    .line 87
    .line 88
    :cond_6
    :goto_2
    and-int/lit8 v2, v0, 0x8

    .line 89
    .line 90
    if-eqz v2, :cond_8

    .line 91
    .line 92
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 93
    .line 94
    iget v3, p1, LZ/L;->h:F

    .line 95
    .line 96
    iget-object v2, v2, Lc0/b;->a:Lc0/d;

    .line 97
    .line 98
    invoke-interface {v2}, Lc0/d;->J()F

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    cmpg-float v4, v4, v3

    .line 103
    .line 104
    if-nez v4, :cond_7

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_7
    invoke-interface {v2, v3}, Lc0/d;->c(F)V

    .line 108
    .line 109
    .line 110
    :cond_8
    :goto_3
    and-int/lit8 v2, v0, 0x10

    .line 111
    .line 112
    if-eqz v2, :cond_a

    .line 113
    .line 114
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 115
    .line 116
    iget v3, p1, LZ/L;->i:F

    .line 117
    .line 118
    iget-object v2, v2, Lc0/b;->a:Lc0/d;

    .line 119
    .line 120
    invoke-interface {v2}, Lc0/d;->u()F

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    cmpg-float v4, v4, v3

    .line 125
    .line 126
    if-nez v4, :cond_9

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_9
    invoke-interface {v2, v3}, Lc0/d;->j(F)V

    .line 130
    .line 131
    .line 132
    :cond_a
    :goto_4
    and-int/lit8 v2, v0, 0x20

    .line 133
    .line 134
    const/4 v3, 0x0

    .line 135
    const/4 v4, 0x1

    .line 136
    if-eqz v2, :cond_c

    .line 137
    .line 138
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 139
    .line 140
    iget v5, p1, LZ/L;->j:F

    .line 141
    .line 142
    iget-object v6, v2, Lc0/b;->a:Lc0/d;

    .line 143
    .line 144
    invoke-interface {v6}, Lc0/d;->A()F

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    cmpg-float v7, v7, v5

    .line 149
    .line 150
    if-nez v7, :cond_b

    .line 151
    .line 152
    goto :goto_5

    .line 153
    :cond_b
    invoke-interface {v6, v5}, Lc0/d;->t(F)V

    .line 154
    .line 155
    .line 156
    iput-boolean v4, v2, Lc0/b;->g:Z

    .line 157
    .line 158
    invoke-virtual {v2}, Lc0/b;->a()V

    .line 159
    .line 160
    .line 161
    :goto_5
    iget v2, p1, LZ/L;->j:F

    .line 162
    .line 163
    cmpl-float v2, v2, v3

    .line 164
    .line 165
    if-lez v2, :cond_c

    .line 166
    .line 167
    iget-boolean v2, p0, Lr0/v0;->v:Z

    .line 168
    .line 169
    if-nez v2, :cond_c

    .line 170
    .line 171
    iget-object v2, p0, Lr0/v0;->h:LA/K;

    .line 172
    .line 173
    if-eqz v2, :cond_c

    .line 174
    .line 175
    invoke-virtual {v2}, LA/K;->invoke()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    :cond_c
    and-int/lit8 v2, v0, 0x40

    .line 179
    .line 180
    if-eqz v2, :cond_d

    .line 181
    .line 182
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 183
    .line 184
    iget-wide v5, p1, LZ/L;->k:J

    .line 185
    .line 186
    iget-object v2, v2, Lc0/b;->a:Lc0/d;

    .line 187
    .line 188
    invoke-interface {v2}, Lc0/d;->I()J

    .line 189
    .line 190
    .line 191
    move-result-wide v7

    .line 192
    invoke-static {v5, v6, v7, v8}, LZ/t;->c(JJ)Z

    .line 193
    .line 194
    .line 195
    move-result v7

    .line 196
    if-nez v7, :cond_d

    .line 197
    .line 198
    invoke-interface {v2, v5, v6}, Lc0/d;->z(J)V

    .line 199
    .line 200
    .line 201
    :cond_d
    and-int/lit16 v2, v0, 0x80

    .line 202
    .line 203
    if-eqz v2, :cond_e

    .line 204
    .line 205
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 206
    .line 207
    iget-wide v5, p1, LZ/L;->l:J

    .line 208
    .line 209
    iget-object v2, v2, Lc0/b;->a:Lc0/d;

    .line 210
    .line 211
    invoke-interface {v2}, Lc0/d;->y()J

    .line 212
    .line 213
    .line 214
    move-result-wide v7

    .line 215
    invoke-static {v5, v6, v7, v8}, LZ/t;->c(JJ)Z

    .line 216
    .line 217
    .line 218
    move-result v7

    .line 219
    if-nez v7, :cond_e

    .line 220
    .line 221
    invoke-interface {v2, v5, v6}, Lc0/d;->q(J)V

    .line 222
    .line 223
    .line 224
    :cond_e
    and-int/lit16 v2, v0, 0x400

    .line 225
    .line 226
    if-eqz v2, :cond_10

    .line 227
    .line 228
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 229
    .line 230
    iget v5, p1, LZ/L;->o:F

    .line 231
    .line 232
    iget-object v2, v2, Lc0/b;->a:Lc0/d;

    .line 233
    .line 234
    invoke-interface {v2}, Lc0/d;->E()F

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    cmpg-float v6, v6, v5

    .line 239
    .line 240
    if-nez v6, :cond_f

    .line 241
    .line 242
    goto :goto_6

    .line 243
    :cond_f
    invoke-interface {v2, v5}, Lc0/d;->i(F)V

    .line 244
    .line 245
    .line 246
    :cond_10
    :goto_6
    and-int/lit16 v2, v0, 0x100

    .line 247
    .line 248
    if-eqz v2, :cond_12

    .line 249
    .line 250
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 251
    .line 252
    iget v5, p1, LZ/L;->m:F

    .line 253
    .line 254
    iget-object v2, v2, Lc0/b;->a:Lc0/d;

    .line 255
    .line 256
    invoke-interface {v2}, Lc0/d;->M()F

    .line 257
    .line 258
    .line 259
    move-result v6

    .line 260
    cmpg-float v6, v6, v5

    .line 261
    .line 262
    if-nez v6, :cond_11

    .line 263
    .line 264
    goto :goto_7

    .line 265
    :cond_11
    invoke-interface {v2, v5}, Lc0/d;->n(F)V

    .line 266
    .line 267
    .line 268
    :cond_12
    :goto_7
    and-int/lit16 v2, v0, 0x200

    .line 269
    .line 270
    if-eqz v2, :cond_14

    .line 271
    .line 272
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 273
    .line 274
    iget v5, p1, LZ/L;->n:F

    .line 275
    .line 276
    iget-object v2, v2, Lc0/b;->a:Lc0/d;

    .line 277
    .line 278
    invoke-interface {v2}, Lc0/d;->x()F

    .line 279
    .line 280
    .line 281
    move-result v6

    .line 282
    cmpg-float v6, v6, v5

    .line 283
    .line 284
    if-nez v6, :cond_13

    .line 285
    .line 286
    goto :goto_8

    .line 287
    :cond_13
    invoke-interface {v2, v5}, Lc0/d;->b(F)V

    .line 288
    .line 289
    .line 290
    :cond_14
    :goto_8
    and-int/lit16 v2, v0, 0x800

    .line 291
    .line 292
    if-eqz v2, :cond_16

    .line 293
    .line 294
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 295
    .line 296
    iget v5, p1, LZ/L;->p:F

    .line 297
    .line 298
    iget-object v2, v2, Lc0/b;->a:Lc0/d;

    .line 299
    .line 300
    invoke-interface {v2}, Lc0/d;->D()F

    .line 301
    .line 302
    .line 303
    move-result v6

    .line 304
    cmpg-float v6, v6, v5

    .line 305
    .line 306
    if-nez v6, :cond_15

    .line 307
    .line 308
    goto :goto_9

    .line 309
    :cond_15
    invoke-interface {v2, v5}, Lc0/d;->k(F)V

    .line 310
    .line 311
    .line 312
    :cond_16
    :goto_9
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    if-eqz v1, :cond_18

    .line 318
    .line 319
    iget-wide v1, p0, Lr0/v0;->r:J

    .line 320
    .line 321
    sget-wide v7, LZ/T;->b:J

    .line 322
    .line 323
    invoke-static {v1, v2, v7, v8}, LZ/T;->a(JJ)Z

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    if-eqz v1, :cond_17

    .line 328
    .line 329
    iget-object v1, p0, Lr0/v0;->d:Lc0/b;

    .line 330
    .line 331
    iget-wide v7, v1, Lc0/b;->u:J

    .line 332
    .line 333
    invoke-static {v7, v8, v5, v6}, LY/c;->b(JJ)Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    if-nez v2, :cond_18

    .line 338
    .line 339
    iput-wide v5, v1, Lc0/b;->u:J

    .line 340
    .line 341
    iget-object v1, v1, Lc0/b;->a:Lc0/d;

    .line 342
    .line 343
    invoke-interface {v1, v5, v6}, Lc0/d;->H(J)V

    .line 344
    .line 345
    .line 346
    goto :goto_a

    .line 347
    :cond_17
    iget-object v1, p0, Lr0/v0;->d:Lc0/b;

    .line 348
    .line 349
    iget-wide v7, p0, Lr0/v0;->r:J

    .line 350
    .line 351
    invoke-static {v7, v8}, LZ/T;->b(J)F

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    iget-wide v7, p0, Lr0/v0;->i:J

    .line 356
    .line 357
    const/16 v9, 0x20

    .line 358
    .line 359
    shr-long/2addr v7, v9

    .line 360
    long-to-int v7, v7

    .line 361
    int-to-float v7, v7

    .line 362
    mul-float/2addr v2, v7

    .line 363
    iget-wide v7, p0, Lr0/v0;->r:J

    .line 364
    .line 365
    invoke-static {v7, v8}, LZ/T;->c(J)F

    .line 366
    .line 367
    .line 368
    move-result v7

    .line 369
    iget-wide v8, p0, Lr0/v0;->i:J

    .line 370
    .line 371
    const-wide v10, 0xffffffffL

    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    and-long/2addr v8, v10

    .line 377
    long-to-int v8, v8

    .line 378
    int-to-float v8, v8

    .line 379
    mul-float/2addr v7, v8

    .line 380
    invoke-static {v2, v7}, LY/d;->z(FF)J

    .line 381
    .line 382
    .line 383
    move-result-wide v7

    .line 384
    iget-wide v9, v1, Lc0/b;->u:J

    .line 385
    .line 386
    invoke-static {v9, v10, v7, v8}, LY/c;->b(JJ)Z

    .line 387
    .line 388
    .line 389
    move-result v2

    .line 390
    if-nez v2, :cond_18

    .line 391
    .line 392
    iput-wide v7, v1, Lc0/b;->u:J

    .line 393
    .line 394
    iget-object v1, v1, Lc0/b;->a:Lc0/d;

    .line 395
    .line 396
    invoke-interface {v1, v7, v8}, Lc0/d;->H(J)V

    .line 397
    .line 398
    .line 399
    :cond_18
    :goto_a
    and-int/lit16 v1, v0, 0x4000

    .line 400
    .line 401
    if-eqz v1, :cond_19

    .line 402
    .line 403
    iget-object v1, p0, Lr0/v0;->d:Lc0/b;

    .line 404
    .line 405
    iget-boolean v2, p1, LZ/L;->s:Z

    .line 406
    .line 407
    iget-boolean v7, v1, Lc0/b;->v:Z

    .line 408
    .line 409
    if-eq v7, v2, :cond_19

    .line 410
    .line 411
    iput-boolean v2, v1, Lc0/b;->v:Z

    .line 412
    .line 413
    iput-boolean v4, v1, Lc0/b;->g:Z

    .line 414
    .line 415
    invoke-virtual {v1}, Lc0/b;->a()V

    .line 416
    .line 417
    .line 418
    :cond_19
    const/high16 v1, 0x20000

    .line 419
    .line 420
    and-int/2addr v1, v0

    .line 421
    const/4 v2, 0x0

    .line 422
    if-eqz v1, :cond_1a

    .line 423
    .line 424
    iget-object v1, p0, Lr0/v0;->d:Lc0/b;

    .line 425
    .line 426
    iget-object v1, v1, Lc0/b;->a:Lc0/d;

    .line 427
    .line 428
    invoke-static {v2, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    move-result v7

    .line 432
    if-nez v7, :cond_1a

    .line 433
    .line 434
    invoke-interface {v1}, Lc0/d;->g()V

    .line 435
    .line 436
    .line 437
    :cond_1a
    const v1, 0x8000

    .line 438
    .line 439
    .line 440
    and-int/2addr v1, v0

    .line 441
    const/4 v7, 0x0

    .line 442
    if-eqz v1, :cond_1e

    .line 443
    .line 444
    iget-object v1, p0, Lr0/v0;->d:Lc0/b;

    .line 445
    .line 446
    iget v8, p1, LZ/L;->t:I

    .line 447
    .line 448
    invoke-static {v8, v7}, LZ/J;->n(II)Z

    .line 449
    .line 450
    .line 451
    move-result v9

    .line 452
    if-eqz v9, :cond_1b

    .line 453
    .line 454
    move v9, v7

    .line 455
    goto :goto_b

    .line 456
    :cond_1b
    invoke-static {v8, v4}, LZ/J;->n(II)Z

    .line 457
    .line 458
    .line 459
    move-result v9

    .line 460
    if-eqz v9, :cond_1c

    .line 461
    .line 462
    move v9, v4

    .line 463
    goto :goto_b

    .line 464
    :cond_1c
    const/4 v9, 0x2

    .line 465
    invoke-static {v8, v9}, LZ/J;->n(II)Z

    .line 466
    .line 467
    .line 468
    move-result v8

    .line 469
    if-eqz v8, :cond_1d

    .line 470
    .line 471
    :goto_b
    iget-object v1, v1, Lc0/b;->a:Lc0/d;

    .line 472
    .line 473
    invoke-interface {v1}, Lc0/d;->L()I

    .line 474
    .line 475
    .line 476
    move-result v8

    .line 477
    invoke-static {v8, v9}, LY/h;->n(II)Z

    .line 478
    .line 479
    .line 480
    move-result v8

    .line 481
    if-nez v8, :cond_1e

    .line 482
    .line 483
    invoke-interface {v1, v9}, Lc0/d;->p(I)V

    .line 484
    .line 485
    .line 486
    goto :goto_c

    .line 487
    :cond_1d
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 488
    .line 489
    const-string v0, "Not supported composition strategy"

    .line 490
    .line 491
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    throw p1

    .line 495
    :cond_1e
    :goto_c
    iget-object v1, p0, Lr0/v0;->s:LZ/H;

    .line 496
    .line 497
    iget-object v8, p1, LZ/L;->x:LZ/H;

    .line 498
    .line 499
    invoke-static {v1, v8}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 500
    .line 501
    .line 502
    move-result v1

    .line 503
    if-nez v1, :cond_24

    .line 504
    .line 505
    iget-object v1, p1, LZ/L;->x:LZ/H;

    .line 506
    .line 507
    iput-object v1, p0, Lr0/v0;->s:LZ/H;

    .line 508
    .line 509
    if-nez v1, :cond_1f

    .line 510
    .line 511
    goto/16 :goto_e

    .line 512
    .line 513
    :cond_1f
    iget-object v8, p0, Lr0/v0;->d:Lc0/b;

    .line 514
    .line 515
    instance-of v9, v1, LZ/F;

    .line 516
    .line 517
    if-eqz v9, :cond_20

    .line 518
    .line 519
    move-object v2, v1

    .line 520
    check-cast v2, LZ/F;

    .line 521
    .line 522
    iget-object v2, v2, LZ/F;->a:LY/e;

    .line 523
    .line 524
    iget v3, v2, LY/e;->b:F

    .line 525
    .line 526
    iget v5, v2, LY/e;->a:F

    .line 527
    .line 528
    invoke-static {v5, v3}, LY/d;->z(FF)J

    .line 529
    .line 530
    .line 531
    move-result-wide v9

    .line 532
    invoke-virtual {v2}, LY/e;->c()F

    .line 533
    .line 534
    .line 535
    move-result v3

    .line 536
    invoke-virtual {v2}, LY/e;->b()F

    .line 537
    .line 538
    .line 539
    move-result v2

    .line 540
    invoke-static {v3, v2}, LY/d;->E(FF)J

    .line 541
    .line 542
    .line 543
    move-result-wide v11

    .line 544
    const/4 v13, 0x0

    .line 545
    invoke-virtual/range {v8 .. v13}, Lc0/b;->f(JJF)V

    .line 546
    .line 547
    .line 548
    goto :goto_d

    .line 549
    :cond_20
    instance-of v9, v1, LZ/E;

    .line 550
    .line 551
    const-wide/16 v10, 0x0

    .line 552
    .line 553
    if-eqz v9, :cond_21

    .line 554
    .line 555
    move-object v9, v1

    .line 556
    check-cast v9, LZ/E;

    .line 557
    .line 558
    iput-object v2, v8, Lc0/b;->k:LZ/H;

    .line 559
    .line 560
    iput-wide v5, v8, Lc0/b;->i:J

    .line 561
    .line 562
    iput-wide v10, v8, Lc0/b;->h:J

    .line 563
    .line 564
    iput v3, v8, Lc0/b;->j:F

    .line 565
    .line 566
    iput-boolean v4, v8, Lc0/b;->g:Z

    .line 567
    .line 568
    iput-boolean v7, v8, Lc0/b;->n:Z

    .line 569
    .line 570
    iget-object v2, v9, LZ/E;->a:LZ/i;

    .line 571
    .line 572
    iput-object v2, v8, Lc0/b;->l:LZ/i;

    .line 573
    .line 574
    invoke-virtual {v8}, Lc0/b;->a()V

    .line 575
    .line 576
    .line 577
    goto :goto_d

    .line 578
    :cond_21
    instance-of v9, v1, LZ/G;

    .line 579
    .line 580
    if-eqz v9, :cond_23

    .line 581
    .line 582
    move-object v9, v1

    .line 583
    check-cast v9, LZ/G;

    .line 584
    .line 585
    iget-object v12, v9, LZ/G;->b:LZ/i;

    .line 586
    .line 587
    if-eqz v12, :cond_22

    .line 588
    .line 589
    iput-object v2, v8, Lc0/b;->k:LZ/H;

    .line 590
    .line 591
    iput-wide v5, v8, Lc0/b;->i:J

    .line 592
    .line 593
    iput-wide v10, v8, Lc0/b;->h:J

    .line 594
    .line 595
    iput v3, v8, Lc0/b;->j:F

    .line 596
    .line 597
    iput-boolean v4, v8, Lc0/b;->g:Z

    .line 598
    .line 599
    iput-boolean v7, v8, Lc0/b;->n:Z

    .line 600
    .line 601
    iput-object v12, v8, Lc0/b;->l:LZ/i;

    .line 602
    .line 603
    invoke-virtual {v8}, Lc0/b;->a()V

    .line 604
    .line 605
    .line 606
    goto :goto_d

    .line 607
    :cond_22
    iget-object v2, v9, LZ/G;->a:LY/g;

    .line 608
    .line 609
    iget v3, v2, LY/g;->b:F

    .line 610
    .line 611
    iget v5, v2, LY/g;->a:F

    .line 612
    .line 613
    invoke-static {v5, v3}, LY/d;->z(FF)J

    .line 614
    .line 615
    .line 616
    move-result-wide v9

    .line 617
    invoke-virtual {v2}, LY/g;->b()F

    .line 618
    .line 619
    .line 620
    move-result v3

    .line 621
    invoke-virtual {v2}, LY/g;->a()F

    .line 622
    .line 623
    .line 624
    move-result v5

    .line 625
    invoke-static {v3, v5}, LY/d;->E(FF)J

    .line 626
    .line 627
    .line 628
    move-result-wide v11

    .line 629
    iget-wide v2, v2, LY/g;->h:J

    .line 630
    .line 631
    invoke-static {v2, v3}, LY/a;->b(J)F

    .line 632
    .line 633
    .line 634
    move-result v13

    .line 635
    invoke-virtual/range {v8 .. v13}, Lc0/b;->f(JJF)V

    .line 636
    .line 637
    .line 638
    :cond_23
    :goto_d
    instance-of v1, v1, LZ/E;

    .line 639
    .line 640
    if-eqz v1, :cond_25

    .line 641
    .line 642
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 643
    .line 644
    const/16 v2, 0x21

    .line 645
    .line 646
    if-ge v1, v2, :cond_25

    .line 647
    .line 648
    iget-object v1, p0, Lr0/v0;->h:LA/K;

    .line 649
    .line 650
    if-eqz v1, :cond_25

    .line 651
    .line 652
    invoke-virtual {v1}, LA/K;->invoke()Ljava/lang/Object;

    .line 653
    .line 654
    .line 655
    goto :goto_e

    .line 656
    :cond_24
    move v4, v7

    .line 657
    :cond_25
    :goto_e
    iget p1, p1, LZ/L;->d:I

    .line 658
    .line 659
    iput p1, p0, Lr0/v0;->q:I

    .line 660
    .line 661
    if-nez v0, :cond_26

    .line 662
    .line 663
    if-eqz v4, :cond_28

    .line 664
    .line 665
    :cond_26
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 666
    .line 667
    const/16 v0, 0x1a

    .line 668
    .line 669
    iget-object v1, p0, Lr0/v0;->f:Lr0/w;

    .line 670
    .line 671
    if-lt p1, v0, :cond_27

    .line 672
    .line 673
    sget-object p1, Lr0/t1;->a:Lr0/t1;

    .line 674
    .line 675
    invoke-virtual {p1, v1}, Lr0/t1;->a(Lr0/w;)V

    .line 676
    .line 677
    .line 678
    goto :goto_f

    .line 679
    :cond_27
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 680
    .line 681
    .line 682
    :cond_28
    :goto_f
    return-void
.end method

.method public final c([F)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr0/v0;->m()[F

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1, v0}, LZ/D;->g([F[F)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lr0/v0;->g:LD/z;

    .line 3
    .line 4
    iput-object v0, p0, Lr0/v0;->h:LA/K;

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lr0/v0;->j:Z

    .line 8
    .line 9
    iget-boolean v0, p0, Lr0/v0;->m:Z

    .line 10
    .line 11
    iget-object v1, p0, Lr0/v0;->f:Lr0/w;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lr0/v0;->m:Z

    .line 17
    .line 18
    invoke-virtual {v1, p0, v0}, Lr0/w;->v(Lq0/e0;Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lr0/v0;->e:LZ/A;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v2, p0, Lr0/v0;->d:Lc0/b;

    .line 26
    .line 27
    invoke-interface {v0, v2}, LZ/A;->a(Lc0/b;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p0}, Lr0/w;->D(Lq0/e0;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public final e(JZ)J
    .locals 0

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Lr0/v0;->m()[F

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    invoke-static {p1, p2, p3}, LZ/D;->b(J[F)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide p1, 0x7f8000007f800000L    # 1.404448428688076E306

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p0}, Lr0/v0;->n()[F

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-static {p1, p2, p3}, LZ/D;->b(J[F)J

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    :goto_0
    return-wide p1
.end method

.method public final f(J)V
    .locals 6

    .line 1
    iget-object v0, p0, Lr0/v0;->d:Lc0/b;

    .line 2
    .line 3
    iget-wide v1, v0, Lc0/b;->s:J

    .line 4
    .line 5
    invoke-static {v1, v2, p1, p2}, LL0/h;->a(JJ)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iput-wide p1, v0, Lc0/b;->s:J

    .line 12
    .line 13
    iget-wide v1, v0, Lc0/b;->t:J

    .line 14
    .line 15
    const/16 v3, 0x20

    .line 16
    .line 17
    shr-long v3, p1, v3

    .line 18
    .line 19
    long-to-int v3, v3

    .line 20
    const-wide v4, 0xffffffffL

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    and-long/2addr p1, v4

    .line 26
    long-to-int p1, p1

    .line 27
    iget-object p2, v0, Lc0/b;->a:Lc0/d;

    .line 28
    .line 29
    invoke-interface {p2, v3, p1, v1, v2}, Lc0/d;->w(IIJ)V

    .line 30
    .line 31
    .line 32
    :cond_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    const/16 p2, 0x1a

    .line 35
    .line 36
    iget-object v0, p0, Lr0/v0;->f:Lr0/w;

    .line 37
    .line 38
    if-lt p1, p2, :cond_1

    .line 39
    .line 40
    sget-object p1, Lr0/t1;->a:Lr0/t1;

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Lr0/t1;->a(Lr0/w;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void
.end method

.method public final g()V
    .locals 12

    .line 1
    iget-boolean v0, p0, Lr0/v0;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-wide v0, p0, Lr0/v0;->r:J

    .line 6
    .line 7
    sget-wide v2, LZ/T;->b:J

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, LZ/T;->a(JJ)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-wide v1, 0xffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    const/16 v3, 0x20

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lr0/v0;->d:Lc0/b;

    .line 23
    .line 24
    iget-wide v4, v0, Lc0/b;->t:J

    .line 25
    .line 26
    iget-wide v6, p0, Lr0/v0;->i:J

    .line 27
    .line 28
    invoke-static {v4, v5, v6, v7}, LL0/j;->a(JJ)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lr0/v0;->d:Lc0/b;

    .line 35
    .line 36
    iget-wide v4, p0, Lr0/v0;->r:J

    .line 37
    .line 38
    invoke-static {v4, v5}, LZ/T;->b(J)F

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    iget-wide v5, p0, Lr0/v0;->i:J

    .line 43
    .line 44
    shr-long/2addr v5, v3

    .line 45
    long-to-int v5, v5

    .line 46
    int-to-float v5, v5

    .line 47
    mul-float/2addr v4, v5

    .line 48
    iget-wide v5, p0, Lr0/v0;->r:J

    .line 49
    .line 50
    invoke-static {v5, v6}, LZ/T;->c(J)F

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    iget-wide v6, p0, Lr0/v0;->i:J

    .line 55
    .line 56
    and-long/2addr v6, v1

    .line 57
    long-to-int v6, v6

    .line 58
    int-to-float v6, v6

    .line 59
    mul-float/2addr v5, v6

    .line 60
    invoke-static {v4, v5}, LY/d;->z(FF)J

    .line 61
    .line 62
    .line 63
    move-result-wide v4

    .line 64
    iget-wide v6, v0, Lc0/b;->u:J

    .line 65
    .line 66
    invoke-static {v6, v7, v4, v5}, LY/c;->b(JJ)Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-nez v6, :cond_0

    .line 71
    .line 72
    iput-wide v4, v0, Lc0/b;->u:J

    .line 73
    .line 74
    iget-object v0, v0, Lc0/b;->a:Lc0/d;

    .line 75
    .line 76
    invoke-interface {v0, v4, v5}, Lc0/d;->H(J)V

    .line 77
    .line 78
    .line 79
    :cond_0
    iget-object v0, p0, Lr0/v0;->d:Lc0/b;

    .line 80
    .line 81
    iget-object v4, p0, Lr0/v0;->n:LL0/b;

    .line 82
    .line 83
    iget-object v5, p0, Lr0/v0;->o:LL0/k;

    .line 84
    .line 85
    iget-wide v6, p0, Lr0/v0;->i:J

    .line 86
    .line 87
    iget-wide v8, v0, Lc0/b;->t:J

    .line 88
    .line 89
    invoke-static {v8, v9, v6, v7}, LL0/j;->a(JJ)Z

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-nez v8, :cond_1

    .line 94
    .line 95
    iput-wide v6, v0, Lc0/b;->t:J

    .line 96
    .line 97
    iget-wide v8, v0, Lc0/b;->s:J

    .line 98
    .line 99
    shr-long v10, v8, v3

    .line 100
    .line 101
    long-to-int v3, v10

    .line 102
    and-long/2addr v1, v8

    .line 103
    long-to-int v1, v1

    .line 104
    iget-object v2, v0, Lc0/b;->a:Lc0/d;

    .line 105
    .line 106
    invoke-interface {v2, v3, v1, v6, v7}, Lc0/d;->w(IIJ)V

    .line 107
    .line 108
    .line 109
    iget-wide v1, v0, Lc0/b;->i:J

    .line 110
    .line 111
    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    cmp-long v1, v1, v6

    .line 117
    .line 118
    if-nez v1, :cond_1

    .line 119
    .line 120
    const/4 v1, 0x1

    .line 121
    iput-boolean v1, v0, Lc0/b;->g:Z

    .line 122
    .line 123
    invoke-virtual {v0}, Lc0/b;->a()V

    .line 124
    .line 125
    .line 126
    :cond_1
    iput-object v4, v0, Lc0/b;->b:LL0/b;

    .line 127
    .line 128
    iput-object v5, v0, Lc0/b;->c:LL0/k;

    .line 129
    .line 130
    iget-object v1, p0, Lr0/v0;->w:LA/h0;

    .line 131
    .line 132
    iput-object v1, v0, Lc0/b;->d:LD1/j;

    .line 133
    .line 134
    invoke-virtual {v0}, Lc0/b;->e()V

    .line 135
    .line 136
    .line 137
    iget-boolean v0, p0, Lr0/v0;->m:Z

    .line 138
    .line 139
    if-eqz v0, :cond_2

    .line 140
    .line 141
    const/4 v0, 0x0

    .line 142
    iput-boolean v0, p0, Lr0/v0;->m:Z

    .line 143
    .line 144
    iget-object v1, p0, Lr0/v0;->f:Lr0/w;

    .line 145
    .line 146
    invoke-virtual {v1, p0, v0}, Lr0/w;->v(Lq0/e0;Z)V

    .line 147
    .line 148
    .line 149
    :cond_2
    return-void
.end method

.method public final h(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lr0/v0;->i:J

    .line 2
    .line 3
    invoke-static {p1, p2, v0, v1}, LL0/j;->a(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-wide p1, p0, Lr0/v0;->i:J

    .line 10
    .line 11
    iget-boolean p1, p0, Lr0/v0;->m:Z

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-boolean p1, p0, Lr0/v0;->j:Z

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lr0/v0;->f:Lr0/w;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 22
    .line 23
    .line 24
    iget-boolean p2, p0, Lr0/v0;->m:Z

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    if-eq v0, p2, :cond_0

    .line 28
    .line 29
    iput-boolean v0, p0, Lr0/v0;->m:Z

    .line 30
    .line 31
    invoke-virtual {p1, p0, v0}, Lr0/w;->v(Lq0/e0;Z)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final i([F)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr0/v0;->n()[F

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, LZ/D;->g([F[F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final invalidate()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lr0/v0;->m:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lr0/v0;->j:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lr0/v0;->f:Lr0/w;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 12
    .line 13
    .line 14
    iget-boolean v1, p0, Lr0/v0;->m:Z

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    if-eq v2, v1, :cond_0

    .line 18
    .line 19
    iput-boolean v2, p0, Lr0/v0;->m:Z

    .line 20
    .line 21
    invoke-virtual {v0, p0, v2}, Lr0/w;->v(Lq0/e0;Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final j(J)Z
    .locals 2

    .line 1
    invoke-static {p1, p2}, LY/c;->d(J)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1, p2}, LY/c;->e(J)F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-object p2, p0, Lr0/v0;->d:Lc0/b;

    .line 10
    .line 11
    iget-boolean v1, p2, Lc0/b;->v:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2}, Lc0/b;->c()LZ/H;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {p2, v0, p1, v1, v1}, Lr0/Q;->j(LZ/H;FFLZ/I;LZ/I;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_0
    const/4 p1, 0x1

    .line 26
    return p1
.end method

.method public final k(LD/z;LA/K;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr0/v0;->e:LZ/A;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lr0/v0;->d:Lc0/b;

    .line 6
    .line 7
    iget-boolean v1, v1, Lc0/b;->r:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, LZ/A;->b()Lc0/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lr0/v0;->d:Lc0/b;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Lr0/v0;->j:Z

    .line 19
    .line 20
    iput-object p1, p0, Lr0/v0;->g:LD/z;

    .line 21
    .line 22
    iput-object p2, p0, Lr0/v0;->h:LA/K;

    .line 23
    .line 24
    sget-wide p1, LZ/T;->b:J

    .line 25
    .line 26
    iput-wide p1, p0, Lr0/v0;->r:J

    .line 27
    .line 28
    iput-boolean v0, p0, Lr0/v0;->v:Z

    .line 29
    .line 30
    const p1, 0x7fffffff

    .line 31
    .line 32
    .line 33
    invoke-static {p1, p1}, Li0/c;->c(II)J

    .line 34
    .line 35
    .line 36
    move-result-wide p1

    .line 37
    iput-wide p1, p0, Lr0/v0;->i:J

    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    iput-object p1, p0, Lr0/v0;->s:LZ/H;

    .line 41
    .line 42
    iput v0, p0, Lr0/v0;->q:I

    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    const-string p2, "layer should have been released before reuse"

    .line 48
    .line 49
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p1

    .line 53
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 54
    .line 55
    const-string p2, "currently reuse is only supported when we manage the layer lifecycle"

    .line 56
    .line 57
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p1
.end method

.method public final l(LY/b;Z)V
    .locals 0

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Lr0/v0;->m()[F

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    iput p2, p1, LY/b;->a:F

    .line 11
    .line 12
    iput p2, p1, LY/b;->b:F

    .line 13
    .line 14
    iput p2, p1, LY/b;->c:F

    .line 15
    .line 16
    iput p2, p1, LY/b;->d:F

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {p2, p1}, LZ/D;->c([FLY/b;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-virtual {p0}, Lr0/v0;->n()[F

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {p2, p1}, LZ/D;->c([FLY/b;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public final m()[F
    .locals 2

    .line 1
    invoke-virtual {p0}, Lr0/v0;->n()[F

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lr0/v0;->l:[F

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, LZ/D;->a()[F

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lr0/v0;->l:[F

    .line 14
    .line 15
    :cond_0
    invoke-static {v0, v1}, Lr0/Q;->h([F[F)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v1, 0x0

    .line 23
    :goto_0
    return-object v1
.end method

.method public final n()[F
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lr0/v0;->d:Lc0/b;

    .line 4
    .line 5
    iget-wide v2, v1, Lc0/b;->u:J

    .line 6
    .line 7
    invoke-static {v2, v3}, LY/d;->c0(J)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    iget-wide v2, v0, Lr0/v0;->i:J

    .line 14
    .line 15
    invoke-static {v2, v3}, Li0/c;->I(J)J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    invoke-static {v2, v3}, LY/d;->T(J)J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-wide v2, v1, Lc0/b;->u:J

    .line 25
    .line 26
    :goto_0
    iget-object v4, v0, Lr0/v0;->k:[F

    .line 27
    .line 28
    invoke-static {v4}, LZ/D;->d([F)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, LZ/D;->a()[F

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-static {v2, v3}, LY/c;->d(J)F

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    neg-float v6, v6

    .line 40
    invoke-static {v2, v3}, LY/c;->e(J)F

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    neg-float v7, v7

    .line 45
    const/4 v8, 0x0

    .line 46
    invoke-static {v5, v6, v7, v8}, LZ/D;->h([FFFF)V

    .line 47
    .line 48
    .line 49
    invoke-static {v4, v5}, LZ/D;->g([F[F)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, LZ/D;->a()[F

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    iget-object v1, v1, Lc0/b;->a:Lc0/d;

    .line 57
    .line 58
    invoke-interface {v1}, Lc0/d;->J()F

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    invoke-interface {v1}, Lc0/d;->u()F

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    invoke-static {v5, v6, v7, v8}, LZ/D;->h([FFFF)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v1}, Lc0/d;->M()F

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    float-to-double v6, v6

    .line 74
    const-wide v9, 0x400921fb54442d18L    # Math.PI

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    mul-double/2addr v6, v9

    .line 80
    const-wide v11, 0x4066800000000000L    # 180.0

    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    div-double/2addr v6, v11

    .line 86
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 87
    .line 88
    .line 89
    move-result-wide v13

    .line 90
    double-to-float v13, v13

    .line 91
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 92
    .line 93
    .line 94
    move-result-wide v6

    .line 95
    double-to-float v6, v6

    .line 96
    const/4 v7, 0x1

    .line 97
    aget v14, v5, v7

    .line 98
    .line 99
    const/4 v15, 0x2

    .line 100
    aget v16, v5, v15

    .line 101
    .line 102
    mul-float v17, v14, v13

    .line 103
    .line 104
    mul-float v18, v16, v6

    .line 105
    .line 106
    sub-float v17, v17, v18

    .line 107
    .line 108
    mul-float/2addr v14, v6

    .line 109
    mul-float v16, v16, v13

    .line 110
    .line 111
    add-float v16, v16, v14

    .line 112
    .line 113
    const/4 v14, 0x5

    .line 114
    aget v18, v5, v14

    .line 115
    .line 116
    const/16 v19, 0x6

    .line 117
    .line 118
    aget v20, v5, v19

    .line 119
    .line 120
    mul-float v21, v18, v13

    .line 121
    .line 122
    mul-float v22, v20, v6

    .line 123
    .line 124
    sub-float v21, v21, v22

    .line 125
    .line 126
    mul-float v18, v18, v6

    .line 127
    .line 128
    mul-float v20, v20, v13

    .line 129
    .line 130
    add-float v20, v20, v18

    .line 131
    .line 132
    const/16 v18, 0x9

    .line 133
    .line 134
    aget v22, v5, v18

    .line 135
    .line 136
    const/16 v23, 0xa

    .line 137
    .line 138
    aget v24, v5, v23

    .line 139
    .line 140
    mul-float v25, v22, v13

    .line 141
    .line 142
    mul-float v26, v24, v6

    .line 143
    .line 144
    sub-float v25, v25, v26

    .line 145
    .line 146
    mul-float v22, v22, v6

    .line 147
    .line 148
    mul-float v24, v24, v13

    .line 149
    .line 150
    add-float v24, v24, v22

    .line 151
    .line 152
    const/16 v22, 0xd

    .line 153
    .line 154
    aget v26, v5, v22

    .line 155
    .line 156
    const/16 v27, 0xe

    .line 157
    .line 158
    aget v28, v5, v27

    .line 159
    .line 160
    mul-float v29, v26, v13

    .line 161
    .line 162
    mul-float v30, v28, v6

    .line 163
    .line 164
    sub-float v29, v29, v30

    .line 165
    .line 166
    mul-float v26, v26, v6

    .line 167
    .line 168
    mul-float v28, v28, v13

    .line 169
    .line 170
    add-float v28, v28, v26

    .line 171
    .line 172
    aput v17, v5, v7

    .line 173
    .line 174
    aput v16, v5, v15

    .line 175
    .line 176
    aput v21, v5, v14

    .line 177
    .line 178
    aput v20, v5, v19

    .line 179
    .line 180
    aput v25, v5, v18

    .line 181
    .line 182
    aput v24, v5, v23

    .line 183
    .line 184
    aput v29, v5, v22

    .line 185
    .line 186
    aput v28, v5, v27

    .line 187
    .line 188
    invoke-interface {v1}, Lc0/d;->x()F

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    float-to-double v6, v6

    .line 193
    mul-double/2addr v6, v9

    .line 194
    div-double/2addr v6, v11

    .line 195
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 196
    .line 197
    .line 198
    move-result-wide v9

    .line 199
    double-to-float v9, v9

    .line 200
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 201
    .line 202
    .line 203
    move-result-wide v6

    .line 204
    double-to-float v6, v6

    .line 205
    const/4 v7, 0x0

    .line 206
    aget v10, v5, v7

    .line 207
    .line 208
    aget v11, v5, v15

    .line 209
    .line 210
    mul-float v12, v10, v9

    .line 211
    .line 212
    mul-float v13, v11, v6

    .line 213
    .line 214
    add-float/2addr v13, v12

    .line 215
    neg-float v10, v10

    .line 216
    mul-float/2addr v10, v6

    .line 217
    mul-float/2addr v11, v9

    .line 218
    add-float/2addr v11, v10

    .line 219
    const/4 v10, 0x4

    .line 220
    aget v12, v5, v10

    .line 221
    .line 222
    aget v14, v5, v19

    .line 223
    .line 224
    mul-float v16, v12, v9

    .line 225
    .line 226
    mul-float v17, v14, v6

    .line 227
    .line 228
    add-float v17, v17, v16

    .line 229
    .line 230
    neg-float v12, v12

    .line 231
    mul-float/2addr v12, v6

    .line 232
    mul-float/2addr v14, v9

    .line 233
    add-float/2addr v14, v12

    .line 234
    const/16 v12, 0x8

    .line 235
    .line 236
    aget v8, v5, v12

    .line 237
    .line 238
    aget v18, v5, v23

    .line 239
    .line 240
    mul-float v20, v8, v9

    .line 241
    .line 242
    mul-float v21, v18, v6

    .line 243
    .line 244
    add-float v21, v21, v20

    .line 245
    .line 246
    neg-float v8, v8

    .line 247
    mul-float/2addr v8, v6

    .line 248
    mul-float v18, v18, v9

    .line 249
    .line 250
    add-float v18, v18, v8

    .line 251
    .line 252
    const/16 v8, 0xc

    .line 253
    .line 254
    aget v12, v5, v8

    .line 255
    .line 256
    aget v22, v5, v27

    .line 257
    .line 258
    mul-float v24, v12, v9

    .line 259
    .line 260
    mul-float v25, v22, v6

    .line 261
    .line 262
    add-float v25, v25, v24

    .line 263
    .line 264
    neg-float v12, v12

    .line 265
    mul-float/2addr v12, v6

    .line 266
    mul-float v22, v22, v9

    .line 267
    .line 268
    add-float v22, v22, v12

    .line 269
    .line 270
    aput v13, v5, v7

    .line 271
    .line 272
    aput v11, v5, v15

    .line 273
    .line 274
    aput v17, v5, v10

    .line 275
    .line 276
    aput v14, v5, v19

    .line 277
    .line 278
    const/16 v6, 0x8

    .line 279
    .line 280
    aput v21, v5, v6

    .line 281
    .line 282
    aput v18, v5, v23

    .line 283
    .line 284
    aput v25, v5, v8

    .line 285
    .line 286
    aput v22, v5, v27

    .line 287
    .line 288
    invoke-interface {v1}, Lc0/d;->E()F

    .line 289
    .line 290
    .line 291
    move-result v6

    .line 292
    invoke-static {v5, v6}, LZ/D;->e([FF)V

    .line 293
    .line 294
    .line 295
    invoke-interface {v1}, Lc0/d;->r()F

    .line 296
    .line 297
    .line 298
    move-result v6

    .line 299
    invoke-interface {v1}, Lc0/d;->C()F

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    const/high16 v7, 0x3f800000    # 1.0f

    .line 304
    .line 305
    invoke-static {v5, v6, v1, v7}, LZ/D;->f([FFFF)V

    .line 306
    .line 307
    .line 308
    invoke-static {v4, v5}, LZ/D;->g([F[F)V

    .line 309
    .line 310
    .line 311
    invoke-static {}, LZ/D;->a()[F

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    invoke-static {v2, v3}, LY/c;->d(J)F

    .line 316
    .line 317
    .line 318
    move-result v5

    .line 319
    invoke-static {v2, v3}, LY/c;->e(J)F

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    const/4 v3, 0x0

    .line 324
    invoke-static {v1, v5, v2, v3}, LZ/D;->h([FFFF)V

    .line 325
    .line 326
    .line 327
    invoke-static {v4, v1}, LZ/D;->g([F[F)V

    .line 328
    .line 329
    .line 330
    return-object v4
.end method
