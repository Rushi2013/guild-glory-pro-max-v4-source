.class public final LP/h;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LX/t;Landroidx/compose/ui/focus/b;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LP/h;->e:I

    .line 1
    iput-object p1, p0, LP/h;->g:Ljava/lang/Object;

    iput-object p2, p0, LP/h;->f:Ljava/lang/Object;

    check-cast p3, LD1/j;

    iput-object p3, p0, LP/h;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LP/h;->e:I

    iput-object p1, p0, LP/h;->g:Ljava/lang/Object;

    iput-object p2, p0, LP/h;->f:Ljava/lang/Object;

    iput-object p3, p0, LP/h;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;Ls/m;ZLG/c0;)V
    .locals 0

    const/16 p3, 0xb

    iput p3, p0, LP/h;->e:I

    .line 3
    iput-object p1, p0, LP/h;->g:Ljava/lang/Object;

    iput-object p2, p0, LP/h;->f:Ljava/lang/Object;

    iput-object p4, p0, LP/h;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget v0, p0, LP/h;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, LP/h;->h:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, LD1/t;

    .line 11
    .line 12
    iget-object v0, v0, LD1/t;->d:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, LF0/E;

    .line 15
    .line 16
    iget-object v1, p0, LP/h;->g:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Ly/s;

    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ly/s;->p(Ljava/util/List;)LF0/y;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1, p1}, LF0/E;->a(LF0/y;LF0/y;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, LP/h;->f:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Lw/r;

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Lw/r;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 38
    .line 39
    return-object p1

    .line 40
    :pswitch_0
    check-cast p1, Lb0/d;

    .line 41
    .line 42
    iget-object v0, p0, LP/h;->g:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lw/Q;

    .line 45
    .line 46
    invoke-virtual {v0}, Lw/Q;->d()Lw/p0;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    if-eqz v1, :cond_12

    .line 51
    .line 52
    invoke-interface {p1}, Lb0/d;->S()LF0/n;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, LF0/n;->h()LZ/p;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object v2, v0, Lw/Q;->x:LG/j0;

    .line 61
    .line 62
    invoke-virtual {v2}, LG/j0;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Lz0/F;

    .line 67
    .line 68
    iget-wide v2, v2, Lz0/F;->a:J

    .line 69
    .line 70
    iget-object v4, v0, Lw/Q;->y:LG/j0;

    .line 71
    .line 72
    invoke-virtual {v4}, LG/j0;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    check-cast v4, Lz0/F;

    .line 77
    .line 78
    iget-wide v4, v4, Lz0/F;->a:J

    .line 79
    .line 80
    iget-wide v6, v0, Lw/Q;->w:J

    .line 81
    .line 82
    invoke-static {v2, v3}, Lz0/F;->b(J)Z

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    iget-object v9, p0, LP/h;->h:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v9, LD/N;

    .line 89
    .line 90
    iget-object v1, v1, Lw/p0;->a:Lz0/D;

    .line 91
    .line 92
    iget-object v10, v1, Lz0/D;->a:Lz0/C;

    .line 93
    .line 94
    iget-object v0, v0, Lw/Q;->v:LZ/g;

    .line 95
    .line 96
    if-nez v8, :cond_1

    .line 97
    .line 98
    invoke-virtual {v0, v6, v7}, LZ/g;->e(J)V

    .line 99
    .line 100
    .line 101
    invoke-static {v2, v3}, Lz0/F;->e(J)I

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    invoke-virtual {v9, v4}, LD/N;->a(I)I

    .line 106
    .line 107
    .line 108
    invoke-static {v2, v3}, Lz0/F;->d(J)I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    invoke-virtual {v9, v2}, LD/N;->a(I)I

    .line 113
    .line 114
    .line 115
    if-eq v4, v2, :cond_5

    .line 116
    .line 117
    invoke-virtual {v1, v4, v2}, Lz0/D;->j(II)LZ/i;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-interface {p1, v2, v0}, LZ/p;->d(LZ/I;LZ/g;)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_1
    invoke-static {v4, v5}, Lz0/F;->b(J)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-nez v2, :cond_4

    .line 130
    .line 131
    iget-object v2, v10, Lz0/C;->b:Lz0/G;

    .line 132
    .line 133
    invoke-virtual {v2}, Lz0/G;->b()J

    .line 134
    .line 135
    .line 136
    move-result-wide v2

    .line 137
    new-instance v6, LZ/t;

    .line 138
    .line 139
    invoke-direct {v6, v2, v3}, LZ/t;-><init>(J)V

    .line 140
    .line 141
    .line 142
    const-wide/16 v7, 0x10

    .line 143
    .line 144
    cmp-long v2, v2, v7

    .line 145
    .line 146
    if-nez v2, :cond_2

    .line 147
    .line 148
    const/4 v6, 0x0

    .line 149
    :cond_2
    if-eqz v6, :cond_3

    .line 150
    .line 151
    iget-wide v2, v6, LZ/t;->a:J

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_3
    sget-wide v2, LZ/t;->b:J

    .line 155
    .line 156
    :goto_0
    invoke-static {v2, v3}, LZ/t;->d(J)F

    .line 157
    .line 158
    .line 159
    move-result v6

    .line 160
    const v7, 0x3e4ccccd    # 0.2f

    .line 161
    .line 162
    .line 163
    mul-float/2addr v6, v7

    .line 164
    invoke-static {v6, v2, v3}, LZ/t;->b(FJ)J

    .line 165
    .line 166
    .line 167
    move-result-wide v2

    .line 168
    invoke-virtual {v0, v2, v3}, LZ/g;->e(J)V

    .line 169
    .line 170
    .line 171
    invoke-static {v4, v5}, Lz0/F;->e(J)I

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    invoke-virtual {v9, v2}, LD/N;->a(I)I

    .line 176
    .line 177
    .line 178
    invoke-static {v4, v5}, Lz0/F;->d(J)I

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    invoke-virtual {v9, v3}, LD/N;->a(I)I

    .line 183
    .line 184
    .line 185
    if-eq v2, v3, :cond_5

    .line 186
    .line 187
    invoke-virtual {v1, v2, v3}, Lz0/D;->j(II)LZ/i;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-interface {p1, v2, v0}, LZ/p;->d(LZ/I;LZ/g;)V

    .line 192
    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_4
    iget-object v2, p0, LP/h;->f:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v2, LF0/y;

    .line 198
    .line 199
    iget-wide v2, v2, LF0/y;->b:J

    .line 200
    .line 201
    invoke-static {v2, v3}, Lz0/F;->b(J)Z

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    if-nez v4, :cond_5

    .line 206
    .line 207
    invoke-virtual {v0, v6, v7}, LZ/g;->e(J)V

    .line 208
    .line 209
    .line 210
    invoke-static {v2, v3}, Lz0/F;->e(J)I

    .line 211
    .line 212
    .line 213
    move-result v4

    .line 214
    invoke-virtual {v9, v4}, LD/N;->a(I)I

    .line 215
    .line 216
    .line 217
    invoke-static {v2, v3}, Lz0/F;->d(J)I

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    invoke-virtual {v9, v2}, LD/N;->a(I)I

    .line 222
    .line 223
    .line 224
    if-eq v4, v2, :cond_5

    .line 225
    .line 226
    invoke-virtual {v1, v4, v2}, Lz0/D;->j(II)LZ/i;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    invoke-interface {p1, v2, v0}, LZ/p;->d(LZ/I;LZ/g;)V

    .line 231
    .line 232
    .line 233
    :cond_5
    :goto_1
    iget-wide v2, v1, Lz0/D;->c:J

    .line 234
    .line 235
    const/16 v0, 0x20

    .line 236
    .line 237
    shr-long v4, v2, v0

    .line 238
    .line 239
    long-to-int v4, v4

    .line 240
    int-to-float v4, v4

    .line 241
    iget-object v1, v1, Lz0/D;->b:Lz0/m;

    .line 242
    .line 243
    iget v5, v1, Lz0/m;->d:F

    .line 244
    .line 245
    cmpg-float v4, v4, v5

    .line 246
    .line 247
    const/4 v5, 0x1

    .line 248
    const/4 v6, 0x0

    .line 249
    const-wide v7, 0xffffffffL

    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    if-gez v4, :cond_6

    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_6
    iget-boolean v4, v1, Lz0/m;->c:Z

    .line 258
    .line 259
    if-nez v4, :cond_8

    .line 260
    .line 261
    and-long v11, v2, v7

    .line 262
    .line 263
    long-to-int v4, v11

    .line 264
    int-to-float v4, v4

    .line 265
    iget v9, v1, Lz0/m;->e:F

    .line 266
    .line 267
    cmpg-float v4, v4, v9

    .line 268
    .line 269
    if-gez v4, :cond_7

    .line 270
    .line 271
    goto :goto_2

    .line 272
    :cond_7
    move v4, v6

    .line 273
    goto :goto_3

    .line 274
    :cond_8
    :goto_2
    move v4, v5

    .line 275
    :goto_3
    if-eqz v4, :cond_9

    .line 276
    .line 277
    iget v4, v10, Lz0/C;->f:I

    .line 278
    .line 279
    const/4 v9, 0x3

    .line 280
    invoke-static {v4, v9}, Li0/c;->p(II)Z

    .line 281
    .line 282
    .line 283
    move-result v4

    .line 284
    if-nez v4, :cond_9

    .line 285
    .line 286
    move v9, v5

    .line 287
    goto :goto_4

    .line 288
    :cond_9
    move v9, v6

    .line 289
    :goto_4
    if-eqz v9, :cond_a

    .line 290
    .line 291
    shr-long v4, v2, v0

    .line 292
    .line 293
    long-to-int v0, v4

    .line 294
    int-to-float v0, v0

    .line 295
    and-long/2addr v2, v7

    .line 296
    long-to-int v2, v2

    .line 297
    int-to-float v2, v2

    .line 298
    const-wide/16 v3, 0x0

    .line 299
    .line 300
    invoke-static {v0, v2}, LY/d;->E(FF)J

    .line 301
    .line 302
    .line 303
    move-result-wide v5

    .line 304
    invoke-static {v3, v4, v5, v6}, LY/f;->d(JJ)LY/e;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    invoke-interface {p1}, LZ/p;->h()V

    .line 309
    .line 310
    .line 311
    invoke-static {p1, v0}, LZ/p;->l(LZ/p;LY/e;)V

    .line 312
    .line 313
    .line 314
    :cond_a
    iget-object v0, v10, Lz0/C;->b:Lz0/G;

    .line 315
    .line 316
    iget-object v0, v0, Lz0/G;->a:Lz0/z;

    .line 317
    .line 318
    iget-object v2, v0, Lz0/z;->m:LK0/h;

    .line 319
    .line 320
    iget-object v3, v0, Lz0/z;->a:LK0/k;

    .line 321
    .line 322
    if-nez v2, :cond_b

    .line 323
    .line 324
    sget-object v2, LK0/h;->b:LK0/h;

    .line 325
    .line 326
    :cond_b
    move-object v7, v2

    .line 327
    iget-object v2, v0, Lz0/z;->n:LZ/N;

    .line 328
    .line 329
    if-nez v2, :cond_c

    .line 330
    .line 331
    sget-object v2, LZ/N;->d:LZ/N;

    .line 332
    .line 333
    :cond_c
    move-object v6, v2

    .line 334
    iget-object v0, v0, Lz0/z;->o:Lb0/c;

    .line 335
    .line 336
    if-nez v0, :cond_d

    .line 337
    .line 338
    sget-object v0, Lb0/f;->b:Lb0/f;

    .line 339
    .line 340
    :cond_d
    move-object v8, v0

    .line 341
    :try_start_0
    invoke-interface {v3}, LK0/k;->c()LZ/J;

    .line 342
    .line 343
    .line 344
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 345
    sget-object v0, LK0/j;->a:LK0/j;

    .line 346
    .line 347
    if-eqz v4, :cond_f

    .line 348
    .line 349
    if-eq v3, v0, :cond_e

    .line 350
    .line 351
    :try_start_1
    invoke-interface {v3}, LK0/k;->a()F

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    :goto_5
    move v5, v0

    .line 356
    goto :goto_6

    .line 357
    :catchall_0
    move-exception v0

    .line 358
    goto :goto_a

    .line 359
    :cond_e
    const/high16 v0, 0x3f800000    # 1.0f

    .line 360
    .line 361
    goto :goto_5

    .line 362
    :goto_6
    move-object v2, v1

    .line 363
    move-object v3, p1

    .line 364
    invoke-static/range {v2 .. v8}, Lz0/m;->h(Lz0/m;LZ/p;LZ/J;FLZ/N;LK0/h;Lb0/c;)V

    .line 365
    .line 366
    .line 367
    goto :goto_9

    .line 368
    :cond_f
    if-eq v3, v0, :cond_10

    .line 369
    .line 370
    invoke-interface {v3}, LK0/k;->b()J

    .line 371
    .line 372
    .line 373
    move-result-wide v2

    .line 374
    :goto_7
    move-wide v4, v2

    .line 375
    goto :goto_8

    .line 376
    :cond_10
    sget-wide v2, LZ/t;->b:J

    .line 377
    .line 378
    goto :goto_7

    .line 379
    :goto_8
    move-object v2, v1

    .line 380
    move-object v3, p1

    .line 381
    invoke-static/range {v2 .. v8}, Lz0/m;->g(Lz0/m;LZ/p;JLZ/N;LK0/h;Lb0/c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 382
    .line 383
    .line 384
    :goto_9
    if-eqz v9, :cond_12

    .line 385
    .line 386
    invoke-interface {p1}, LZ/p;->b()V

    .line 387
    .line 388
    .line 389
    goto :goto_b

    .line 390
    :goto_a
    if-eqz v9, :cond_11

    .line 391
    .line 392
    invoke-interface {p1}, LZ/p;->b()V

    .line 393
    .line 394
    .line 395
    :cond_11
    throw v0

    .line 396
    :cond_12
    :goto_b
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 397
    .line 398
    return-object p1

    .line 399
    :pswitch_1
    check-cast p1, LF0/y;

    .line 400
    .line 401
    iget-object v0, p0, LP/h;->f:Ljava/lang/Object;

    .line 402
    .line 403
    check-cast v0, LG/c0;

    .line 404
    .line 405
    invoke-interface {v0, p1}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    iget-object v0, p0, LP/h;->h:Ljava/lang/Object;

    .line 409
    .line 410
    check-cast v0, LG/c0;

    .line 411
    .line 412
    invoke-interface {v0}, LG/S0;->getValue()Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    check-cast v1, Ljava/lang/String;

    .line 417
    .line 418
    iget-object v2, p1, LF0/y;->a:Lz0/f;

    .line 419
    .line 420
    iget-object v2, v2, Lz0/f;->a:Ljava/lang/String;

    .line 421
    .line 422
    invoke-static {v1, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    move-result v1

    .line 426
    iget-object p1, p1, LF0/y;->a:Lz0/f;

    .line 427
    .line 428
    iget-object v2, p1, Lz0/f;->a:Ljava/lang/String;

    .line 429
    .line 430
    invoke-interface {v0, v2}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 431
    .line 432
    .line 433
    if-nez v1, :cond_13

    .line 434
    .line 435
    iget-object v0, p0, LP/h;->g:Ljava/lang/Object;

    .line 436
    .line 437
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 438
    .line 439
    iget-object p1, p1, Lz0/f;->a:Ljava/lang/String;

    .line 440
    .line 441
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    :cond_13
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 445
    .line 446
    return-object p1

    .line 447
    :pswitch_2
    check-cast p1, Lo0/L;

    .line 448
    .line 449
    iget-object v0, p0, LP/h;->g:Ljava/lang/Object;

    .line 450
    .line 451
    check-cast v0, Ljava/util/ArrayList;

    .line 452
    .line 453
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 454
    .line 455
    .line 456
    move-result v1

    .line 457
    const/4 v2, 0x0

    .line 458
    :goto_c
    iget-object v3, p0, LP/h;->f:Ljava/lang/Object;

    .line 459
    .line 460
    check-cast v3, Ls/m;

    .line 461
    .line 462
    if-ge v2, v1, :cond_15

    .line 463
    .line 464
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v4

    .line 468
    check-cast v4, Ls/m;

    .line 469
    .line 470
    if-eq v4, v3, :cond_14

    .line 471
    .line 472
    invoke-virtual {v4, p1}, Ls/m;->b(Lo0/L;)V

    .line 473
    .line 474
    .line 475
    :cond_14
    add-int/lit8 v2, v2, 0x1

    .line 476
    .line 477
    goto :goto_c

    .line 478
    :cond_15
    if-eqz v3, :cond_16

    .line 479
    .line 480
    invoke-virtual {v3, p1}, Ls/m;->b(Lo0/L;)V

    .line 481
    .line 482
    .line 483
    :cond_16
    iget-object p1, p0, LP/h;->h:Ljava/lang/Object;

    .line 484
    .line 485
    check-cast p1, LG/c0;

    .line 486
    .line 487
    invoke-interface {p1}, LG/S0;->getValue()Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 491
    .line 492
    return-object p1

    .line 493
    :pswitch_3
    check-cast p1, Lo0/L;

    .line 494
    .line 495
    iget-object v0, p0, LP/h;->h:Ljava/lang/Object;

    .line 496
    .line 497
    check-cast v0, Lr/I;

    .line 498
    .line 499
    iget-object v1, v0, Lr/I;->q:Lr/H;

    .line 500
    .line 501
    iget-object v2, p0, LP/h;->f:Ljava/lang/Object;

    .line 502
    .line 503
    check-cast v2, Lo0/G;

    .line 504
    .line 505
    invoke-interface {v2}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 506
    .line 507
    .line 508
    move-result-object v3

    .line 509
    invoke-virtual {v1, v3}, Lr/H;->b(LL0/k;)F

    .line 510
    .line 511
    .line 512
    move-result v1

    .line 513
    invoke-interface {v2, v1}, LL0/b;->k(F)I

    .line 514
    .line 515
    .line 516
    move-result v1

    .line 517
    iget-object v0, v0, Lr/I;->q:Lr/H;

    .line 518
    .line 519
    invoke-virtual {v0}, Lr/H;->d()F

    .line 520
    .line 521
    .line 522
    move-result v0

    .line 523
    invoke-interface {v2, v0}, LL0/b;->k(F)I

    .line 524
    .line 525
    .line 526
    move-result v0

    .line 527
    iget-object v2, p0, LP/h;->g:Ljava/lang/Object;

    .line 528
    .line 529
    check-cast v2, Lo0/M;

    .line 530
    .line 531
    invoke-static {p1, v2, v1, v0}, Lo0/L;->d(Lo0/L;Lo0/M;II)V

    .line 532
    .line 533
    .line 534
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 535
    .line 536
    return-object p1

    .line 537
    :pswitch_4
    check-cast p1, Lo0/L;

    .line 538
    .line 539
    iget-object v0, p0, LP/h;->g:Ljava/lang/Object;

    .line 540
    .line 541
    check-cast v0, Lr/G;

    .line 542
    .line 543
    iget-boolean v1, v0, Lr/G;->u:Z

    .line 544
    .line 545
    iget-object v2, p0, LP/h;->h:Ljava/lang/Object;

    .line 546
    .line 547
    check-cast v2, Lo0/G;

    .line 548
    .line 549
    iget-object v3, p0, LP/h;->f:Ljava/lang/Object;

    .line 550
    .line 551
    check-cast v3, Lo0/M;

    .line 552
    .line 553
    if-eqz v1, :cond_17

    .line 554
    .line 555
    iget v1, v0, Lr/G;->q:F

    .line 556
    .line 557
    invoke-interface {v2, v1}, LL0/b;->k(F)I

    .line 558
    .line 559
    .line 560
    move-result v1

    .line 561
    iget v0, v0, Lr/G;->r:F

    .line 562
    .line 563
    invoke-interface {v2, v0}, LL0/b;->k(F)I

    .line 564
    .line 565
    .line 566
    move-result v0

    .line 567
    invoke-static {p1, v3, v1, v0}, Lo0/L;->f(Lo0/L;Lo0/M;II)V

    .line 568
    .line 569
    .line 570
    goto :goto_d

    .line 571
    :cond_17
    iget v1, v0, Lr/G;->q:F

    .line 572
    .line 573
    invoke-interface {v2, v1}, LL0/b;->k(F)I

    .line 574
    .line 575
    .line 576
    move-result v1

    .line 577
    iget v0, v0, Lr/G;->r:F

    .line 578
    .line 579
    invoke-interface {v2, v0}, LL0/b;->k(F)I

    .line 580
    .line 581
    .line 582
    move-result v0

    .line 583
    invoke-static {p1, v3, v1, v0}, Lo0/L;->d(Lo0/L;Lo0/M;II)V

    .line 584
    .line 585
    .line 586
    :goto_d
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 587
    .line 588
    return-object p1

    .line 589
    :pswitch_5
    check-cast p1, Ljava/lang/Number;

    .line 590
    .line 591
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 592
    .line 593
    .line 594
    move-result p1

    .line 595
    iget-object v0, p0, LP/h;->g:Ljava/lang/Object;

    .line 596
    .line 597
    check-cast v0, Lp/k;

    .line 598
    .line 599
    iget-boolean v1, v0, Lp/k;->s:Z

    .line 600
    .line 601
    if-eqz v1, :cond_18

    .line 602
    .line 603
    const/high16 v1, 0x3f800000    # 1.0f

    .line 604
    .line 605
    goto :goto_e

    .line 606
    :cond_18
    const/high16 v1, -0x40800000    # -1.0f

    .line 607
    .line 608
    :goto_e
    mul-float v2, v1, p1

    .line 609
    .line 610
    iget-object v0, v0, Lp/k;->r:Lp/u0;

    .line 611
    .line 612
    invoke-virtual {v0, v2}, Lp/u0;->g(F)J

    .line 613
    .line 614
    .line 615
    move-result-wide v2

    .line 616
    invoke-virtual {v0, v2, v3}, Lp/u0;->d(J)J

    .line 617
    .line 618
    .line 619
    move-result-wide v2

    .line 620
    iget-object v4, p0, LP/h;->h:Ljava/lang/Object;

    .line 621
    .line 622
    check-cast v4, Lp/r0;

    .line 623
    .line 624
    iget-object v4, v4, Lp/r0;->a:Lp/u0;

    .line 625
    .line 626
    iget-object v5, v4, Lp/u0;->h:Lp/U;

    .line 627
    .line 628
    const/4 v6, 0x1

    .line 629
    invoke-static {v4, v5, v2, v3, v6}, Lp/u0;->a(Lp/u0;Lp/U;JI)J

    .line 630
    .line 631
    .line 632
    move-result-wide v2

    .line 633
    invoke-virtual {v0, v2, v3}, Lp/u0;->d(J)J

    .line 634
    .line 635
    .line 636
    move-result-wide v2

    .line 637
    invoke-virtual {v0, v2, v3}, Lp/u0;->f(J)F

    .line 638
    .line 639
    .line 640
    move-result v0

    .line 641
    mul-float/2addr v0, v1

    .line 642
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 643
    .line 644
    .line 645
    move-result v1

    .line 646
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 647
    .line 648
    .line 649
    move-result v2

    .line 650
    cmpg-float v1, v1, v2

    .line 651
    .line 652
    if-gez v1, :cond_19

    .line 653
    .line 654
    new-instance v1, Ljava/lang/StringBuilder;

    .line 655
    .line 656
    const-string v2, "Scroll animation cancelled because scroll was not consumed ("

    .line 657
    .line 658
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 659
    .line 660
    .line 661
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 662
    .line 663
    .line 664
    const-string v0, " < "

    .line 665
    .line 666
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 667
    .line 668
    .line 669
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 670
    .line 671
    .line 672
    const/16 p1, 0x29

    .line 673
    .line 674
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 675
    .line 676
    .line 677
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object p1

    .line 681
    iget-object v0, p0, LP/h;->f:Ljava/lang/Object;

    .line 682
    .line 683
    check-cast v0, LM1/U;

    .line 684
    .line 685
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 686
    .line 687
    invoke-direct {v1, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 688
    .line 689
    .line 690
    const/4 p1, 0x0

    .line 691
    invoke-virtual {v1, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 692
    .line 693
    .line 694
    invoke-interface {v0, v1}, LM1/U;->a(Ljava/util/concurrent/CancellationException;)V

    .line 695
    .line 696
    .line 697
    :cond_19
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 698
    .line 699
    return-object p1

    .line 700
    :pswitch_6
    check-cast p1, Ll/u;

    .line 701
    .line 702
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 703
    .line 704
    .line 705
    move-result p1

    .line 706
    const/4 v0, 0x0

    .line 707
    iget-object v1, p0, LP/h;->h:Ljava/lang/Object;

    .line 708
    .line 709
    check-cast v1, Ll/E;

    .line 710
    .line 711
    if-eqz p1, :cond_1c

    .line 712
    .line 713
    const/4 v2, 0x1

    .line 714
    if-eq p1, v2, :cond_1b

    .line 715
    .line 716
    const/4 v2, 0x2

    .line 717
    if-ne p1, v2, :cond_1a

    .line 718
    .line 719
    iget-object p1, v1, Ll/E;->a:Ll/L;

    .line 720
    .line 721
    goto :goto_f

    .line 722
    :cond_1a
    new-instance p1, LM1/o;

    .line 723
    .line 724
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 725
    .line 726
    .line 727
    throw p1

    .line 728
    :cond_1b
    iget-object p1, p0, LP/h;->g:Ljava/lang/Object;

    .line 729
    .line 730
    move-object v0, p1

    .line 731
    check-cast v0, LZ/T;

    .line 732
    .line 733
    goto :goto_f

    .line 734
    :cond_1c
    iget-object p1, v1, Ll/E;->a:Ll/L;

    .line 735
    .line 736
    :goto_f
    if-eqz v0, :cond_1d

    .line 737
    .line 738
    iget-wide v0, v0, LZ/T;->a:J

    .line 739
    .line 740
    goto :goto_10

    .line 741
    :cond_1d
    sget-wide v0, LZ/T;->b:J

    .line 742
    .line 743
    :goto_10
    new-instance p1, LZ/T;

    .line 744
    .line 745
    invoke-direct {p1, v0, v1}, LZ/T;-><init>(J)V

    .line 746
    .line 747
    .line 748
    return-object p1

    .line 749
    :pswitch_7
    check-cast p1, LZ/L;

    .line 750
    .line 751
    const/high16 v0, 0x3f800000    # 1.0f

    .line 752
    .line 753
    iget-object v1, p0, LP/h;->g:Ljava/lang/Object;

    .line 754
    .line 755
    check-cast v1, Lm/Z;

    .line 756
    .line 757
    if-eqz v1, :cond_1e

    .line 758
    .line 759
    invoke-virtual {v1}, Lm/Z;->getValue()Ljava/lang/Object;

    .line 760
    .line 761
    .line 762
    move-result-object v1

    .line 763
    check-cast v1, Ljava/lang/Number;

    .line 764
    .line 765
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 766
    .line 767
    .line 768
    move-result v1

    .line 769
    goto :goto_11

    .line 770
    :cond_1e
    move v1, v0

    .line 771
    :goto_11
    invoke-virtual {p1, v1}, LZ/L;->a(F)V

    .line 772
    .line 773
    .line 774
    iget-object v1, p0, LP/h;->f:Ljava/lang/Object;

    .line 775
    .line 776
    check-cast v1, Lm/Z;

    .line 777
    .line 778
    if-eqz v1, :cond_1f

    .line 779
    .line 780
    invoke-virtual {v1}, Lm/Z;->getValue()Ljava/lang/Object;

    .line 781
    .line 782
    .line 783
    move-result-object v2

    .line 784
    check-cast v2, Ljava/lang/Number;

    .line 785
    .line 786
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 787
    .line 788
    .line 789
    move-result v2

    .line 790
    goto :goto_12

    .line 791
    :cond_1f
    move v2, v0

    .line 792
    :goto_12
    invoke-virtual {p1, v2}, LZ/L;->e(F)V

    .line 793
    .line 794
    .line 795
    if-eqz v1, :cond_20

    .line 796
    .line 797
    invoke-virtual {v1}, Lm/Z;->getValue()Ljava/lang/Object;

    .line 798
    .line 799
    .line 800
    move-result-object v0

    .line 801
    check-cast v0, Ljava/lang/Number;

    .line 802
    .line 803
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 804
    .line 805
    .line 806
    move-result v0

    .line 807
    :cond_20
    invoke-virtual {p1, v0}, LZ/L;->f(F)V

    .line 808
    .line 809
    .line 810
    iget-object v0, p0, LP/h;->h:Ljava/lang/Object;

    .line 811
    .line 812
    check-cast v0, Lm/Z;

    .line 813
    .line 814
    if-eqz v0, :cond_21

    .line 815
    .line 816
    invoke-virtual {v0}, Lm/Z;->getValue()Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    move-result-object v0

    .line 820
    check-cast v0, LZ/T;

    .line 821
    .line 822
    iget-wide v0, v0, LZ/T;->a:J

    .line 823
    .line 824
    goto :goto_13

    .line 825
    :cond_21
    sget-wide v0, LZ/T;->b:J

    .line 826
    .line 827
    :goto_13
    invoke-virtual {p1, v0, v1}, LZ/L;->m(J)V

    .line 828
    .line 829
    .line 830
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 831
    .line 832
    return-object p1

    .line 833
    :pswitch_8
    check-cast p1, LG/I;

    .line 834
    .line 835
    new-instance p1, LP/g;

    .line 836
    .line 837
    iget-object v0, p0, LP/h;->g:Ljava/lang/Object;

    .line 838
    .line 839
    check-cast v0, LQ/s;

    .line 840
    .line 841
    iget-object v1, p0, LP/h;->f:Ljava/lang/Object;

    .line 842
    .line 843
    iget-object v2, p0, LP/h;->h:Ljava/lang/Object;

    .line 844
    .line 845
    check-cast v2, Ll/m;

    .line 846
    .line 847
    invoke-direct {p1, v0, v1, v2}, LP/g;-><init>(LQ/s;Ljava/lang/Object;Ll/m;)V

    .line 848
    .line 849
    .line 850
    return-object p1

    .line 851
    :pswitch_9
    check-cast p1, LG/I;

    .line 852
    .line 853
    iget-object p1, p0, LP/h;->g:Ljava/lang/Object;

    .line 854
    .line 855
    check-cast p1, Lb/F;

    .line 856
    .line 857
    iget-object v0, p0, LP/h;->f:Ljava/lang/Object;

    .line 858
    .line 859
    check-cast v0, Landroidx/lifecycle/u;

    .line 860
    .line 861
    iget-object v1, p0, LP/h;->h:Ljava/lang/Object;

    .line 862
    .line 863
    check-cast v1, Lc/e;

    .line 864
    .line 865
    invoke-virtual {p1, v0, v1}, Lb/F;->a(Landroidx/lifecycle/u;Lb/x;)V

    .line 866
    .line 867
    .line 868
    new-instance p1, LO0/a;

    .line 869
    .line 870
    const/4 v0, 0x3

    .line 871
    invoke-direct {p1, v0, v1}, LO0/a;-><init>(ILjava/lang/Object;)V

    .line 872
    .line 873
    .line 874
    return-object p1

    .line 875
    :pswitch_a
    check-cast p1, LX/t;

    .line 876
    .line 877
    iget-object v0, p0, LP/h;->g:Ljava/lang/Object;

    .line 878
    .line 879
    check-cast v0, LX/t;

    .line 880
    .line 881
    invoke-static {p1, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 882
    .line 883
    .line 884
    move-result v0

    .line 885
    if-eqz v0, :cond_22

    .line 886
    .line 887
    const/4 p1, 0x0

    .line 888
    goto :goto_14

    .line 889
    :cond_22
    iget-object v0, p0, LP/h;->f:Ljava/lang/Object;

    .line 890
    .line 891
    check-cast v0, Landroidx/compose/ui/focus/b;

    .line 892
    .line 893
    iget-object v0, v0, Landroidx/compose/ui/focus/b;->f:LX/t;

    .line 894
    .line 895
    invoke-static {p1, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 896
    .line 897
    .line 898
    move-result v0

    .line 899
    if-nez v0, :cond_23

    .line 900
    .line 901
    iget-object v0, p0, LP/h;->h:Ljava/lang/Object;

    .line 902
    .line 903
    check-cast v0, LD1/j;

    .line 904
    .line 905
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 906
    .line 907
    .line 908
    move-result-object p1

    .line 909
    check-cast p1, Ljava/lang/Boolean;

    .line 910
    .line 911
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 912
    .line 913
    .line 914
    move-result p1

    .line 915
    :goto_14
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 916
    .line 917
    .line 918
    move-result-object p1

    .line 919
    return-object p1

    .line 920
    :cond_23
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 921
    .line 922
    const-string v0, "Focus search landed at the root."

    .line 923
    .line 924
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 925
    .line 926
    .line 927
    throw p1

    .line 928
    :pswitch_b
    check-cast p1, Lq0/p0;

    .line 929
    .line 930
    move-object v0, p1

    .line 931
    check-cast v0, LV/f;

    .line 932
    .line 933
    iget-object v1, p0, LP/h;->f:Ljava/lang/Object;

    .line 934
    .line 935
    check-cast v1, LV/f;

    .line 936
    .line 937
    invoke-static {v1}, Lq0/f;->u(Lq0/l;)Lq0/f0;

    .line 938
    .line 939
    .line 940
    move-result-object v1

    .line 941
    check-cast v1, Lr0/w;

    .line 942
    .line 943
    invoke-virtual {v1}, Lr0/w;->getDragAndDropManager()LV/b;

    .line 944
    .line 945
    .line 946
    move-result-object v1

    .line 947
    check-cast v1, Lr0/r0;

    .line 948
    .line 949
    iget-object v1, v1, Lr0/r0;->b:Lj/g;

    .line 950
    .line 951
    invoke-virtual {v1, v0}, Lj/g;->contains(Ljava/lang/Object;)Z

    .line 952
    .line 953
    .line 954
    move-result v1

    .line 955
    if-eqz v1, :cond_24

    .line 956
    .line 957
    iget-object v1, p0, LP/h;->h:Ljava/lang/Object;

    .line 958
    .line 959
    check-cast v1, LA/Z;

    .line 960
    .line 961
    iget-object v1, v1, LA/Z;->e:Ljava/lang/Object;

    .line 962
    .line 963
    check-cast v1, Landroid/view/DragEvent;

    .line 964
    .line 965
    invoke-virtual {v1}, Landroid/view/DragEvent;->getX()F

    .line 966
    .line 967
    .line 968
    move-result v2

    .line 969
    invoke-virtual {v1}, Landroid/view/DragEvent;->getY()F

    .line 970
    .line 971
    .line 972
    move-result v1

    .line 973
    invoke-static {v2, v1}, LY/d;->z(FF)J

    .line 974
    .line 975
    .line 976
    move-result-wide v1

    .line 977
    invoke-static {v0, v1, v2}, La/a;->h(LV/f;J)Z

    .line 978
    .line 979
    .line 980
    move-result v0

    .line 981
    if-eqz v0, :cond_24

    .line 982
    .line 983
    iget-object v0, p0, LP/h;->g:Ljava/lang/Object;

    .line 984
    .line 985
    check-cast v0, LD1/t;

    .line 986
    .line 987
    iput-object p1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 988
    .line 989
    sget-object p1, Lq0/o0;->f:Lq0/o0;

    .line 990
    .line 991
    goto :goto_15

    .line 992
    :cond_24
    sget-object p1, Lq0/o0;->d:Lq0/o0;

    .line 993
    .line 994
    :goto_15
    return-object p1

    .line 995
    :pswitch_c
    check-cast p1, Ljava/lang/Throwable;

    .line 996
    .line 997
    const/4 p1, 0x0

    .line 998
    iget-object v0, p0, LP/h;->g:Ljava/lang/Object;

    .line 999
    .line 1000
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 1001
    .line 1002
    iget-object v1, p0, LP/h;->f:Ljava/lang/Object;

    .line 1003
    .line 1004
    invoke-static {v0, v1, p1}, LR1/a;->a(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LM1/o;)LM1/o;

    .line 1005
    .line 1006
    .line 1007
    move-result-object p1

    .line 1008
    if-eqz p1, :cond_25

    .line 1009
    .line 1010
    iget-object v0, p0, LP/h;->h:Ljava/lang/Object;

    .line 1011
    .line 1012
    check-cast v0, Lv1/i;

    .line 1013
    .line 1014
    invoke-static {p1, v0}, LM1/x;->k(Ljava/lang/Throwable;Lv1/i;)V

    .line 1015
    .line 1016
    .line 1017
    :cond_25
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 1018
    .line 1019
    return-object p1

    .line 1020
    :pswitch_d
    check-cast p1, LG/I;

    .line 1021
    .line 1022
    iget-object p1, p0, LP/h;->g:Ljava/lang/Object;

    .line 1023
    .line 1024
    check-cast p1, LP/i;

    .line 1025
    .line 1026
    iget-object v0, p1, LP/i;->b:Ljava/util/LinkedHashMap;

    .line 1027
    .line 1028
    iget-object v1, p0, LP/h;->f:Ljava/lang/Object;

    .line 1029
    .line 1030
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1031
    .line 1032
    .line 1033
    move-result v0

    .line 1034
    if-nez v0, :cond_26

    .line 1035
    .line 1036
    iget-object v0, p1, LP/i;->a:Ljava/util/Map;

    .line 1037
    .line 1038
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1039
    .line 1040
    .line 1041
    iget-object v0, p1, LP/i;->b:Ljava/util/LinkedHashMap;

    .line 1042
    .line 1043
    iget-object v2, p0, LP/h;->h:Ljava/lang/Object;

    .line 1044
    .line 1045
    check-cast v2, LP/f;

    .line 1046
    .line 1047
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1048
    .line 1049
    .line 1050
    new-instance v0, LP/g;

    .line 1051
    .line 1052
    invoke-direct {v0, v2, p1, v1}, LP/g;-><init>(LP/f;LP/i;Ljava/lang/Object;)V

    .line 1053
    .line 1054
    .line 1055
    return-object v0

    .line 1056
    :cond_26
    new-instance p1, Ljava/lang/StringBuilder;

    .line 1057
    .line 1058
    const-string v0, "Key "

    .line 1059
    .line 1060
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1064
    .line 1065
    .line 1066
    const-string v0, " was used multiple times "

    .line 1067
    .line 1068
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1069
    .line 1070
    .line 1071
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1072
    .line 1073
    .line 1074
    move-result-object p1

    .line 1075
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1076
    .line 1077
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1078
    .line 1079
    .line 1080
    move-result-object p1

    .line 1081
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1082
    .line 1083
    .line 1084
    throw v0

    .line 1085
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
