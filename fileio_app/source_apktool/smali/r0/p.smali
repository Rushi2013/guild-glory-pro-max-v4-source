.class public final synthetic Lr0/p;
.super LD1/g;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V
    .locals 7

    .line 1
    iput p7, p0, Lr0/p;->l:I

    move-object v0, p0

    move v1, p1

    move v2, p6

    move-object v3, p3

    move-object v4, p2

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, LD1/g;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Lr0/p;->l:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Li0/b;

    .line 7
    .line 8
    iget-object p1, p1, Li0/b;->a:Landroid/view/KeyEvent;

    .line 9
    .line 10
    iget-object v0, p0, LD1/c;->e:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lw/d0;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x1

    .line 23
    if-nez v1, :cond_4

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getUnicodeChar()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-static {v1}, Ljava/lang/Character;->isISOControl(I)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_4

    .line 34
    .line 35
    iget-object v1, v0, Lw/d0;->i:Lw/D;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getUnicodeChar()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    const/high16 v5, -0x80000000

    .line 45
    .line 46
    and-int/2addr v5, v4

    .line 47
    if-eqz v5, :cond_0

    .line 48
    .line 49
    const v5, 0x7fffffff

    .line 50
    .line 51
    .line 52
    and-int/2addr v4, v5

    .line 53
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iput-object v4, v1, Lw/D;->a:Ljava/lang/Integer;

    .line 58
    .line 59
    move-object v5, v2

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    iget-object v5, v1, Lw/D;->a:Ljava/lang/Integer;

    .line 62
    .line 63
    if-eqz v5, :cond_2

    .line 64
    .line 65
    iput-object v2, v1, Lw/D;->a:Ljava/lang/Integer;

    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    invoke-static {v1, v4}, Landroid/view/KeyCharacterMap;->getDeadChar(II)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    if-nez v1, :cond_1

    .line 80
    .line 81
    move-object v5, v2

    .line 82
    :cond_1
    if-nez v5, :cond_3

    .line 83
    .line 84
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    goto :goto_0

    .line 89
    :cond_2
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    :cond_3
    :goto_0
    if-eqz v5, :cond_4

    .line 94
    .line 95
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    new-instance v4, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->appendCodePoint(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    new-instance v4, LF0/a;

    .line 113
    .line 114
    invoke-direct {v4, v1, v3}, LF0/a;-><init>(Ljava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_4
    move-object v4, v2

    .line 119
    :goto_1
    iget-object v1, v0, Lw/d0;->f:LA/k0;

    .line 120
    .line 121
    iget-boolean v5, v0, Lw/d0;->d:Z

    .line 122
    .line 123
    const/4 v6, 0x0

    .line 124
    if-eqz v4, :cond_6

    .line 125
    .line 126
    if-eqz v5, :cond_5

    .line 127
    .line 128
    invoke-static {v4}, LY/f;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {v0, p1}, Lw/d0;->a(Ljava/util/List;)V

    .line 133
    .line 134
    .line 135
    iput-object v2, v1, LA/k0;->a:Ljava/lang/Float;

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_5
    move v3, v6

    .line 139
    :goto_2
    move v6, v3

    .line 140
    goto :goto_3

    .line 141
    :cond_6
    invoke-static {p1}, Li0/c;->A(Landroid/view/KeyEvent;)I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    const/4 v4, 0x2

    .line 146
    invoke-static {v2, v4}, LY/h;->o(II)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    if-nez v2, :cond_7

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_7
    iget-object v2, v0, Lw/d0;->j:Lw/J;

    .line 154
    .line 155
    invoke-interface {v2, p1}, Lw/J;->a(Landroid/view/KeyEvent;)I

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    if-eqz p1, :cond_c

    .line 160
    .line 161
    const/4 v2, 0x1

    .line 162
    const/4 v4, 0x0

    .line 163
    packed-switch p1, :pswitch_data_1

    .line 164
    .line 165
    .line 166
    const/4 p1, 0x0

    .line 167
    throw p1

    .line 168
    :pswitch_0
    move v2, v4

    .line 169
    :pswitch_1
    if-eqz v2, :cond_8

    .line 170
    .line 171
    if-nez v5, :cond_8

    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_8
    new-instance v2, LD1/p;

    .line 175
    .line 176
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 177
    .line 178
    .line 179
    iput-boolean v3, v2, LD1/p;->d:Z

    .line 180
    .line 181
    new-instance v4, LG/r0;

    .line 182
    .line 183
    invoke-direct {v4, p1, v0, v2}, LG/r0;-><init>(ILw/d0;LD1/p;)V

    .line 184
    .line 185
    .line 186
    new-instance p1, LA/W;

    .line 187
    .line 188
    iget-object v5, v0, Lw/d0;->a:Lw/Q;

    .line 189
    .line 190
    invoke-virtual {v5}, Lw/Q;->d()Lw/p0;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    iget-object v6, v0, Lw/d0;->c:LF0/y;

    .line 195
    .line 196
    iget-object v7, v0, Lw/d0;->g:LD/N;

    .line 197
    .line 198
    invoke-direct {p1, v6, v7, v5, v1}, LA/W;-><init>(LF0/y;LD/N;Lw/p0;LA/k0;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v4, p1}, LG/r0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    iget-wide v4, p1, LA/W;->f:J

    .line 205
    .line 206
    iget-wide v7, v6, LF0/y;->b:J

    .line 207
    .line 208
    invoke-static {v4, v5, v7, v8}, Lz0/F;->a(JJ)Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-eqz v1, :cond_9

    .line 213
    .line 214
    iget-object v1, p1, LA/W;->g:Lz0/f;

    .line 215
    .line 216
    iget-object v4, v6, LF0/y;->a:Lz0/f;

    .line 217
    .line 218
    invoke-static {v1, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    if-nez v1, :cond_a

    .line 223
    .line 224
    :cond_9
    iget-wide v4, p1, LA/W;->f:J

    .line 225
    .line 226
    iget-object p1, p1, LA/W;->g:Lz0/f;

    .line 227
    .line 228
    const/4 v1, 0x4

    .line 229
    invoke-static {v6, p1, v4, v5, v1}, LF0/y;->a(LF0/y;Lz0/f;JI)LF0/y;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    iget-object v1, v0, Lw/d0;->k:Lkotlin/jvm/functions/Function1;

    .line 234
    .line 235
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    :cond_a
    iget-object p1, v0, Lw/d0;->h:Lw/q0;

    .line 239
    .line 240
    if-eqz p1, :cond_b

    .line 241
    .line 242
    iput-boolean v3, p1, Lw/q0;->f:Z

    .line 243
    .line 244
    :cond_b
    iget-boolean v6, v2, LD1/p;->d:Z

    .line 245
    .line 246
    :cond_c
    :goto_3
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    return-object p1

    .line 251
    :pswitch_2
    check-cast p1, LX/b;

    .line 252
    .line 253
    iget p1, p1, LX/b;->a:I

    .line 254
    .line 255
    iget-object v0, p0, LD1/c;->e:Ljava/lang/Object;

    .line 256
    .line 257
    check-cast v0, Lr0/w;

    .line 258
    .line 259
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    const/4 v1, 0x7

    .line 263
    invoke-static {p1, v1}, LX/b;->a(II)Z

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    const/4 v2, 0x0

    .line 268
    if-nez v1, :cond_11

    .line 269
    .line 270
    const/16 v1, 0x8

    .line 271
    .line 272
    invoke-static {p1, v1}, LX/b;->a(II)Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-eqz v1, :cond_d

    .line 277
    .line 278
    goto :goto_6

    .line 279
    :cond_d
    invoke-static {p1}, LX/d;->J(I)Ljava/lang/Integer;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    if-eqz p1, :cond_10

    .line 284
    .line 285
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 286
    .line 287
    .line 288
    move-result p1

    .line 289
    invoke-virtual {v0}, Lr0/w;->x()LY/e;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    if-eqz v1, :cond_e

    .line 294
    .line 295
    invoke-static {v1}, LZ/J;->z(LY/e;)Landroid/graphics/Rect;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    goto :goto_4

    .line 300
    :cond_e
    const/4 v1, 0x0

    .line 301
    :goto_4
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    .line 302
    .line 303
    .line 304
    move-result-object v3

    .line 305
    if-nez v1, :cond_f

    .line 306
    .line 307
    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    invoke-virtual {v3, v0, v4, p1}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    goto :goto_5

    .line 316
    :cond_f
    invoke-virtual {v3, v0, v1, p1}, Landroid/view/FocusFinder;->findNextFocusFromRect(Landroid/view/ViewGroup;Landroid/graphics/Rect;I)Landroid/view/View;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    :goto_5
    if-eqz v0, :cond_11

    .line 321
    .line 322
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 323
    .line 324
    .line 325
    move-result-object p1

    .line 326
    invoke-static {v0, p1, v1}, LX/d;->E(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z

    .line 327
    .line 328
    .line 329
    move-result v2

    .line 330
    goto :goto_6

    .line 331
    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 332
    .line 333
    const-string v0, "Invalid focus direction"

    .line 334
    .line 335
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    throw p1

    .line 339
    :cond_11
    :goto_6
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    return-object p1

    .line 344
    :pswitch_3
    check-cast p1, Lkotlin/jvm/functions/Function0;

    .line 345
    .line 346
    iget-object v0, p0, LD1/c;->e:Ljava/lang/Object;

    .line 347
    .line 348
    check-cast v0, Lr0/w;

    .line 349
    .line 350
    iget-object v0, v0, Lr0/w;->s0:LI/d;

    .line 351
    .line 352
    invoke-virtual {v0, p1}, LI/d;->h(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    if-nez v1, :cond_12

    .line 357
    .line 358
    invoke-virtual {v0, p1}, LI/d;->b(Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    :cond_12
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 362
    .line 363
    return-object p1

    .line 364
    nop

    .line 365
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
    .end packed-switch

    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method
