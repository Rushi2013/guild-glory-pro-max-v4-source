.class public final LA/j0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LA/j0;->e:I

    iput-object p2, p0, LA/j0;->f:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Ls1/u;->d:Ls1/u;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sget-object v2, LG/l;->a:LG/W;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    iget-object v4, p0, LA/j0;->f:Ljava/lang/Object;

    .line 8
    .line 9
    iget v5, p0, LA/j0;->e:I

    .line 10
    .line 11
    packed-switch v5, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast p1, LS/q;

    .line 15
    .line 16
    check-cast p2, LG/p;

    .line 17
    .line 18
    check-cast p3, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    const p1, 0x5e56a525

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lr0/m0;->f:LG/T0;

    .line 30
    .line 31
    invoke-virtual {p2, p1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, LL0/b;

    .line 36
    .line 37
    sget-object p3, Lr0/m0;->i:LG/T0;

    .line 38
    .line 39
    invoke-virtual {p2, p3}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    check-cast p3, LE0/e;

    .line 44
    .line 45
    sget-object v0, Lr0/m0;->l:LG/T0;

    .line 46
    .line 47
    invoke-virtual {p2, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, LL0/k;

    .line 52
    .line 53
    check-cast v4, Lz0/G;

    .line 54
    .line 55
    invoke-virtual {p2, v4}, LG/p;->f(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    invoke-virtual {p2, v0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    or-int/2addr v5, v6

    .line 64
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    if-nez v5, :cond_0

    .line 69
    .line 70
    if-ne v6, v2, :cond_1

    .line 71
    .line 72
    :cond_0
    invoke-static {v4, v0}, LY/h;->E(Lz0/G;LL0/k;)Lz0/G;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    invoke-virtual {p2, v6}, LG/p;->e0(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    check-cast v6, Lz0/G;

    .line 80
    .line 81
    invoke-virtual {p2, p3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    invoke-virtual {p2, v6}, LG/p;->f(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    or-int/2addr v5, v7

    .line 90
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    if-nez v5, :cond_2

    .line 95
    .line 96
    if-ne v7, v2, :cond_6

    .line 97
    .line 98
    :cond_2
    iget-object v5, v6, Lz0/G;->a:Lz0/z;

    .line 99
    .line 100
    iget-object v7, v5, Lz0/z;->f:LE0/r;

    .line 101
    .line 102
    iget-object v8, v5, Lz0/z;->c:LE0/l;

    .line 103
    .line 104
    if-nez v8, :cond_3

    .line 105
    .line 106
    sget-object v8, LE0/l;->f:LE0/l;

    .line 107
    .line 108
    :cond_3
    iget-object v9, v5, Lz0/z;->d:LE0/j;

    .line 109
    .line 110
    if-eqz v9, :cond_4

    .line 111
    .line 112
    iget v9, v9, LE0/j;->a:I

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_4
    move v9, v3

    .line 116
    :goto_0
    iget-object v5, v5, Lz0/z;->e:LE0/k;

    .line 117
    .line 118
    if-eqz v5, :cond_5

    .line 119
    .line 120
    iget v1, v5, LE0/k;->a:I

    .line 121
    .line 122
    :cond_5
    move-object v5, p3

    .line 123
    check-cast v5, LE0/f;

    .line 124
    .line 125
    invoke-virtual {v5, v7, v8, v9, v1}, LE0/f;->b(LE0/r;LE0/l;II)LE0/t;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    invoke-virtual {p2, v7}, LG/p;->e0(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_6
    check-cast v7, LG/S0;

    .line 133
    .line 134
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    if-ne v1, v2, :cond_7

    .line 139
    .line 140
    new-instance v1, Lw/o0;

    .line 141
    .line 142
    invoke-interface {v7}, LG/S0;->getValue()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 147
    .line 148
    .line 149
    iput-object v0, v1, Lw/o0;->a:LL0/k;

    .line 150
    .line 151
    iput-object p1, v1, Lw/o0;->b:LL0/b;

    .line 152
    .line 153
    iput-object p3, v1, Lw/o0;->c:LE0/e;

    .line 154
    .line 155
    iput-object v4, v1, Lw/o0;->d:Lz0/G;

    .line 156
    .line 157
    iput-object v5, v1, Lw/o0;->e:Ljava/lang/Object;

    .line 158
    .line 159
    invoke-static {v4, p1, p3}, Lw/c0;->b(Lz0/G;LL0/b;LE0/e;)J

    .line 160
    .line 161
    .line 162
    move-result-wide v4

    .line 163
    iput-wide v4, v1, Lw/o0;->f:J

    .line 164
    .line 165
    invoke-virtual {p2, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    :cond_7
    check-cast v1, Lw/o0;

    .line 169
    .line 170
    invoke-interface {v7}, LG/S0;->getValue()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    iget-object v5, v1, Lw/o0;->a:LL0/k;

    .line 175
    .line 176
    if-ne v0, v5, :cond_8

    .line 177
    .line 178
    iget-object v5, v1, Lw/o0;->b:LL0/b;

    .line 179
    .line 180
    invoke-static {p1, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    if-eqz v5, :cond_8

    .line 185
    .line 186
    iget-object v5, v1, Lw/o0;->c:LE0/e;

    .line 187
    .line 188
    invoke-static {p3, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    if-eqz v5, :cond_8

    .line 193
    .line 194
    iget-object v5, v1, Lw/o0;->d:Lz0/G;

    .line 195
    .line 196
    invoke-static {v6, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    if-eqz v5, :cond_8

    .line 201
    .line 202
    iget-object v5, v1, Lw/o0;->e:Ljava/lang/Object;

    .line 203
    .line 204
    invoke-static {v4, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    if-nez v5, :cond_9

    .line 209
    .line 210
    :cond_8
    iput-object v0, v1, Lw/o0;->a:LL0/k;

    .line 211
    .line 212
    iput-object p1, v1, Lw/o0;->b:LL0/b;

    .line 213
    .line 214
    iput-object p3, v1, Lw/o0;->c:LE0/e;

    .line 215
    .line 216
    iput-object v6, v1, Lw/o0;->d:Lz0/G;

    .line 217
    .line 218
    iput-object v4, v1, Lw/o0;->e:Ljava/lang/Object;

    .line 219
    .line 220
    invoke-static {v6, p1, p3}, Lw/c0;->b(Lz0/G;LL0/b;LE0/e;)J

    .line 221
    .line 222
    .line 223
    move-result-wide v4

    .line 224
    iput-wide v4, v1, Lw/o0;->f:J

    .line 225
    .line 226
    :cond_9
    invoke-virtual {p2, v1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result p1

    .line 230
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p3

    .line 234
    if-nez p1, :cond_a

    .line 235
    .line 236
    if-ne p3, v2, :cond_b

    .line 237
    .line 238
    :cond_a
    new-instance p3, LA/j0;

    .line 239
    .line 240
    const/4 p1, 0x4

    .line 241
    invoke-direct {p3, p1, v1}, LA/j0;-><init>(ILjava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p2, p3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    :cond_b
    check-cast p3, Lkotlin/jvm/functions/Function3;

    .line 248
    .line 249
    invoke-static {p3}, Landroidx/compose/ui/layout/a;->a(Lkotlin/jvm/functions/Function3;)LS/q;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    invoke-virtual {p2, v3}, LG/p;->p(Z)V

    .line 254
    .line 255
    .line 256
    return-object p1

    .line 257
    :pswitch_0
    check-cast p1, Lo0/G;

    .line 258
    .line 259
    check-cast p2, Lo0/D;

    .line 260
    .line 261
    check-cast p3, LL0/a;

    .line 262
    .line 263
    iget-wide v5, p3, LL0/a;->a:J

    .line 264
    .line 265
    check-cast v4, Lw/o0;

    .line 266
    .line 267
    iget-wide v1, v4, Lw/o0;->f:J

    .line 268
    .line 269
    const/16 p3, 0x20

    .line 270
    .line 271
    shr-long v3, v1, p3

    .line 272
    .line 273
    long-to-int p3, v3

    .line 274
    invoke-static {v5, v6}, LL0/a;->j(J)I

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    invoke-static {v5, v6}, LL0/a;->h(J)I

    .line 279
    .line 280
    .line 281
    move-result v4

    .line 282
    invoke-static {p3, v3, v4}, La/a;->u(III)I

    .line 283
    .line 284
    .line 285
    move-result v7

    .line 286
    const-wide v3, 0xffffffffL

    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    and-long/2addr v1, v3

    .line 292
    long-to-int p3, v1

    .line 293
    invoke-static {v5, v6}, LL0/a;->i(J)I

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    invoke-static {v5, v6}, LL0/a;->g(J)I

    .line 298
    .line 299
    .line 300
    move-result v2

    .line 301
    invoke-static {p3, v1, v2}, La/a;->u(III)I

    .line 302
    .line 303
    .line 304
    move-result v9

    .line 305
    const/4 v10, 0x0

    .line 306
    const/16 v11, 0xa

    .line 307
    .line 308
    const/4 v8, 0x0

    .line 309
    invoke-static/range {v5 .. v11}, LL0/a;->a(JIIIII)J

    .line 310
    .line 311
    .line 312
    move-result-wide v1

    .line 313
    invoke-interface {p2, v1, v2}, Lo0/D;->a(J)Lo0/M;

    .line 314
    .line 315
    .line 316
    move-result-object p2

    .line 317
    iget p3, p2, Lo0/M;->d:I

    .line 318
    .line 319
    iget v1, p2, Lo0/M;->e:I

    .line 320
    .line 321
    new-instance v2, LO0/n;

    .line 322
    .line 323
    const/16 v3, 0x9

    .line 324
    .line 325
    invoke-direct {v2, p2, v3}, LO0/n;-><init>(Lo0/M;I)V

    .line 326
    .line 327
    .line 328
    invoke-interface {p1, p3, v1, v0, v2}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 329
    .line 330
    .line 331
    move-result-object p1

    .line 332
    return-object p1

    .line 333
    :pswitch_1
    check-cast p1, LS/q;

    .line 334
    .line 335
    check-cast p2, LG/p;

    .line 336
    .line 337
    check-cast p3, Ljava/lang/Number;

    .line 338
    .line 339
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 340
    .line 341
    .line 342
    const p1, -0x5fda9847

    .line 343
    .line 344
    .line 345
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 346
    .line 347
    .line 348
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 349
    .line 350
    invoke-virtual {p2, v4}, LG/p;->f(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result p1

    .line 354
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object p3

    .line 358
    if-nez p1, :cond_c

    .line 359
    .line 360
    if-ne p3, v2, :cond_d

    .line 361
    .line 362
    :cond_c
    new-instance p3, Lr/v;

    .line 363
    .line 364
    invoke-direct {p3, v4}, Lr/v;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {p2, p3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    :cond_d
    check-cast p3, Lr/v;

    .line 371
    .line 372
    invoke-virtual {p2, v3}, LG/p;->p(Z)V

    .line 373
    .line 374
    .line 375
    return-object p3

    .line 376
    :pswitch_2
    check-cast p1, Lk0/s;

    .line 377
    .line 378
    check-cast p2, Lk0/s;

    .line 379
    .line 380
    check-cast p3, LY/c;

    .line 381
    .line 382
    iget-wide v0, p3, LY/c;->a:J

    .line 383
    .line 384
    iget-wide p1, p2, Lk0/s;->c:J

    .line 385
    .line 386
    check-cast v4, LA/C;

    .line 387
    .line 388
    iget-object p3, v4, LA/C;->f:Lw/Z;

    .line 389
    .line 390
    invoke-interface {p3, p1, p2}, Lw/Z;->c(J)V

    .line 391
    .line 392
    .line 393
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 394
    .line 395
    return-object p1

    .line 396
    :pswitch_3
    check-cast p1, Lo0/G;

    .line 397
    .line 398
    check-cast p2, Lo0/D;

    .line 399
    .line 400
    check-cast p3, LL0/a;

    .line 401
    .line 402
    iget-wide v1, p3, LL0/a;->a:J

    .line 403
    .line 404
    invoke-interface {p2, v1, v2}, Lo0/D;->a(J)Lo0/M;

    .line 405
    .line 406
    .line 407
    move-result-object p2

    .line 408
    iget p3, p2, Lo0/M;->d:I

    .line 409
    .line 410
    iget v1, p2, Lo0/M;->e:I

    .line 411
    .line 412
    new-instance v2, LA/y;

    .line 413
    .line 414
    check-cast v4, Ll/t;

    .line 415
    .line 416
    const/16 v3, 0xc

    .line 417
    .line 418
    invoke-direct {v2, p2, v3, v4}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 419
    .line 420
    .line 421
    invoke-interface {p1, p3, v1, v0, v2}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 422
    .line 423
    .line 424
    move-result-object p1

    .line 425
    return-object p1

    .line 426
    :pswitch_4
    check-cast p1, LS/q;

    .line 427
    .line 428
    check-cast p2, LG/p;

    .line 429
    .line 430
    check-cast p3, Ljava/lang/Number;

    .line 431
    .line 432
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 433
    .line 434
    .line 435
    const p3, 0x760d4197

    .line 436
    .line 437
    .line 438
    invoke-virtual {p2, p3}, LG/p;->U(I)V

    .line 439
    .line 440
    .line 441
    sget-object p3, Lr0/m0;->f:LG/T0;

    .line 442
    .line 443
    invoke-virtual {p2, p3}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object p3

    .line 447
    check-cast p3, LL0/b;

    .line 448
    .line 449
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    if-ne v0, v2, :cond_e

    .line 454
    .line 455
    new-instance v0, LL0/j;

    .line 456
    .line 457
    const-wide/16 v5, 0x0

    .line 458
    .line 459
    invoke-direct {v0, v5, v6}, LL0/j;-><init>(J)V

    .line 460
    .line 461
    .line 462
    sget-object v5, LG/W;->i:LG/W;

    .line 463
    .line 464
    invoke-static {v0, v5}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    invoke-virtual {p2, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 469
    .line 470
    .line 471
    :cond_e
    check-cast v0, LG/c0;

    .line 472
    .line 473
    check-cast v4, LA/b0;

    .line 474
    .line 475
    invoke-virtual {p2, v4}, LG/p;->h(Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    move-result v5

    .line 479
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v6

    .line 483
    if-nez v5, :cond_f

    .line 484
    .line 485
    if-ne v6, v2, :cond_10

    .line 486
    .line 487
    :cond_f
    new-instance v6, LA/g0;

    .line 488
    .line 489
    invoke-direct {v6, v4, v3, v0}, LA/g0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 490
    .line 491
    .line 492
    invoke-virtual {p2, v6}, LG/p;->e0(Ljava/lang/Object;)V

    .line 493
    .line 494
    .line 495
    :cond_10
    check-cast v6, Lkotlin/jvm/functions/Function0;

    .line 496
    .line 497
    invoke-virtual {p2, p3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 498
    .line 499
    .line 500
    move-result v4

    .line 501
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v5

    .line 505
    if-nez v4, :cond_11

    .line 506
    .line 507
    if-ne v5, v2, :cond_12

    .line 508
    .line 509
    :cond_11
    new-instance v5, LA/i0;

    .line 510
    .line 511
    invoke-direct {v5, p3, v0, v1}, LA/i0;-><init>(LL0/b;LG/c0;I)V

    .line 512
    .line 513
    .line 514
    invoke-virtual {p2, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 515
    .line 516
    .line 517
    :cond_12
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 518
    .line 519
    sget-object p3, LA/O;->a:Lm/l;

    .line 520
    .line 521
    new-instance p3, LA/J;

    .line 522
    .line 523
    invoke-direct {p3, v6, v3, v5}, LA/J;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    sget-object v0, Lr0/n;->k:Lr0/n;

    .line 527
    .line 528
    invoke-static {p1, v0, p3}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    .line 529
    .line 530
    .line 531
    move-result-object p1

    .line 532
    invoke-virtual {p2, v3}, LG/p;->p(Z)V

    .line 533
    .line 534
    .line 535
    return-object p1

    .line 536
    nop

    .line 537
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
