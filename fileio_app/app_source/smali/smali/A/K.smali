.class public final LA/K;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LA/K;->e:I

    iput-object p2, p0, LA/K;->f:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x7

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x1

    .line 9
    iget v7, v1, LA/K;->e:I

    .line 10
    .line 11
    packed-switch v7, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    new-instance v0, Lt/I;

    .line 15
    .line 16
    sget-object v2, Ls1/u;->d:Ls1/u;

    .line 17
    .line 18
    iget-object v3, v1, LA/K;->f:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v3, LP/k;

    .line 21
    .line 22
    invoke-direct {v0, v3, v2}, Lt/I;-><init>(LP/k;Ljava/util/Map;)V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :pswitch_0
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lr0/Y;

    .line 29
    .line 30
    iput-object v4, v0, Lr0/Y;->b:Landroid/view/ActionMode;

    .line 31
    .line 32
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 33
    .line 34
    return-object v0

    .line 35
    :pswitch_1
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Lr0/X;

    .line 38
    .line 39
    iget-object v0, v0, Lr0/X;->f:LM1/w;

    .line 40
    .line 41
    invoke-static {v0, v4}, LM1/x;->b(LM1/w;Ljava/util/concurrent/CancellationException;)V

    .line 42
    .line 43
    .line 44
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 45
    .line 46
    return-object v0

    .line 47
    :pswitch_2
    sget-object v0, Lq0/Z;->H:LZ/L;

    .line 48
    .line 49
    iget-object v2, v1, LA/K;->f:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 52
    .line 53
    invoke-interface {v2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    iget-object v2, v0, LZ/L;->r:LZ/O;

    .line 57
    .line 58
    iget-wide v3, v0, LZ/L;->u:J

    .line 59
    .line 60
    iget-object v5, v0, LZ/L;->w:LL0/k;

    .line 61
    .line 62
    iget-object v6, v0, LZ/L;->v:LL0/b;

    .line 63
    .line 64
    invoke-interface {v2, v3, v4, v5, v6}, LZ/O;->b(JLL0/k;LL0/b;)LZ/H;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    iput-object v2, v0, LZ/L;->x:LZ/H;

    .line 69
    .line 70
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 71
    .line 72
    return-object v0

    .line 73
    :pswitch_3
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, Lq0/Z;

    .line 76
    .line 77
    iget-object v0, v0, Lq0/Z;->q:Lq0/Z;

    .line 78
    .line 79
    if-eqz v0, :cond_0

    .line 80
    .line 81
    invoke-virtual {v0}, Lq0/Z;->O0()V

    .line 82
    .line 83
    .line 84
    :cond_0
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 85
    .line 86
    return-object v0

    .line 87
    :pswitch_4
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v0, Lq0/K;

    .line 90
    .line 91
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    iget-wide v3, v0, Lq0/K;->t:J

    .line 96
    .line 97
    invoke-interface {v2, v3, v4}, Lo0/D;->a(J)Lo0/M;

    .line 98
    .line 99
    .line 100
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 101
    .line 102
    return-object v0

    .line 103
    :pswitch_5
    iget-object v3, v1, LA/K;->f:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v3, Lq0/J;

    .line 106
    .line 107
    iget-object v4, v3, Lq0/J;->H:Lq0/K;

    .line 108
    .line 109
    iput v5, v4, Lq0/K;->k:I

    .line 110
    .line 111
    iget-object v4, v4, Lq0/K;->a:Lq0/D;

    .line 112
    .line 113
    invoke-virtual {v4}, Lq0/D;->v()LI/d;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    iget v7, v4, LI/d;->f:I

    .line 118
    .line 119
    const v8, 0x7fffffff

    .line 120
    .line 121
    .line 122
    if-lez v7, :cond_3

    .line 123
    .line 124
    iget-object v4, v4, LI/d;->d:[Ljava/lang/Object;

    .line 125
    .line 126
    move v9, v5

    .line 127
    :cond_1
    aget-object v10, v4, v9

    .line 128
    .line 129
    check-cast v10, Lq0/D;

    .line 130
    .line 131
    iget-object v10, v10, Lq0/D;->z:Lq0/K;

    .line 132
    .line 133
    iget-object v10, v10, Lq0/K;->r:Lq0/J;

    .line 134
    .line 135
    iget v11, v10, Lq0/J;->k:I

    .line 136
    .line 137
    iput v11, v10, Lq0/J;->j:I

    .line 138
    .line 139
    iput v8, v10, Lq0/J;->k:I

    .line 140
    .line 141
    iput-boolean v5, v10, Lq0/J;->u:Z

    .line 142
    .line 143
    iget v11, v10, Lq0/J;->n:I

    .line 144
    .line 145
    if-ne v11, v2, :cond_2

    .line 146
    .line 147
    iput v0, v10, Lq0/J;->n:I

    .line 148
    .line 149
    :cond_2
    add-int/2addr v9, v6

    .line 150
    if-lt v9, v7, :cond_1

    .line 151
    .line 152
    :cond_3
    iget-object v0, v3, Lq0/J;->H:Lq0/K;

    .line 153
    .line 154
    iget-object v2, v0, Lq0/K;->a:Lq0/D;

    .line 155
    .line 156
    invoke-virtual {v2}, Lq0/D;->v()LI/d;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    iget v4, v2, LI/d;->f:I

    .line 161
    .line 162
    if-lez v4, :cond_5

    .line 163
    .line 164
    iget-object v2, v2, LI/d;->d:[Ljava/lang/Object;

    .line 165
    .line 166
    move v7, v5

    .line 167
    :cond_4
    aget-object v9, v2, v7

    .line 168
    .line 169
    check-cast v9, Lq0/D;

    .line 170
    .line 171
    iget-object v9, v9, Lq0/D;->z:Lq0/K;

    .line 172
    .line 173
    iget-object v9, v9, Lq0/K;->r:Lq0/J;

    .line 174
    .line 175
    iget-object v9, v9, Lq0/J;->v:Lq0/E;

    .line 176
    .line 177
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    add-int/2addr v7, v6

    .line 181
    if-lt v7, v4, :cond_4

    .line 182
    .line 183
    :cond_5
    invoke-virtual {v3}, Lq0/J;->O()Lq0/t;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-virtual {v2}, Lq0/Z;->r0()Lo0/F;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-interface {v2}, Lo0/F;->j()V

    .line 192
    .line 193
    .line 194
    iget-object v0, v0, Lq0/K;->a:Lq0/D;

    .line 195
    .line 196
    invoke-virtual {v0}, Lq0/D;->v()LI/d;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    iget v3, v2, LI/d;->f:I

    .line 201
    .line 202
    if-lez v3, :cond_8

    .line 203
    .line 204
    iget-object v2, v2, LI/d;->d:[Ljava/lang/Object;

    .line 205
    .line 206
    move v4, v5

    .line 207
    :cond_6
    aget-object v7, v2, v4

    .line 208
    .line 209
    check-cast v7, Lq0/D;

    .line 210
    .line 211
    iget-object v9, v7, Lq0/D;->z:Lq0/K;

    .line 212
    .line 213
    iget-object v9, v9, Lq0/K;->r:Lq0/J;

    .line 214
    .line 215
    iget v9, v9, Lq0/J;->j:I

    .line 216
    .line 217
    invoke-virtual {v7}, Lq0/D;->t()I

    .line 218
    .line 219
    .line 220
    move-result v10

    .line 221
    if-eq v9, v10, :cond_7

    .line 222
    .line 223
    invoke-virtual {v0}, Lq0/D;->K()V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v0}, Lq0/D;->y()V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v7}, Lq0/D;->t()I

    .line 230
    .line 231
    .line 232
    move-result v9

    .line 233
    if-ne v9, v8, :cond_7

    .line 234
    .line 235
    iget-object v7, v7, Lq0/D;->z:Lq0/K;

    .line 236
    .line 237
    iget-object v7, v7, Lq0/K;->r:Lq0/J;

    .line 238
    .line 239
    invoke-virtual {v7}, Lq0/J;->m0()V

    .line 240
    .line 241
    .line 242
    :cond_7
    add-int/2addr v4, v6

    .line 243
    if-lt v4, v3, :cond_6

    .line 244
    .line 245
    :cond_8
    invoke-virtual {v0}, Lq0/D;->v()LI/d;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    iget v2, v0, LI/d;->f:I

    .line 250
    .line 251
    if-lez v2, :cond_a

    .line 252
    .line 253
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 254
    .line 255
    move v3, v5

    .line 256
    :cond_9
    aget-object v4, v0, v3

    .line 257
    .line 258
    check-cast v4, Lq0/D;

    .line 259
    .line 260
    iget-object v4, v4, Lq0/D;->z:Lq0/K;

    .line 261
    .line 262
    iget-object v4, v4, Lq0/K;->r:Lq0/J;

    .line 263
    .line 264
    iget-object v4, v4, Lq0/J;->v:Lq0/E;

    .line 265
    .line 266
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 267
    .line 268
    .line 269
    iput-boolean v5, v4, Lq0/E;->c:Z

    .line 270
    .line 271
    add-int/2addr v3, v6

    .line 272
    if-lt v3, v2, :cond_9

    .line 273
    .line 274
    :cond_a
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 275
    .line 276
    return-object v0

    .line 277
    :pswitch_6
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 278
    .line 279
    check-cast v0, Lq0/D;

    .line 280
    .line 281
    iget-object v0, v0, Lq0/D;->z:Lq0/K;

    .line 282
    .line 283
    iget-object v2, v0, Lq0/K;->r:Lq0/J;

    .line 284
    .line 285
    iput-boolean v6, v2, Lq0/J;->x:Z

    .line 286
    .line 287
    iget-object v0, v0, Lq0/K;->s:Lq0/I;

    .line 288
    .line 289
    if-eqz v0, :cond_b

    .line 290
    .line 291
    iput-boolean v6, v0, Lq0/I;->u:Z

    .line 292
    .line 293
    :cond_b
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 294
    .line 295
    return-object v0

    .line 296
    :pswitch_7
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 297
    .line 298
    check-cast v0, Lp0/d;

    .line 299
    .line 300
    iput-boolean v5, v0, Lp0/d;->f:Z

    .line 301
    .line 302
    new-instance v2, Ljava/util/HashSet;

    .line 303
    .line 304
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 305
    .line 306
    .line 307
    iget-object v3, v0, Lp0/d;->d:LI/d;

    .line 308
    .line 309
    iget v4, v3, LI/d;->f:I

    .line 310
    .line 311
    iget-object v7, v0, Lp0/d;->e:LI/d;

    .line 312
    .line 313
    if-lez v4, :cond_e

    .line 314
    .line 315
    iget-object v8, v3, LI/d;->d:[Ljava/lang/Object;

    .line 316
    .line 317
    move v9, v5

    .line 318
    :cond_c
    aget-object v10, v8, v9

    .line 319
    .line 320
    check-cast v10, Lq0/D;

    .line 321
    .line 322
    iget-object v11, v7, LI/d;->d:[Ljava/lang/Object;

    .line 323
    .line 324
    aget-object v11, v11, v9

    .line 325
    .line 326
    check-cast v11, Lp0/h;

    .line 327
    .line 328
    iget-object v10, v10, Lq0/D;->y:LG/t;

    .line 329
    .line 330
    iget-object v10, v10, LG/t;->f:Ljava/lang/Object;

    .line 331
    .line 332
    check-cast v10, LS/p;

    .line 333
    .line 334
    iget-boolean v12, v10, LS/p;->p:Z

    .line 335
    .line 336
    if-eqz v12, :cond_d

    .line 337
    .line 338
    invoke-static {v10, v11, v2}, Lp0/d;->b(LS/p;Lp0/h;Ljava/util/HashSet;)V

    .line 339
    .line 340
    .line 341
    :cond_d
    add-int/2addr v9, v6

    .line 342
    if-lt v9, v4, :cond_c

    .line 343
    .line 344
    :cond_e
    invoke-virtual {v3}, LI/d;->g()V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v7}, LI/d;->g()V

    .line 348
    .line 349
    .line 350
    iget-object v3, v0, Lp0/d;->b:LI/d;

    .line 351
    .line 352
    iget v4, v3, LI/d;->f:I

    .line 353
    .line 354
    iget-object v0, v0, Lp0/d;->c:LI/d;

    .line 355
    .line 356
    if-lez v4, :cond_11

    .line 357
    .line 358
    iget-object v7, v3, LI/d;->d:[Ljava/lang/Object;

    .line 359
    .line 360
    :cond_f
    aget-object v8, v7, v5

    .line 361
    .line 362
    check-cast v8, Lq0/c;

    .line 363
    .line 364
    iget-object v9, v0, LI/d;->d:[Ljava/lang/Object;

    .line 365
    .line 366
    aget-object v9, v9, v5

    .line 367
    .line 368
    check-cast v9, Lp0/h;

    .line 369
    .line 370
    iget-boolean v10, v8, LS/p;->p:Z

    .line 371
    .line 372
    if-eqz v10, :cond_10

    .line 373
    .line 374
    invoke-static {v8, v9, v2}, Lp0/d;->b(LS/p;Lp0/h;Ljava/util/HashSet;)V

    .line 375
    .line 376
    .line 377
    :cond_10
    add-int/2addr v5, v6

    .line 378
    if-lt v5, v4, :cond_f

    .line 379
    .line 380
    :cond_11
    invoke-virtual {v3}, LI/d;->g()V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v0}, LI/d;->g()V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 391
    .line 392
    .line 393
    move-result v2

    .line 394
    if-eqz v2, :cond_12

    .line 395
    .line 396
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v2

    .line 400
    check-cast v2, Lq0/c;

    .line 401
    .line 402
    invoke-virtual {v2}, Lq0/c;->y0()V

    .line 403
    .line 404
    .line 405
    goto :goto_0

    .line 406
    :cond_12
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 407
    .line 408
    return-object v0

    .line 409
    :pswitch_8
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 410
    .line 411
    check-cast v0, Lo0/V;

    .line 412
    .line 413
    invoke-virtual {v0}, Lo0/V;->a()Lo0/A;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    iget-object v2, v0, Lo0/A;->d:Lq0/D;

    .line 418
    .line 419
    invoke-virtual {v2}, Lq0/D;->p()Ljava/util/List;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    check-cast v4, LI/a;

    .line 424
    .line 425
    iget-object v4, v4, LI/a;->d:LI/d;

    .line 426
    .line 427
    iget v4, v4, LI/d;->f:I

    .line 428
    .line 429
    iget v7, v0, Lo0/A;->q:I

    .line 430
    .line 431
    if-eq v7, v4, :cond_14

    .line 432
    .line 433
    iget-object v0, v0, Lo0/A;->i:Ljava/util/HashMap;

    .line 434
    .line 435
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 444
    .line 445
    .line 446
    move-result v4

    .line 447
    if-eqz v4, :cond_13

    .line 448
    .line 449
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v4

    .line 453
    check-cast v4, Ljava/util/Map$Entry;

    .line 454
    .line 455
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v4

    .line 459
    check-cast v4, Lo0/s;

    .line 460
    .line 461
    iput-boolean v6, v4, Lo0/s;->d:Z

    .line 462
    .line 463
    goto :goto_1

    .line 464
    :cond_13
    iget-object v0, v2, Lq0/D;->z:Lq0/K;

    .line 465
    .line 466
    iget-boolean v0, v0, Lq0/K;->d:Z

    .line 467
    .line 468
    if-nez v0, :cond_14

    .line 469
    .line 470
    invoke-static {v2, v5, v3}, Lq0/D;->R(Lq0/D;ZI)V

    .line 471
    .line 472
    .line 473
    :cond_14
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 474
    .line 475
    return-object v0

    .line 476
    :pswitch_9
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 477
    .line 478
    check-cast v0, Ln/E;

    .line 479
    .line 480
    iget-object v2, v0, LS/p;->d:LS/p;

    .line 481
    .line 482
    move-object v7, v4

    .line 483
    :goto_2
    sget-object v8, LX/i;->j:LX/i;

    .line 484
    .line 485
    const/16 v9, 0x10

    .line 486
    .line 487
    if-eqz v2, :cond_1d

    .line 488
    .line 489
    instance-of v10, v2, LX/t;

    .line 490
    .line 491
    if-eqz v10, :cond_16

    .line 492
    .line 493
    check-cast v2, LX/t;

    .line 494
    .line 495
    invoke-virtual {v2}, LX/t;->w0()LX/l;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    iget-boolean v0, v0, LX/l;->a:Z

    .line 500
    .line 501
    if-eqz v0, :cond_15

    .line 502
    .line 503
    invoke-static {v2}, LX/d;->B(LX/t;)Z

    .line 504
    .line 505
    .line 506
    move-result v0

    .line 507
    :goto_3
    move v5, v0

    .line 508
    goto/16 :goto_b

    .line 509
    .line 510
    :cond_15
    invoke-static {v2, v3, v8}, LX/d;->i(LX/t;ILkotlin/jvm/functions/Function1;)Z

    .line 511
    .line 512
    .line 513
    move-result v0

    .line 514
    goto :goto_3

    .line 515
    :cond_16
    iget v8, v2, LS/p;->f:I

    .line 516
    .line 517
    and-int/lit16 v8, v8, 0x400

    .line 518
    .line 519
    if-eqz v8, :cond_1c

    .line 520
    .line 521
    instance-of v8, v2, Lq0/m;

    .line 522
    .line 523
    if-eqz v8, :cond_1c

    .line 524
    .line 525
    move-object v8, v2

    .line 526
    check-cast v8, Lq0/m;

    .line 527
    .line 528
    iget-object v8, v8, Lq0/m;->r:LS/p;

    .line 529
    .line 530
    move v10, v5

    .line 531
    :goto_4
    if-eqz v8, :cond_1b

    .line 532
    .line 533
    iget v11, v8, LS/p;->f:I

    .line 534
    .line 535
    and-int/lit16 v11, v11, 0x400

    .line 536
    .line 537
    if-eqz v11, :cond_1a

    .line 538
    .line 539
    add-int/2addr v10, v6

    .line 540
    if-ne v10, v6, :cond_17

    .line 541
    .line 542
    move-object v2, v8

    .line 543
    goto :goto_5

    .line 544
    :cond_17
    if-nez v7, :cond_18

    .line 545
    .line 546
    new-instance v7, LI/d;

    .line 547
    .line 548
    new-array v11, v9, [LS/p;

    .line 549
    .line 550
    invoke-direct {v7, v11}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 551
    .line 552
    .line 553
    :cond_18
    if-eqz v2, :cond_19

    .line 554
    .line 555
    invoke-virtual {v7, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 556
    .line 557
    .line 558
    move-object v2, v4

    .line 559
    :cond_19
    invoke-virtual {v7, v8}, LI/d;->b(Ljava/lang/Object;)V

    .line 560
    .line 561
    .line 562
    :cond_1a
    :goto_5
    iget-object v8, v8, LS/p;->i:LS/p;

    .line 563
    .line 564
    goto :goto_4

    .line 565
    :cond_1b
    if-ne v10, v6, :cond_1c

    .line 566
    .line 567
    goto :goto_2

    .line 568
    :cond_1c
    invoke-static {v7}, Lq0/f;->f(LI/d;)LS/p;

    .line 569
    .line 570
    .line 571
    move-result-object v2

    .line 572
    goto :goto_2

    .line 573
    :cond_1d
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 574
    .line 575
    iget-boolean v2, v0, LS/p;->p:Z

    .line 576
    .line 577
    if-eqz v2, :cond_2b

    .line 578
    .line 579
    new-instance v2, LI/d;

    .line 580
    .line 581
    new-array v7, v9, [LS/p;

    .line 582
    .line 583
    invoke-direct {v2, v7}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 584
    .line 585
    .line 586
    iget-object v7, v0, LS/p;->i:LS/p;

    .line 587
    .line 588
    if-nez v7, :cond_1e

    .line 589
    .line 590
    invoke-static {v2, v0}, Lq0/f;->b(LI/d;LS/p;)V

    .line 591
    .line 592
    .line 593
    goto :goto_6

    .line 594
    :cond_1e
    invoke-virtual {v2, v7}, LI/d;->b(Ljava/lang/Object;)V

    .line 595
    .line 596
    .line 597
    :cond_1f
    :goto_6
    invoke-virtual {v2}, LI/d;->l()Z

    .line 598
    .line 599
    .line 600
    move-result v0

    .line 601
    if-eqz v0, :cond_2a

    .line 602
    .line 603
    iget v0, v2, LI/d;->f:I

    .line 604
    .line 605
    sub-int/2addr v0, v6

    .line 606
    invoke-virtual {v2, v0}, LI/d;->n(I)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v0

    .line 610
    check-cast v0, LS/p;

    .line 611
    .line 612
    iget v7, v0, LS/p;->g:I

    .line 613
    .line 614
    and-int/lit16 v7, v7, 0x400

    .line 615
    .line 616
    if-nez v7, :cond_20

    .line 617
    .line 618
    invoke-static {v2, v0}, Lq0/f;->b(LI/d;LS/p;)V

    .line 619
    .line 620
    .line 621
    goto :goto_6

    .line 622
    :cond_20
    :goto_7
    if-eqz v0, :cond_1f

    .line 623
    .line 624
    iget v7, v0, LS/p;->f:I

    .line 625
    .line 626
    and-int/lit16 v7, v7, 0x400

    .line 627
    .line 628
    if-eqz v7, :cond_29

    .line 629
    .line 630
    move-object v7, v4

    .line 631
    :goto_8
    if-eqz v0, :cond_1f

    .line 632
    .line 633
    instance-of v10, v0, LX/t;

    .line 634
    .line 635
    if-eqz v10, :cond_22

    .line 636
    .line 637
    check-cast v0, LX/t;

    .line 638
    .line 639
    invoke-virtual {v0}, LX/t;->w0()LX/l;

    .line 640
    .line 641
    .line 642
    move-result-object v2

    .line 643
    iget-boolean v2, v2, LX/l;->a:Z

    .line 644
    .line 645
    if-eqz v2, :cond_21

    .line 646
    .line 647
    invoke-static {v0}, LX/d;->B(LX/t;)Z

    .line 648
    .line 649
    .line 650
    move-result v0

    .line 651
    goto/16 :goto_3

    .line 652
    .line 653
    :cond_21
    invoke-static {v0, v3, v8}, LX/d;->i(LX/t;ILkotlin/jvm/functions/Function1;)Z

    .line 654
    .line 655
    .line 656
    move-result v0

    .line 657
    goto/16 :goto_3

    .line 658
    .line 659
    :cond_22
    iget v10, v0, LS/p;->f:I

    .line 660
    .line 661
    and-int/lit16 v10, v10, 0x400

    .line 662
    .line 663
    if-eqz v10, :cond_28

    .line 664
    .line 665
    instance-of v10, v0, Lq0/m;

    .line 666
    .line 667
    if-eqz v10, :cond_28

    .line 668
    .line 669
    move-object v10, v0

    .line 670
    check-cast v10, Lq0/m;

    .line 671
    .line 672
    iget-object v10, v10, Lq0/m;->r:LS/p;

    .line 673
    .line 674
    move v11, v5

    .line 675
    :goto_9
    if-eqz v10, :cond_27

    .line 676
    .line 677
    iget v12, v10, LS/p;->f:I

    .line 678
    .line 679
    and-int/lit16 v12, v12, 0x400

    .line 680
    .line 681
    if-eqz v12, :cond_26

    .line 682
    .line 683
    add-int/2addr v11, v6

    .line 684
    if-ne v11, v6, :cond_23

    .line 685
    .line 686
    move-object v0, v10

    .line 687
    goto :goto_a

    .line 688
    :cond_23
    if-nez v7, :cond_24

    .line 689
    .line 690
    new-instance v7, LI/d;

    .line 691
    .line 692
    new-array v12, v9, [LS/p;

    .line 693
    .line 694
    invoke-direct {v7, v12}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 695
    .line 696
    .line 697
    :cond_24
    if-eqz v0, :cond_25

    .line 698
    .line 699
    invoke-virtual {v7, v0}, LI/d;->b(Ljava/lang/Object;)V

    .line 700
    .line 701
    .line 702
    move-object v0, v4

    .line 703
    :cond_25
    invoke-virtual {v7, v10}, LI/d;->b(Ljava/lang/Object;)V

    .line 704
    .line 705
    .line 706
    :cond_26
    :goto_a
    iget-object v10, v10, LS/p;->i:LS/p;

    .line 707
    .line 708
    goto :goto_9

    .line 709
    :cond_27
    if-ne v11, v6, :cond_28

    .line 710
    .line 711
    goto :goto_8

    .line 712
    :cond_28
    invoke-static {v7}, Lq0/f;->f(LI/d;)LS/p;

    .line 713
    .line 714
    .line 715
    move-result-object v0

    .line 716
    goto :goto_8

    .line 717
    :cond_29
    iget-object v0, v0, LS/p;->i:LS/p;

    .line 718
    .line 719
    goto :goto_7

    .line 720
    :cond_2a
    :goto_b
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 721
    .line 722
    .line 723
    move-result-object v0

    .line 724
    return-object v0

    .line 725
    :cond_2b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 726
    .line 727
    const-string v2, "visitChildren called on an unattached node"

    .line 728
    .line 729
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 730
    .line 731
    .line 732
    throw v0

    .line 733
    :pswitch_a
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 734
    .line 735
    check-cast v0, Ln/s;

    .line 736
    .line 737
    iget-object v0, v0, Ln/s;->x:Lkotlin/jvm/functions/Function0;

    .line 738
    .line 739
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 740
    .line 741
    .line 742
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 743
    .line 744
    return-object v0

    .line 745
    :pswitch_b
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 746
    .line 747
    check-cast v0, LM1/w;

    .line 748
    .line 749
    invoke-interface {v0}, LM1/w;->n()Lv1/i;

    .line 750
    .line 751
    .line 752
    move-result-object v0

    .line 753
    invoke-static {v0}, Lm/e;->h(Lv1/i;)F

    .line 754
    .line 755
    .line 756
    move-result v0

    .line 757
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 758
    .line 759
    .line 760
    move-result-object v0

    .line 761
    return-object v0

    .line 762
    :pswitch_c
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 763
    .line 764
    check-cast v0, Lj0/e;

    .line 765
    .line 766
    invoke-virtual {v0}, Lj0/e;->w0()LM1/w;

    .line 767
    .line 768
    .line 769
    move-result-object v0

    .line 770
    return-object v0

    .line 771
    :pswitch_d
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 772
    .line 773
    check-cast v0, LF0/n;

    .line 774
    .line 775
    iget-object v0, v0, LF0/n;->c:Ljava/lang/Object;

    .line 776
    .line 777
    check-cast v0, LM1/w;

    .line 778
    .line 779
    return-object v0

    .line 780
    :pswitch_e
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 781
    .line 782
    check-cast v0, Lf0/A;

    .line 783
    .line 784
    iget v2, v0, Lf0/A;->j:I

    .line 785
    .line 786
    iget-object v0, v0, Lf0/A;->g:LG/g0;

    .line 787
    .line 788
    invoke-virtual {v0}, LG/g0;->g()I

    .line 789
    .line 790
    .line 791
    move-result v3

    .line 792
    if-ne v2, v3, :cond_2c

    .line 793
    .line 794
    invoke-virtual {v0}, LG/g0;->g()I

    .line 795
    .line 796
    .line 797
    move-result v2

    .line 798
    add-int/2addr v2, v6

    .line 799
    invoke-virtual {v0, v2}, LG/g0;->h(I)V

    .line 800
    .line 801
    .line 802
    :cond_2c
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 803
    .line 804
    return-object v0

    .line 805
    :pswitch_f
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 806
    .line 807
    check-cast v0, Lb/p;

    .line 808
    .line 809
    invoke-static {v0}, Landroidx/lifecycle/J;->f(Landroidx/lifecycle/U;)Landroidx/lifecycle/L;

    .line 810
    .line 811
    .line 812
    move-result-object v0

    .line 813
    return-object v0

    .line 814
    :pswitch_10
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 815
    .line 816
    check-cast v0, LW/b;

    .line 817
    .line 818
    iget-object v2, v0, LW/b;->s:LW/i;

    .line 819
    .line 820
    if-nez v2, :cond_2d

    .line 821
    .line 822
    new-instance v2, LW/i;

    .line 823
    .line 824
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 825
    .line 826
    .line 827
    iput-object v2, v0, LW/b;->s:LW/i;

    .line 828
    .line 829
    :cond_2d
    iget-object v3, v2, LW/i;->b:LZ/A;

    .line 830
    .line 831
    if-nez v3, :cond_2e

    .line 832
    .line 833
    invoke-static {v0}, Lq0/f;->u(Lq0/l;)Lq0/f0;

    .line 834
    .line 835
    .line 836
    move-result-object v0

    .line 837
    check-cast v0, Lr0/w;

    .line 838
    .line 839
    invoke-virtual {v0}, Lr0/w;->getGraphicsContext()LZ/A;

    .line 840
    .line 841
    .line 842
    move-result-object v0

    .line 843
    invoke-virtual {v2}, LW/i;->c()V

    .line 844
    .line 845
    .line 846
    iput-object v0, v2, LW/i;->b:LZ/A;

    .line 847
    .line 848
    :cond_2e
    return-object v2

    .line 849
    :goto_c
    :pswitch_11
    iget-object v4, v1, LA/K;->f:Ljava/lang/Object;

    .line 850
    .line 851
    check-cast v4, LQ/v;

    .line 852
    .line 853
    iget-object v7, v4, LQ/v;->f:LI/d;

    .line 854
    .line 855
    monitor-enter v7

    .line 856
    :try_start_0
    iget-boolean v8, v4, LQ/v;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 857
    .line 858
    if-nez v8, :cond_36

    .line 859
    .line 860
    :try_start_1
    iput-boolean v6, v4, LQ/v;->c:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 861
    .line 862
    :try_start_2
    iget-object v8, v4, LQ/v;->f:LI/d;

    .line 863
    .line 864
    iget v9, v8, LI/d;->f:I

    .line 865
    .line 866
    if-lez v9, :cond_35

    .line 867
    .line 868
    iget-object v8, v8, LI/d;->d:[Ljava/lang/Object;

    .line 869
    .line 870
    move v10, v5

    .line 871
    :goto_d
    aget-object v11, v8, v10

    .line 872
    .line 873
    check-cast v11, LQ/u;

    .line 874
    .line 875
    iget-object v12, v11, LQ/u;->g:Lj/C;

    .line 876
    .line 877
    iget-object v13, v12, Lj/C;->b:[Ljava/lang/Object;

    .line 878
    .line 879
    iget-object v14, v12, Lj/C;->a:[J

    .line 880
    .line 881
    array-length v15, v14

    .line 882
    sub-int/2addr v15, v2

    .line 883
    if-ltz v15, :cond_32

    .line 884
    .line 885
    move v2, v5

    .line 886
    :goto_e
    aget-wide v5, v14, v2

    .line 887
    .line 888
    not-long v0, v5

    .line 889
    shl-long/2addr v0, v3

    .line 890
    and-long/2addr v0, v5

    .line 891
    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    and-long v0, v0, v17

    .line 897
    .line 898
    cmp-long v0, v0, v17

    .line 899
    .line 900
    if-eqz v0, :cond_31

    .line 901
    .line 902
    sub-int v0, v2, v15

    .line 903
    .line 904
    not-int v0, v0

    .line 905
    ushr-int/lit8 v0, v0, 0x1f

    .line 906
    .line 907
    const/16 v1, 0x8

    .line 908
    .line 909
    rsub-int/lit8 v0, v0, 0x8

    .line 910
    .line 911
    const/4 v3, 0x0

    .line 912
    :goto_f
    if-ge v3, v0, :cond_30

    .line 913
    .line 914
    const-wide/16 v18, 0xff

    .line 915
    .line 916
    and-long v18, v5, v18

    .line 917
    .line 918
    const-wide/16 v20, 0x80

    .line 919
    .line 920
    cmp-long v18, v18, v20

    .line 921
    .line 922
    if-gez v18, :cond_2f

    .line 923
    .line 924
    const/16 v16, 0x3

    .line 925
    .line 926
    shl-int/lit8 v18, v2, 0x3

    .line 927
    .line 928
    add-int v18, v18, v3

    .line 929
    .line 930
    aget-object v1, v13, v18

    .line 931
    .line 932
    move-object/from16 v18, v8

    .line 933
    .line 934
    iget-object v8, v11, LQ/u;->a:Lkotlin/jvm/functions/Function1;

    .line 935
    .line 936
    invoke-interface {v8, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 937
    .line 938
    .line 939
    const/16 v1, 0x8

    .line 940
    .line 941
    goto :goto_10

    .line 942
    :cond_2f
    move-object/from16 v18, v8

    .line 943
    .line 944
    const/16 v16, 0x3

    .line 945
    .line 946
    :goto_10
    shr-long/2addr v5, v1

    .line 947
    const/4 v8, 0x1

    .line 948
    add-int/2addr v3, v8

    .line 949
    move-object/from16 v8, v18

    .line 950
    .line 951
    goto :goto_f

    .line 952
    :cond_30
    move-object/from16 v18, v8

    .line 953
    .line 954
    const/4 v8, 0x1

    .line 955
    const/16 v16, 0x3

    .line 956
    .line 957
    if-ne v0, v1, :cond_33

    .line 958
    .line 959
    goto :goto_11

    .line 960
    :cond_31
    move-object/from16 v18, v8

    .line 961
    .line 962
    const/4 v8, 0x1

    .line 963
    const/16 v16, 0x3

    .line 964
    .line 965
    :goto_11
    if-eq v2, v15, :cond_33

    .line 966
    .line 967
    add-int/2addr v2, v8

    .line 968
    const/4 v3, 0x7

    .line 969
    move-object/from16 v1, p0

    .line 970
    .line 971
    move/from16 v0, v16

    .line 972
    .line 973
    move-object/from16 v8, v18

    .line 974
    .line 975
    goto :goto_e

    .line 976
    :cond_32
    move/from16 v16, v0

    .line 977
    .line 978
    move-object/from16 v18, v8

    .line 979
    .line 980
    move v8, v6

    .line 981
    :cond_33
    invoke-virtual {v12}, Lj/C;->b()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 982
    .line 983
    .line 984
    add-int/2addr v10, v8

    .line 985
    if-lt v10, v9, :cond_34

    .line 986
    .line 987
    const/4 v1, 0x0

    .line 988
    goto :goto_13

    .line 989
    :cond_34
    const/4 v2, 0x2

    .line 990
    const/4 v3, 0x7

    .line 991
    move-object/from16 v1, p0

    .line 992
    .line 993
    move/from16 v0, v16

    .line 994
    .line 995
    move-object/from16 v8, v18

    .line 996
    .line 997
    const/4 v5, 0x0

    .line 998
    const/4 v6, 0x1

    .line 999
    goto/16 :goto_d

    .line 1000
    .line 1001
    :goto_12
    const/4 v1, 0x0

    .line 1002
    goto :goto_15

    .line 1003
    :catchall_0
    move-exception v0

    .line 1004
    goto :goto_12

    .line 1005
    :cond_35
    move/from16 v16, v0

    .line 1006
    .line 1007
    move v1, v5

    .line 1008
    :goto_13
    :try_start_3
    iput-boolean v1, v4, LQ/v;->c:Z

    .line 1009
    .line 1010
    goto :goto_16

    .line 1011
    :goto_14
    move-object/from16 v1, p0

    .line 1012
    .line 1013
    goto :goto_17

    .line 1014
    :goto_15
    iput-boolean v1, v4, LQ/v;->c:Z

    .line 1015
    .line 1016
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 1017
    :catchall_1
    move-exception v0

    .line 1018
    goto :goto_14

    .line 1019
    :cond_36
    move/from16 v16, v0

    .line 1020
    .line 1021
    :goto_16
    monitor-exit v7

    .line 1022
    move-object/from16 v1, p0

    .line 1023
    .line 1024
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 1025
    .line 1026
    check-cast v0, LQ/v;

    .line 1027
    .line 1028
    invoke-static {v0}, LQ/v;->a(LQ/v;)Z

    .line 1029
    .line 1030
    .line 1031
    move-result v0

    .line 1032
    if-nez v0, :cond_37

    .line 1033
    .line 1034
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 1035
    .line 1036
    return-object v0

    .line 1037
    :cond_37
    move/from16 v0, v16

    .line 1038
    .line 1039
    const/4 v2, 0x2

    .line 1040
    const/4 v3, 0x7

    .line 1041
    const/4 v5, 0x0

    .line 1042
    const/4 v6, 0x1

    .line 1043
    goto/16 :goto_c

    .line 1044
    .line 1045
    :catchall_2
    move-exception v0

    .line 1046
    :goto_17
    monitor-exit v7

    .line 1047
    throw v0

    .line 1048
    :pswitch_12
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 1049
    .line 1050
    check-cast v0, LP/b;

    .line 1051
    .line 1052
    iget-object v2, v0, LP/b;->d:LP/n;

    .line 1053
    .line 1054
    iget-object v3, v0, LP/b;->g:Ljava/lang/Object;

    .line 1055
    .line 1056
    if-eqz v3, :cond_38

    .line 1057
    .line 1058
    invoke-interface {v2, v0, v3}, LP/n;->b(LP/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v0

    .line 1062
    return-object v0

    .line 1063
    :cond_38
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1064
    .line 1065
    const-string v2, "Value should be initialized"

    .line 1066
    .line 1067
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1068
    .line 1069
    .line 1070
    throw v0

    .line 1071
    :pswitch_13
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 1072
    .line 1073
    check-cast v0, LO0/B;

    .line 1074
    .line 1075
    invoke-static {v0}, LO0/B;->g(LO0/B;)Lo0/p;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v2

    .line 1079
    if-eqz v2, :cond_39

    .line 1080
    .line 1081
    invoke-interface {v2}, Lo0/p;->r()Z

    .line 1082
    .line 1083
    .line 1084
    move-result v3

    .line 1085
    if-eqz v3, :cond_39

    .line 1086
    .line 1087
    move-object v4, v2

    .line 1088
    :cond_39
    if-eqz v4, :cond_3a

    .line 1089
    .line 1090
    invoke-virtual {v0}, LO0/B;->getPopupContentSize-bOM6tXw()LL0/j;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v0

    .line 1094
    if-eqz v0, :cond_3a

    .line 1095
    .line 1096
    const/4 v5, 0x1

    .line 1097
    goto :goto_18

    .line 1098
    :cond_3a
    const/4 v5, 0x0

    .line 1099
    :goto_18
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v0

    .line 1103
    return-object v0

    .line 1104
    :pswitch_14
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 1105
    .line 1106
    return-object v0

    .line 1107
    :pswitch_15
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 1108
    .line 1109
    check-cast v0, LJ0/b;

    .line 1110
    .line 1111
    iget-object v2, v0, LJ0/b;->c:LG/j0;

    .line 1112
    .line 1113
    invoke-virtual {v2}, LG/j0;->getValue()Ljava/lang/Object;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v2

    .line 1117
    check-cast v2, LY/i;

    .line 1118
    .line 1119
    iget-wide v2, v2, LY/i;->a:J

    .line 1120
    .line 1121
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    cmp-long v2, v2, v5

    .line 1127
    .line 1128
    if-nez v2, :cond_3b

    .line 1129
    .line 1130
    goto :goto_19

    .line 1131
    :cond_3b
    iget-object v2, v0, LJ0/b;->c:LG/j0;

    .line 1132
    .line 1133
    invoke-virtual {v2}, LG/j0;->getValue()Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v3

    .line 1137
    check-cast v3, LY/i;

    .line 1138
    .line 1139
    iget-wide v5, v3, LY/i;->a:J

    .line 1140
    .line 1141
    invoke-static {v5, v6}, LY/i;->e(J)Z

    .line 1142
    .line 1143
    .line 1144
    move-result v3

    .line 1145
    if-eqz v3, :cond_3c

    .line 1146
    .line 1147
    goto :goto_19

    .line 1148
    :cond_3c
    invoke-virtual {v2}, LG/j0;->getValue()Ljava/lang/Object;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v2

    .line 1152
    check-cast v2, LY/i;

    .line 1153
    .line 1154
    iget-wide v2, v2, LY/i;->a:J

    .line 1155
    .line 1156
    iget-object v0, v0, LJ0/b;->a:LZ/M;

    .line 1157
    .line 1158
    invoke-virtual {v0, v2, v3}, LZ/M;->G(J)Landroid/graphics/Shader;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v4

    .line 1162
    :goto_19
    return-object v4

    .line 1163
    :pswitch_16
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 1164
    .line 1165
    check-cast v0, LG/z0;

    .line 1166
    .line 1167
    iget-object v2, v0, LG/z0;->b:Ljava/lang/Object;

    .line 1168
    .line 1169
    monitor-enter v2

    .line 1170
    :try_start_4
    invoke-virtual {v0}, LG/z0;->t()LM1/e;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v3

    .line 1174
    iget-object v4, v0, LG/z0;->r:LP1/G;

    .line 1175
    .line 1176
    invoke-virtual {v4}, LP1/G;->getValue()Ljava/lang/Object;

    .line 1177
    .line 1178
    .line 1179
    move-result-object v4

    .line 1180
    check-cast v4, LG/t0;

    .line 1181
    .line 1182
    sget-object v5, LG/t0;->e:LG/t0;

    .line 1183
    .line 1184
    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 1185
    .line 1186
    .line 1187
    move-result v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 1188
    if-lez v4, :cond_3e

    .line 1189
    .line 1190
    monitor-exit v2

    .line 1191
    if-eqz v3, :cond_3d

    .line 1192
    .line 1193
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 1194
    .line 1195
    check-cast v3, LM1/f;

    .line 1196
    .line 1197
    invoke-virtual {v3, v0}, LM1/f;->r(Ljava/lang/Object;)V

    .line 1198
    .line 1199
    .line 1200
    :cond_3d
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 1201
    .line 1202
    return-object v0

    .line 1203
    :cond_3e
    :try_start_5
    const-string v3, "Recomposer shutdown; frame clock awaiter will never resume"

    .line 1204
    .line 1205
    iget-object v0, v0, LG/z0;->d:Ljava/lang/Throwable;

    .line 1206
    .line 1207
    new-instance v4, Ljava/util/concurrent/CancellationException;

    .line 1208
    .line 1209
    invoke-direct {v4, v3}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 1210
    .line 1211
    .line 1212
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 1213
    .line 1214
    .line 1215
    throw v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 1216
    :catchall_3
    move-exception v0

    .line 1217
    monitor-exit v2

    .line 1218
    throw v0

    .line 1219
    :pswitch_17
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 1220
    .line 1221
    check-cast v0, LG/m0;

    .line 1222
    .line 1223
    iget-object v2, v0, LG/m0;->a:Ljava/util/ArrayList;

    .line 1224
    .line 1225
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1226
    .line 1227
    .line 1228
    move-result v2

    .line 1229
    new-instance v3, Lj/z;

    .line 1230
    .line 1231
    invoke-direct {v3, v2}, Lj/z;-><init>(I)V

    .line 1232
    .line 1233
    .line 1234
    iget-object v0, v0, LG/m0;->a:Ljava/util/ArrayList;

    .line 1235
    .line 1236
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 1237
    .line 1238
    .line 1239
    move-result v2

    .line 1240
    const/4 v5, 0x0

    .line 1241
    :goto_1a
    if-ge v5, v2, :cond_46

    .line 1242
    .line 1243
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v6

    .line 1247
    check-cast v6, LG/Q;

    .line 1248
    .line 1249
    iget-object v7, v6, LG/Q;->b:Ljava/lang/Object;

    .line 1250
    .line 1251
    iget v8, v6, LG/Q;->a:I

    .line 1252
    .line 1253
    if-eqz v7, :cond_3f

    .line 1254
    .line 1255
    new-instance v7, LG/P;

    .line 1256
    .line 1257
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v8

    .line 1261
    iget-object v9, v6, LG/Q;->b:Ljava/lang/Object;

    .line 1262
    .line 1263
    invoke-direct {v7, v8, v9}, LG/P;-><init>(Ljava/lang/Integer;Ljava/lang/Object;)V

    .line 1264
    .line 1265
    .line 1266
    goto :goto_1b

    .line 1267
    :cond_3f
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1268
    .line 1269
    .line 1270
    move-result-object v7

    .line 1271
    :goto_1b
    invoke-virtual {v3, v7}, Lj/z;->d(Ljava/lang/Object;)I

    .line 1272
    .line 1273
    .line 1274
    move-result v8

    .line 1275
    if-gez v8, :cond_40

    .line 1276
    .line 1277
    const/4 v9, 0x1

    .line 1278
    goto :goto_1c

    .line 1279
    :cond_40
    const/4 v9, 0x0

    .line 1280
    :goto_1c
    if-eqz v9, :cond_41

    .line 1281
    .line 1282
    move-object v10, v4

    .line 1283
    goto :goto_1d

    .line 1284
    :cond_41
    iget-object v10, v3, Lj/z;->c:[Ljava/lang/Object;

    .line 1285
    .line 1286
    aget-object v10, v10, v8

    .line 1287
    .line 1288
    :goto_1d
    if-nez v10, :cond_42

    .line 1289
    .line 1290
    goto :goto_1e

    .line 1291
    :cond_42
    instance-of v11, v10, Ljava/util/List;

    .line 1292
    .line 1293
    if-eqz v11, :cond_44

    .line 1294
    .line 1295
    instance-of v11, v10, LE1/a;

    .line 1296
    .line 1297
    if-eqz v11, :cond_43

    .line 1298
    .line 1299
    instance-of v11, v10, LE1/c;

    .line 1300
    .line 1301
    if-eqz v11, :cond_44

    .line 1302
    .line 1303
    :cond_43
    invoke-static {v10}, LD1/w;->b(Ljava/lang/Object;)Ljava/util/List;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v10

    .line 1307
    invoke-interface {v10, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1308
    .line 1309
    .line 1310
    move-object v6, v10

    .line 1311
    goto :goto_1e

    .line 1312
    :cond_44
    filled-new-array {v10, v6}, [Ljava/lang/Object;

    .line 1313
    .line 1314
    .line 1315
    move-result-object v6

    .line 1316
    invoke-static {v6}, Ls1/m;->I([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 1317
    .line 1318
    .line 1319
    move-result-object v6

    .line 1320
    :goto_1e
    if-eqz v9, :cond_45

    .line 1321
    .line 1322
    not-int v8, v8

    .line 1323
    iget-object v9, v3, Lj/z;->b:[Ljava/lang/Object;

    .line 1324
    .line 1325
    aput-object v7, v9, v8

    .line 1326
    .line 1327
    iget-object v7, v3, Lj/z;->c:[Ljava/lang/Object;

    .line 1328
    .line 1329
    aput-object v6, v7, v8

    .line 1330
    .line 1331
    :goto_1f
    const/4 v6, 0x1

    .line 1332
    goto :goto_20

    .line 1333
    :cond_45
    iget-object v7, v3, Lj/z;->c:[Ljava/lang/Object;

    .line 1334
    .line 1335
    aput-object v6, v7, v8

    .line 1336
    .line 1337
    goto :goto_1f

    .line 1338
    :goto_20
    add-int/2addr v5, v6

    .line 1339
    goto :goto_1a

    .line 1340
    :cond_46
    new-instance v0, LG/b0;

    .line 1341
    .line 1342
    invoke-direct {v0, v3}, LG/b0;-><init>(Lj/z;)V

    .line 1343
    .line 1344
    .line 1345
    return-object v0

    .line 1346
    :pswitch_18
    new-instance v0, Landroid/view/inputmethod/BaseInputConnection;

    .line 1347
    .line 1348
    iget-object v2, v1, LA/K;->f:Ljava/lang/Object;

    .line 1349
    .line 1350
    check-cast v2, LF0/B;

    .line 1351
    .line 1352
    iget-object v2, v2, LF0/B;->a:Landroid/view/View;

    .line 1353
    .line 1354
    const/4 v3, 0x0

    .line 1355
    invoke-direct {v0, v2, v3}, Landroid/view/inputmethod/BaseInputConnection;-><init>(Landroid/view/View;Z)V

    .line 1356
    .line 1357
    .line 1358
    return-object v0

    .line 1359
    :pswitch_19
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 1360
    .line 1361
    check-cast v0, LF0/n;

    .line 1362
    .line 1363
    iget-object v0, v0, LF0/n;->b:Ljava/lang/Object;

    .line 1364
    .line 1365
    check-cast v0, Landroid/view/View;

    .line 1366
    .line 1367
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v0

    .line 1371
    const-string v2, "input_method"

    .line 1372
    .line 1373
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1374
    .line 1375
    .line 1376
    move-result-object v0

    .line 1377
    const-string v2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    .line 1378
    .line 1379
    invoke-static {v0, v2}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1380
    .line 1381
    .line 1382
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 1383
    .line 1384
    return-object v0

    .line 1385
    :pswitch_1a
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 1386
    .line 1387
    check-cast v0, LC/b;

    .line 1388
    .line 1389
    invoke-static {v0}, Lq0/f;->m(Lq0/o;)V

    .line 1390
    .line 1391
    .line 1392
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 1393
    .line 1394
    return-object v0

    .line 1395
    :pswitch_1b
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 1396
    .line 1397
    check-cast v0, LC/a;

    .line 1398
    .line 1399
    iget-object v2, v0, LC/a;->m:LG/j0;

    .line 1400
    .line 1401
    invoke-virtual {v2}, LG/j0;->getValue()Ljava/lang/Object;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v2

    .line 1405
    check-cast v2, Ljava/lang/Boolean;

    .line 1406
    .line 1407
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1408
    .line 1409
    .line 1410
    move-result v2

    .line 1411
    const/4 v3, 0x1

    .line 1412
    xor-int/2addr v2, v3

    .line 1413
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1414
    .line 1415
    .line 1416
    move-result-object v2

    .line 1417
    iget-object v0, v0, LC/a;->m:LG/j0;

    .line 1418
    .line 1419
    invoke-virtual {v0, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 1420
    .line 1421
    .line 1422
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 1423
    .line 1424
    return-object v0

    .line 1425
    :pswitch_1c
    sget-object v0, LA/O;->a:Lm/l;

    .line 1426
    .line 1427
    iget-object v0, v1, LA/K;->f:Ljava/lang/Object;

    .line 1428
    .line 1429
    check-cast v0, LG/S0;

    .line 1430
    .line 1431
    invoke-interface {v0}, LG/S0;->getValue()Ljava/lang/Object;

    .line 1432
    .line 1433
    .line 1434
    move-result-object v0

    .line 1435
    check-cast v0, LY/c;

    .line 1436
    .line 1437
    iget-wide v2, v0, LY/c;->a:J

    .line 1438
    .line 1439
    new-instance v0, LY/c;

    .line 1440
    .line 1441
    invoke-direct {v0, v2, v3}, LY/c;-><init>(J)V

    .line 1442
    .line 1443
    .line 1444
    return-object v0

    .line 1445
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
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
