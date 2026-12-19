package com.ponskai.assistant;

import android.app.*;
import android.os.*;
import android.content.*;
import android.provider.Settings;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import java.text.DateFormat;
import java.util.*;

public class MainActivity extends Activity {
    private boolean tamil=false, dark=false;
    private LinearLayout root, content;
    private final String[] watchlist={"TCS","Tata Power","Tata Steel","Power Grid","PFC","NTPC","Infosys","Wipro","VBL","Sun Pharma","Cipla","Exide","HDFC Bank","GAIL","Hindalco","ITC","Reliance","Polycab","KEC","REC","NMDC","Natco Pharma","Ambuja Cement","Balrampur Chini","GoldBeES"};
    private int bg(){return dark?Color.rgb(12,20,34):Color.rgb(246,249,253);}
    private int card(){return dark?Color.rgb(25,38,57):Color.WHITE;}
    private int ink(){return dark?Color.rgb(238,244,250):Color.rgb(23,43,67);}
    private int muted(){return dark?Color.rgb(170,187,204):Color.rgb(100,117,135);}
    private int teal(){return Color.rgb(27,190,166);}
    private int blue(){return Color.rgb(53,119,230);}
    private int dp(float n){return (int)(n*getResources().getDisplayMetrics().density);}
    @Override public void onCreate(Bundle b){super.onCreate(b); createChannels(); render();}
    private void createChannels(){
        if(Build.VERSION.SDK_INT>=26){
            NotificationManager nm=getSystemService(NotificationManager.class);
            nm.createNotificationChannel(new NotificationChannel("ponsk_daily","Daily briefing reminders",NotificationManager.IMPORTANCE_DEFAULT));
        }
        if(Build.VERSION.SDK_INT>=33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS")!=android.content.pm.PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},44);
    }
    private TextView label(String s,int size,boolean bold,int color){
        TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif",bold?Typeface.BOLD:Typeface.NORMAL));return t;
    }
    private GradientDrawable shape(int color,int radius){
        GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));return d;
    }
    private LinearLayout vertical(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.VERTICAL);return l;}
    private LinearLayout horizontal(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.HORIZONTAL);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
    private void pad(View v,int a,int b,int c,int d){v.setPadding(dp(a),dp(b),dp(c),dp(d));}
    private void addCard(String emoji,String heading,String sub, String action, Runnable run){
        LinearLayout c=vertical();c.setBackground(shape(card(),20));pad(c,16,15,16,15);
        LinearLayout top=horizontal();
        TextView ic=label(emoji,23,true,teal());pad(ic,0,0,12,0);top.addView(ic);
        LinearLayout words=vertical();words.addView(label(heading,16,true,ink()));TextView desc=label(sub,12,false,muted());pad(desc,0,3,0,0);words.addView(desc);
        top.addView(words,new LinearLayout.LayoutParams(0,-2,1));
        if(action!=null){TextView arrow=label("›",28,true,blue());top.addView(arrow);}
        c.addView(top);
        if(action!=null)c.setOnClickListener(v->run.run());
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=dp(10);content.addView(c,lp);
    }
    private void header(){
        LinearLayout h=horizontal();h.setBackground(shape(Color.rgb(17,39,64),24));pad(h,18,18,18,18);
        LinearLayout left=vertical();left.addView(label("PonsK",23,true,Color.WHITE));left.addView(label("AI ASSISTANT  •  PERSONAL EDITION",9,true,Color.rgb(169,205,220)));
        h.addView(left,new LinearLayout.LayoutParams(0,-2,1));
        TextView lang=label(tamil?"தமிழ்":"EN",13,true,Color.WHITE);pad(lang,12,9,12,9);lang.setBackground(shape(Color.rgb(44,75,105),18));lang.setOnClickListener(v->{tamil=!tamil;render();});h.addView(lang);
        TextView theme=label(dark?"☀":"☾",20,true,Color.WHITE);pad(theme,14,4,4,4);theme.setOnClickListener(v->{dark=!dark;render();});h.addView(theme);
        content.addView(h);
    }
    private void sectionTitle(String s){TextView t=label(s,18,true,ink());pad(t,2,15,0,9);content.addView(t);}
    private void render(){
        root=vertical();root.setBackgroundColor(bg());
        ScrollView scroll=new ScrollView(this);content=vertical();pad(content,16,15,16,26);scroll.addView(content);
        header();
        TextView greeting=label(tamil?"வணக்கம்! இன்று உங்கள் பணநிலை":"Good day. Here's your financial pulse.",19,true,ink());pad(greeting,2,18,0,3);content.addView(greeting);
        TextView date=label(DateFormat.getDateInstance(DateFormat.FULL).format(new Date()),12,false,muted());content.addView(date);
        sectionTitle(tamil?"உங்கள் டாஷ்போர்டு":"YOUR DASHBOARD");
        LinearLayout hero=vertical();hero.setBackground(shape(Color.rgb(22,55,83),22));pad(hero,18,17,18,17);
        hero.addView(label(tamil?"முதலீட்டு கண்காணிப்பு":"PORTFOLIO WATCH",10,true,Color.rgb(156,205,218)));
        hero.addView(label(tamil?"உங்கள் பங்குகள் ஒரே இடத்தில்":"Your investments, one clear view",20,true,Color.WHITE));
        TextView note=label(tamil?"நேரடி விலைகள் இணைக்கப்பட வேண்டியுள்ளது":"Live market data connection is the next setup step.",12,false,Color.rgb(201,218,231));pad(note,0,5,0,0);hero.addView(note);
        LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2);hp.bottomMargin=dp(12);content.addView(hero,hp);
        addCard("📈",tamil?"எனது பங்குகள்":"My stocks",tamil?"உங்கள் சேமித்த பங்குப் பட்டியல்":"Personal watchlist and portfolio tracking","Open",()->showWatchlist());
        addCard("🪙",tamil?"தங்கம் மற்றும் வெள்ளி":"Gold & silver",tamil?"சென்னை 22K / 24K விலை கண்காணிப்பு":"Daily Chennai rates — live source to be connected","Open",()->info(tamil?"தங்க விலை வழங்குநர் இணைப்பு அடுத்த கட்டத்தில் சேர்க்கப்படும்.":"A verified Chennai gold-rate provider will be connected in the next stage."));
        addCard("📰",tamil?"செய்தி சுருக்கம்":"News briefing",tamil?"தமிழ்நாடு • இந்தியா • அமெரிக்கா • உலகம்":"Tamil Nadu • India • USA • World","Open",()->info(tamil?"செய்தி ஊட்டங்கள் அடுத்த கட்டத்தில் இணைக்கப்படும்.":"News feeds and bilingual AI summaries are planned for the next stage."));
        addCard("🔔",tamil?"தொலைபேசி அறிவிப்புகள்":"Phone notifications",tamil?"உங்கள் சாதனத்தில் மட்டும் சேமிக்கப்படும்":"Read and store locally on this device","Open",()->showNotifications());
        sectionTitle(tamil?"தினசரி நினைவூட்டல்கள்":"DAILY BRIEFING REMINDERS");
        addCard("🌅",tamil?"காலை சுருக்கம் — 7:00":"Morning briefing — 7:00 AM",tamil?"தங்கம், உலகச் செய்திகள், சந்தை முன்னோட்டம்":"Gold, overnight news and market preview","Set",()->chooseReminder(7,0,101));
        addCard("🌙",tamil?"மாலை சுருக்கம் — 8:00":"Evening recap — 8:00 PM",tamil?"சந்தை முடிவு மற்றும் நாள் செய்தி சுருக்கம்":"Market close and daily news recap","Set",()->chooseReminder(20,0,102));
        LinearLayout actions=horizontal();
        Button notif=new Button(this);notif.setText(tamil?"அறிவிப்பு அணுகல்":"Notification access");notif.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)));actions.addView(notif,new LinearLayout.LayoutParams(0,-2,1));
        Button clear=new Button(this);clear.setText(tamil?"அழி":"Clear local data");clear.setOnClickListener(v->{getSharedPreferences("ponsk_local",MODE_PRIVATE).edit().remove("notifications").apply();info(tamil?"உள்ளூர் அறிவிப்புகள் அழிக்கப்பட்டன.":"Local notification history cleared.");});actions.addView(clear,new LinearLayout.LayoutParams(0,-2,1));
        content.addView(actions);
        TextView footer=label("PRIVATE BY DESIGN  •  v0.2.0",10,true,muted());footer.setGravity(Gravity.CENTER);pad(footer,0,20,0,0);content.addView(footer);
        root.addView(scroll);setContentView(root);
    }
    private void info(String s){new AlertDialog.Builder(this).setMessage(s).setPositiveButton("OK",null).show();}
    private void showWatchlist(){
        StringBuilder s=new StringBuilder();for(String stock:watchlist)s.append("• ").append(stock).append("\\n");
        new AlertDialog.Builder(this).setTitle(tamil?"கண்காணிப்பு பட்டியல்":"Your watchlist").setMessage(s.toString()).setPositiveButton("OK",null).show();
    }
    private void showNotifications(){
        String raw=getSharedPreferences("ponsk_local",MODE_PRIVATE).getString("notifications","[]");StringBuilder out=new StringBuilder();
        try{JSONArray a=new JSONArray(raw);if(a.length()==0)out.append(tamil?"அறிவிப்புகள் இல்லை.":"No saved notifications yet.");
            for(int i=0;i<a.length();i++){JSONObject o=a.getJSONObject(i);out.append("• ").append(o.optString("app")).append("\\n").append(o.optString("title")).append("\\n").append(o.optString("body")).append("\\n").append(DateFormat.getDateTimeInstance().format(new Date(o.optLong("time")))).append("\\n\\n");}
        }catch(Exception e){out.append("Unable to read local notifications.");}
        new AlertDialog.Builder(this).setTitle(tamil?"உங்கள் அறிவிப்புகள்":"Your notifications").setMessage(out.toString()).setPositiveButton("OK",null).show();
    }
    private void chooseReminder(int hour,int minute,int id){
        TimePickerDialog picker=new TimePickerDialog(this,(view,h,m)->{
            scheduleDaily(id,h,m);
            info((tamil?"தினசரி நினைவூட்டல் அமைக்கப்பட்டது: ":"Daily reminder scheduled for ")+String.format(Locale.getDefault(),"%02d:%02d",h,m));
        },hour,minute,false);picker.setTitle(tamil?"நேரத்தைத் தேர்ந்தெடுக்கவும்":"Choose daily reminder time");picker.show();
    }
    private void scheduleDaily(int id,int hour,int minute){
        Intent intent=new Intent(this,DailyReminderReceiver.class);intent.putExtra("reminder_id",id);
        PendingIntent pi=PendingIntent.getBroadcast(this,id,intent,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        Calendar c=Calendar.getInstance();c.set(Calendar.HOUR_OF_DAY,hour);c.set(Calendar.MINUTE,minute);c.set(Calendar.SECOND,0);
        if(c.getTimeInMillis()<=System.currentTimeMillis())c.add(Calendar.DAY_OF_YEAR,1);
        AlarmManager am=(AlarmManager)getSystemService(ALARM_SERVICE);
        am.setInexactRepeating(AlarmManager.RTC_WAKEUP,c.getTimeInMillis(),AlarmManager.INTERVAL_DAY,pi);
    }
}
