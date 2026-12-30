.class public final LD/c;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LD/c;->e:I

    iput-object p1, p0, LD/c;->f:Ljava/lang/Object;

    iput-object p3, p0, LD/c;->g:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .line 2
    iput p3, p0, LD/c;->e:I

    iput-object p1, p0, LD/c;->g:Ljava/lang/Object;

    iput-object p2, p0, LD/c;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, LD/c;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LG/p;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Number;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    and-int/lit8 p2, p2, 0x3

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-ne p2, v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, LG/p;->B()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p1}, LG/p;->P()V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const p2, -0x2f7337b1

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p2}, LG/p;->U(I)V

    .line 34
    .line 35
    .line 36
    const/4 p2, 0x0

    .line 37
    new-array v1, p2, [Ljava/lang/Object;

    .line 38
    .line 39
    sget-object v2, LP/i;->d:Ly/s;

    .line 40
    .line 41
    sget-object v3, LP/j;->f:LP/j;

    .line 42
    .line 43
    const/16 v5, 0xc00

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    move-object v4, p1

    .line 47
    invoke-static/range {v1 .. v6}, Li0/c;->G([Ljava/lang/Object;Ly/s;Lkotlin/jvm/functions/Function0;LG/p;II)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, LP/i;

    .line 52
    .line 53
    sget-object v1, LP/m;->a:LG/T0;

    .line 54
    .line 55
    invoke-virtual {p1, v1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, LP/k;

    .line 60
    .line 61
    iput-object v1, v0, LP/i;->c:LP/k;

    .line 62
    .line 63
    invoke-virtual {p1, p2}, LG/p;->p(Z)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, LD/c;->f:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v1, Lt/I;

    .line 69
    .line 70
    iget-object v2, v1, Lt/I;->b:LG/j0;

    .line 71
    .line 72
    invoke-virtual {v2, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    iget-object v0, p0, LD/c;->g:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v0, LO/o;

    .line 82
    .line 83
    invoke-virtual {v0, v1, p1, p2}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 87
    .line 88
    return-object p1

    .line 89
    :pswitch_0
    check-cast p1, Lo0/W;

    .line 90
    .line 91
    check-cast p2, LL0/a;

    .line 92
    .line 93
    iget-wide v0, p2, LL0/a;->a:J

    .line 94
    .line 95
    new-instance p2, Lt/u;

    .line 96
    .line 97
    iget-object v2, p0, LD/c;->g:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v2, Lt/r;

    .line 100
    .line 101
    invoke-direct {p2, v2, p1}, Lt/u;-><init>(Lt/r;Lo0/W;)V

    .line 102
    .line 103
    .line 104
    new-instance p1, LL0/a;

    .line 105
    .line 106
    invoke-direct {p1, v0, v1}, LL0/a;-><init>(J)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, LD/c;->f:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 112
    .line 113
    invoke-interface {v0, p2, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Lo0/F;

    .line 118
    .line 119
    return-object p1

    .line 120
    :pswitch_1
    check-cast p1, LG/p;

    .line 121
    .line 122
    check-cast p2, Ljava/lang/Number;

    .line 123
    .line 124
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    and-int/lit8 p2, p2, 0x3

    .line 129
    .line 130
    const/4 v0, 0x2

    .line 131
    if-ne p2, v0, :cond_3

    .line 132
    .line 133
    invoke-virtual {p1}, LG/p;->B()Z

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    if-nez p2, :cond_2

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_2
    invoke-virtual {p1}, LG/p;->P()V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_7

    .line 144
    .line 145
    :cond_3
    :goto_2
    iget-object p2, p0, LD/c;->f:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast p2, Lt/r;

    .line 148
    .line 149
    iget-object v0, p2, Lt/r;->b:LC/v;

    .line 150
    .line 151
    invoke-virtual {v0}, LC/v;->invoke()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Ls/h;

    .line 156
    .line 157
    iget-object v1, p0, LD/c;->g:Ljava/lang/Object;

    .line 158
    .line 159
    move-object v6, v1

    .line 160
    check-cast v6, Lt/q;

    .line 161
    .line 162
    iget v1, v6, Lt/q;->c:I

    .line 163
    .line 164
    invoke-virtual {v0}, Ls/h;->c()I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    iget-object v7, v6, Lt/q;->a:Ljava/lang/Object;

    .line 169
    .line 170
    const/4 v3, -0x1

    .line 171
    if-ge v1, v2, :cond_5

    .line 172
    .line 173
    invoke-virtual {v0, v1}, Ls/h;->d(I)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {v2, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-nez v2, :cond_4

    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_4
    :goto_3
    move v2, v1

    .line 185
    goto :goto_5

    .line 186
    :cond_5
    :goto_4
    iget-object v1, v0, Ls/h;->d:LA/l;

    .line 187
    .line 188
    invoke-virtual {v1, v7}, LA/l;->b(Ljava/lang/Object;)I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-eq v1, v3, :cond_4

    .line 193
    .line 194
    iput v1, v6, Lt/q;->c:I

    .line 195
    .line 196
    goto :goto_3

    .line 197
    :goto_5
    const/4 v8, 0x0

    .line 198
    if-eq v2, v3, :cond_6

    .line 199
    .line 200
    const v1, -0x275e1e87

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1, v1}, LG/p;->U(I)V

    .line 204
    .line 205
    .line 206
    iget-object v1, p2, Lt/r;->a:LP/c;

    .line 207
    .line 208
    const/4 v5, 0x0

    .line 209
    move-object v3, v7

    .line 210
    move-object v4, p1

    .line 211
    invoke-static/range {v0 .. v5}, LY/d;->J(Ls/h;Ljava/lang/Object;ILjava/lang/Object;LG/p;I)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p1, v8}, LG/p;->p(Z)V

    .line 215
    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_6
    const p2, -0x275af3af

    .line 219
    .line 220
    .line 221
    invoke-virtual {p1, p2}, LG/p;->U(I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p1, v8}, LG/p;->p(Z)V

    .line 225
    .line 226
    .line 227
    :goto_6
    invoke-virtual {p1, v6}, LG/p;->h(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result p2

    .line 231
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    if-nez p2, :cond_7

    .line 236
    .line 237
    sget-object p2, LG/l;->a:LG/W;

    .line 238
    .line 239
    if-ne v0, p2, :cond_8

    .line 240
    .line 241
    :cond_7
    new-instance v0, Lr0/x0;

    .line 242
    .line 243
    const/4 p2, 0x5

    .line 244
    invoke-direct {v0, p2, v6}, Lr0/x0;-><init>(ILjava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    :cond_8
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 251
    .line 252
    invoke-static {v7, v0, p1}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 253
    .line 254
    .line 255
    :goto_7
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 256
    .line 257
    return-object p1

    .line 258
    :pswitch_2
    check-cast p1, Lk0/s;

    .line 259
    .line 260
    check-cast p2, LY/c;

    .line 261
    .line 262
    iget-wide v0, p2, LY/c;->a:J

    .line 263
    .line 264
    iget-object p2, p0, LD/c;->f:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast p2, Ll0/c;

    .line 267
    .line 268
    invoke-static {p2, p1}, LY/h;->g(Ll0/c;Lk0/s;)V

    .line 269
    .line 270
    .line 271
    iget-object p1, p0, LD/c;->g:Ljava/lang/Object;

    .line 272
    .line 273
    check-cast p1, Lp/l0;

    .line 274
    .line 275
    iget-object p1, p1, Lp/l0;->w:LO1/b;

    .line 276
    .line 277
    if-eqz p1, :cond_9

    .line 278
    .line 279
    new-instance p2, Lp/s;

    .line 280
    .line 281
    invoke-direct {p2, v0, v1}, Lp/s;-><init>(J)V

    .line 282
    .line 283
    .line 284
    invoke-interface {p1, p2}, LO1/q;->m(Ljava/lang/Object;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    :cond_9
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 288
    .line 289
    return-object p1

    .line 290
    :pswitch_3
    check-cast p1, LG/p;

    .line 291
    .line 292
    check-cast p2, Ljava/lang/Number;

    .line 293
    .line 294
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 295
    .line 296
    .line 297
    move-result p2

    .line 298
    and-int/lit8 p2, p2, 0x3

    .line 299
    .line 300
    const/4 v0, 0x2

    .line 301
    if-ne p2, v0, :cond_b

    .line 302
    .line 303
    invoke-virtual {p1}, LG/p;->B()Z

    .line 304
    .line 305
    .line 306
    move-result p2

    .line 307
    if-nez p2, :cond_a

    .line 308
    .line 309
    goto :goto_8

    .line 310
    :cond_a
    invoke-virtual {p1}, LG/p;->P()V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_b

    .line 314
    .line 315
    :cond_b
    :goto_8
    iget-object p2, p0, LD/c;->g:Ljava/lang/Object;

    .line 316
    .line 317
    check-cast p2, Lo0/s;

    .line 318
    .line 319
    iget-object p2, p2, Lo0/s;->f:LG/j0;

    .line 320
    .line 321
    invoke-virtual {p2}, LG/j0;->getValue()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object p2

    .line 325
    check-cast p2, Ljava/lang/Boolean;

    .line 326
    .line 327
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    invoke-virtual {p1, p2}, LG/p;->X(Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {p1, v0}, LG/p;->g(Z)Z

    .line 335
    .line 336
    .line 337
    move-result p2

    .line 338
    const v1, -0x33d6b053    # -4.4383924E7f

    .line 339
    .line 340
    .line 341
    invoke-virtual {p1, v1}, LG/p;->U(I)V

    .line 342
    .line 343
    .line 344
    const/4 v1, 0x0

    .line 345
    if-eqz v0, :cond_c

    .line 346
    .line 347
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 348
    .line 349
    .line 350
    move-result-object p2

    .line 351
    iget-object v0, p0, LD/c;->f:Ljava/lang/Object;

    .line 352
    .line 353
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 354
    .line 355
    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    goto :goto_a

    .line 359
    :cond_c
    iget v0, p1, LG/p;->k:I

    .line 360
    .line 361
    if-nez v0, :cond_d

    .line 362
    .line 363
    const/4 v0, 0x1

    .line 364
    goto :goto_9

    .line 365
    :cond_d
    move v0, v1

    .line 366
    :goto_9
    if-eqz v0, :cond_11

    .line 367
    .line 368
    iget-boolean v0, p1, LG/p;->O:Z

    .line 369
    .line 370
    if-nez v0, :cond_f

    .line 371
    .line 372
    if-nez p2, :cond_e

    .line 373
    .line 374
    invoke-virtual {p1}, LG/p;->O()V

    .line 375
    .line 376
    .line 377
    goto :goto_a

    .line 378
    :cond_e
    iget-object p2, p1, LG/p;->F:LG/E0;

    .line 379
    .line 380
    iget v0, p2, LG/E0;->g:I

    .line 381
    .line 382
    iget p2, p2, LG/E0;->h:I

    .line 383
    .line 384
    iget-object v2, p1, LG/p;->L:LH/b;

    .line 385
    .line 386
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v2, v1}, LH/b;->d(Z)V

    .line 390
    .line 391
    .line 392
    iget-object v2, v2, LH/b;->b:LH/a;

    .line 393
    .line 394
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    sget-object v3, LH/f;->c:LH/f;

    .line 398
    .line 399
    iget-object v2, v2, LH/a;->i:LH/D;

    .line 400
    .line 401
    invoke-virtual {v2, v3}, LH/D;->V(LH/C;)V

    .line 402
    .line 403
    .line 404
    iget-object v2, p1, LG/p;->r:Ljava/util/ArrayList;

    .line 405
    .line 406
    invoke-static {v2, v0, p2}, LG/d;->q(Ljava/util/ArrayList;II)V

    .line 407
    .line 408
    .line 409
    iget-object p2, p1, LG/p;->F:LG/E0;

    .line 410
    .line 411
    invoke-virtual {p2}, LG/E0;->m()V

    .line 412
    .line 413
    .line 414
    :cond_f
    :goto_a
    invoke-virtual {p1, v1}, LG/p;->p(Z)V

    .line 415
    .line 416
    .line 417
    iget-boolean p2, p1, LG/p;->x:Z

    .line 418
    .line 419
    if-eqz p2, :cond_10

    .line 420
    .line 421
    iget-object p2, p1, LG/p;->F:LG/E0;

    .line 422
    .line 423
    iget p2, p2, LG/E0;->i:I

    .line 424
    .line 425
    iget v0, p1, LG/p;->y:I

    .line 426
    .line 427
    if-ne p2, v0, :cond_10

    .line 428
    .line 429
    const/4 p2, -0x1

    .line 430
    iput p2, p1, LG/p;->y:I

    .line 431
    .line 432
    iput-boolean v1, p1, LG/p;->x:Z

    .line 433
    .line 434
    :cond_10
    invoke-virtual {p1, v1}, LG/p;->p(Z)V

    .line 435
    .line 436
    .line 437
    :goto_b
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 438
    .line 439
    return-object p1

    .line 440
    :cond_11
    const-string p1, "No nodes can be emitted before calling dactivateToEndGroup"

    .line 441
    .line 442
    invoke-static {p1}, LG/d;->u(Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    const/4 p1, 0x0

    .line 446
    throw p1

    .line 447
    :pswitch_4
    check-cast p1, LG/p;

    .line 448
    .line 449
    check-cast p2, Ljava/lang/Number;

    .line 450
    .line 451
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 452
    .line 453
    .line 454
    move-result p2

    .line 455
    and-int/lit8 p2, p2, 0x3

    .line 456
    .line 457
    const/4 v0, 0x2

    .line 458
    if-ne p2, v0, :cond_13

    .line 459
    .line 460
    invoke-virtual {p1}, LG/p;->B()Z

    .line 461
    .line 462
    .line 463
    move-result p2

    .line 464
    if-nez p2, :cond_12

    .line 465
    .line 466
    goto :goto_c

    .line 467
    :cond_12
    invoke-virtual {p1}, LG/p;->P()V

    .line 468
    .line 469
    .line 470
    goto/16 :goto_10

    .line 471
    .line 472
    :cond_13
    :goto_c
    sget-object p2, LS/n;->a:LS/n;

    .line 473
    .line 474
    sget-object v0, LO0/d;->i:LO0/d;

    .line 475
    .line 476
    invoke-static {p2, v0}, Lx0/j;->a(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    .line 477
    .line 478
    .line 479
    move-result-object p2

    .line 480
    iget-object v0, p0, LD/c;->f:Ljava/lang/Object;

    .line 481
    .line 482
    check-cast v0, LO0/B;

    .line 483
    .line 484
    invoke-virtual {p1, v0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    move-result v1

    .line 488
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v2

    .line 492
    if-nez v1, :cond_14

    .line 493
    .line 494
    sget-object v1, LG/l;->a:LG/W;

    .line 495
    .line 496
    if-ne v2, v1, :cond_15

    .line 497
    .line 498
    :cond_14
    new-instance v2, LO0/k;

    .line 499
    .line 500
    const/4 v1, 0x1

    .line 501
    invoke-direct {v2, v0, v1}, LO0/k;-><init>(LO0/B;I)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {p1, v2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 505
    .line 506
    .line 507
    :cond_15
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 508
    .line 509
    invoke-static {p2, v2}, Landroidx/compose/ui/layout/a;->c(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    .line 510
    .line 511
    .line 512
    move-result-object v3

    .line 513
    invoke-virtual {v0}, LO0/B;->getCanCalculatePosition()Z

    .line 514
    .line 515
    .line 516
    move-result p2

    .line 517
    const/high16 v0, 0x3f800000    # 1.0f

    .line 518
    .line 519
    if-eqz p2, :cond_16

    .line 520
    .line 521
    move v4, v0

    .line 522
    goto :goto_d

    .line 523
    :cond_16
    const/4 p2, 0x0

    .line 524
    move v4, p2

    .line 525
    :goto_d
    cmpg-float p2, v4, v0

    .line 526
    .line 527
    if-nez p2, :cond_17

    .line 528
    .line 529
    goto :goto_e

    .line 530
    :cond_17
    const/4 v6, 0x0

    .line 531
    const/4 v7, 0x1

    .line 532
    const/4 v5, 0x0

    .line 533
    const v8, 0x1effb

    .line 534
    .line 535
    .line 536
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/graphics/a;->b(LS/q;FFLZ/O;ZI)LS/q;

    .line 537
    .line 538
    .line 539
    move-result-object v3

    .line 540
    :goto_e
    new-instance p2, LD/q;

    .line 541
    .line 542
    iget-object v0, p0, LD/c;->g:Ljava/lang/Object;

    .line 543
    .line 544
    check-cast v0, LG/c0;

    .line 545
    .line 546
    const/4 v1, 0x3

    .line 547
    invoke-direct {p2, v0, v1}, LD/q;-><init>(LG/c0;I)V

    .line 548
    .line 549
    .line 550
    const v0, 0x24266c85

    .line 551
    .line 552
    .line 553
    invoke-static {v0, p2, p1}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 554
    .line 555
    .line 556
    move-result-object p2

    .line 557
    sget-object v0, LO0/f;->c:LO0/f;

    .line 558
    .line 559
    iget v1, p1, LG/p;->P:I

    .line 560
    .line 561
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 562
    .line 563
    .line 564
    move-result-object v2

    .line 565
    invoke-static {p1, v3}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 566
    .line 567
    .line 568
    move-result-object v3

    .line 569
    sget-object v4, Lq0/j;->c:Lq0/i;

    .line 570
    .line 571
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 572
    .line 573
    .line 574
    sget-object v4, Lq0/i;->b:Lq0/n;

    .line 575
    .line 576
    invoke-virtual {p1}, LG/p;->Y()V

    .line 577
    .line 578
    .line 579
    iget-boolean v5, p1, LG/p;->O:Z

    .line 580
    .line 581
    if-eqz v5, :cond_18

    .line 582
    .line 583
    invoke-virtual {p1, v4}, LG/p;->l(Lq0/n;)V

    .line 584
    .line 585
    .line 586
    goto :goto_f

    .line 587
    :cond_18
    invoke-virtual {p1}, LG/p;->h0()V

    .line 588
    .line 589
    .line 590
    :goto_f
    sget-object v4, Lq0/i;->e:Lq0/h;

    .line 591
    .line 592
    invoke-static {p1, v0, v4}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 593
    .line 594
    .line 595
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 596
    .line 597
    invoke-static {p1, v2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 598
    .line 599
    .line 600
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 601
    .line 602
    iget-boolean v2, p1, LG/p;->O:Z

    .line 603
    .line 604
    if-nez v2, :cond_19

    .line 605
    .line 606
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v2

    .line 610
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 611
    .line 612
    .line 613
    move-result-object v4

    .line 614
    invoke-static {v2, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 615
    .line 616
    .line 617
    move-result v2

    .line 618
    if-nez v2, :cond_1a

    .line 619
    .line 620
    :cond_19
    invoke-static {v1, p1, v1, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 621
    .line 622
    .line 623
    :cond_1a
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 624
    .line 625
    invoke-static {p1, v3, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 626
    .line 627
    .line 628
    const/4 v0, 0x6

    .line 629
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 630
    .line 631
    .line 632
    move-result-object v0

    .line 633
    invoke-virtual {p2, p1, v0}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 634
    .line 635
    .line 636
    const/4 p2, 0x1

    .line 637
    invoke-virtual {p1, p2}, LG/p;->p(Z)V

    .line 638
    .line 639
    .line 640
    :goto_10
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 641
    .line 642
    return-object p1

    .line 643
    :pswitch_5
    check-cast p1, LG/p;

    .line 644
    .line 645
    check-cast p2, Ljava/lang/Number;

    .line 646
    .line 647
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 648
    .line 649
    .line 650
    move-result p2

    .line 651
    and-int/lit8 p2, p2, 0x3

    .line 652
    .line 653
    const/4 v0, 0x2

    .line 654
    if-ne p2, v0, :cond_1c

    .line 655
    .line 656
    invoke-virtual {p1}, LG/p;->B()Z

    .line 657
    .line 658
    .line 659
    move-result p2

    .line 660
    if-nez p2, :cond_1b

    .line 661
    .line 662
    goto :goto_11

    .line 663
    :cond_1b
    invoke-virtual {p1}, LG/p;->P()V

    .line 664
    .line 665
    .line 666
    goto/16 :goto_13

    .line 667
    .line 668
    :cond_1c
    :goto_11
    sget-object p2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LG/z;

    .line 669
    .line 670
    invoke-virtual {p1, p2}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    sget-object p2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LG/T0;

    .line 674
    .line 675
    invoke-virtual {p1, p2}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object p2

    .line 679
    check-cast p2, Landroid/content/Context;

    .line 680
    .line 681
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 682
    .line 683
    .line 684
    move-result-object p2

    .line 685
    const v0, 0x7f0a0034

    .line 686
    .line 687
    .line 688
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 689
    .line 690
    .line 691
    move-result-object p2

    .line 692
    sget v0, LD/n;->a:F

    .line 693
    .line 694
    sget v1, LD/n;->b:F

    .line 695
    .line 696
    iget-object v2, p0, LD/c;->f:Ljava/lang/Object;

    .line 697
    .line 698
    check-cast v2, LS/q;

    .line 699
    .line 700
    const/16 v3, 0xa

    .line 701
    .line 702
    const/4 v4, 0x0

    .line 703
    invoke-static {v2, v0, v4, v1, v3}, Landroidx/compose/foundation/layout/b;->r(LS/q;FFFI)LS/q;

    .line 704
    .line 705
    .line 706
    move-result-object v0

    .line 707
    sget-object v1, LS/n;->a:LS/n;

    .line 708
    .line 709
    invoke-virtual {p1, p2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 710
    .line 711
    .line 712
    move-result v2

    .line 713
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 714
    .line 715
    .line 716
    move-result-object v3

    .line 717
    if-nez v2, :cond_1d

    .line 718
    .line 719
    sget-object v2, LG/l;->a:LG/W;

    .line 720
    .line 721
    if-ne v3, v2, :cond_1e

    .line 722
    .line 723
    :cond_1d
    new-instance v3, LD/l;

    .line 724
    .line 725
    const/4 v2, 0x0

    .line 726
    invoke-direct {v3, p2, v2}, LD/l;-><init>(Ljava/lang/String;I)V

    .line 727
    .line 728
    .line 729
    invoke-virtual {p1, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 730
    .line 731
    .line 732
    :cond_1e
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 733
    .line 734
    invoke-static {v1, v3}, Lx0/j;->a(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    .line 735
    .line 736
    .line 737
    move-result-object p2

    .line 738
    invoke-interface {v0, p2}, LS/q;->i(LS/q;)LS/q;

    .line 739
    .line 740
    .line 741
    move-result-object p2

    .line 742
    sget-object v0, LS/b;->d:LS/i;

    .line 743
    .line 744
    const/4 v1, 0x1

    .line 745
    invoke-static {v0, v1}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 746
    .line 747
    .line 748
    move-result-object v0

    .line 749
    iget v2, p1, LG/p;->P:I

    .line 750
    .line 751
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 752
    .line 753
    .line 754
    move-result-object v3

    .line 755
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 756
    .line 757
    .line 758
    move-result-object p2

    .line 759
    sget-object v4, Lq0/j;->c:Lq0/i;

    .line 760
    .line 761
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 762
    .line 763
    .line 764
    sget-object v4, Lq0/i;->b:Lq0/n;

    .line 765
    .line 766
    invoke-virtual {p1}, LG/p;->Y()V

    .line 767
    .line 768
    .line 769
    iget-boolean v5, p1, LG/p;->O:Z

    .line 770
    .line 771
    if-eqz v5, :cond_1f

    .line 772
    .line 773
    invoke-virtual {p1, v4}, LG/p;->l(Lq0/n;)V

    .line 774
    .line 775
    .line 776
    goto :goto_12

    .line 777
    :cond_1f
    invoke-virtual {p1}, LG/p;->h0()V

    .line 778
    .line 779
    .line 780
    :goto_12
    sget-object v4, Lq0/i;->e:Lq0/h;

    .line 781
    .line 782
    invoke-static {p1, v0, v4}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 783
    .line 784
    .line 785
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 786
    .line 787
    invoke-static {p1, v3, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 788
    .line 789
    .line 790
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 791
    .line 792
    iget-boolean v3, p1, LG/p;->O:Z

    .line 793
    .line 794
    if-nez v3, :cond_20

    .line 795
    .line 796
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 797
    .line 798
    .line 799
    move-result-object v3

    .line 800
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 801
    .line 802
    .line 803
    move-result-object v4

    .line 804
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 805
    .line 806
    .line 807
    move-result v3

    .line 808
    if-nez v3, :cond_21

    .line 809
    .line 810
    :cond_20
    invoke-static {v2, p1, v2, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 811
    .line 812
    .line 813
    :cond_21
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 814
    .line 815
    invoke-static {p1, p2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 816
    .line 817
    .line 818
    const/4 p2, 0x0

    .line 819
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 820
    .line 821
    .line 822
    move-result-object p2

    .line 823
    iget-object v0, p0, LD/c;->g:Ljava/lang/Object;

    .line 824
    .line 825
    check-cast v0, LO/o;

    .line 826
    .line 827
    invoke-virtual {v0, p1, p2}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 828
    .line 829
    .line 830
    invoke-virtual {p1, v1}, LG/p;->p(Z)V

    .line 831
    .line 832
    .line 833
    :goto_13
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 834
    .line 835
    return-object p1

    .line 836
    :pswitch_6
    check-cast p1, LG/p;

    .line 837
    .line 838
    check-cast p2, Ljava/lang/Number;

    .line 839
    .line 840
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 841
    .line 842
    .line 843
    move-result p2

    .line 844
    and-int/lit8 p2, p2, 0x3

    .line 845
    .line 846
    const/4 v0, 0x2

    .line 847
    if-ne p2, v0, :cond_23

    .line 848
    .line 849
    invoke-virtual {p1}, LG/p;->B()Z

    .line 850
    .line 851
    .line 852
    move-result p2

    .line 853
    if-nez p2, :cond_22

    .line 854
    .line 855
    goto :goto_14

    .line 856
    :cond_22
    invoke-virtual {p1}, LG/p;->P()V

    .line 857
    .line 858
    .line 859
    goto/16 :goto_17

    .line 860
    .line 861
    :cond_23
    :goto_14
    sget-object p2, LS/n;->a:LS/n;

    .line 862
    .line 863
    sget-object v0, LD/n;->g:Lr/H;

    .line 864
    .line 865
    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/b;->h(LS/q;Lr/H;)LS/q;

    .line 866
    .line 867
    .line 868
    move-result-object p2

    .line 869
    iget-object v0, p0, LD/c;->f:Ljava/lang/Object;

    .line 870
    .line 871
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 872
    .line 873
    if-nez v0, :cond_24

    .line 874
    .line 875
    sget-object v0, LS/b;->p:LS/g;

    .line 876
    .line 877
    goto :goto_15

    .line 878
    :cond_24
    sget-object v0, LS/b;->q:LS/g;

    .line 879
    .line 880
    :goto_15
    new-instance v1, Landroidx/compose/foundation/layout/HorizontalAlignElement;

    .line 881
    .line 882
    invoke-direct {v1, v0}, Landroidx/compose/foundation/layout/HorizontalAlignElement;-><init>(LS/g;)V

    .line 883
    .line 884
    .line 885
    invoke-interface {p2, v1}, LS/q;->i(LS/q;)LS/q;

    .line 886
    .line 887
    .line 888
    move-result-object p2

    .line 889
    sget-object v0, LS/b;->d:LS/i;

    .line 890
    .line 891
    const/4 v1, 0x0

    .line 892
    invoke-static {v0, v1}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 893
    .line 894
    .line 895
    move-result-object v0

    .line 896
    iget v2, p1, LG/p;->P:I

    .line 897
    .line 898
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 899
    .line 900
    .line 901
    move-result-object v3

    .line 902
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 903
    .line 904
    .line 905
    move-result-object p2

    .line 906
    sget-object v4, Lq0/j;->c:Lq0/i;

    .line 907
    .line 908
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 909
    .line 910
    .line 911
    sget-object v4, Lq0/i;->b:Lq0/n;

    .line 912
    .line 913
    invoke-virtual {p1}, LG/p;->Y()V

    .line 914
    .line 915
    .line 916
    iget-boolean v5, p1, LG/p;->O:Z

    .line 917
    .line 918
    if-eqz v5, :cond_25

    .line 919
    .line 920
    invoke-virtual {p1, v4}, LG/p;->l(Lq0/n;)V

    .line 921
    .line 922
    .line 923
    goto :goto_16

    .line 924
    :cond_25
    invoke-virtual {p1}, LG/p;->h0()V

    .line 925
    .line 926
    .line 927
    :goto_16
    sget-object v4, Lq0/i;->e:Lq0/h;

    .line 928
    .line 929
    invoke-static {p1, v0, v4}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 930
    .line 931
    .line 932
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 933
    .line 934
    invoke-static {p1, v3, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 935
    .line 936
    .line 937
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 938
    .line 939
    iget-boolean v3, p1, LG/p;->O:Z

    .line 940
    .line 941
    if-nez v3, :cond_26

    .line 942
    .line 943
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 944
    .line 945
    .line 946
    move-result-object v3

    .line 947
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 948
    .line 949
    .line 950
    move-result-object v4

    .line 951
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 952
    .line 953
    .line 954
    move-result v3

    .line 955
    if-nez v3, :cond_27

    .line 956
    .line 957
    :cond_26
    invoke-static {v2, p1, v2, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 958
    .line 959
    .line 960
    :cond_27
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 961
    .line 962
    invoke-static {p1, p2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 963
    .line 964
    .line 965
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 966
    .line 967
    .line 968
    move-result-object p2

    .line 969
    iget-object v0, p0, LD/c;->g:Ljava/lang/Object;

    .line 970
    .line 971
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 972
    .line 973
    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 974
    .line 975
    .line 976
    const/4 p2, 0x1

    .line 977
    invoke-virtual {p1, p2}, LG/p;->p(Z)V

    .line 978
    .line 979
    .line 980
    :goto_17
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 981
    .line 982
    return-object p1

    .line 983
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
