.class public final Lm/k0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lm/h0;


# direct methods
.method public synthetic constructor <init>(Lm/h0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lm/k0;->e:I

    iput-object p1, p0, Lm/k0;->f:Lm/h0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lm/k0;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LG/I;

    .line 7
    .line 8
    new-instance p1, Lm/j0;

    .line 9
    .line 10
    iget-object v0, p0, Lm/k0;->f:Lm/h0;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {p1, v0, v1}, Lm/j0;-><init>(Lm/h0;I)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :pswitch_0
    check-cast p1, LG/I;

    .line 18
    .line 19
    new-instance p1, Lm/j0;

    .line 20
    .line 21
    iget-object v0, p0, Lm/k0;->f:Lm/h0;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-direct {p1, v0, v1}, Lm/j0;-><init>(Lm/h0;I)V

    .line 25
    .line 26
    .line 27
    return-object p1

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
