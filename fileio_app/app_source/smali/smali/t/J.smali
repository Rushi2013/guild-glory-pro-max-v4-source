.class public final Lt/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt/z;


# instance fields
.field public final d:I

.field public final e:J

.field public final f:Lt/K;

.field public g:Lo0/T;

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:LQ/l;

.field public l:Z

.field public final synthetic m:LF0/n;


# direct methods
.method public constructor <init>(LF0/n;IJLt/K;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt/J;->m:LF0/n;

    .line 5
    .line 6
    iput p2, p0, Lt/J;->d:I

    .line 7
    .line 8
    iput-wide p3, p0, Lt/J;->e:J

    .line 9
    .line 10
    iput-object p5, p0, Lt/J;->f:Lt/K;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lt/J;->l:Z

    .line 3
    .line 4
    return-void
.end method

.method public final b(Lt/a;)Z
    .locals 12

    .line 1
    invoke-virtual {p0}, Lt/J;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lt/J;->m:LF0/n;

    .line 10
    .line 11
    iget-object v0, v0, LF0/n;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lt/r;

    .line 14
    .line 15
    iget-object v0, v0, Lt/r;->b:LC/v;

    .line 16
    .line 17
    invoke-virtual {v0}, LC/v;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ls/h;

    .line 22
    .line 23
    iget v2, p0, Lt/J;->d:I

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ls/h;->b(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lt/J;->g:Lo0/T;

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    move v0, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move v0, v1

    .line 36
    :goto_0
    const-wide/16 v3, 0x0

    .line 37
    .line 38
    iget-object v5, p0, Lt/J;->f:Lt/K;

    .line 39
    .line 40
    if-nez v0, :cond_5

    .line 41
    .line 42
    iget-wide v6, v5, Lt/K;->a:J

    .line 43
    .line 44
    invoke-virtual {p1}, Lt/a;->a()J

    .line 45
    .line 46
    .line 47
    move-result-wide v8

    .line 48
    iget-boolean v0, p0, Lt/J;->l:Z

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    cmp-long v0, v8, v3

    .line 53
    .line 54
    if-gtz v0, :cond_3

    .line 55
    .line 56
    :cond_2
    cmp-long v0, v6, v8

    .line 57
    .line 58
    if-gez v0, :cond_4

    .line 59
    .line 60
    :cond_3
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 61
    .line 62
    .line 63
    move-result-wide v6

    .line 64
    const-string v0, "compose:lazy:prefetch:compose"

    .line 65
    .line 66
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :try_start_0
    invoke-virtual {p0}, Lt/J;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 76
    .line 77
    .line 78
    move-result-wide v8

    .line 79
    sub-long/2addr v8, v6

    .line 80
    iget-wide v6, v5, Lt/K;->a:J

    .line 81
    .line 82
    invoke-static {v5, v8, v9, v6, v7}, Lt/K;->a(Lt/K;JJ)J

    .line 83
    .line 84
    .line 85
    move-result-wide v6

    .line 86
    iput-wide v6, v5, Lt/K;->a:J

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :catchall_0
    move-exception p1

    .line 90
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 91
    .line 92
    .line 93
    throw p1

    .line 94
    :cond_4
    return v2

    .line 95
    :cond_5
    :goto_1
    iget-boolean v0, p0, Lt/J;->l:Z

    .line 96
    .line 97
    if-nez v0, :cond_12

    .line 98
    .line 99
    iget-boolean v0, p0, Lt/J;->j:Z

    .line 100
    .line 101
    if-nez v0, :cond_a

    .line 102
    .line 103
    invoke-virtual {p1}, Lt/a;->a()J

    .line 104
    .line 105
    .line 106
    move-result-wide v6

    .line 107
    cmp-long v0, v6, v3

    .line 108
    .line 109
    if-lez v0, :cond_9

    .line 110
    .line 111
    const-string v0, "compose:lazy:prefetch:resolve-nested"

    .line 112
    .line 113
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :try_start_1
    iget-object v0, p0, Lt/J;->g:Lo0/T;

    .line 117
    .line 118
    if-eqz v0, :cond_8

    .line 119
    .line 120
    new-instance v6, LD1/t;

    .line 121
    .line 122
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 123
    .line 124
    .line 125
    new-instance v7, Lk0/l;

    .line 126
    .line 127
    const/4 v8, 0x3

    .line 128
    invoke-direct {v7, v6, v8}, Lk0/l;-><init>(LD1/t;I)V

    .line 129
    .line 130
    .line 131
    invoke-interface {v0, v7}, Lo0/T;->c(Lk0/l;)V

    .line 132
    .line 133
    .line 134
    iget-object v0, v6, LD1/t;->d:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v0, Ljava/util/List;

    .line 137
    .line 138
    if-eqz v0, :cond_7

    .line 139
    .line 140
    new-instance v6, LQ/l;

    .line 141
    .line 142
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 143
    .line 144
    .line 145
    iput-object p0, v6, LQ/l;->e:Ljava/lang/Object;

    .line 146
    .line 147
    iput-object v0, v6, LQ/l;->c:Ljava/lang/Object;

    .line 148
    .line 149
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    new-array v7, v7, [Ljava/util/List;

    .line 154
    .line 155
    iput-object v7, v6, LQ/l;->d:Ljava/lang/Object;

    .line 156
    .line 157
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_6

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 165
    .line 166
    const-string v0, "NestedPrefetchController shouldn\'t be created with no states"

    .line 167
    .line 168
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw p1

    .line 172
    :cond_7
    const/4 v6, 0x0

    .line 173
    :goto_2
    iput-object v6, p0, Lt/J;->k:LQ/l;

    .line 174
    .line 175
    iput-boolean v2, p0, Lt/J;->j:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 176
    .line 177
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 178
    .line 179
    .line 180
    goto :goto_4

    .line 181
    :catchall_1
    move-exception p1

    .line 182
    goto :goto_3

    .line 183
    :cond_8
    :try_start_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 184
    .line 185
    const-string v0, "Should precompose before resolving nested prefetch states"

    .line 186
    .line 187
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 191
    :goto_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 192
    .line 193
    .line 194
    throw p1

    .line 195
    :cond_9
    return v2

    .line 196
    :cond_a
    :goto_4
    iget-object v0, p0, Lt/J;->k:LQ/l;

    .line 197
    .line 198
    if-eqz v0, :cond_12

    .line 199
    .line 200
    iget-object v6, v0, LQ/l;->d:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v6, [Ljava/util/List;

    .line 203
    .line 204
    iget v7, v0, LQ/l;->a:I

    .line 205
    .line 206
    iget-object v8, v0, LQ/l;->c:Ljava/lang/Object;

    .line 207
    .line 208
    check-cast v8, Ljava/util/List;

    .line 209
    .line 210
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 211
    .line 212
    .line 213
    move-result v9

    .line 214
    if-lt v7, v9, :cond_b

    .line 215
    .line 216
    goto/16 :goto_b

    .line 217
    .line 218
    :cond_b
    iget-object v7, v0, LQ/l;->e:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast v7, Lt/J;

    .line 221
    .line 222
    iget-boolean v7, v7, Lt/J;->i:Z

    .line 223
    .line 224
    if-nez v7, :cond_11

    .line 225
    .line 226
    const-string v7, "compose:lazy:prefetch:nested"

    .line 227
    .line 228
    invoke-static {v7}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    :goto_5
    :try_start_3
    iget v7, v0, LQ/l;->a:I

    .line 232
    .line 233
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 234
    .line 235
    .line 236
    move-result v9

    .line 237
    if-ge v7, v9, :cond_10

    .line 238
    .line 239
    iget v7, v0, LQ/l;->a:I

    .line 240
    .line 241
    aget-object v7, v6, v7

    .line 242
    .line 243
    if-nez v7, :cond_d

    .line 244
    .line 245
    invoke-virtual {p1}, Lt/a;->a()J

    .line 246
    .line 247
    .line 248
    move-result-wide v9
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 249
    cmp-long v7, v9, v3

    .line 250
    .line 251
    if-gtz v7, :cond_c

    .line 252
    .line 253
    :goto_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 254
    .line 255
    .line 256
    goto :goto_9

    .line 257
    :cond_c
    :try_start_4
    iget v7, v0, LQ/l;->a:I

    .line 258
    .line 259
    invoke-interface {v8, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v9

    .line 263
    check-cast v9, Lt/A;

    .line 264
    .line 265
    iget-object v10, v9, Lt/A;->a:LD/f0;

    .line 266
    .line 267
    new-instance v11, Lt/y;

    .line 268
    .line 269
    invoke-direct {v11, v9}, Lt/y;-><init>(Lt/A;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v10, v11}, LD/f0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    iget-object v9, v11, Lt/y;->a:Ljava/util/ArrayList;

    .line 276
    .line 277
    aput-object v9, v6, v7

    .line 278
    .line 279
    goto :goto_7

    .line 280
    :catchall_2
    move-exception p1

    .line 281
    goto :goto_a

    .line 282
    :cond_d
    :goto_7
    iget v7, v0, LQ/l;->a:I

    .line 283
    .line 284
    aget-object v7, v6, v7

    .line 285
    .line 286
    invoke-static {v7}, LD1/i;->b(Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    :goto_8
    iget v9, v0, LQ/l;->b:I

    .line 290
    .line 291
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 292
    .line 293
    .line 294
    move-result v10

    .line 295
    if-ge v9, v10, :cond_f

    .line 296
    .line 297
    iget v9, v0, LQ/l;->b:I

    .line 298
    .line 299
    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v9

    .line 303
    check-cast v9, Lt/J;

    .line 304
    .line 305
    invoke-virtual {v9, p1}, Lt/J;->b(Lt/a;)Z

    .line 306
    .line 307
    .line 308
    move-result v9

    .line 309
    if-eqz v9, :cond_e

    .line 310
    .line 311
    goto :goto_6

    .line 312
    :goto_9
    return v2

    .line 313
    :cond_e
    iget v9, v0, LQ/l;->b:I

    .line 314
    .line 315
    add-int/2addr v9, v2

    .line 316
    iput v9, v0, LQ/l;->b:I

    .line 317
    .line 318
    goto :goto_8

    .line 319
    :cond_f
    iput v1, v0, LQ/l;->b:I

    .line 320
    .line 321
    iget v7, v0, LQ/l;->a:I

    .line 322
    .line 323
    add-int/2addr v7, v2

    .line 324
    iput v7, v0, LQ/l;->a:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 325
    .line 326
    goto :goto_5

    .line 327
    :cond_10
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 328
    .line 329
    .line 330
    goto :goto_b

    .line 331
    :goto_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 332
    .line 333
    .line 334
    throw p1

    .line 335
    :cond_11
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 336
    .line 337
    const-string v0, "Should not execute nested prefetch on canceled request"

    .line 338
    .line 339
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    throw p1

    .line 343
    :cond_12
    :goto_b
    iget-boolean v0, p0, Lt/J;->h:Z

    .line 344
    .line 345
    if-nez v0, :cond_18

    .line 346
    .line 347
    iget-wide v6, p0, Lt/J;->e:J

    .line 348
    .line 349
    const-wide/16 v8, 0x3

    .line 350
    .line 351
    and-long/2addr v8, v6

    .line 352
    long-to-int v0, v8

    .line 353
    and-int/lit8 v8, v0, 0x1

    .line 354
    .line 355
    shl-int/2addr v8, v2

    .line 356
    and-int/lit8 v0, v0, 0x2

    .line 357
    .line 358
    shr-int/2addr v0, v2

    .line 359
    mul-int/lit8 v0, v0, 0x3

    .line 360
    .line 361
    add-int/2addr v0, v8

    .line 362
    const/16 v8, 0x21

    .line 363
    .line 364
    shr-long v8, v6, v8

    .line 365
    .line 366
    long-to-int v8, v8

    .line 367
    add-int/lit8 v9, v0, 0xd

    .line 368
    .line 369
    shl-int v9, v2, v9

    .line 370
    .line 371
    sub-int/2addr v9, v2

    .line 372
    and-int/2addr v8, v9

    .line 373
    sub-int/2addr v8, v2

    .line 374
    if-nez v8, :cond_13

    .line 375
    .line 376
    goto :goto_c

    .line 377
    :cond_13
    add-int/lit8 v8, v0, 0x2e

    .line 378
    .line 379
    shr-long v8, v6, v8

    .line 380
    .line 381
    long-to-int v8, v8

    .line 382
    rsub-int/lit8 v0, v0, 0x12

    .line 383
    .line 384
    shl-int v0, v2, v0

    .line 385
    .line 386
    sub-int/2addr v0, v2

    .line 387
    and-int/2addr v0, v8

    .line 388
    sub-int/2addr v0, v2

    .line 389
    if-nez v0, :cond_14

    .line 390
    .line 391
    goto :goto_c

    .line 392
    :cond_14
    iget-wide v8, v5, Lt/K;->b:J

    .line 393
    .line 394
    invoke-virtual {p1}, Lt/a;->a()J

    .line 395
    .line 396
    .line 397
    move-result-wide v10

    .line 398
    iget-boolean p1, p0, Lt/J;->l:Z

    .line 399
    .line 400
    if-eqz p1, :cond_15

    .line 401
    .line 402
    cmp-long p1, v10, v3

    .line 403
    .line 404
    if-gtz p1, :cond_16

    .line 405
    .line 406
    :cond_15
    cmp-long p1, v8, v10

    .line 407
    .line 408
    if-gez p1, :cond_17

    .line 409
    .line 410
    :cond_16
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 411
    .line 412
    .line 413
    move-result-wide v2

    .line 414
    const-string p1, "compose:lazy:prefetch:measure"

    .line 415
    .line 416
    invoke-static {p1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    :try_start_5
    invoke-virtual {p0, v6, v7}, Lt/J;->e(J)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 420
    .line 421
    .line 422
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 423
    .line 424
    .line 425
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 426
    .line 427
    .line 428
    move-result-wide v6

    .line 429
    sub-long/2addr v6, v2

    .line 430
    iget-wide v2, v5, Lt/K;->b:J

    .line 431
    .line 432
    invoke-static {v5, v6, v7, v2, v3}, Lt/K;->a(Lt/K;JJ)J

    .line 433
    .line 434
    .line 435
    move-result-wide v2

    .line 436
    iput-wide v2, v5, Lt/K;->b:J

    .line 437
    .line 438
    goto :goto_c

    .line 439
    :catchall_3
    move-exception p1

    .line 440
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 441
    .line 442
    .line 443
    throw p1

    .line 444
    :cond_17
    return v2

    .line 445
    :cond_18
    :goto_c
    return v1
.end method

.method public final c()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lt/J;->i:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lt/J;->m:LF0/n;

    .line 6
    .line 7
    iget-object v0, v0, LF0/n;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lt/r;

    .line 10
    .line 11
    iget-object v0, v0, Lt/r;->b:LC/v;

    .line 12
    .line 13
    invoke-virtual {v0}, LC/v;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ls/h;

    .line 18
    .line 19
    invoke-virtual {v0}, Ls/h;->c()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget v1, p0, Lt/J;->d:I

    .line 24
    .line 25
    if-ltz v1, :cond_0

    .line 26
    .line 27
    if-ge v1, v0, :cond_0

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :goto_0
    return v0
.end method

.method public final cancel()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lt/J;->i:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lt/J;->i:Z

    .line 7
    .line 8
    iget-object v0, p0, Lt/J;->g:Lo0/T;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Lo0/T;->a()V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lt/J;->g:Lo0/T;

    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final d()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lt/J;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lt/J;->g:Lo0/T;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lt/J;->m:LF0/n;

    .line 12
    .line 13
    iget-object v1, v0, LF0/n;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Lt/r;

    .line 16
    .line 17
    iget-object v1, v1, Lt/r;->b:LC/v;

    .line 18
    .line 19
    invoke-virtual {v1}, LC/v;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ls/h;

    .line 24
    .line 25
    iget v2, p0, Lt/J;->d:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ls/h;->d(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v1, v2}, Ls/h;->b(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    iget-object v1, v0, LF0/n;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Lt/r;

    .line 37
    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-virtual {v1, v3, v2, v4}, Lt/r;->a(Ljava/lang/Object;ILjava/lang/Object;)Lkotlin/jvm/functions/Function2;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget-object v0, v0, LF0/n;->a:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Lo0/V;

    .line 46
    .line 47
    invoke-virtual {v0}, Lo0/V;->a()Lo0/A;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0, v3, v1}, Lo0/A;->g(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lo0/T;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lt/J;->g:Lo0/T;

    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 59
    .line 60
    const-string v1, "Request was already composed!"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 67
    .line 68
    const-string v1, "Callers should check whether the request is still valid before calling performComposition()"

    .line 69
    .line 70
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v0
.end method

.method public final e(J)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lt/J;->i:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-boolean v0, p0, Lt/J;->h:Z

    .line 6
    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lt/J;->h:Z

    .line 11
    .line 12
    iget-object v0, p0, Lt/J;->g:Lo0/T;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-interface {v0}, Lo0/T;->d()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    :goto_0
    if-ge v2, v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v0, p1, p2, v2}, Lo0/T;->b(JI)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void

    .line 30
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 31
    .line 32
    const-string p2, "performComposition() must be called before performMeasure()"

    .line 33
    .line 34
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    const-string p2, "Request was already measured!"

    .line 41
    .line 42
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1

    .line 46
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 47
    .line 48
    const-string p2, "Callers should check whether the request is still valid before calling performMeasure()"

    .line 49
    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "HandleAndRequestImpl { index = "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lt/J;->d:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", constraints = "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-wide v1, p0, Lt/J;->e:J

    .line 19
    .line 20
    invoke-static {v1, v2}, LL0/a;->k(J)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, ", isComposed = "

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lt/J;->g:Lo0/T;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v1, 0x0

    .line 39
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v1, ", isMeasured = "

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    iget-boolean v1, p0, Lt/J;->h:Z

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v1, ", isCanceled = "

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-boolean v1, p0, Lt/J;->i:Z

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v1, " }"

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    return-object v0
.end method
