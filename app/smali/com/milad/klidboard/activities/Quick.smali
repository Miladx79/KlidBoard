.class public Lcom/milad/klidboard/activities/Quick;
.super Landroid/app/Activity;
.source "Quick.java"


# instance fields
.field a:I

.field b:I

.field private c:Landroid/widget/LinearLayout;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lcom/milad/klidboard/activities/Quick;->a:I

    const/16 v0, 0x14

    iput v0, p0, Lcom/milad/klidboard/activities/Quick;->b:I

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    const/high16 v0, 0x7f040000

    invoke-static {p0, v0}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/activities/Quick;->c:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v0}, Landroid/widget/LinearLayout;->setAnimation(Landroid/view/animation/Animation;)V

    return-void
.end method

.method public declared-synchronized a(I)V
    .locals 6

    monitor-enter p0

    const v0, 0x7f0d0065

    :try_start_0
    invoke-virtual {p0, v0}, Lcom/milad/klidboard/activities/Quick;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    const v1, 0x7f0d0066

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/activities/Quick;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    const v2, 0x7f0d000a

    invoke-virtual {p0, v2}, Lcom/milad/klidboard/activities/Quick;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    const v3, 0x7f0d0064

    invoke-virtual {p0, v3}, Lcom/milad/klidboard/activities/Quick;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    const v4, 0x7f0d0063

    invoke-virtual {p0, v4}, Lcom/milad/klidboard/activities/Quick;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/ImageView;

    const v5, 0x7f0d0062

    invoke-virtual {p0, v5}, Lcom/milad/klidboard/activities/Quick;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/LinearLayout;

    iput-object v5, p0, Lcom/milad/klidboard/activities/Quick;->c:Landroid/widget/LinearLayout;

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, Landroid/widget/Button;->setEnabled(Z)V

    const/4 v5, 0x1

    invoke-virtual {v1, v5}, Landroid/widget/Button;->setEnabled(Z)V

    const-string v5, "\u0642\u0628\u0644\u06cc"

    invoke-virtual {v0, v5}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const-string v5, "\u0628\u0639\u062f\u06cc"

    invoke-virtual {v1, v5}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const/4 v5, 0x0

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v5, 0x0

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41f00000    # 30.0f

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setTextSize(F)V

    const/high16 v5, 0x41880000    # 17.0f

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextSize(F)V

    const/high16 v5, -0x1000000

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setTextColor(I)V

    const/high16 v5, -0x1000000

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    packed-switch p1, :pswitch_data_0

    const-string v0, "\u0644\u0637\u0641\u0627 \u0628\u0647 \u0639\u0642\u0628 \u0628\u0627\u0632\u06af\u0631\u062f\u06cc\u062f"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    monitor-exit p0

    return-void

    :pswitch_0
    :try_start_1
    const-string v1, "\u0628\u0647 \u0631\u0627\u0647\u0646\u0645\u0627\u06cc Klid Board \u062e\u0648\u0634 \u0622\u0645\u062f\u06cc\u062f!"

    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v1, "\u0628\u0631\u0627\u06cc \u0634\u0631\u0648\u0639 \u06a9\u0644\u06cc\u062f \u0628\u0639\u062f\u06cc \u0631\u0627 \u0628\u0632\u0646\u06cc\u062f."

    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v1, 0x7f020053

    invoke-virtual {v4, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setEnabled(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0

    :pswitch_1
    :try_start_2
    const-string v0, "\u067e\u0627\u067e \u0622\u067e"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u067e\u0646\u062c\u0631\u0647 \u067e\u0627\u067e \u0622\u067e \u0628\u0631\u0627\u06cc \u0627\u0646\u062a\u062e\u0627\u0628 \u06af\u0632\u06cc\u0646\u0647 \u0647\u0627\u06cc \u0628\u06cc\u0634\u062a\u0631 \u0627\u0632 \u06cc\u06a9 \u062f\u06a9\u0645\u0647 \u0648\u062c\u0648\u062f \u062f\u0627\u0631\u062f.\u0628\u0631\u0627\u06cc \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0627\u0632 \u0627\u06cc\u0646 \u06af\u0632\u06cc\u0646\u0647 \u0647\u0627 \u0631\u0648\u06cc \u06a9\u0644\u06cc\u062f \u0645\u0648\u0631\u062f \u0646\u0638\u0631 \u062a\u067e \u06a9\u0646\u06cc\u062f \u0648 \u0646\u06af\u0647 \u062f\u0627\u0631\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f020051

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    :pswitch_2
    const-string v0, "\u0686\u0646\u062f \u06a9\u0627\u0631\u0627\u06a9\u062a\u0631 \u0641\u0627\u0646\u062a\u0632\u06cc"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u062f\u0631 \u0632\u06cc\u0631 \u0686\u0646\u062f \u06a9\u0627\u0631\u0627\u06a9\u062a\u0631 \u0628\u0631\u0627\u06cc \u062a\u0627\u06cc\u067e \u0641\u0627\u0646\u062a\u0632\u06cc \u062a\u0631 \u0645\u06cc \u0628\u06cc\u0646\u06cc\u062f.\n\n\n\u06d2 \u0634\u06a9\u0633\u062a\u0647 \u0645\u0627\u0646\u0646\u062f : \u067e\u0627\u0631\u0633\u06d2  -> \u067e\u0627\u067e \u0622\u067e (\u06cc)\n\n\u0647 \u0645\u0627\u0646\u0646\u062f : \u062a\u06c1\u0631\u0627\u0646  -> \u067e\u0627\u067e \u0622\u067e (\u0647)\n\n\u06aa \u0645\u0627\u0646\u0646\u062f : \u06aa\u0644\u06cc\u062f \u0628\u0631\u062f  -> \u067e\u0627\u067e \u0622\u067e (\u06a9)\n\n\u06a9\u0634\u0634 \u0627\u0646\u062a\u0647\u0627\u06cc \u062d\u0631\u0648\u0641 \u0645\u0627\u0646\u0646\u062f : \u0632\u0628\u0627\u0646\u0640 \u067e\u0627\u0631\u0633\u06cc\u0640  -> \u067e\u0627\u067e \u0622\u067e (\u0646\u06cc\u0645 \u0641\u0627\u0635\u0644\u0647)\n\n\u0628\u0644\u0646\u062f \u06a9\u0646\u0646\u062f\u0647 \u062d\u0631\u0648\u0641 \u067e\u0627\u0631\u0633\u06cc \u0645\u0627\u0646\u0646\u062f : \u067e\u0627\u0631\u0633\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u06cc  -> \u067e\u0627\u067e \u0622\u067e (\u062a)\n\n\n\n\n\n\n\u062f\u06cc\u06af\u0631 \u06a9\u0627\u0631\u0627\u06a9\u062a\u0631 \u0647\u0627\u06cc \u0641\u0627\u0646\u062a\u0632\u06cc \u062f\u0631 \u0628\u062e\u0634 (\u0646\u0645\u0627\u062f/Sym) \u0648\u062c\u0648\u062f \u062f\u0627\u0631\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0

    :pswitch_3
    const-string v0, "\u0646\u0634\u0627\u0646\u0647 \u0647\u0627\u06cc \u0622\u0648\u0627\u06cc\u06cc"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u062a\u0645\u0627\u0645 \u0627\u0639\u0631\u0627\u0628 \u0647\u0627 \u0648 \u0646\u0634\u0627\u0646\u0647 \u0647\u0627\u06cc \u0622\u0648\u0627\u06cc\u06cc \u062f\u0631 \u067e\u0627\u067e \u0622\u067e \u0646\u0642\u0637\u0647 \u0642\u0631\u0627\u0631 \u062f\u0627\u0631\u0646\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f02004c

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    :pswitch_4
    const-string v0, "\u062d\u0631\u0648\u0641 \u0639\u062c\u06cc\u0628"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u062d\u0631\u0648\u0641 \u0639\u062c\u06cc\u0628 \u062d\u0631\u0648\u0641\u06cc \u0647\u0633\u062a\u0646\u062f \u06a9\u0647 \u0645\u06cc\u062a\u0648\u0627\u0646\u06cc\u062f \u0627\u0632 \u0622\u0646\u0647\u0627 \u0628\u0631\u0627\u06cc \u0632\u06cc\u0628\u0627 \u062a\u0631 \u06a9\u0631\u062f\u0646 \u0646\u0648\u0634\u062a\u0647 \u0647\u0627 \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u06a9\u0646\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0

    :pswitch_5
    const-string v0, "\u0646\u06cc\u0645 \u0641\u0627\u0635\u0644\u0647"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u0646\u06cc\u0645 \u0641\u0627\u0635\u0644\u0647 \u06a9\u0627\u0631\u0627\u06a9\u062a\u0631\u06cc\u0633\u062a \u0628\u0631\u0627\u06cc \u062c\u062f\u0627 \u06a9\u0631\u062f \u06a9\u0644\u0645\u0627\u062a\u06cc \u06a9\u0647 \u0628\u0647 \u0647\u0645 \u0645\u06cc \u0686\u0633\u0628\u0646\u062f.\u0641\u0631\u0642 \u0627\u06cc\u0646 \u06a9\u0627\u0631\u0627\u06a9\u062a\u0631 \u0628\u0627 \u0641\u0627\u0635\u0644\u0647 \u0627\u06cc\u0646 \u0627\u0633\u062a \u06a9\u0647 \u0645\u06cc\u0627\u0646 \u062f\u0648 \u062d\u0631\u0641 \u0641\u0627\u0635\u0644\u0647 \u0627\u06cc\u062c\u0627\u062f \u0646\u0645\u06cc \u06a9\u0646\u062f \u0648 \u0647\u0645\u0686\u0646\u0627\u0646 \u062f\u0648 \u062d\u0631\u0641 \u0628\u0647 \u0647\u0645 \u0646\u0645\u06cc \u0686\u0633\u0628\u0646\u062f.\n\n\n\u0645\u0648\u0631\u062f \u062f\u06cc\u06af\u0631 \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0627\u0632 \u0646\u06cc\u0645 \u0641\u0627\u0635\u0644\u0647 \u062f\u0631 \u067e\u06cc\u0627\u0645 \u0631\u0633\u0627\u0646\u06cc\u0633\u062a.\u0647\u0646\u06af\u0627\u0645\u06cc \u06a9\u0647 \u0645\u06cc \u062e\u0648\u0627\u06cc\u062f \u067e\u06cc\u0627\u0645\u06cc \u062e\u0627\u0644\u06cc \u0628\u0647 \u062c\u0627\u06cc\u06cc \u0628\u0641\u0631\u0633\u062a\u06cc\u062f \u0648 \u0627\u06af\u0631 \u0627\u0632 \u0641\u0627\u0635\u0644\u0647 \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u06a9\u0646\u06cc\u062f \u067e\u06cc\u0627\u0645 \u062a\u0648\u0633\u0637 \u0645\u0642\u0635\u062f \u0634\u0646\u0627\u0633\u0627\u06cc\u06cc \u0646\u0645\u06cc \u0634\u0648\u062f \u0648 \u06cc\u0627 \u067e\u06cc\u0627\u0645 \u0627\u0631\u0633\u0627\u0644 \u0646\u0645\u06cc \u0634\u0648\u062f.\n\n\u0628\u0647 \u0645\u062b\u0627\u0644 \u0647\u0627\u06cc \u0632\u06cc\u0631 \u062a\u0648\u062c\u0647 \u06a9\u0646\u06cc\u062f.\n\n\u0628\u0631\u0646\u0627\u0645\u0647  \u0647\u0627\u06cc     (\u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0627\u0632 \u0641\u0627\u0635\u0644\u0647)\n\u0628\u0631\u0646\u0627\u0645\u0647\u200c\u0647\u0627\u06cc     (\u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0627\u0632 \u0646\u06cc\u0645 \u0641\u0627\u0635\u0644\u0647)"

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f02004f

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    :pswitch_6
    const-string v0, "\u062a\u0627\u06cc\u067e \u0645\u062e\u062a\u0644\u0637"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u0627\u06cc\u0646 \u0646\u0648\u0639 \u062a\u0627\u06cc\u067e \u0628\u0631\u0627\u06cc \u0632\u0628\u0627\u0646 \u0627\u0646\u06af\u0644\u06cc\u0633\u06cc \u0628\u0647 \u06a9\u0627\u0631 \u0645\u06cc\u0631\u0648\u062f.\u0647\u0646\u06af\u0627\u0645\u06cc \u06a9\u0647 \u0634\u0645\u0627 \u0628\u062e\u0648\u0627\u0647\u06cc\u062f \u0628\u0647 \u0637\u0648\u0631 \u06a9\u0627\u0645\u0644\u0627 \u062e\u0648\u062f\u06a9\u0627\u0631 \u062d\u0631\u0648\u0641 \u0627\u0646\u06af\u0644\u06cc\u0633\u06cc \u0631\u0627 \u0628\u0632\u0631\u06af \u0648 \u06a9\u0648\u0686\u06a9 \u062a\u0627\u06cc\u067e \u06a9\u0646\u06cc\u062f \u0627\u06cc\u0646 \u06af\u0632\u06cc\u0646\u0647 \u0628\u0647 \u06a9\u0627\u0631 \u0645\u06cc \u0622\u06cc\u062f.\n\u0645\u0627\u0646\u0646\u062f : kLiD BoArd\n\u0627\u06cc\u0646 \u06a9\u0627\u0631 \u0628\u0647 \u0635\u0648\u0631\u062a \u06a9\u0627\u0645\u0644\u0627 \u062e\u0648\u062f\u06a9\u0627\u0631 \u0627\u0646\u062c\u0627\u0645 \u0645\u06cc\u0634\u0648\u062f \u0648 \u0647\u06cc\u0686 \u0646\u06cc\u0627\u0632\u06cc \u0628\u0647 \u0628\u0632\u0631\u06af \u0648 \u06a9\u0648\u0686\u06a9 \u06a9\u0631\u062f\u0646 \u062f\u0633\u062a\u06cc \u0646\u0645\u06cc\u0628\u0627\u0634\u062f.\n\n\u0628\u0631\u0627\u06cc \u0641\u0639\u0627\u0644 \u0633\u0627\u0632\u06cc \u0627\u06cc\u0646 \u0642\u0627\u0628\u0644\u06cc\u062a \u06af\u0632\u06cc\u0646\u0647 \u062a\u0627\u06cc\u067e \u0645\u062e\u062a\u0644\u0637 \u062f\u0631 \u062a\u0646\u0638\u06cc\u0645\u0627\u062a/\u06a9\u0627\u0631\u0627\u06cc\u06cc \u0648\u062c\u0648\u062f \u062f\u0627\u0631\u062f.\n\u0647\u0645\u0686\u0646\u06cc\u0646 \u0628\u0627 \u0646\u06af\u0647 \u062f\u0627\u0634\u062a\u0646 \u06a9\u0644\u06cc\u062f 2 \u0645\u06cc\u062a\u0648\u0627\u0646\u06cc\u062f \u0627\u06cc\u0646 \u0642\u0627\u0628\u0644\u06cc\u062a \u0631\u0627 \u0641\u0639\u0627\u0644 \u06cc\u0627 \u063a\u06cc\u0631 \u0641\u0639\u0627\u0644 \u06a9\u0646\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0

    :pswitch_7
    const-string v0, "\u06a9\u0644\u06cc\u067e \u0628\u0631\u062f"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u062f\u0631 \u0627\u06cc\u0646 \u06a9\u06cc\u0628\u0631\u062f \u06a9\u0644\u06cc\u067e \u0628\u0631\u062f\u06cc \u067e\u06cc\u0634\u0631\u0641\u062a\u0647 \u0642\u0631\u0627\u0631 \u062f\u0627\u062f\u0647 \u0634\u062f\u0647 \u0627\u0633\u062a.\u0633\u0647 \u06a9\u0644\u06cc\u062f \u0628\u0631\u0627\u06cc \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0627\u0632 \u0627\u06cc\u0646 \u0642\u0627\u0628\u0644\u06cc\u062a \u062f\u0631 \u0627\u06cc\u0646 \u06a9\u06cc\u0628\u0631\u062f \u0648\u062c\u0648\u062f \u062f\u0627\u0631\u062f.\n1 - \u067e\u0627\u067e \u0622\u067e \u0639\u062f\u062f 7 \u06a9\u0647 \u0628\u0647 \u0645\u0646\u0638\u0648\u0631 \u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0644 \u0645\u062a\u0646 \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0645\u06cc\u0634\u0648\u062f.\n2 - \u067e\u0627\u067e \u0622\u067e \u0639\u062f\u062f 8 \u06a9\u0647 \u0628\u0647 \u0645\u0646\u0638\u0648\u0631 \u06a9\u067e\u06cc \u06a9\u0631\u062f\u0646 \u0645\u062a\u0646 \u0627\u0646\u062a\u062e\u0627\u0628 \u0634\u062f\u0647 \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0645\u06cc\u0634\u0648\u062f.\n3 - \u067e\u0627\u067e \u0622\u067e \u0639\u062f\u062f 9 \u06a9\u0647 \u0628\u0647 \u0645\u0646\u0638\u0648\u0631 \u062c\u0627\u06cc\u06af\u0630\u0627\u0631\u06cc \u0622\u062e\u0631\u06cc\u0646 \u0645\u062a\u0646 \u06a9\u067e\u06cc \u0634\u062f\u0647 \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0645\u06cc\u0634\u0648\u062f.\n4 - \u067e\u0627\u067e \u0622\u067e \u0639\u062f\u062f 0 \u06a9\u0647 \u0628\u0647 \u0645\u0646\u0638\u0648\u0631 \u0648\u0631\u0648\u062f \u0628\u0647 \u0628\u062e\u0634 \u06a9\u0644\u06cc\u067e \u0628\u0631\u062f \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0645\u06cc\u0634\u0648\u062f.\u062f\u0631 \u0627\u06cc\u0646 \u0628\u062e\u0634 \u062a\u0645\u0627\u0645\u06cc \u0645\u062a\u0646 \u0647\u0627\u06cc\u06cc \u06a9\u0647 \u062a\u0648\u0633\u0637 \u06a9\u06cc\u0628\u0631\u062f \u06cc\u0627 \u0627\u0632 \u062f\u0631\u0648\u0646 \u0633\u06cc\u0633\u062a\u0645 \u06a9\u067e\u06cc \u0634\u062f\u0647 \u062f\u0631 \u0627\u06cc\u0646 \u0628\u062e\u0634 \u0630\u062e\u06cc\u0631\u0647 \u0634\u062f\u0647 \u0648 \u0628\u0627 \u062a\u067e \u06a9\u0631\u062f\u0646 \u0631\u0648\u06cc \u06af\u0632\u06cc\u0646\u0647 \u0647\u0627\u06cc \u0646\u0645\u0627\u06cc\u0634 \u062f\u0627\u062f\u0647 \u0634\u062f\u0647 \u0645\u06cc\u062a\u0648\u0627\u0646\u06cc\u062f \u0622\u0646\u0647\u0627 \u0631\u0627 \u0648\u0627\u0631\u062f \u06a9\u0646\u06cc\u062f.\u062f\u0631 \u0635\u0648\u0631\u062a \u0627\u06cc\u0646\u06a9\u0647 \u0645\u062a\u0646 \u0647\u0627 \u0648\u0627\u0631\u062f \u0646\u0634\u062f\u0647 \u0628\u0648\u062f\u0646\u062f \u0627\u0632 \u06a9\u0644\u06cc\u062f \u062a\u0627\u0632\u0647 \u0633\u0627\u0632\u06cc \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u06a9\u0646\u06cc\u062f.\n\u0647\u0645\u0686\u0646\u06cc\u0646 \u0645\u06cc\u062a\u0648\u0627\u0646\u06cc\u062f \u0628\u0627 \u0646\u06af\u0647 \u0631\u0648\u06cc \u0647\u0631 \u06af\u0632\u06cc\u0646\u0647 \u060c \u06af\u0632\u06cc\u0646\u0647 \u0645\u0648\u0631\u062f \u0646\u0638\u0631 \u062e\u0648\u062f\u062a\u0648\u0646 \u0631\u0648 \u067e\u0627\u06a9 \u06a9\u0646\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f02004a

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    :pswitch_8
    const-string v0, "\u0634Klid Board\u0647\u0627 (Emoji)"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u0628\u06cc\u0634 \u0627\u0632 1300 \u0634Klid Board \u06cc\u0627 \u0627\u06cc\u0645\u0648\u062c\u06cc \u062f\u0631 \u06a9\u06cc\u0628\u0648\u0631\u062f \u06af\u0646\u062c\u0627\u0646\u062f\u0647 \u0634\u062f\u0647 \u0627\u0633\u062a.\u0628\u0631\u0627\u06cc \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0627\u0632 \u0622\u0646\u0647\u0627 \u062f\u06a9\u0645\u0647 \u0646\u0645\u0627\u062f \u06cc\u0627 Sym \u0631\u0627 \u0632\u062f\u0647 \u0648 \u0646\u06af\u0647\u062f\u0627\u0631\u06cc\u062f.\u0634Klid Board\u0647\u0627 \u062f\u0631 5 \u0628\u062e\u0634 \u0627\u0635\u0644\u06cc \u062a\u0642\u0633\u06cc\u0645 \u0634\u062f\u0647 \u0627\u0646\u062f \u0648 \u06a9\u0644\u06cc\u062f \u0647\u0627\u06cc \u0628\u0631\u06af\u0634\u062a \u0628\u0647 \u06a9\u06cc\u0628\u0648\u0631\u062f \u0648 \u062d\u062f\u0641 \u062f\u0631 \u0686\u067e \u0648 \u0631\u0627\u0633\u062a \u0628\u062e\u0634\u0647\u0627 \u0642\u0631\u0627\u0631 \u062f\u0627\u0631\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f02004b

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto/16 :goto_0

    :pswitch_9
    const-string v0, "\u062a\u0646\u0638\u06cc\u0645\u0627\u062a \u0638\u0627\u0647\u0631\u06cc"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u062a\u0646\u0638\u06cc\u0645\u0627\u062a \u0638\u0627\u0647\u0631 \u0627\u06cc\u0646 \u06a9\u06cc\u0628\u0648\u0631\u062f \u0628\u06cc \u0646\u0647\u0627\u06cc\u062a \u0627\u0633\u062a!\n\u0645\u06cc\u062a\u0648\u0627\u0646\u06cc\u062f \u067e\u0648\u0633\u062a\u0647 \u06a9\u06cc\u0628\u0648\u0631\u062f \u062e\u0648\u062f \u0631\u0627 \u0628\u0627 \u0631\u0646\u06af \u0647\u0627\u06cc \u0632\u06cc\u0628\u0627 \u062f\u0631 \u062d\u0627\u0644\u062a \u0647\u0627\u06cc \u0644\u0627\u06cc\u0647 \u0627\u06cc , \u062f\u0648\u0631\u0627\u0646\u06cc , \u062a\u06a9 \u0631\u0646\u06af , \u0648\u0627\u0644\u067e\u06cc\u067e\u0631 \u06cc\u0627 \u0639\u06a9\u0633 \u062f\u0644\u062e\u0648\u0627\u0647 \u0627\u0632 \u06af\u0627\u0644\u0631\u06cc \u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0646\u06cc\u062f.\u0647\u0645\u0686\u0646\u06cc\u0646 3 \u067e\u0648\u0633\u062a\u0647 \u0627\u0632 \u067e\u06cc\u0634 \u062a\u0639\u06cc\u06cc\u0646 \u0634\u062f\u0647 \u0646\u06cc\u0632 \u0648\u062c\u0648\u062f \u062f\u0627\u0631\u062f.\n\n\n\u0631\u0627\u0647\u0646\u0645\u0627\u06cc \u062a\u0646\u0638\u06cc\u0645\u0627\u062a \u067e\u0648\u0633\u062a\u0647\n\u0627\u0632 \u062a\u0646\u0638\u06cc\u0645\u0627\u062a/\u0638\u0627\u0647\u0631\u06cc/\u067e\u0648\u0633\u062a\u0647 \u06a9\u06cc\u0628\u0648\u0631\u062f \u06cc\u06a9 \u067e\u0648\u0633\u062a\u0647 \u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0646\u06cc\u062f.3 \u067e\u0648\u0633\u062a\u0647 \u0627\u0648\u0644 \u0628\u0647 \u0635\u0648\u0631\u062a \u0627\u0646\u0641\u0631\u0627\u062f\u06cc \u0648 4 \u067e\u0648\u0633\u062a\u0647 \u0628\u0639\u062f\u06cc \u0645\u0646\u0627\u0633\u0628 \u0628\u0631\u0627\u06cc \u0634\u062e\u0635\u06cc \u0633\u0627\u0632\u06cc \u067e\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0647\u0633\u062a\u0646\u062f.\n\u0628\u0631\u0627\u06cc \u062a\u063a\u06cc\u06cc\u0631 \u067e\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0627\u0632 \u062a\u0646\u0638\u06cc\u0645\u0627\u062a/\u0638\u0627\u0647\u0631\u06cc/\u067e\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0627\u0642\u062f\u0627\u0645 \u06a9\u0646\u06cc\u062f.\n4 \u062d\u0627\u0644\u062a \u0628\u0631\u0627 \u0627\u0646\u062a\u062e\u0627\u0628 \u0648\u062c\u0648\u062f \u062f\u0627\u0631\u062f.\u062f\u0631 \u0628\u062e\u0634 \u0631\u0646\u06af \u0634\u0645\u0627 \u0645\u062c\u0627\u0632 \u0628\u0647 \u0627\u0646\u062a\u062e\u0627\u0628 10 \u0631\u0646\u06af \u0647\u0633\u062a\u06cc\u062f \u0648 \u062d\u0627\u0644\u062a \u0647\u0627\u06cc \u0645\u062e\u062a\u0644\u0641 \u0631\u0627 \u062f\u0631 \u0628\u062e\u0634 \u0646\u0645\u0627\u06cc\u0634\u06cc \u0645\u0634\u0627\u0647\u062f\u0647 \u062e\u0648\u0627\u0647\u06cc\u062f \u06a9\u0631\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f020054

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto/16 :goto_0

    :pswitch_a
    const-string v0, "\u0627\u0646\u062f\u0627\u0632\u0647 \u0648 \u0641\u0627\u0635\u0644\u0647 \u06a9\u0644\u06cc\u062f \u0647\u0627"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u0627\u06cc\u0646 \u0642\u0627\u0628\u0644\u06cc\u062a \u062f\u0631 \u062a\u0646\u0638\u06cc\u0645\u0627\u062a/\u0638\u0627\u0647\u0631\u06cc/\u0627\u0646\u062f\u0627\u0632\u0647 \u0648 \u0641\u0627\u0635\u0644\u0647 \u06a9\u0644\u06cc\u062f \u0647\u0627 \u062f\u0631 \u062f\u0633\u062a\u0631\u0633 \u0627\u0633\u062a."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto/16 :goto_0

    :pswitch_b
    const-string v0, "\u062a\u0631\u062a\u06cc\u0628 \u0686\u06cc\u062f\u0646 \u06a9\u0644\u06cc\u062f \u0647\u0627"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u0627\u06cc\u0646 \u0642\u0627\u0628\u0644\u06cc\u062a \u062f\u0631 \u062a\u0646\u0638\u06cc\u0645\u0627\u062a/\u0638\u0627\u0647\u0631\u06cc/\u062a\u0631\u062a\u06cc\u0628 \u0686\u06cc\u062f\u0646 \u06a9\u0644\u06cc\u062f \u0647\u0627 \u062f\u0631 \u062f\u0633\u062a\u0631\u0633 \u0627\u0633\u062a.\u0628\u0627 \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0627\u0632 \u0627\u06cc\u0646 \u0642\u0627\u0628\u0644\u06cc\u062a \u0645\u06cc\u062a\u0648\u0627\u0646\u06cc\u062f \u0646\u062d\u0648\u0647 \u0686\u06cc\u062f\u0646 \u06a9\u0644\u06cc\u062f \u0647\u0627 \u0631\u0627 \u0628\u0631\u0627 \u0627\u0633\u0627\u0633 \u0639\u0627\u062f\u062a \u0642\u0628\u0644\u06cc \u062e\u0648\u062f \u0627\u0632 \u0628\u06cc\u0646 \u062d\u0627\u0644\u0627\u062a \u0642\u0631\u0627\u0631 \u06af\u0631\u0641\u062a\u0647 \u0627\u0646\u062a\u062e\u0627\u0628 \u0646\u0645\u0627\u06cc\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto/16 :goto_0

    :pswitch_c
    const-string v0, "\u062a\u0646\u0638\u06cc\u0645\u0627\u062a \u0631\u062f\u06cc\u0641 \u067e\u0627\u06cc\u06cc\u0646 \u06a9\u06cc\u0628\u0631\u062f"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u0631\u062f\u06cc\u0641 \u067e\u0627\u06cc\u06cc\u0646 \u062f\u0631 \u06a9\u06cc\u0628\u0631\u062f \u0631\u0627 \u0645\u06cc\u062a\u0648\u0627\u0646\u06cc\u062f \u0627\u0632 \u0637\u0631\u06cc\u0642 \u06af\u0632\u06cc\u0646\u0647 \u0647\u0627\u06cc \u062d\u0627\u0644\u062a \u062a\u0639\u0648\u06cc\u0636 \u0632\u0628\u0627\u0646 \u0648 \u062d\u0633\u0627\u0633\u06cc\u062a \u0628\u0647 \u0627\u06cc\u0645\u06cc\u0644 \u0648... \u0627\u0632 \u0628\u062e\u0634 \u0638\u0627\u0647\u0631\u06cc \u062f\u0631 \u062a\u0646\u0638\u06cc\u0645\u0627\u062a \u06a9\u06cc\u0628\u0631\u062f \u0628\u0633\u062a\u0647 \u0628\u0647 \u0639\u0644\u0627\u0642\u0647 \u062e\u0648\u062f\u062a\u0648\u0646 \u062a\u0646\u0638\u06cc\u0645 \u0648 \u0648\u06cc\u0631\u0627\u06cc\u0634 \u06a9\u0646\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto/16 :goto_0

    :pswitch_d
    const-string v0, "\u062a\u0646\u0638\u06cc\u0645\u0627\u062a"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u0628\u0631\u0627\u06cc \u0648\u0631\u0648\u062f \u0628\u0647 \u0628\u062e\u0634 \u062a\u0646\u0638\u06cc\u0645\u0627\u062a \u06a9\u0644\u06cc\u062f \u062a\u063a\u06cc\u06cc\u0631 \u0632\u0628\u0627\u0646 \u0631\u0627 \u0641\u0634\u0627\u0631 \u062f\u0647\u06cc\u062f \u0648 \u0646\u06af\u0647 \u062f\u0627\u0631\u06cc\u062f.\n\u0647\u0645\u0686\u0646\u06cc\u0646 \u0627\u0632 \u0637\u0631\u06cc\u0642 \u062a\u0646\u0638\u06cc\u0645\u0627\u062a \u0632\u0628\u0627\u0646 \u06af\u0648\u0634\u06cc \u062e\u0648\u062f \u0646\u06cc\u0632 \u0645\u06cc \u062a\u0648\u0627\u0646\u06cc\u062f \u0648\u0627\u0631\u062f \u0628\u062e\u0634 \u062a\u0646\u0638\u06cc\u0645\u0627\u062a \u06a9\u06cc\u0628\u0631\u062f \u0634\u0648\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f020052

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto/16 :goto_0

    :pswitch_e
    const-string v0, "\u06a9\u0644\u06cc\u062f \u0686\u0646\u062f \u06a9\u0627\u0631\u0647"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u0627\u06cc\u0646 \u06a9\u0644\u06cc\u062f \u0645\u06cc\u0627\u0646 \u06a9\u0644\u06cc\u062f \u0647\u0627\u06cc \u0646\u0645\u0627\u062f \u0648 \u0641\u0627\u0635\u0644\u0647 \u0642\u0631\u0627\u0631 \u062f\u0627\u0631\u062f.\u0634\u0645\u0627 \u0645\u06cc\u062a\u0648\u0627\u0646\u06cc\u062f 18 \u06a9\u0627\u0631\u0627\u06cc\u06cc \u0645\u062e\u062a\u0644\u0641 \u0628\u0647 \u0627\u06cc\u0646 \u06a9\u0644\u06cc\u062f \u0646\u0633\u0628\u062a \u062f\u0647\u06cc\u062f \u0648 \u0630\u062e\u06cc\u0631\u0647 \u06a9\u0646\u06cc\u062f.\n\u0628\u0631\u0627\u06cc \u062a\u063a\u06cc\u06cc\u0631 \u06a9\u0627\u0631\u0627\u06cc\u06cc \u0627\u06cc\u0646 \u06a9\u0644\u06cc\u062f \u0631\u0648\u06cc \u0622\u0646 \u062a\u067e \u06a9\u0646\u06cc\u062f \u0648 \u0646\u06af\u0647 \u062f\u0627\u0631\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f02004e

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto/16 :goto_0

    :pswitch_f
    const-string v0, "\u062a\u0627\u06cc\u067e \u0635\u0648\u062a\u06cc"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u062a\u0627\u06cc\u067e \u0635\u0648\u062a\u06cc \u0628\u0647 \u0634\u0645\u0627 \u0627\u06cc\u0646 \u0627\u0645\u06a9\u0627\u0646 \u0631\u0627 \u0645\u06cc\u062f\u0647\u062f \u062a\u0627 \u0628\u062a\u0648\u0627\u0646\u06cc\u062f \u0628\u0627 \u0635\u062d\u0628\u062a \u06a9\u0631\u062f\u0646 \u0645\u062a\u0646 \u0645\u0648\u0631\u062f \u0646\u0638\u0631 \u062e\u0648\u062f\u062a\u0627\u0646 \u0631\u0648 \u062a\u0627\u06cc\u067e \u06a9\u0646\u06cc\u062f.\u0628\u0631\u0627\u06cc \u062f\u0633\u062a\u0631\u0633\u06cc \u0628\u0647 \u0627\u06cc\u0646 \u0642\u0627\u0628\u0644\u06cc\u062a \u06a9\u0644\u06cc\u062f \u0686\u0646\u062f \u06a9\u0627\u0631\u0647 \u0631\u0648 \u062f\u0631 \u062d\u0627\u0644 \u0645\u06cc\u06a9\u0631\u0648\u0641\u0646 \u0642\u0631\u0627\u0631 \u062f\u0647\u06cc\u062f \u0648 \u0627\u0632 \u0622\u0646 \u0628\u0647 \u0622\u0633\u0627\u0646\u06cc \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u06a9\u0646\u06cc\u062f.\n\u0647\u0645\u0686\u0646\u06cc\u0646 \u0628\u0631\u0627\u06cc \u062a\u063a\u06cc\u06cc\u0631 \u0632\u0628\u0627\u0646 \u0627\u0632 \u06a9\u0644\u06cc\u062f \u0647\u0627\u06cc En \u06cc\u0627 \u0627\u0628 \u0645\u06cc\u062a\u0648\u0627\u0646\u06cc\u062f \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u06a9\u0646\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f020055

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto/16 :goto_0

    :pswitch_10
    const-string v0, "\u06a9\u0644\u06cc\u062f \u0647\u0627\u06cc \u0642\u0627\u0628\u0644 \u0634\u062e\u0635\u06cc \u0633\u0627\u0632\u06cc \u0648 \u06a9\u0644\u06cc\u062f \u0647\u0627\u06cc \u0645\u06a9\u0627\u0646 \u0646\u0645\u0627"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "12 \u06a9\u0644\u06cc\u062f \u062f\u0631 \u067e\u0627\u067e \u0622\u067e \u06a9\u0644\u06cc\u062f \u0627\u06cc\u0646\u062a\u0631 \u0648\u062c\u0648\u062f \u062f\u0627\u0631\u062f \u06a9\u0647 \u0634\u0645\u0627 \u0645\u06cc\u062a\u0648\u0627\u0646\u06cc\u062f \u0628\u0647 \u0639\u0646\u0648\u0627\u0646 \u0645\u062b\u0627\u0644 \u0634\u0645\u0627\u0631\u0647 \u06a9\u0627\u0631\u062a \u0628\u0627\u0646\u06a9 \u0648 \u06cc\u0627 \u0647\u0631 \u0686\u06cc\u0632 \u062f\u06cc\u06af\u0631 \u0631\u0627 \u0628\u0647 \u0635\u0648\u0631\u062a \u06a9\u0627\u0645\u0644\u0627 \u062f\u0644\u062e\u0648\u0627\u0647 \u062a\u0646\u0638\u06cc\u0645 \u06a9\u0646\u06cc\u062f.\n4 \u06a9\u0644\u06cc\u062f\u06cc \u06a9\u0647 \u062f\u0631 \u0633\u062a\u0648\u0646 \u0633\u0645\u062a \u0631\u0627\u0633\u062a \u0642\u0631\u0627\u0631 \u062f\u0627\u0631\u0646\u062f \u0646\u06cc\u0632 \u0628\u0647 \u0645\u0646\u0638\u0648\u0631 \u062a\u063a\u06cc\u06cc\u0631 \u0645\u06a9\u0627\u0646 \u0645\u06a9\u0627\u0646 \u0646\u0645\u0627 \u0642\u0631\u0627\u0631 \u062f\u0627\u062f\u0647 \u0634\u062f\u0647 \u0627\u0633\u062a."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f020049

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto/16 :goto_0

    :pswitch_11
    const-string v0, "\u0635\u0641\u062d\u0647 \u06a9\u0644\u06cc\u062f \u0641\u0627\u0646\u062a\u0632\u06cc"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u0635\u0641\u062d\u0647 \u06a9\u0644\u06cc\u062f \u0641\u0627\u0646\u062a\u0632\u06cc \u0628\u0647 \u0645\u0646\u0638\u0648\u0631 \u0646\u0648\u0634\u062a\u0646 \u0645\u062a\u0646 \u0647\u0627\u06cc \u0627\u0646\u06af\u0644\u06cc\u0633\u06cc \u0628\u0647 \u0635\u0648\u0631\u062a \u0641\u0627\u0646\u062a\u0632\u06cc \u0646\u06cc\u0632 \u06af\u0646\u062c\u0627\u0646\u062f\u0647 \u0634\u062f\u0647 \u0627\u0633\u062a.\n\u0628\u0631\u0627\u06cc \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0627\u0632 4 \u0635\u0641\u062d\u0647 \u0645\u0648\u062c\u0648\u062f \u06a9\u0647 \u0628\u0647 \u0635\u0648\u0631\u062a \u0641\u0627\u0646\u062a\u0632\u06cc \u062a\u0627\u06cc\u067e \u0645\u06cc\u06a9\u0646\u0646\u062f \u0627\u0632 \u067e\u0627\u067e \u0622\u067e \u06a9\u0644\u06cc\u062f 1 \u062f\u0631 \u0632\u0628\u0627\u0646 \u0627\u0646\u06af\u0644\u06cc\u0633\u06cc \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u06a9\u0646\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f02004d

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto/16 :goto_0

    :pswitch_12
    const-string v0, "\u0635\u0641\u062d\u0647 \u06a9\u0644\u06cc\u062f \u0639\u062f\u062f\u06cc"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u0628\u0631\u0627\u06cc \u0648\u0631\u0648\u062f \u0628\u0647 \u0635\u0641\u062d\u0647 \u06a9\u0644\u06cc\u062f \u0639\u062f\u062f\u06cc \u0645\u0627\u0634\u06cc\u0646 \u062d\u0633\u0627\u0628\u06cc \u0627\u0632 \u0637\u0631\u06cc\u0642 \u067e\u0627\u067e \u0622\u067e \u06a9\u0644\u06cc\u062f \u0639\u062f\u062f 3 \u0627\u0642\u062f\u0627\u0645 \u06a9\u0646\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f020050

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    goto/16 :goto_0

    :pswitch_13
    const-string v0, "\u062a\u0645\u0648\u0645 \u0634\u062f!"

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u067e\u0627\u06cc\u0627\u0646"

    invoke-virtual {v1, v0}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "\u0628\u0627 \u0633\u067e\u0627\u0633 \u0627\u0632 \u062d\u0645\u0627\u06cc\u062a \u0634\u0645\u0627 \u0627\u0632 \u0627\u06cc\u0631\u0627\u0646 \u0648 \u0627\u06cc\u0631\u0627\u0646\u06cc.\n\n\u0628\u0631\u0627\u06cc \u0627\u062a\u0645\u0627\u0645 \u0627\u06cc\u0646 \u0631\u0627\u0647\u0646\u0645\u0627 \u06a9\u0644\u06cc\u062f \u067e\u0627\u06cc\u0627\u0646 \u0631\u0627 \u0641\u0634\u0627\u0631 \u062f\u0647\u06cc\u062f."

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f0200ac

    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageResource(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto/16 :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
        :pswitch_6
        :pswitch_7
        :pswitch_8
        :pswitch_9
        :pswitch_a
        :pswitch_b
        :pswitch_c
        :pswitch_d
        :pswitch_e
        :pswitch_f
        :pswitch_10
        :pswitch_11
        :pswitch_12
        :pswitch_13
    .end packed-switch
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 4

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    new-instance v1, Lcom/milad/klidboard/customize/a;

    invoke-direct {v1}, Lcom/milad/klidboard/customize/a;-><init>()V

    const v0, 0x7f0d0061

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/activities/Quick;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v1, v0, p0}, Lcom/milad/klidboard/customize/a;->a(Landroid/view/ViewGroup;Landroid/content/Context;)V

    const v0, 0x7f030004

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/activities/Quick;->setContentView(I)V

    const v0, 0x7f0d0065

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/activities/Quick;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    const v1, 0x7f0d0066

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/activities/Quick;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    iget v2, p0, Lcom/milad/klidboard/activities/Quick;->a:I

    invoke-virtual {p0, v2}, Lcom/milad/klidboard/activities/Quick;->a(I)V

    const-string v2, "\u0635\u0641\u062d\u0627\u062a \u0627\u06cc\u0646 \u0631\u0627\u0647\u0646\u0645\u0627 \u062f\u0627\u0631\u0627\u06cc \u0627\u0633\u06a9\u0631\u0648\u0644 \u0627\u0646\u062f."

    const/4 v3, 0x0

    invoke-static {p0, v2, v3}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/Toast;->show()V

    const-string v2, "\u0644\u0637\u0641\u0627 \u0628\u0647 \u0637\u0648\u0631 \u06a9\u0627\u0645\u0644 \u0631\u0627\u0647\u0646\u0645\u0627 \u0631\u0627 \u0645\u0637\u0627\u0644\u0639\u0647 \u06a9\u0646\u06cc\u062f."

    const/4 v3, 0x1

    invoke-static {p0, v2, v3}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/Toast;->show()V

    new-instance v2, Lcom/milad/klidboard/activities/h;

    invoke-direct {v2, p0}, Lcom/milad/klidboard/activities/h;-><init>(Lcom/milad/klidboard/activities/Quick;)V

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Lcom/milad/klidboard/activities/i;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/activities/i;-><init>(Lcom/milad/klidboard/activities/Quick;)V

    invoke-virtual {v1, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
