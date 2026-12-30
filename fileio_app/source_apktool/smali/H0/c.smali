.class public final LH0/c;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LH0/c;->e:I

    iput-object p2, p0, LH0/c;->f:Ljava/lang/Object;

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LH0/c;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ls/c;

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
    check-cast p3, LG/p;

    .line 15
    .line 16
    check-cast p4, Ljava/lang/Number;

    .line 17
    .line 18
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p4

    .line 22
    and-int/lit8 v0, p4, 0x6

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p3, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    const/4 p1, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p1, 0x2

    .line 35
    :goto_0
    or-int/2addr p1, p4

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move p1, p4

    .line 38
    :goto_1
    and-int/lit8 p4, p4, 0x30

    .line 39
    .line 40
    if-nez p4, :cond_3

    .line 41
    .line 42
    invoke-virtual {p3, p2}, LG/p;->d(I)Z

    .line 43
    .line 44
    .line 45
    move-result p4

    .line 46
    if-eqz p4, :cond_2

    .line 47
    .line 48
    const/16 p4, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 p4, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr p1, p4

    .line 54
    :cond_3
    and-int/lit16 p4, p1, 0x93

    .line 55
    .line 56
    const/16 v0, 0x92

    .line 57
    .line 58
    if-ne p4, v0, :cond_5

    .line 59
    .line 60
    invoke-virtual {p3}, LG/p;->B()Z

    .line 61
    .line 62
    .line 63
    move-result p4

    .line 64
    if-nez p4, :cond_4

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    invoke-virtual {p3}, LG/p;->P()V

    .line 68
    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_5
    :goto_3
    iget-object p4, p0, LH0/c;->f:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p4, Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {p4, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p4

    .line 79
    and-int/lit8 p1, p1, 0x7e

    .line 80
    .line 81
    check-cast p4, Lp1/a;

    .line 82
    .line 83
    const v0, 0x1a09eea0

    .line 84
    .line 85
    .line 86
    invoke-virtual {p3, v0}, LG/p;->U(I)V

    .line 87
    .line 88
    .line 89
    shr-int/lit8 p1, p1, 0x3

    .line 90
    .line 91
    and-int/lit8 p1, p1, 0xe

    .line 92
    .line 93
    invoke-static {p2, p4, p3, p1}, LY/d;->d(ILp1/a;LG/p;I)V

    .line 94
    .line 95
    .line 96
    const/4 p1, 0x0

    .line 97
    invoke-virtual {p3, p1}, LG/p;->p(Z)V

    .line 98
    .line 99
    .line 100
    :goto_4
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 101
    .line 102
    return-object p1

    .line 103
    :pswitch_0
    check-cast p1, LE0/r;

    .line 104
    .line 105
    check-cast p2, LE0/l;

    .line 106
    .line 107
    check-cast p3, LE0/j;

    .line 108
    .line 109
    iget p3, p3, LE0/j;->a:I

    .line 110
    .line 111
    check-cast p4, LE0/k;

    .line 112
    .line 113
    iget p4, p4, LE0/k;->a:I

    .line 114
    .line 115
    iget-object v0, p0, LH0/c;->f:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v0, LH0/d;

    .line 118
    .line 119
    iget-object v1, v0, LH0/d;->e:LE0/e;

    .line 120
    .line 121
    check-cast v1, LE0/f;

    .line 122
    .line 123
    invoke-virtual {v1, p1, p2, p3, p4}, LE0/f;->b(LE0/r;LE0/l;II)LE0/t;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    instance-of p2, p1, LE0/t;

    .line 128
    .line 129
    const-string p3, "null cannot be cast to non-null type android.graphics.Typeface"

    .line 130
    .line 131
    if-nez p2, :cond_6

    .line 132
    .line 133
    new-instance p2, LF0/n;

    .line 134
    .line 135
    iget-object p4, v0, LH0/d;->j:LF0/n;

    .line 136
    .line 137
    invoke-direct {p2, p1, p4}, LF0/n;-><init>(LE0/t;LF0/n;)V

    .line 138
    .line 139
    .line 140
    iput-object p2, v0, LH0/d;->j:LF0/n;

    .line 141
    .line 142
    iget-object p1, p2, LF0/n;->a:Ljava/lang/Object;

    .line 143
    .line 144
    invoke-static {p1, p3}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    check-cast p1, Landroid/graphics/Typeface;

    .line 148
    .line 149
    goto :goto_5

    .line 150
    :cond_6
    iget-object p1, p1, LE0/t;->d:Ljava/lang/Object;

    .line 151
    .line 152
    invoke-static {p1, p3}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    check-cast p1, Landroid/graphics/Typeface;

    .line 156
    .line 157
    :goto_5
    return-object p1

    .line 158
    nop

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
