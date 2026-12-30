.class public final LD/h;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LO/o;

.field public final synthetic g:I


# direct methods
.method public constructor <init>(LO/o;II)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    iput p3, p0, LD/h;->e:I

    .line 3
    .line 4
    packed-switch p3, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    sget p3, LD/n;->a:F

    .line 8
    .line 9
    sget p3, LD/n;->a:F

    .line 10
    .line 11
    iput-object p1, p0, LD/h;->f:LO/o;

    .line 12
    .line 13
    iput p2, p0, LD/h;->g:I

    .line 14
    .line 15
    invoke-direct {p0, v0}, LD1/j;-><init>(I)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iput-object p1, p0, LD/h;->f:LO/o;

    .line 20
    .line 21
    iput p2, p0, LD/h;->g:I

    .line 22
    .line 23
    invoke-direct {p0, v0}, LD1/j;-><init>(I)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 2
    .line 3
    iget-object v1, p0, LD/h;->f:LO/o;

    .line 4
    .line 5
    iget v2, p0, LD/h;->g:I

    .line 6
    .line 7
    iget v3, p0, LD/h;->e:I

    .line 8
    .line 9
    check-cast p1, LG/p;

    .line 10
    .line 11
    check-cast p2, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    packed-switch v3, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    or-int/lit8 p2, v2, 0x1

    .line 20
    .line 21
    invoke-static {p2}, LG/d;->T(I)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    invoke-static {v1, p1, p2}, LY/f;->c(LO/o;LG/p;I)V

    .line 26
    .line 27
    .line 28
    return-object v0

    .line 29
    :pswitch_0
    or-int/lit8 p2, v2, 0x1

    .line 30
    .line 31
    invoke-static {p2}, LG/d;->T(I)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    sget v2, LD/n;->a:F

    .line 36
    .line 37
    sget v2, LD/n;->a:F

    .line 38
    .line 39
    invoke-static {v1, p1, p2}, LD/n;->b(LO/o;LG/p;I)V

    .line 40
    .line 41
    .line 42
    return-object v0

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
