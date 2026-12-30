.class public final Ln/y;
.super Lr0/A0;
.source "SourceFile"

# interfaces
.implements LW/e;


# instance fields
.field public final synthetic b:I

.field public final c:Ln/m;

.field public final d:Ln/z;

.field public e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ln/m;Ln/z;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ln/y;->b:I

    sget-object v0, Lr0/n;->k:Lr0/n;

    .line 1
    invoke-direct {p0, v0}, Lr0/A0;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 2
    iput-object p1, p0, Ln/y;->c:Ln/m;

    .line 3
    iput-object p2, p0, Ln/y;->d:Ln/z;

    return-void
.end method

.method public constructor <init>(Ln/m;Ln/z;Ln/a0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ln/y;->b:I

    sget-object v0, Lr0/n;->k:Lr0/n;

    .line 4
    invoke-direct {p0, v0}, Lr0/A0;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 5
    iput-object p1, p0, Ln/y;->c:Ln/m;

    .line 6
    iput-object p2, p0, Ln/y;->d:Ln/z;

    .line 7
    iput-object p3, p0, Ln/y;->e:Ljava/lang/Object;

    return-void
.end method

.method public static k(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p0, v0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Landroid/graphics/Canvas;->save()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p2, p0}, Landroid/graphics/Canvas;->rotate(F)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    invoke-virtual {p2, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 23
    .line 24
    .line 25
    return p0
.end method

.method public static l(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z
    .locals 1

    .line 1
    invoke-virtual {p4}, Landroid/graphics/Canvas;->save()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p4, p0}, Landroid/graphics/Canvas;->rotate(F)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, p2}, LY/c;->d(J)F

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    invoke-static {p1, p2}, LY/c;->e(J)F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p4, p0, p1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p3, p4}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-virtual {p4, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 24
    .line 25
    .line 26
    return p0
.end method


# virtual methods
.method public final e(Lq0/F;)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget v2, v1, Ln/y;->b:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, Lq0/F;->d:Lb0/b;

    .line 11
    .line 12
    invoke-interface {v2}, Lb0/d;->g()J

    .line 13
    .line 14
    .line 15
    move-result-wide v3

    .line 16
    iget-object v5, v1, Ln/y;->c:Ln/m;

    .line 17
    .line 18
    invoke-virtual {v5, v3, v4}, Ln/m;->l(J)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v2}, Lb0/d;->g()J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    invoke-static {v3, v4}, LY/i;->e(J)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-virtual/range {p1 .. p1}, Lq0/F;->a()V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_19

    .line 35
    .line 36
    :cond_0
    iget-object v3, v5, Ln/m;->f:LG/j0;

    .line 37
    .line 38
    invoke-virtual {v3}, LG/j0;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    sget v3, Ln/u;->a:F

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Lq0/F;->H(F)F

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    iget-object v4, v2, Lb0/b;->e:LF0/n;

    .line 48
    .line 49
    invoke-virtual {v4}, LF0/n;->h()LZ/p;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-static {v4}, LZ/d;->a(LZ/p;)Landroid/graphics/Canvas;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iget-object v6, v1, Ln/y;->d:Ln/z;

    .line 58
    .line 59
    iget-object v7, v6, Ln/z;->d:Landroid/widget/EdgeEffect;

    .line 60
    .line 61
    invoke-static {v7}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    if-nez v7, :cond_2

    .line 66
    .line 67
    iget-object v7, v6, Ln/z;->h:Landroid/widget/EdgeEffect;

    .line 68
    .line 69
    invoke-static {v7}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-nez v7, :cond_2

    .line 74
    .line 75
    iget-object v7, v6, Ln/z;->e:Landroid/widget/EdgeEffect;

    .line 76
    .line 77
    invoke-static {v7}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    if-nez v7, :cond_2

    .line 82
    .line 83
    iget-object v7, v6, Ln/z;->i:Landroid/widget/EdgeEffect;

    .line 84
    .line 85
    invoke-static {v7}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    if-eqz v7, :cond_1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    const/4 v7, 0x0

    .line 93
    goto :goto_1

    .line 94
    :cond_2
    :goto_0
    const/4 v7, 0x1

    .line 95
    :goto_1
    iget-object v10, v6, Ln/z;->f:Landroid/widget/EdgeEffect;

    .line 96
    .line 97
    invoke-static {v10}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    if-nez v10, :cond_4

    .line 102
    .line 103
    iget-object v10, v6, Ln/z;->j:Landroid/widget/EdgeEffect;

    .line 104
    .line 105
    invoke-static {v10}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 106
    .line 107
    .line 108
    move-result v10

    .line 109
    if-nez v10, :cond_4

    .line 110
    .line 111
    iget-object v10, v6, Ln/z;->g:Landroid/widget/EdgeEffect;

    .line 112
    .line 113
    invoke-static {v10}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 114
    .line 115
    .line 116
    move-result v10

    .line 117
    if-nez v10, :cond_4

    .line 118
    .line 119
    iget-object v10, v6, Ln/z;->k:Landroid/widget/EdgeEffect;

    .line 120
    .line 121
    invoke-static {v10}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    if-eqz v10, :cond_3

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_3
    const/4 v10, 0x0

    .line 129
    goto :goto_3

    .line 130
    :cond_4
    :goto_2
    const/4 v10, 0x1

    .line 131
    :goto_3
    if-eqz v7, :cond_5

    .line 132
    .line 133
    if-eqz v10, :cond_5

    .line 134
    .line 135
    invoke-virtual/range {p0 .. p0}, Ln/y;->m()Landroid/graphics/RenderNode;

    .line 136
    .line 137
    .line 138
    move-result-object v11

    .line 139
    invoke-virtual {v4}, Landroid/graphics/Canvas;->getWidth()I

    .line 140
    .line 141
    .line 142
    move-result v12

    .line 143
    invoke-virtual {v4}, Landroid/graphics/Canvas;->getHeight()I

    .line 144
    .line 145
    .line 146
    move-result v13

    .line 147
    invoke-static {v11, v12, v13}, Lc0/f;->j(Landroid/graphics/RenderNode;II)V

    .line 148
    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_5
    if-eqz v7, :cond_6

    .line 152
    .line 153
    invoke-virtual/range {p0 .. p0}, Ln/y;->m()Landroid/graphics/RenderNode;

    .line 154
    .line 155
    .line 156
    move-result-object v11

    .line 157
    invoke-virtual {v4}, Landroid/graphics/Canvas;->getWidth()I

    .line 158
    .line 159
    .line 160
    move-result v12

    .line 161
    invoke-static {v3}, LF1/a;->a0(F)I

    .line 162
    .line 163
    .line 164
    move-result v13

    .line 165
    mul-int/lit8 v13, v13, 0x2

    .line 166
    .line 167
    add-int/2addr v13, v12

    .line 168
    invoke-virtual {v4}, Landroid/graphics/Canvas;->getHeight()I

    .line 169
    .line 170
    .line 171
    move-result v12

    .line 172
    invoke-static {v11, v13, v12}, Lc0/f;->j(Landroid/graphics/RenderNode;II)V

    .line 173
    .line 174
    .line 175
    goto :goto_4

    .line 176
    :cond_6
    if-eqz v10, :cond_2c

    .line 177
    .line 178
    invoke-virtual/range {p0 .. p0}, Ln/y;->m()Landroid/graphics/RenderNode;

    .line 179
    .line 180
    .line 181
    move-result-object v11

    .line 182
    invoke-virtual {v4}, Landroid/graphics/Canvas;->getWidth()I

    .line 183
    .line 184
    .line 185
    move-result v12

    .line 186
    invoke-virtual {v4}, Landroid/graphics/Canvas;->getHeight()I

    .line 187
    .line 188
    .line 189
    move-result v13

    .line 190
    invoke-static {v3}, LF1/a;->a0(F)I

    .line 191
    .line 192
    .line 193
    move-result v14

    .line 194
    mul-int/lit8 v14, v14, 0x2

    .line 195
    .line 196
    add-int/2addr v14, v13

    .line 197
    invoke-static {v11, v12, v14}, Lc0/f;->j(Landroid/graphics/RenderNode;II)V

    .line 198
    .line 199
    .line 200
    :goto_4
    invoke-virtual/range {p0 .. p0}, Ln/y;->m()Landroid/graphics/RenderNode;

    .line 201
    .line 202
    .line 203
    move-result-object v11

    .line 204
    invoke-static {v11}, Lc0/f;->d(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    .line 205
    .line 206
    .line 207
    move-result-object v11

    .line 208
    iget-object v12, v6, Ln/z;->j:Landroid/widget/EdgeEffect;

    .line 209
    .line 210
    invoke-static {v12}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 211
    .line 212
    .line 213
    move-result v12

    .line 214
    const/high16 v13, 0x42b40000    # 90.0f

    .line 215
    .line 216
    if-eqz v12, :cond_8

    .line 217
    .line 218
    iget-object v12, v6, Ln/z;->j:Landroid/widget/EdgeEffect;

    .line 219
    .line 220
    if-nez v12, :cond_7

    .line 221
    .line 222
    invoke-virtual {v6}, Ln/z;->a()Landroid/widget/EdgeEffect;

    .line 223
    .line 224
    .line 225
    move-result-object v12

    .line 226
    iput-object v12, v6, Ln/z;->j:Landroid/widget/EdgeEffect;

    .line 227
    .line 228
    :cond_7
    invoke-static {v13, v12, v11}, Ln/y;->k(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 229
    .line 230
    .line 231
    invoke-virtual {v12}, Landroid/widget/EdgeEffect;->finish()V

    .line 232
    .line 233
    .line 234
    :cond_8
    iget-object v12, v6, Ln/z;->f:Landroid/widget/EdgeEffect;

    .line 235
    .line 236
    invoke-static {v12}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 237
    .line 238
    .line 239
    move-result v12

    .line 240
    sget-object v14, Ln/n;->a:Ln/n;

    .line 241
    .line 242
    const/high16 v15, 0x43870000    # 270.0f

    .line 243
    .line 244
    const/16 v13, 0x1f

    .line 245
    .line 246
    if-eqz v12, :cond_d

    .line 247
    .line 248
    invoke-virtual {v6}, Ln/z;->c()Landroid/widget/EdgeEffect;

    .line 249
    .line 250
    .line 251
    move-result-object v12

    .line 252
    invoke-static {v15, v12, v11}, Ln/y;->k(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 253
    .line 254
    .line 255
    move-result v17

    .line 256
    iget-object v15, v6, Ln/z;->f:Landroid/widget/EdgeEffect;

    .line 257
    .line 258
    invoke-static {v15}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 259
    .line 260
    .line 261
    move-result v15

    .line 262
    if-eqz v15, :cond_c

    .line 263
    .line 264
    invoke-virtual {v5}, Ln/m;->d()J

    .line 265
    .line 266
    .line 267
    move-result-wide v18

    .line 268
    invoke-static/range {v18 .. v19}, LY/c;->e(J)F

    .line 269
    .line 270
    .line 271
    move-result v15

    .line 272
    iget-object v9, v6, Ln/z;->j:Landroid/widget/EdgeEffect;

    .line 273
    .line 274
    if-nez v9, :cond_9

    .line 275
    .line 276
    invoke-virtual {v6}, Ln/z;->a()Landroid/widget/EdgeEffect;

    .line 277
    .line 278
    .line 279
    move-result-object v9

    .line 280
    iput-object v9, v6, Ln/z;->j:Landroid/widget/EdgeEffect;

    .line 281
    .line 282
    :cond_9
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 283
    .line 284
    if-lt v8, v13, :cond_a

    .line 285
    .line 286
    invoke-virtual {v14, v12}, Ln/n;->b(Landroid/widget/EdgeEffect;)F

    .line 287
    .line 288
    .line 289
    move-result v12

    .line 290
    move/from16 v20, v3

    .line 291
    .line 292
    :goto_5
    const/4 v13, 0x1

    .line 293
    goto :goto_6

    .line 294
    :cond_a
    move/from16 v20, v3

    .line 295
    .line 296
    const/4 v12, 0x0

    .line 297
    goto :goto_5

    .line 298
    :goto_6
    int-to-float v3, v13

    .line 299
    sub-float/2addr v3, v15

    .line 300
    const/16 v13, 0x1f

    .line 301
    .line 302
    if-lt v8, v13, :cond_b

    .line 303
    .line 304
    invoke-virtual {v14, v9, v12, v3}, Ln/n;->c(Landroid/widget/EdgeEffect;FF)F

    .line 305
    .line 306
    .line 307
    goto :goto_7

    .line 308
    :cond_b
    invoke-virtual {v9, v12, v3}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 309
    .line 310
    .line 311
    goto :goto_7

    .line 312
    :cond_c
    move/from16 v20, v3

    .line 313
    .line 314
    goto :goto_7

    .line 315
    :cond_d
    move/from16 v20, v3

    .line 316
    .line 317
    const/16 v17, 0x0

    .line 318
    .line 319
    :goto_7
    iget-object v3, v6, Ln/z;->h:Landroid/widget/EdgeEffect;

    .line 320
    .line 321
    invoke-static {v3}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 322
    .line 323
    .line 324
    move-result v3

    .line 325
    const/high16 v8, 0x43340000    # 180.0f

    .line 326
    .line 327
    if-eqz v3, :cond_f

    .line 328
    .line 329
    iget-object v3, v6, Ln/z;->h:Landroid/widget/EdgeEffect;

    .line 330
    .line 331
    if-nez v3, :cond_e

    .line 332
    .line 333
    invoke-virtual {v6}, Ln/z;->a()Landroid/widget/EdgeEffect;

    .line 334
    .line 335
    .line 336
    move-result-object v3

    .line 337
    iput-object v3, v6, Ln/z;->h:Landroid/widget/EdgeEffect;

    .line 338
    .line 339
    :cond_e
    invoke-static {v8, v3, v11}, Ln/y;->k(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 340
    .line 341
    .line 342
    invoke-virtual {v3}, Landroid/widget/EdgeEffect;->finish()V

    .line 343
    .line 344
    .line 345
    :cond_f
    iget-object v3, v6, Ln/z;->d:Landroid/widget/EdgeEffect;

    .line 346
    .line 347
    invoke-static {v3}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 348
    .line 349
    .line 350
    move-result v3

    .line 351
    if-eqz v3, :cond_16

    .line 352
    .line 353
    invoke-virtual {v6}, Ln/z;->e()Landroid/widget/EdgeEffect;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    const/4 v9, 0x0

    .line 358
    invoke-static {v9, v3, v11}, Ln/y;->k(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 359
    .line 360
    .line 361
    move-result v12

    .line 362
    if-nez v12, :cond_11

    .line 363
    .line 364
    if-eqz v17, :cond_10

    .line 365
    .line 366
    goto :goto_8

    .line 367
    :cond_10
    const/4 v13, 0x0

    .line 368
    goto :goto_9

    .line 369
    :cond_11
    :goto_8
    const/4 v13, 0x1

    .line 370
    :goto_9
    iget-object v9, v6, Ln/z;->d:Landroid/widget/EdgeEffect;

    .line 371
    .line 372
    invoke-static {v9}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 373
    .line 374
    .line 375
    move-result v9

    .line 376
    if-eqz v9, :cond_15

    .line 377
    .line 378
    invoke-virtual {v5}, Ln/m;->d()J

    .line 379
    .line 380
    .line 381
    move-result-wide v21

    .line 382
    invoke-static/range {v21 .. v22}, LY/c;->d(J)F

    .line 383
    .line 384
    .line 385
    move-result v9

    .line 386
    iget-object v12, v6, Ln/z;->h:Landroid/widget/EdgeEffect;

    .line 387
    .line 388
    if-nez v12, :cond_12

    .line 389
    .line 390
    invoke-virtual {v6}, Ln/z;->a()Landroid/widget/EdgeEffect;

    .line 391
    .line 392
    .line 393
    move-result-object v12

    .line 394
    iput-object v12, v6, Ln/z;->h:Landroid/widget/EdgeEffect;

    .line 395
    .line 396
    :cond_12
    sget v15, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 397
    .line 398
    const/16 v8, 0x1f

    .line 399
    .line 400
    if-lt v15, v8, :cond_13

    .line 401
    .line 402
    invoke-virtual {v14, v3}, Ln/n;->b(Landroid/widget/EdgeEffect;)F

    .line 403
    .line 404
    .line 405
    move-result v3

    .line 406
    goto :goto_a

    .line 407
    :cond_13
    const/4 v3, 0x0

    .line 408
    :goto_a
    if-lt v15, v8, :cond_14

    .line 409
    .line 410
    invoke-virtual {v14, v12, v3, v9}, Ln/n;->c(Landroid/widget/EdgeEffect;FF)F

    .line 411
    .line 412
    .line 413
    goto :goto_b

    .line 414
    :cond_14
    invoke-virtual {v12, v3, v9}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 415
    .line 416
    .line 417
    :cond_15
    :goto_b
    move/from16 v17, v13

    .line 418
    .line 419
    :cond_16
    iget-object v3, v6, Ln/z;->k:Landroid/widget/EdgeEffect;

    .line 420
    .line 421
    invoke-static {v3}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 422
    .line 423
    .line 424
    move-result v3

    .line 425
    if-eqz v3, :cond_18

    .line 426
    .line 427
    iget-object v3, v6, Ln/z;->k:Landroid/widget/EdgeEffect;

    .line 428
    .line 429
    if-nez v3, :cond_17

    .line 430
    .line 431
    invoke-virtual {v6}, Ln/z;->a()Landroid/widget/EdgeEffect;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    iput-object v3, v6, Ln/z;->k:Landroid/widget/EdgeEffect;

    .line 436
    .line 437
    :cond_17
    const/high16 v8, 0x43870000    # 270.0f

    .line 438
    .line 439
    invoke-static {v8, v3, v11}, Ln/y;->k(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 440
    .line 441
    .line 442
    invoke-virtual {v3}, Landroid/widget/EdgeEffect;->finish()V

    .line 443
    .line 444
    .line 445
    :cond_18
    iget-object v3, v6, Ln/z;->g:Landroid/widget/EdgeEffect;

    .line 446
    .line 447
    invoke-static {v3}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 448
    .line 449
    .line 450
    move-result v3

    .line 451
    if-eqz v3, :cond_1f

    .line 452
    .line 453
    invoke-virtual {v6}, Ln/z;->d()Landroid/widget/EdgeEffect;

    .line 454
    .line 455
    .line 456
    move-result-object v3

    .line 457
    const/high16 v8, 0x42b40000    # 90.0f

    .line 458
    .line 459
    invoke-static {v8, v3, v11}, Ln/y;->k(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 460
    .line 461
    .line 462
    move-result v8

    .line 463
    if-nez v8, :cond_1a

    .line 464
    .line 465
    if-eqz v17, :cond_19

    .line 466
    .line 467
    goto :goto_c

    .line 468
    :cond_19
    const/4 v13, 0x0

    .line 469
    goto :goto_d

    .line 470
    :cond_1a
    :goto_c
    const/4 v13, 0x1

    .line 471
    :goto_d
    iget-object v8, v6, Ln/z;->g:Landroid/widget/EdgeEffect;

    .line 472
    .line 473
    invoke-static {v8}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 474
    .line 475
    .line 476
    move-result v8

    .line 477
    if-eqz v8, :cond_1e

    .line 478
    .line 479
    invoke-virtual {v5}, Ln/m;->d()J

    .line 480
    .line 481
    .line 482
    move-result-wide v8

    .line 483
    invoke-static {v8, v9}, LY/c;->e(J)F

    .line 484
    .line 485
    .line 486
    move-result v8

    .line 487
    iget-object v9, v6, Ln/z;->k:Landroid/widget/EdgeEffect;

    .line 488
    .line 489
    if-nez v9, :cond_1b

    .line 490
    .line 491
    invoke-virtual {v6}, Ln/z;->a()Landroid/widget/EdgeEffect;

    .line 492
    .line 493
    .line 494
    move-result-object v9

    .line 495
    iput-object v9, v6, Ln/z;->k:Landroid/widget/EdgeEffect;

    .line 496
    .line 497
    :cond_1b
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 498
    .line 499
    const/16 v15, 0x1f

    .line 500
    .line 501
    if-lt v12, v15, :cond_1c

    .line 502
    .line 503
    invoke-virtual {v14, v3}, Ln/n;->b(Landroid/widget/EdgeEffect;)F

    .line 504
    .line 505
    .line 506
    move-result v3

    .line 507
    goto :goto_e

    .line 508
    :cond_1c
    const/4 v3, 0x0

    .line 509
    :goto_e
    if-lt v12, v15, :cond_1d

    .line 510
    .line 511
    invoke-virtual {v14, v9, v3, v8}, Ln/n;->c(Landroid/widget/EdgeEffect;FF)F

    .line 512
    .line 513
    .line 514
    goto :goto_f

    .line 515
    :cond_1d
    invoke-virtual {v9, v3, v8}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 516
    .line 517
    .line 518
    :cond_1e
    :goto_f
    move/from16 v17, v13

    .line 519
    .line 520
    :cond_1f
    iget-object v3, v6, Ln/z;->i:Landroid/widget/EdgeEffect;

    .line 521
    .line 522
    invoke-static {v3}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 523
    .line 524
    .line 525
    move-result v3

    .line 526
    if-eqz v3, :cond_21

    .line 527
    .line 528
    iget-object v3, v6, Ln/z;->i:Landroid/widget/EdgeEffect;

    .line 529
    .line 530
    if-nez v3, :cond_20

    .line 531
    .line 532
    invoke-virtual {v6}, Ln/z;->a()Landroid/widget/EdgeEffect;

    .line 533
    .line 534
    .line 535
    move-result-object v3

    .line 536
    iput-object v3, v6, Ln/z;->i:Landroid/widget/EdgeEffect;

    .line 537
    .line 538
    :cond_20
    const/4 v9, 0x0

    .line 539
    invoke-static {v9, v3, v11}, Ln/y;->k(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 540
    .line 541
    .line 542
    invoke-virtual {v3}, Landroid/widget/EdgeEffect;->finish()V

    .line 543
    .line 544
    .line 545
    goto :goto_10

    .line 546
    :cond_21
    const/4 v9, 0x0

    .line 547
    :goto_10
    iget-object v3, v6, Ln/z;->e:Landroid/widget/EdgeEffect;

    .line 548
    .line 549
    invoke-static {v3}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 550
    .line 551
    .line 552
    move-result v3

    .line 553
    if-eqz v3, :cond_28

    .line 554
    .line 555
    invoke-virtual {v6}, Ln/z;->b()Landroid/widget/EdgeEffect;

    .line 556
    .line 557
    .line 558
    move-result-object v3

    .line 559
    const/high16 v8, 0x43340000    # 180.0f

    .line 560
    .line 561
    invoke-static {v8, v3, v11}, Ln/y;->k(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 562
    .line 563
    .line 564
    move-result v8

    .line 565
    if-nez v8, :cond_23

    .line 566
    .line 567
    if-eqz v17, :cond_22

    .line 568
    .line 569
    goto :goto_11

    .line 570
    :cond_22
    const/16 v16, 0x0

    .line 571
    .line 572
    goto :goto_12

    .line 573
    :cond_23
    :goto_11
    const/16 v16, 0x1

    .line 574
    .line 575
    :goto_12
    iget-object v8, v6, Ln/z;->e:Landroid/widget/EdgeEffect;

    .line 576
    .line 577
    invoke-static {v8}, Ln/z;->g(Landroid/widget/EdgeEffect;)Z

    .line 578
    .line 579
    .line 580
    move-result v8

    .line 581
    if-eqz v8, :cond_27

    .line 582
    .line 583
    invoke-virtual {v5}, Ln/m;->d()J

    .line 584
    .line 585
    .line 586
    move-result-wide v12

    .line 587
    invoke-static {v12, v13}, LY/c;->d(J)F

    .line 588
    .line 589
    .line 590
    move-result v8

    .line 591
    iget-object v12, v6, Ln/z;->i:Landroid/widget/EdgeEffect;

    .line 592
    .line 593
    if-nez v12, :cond_24

    .line 594
    .line 595
    invoke-virtual {v6}, Ln/z;->a()Landroid/widget/EdgeEffect;

    .line 596
    .line 597
    .line 598
    move-result-object v12

    .line 599
    iput-object v12, v6, Ln/z;->i:Landroid/widget/EdgeEffect;

    .line 600
    .line 601
    :cond_24
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 602
    .line 603
    const/16 v13, 0x1f

    .line 604
    .line 605
    if-lt v6, v13, :cond_25

    .line 606
    .line 607
    invoke-virtual {v14, v3}, Ln/n;->b(Landroid/widget/EdgeEffect;)F

    .line 608
    .line 609
    .line 610
    move-result v3

    .line 611
    :goto_13
    const/4 v15, 0x1

    .line 612
    goto :goto_14

    .line 613
    :cond_25
    move v3, v9

    .line 614
    goto :goto_13

    .line 615
    :goto_14
    int-to-float v15, v15

    .line 616
    sub-float/2addr v15, v8

    .line 617
    if-lt v6, v13, :cond_26

    .line 618
    .line 619
    invoke-virtual {v14, v12, v3, v15}, Ln/n;->c(Landroid/widget/EdgeEffect;FF)F

    .line 620
    .line 621
    .line 622
    goto :goto_15

    .line 623
    :cond_26
    invoke-virtual {v12, v3, v15}, Landroid/widget/EdgeEffect;->onPull(FF)V

    .line 624
    .line 625
    .line 626
    :cond_27
    :goto_15
    move/from16 v17, v16

    .line 627
    .line 628
    :cond_28
    if-eqz v17, :cond_29

    .line 629
    .line 630
    invoke-virtual {v5}, Ln/m;->g()V

    .line 631
    .line 632
    .line 633
    :cond_29
    if-eqz v10, :cond_2a

    .line 634
    .line 635
    move v3, v9

    .line 636
    goto :goto_16

    .line 637
    :cond_2a
    move/from16 v3, v20

    .line 638
    .line 639
    :goto_16
    if-eqz v7, :cond_2b

    .line 640
    .line 641
    goto :goto_17

    .line 642
    :cond_2b
    move/from16 v9, v20

    .line 643
    .line 644
    :goto_17
    invoke-virtual/range {p1 .. p1}, Lq0/F;->getLayoutDirection()LL0/k;

    .line 645
    .line 646
    .line 647
    move-result-object v5

    .line 648
    new-instance v6, LZ/c;

    .line 649
    .line 650
    invoke-direct {v6}, LZ/c;-><init>()V

    .line 651
    .line 652
    .line 653
    iput-object v11, v6, LZ/c;->a:Landroid/graphics/Canvas;

    .line 654
    .line 655
    invoke-interface {v2}, Lb0/d;->g()J

    .line 656
    .line 657
    .line 658
    move-result-wide v7

    .line 659
    iget-object v10, v2, Lb0/b;->e:LF0/n;

    .line 660
    .line 661
    invoke-virtual {v10}, LF0/n;->j()LL0/b;

    .line 662
    .line 663
    .line 664
    move-result-object v10

    .line 665
    iget-object v11, v2, Lb0/b;->e:LF0/n;

    .line 666
    .line 667
    invoke-virtual {v11}, LF0/n;->n()LL0/k;

    .line 668
    .line 669
    .line 670
    move-result-object v11

    .line 671
    iget-object v12, v2, Lb0/b;->e:LF0/n;

    .line 672
    .line 673
    invoke-virtual {v12}, LF0/n;->h()LZ/p;

    .line 674
    .line 675
    .line 676
    move-result-object v12

    .line 677
    iget-object v13, v2, Lb0/b;->e:LF0/n;

    .line 678
    .line 679
    invoke-virtual {v13}, LF0/n;->p()J

    .line 680
    .line 681
    .line 682
    move-result-wide v13

    .line 683
    iget-object v15, v2, Lb0/b;->e:LF0/n;

    .line 684
    .line 685
    iget-object v1, v15, LF0/n;->a:Ljava/lang/Object;

    .line 686
    .line 687
    check-cast v1, Lc0/b;

    .line 688
    .line 689
    invoke-virtual {v15, v0}, LF0/n;->x(LL0/b;)V

    .line 690
    .line 691
    .line 692
    invoke-virtual {v15, v5}, LF0/n;->z(LL0/k;)V

    .line 693
    .line 694
    .line 695
    invoke-virtual {v15, v6}, LF0/n;->w(LZ/p;)V

    .line 696
    .line 697
    .line 698
    invoke-virtual {v15, v7, v8}, LF0/n;->A(J)V

    .line 699
    .line 700
    .line 701
    const/4 v5, 0x0

    .line 702
    iput-object v5, v15, LF0/n;->a:Ljava/lang/Object;

    .line 703
    .line 704
    invoke-virtual {v6}, LZ/c;->h()V

    .line 705
    .line 706
    .line 707
    :try_start_0
    iget-object v5, v2, Lb0/b;->e:LF0/n;

    .line 708
    .line 709
    iget-object v5, v5, LF0/n;->b:Ljava/lang/Object;

    .line 710
    .line 711
    check-cast v5, LA/Z;

    .line 712
    .line 713
    invoke-virtual {v5, v3, v9}, LA/Z;->C(FF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 714
    .line 715
    .line 716
    :try_start_1
    invoke-virtual/range {p1 .. p1}, Lq0/F;->a()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 717
    .line 718
    .line 719
    :try_start_2
    iget-object v0, v2, Lb0/b;->e:LF0/n;

    .line 720
    .line 721
    iget-object v0, v0, LF0/n;->b:Ljava/lang/Object;

    .line 722
    .line 723
    check-cast v0, LA/Z;

    .line 724
    .line 725
    neg-float v3, v3

    .line 726
    neg-float v5, v9

    .line 727
    invoke-virtual {v0, v3, v5}, LA/Z;->C(FF)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 728
    .line 729
    .line 730
    invoke-virtual {v6}, LZ/c;->b()V

    .line 731
    .line 732
    .line 733
    iget-object v0, v2, Lb0/b;->e:LF0/n;

    .line 734
    .line 735
    invoke-virtual {v0, v10}, LF0/n;->x(LL0/b;)V

    .line 736
    .line 737
    .line 738
    invoke-virtual {v0, v11}, LF0/n;->z(LL0/k;)V

    .line 739
    .line 740
    .line 741
    invoke-virtual {v0, v12}, LF0/n;->w(LZ/p;)V

    .line 742
    .line 743
    .line 744
    invoke-virtual {v0, v13, v14}, LF0/n;->A(J)V

    .line 745
    .line 746
    .line 747
    iput-object v1, v0, LF0/n;->a:Ljava/lang/Object;

    .line 748
    .line 749
    invoke-virtual/range {p0 .. p0}, Ln/y;->m()Landroid/graphics/RenderNode;

    .line 750
    .line 751
    .line 752
    move-result-object v0

    .line 753
    invoke-static {v0}, Lc0/f;->g(Landroid/graphics/RenderNode;)V

    .line 754
    .line 755
    .line 756
    invoke-virtual {v4}, Landroid/graphics/Canvas;->save()I

    .line 757
    .line 758
    .line 759
    move-result v0

    .line 760
    invoke-virtual {v4, v3, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 761
    .line 762
    .line 763
    invoke-virtual/range {p0 .. p0}, Ln/y;->m()Landroid/graphics/RenderNode;

    .line 764
    .line 765
    .line 766
    move-result-object v1

    .line 767
    invoke-static {v4, v1}, Lc0/f;->f(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 768
    .line 769
    .line 770
    invoke-virtual {v4, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 771
    .line 772
    .line 773
    goto :goto_19

    .line 774
    :catchall_0
    move-exception v0

    .line 775
    goto :goto_18

    .line 776
    :catchall_1
    move-exception v0

    .line 777
    move-object v4, v0

    .line 778
    :try_start_3
    iget-object v0, v2, Lb0/b;->e:LF0/n;

    .line 779
    .line 780
    iget-object v0, v0, LF0/n;->b:Ljava/lang/Object;

    .line 781
    .line 782
    check-cast v0, LA/Z;

    .line 783
    .line 784
    neg-float v3, v3

    .line 785
    neg-float v5, v9

    .line 786
    invoke-virtual {v0, v3, v5}, LA/Z;->C(FF)V

    .line 787
    .line 788
    .line 789
    throw v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 790
    :goto_18
    invoke-virtual {v6}, LZ/c;->b()V

    .line 791
    .line 792
    .line 793
    iget-object v2, v2, Lb0/b;->e:LF0/n;

    .line 794
    .line 795
    invoke-virtual {v2, v10}, LF0/n;->x(LL0/b;)V

    .line 796
    .line 797
    .line 798
    invoke-virtual {v2, v11}, LF0/n;->z(LL0/k;)V

    .line 799
    .line 800
    .line 801
    invoke-virtual {v2, v12}, LF0/n;->w(LZ/p;)V

    .line 802
    .line 803
    .line 804
    invoke-virtual {v2, v13, v14}, LF0/n;->A(J)V

    .line 805
    .line 806
    .line 807
    iput-object v1, v2, LF0/n;->a:Ljava/lang/Object;

    .line 808
    .line 809
    throw v0

    .line 810
    :cond_2c
    invoke-virtual/range {p1 .. p1}, Lq0/F;->a()V

    .line 811
    .line 812
    .line 813
    :goto_19
    return-void

    .line 814
    :pswitch_0
    iget-object v1, v0, Lq0/F;->d:Lb0/b;

    .line 815
    .line 816
    invoke-interface {v1}, Lb0/d;->g()J

    .line 817
    .line 818
    .line 819
    move-result-wide v2

    .line 820
    move-object/from16 v4, p0

    .line 821
    .line 822
    iget-object v5, v4, Ln/y;->c:Ln/m;

    .line 823
    .line 824
    invoke-virtual {v5, v2, v3}, Ln/m;->l(J)V

    .line 825
    .line 826
    .line 827
    invoke-interface {v1}, Lb0/d;->g()J

    .line 828
    .line 829
    .line 830
    move-result-wide v2

    .line 831
    invoke-static {v2, v3}, LY/i;->e(J)Z

    .line 832
    .line 833
    .line 834
    move-result v2

    .line 835
    if-eqz v2, :cond_2d

    .line 836
    .line 837
    invoke-virtual/range {p1 .. p1}, Lq0/F;->a()V

    .line 838
    .line 839
    .line 840
    goto/16 :goto_1f

    .line 841
    .line 842
    :cond_2d
    invoke-virtual/range {p1 .. p1}, Lq0/F;->a()V

    .line 843
    .line 844
    .line 845
    iget-object v2, v5, Ln/m;->f:LG/j0;

    .line 846
    .line 847
    invoke-virtual {v2}, LG/j0;->getValue()Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    iget-object v2, v1, Lb0/b;->e:LF0/n;

    .line 851
    .line 852
    invoke-virtual {v2}, LF0/n;->h()LZ/p;

    .line 853
    .line 854
    .line 855
    move-result-object v2

    .line 856
    invoke-static {v2}, LZ/d;->a(LZ/p;)Landroid/graphics/Canvas;

    .line 857
    .line 858
    .line 859
    move-result-object v2

    .line 860
    iget-object v3, v4, Ln/y;->d:Ln/z;

    .line 861
    .line 862
    iget-object v6, v3, Ln/z;->f:Landroid/widget/EdgeEffect;

    .line 863
    .line 864
    invoke-static {v6}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 865
    .line 866
    .line 867
    move-result v6

    .line 868
    iget-object v7, v4, Ln/y;->e:Ljava/lang/Object;

    .line 869
    .line 870
    check-cast v7, Ln/a0;

    .line 871
    .line 872
    iget-object v7, v7, Ln/a0;->b:Lr/H;

    .line 873
    .line 874
    const/4 v8, 0x0

    .line 875
    if-eqz v6, :cond_2e

    .line 876
    .line 877
    invoke-virtual {v3}, Ln/z;->c()Landroid/widget/EdgeEffect;

    .line 878
    .line 879
    .line 880
    move-result-object v6

    .line 881
    invoke-interface {v1}, Lb0/d;->g()J

    .line 882
    .line 883
    .line 884
    move-result-wide v9

    .line 885
    invoke-static {v9, v10}, LY/i;->b(J)F

    .line 886
    .line 887
    .line 888
    move-result v9

    .line 889
    neg-float v9, v9

    .line 890
    invoke-virtual/range {p1 .. p1}, Lq0/F;->getLayoutDirection()LL0/k;

    .line 891
    .line 892
    .line 893
    move-result-object v10

    .line 894
    invoke-virtual {v7, v10}, Lr/H;->b(LL0/k;)F

    .line 895
    .line 896
    .line 897
    move-result v10

    .line 898
    invoke-virtual {v0, v10}, Lq0/F;->H(F)F

    .line 899
    .line 900
    .line 901
    move-result v10

    .line 902
    invoke-static {v9, v10}, LY/d;->z(FF)J

    .line 903
    .line 904
    .line 905
    move-result-wide v9

    .line 906
    const/high16 v11, 0x43870000    # 270.0f

    .line 907
    .line 908
    invoke-static {v11, v9, v10, v6, v2}, Ln/y;->l(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 909
    .line 910
    .line 911
    move-result v6

    .line 912
    goto :goto_1a

    .line 913
    :cond_2e
    move v6, v8

    .line 914
    :goto_1a
    iget-object v9, v3, Ln/z;->d:Landroid/widget/EdgeEffect;

    .line 915
    .line 916
    invoke-static {v9}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 917
    .line 918
    .line 919
    move-result v9

    .line 920
    const/4 v10, 0x0

    .line 921
    const/4 v11, 0x1

    .line 922
    if-eqz v9, :cond_31

    .line 923
    .line 924
    invoke-virtual {v3}, Ln/z;->e()Landroid/widget/EdgeEffect;

    .line 925
    .line 926
    .line 927
    move-result-object v9

    .line 928
    invoke-virtual {v7}, Lr/H;->d()F

    .line 929
    .line 930
    .line 931
    move-result v12

    .line 932
    invoke-virtual {v0, v12}, Lq0/F;->H(F)F

    .line 933
    .line 934
    .line 935
    move-result v12

    .line 936
    invoke-static {v10, v12}, LY/d;->z(FF)J

    .line 937
    .line 938
    .line 939
    move-result-wide v12

    .line 940
    invoke-static {v10, v12, v13, v9, v2}, Ln/y;->l(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 941
    .line 942
    .line 943
    move-result v9

    .line 944
    if-nez v9, :cond_30

    .line 945
    .line 946
    if-eqz v6, :cond_2f

    .line 947
    .line 948
    goto :goto_1b

    .line 949
    :cond_2f
    move v6, v8

    .line 950
    goto :goto_1c

    .line 951
    :cond_30
    :goto_1b
    move v6, v11

    .line 952
    :cond_31
    :goto_1c
    iget-object v9, v3, Ln/z;->g:Landroid/widget/EdgeEffect;

    .line 953
    .line 954
    invoke-static {v9}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 955
    .line 956
    .line 957
    move-result v9

    .line 958
    if-eqz v9, :cond_34

    .line 959
    .line 960
    invoke-virtual {v3}, Ln/z;->d()Landroid/widget/EdgeEffect;

    .line 961
    .line 962
    .line 963
    move-result-object v9

    .line 964
    invoke-interface {v1}, Lb0/d;->g()J

    .line 965
    .line 966
    .line 967
    move-result-wide v12

    .line 968
    invoke-static {v12, v13}, LY/i;->d(J)F

    .line 969
    .line 970
    .line 971
    move-result v12

    .line 972
    invoke-static {v12}, LF1/a;->a0(F)I

    .line 973
    .line 974
    .line 975
    move-result v12

    .line 976
    invoke-virtual/range {p1 .. p1}, Lq0/F;->getLayoutDirection()LL0/k;

    .line 977
    .line 978
    .line 979
    move-result-object v13

    .line 980
    invoke-virtual {v7, v13}, Lr/H;->c(LL0/k;)F

    .line 981
    .line 982
    .line 983
    move-result v13

    .line 984
    int-to-float v12, v12

    .line 985
    neg-float v12, v12

    .line 986
    invoke-virtual {v0, v13}, Lq0/F;->H(F)F

    .line 987
    .line 988
    .line 989
    move-result v13

    .line 990
    add-float/2addr v13, v12

    .line 991
    invoke-static {v10, v13}, LY/d;->z(FF)J

    .line 992
    .line 993
    .line 994
    move-result-wide v12

    .line 995
    const/high16 v10, 0x42b40000    # 90.0f

    .line 996
    .line 997
    invoke-static {v10, v12, v13, v9, v2}, Ln/y;->l(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 998
    .line 999
    .line 1000
    move-result v9

    .line 1001
    if-nez v9, :cond_33

    .line 1002
    .line 1003
    if-eqz v6, :cond_32

    .line 1004
    .line 1005
    goto :goto_1d

    .line 1006
    :cond_32
    move v6, v8

    .line 1007
    goto :goto_1e

    .line 1008
    :cond_33
    :goto_1d
    move v6, v11

    .line 1009
    :cond_34
    :goto_1e
    iget-object v9, v3, Ln/z;->e:Landroid/widget/EdgeEffect;

    .line 1010
    .line 1011
    invoke-static {v9}, Ln/z;->f(Landroid/widget/EdgeEffect;)Z

    .line 1012
    .line 1013
    .line 1014
    move-result v9

    .line 1015
    if-eqz v9, :cond_37

    .line 1016
    .line 1017
    invoke-virtual {v3}, Ln/z;->b()Landroid/widget/EdgeEffect;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v3

    .line 1021
    invoke-virtual {v7}, Lr/H;->a()F

    .line 1022
    .line 1023
    .line 1024
    move-result v7

    .line 1025
    invoke-virtual {v0, v7}, Lq0/F;->H(F)F

    .line 1026
    .line 1027
    .line 1028
    move-result v0

    .line 1029
    invoke-interface {v1}, Lb0/d;->g()J

    .line 1030
    .line 1031
    .line 1032
    move-result-wide v9

    .line 1033
    invoke-static {v9, v10}, LY/i;->d(J)F

    .line 1034
    .line 1035
    .line 1036
    move-result v7

    .line 1037
    neg-float v7, v7

    .line 1038
    invoke-interface {v1}, Lb0/d;->g()J

    .line 1039
    .line 1040
    .line 1041
    move-result-wide v9

    .line 1042
    invoke-static {v9, v10}, LY/i;->b(J)F

    .line 1043
    .line 1044
    .line 1045
    move-result v1

    .line 1046
    neg-float v1, v1

    .line 1047
    add-float/2addr v1, v0

    .line 1048
    invoke-static {v7, v1}, LY/d;->z(FF)J

    .line 1049
    .line 1050
    .line 1051
    move-result-wide v0

    .line 1052
    const/high16 v7, 0x43340000    # 180.0f

    .line 1053
    .line 1054
    invoke-static {v7, v0, v1, v3, v2}, Ln/y;->l(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z

    .line 1055
    .line 1056
    .line 1057
    move-result v0

    .line 1058
    if-nez v0, :cond_35

    .line 1059
    .line 1060
    if-eqz v6, :cond_36

    .line 1061
    .line 1062
    :cond_35
    move v8, v11

    .line 1063
    :cond_36
    move v6, v8

    .line 1064
    :cond_37
    if-eqz v6, :cond_38

    .line 1065
    .line 1066
    invoke-virtual {v5}, Ln/m;->g()V

    .line 1067
    .line 1068
    .line 1069
    :cond_38
    :goto_1f
    return-void

    .line 1070
    nop

    .line 1071
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public m()Landroid/graphics/RenderNode;
    .locals 1

    .line 1
    iget-object v0, p0, Ln/y;->e:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/graphics/RenderNode;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lc0/f;->e()Landroid/graphics/RenderNode;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Ln/y;->e:Ljava/lang/Object;

    .line 12
    .line 13
    :cond_0
    return-object v0
.end method
