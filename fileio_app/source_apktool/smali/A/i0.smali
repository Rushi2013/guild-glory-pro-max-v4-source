.class public final LA/i0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LL0/b;

.field public final synthetic g:LG/c0;


# direct methods
.method public synthetic constructor <init>(LL0/b;LG/c0;I)V
    .locals 0

    .line 1
    iput p3, p0, LA/i0;->e:I

    iput-object p1, p0, LA/i0;->f:LL0/b;

    iput-object p2, p0, LA/i0;->g:LG/c0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget v0, p0, LA/i0;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lkotlin/jvm/functions/Function0;

    .line 7
    .line 8
    sget-object v0, LS/n;->a:LS/n;

    .line 9
    .line 10
    new-instance v2, LA/h0;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v2, v1, p1}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance v4, LA/i0;

    .line 17
    .line 18
    iget-object p1, p0, LA/i0;->f:LL0/b;

    .line 19
    .line 20
    iget-object v1, p0, LA/i0;->g:LG/c0;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v4, p1, v1, v3}, LA/i0;-><init>(LL0/b;LG/c0;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Ln/U;->a()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    const/16 v1, 0x1c

    .line 35
    .line 36
    if-ne p1, v1, :cond_0

    .line 37
    .line 38
    sget-object p1, Ln/g0;->a:Ln/g0;

    .line 39
    .line 40
    :goto_0
    move-object v12, p1

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    sget-object p1, Ln/i0;->a:Ln/i0;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :goto_1
    invoke-static {}, Ln/U;->a()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    new-instance v0, Landroidx/compose/foundation/MagnifierElement;

    .line 52
    .line 53
    const-wide v7, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    const/high16 v9, 0x7fc00000    # Float.NaN

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    const/high16 v5, 0x7fc00000    # Float.NaN

    .line 62
    .line 63
    const/4 v6, 0x1

    .line 64
    const/high16 v10, 0x7fc00000    # Float.NaN

    .line 65
    .line 66
    const/4 v11, 0x1

    .line 67
    move-object v1, v0

    .line 68
    invoke-direct/range {v1 .. v12}, Landroidx/compose/foundation/MagnifierElement;-><init>(LA/h0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLn/e0;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    return-object v0

    .line 72
    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 73
    .line 74
    const-string v0, "Magnifier is only supported on API level 28 and higher."

    .line 75
    .line 76
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p1

    .line 80
    :pswitch_0
    check-cast p1, LL0/g;

    .line 81
    .line 82
    iget-wide v0, p1, LL0/g;->a:J

    .line 83
    .line 84
    const/16 p1, 0x20

    .line 85
    .line 86
    shr-long v2, v0, p1

    .line 87
    .line 88
    long-to-int p1, v2

    .line 89
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    iget-object v2, p0, LA/i0;->f:LL0/b;

    .line 94
    .line 95
    invoke-interface {v2, p1}, LL0/b;->k(F)I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    const-wide v3, 0xffffffffL

    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    and-long/2addr v0, v3

    .line 105
    long-to-int v0, v0

    .line 106
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    invoke-interface {v2, v0}, LL0/b;->k(F)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    invoke-static {p1, v0}, Li0/c;->c(II)J

    .line 115
    .line 116
    .line 117
    move-result-wide v0

    .line 118
    new-instance p1, LL0/j;

    .line 119
    .line 120
    invoke-direct {p1, v0, v1}, LL0/j;-><init>(J)V

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, LA/i0;->g:LG/c0;

    .line 124
    .line 125
    invoke-interface {v0, p1}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 129
    .line 130
    return-object p1

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
