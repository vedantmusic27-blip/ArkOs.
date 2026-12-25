package com.arkos.launcher;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends Activity {
    private LinearLayout root, shortcuts;
    private TextView drawerButton;
    private boolean drawerOpen = false;
    private final int white = Color.WHITE;
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + .5f); }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(22,22,43));
        getWindow().setNavigationBarColor(Color.rgb(22,22,43));
        buildHome();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(radius));
        d.setStroke(dp(1), Color.argb(65,255,255,255));
        return d;
    }
    private TextView text(String s, int size, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size);
        t.setTextColor(white); t.setGravity(Gravity.CENTER);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); return l;
    }
    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER); return l;
    }
    private void buildHome() {
        root = column();
        root.setPadding(dp(20),dp(18),dp(20),dp(18));
        GradientDrawable bg = new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(34,39,78),Color.rgb(19,20,40),Color.rgb(42,26,65)});
        root.setBackground(bg);
        setContentView(root);

        TextView brand = text("ArkOS", 31, true); brand.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);
        root.addView(brand, new LinearLayout.LayoutParams(-1,dp(48)));
        TextView date = text("LIQUID GLASS  •  ANDROID EXPERIENCE", 10, true);
        date.setTextColor(Color.rgb(190,210,244)); date.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);
        root.addView(date, new LinearLayout.LayoutParams(-1,dp(26)));

        LinearLayout widget = column(); widget.setPadding(dp(18),dp(16),dp(18),dp(16));
        widget.setBackground(shape(Color.argb(70,220,230,255),24));
        TextView time = text("Hello, welcome to ArkOS",20,true);
        time.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);
        widget.addView(time);
        TextView sub = text("Your Android. A new glass experience.",13,false);
        sub.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL); sub.setTextColor(Color.rgb(220,225,245));
        widget.addView(sub);
        LinearLayout.LayoutParams wp = new LinearLayout.LayoutParams(-1,dp(112)); wp.topMargin=dp(12);
        root.addView(widget,wp);

        TextView section=text("FAVORITES",11,true); section.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);
        section.setTextColor(Color.rgb(185,205,240));
        LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,dp(40)); sp.topMargin=dp(12);
        root.addView(section,sp);
        shortcuts=row(); root.addView(shortcuts,new LinearLayout.LayoutParams(-1,dp(92)));
        addShortcut("☎","Phone"); addShortcut("✉","Messages"); addShortcut("◎","Camera"); addShortcut("◉","Photos");

        LinearLayout dock=row(); dock.setPadding(dp(8),dp(8),dp(8),dp(8));
        dock.setBackground(shape(Color.argb(80,230,235,255),30));
        TextView all=text("⌕   All apps",16,true);
        dock.addView(all,new LinearLayout.LayoutParams(-1,dp(48)));
        dock.setOnClickListener(v->showDrawer());
        LinearLayout.LayoutParams dp=new LinearLayout.LayoutParams(-1,dp(64)); dp.topMargin=dp(12);
        root.addView(dock,dp);

        TextView footer=text("Swipe-free preview  •  Tap All apps to explore",10,false);
        footer.setTextColor(Color.rgb(180,190,220));
        LinearLayout.LayoutParams fp=new LinearLayout.LayoutParams(-1,dp(42)); fp.topMargin=dp(10);
        root.addView(footer,fp);
    }
    private void addShortcut(String glyph,String label) {
        LinearLayout item=column(); item.setGravity(Gravity.CENTER);
        TextView icon=text(glyph,24,true); icon.setBackground(shape(Color.argb(105,210,225,255),20));
        item.addView(icon,new LinearLayout.LayoutParams(dp(54),dp(54)));
        TextView name=text(label,10,false); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,dp(28)); lp.topMargin=dp(4); item.addView(name,lp);
        shortcuts.addView(item,new LinearLayout.LayoutParams(0,dp(88),1));
        item.setOnClickListener(v->launchByLabel(label));
    }
    private void launchByLabel(String label) {
        Intent intent=null;
        if(label.equals("Phone")) intent=new Intent(Intent.ACTION_DIAL);
        else if(label.equals("Messages")) intent=new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_MESSAGING);
        else if(label.equals("Camera")) intent=new Intent("android.media.action.IMAGE_CAPTURE");
        else if(label.equals("Photos")) intent=new Intent(Intent.ACTION_GET_CONTENT).setType("image/*");
        try { if(intent!=null) startActivity(intent); } catch(Exception e) { Toast.makeText(this,"App unavailable",Toast.LENGTH_SHORT).show(); }
    }
    private void showDrawer() {
        Intent query=new Intent(Intent.ACTION_MAIN,null); query.addCategory(Intent.CATEGORY_LAUNCHER);
        List<ResolveInfo> apps=getPackageManager().queryIntentActivities(query,0);
        Collections.sort(apps, Comparator.comparing(a->a.loadLabel(getPackageManager()).toString().toLowerCase()));
        LinearLayout list=column(); list.setPadding(dp(12),dp(8),dp(12),dp(8));
        ScrollView scroll=new ScrollView(this); scroll.addView(list);
        for(ResolveInfo info:apps) {
            String label=info.loadLabel(getPackageManager()).toString();
            LinearLayout item=row(); item.setGravity(Gravity.CENTER_VERTICAL); item.setPadding(dp(8),dp(6),dp(8),dp(6));
            ImageView icon=new ImageView(this); icon.setImageDrawable(info.loadIcon(getPackageManager()));
            item.addView(icon,new LinearLayout.LayoutParams(dp(42),dp(42)));
            TextView name=text(label,15,false); name.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);
            LinearLayout.LayoutParams nl=new LinearLayout.LayoutParams(0,dp(48),1); nl.leftMargin=dp(12); item.addView(name,nl);
            item.setOnClickListener(v->{ Intent launch=getPackageManager().getLaunchIntentForPackage(info.activityInfo.packageName); if(launch!=null) startActivity(launch); });
            item.setOnLongClickListener(v->{ Intent i=new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS); i.setData(android.net.Uri.parse("package:"+info.activityInfo.packageName)); startActivity(i); return true; });
            list.addView(item);
        }
        new AlertDialog.Builder(this).setTitle("ArkOS • Apps").setView(scroll).setNegativeButton("Close",null).show();
    }
}
