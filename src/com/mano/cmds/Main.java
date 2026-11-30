package com.mano.cmds;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.*;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class Main extends Activity {
    static final int BG = Color.parseColor("#061109"), CARD = Color.parseColor("#0F2616"), GR = Color.parseColor("#4ADE80"), TXT = Color.parseColor("#EAFFF0"), SUB = Color.parseColor("#84B592");
    static final String[] CATS = {"Git", "Linux", "SQL", "Docker", "ADB"};
    static final String[][] D = {
        {"Git", "git init", "إنشاء مستودع جديد"}, {"Git", "git clone <url>", "نسخ مستودع من الإنترنت"}, {"Git", "git status", "عرض حالة الملفات"}, {"Git", "git add .", "إضافة كل التغييرات للمرحلة"},
        {"Git", "git commit -m \"msg\"", "حفظ التغييرات برسالة"}, {"Git", "git push origin main", "رفع الفرع للمستودع البعيد"}, {"Git", "git pull", "جلب ودمج آخر تغييرات"}, {"Git", "git log --oneline --graph", "سجل مختصر برسم الفروع"},
        {"Git", "git checkout -b feature", "إنشاء فرع جديد والانتقال له"}, {"Git", "git merge feature", "دمج فرع في الفرع الحالي"}, {"Git", "git stash", "إخفاء التغييرات مؤقتاً"}, {"Git", "git stash pop", "إرجاع آخر تغييرات مخفية"},
        {"Git", "git reset --soft HEAD~1", "التراجع عن آخر commit مع بقاء التغييرات"}, {"Git", "git restore <file>", "إلغاء تعديلات ملف"}, {"Git", "git diff", "عرض الفروقات"}, {"Git", "git remote -v", "عرض عناوين المستودع البعيد"},
        {"Linux", "ls -la", "عرض الملفات بالتفصيل والمخفية"}, {"Linux", "cd ..", "الرجوع مجلد للخلف"}, {"Linux", "pwd", "عرض المسار الحالي"}, {"Linux", "cp -r a b", "نسخ مجلد"}, {"Linux", "mv a b", "نقل أو إعادة تسمية"},
        {"Linux", "rm -rf dir", "حذف مجلد بكل محتوياته (خطر)"}, {"Linux", "grep -rn \"text\" .", "بحث نصي في كل الملفات"}, {"Linux", "find . -name \"*.txt\"", "بحث عن ملفات بالاسم"}, {"Linux", "chmod +x file", "إعطاء صلاحية تنفيذ"},
        {"Linux", "tail -f log.txt", "متابعة ملف يتحدث مباشرة"}, {"Linux", "df -h", "مساحة الأقراص"}, {"Linux", "du -sh *", "حجم كل عنصر في المجلد"}, {"Linux", "ps aux | grep name", "البحث عن عملية"}, {"Linux", "kill -9 PID", "إنهاء عملية بالقوة"},
        {"Linux", "curl -I url", "عرض ترويسة موقع"}, {"Linux", "ssh user@host", "اتصال آمن بجهاز بعيد"}, {"Linux", "tar -czf a.tar.gz dir", "ضغط مجلد"}, {"Linux", "tar -xzf a.tar.gz", "فك ضغط"},
        {"SQL", "SELECT * FROM t WHERE x = 1;", "جلب صفوف بشرط"}, {"SQL", "SELECT COUNT(*) FROM t;", "عدد الصفوف"}, {"SQL", "INSERT INTO t (a,b) VALUES (1,'x');", "إضافة صف"}, {"SQL", "UPDATE t SET a = 2 WHERE id = 1;", "تعديل صف"},
        {"SQL", "DELETE FROM t WHERE id = 1;", "حذف صف (لا تنسَ WHERE)"}, {"SQL", "SELECT a, COUNT(*) FROM t GROUP BY a;", "تجميع وعدّ"}, {"SQL", "SELECT * FROM a JOIN b ON a.id = b.a_id;", "ربط جدولين"}, {"SQL", "SELECT * FROM t ORDER BY a DESC LIMIT 10;", "أعلى ١٠ نتائج"},
        {"SQL", "CREATE TABLE t (id INT PRIMARY KEY, name TEXT);", "إنشاء جدول"}, {"SQL", "CREATE INDEX idx ON t(a);", "إنشاء فهرس لتسريع البحث"}, {"SQL", "ALTER TABLE t ADD COLUMN c INT;", "إضافة عمود"},
        {"Docker", "docker ps -a", "عرض كل الحاويات"}, {"Docker", "docker images", "عرض الصور"}, {"Docker", "docker run -d -p 8080:80 nginx", "تشغيل حاوية في الخلفية مع منفذ"}, {"Docker", "docker exec -it <id> sh", "الدخول لحاوية تعمل"},
        {"Docker", "docker logs -f <id>", "متابعة سجل حاوية"}, {"Docker", "docker stop <id>", "إيقاف حاوية"}, {"Docker", "docker rm <id>", "حذف حاوية"}, {"Docker", "docker build -t name .", "بناء صورة من Dockerfile"}, {"Docker", "docker compose up -d", "تشغيل الخدمات من compose"}, {"Docker", "docker system prune", "تنظيف المحذوف وغير المستخدم"},
        {"ADB", "adb devices", "عرض الأجهزة المتصلة"}, {"ADB", "adb install app.apk", "تثبيت تطبيق"}, {"ADB", "adb uninstall com.pkg", "حذف تطبيق"}, {"ADB", "adb logcat", "عرض سجل النظام"}, {"ADB", "adb shell", "فتح سطر أوامر الجهاز"},
        {"ADB", "adb pull /sdcard/f .", "نسخ ملف من الهاتف للكمبيوتر"}, {"ADB", "adb push f /sdcard/", "نسخ ملف للهاتف"}, {"ADB", "adb reboot", "إعادة تشغيل الهاتف"}, {"ADB", "adb shell screencap -p /sdcard/s.png", "لقطة شاشة"}};
    String cat = "الكل", q = ""; LinearLayout list, catRow; ClipboardManager cb;

    int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density); }
    GradientDrawable bg(int c, int r) { GradientDrawable g = new GradientDrawable(); g.setColor(c); g.setCornerRadius(dp(r)); return g; }
    TextView tv(String s, int size, int color, boolean bold) { TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); if (bold) t.setTypeface(Typeface.DEFAULT_BOLD); return t; }
    LinearLayout.LayoutParams lp(int top) { LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2); p.topMargin = dp(top); return p; }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); cb = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        ScrollView sv = new ScrollView(this); sv.setBackgroundColor(BG); sv.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        LinearLayout c = new LinearLayout(this); c.setOrientation(LinearLayout.VERTICAL); c.setPadding(dp(16), dp(40), dp(16), dp(40)); sv.addView(c);
        c.addView(tv("⌨️ ورقة الأوامر", 28, GR, true)); c.addView(tv(D.length + " أمر جاهز بشرح عربي. اضغط على الأمر لنسخه", 14, SUB, false));
        EditText s = new EditText(this); s.setHint("🔍 ابحث (أمر أو كلمة)"); s.setHintTextColor(SUB); s.setTextColor(TXT); s.setSingleLine(true); s.setBackground(bg(CARD, 14)); s.setPadding(dp(14), dp(10), dp(14), dp(10)); c.addView(s, lp(14));
        s.addTextChangedListener(new TextWatcher() { public void beforeTextChanged(CharSequence a, int b, int c2, int d) {} public void onTextChanged(CharSequence a, int b, int c2, int d) {} public void afterTextChanged(Editable e) { q = e.toString().trim().toLowerCase(); render(); } });
        HorizontalScrollView hs = new HorizontalScrollView(this); hs.setHorizontalScrollBarEnabled(false); catRow = new LinearLayout(this); hs.addView(catRow); c.addView(hs, lp(10));
        list = new LinearLayout(this); list.setOrientation(LinearLayout.VERTICAL); c.addView(list, lp(8)); setContentView(sv); render();
    }

    void render() {
        catRow.removeAllViews(); String[] all = new String[CATS.length + 1]; all[0] = "الكل"; System.arraycopy(CATS, 0, all, 1, CATS.length);
        for (final String n : all) { boolean on = n.equals(cat); TextView t = tv(n, 14, on ? Color.BLACK : TXT, true); t.setSingleLine(true); t.setPadding(dp(16), dp(8), dp(16), dp(8)); t.setBackground(bg(on ? GR : CARD, 14)); LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-2, -2); p.setMarginEnd(dp(8)); t.setOnClickListener(v -> { cat = n; render(); }); catRow.addView(t, p); }
        list.removeAllViews(); int n = 0;
        for (final String[] d : D) { if (!cat.equals("الكل") && !d[0].equals(cat)) continue; if (!q.isEmpty() && !(d[1].toLowerCase().contains(q) || d[2].contains(q))) continue; n++;
            LinearLayout c = new LinearLayout(this); c.setOrientation(LinearLayout.VERTICAL); c.setPadding(dp(14), dp(12), dp(14), dp(12)); c.setBackground(bg(CARD, 14));
            TextView cmd = tv(d[1], 14, GR, true); cmd.setTypeface(Typeface.MONOSPACE, Typeface.BOLD); cmd.setLayoutDirection(View.LAYOUT_DIRECTION_LTR); cmd.setGravity(Gravity.START); cmd.setTextDirection(View.TEXT_DIRECTION_LTR);
            c.addView(cmd); c.addView(tv(d[2], 13, TXT, false), lp(3));
            c.setOnClickListener(v -> { cb.setPrimaryClip(ClipData.newPlainText("cmd", d[1])); Toast.makeText(this, "تم نسخ الأمر ✅", Toast.LENGTH_SHORT).show(); }); list.addView(c, lp(8)); }
        if (n == 0) { TextView e = tv("لا توجد نتائج", 15, SUB, false); e.setGravity(Gravity.CENTER); list.addView(e, lp(20)); }
    }
}
