package com.wordpower.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.speech.tts.TextToSpeech;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import android.text.Editable;
import android.text.TextWatcher;
import java.util.*;

public class MainActivity extends Activity {
    static class Word {
        String en, ar, note, category, art;
        Word(String e,String a,String n,String c,String i){en=e;ar=a;note=n;category=c;art=i;}
    }
    final ArrayList<Word> words = new ArrayList<>();
    final HashSet<String> favorites = new HashSet<>();
    LinearLayout root, content, chips;
    EditText search;
    TextToSpeech tts;
    String category="الكل", mode="words";
    int quizIndex=0, score=0;
    boolean dark=false;
    int bg=Color.rgb(246,247,251), card=Color.WHITE, ink=Color.rgb(34,38,56), muted=Color.rgb(117,123,143), accent=Color.rgb(101,91,232);

    @Override public void onCreate(Bundle b){super.onCreate(b); loadWords(); tts=new TextToSpeech(this,s->{if(s==TextToSpeech.SUCCESS)tts.setLanguage(new Locale("en","US"));}); showHome();}
    void loadWords(){
        String jobs="الوظائف والمهن";
        add("Accountant","محاسب","مكتب / شركة","💼",jobs); add("Cashier","أمين صندوق / كاشير","متجر / سوبرماركت","🧾",jobs); add("Chef","طباخ محترف","مطعم / فندق","👨‍🍳",jobs); add("Dancer","راقص","مسرح / عروض","💃",jobs); add("Flight attendant","مضيف طيران","الطائرة","🛫",jobs); add("Musician","موسيقي / عازف","مسرح / استوديو","🎸",jobs); add("Pilot","طيار","الطائرة","👨‍✈️",jobs); add("Receptionist","موظف استقبال","فندق / شركة","🛎️",jobs); add("Server","نادل","مطعم","🍽️",jobs); add("Singer","مغنٍ","مسرح / استوديو","🎤",jobs); add("Tour guide","مرشد سياحي","الأماكن السياحية","🧭",jobs); add("Website designer","مصمم مواقع","شركة / مكتب / من البيت","🖥️",jobs);
        String things="الأشياء والملابس";
        add("Tie","ربطة عنق","المادة: Silk — حرير","👔",things); add("Bracelet","سوار","المادة: Silver — فضة","📿",things); add("Ring","خاتم","المادة: Gold — ذهب","💍",things); add("Jacket","سترة / جاكيت","المادة: Cotton — قطن","🧥",things); add("Earrings","أقراط","المادة: Silver — فضة","💎",things); add("Boots","أحذية طويلة","المادة: Rubber — مطاط","🥾",things); add("Wool","صوف","يُستخدم في صناعة الملابس الشتوية والكنزات","🧶",things);
        String colors="الألوان ومعانيها";
        add("Blue","أزرق","Truthful — صادق","🔵",colors); add("Green","أخضر","Jealous — غيور","🟢",colors); add("Yellow","أصفر","Happy — سعيد","🟡",colors); add("Orange","برتقالي","Fun — مرح","🟠",colors); add("Red","أحمر","Exciting — متشوق","🔴",colors); add("Pink","وردي","Loving — محب","🌸",colors); add("Purple","بنفسجي","Mysterious — غامض","🟣",colors); add("Brown","بني","Friendly — ودود","🟤",colors); add("Black","أسود","Sad — حزين","⚫",colors); add("Gray","رمادي","Boring — ممل","🩶",colors); add("White","أبيض","Pure — نقي","⚪",colors);
        String signs="الإشارات والأسئلة";
        add("This","هذا / هذه","للمفرد القريب","☝️",signs); add("That","ذلك / تلك","للمفرد البعيد","👉",signs); add("These","هذه الأشياء","للجمع القريب","👈",signs); add("Those","تلك الأشياء","للجمع البعيد","🫵",signs); add("One","واحد","بديل اسم مفرد","1️⃣",signs); add("Ones","أشياء / قطع","بديل اسم جمع","🔢",signs); add("Which","أيّ","للاختيار","❓",signs); add("How much","بكم؟","للسؤال عن السعر","💰",signs); add("What","ماذا / ما","للسؤال","❔",signs); add("Where","أين","للسؤال عن المكان","📍",signs); add("Why","لماذا","للسؤال عن السبب","🤔",signs); add("Because","لأنّ","لذكر السبب","💡",signs);
    }
    void add(String e,String a,String n,String i,String c){words.add(new Word(e,a,n,c,i));}
    int d(float v){return (int)(v*getResources().getDisplayMetrics().density+.5f);} 
    GradientDrawable shape(int color,int radius){GradientDrawable g=new GradientDrawable();g.setColor(color);g.setCornerRadius(d(radius));return g;}
    TextView text(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);t.setGravity(Gravity.CENTER_VERTICAL);return t;}
    LinearLayout vertical(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.VERTICAL);return l;}
    LinearLayout horizontal(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.HORIZONTAL);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
    void base(){root=vertical();root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);root.setBackgroundColor(bg);setContentView(root);}
    void showHome(){mode="words";base(); ScrollView sc=new ScrollView(this);root.addView(sc,new LinearLayout.LayoutParams(-1,-1));LinearLayout page=vertical();page.setPadding(d(18),d(18),d(18),d(24));sc.addView(page);
        LinearLayout top=horizontal();TextView brand=text("Word Power",25,ink,true);top.addView(brand,new LinearLayout.LayoutParams(0,-2,1));TextView theme=text(dark?"☀️":"🌙",23,ink,true);theme.setGravity(Gravity.CENTER);theme.setBackground(shape(card,18));top.addView(theme,new LinearLayout.LayoutParams(d(48),d(44)));theme.setOnClickListener(v->{dark=!dark;bg=dark?Color.rgb(24,27,40):Color.rgb(246,247,251);card=dark?Color.rgb(37,41,58):Color.WHITE;ink=dark?Color.WHITE:Color.rgb(34,38,56);muted=dark?Color.rgb(180,185,202):Color.rgb(117,123,143);showHome();});page.addView(top);
        TextView subtitle=text("تعلّم الإنجليزية بالكلمة والصورة",15,muted,false);subtitle.setPadding(0,d(5),0,d(14));page.addView(subtitle);
        LinearLayout hero=vertical();hero.setPadding(d(18),d(16),d(18),d(16));hero.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff7168f5,0xff5146c9}));((GradientDrawable)hero.getBackground()).setCornerRadius(d(22));TextView h=text("كل يوم كلمة جديدة! 🚀",21,Color.WHITE,true);hero.addView(h);TextView desc=text("صور توضيحية • نطق • بطاقات • اختبارات",13,0xffeeedff,false);hero.addView(desc);page.addView(hero);
        LinearLayout stats=horizontal();stats.setPadding(0,d(13),0,d(13));stats.addView(stat("📚",words.size()+" كلمة","في التطبيق"),new LinearLayout.LayoutParams(0,-2,1));stats.addView(stat("⭐",favorites.size()+" كلمة","في المفضلة"),new LinearLayout.LayoutParams(0,-2,1));page.addView(stats);
        LinearLayout actions=horizontal();actions.addView(action("🃏  البطاقات",()->showFlashcards()),new LinearLayout.LayoutParams(0,d(48),1));View gap=new View(this);actions.addView(gap,new LinearLayout.LayoutParams(d(8),1));actions.addView(action("✍️  اختبر نفسك",()->startQuiz()),new LinearLayout.LayoutParams(0,d(48),1));page.addView(actions);
        TextView heading=text("تصفّح الكلمات",20,ink,true);heading.setPadding(0,d(18),0,d(8));page.addView(heading);
        search=new EditText(this);search.setSingleLine(true);search.setTextSize(15);search.setHint("ابحث عن كلمة أو ترجمة 🔎");search.setPadding(d(14),0,d(14),0);search.setBackground(shape(card,14));page.addView(search,new LinearLayout.LayoutParams(-1,d(48)));
        HorizontalScrollView hsv=new HorizontalScrollView(this);hsv.setHorizontalScrollBarEnabled(false);chips=horizontal();chips.setPadding(0,d(12),0,d(10));hsv.addView(chips);page.addView(hsv);String[] cats={"الكل","الوظائف والمهن","الأشياء والملابس","الألوان ومعانيها","الإشارات والأسئلة"};for(String c:cats){TextView chip=text(c,13,c.equals(category)?Color.WHITE:ink,true);chip.setGravity(Gravity.CENTER);chip.setPadding(d(14),d(9),d(14),d(9));chip.setBackground(shape(c.equals(category)?accent:card,30));LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-2,-2);cp.setMargins(0,0,d(7),0);chips.addView(chip,cp);chip.setOnClickListener(v->{category=c;showHome();});}
        content=vertical();page.addView(content);renderWords("");search.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int count,int after){}public void onTextChanged(CharSequence s,int st,int before,int count){renderWords(s.toString());}public void afterTextChanged(Editable e){}});
    }
    View stat(String emoji,String number,String label){LinearLayout box=vertical();box.setPadding(d(12),d(10),d(12),d(10));box.setBackground(shape(card,16));TextView a=text(emoji+"  "+number,18,ink,true);box.addView(a);box.addView(text(label,12,muted,false));return box;}
    View action(String label,Runnable r){TextView t=text(label,14,Color.WHITE,true);t.setGravity(Gravity.CENTER);t.setBackground(shape(accent,14));t.setOnClickListener(v->r.run());return t;}
    void renderWords(String q){if(content==null)return;content.removeAllViews();int count=0;for(Word w:words){if(!category.equals("الكل")&&!w.category.equals(category))continue;if(!w.en.toLowerCase().contains(q.toLowerCase())&&!w.ar.contains(q))continue;content.addView(wordCard(w));count++;}if(count==0){TextView none=text("لا توجد كلمات مطابقة.",15,muted,false);none.setPadding(0,d(20),0,d(20));content.addView(none);}}
    View wordCard(Word w){LinearLayout row=horizontal();row.setPadding(d(13),d(12),d(13),d(12));row.setBackground(shape(card,17));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,d(5),0,d(5));row.setLayoutParams(lp);
        TextView art=text(w.art,31,ink,false);art.setGravity(Gravity.CENTER);art.setBackground(shape(dark?0xff30364d:0xfff0efff,14));row.addView(art,new LinearLayout.LayoutParams(d(62),d(62)));
        LinearLayout info=vertical();info.setPadding(d(12),0,d(8),0);row.addView(info,new LinearLayout.LayoutParams(0,-2,1));info.addView(text(w.en,18,ink,true));info.addView(text(w.ar,16,accent,true));if(!w.note.isEmpty())info.addView(text(w.note,12,muted,false));
        LinearLayout tools=vertical();TextView sound=text("🔊",20,ink,true);sound.setGravity(Gravity.CENTER);tools.addView(sound,new LinearLayout.LayoutParams(d(38),d(34)));sound.setOnClickListener(v->speak(w.en));TextView fav=text(favorites.contains(w.en)?"★":"☆",24,favorites.contains(w.en)?0xffffb52e:muted,true);fav.setGravity(Gravity.CENTER);tools.addView(fav,new LinearLayout.LayoutParams(d(38),d(34)));fav.setOnClickListener(v->{if(favorites.contains(w.en))favorites.remove(w.en);else favorites.add(w.en);fav.setText(favorites.contains(w.en)?"★":"☆");});row.addView(tools);return row;}
    void speak(String s){if(tts!=null)tts.speak(s,TextToSpeech.QUEUE_FLUSH,null,"word");}
    void showFlashcards(){mode="flash";base();LinearLayout page=vertical();page.setPadding(d(18),d(20),d(18),d(20));root.addView(page);header(page,"البطاقات التعليمية");TextView tip=text("اضغط على البطاقة لإظهار الترجمة",14,muted,false);page.addView(tip);final int[] idx={0};final boolean[] flipped={false};LinearLayout holder=vertical();holder.setGravity(Gravity.CENTER);LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,0,1);page.addView(holder,hp);TextView cardView=text("",25,ink,true);cardView.setGravity(Gravity.CENTER);cardView.setBackground(shape(card,25));holder.addView(cardView,new LinearLayout.LayoutParams(-1,d(300)));Runnable update=()->{Word w=words.get(idx[0]);cardView.setText(flipped[0]?w.art+"\n\n"+w.en+"\n"+w.ar+"\n\n"+w.note:w.art+"\n\n"+w.en+"\n\nاضغط للكشف عن المعنى");};update.run();cardView.setOnClickListener(v->{flipped[0]=!flipped[0];update.run();});LinearLayout nav=horizontal();page.addView(nav);nav.addView(action("السابق",()->{idx[0]=(idx[0]-1+words.size())%words.size();flipped[0]=false;update.run();}),new LinearLayout.LayoutParams(0,d(50),1));View sp=new View(this);nav.addView(sp,new LinearLayout.LayoutParams(d(8),1));nav.addView(action("التالي",()->{idx[0]=(idx[0]+1)%words.size();flipped[0]=false;update.run();}),new LinearLayout.LayoutParams(0,d(50),1));TextView home=text("العودة إلى الكلمات",15,accent,true);home.setGravity(Gravity.CENTER);home.setPadding(0,d(20),0,0);page.addView(home);home.setOnClickListener(v->showHome());}
    void startQuiz(){mode="quiz";quizIndex=0;score=0;showQuestion();}
    void showQuestion(){base();LinearLayout page=vertical();page.setPadding(d(18),d(20),d(18),d(20));root.addView(page);header(page,"اختبر نفسك");TextView progress=text("السؤال "+(quizIndex+1)+" من 10     •     النتيجة: "+score,14,muted,true);progress.setPadding(0,d(18),0,d(18));page.addView(progress);ArrayList<Word> pool=new ArrayList<>(words);Collections.shuffle(pool);Word correct=pool.get(0);TextView prompt=text("ما معنى هذه الكلمة؟",17,muted,true);page.addView(prompt);TextView word=text(correct.art+"\n\n"+correct.en,29,ink,true);word.setGravity(Gravity.CENTER);word.setBackground(shape(card,22));LinearLayout.LayoutParams wp=new LinearLayout.LayoutParams(-1,d(190));wp.setMargins(0,d(12),0,d(18));page.addView(word,wp);word.setOnClickListener(v->speak(correct.en));ArrayList<String> opts=new ArrayList<>();opts.add(correct.ar);while(opts.size()<4){String a=words.get(new Random().nextInt(words.size())).ar;if(!opts.contains(a))opts.add(a);}Collections.shuffle(opts);for(String option:opts){TextView btn=text(option,17,ink,true);btn.setGravity(Gravity.CENTER);btn.setBackground(shape(card,14));LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,d(52));bp.setMargins(0,d(5),0,d(5));page.addView(btn,bp);btn.setOnClickListener(v->{for(int i=0;i<page.getChildCount();i++){View child=page.getChildAt(i);if(child instanceof TextView)child.setOnClickListener(null);}boolean ok=option.equals(correct.ar);if(ok)score++;btn.setBackground(shape(ok?0xffd8f7e5:0xffffdddd,14));btn.setText(ok?"✓  "+option:"✕  "+option);btn.postDelayed(()->{quizIndex++;if(quizIndex>=10)showResult();else showQuestion();},650);});}}
    void showResult(){base();LinearLayout page=vertical();page.setGravity(Gravity.CENTER);page.setPadding(d(25),d(25),d(25),d(25));root.addView(page,new LinearLayout.LayoutParams(-1,-1));page.addView(text("🎉",55,ink,true));page.addView(text("انتهى الاختبار!",25,ink,true));page.addView(text("نتيجتك: "+score+" من 10",21,accent,true));TextView again=text("إعادة الاختبار",16,Color.WHITE,true);again.setGravity(Gravity.CENTER);again.setBackground(shape(accent,15));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,d(52));p.setMargins(0,d(24),0,d(8));page.addView(again,p);again.setOnClickListener(v->startQuiz());TextView home=text("العودة للرئيسية",15,accent,true);home.setGravity(Gravity.CENTER);page.addView(home);home.setOnClickListener(v->showHome());}
    void header(LinearLayout page,String title){LinearLayout bar=horizontal();TextView back=text("‹",34,accent,true);back.setGravity(Gravity.CENTER);bar.addView(back,new LinearLayout.LayoutParams(d(42),d(45)));back.setOnClickListener(v->showHome());bar.addView(text(title,22,ink,true));page.addView(bar);}
    @Override protected void onDestroy(){if(tts!=null){tts.stop();tts.shutdown();}super.onDestroy();}
}