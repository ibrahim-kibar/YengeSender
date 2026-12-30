package com.yenge.gonder;

import android.content.Context;

/** In-app languages; English is the default regardless of the system language. */
final class L {
    static final String[] NAMES = {"English", "Türkçe", "Deutsch", "Español",
        "Nederlands", "Français", "Italiano", "Português", "Polski", "Svenska", "Azərbaycanca", "Bahasa Indonesia", "Русский", "Українська", "العربية", "日本語", "简体中文", "한국어",
        "हिन्दी", "বাংলা", "اردو", "Bahasa Melayu", "فارسی", "Tiếng Việt", "ไทย", "Filipino", "Kiswahili", "தமிழ்", "తెలుగు", "मराठी", "ਪੰਜਾਬੀ", "עברית", "Ελληνικά", "Čeština", "Română", "Magyar", "Dansk", "Suomi", "Norsk", "Hausa"};
    static final int GRANT = 0, SEND = 1, ICON = 2, GUIDE = 3, LANG = 4, CLOSE = 5, NODATA = 6, SENT = 7,
        SHOWN = 8, HIDDEN = 9, FAIL = 10, HELP = 11, H = 12, M = 13;
    private static final String[][] TEXT = {
        {"Grant usage access", "Send now", "Hide / show icon", "Code guide", "Language", "Close",
         "No data. Check usage access.", "Sent: ", "Icon visible", "Icon hidden", "Could not open the guide", "KLWP formula:", "h", "m"},
        {"Kullanım iznini aç", "Şimdi gönder", "Simgeyi gizle / göster", "Kod rehberi", "Dil", "Kapat",
         "Veri yok. Kullanım iznini kontrol et.", "Gönderildi: ", "Simge açık", "Simge gizlendi", "Rehber açılamadı", "KLWP formülü:", "sa", "dk"},
        {"Nutzungszugriff erlauben", "Jetzt senden", "Symbol aus-/einblenden", "Code-Anleitung", "Sprache", "Schließen",
         "Keine Daten. Nutzungszugriff prüfen.", "Gesendet: ", "Symbol sichtbar", "Symbol ausgeblendet", "Anleitung nicht lesbar", "KLWP-Formel:", "Std", "Min"},
        {"Permitir acceso de uso", "Enviar ahora", "Ocultar / mostrar icono", "Guía del código", "Idioma", "Cerrar",
         "Sin datos. Revisa el acceso de uso.", "Enviado: ", "Icono visible", "Icono oculto", "No se pudo abrir la guía", "Fórmula KLWP:", "h", "min"},
        {"Gebruikstoegang geven", "Nu verzenden", "Pictogram verbergen / tonen", "Codegids", "Taal", "Sluiten", "Geen gegevens. Controleer de gebruikstoegang.", "Verzonden: ", "Pictogram zichtbaar", "Pictogram verborgen", "Gids kan niet worden geopend", "KLWP-formule:", "u", "min"},
        {"Autoriser l'accès à l'utilisation", "Envoyer", "Masquer / afficher l'icône", "Guide du code", "Langue", "Fermer", "Aucune donnée. Vérifiez l'accès.", "Envoyé : ", "Icône visible", "Icône masquée", "Impossible d'ouvrir le guide", "Formule KLWP :", "h", "min"},
        {"Consenti accesso ai dati di utilizzo", "Invia ora", "Nascondi / mostra icona", "Guida al codice", "Lingua", "Chiudi", "Nessun dato. Controlla l'accesso.", "Inviato: ", "Icona visibile", "Icona nascosta", "Impossibile aprire la guida", "Formula KLWP:", "h", "min"},
        {"Conceder acesso de uso", "Enviar agora", "Ocultar / mostrar ícone", "Guia do código", "Idioma", "Fechar", "Sem dados. Verifique o acesso.", "Enviado: ", "Ícone visível", "Ícone oculto", "Não foi possível abrir o guia", "Fórmula KLWP:", "h", "min"},
        {"Przyznaj dostęp do danych użycia", "Wyślij teraz", "Ukryj / pokaż ikonę", "Przewodnik po kodzie", "Język", "Zamknij", "Brak danych. Sprawdź dostęp.", "Wysłano: ", "Ikona widoczna", "Ikona ukryta", "Nie można otworzyć przewodnika", "Formuła KLWP:", "godz.", "min"},
        {"Ge användningsåtkomst", "Skicka nu", "Dölj / visa ikon", "Kodguide", "Språk", "Stäng", "Inga data. Kontrollera åtkomsten.", "Skickat: ", "Ikonen visas", "Ikonen dold", "Kunde inte öppna guiden", "KLWP-formel:", "tim", "min"},
        {"İstifadə icazəsi ver", "İndi göndər", "Nişanı gizlət / göstər", "Kod bələdçisi", "Dil", "Bağla", "Məlumat yoxdur. İcazəni yoxlayın.", "Göndərildi: ", "Nişan görünür", "Nişan gizlədildi", "Bələdçi açılmadı", "KLWP düsturu:", "saat", "dəq"},
        {"Beri akses penggunaan", "Kirim sekarang", "Sembunyikan / tampilkan ikon", "Panduan kode", "Bahasa", "Tutup", "Tidak ada data. Periksa akses.", "Terkirim: ", "Ikon terlihat", "Ikon disembunyikan", "Panduan tidak bisa dibuka", "Rumus KLWP:", "jam", "mnt"},
        {"Разрешить доступ к статистике", "Отправить", "Скрыть / показать значок", "Руководство по коду", "Язык", "Закрыть", "Нет данных. Проверьте доступ.", "Отправлено: ", "Значок виден", "Значок скрыт", "Не удалось открыть руководство", "Формула KLWP:", "ч", "мин"},
        {"Надати доступ до статистики", "Надіслати", "Сховати / показати значок", "Посібник з коду", "Мова", "Закрити", "Немає даних. Перевірте доступ.", "Надіслано: ", "Значок видимий", "Значок сховано", "Не вдалося відкрити посібник", "Формула KLWP:", "год", "хв"},
        {"منح إذن الاستخدام", "أرسل الآن", "إخفاء / إظهار الأيقونة", "دليل الشيفرة", "اللغة", "إغلاق", "لا توجد بيانات. تحقق من الإذن.", "تم الإرسال: ", "الأيقونة ظاهرة", "الأيقونة مخفية", "تعذر فتح الدليل", "صيغة KLWP:", "س", "د"},
        {"使用状況へのアクセスを許可", "今すぐ送信", "アイコンを隠す／表示", "コードガイド", "言語", "閉じる", "データがありません。権限を確認してください。", "送信しました: ", "アイコン表示中", "アイコンを隠しました", "ガイドを開けません", "KLWPの数式:", "時間", "分"},
        {"授予使用情况访问权限", "立即发送", "隐藏/显示图标", "代码指南", "语言", "关闭", "没有数据，请检查权限。", "已发送：", "图标已显示", "图标已隐藏", "无法打开指南", "KLWP 公式：", "小时", "分钟"},
        {"사용 기록 접근 허용", "지금 보내기", "아이콘 숨기기 / 표시", "코드 안내", "언어", "닫기", "데이터가 없습니다. 권한을 확인하세요.", "전송됨: ", "아이콘 표시됨", "아이콘 숨김", "안내를 열 수 없습니다", "KLWP 수식:", "시간", "분"},
        {"उपयोग की अनुमति दें", "अभी भेजें", "आइकन छिपाएँ / दिखाएँ", "कोड गाइड", "भाषा", "बंद करें", "डेटा नहीं। अनुमति जाँचें।", "भेजा गया: ", "आइकन दिख रहा है", "आइकन छिपा है", "गाइड नहीं खुली", "KLWP सूत्र:", "घं", "मि"},
        {"ব্যবহারের অনুমতি দিন", "এখন পাঠান", "আইকন লুকান / দেখান", "কোড গাইড", "ভাষা", "বন্ধ", "তথ্য নেই। অনুমতি দেখুন।", "পাঠানো হয়েছে: ", "আইকন দৃশ্যমান", "আইকন লুকানো", "গাইড খোলা যায়নি", "KLWP সূত্র:", "ঘ", "মি"},
        {"استعمال کی اجازت دیں", "ابھی بھیجیں", "آئیکن چھپائیں / دکھائیں", "کوڈ گائیڈ", "زبان", "بند کریں", "ڈیٹا نہیں۔ اجازت دیکھیں۔", "بھیج دیا: ", "آئیکن ظاہر ہے", "آئیکن پوشیدہ ہے", "گائیڈ نہیں کھلی", "KLWP فارمولا:", "گھنٹے", "منٹ"},
        {"Beri akses penggunaan", "Hantar sekarang", "Sembunyi / tunjuk ikon", "Panduan kod", "Bahasa", "Tutup", "Tiada data. Semak akses.", "Dihantar: ", "Ikon kelihatan", "Ikon tersembunyi", "Panduan tidak dapat dibuka", "Formula KLWP:", "j", "min"},
        {"اجازه دسترسی به مصرف", "ارسال", "پنهان / نمایش نماد", "راهنمای کد", "زبان", "بستن", "داده‌ای نیست. دسترسی را بررسی کنید.", "ارسال شد: ", "نماد نمایان است", "نماد پنهان شد", "راهنما باز نشد", "فرمول KLWP:", "ساعت", "دقیقه"},
        {"Cấp quyền truy cập sử dụng", "Gửi ngay", "Ẩn / hiện biểu tượng", "Hướng dẫn mã", "Ngôn ngữ", "Đóng", "Không có dữ liệu. Kiểm tra quyền.", "Đã gửi: ", "Biểu tượng đang hiện", "Đã ẩn biểu tượng", "Không mở được hướng dẫn", "Công thức KLWP:", "giờ", "phút"},
        {"อนุญาตการเข้าถึงการใช้งาน", "ส่งเลย", "ซ่อน / แสดงไอคอน", "คู่มือโค้ด", "ภาษา", "ปิด", "ไม่มีข้อมูล ตรวจสอบสิทธิ์", "ส่งแล้ว: ", "แสดงไอคอนอยู่", "ซ่อนไอคอนแล้ว", "เปิดคู่มือไม่ได้", "สูตร KLWP:", "ชม.", "นาที"},
        {"Payagan ang access sa paggamit", "Ipadala", "Itago / ipakita ang icon", "Gabay sa code", "Wika", "Isara", "Walang data. Suriin ang access.", "Naipadala: ", "Kita ang icon", "Nakatago ang icon", "Hindi mabuksan ang gabay", "Pormula ng KLWP:", "oras", "min"},
        {"Ruhusu ufikiaji wa matumizi", "Tuma sasa", "Ficha / onyesha aikoni", "Mwongozo wa msimbo", "Lugha", "Funga", "Hakuna data. Angalia ruhusa.", "Imetumwa: ", "Aikoni inaonekana", "Aikoni imefichwa", "Mwongozo haukufunguka", "Fomula ya KLWP:", "saa", "dak"},
        {"பயன்பாட்டு அணுகலை வழங்கு", "இப்போது அனுப்பு", "ஐகானை மறை / காட்டு", "குறியீட்டு வழிகாட்டி", "மொழி", "மூடு", "தரவு இல்லை. அனுமதியைப் பார்க்கவும்.", "அனுப்பப்பட்டது: ", "ஐகான் தெரிகிறது", "ஐகான் மறைந்தது", "வழிகாட்டி திறக்கவில்லை", "KLWP சூத்திரம்:", "மணி", "நிமி"},
        {"వినియోగ అనుమతి ఇవ్వండి", "ఇప్పుడు పంపు", "ఐకాన్ దాచు / చూపు", "కోడ్ గైడ్", "భాష", "మూసివేయి", "డేటా లేదు. అనుమతి చూడండి.", "పంపబడింది: ", "ఐకాన్ కనిపిస్తోంది", "ఐకాన్ దాచబడింది", "గైడ్ తెరవలేకపోయాం", "KLWP ఫార్ములా:", "గం", "ని"},
        {"वापर परवानगी द्या", "आता पाठवा", "आयकॉन लपवा / दाखवा", "कोड मार्गदर्शक", "भाषा", "बंद करा", "डेटा नाही. परवानगी तपासा.", "पाठवले: ", "आयकॉन दिसत आहे", "आयकॉन लपवले", "मार्गदर्शक उघडला नाही", "KLWP सूत्र:", "ता", "मि"},
        {"ਵਰਤੋਂ ਦੀ ਇਜਾਜ਼ਤ ਦਿਓ", "ਹੁਣੇ ਭੇਜੋ", "ਆਈਕਨ ਲੁਕਾਓ / ਦਿਖਾਓ", "ਕੋਡ ਗਾਈਡ", "ਭਾਸ਼ਾ", "ਬੰਦ ਕਰੋ", "ਡਾਟਾ ਨਹੀਂ। ਇਜਾਜ਼ਤ ਜਾਂਚੋ।", "ਭੇਜਿਆ: ", "ਆਈਕਨ ਦਿਸਦਾ ਹੈ", "ਆਈਕਨ ਲੁਕਿਆ ਹੈ", "ਗਾਈਡ ਨਹੀਂ ਖੁੱਲ੍ਹੀ", "KLWP ਫਾਰਮੂਲਾ:", "ਘੰ", "ਮਿੰ"},
        {"אישור גישה לנתוני שימוש", "שליחה", "הסתרת / הצגת הסמל", "מדריך קוד", "שפה", "סגירה", "אין נתונים. בדקו את ההרשאה.", "נשלח: ", "הסמל מוצג", "הסמל מוסתר", "לא ניתן לפתוח את המדריך", "נוסחת KLWP:", "ש'", "דק'"},
        {"Πρόσβαση στη χρήση", "Αποστολή τώρα", "Απόκρυψη / εμφάνιση εικονιδίου", "Οδηγός κώδικα", "Γλώσσα", "Κλείσιμο", "Χωρίς δεδομένα. Ελέγξτε την πρόσβαση.", "Στάλθηκε: ", "Το εικονίδιο φαίνεται", "Το εικονίδιο κρύφτηκε", "Ο οδηγός δεν άνοιξε", "Τύπος KLWP:", "ώ", "λ"},
        {"Povolit přístup k využití", "Odeslat", "Skrýt / zobrazit ikonu", "Průvodce kódem", "Jazyk", "Zavřít", "Žádná data. Zkontrolujte přístup.", "Odesláno: ", "Ikona je viditelná", "Ikona je skrytá", "Průvodce nelze otevřít", "Vzorec KLWP:", "h", "min"},
        {"Permite accesul la utilizare", "Trimite acum", "Ascunde / arată pictograma", "Ghidul codului", "Limbă", "Închide", "Fără date. Verifică accesul.", "Trimis: ", "Pictogramă vizibilă", "Pictogramă ascunsă", "Ghidul nu s-a deschis", "Formula KLWP:", "h", "min"},
        {"Használati hozzáférés megadása", "Küldés most", "Ikon elrejtése / mutatása", "Kódútmutató", "Nyelv", "Bezárás", "Nincs adat. Ellenőrizd a hozzáférést.", "Elküldve: ", "Az ikon látható", "Az ikon rejtve", "Az útmutató nem nyílt meg", "KLWP-képlet:", "ó", "p"},
        {"Giv adgang til brugsdata", "Send nu", "Skjul / vis ikon", "Kodeguide", "Sprog", "Luk", "Ingen data. Tjek adgangen.", "Sendt: ", "Ikonet vises", "Ikonet er skjult", "Guiden kunne ikke åbnes", "KLWP-formel:", "t", "min"},
        {"Salli käyttötietojen luku", "Lähetä nyt", "Piilota / näytä kuvake", "Koodiopas", "Kieli", "Sulje", "Ei tietoja. Tarkista käyttöoikeus.", "Lähetetty: ", "Kuvake näkyvissä", "Kuvake piilotettu", "Opasta ei voitu avata", "KLWP-kaava:", "t", "min"},
        {"Gi tilgang til bruksdata", "Send nå", "Skjul / vis ikon", "Kodeguide", "Språk", "Lukk", "Ingen data. Sjekk tilgangen.", "Sendt: ", "Ikonet vises", "Ikonet er skjult", "Kunne ikke åpne guiden", "KLWP-formel:", "t", "min"},
        {"Ba da izinin amfani", "Aika yanzu", "Ɓoye / nuna alama", "Jagorar lamba", "Harshe", "Rufe", "Babu bayanai. Duba izini.", "An aika: ", "Alamar na bayyane", "An ɓoye alamar", "An kasa buɗe jagora", "Dabarar KLWP:", "sa'a", "min"}
    };
    static final int ACCESS_OK = 100, ACCESS_NO = 101, TODAY = 102, LAST_SENT = 103, EMPTY_APPS = 104,
        COPY = 105, COPIED = 106, TAB_GUIDE = 107, TAB_SOURCE = 108, TOP_APPS = 109,
        HIDE_ICON = 110, SHOW_ICON = 111, ICON_HINT_TITLE = 112, ICON_HINT_BODY = 113,
        HIDE_CONFIRM = 114, CANCEL = 115, COPY_OPEN = 116, NEED_ACCESS_HINT = 117;

    private static final String[] EXTRA_EN = {
        "Usage access ready",
        "Usage access required",
        "Today's screen time",
        "Updated",
        "No foreground usage recorded yet today.",
        "Copy",
        "Copied",
        "Guide",
        "Source code",
        "Top apps today",
        "Icon style (Yenge / Subtle)",
        "Icon style (Subtle active)",
        "Choose launcher icon",
        "You can always reopen Yenge Sender in three ways:\n• Quick Settings tile: add \"Yenge Sender\"\n• Settings > Apps > Yenge Sender > Open\n• KLWP/KWGT/KLCK launch component: com.yenge.gonder/.Main",
        "Apply",
        "Cancel",
        "Copy open path",
        "Turn on Usage Access for Yenge Sender in system settings, then return here."
    };

    private static final String[] EXTRA_TR = {
        "Kullanım izni açık",
        "Kullanım izni gerekli",
        "Bugünkü ekran süresi",
        "Güncellendi",
        "Bugün henüz kayıtlı ekran kullanımı yok.",
        "Kopyala",
        "Kopyalandı",
        "Rehber",
        "Kaynak kodu",
        "Bugün en çok kullanılanlar",
        "Simge stili (Yenge / Sade)",
        "Simge stili (Sade aktif)",
        "Başlatıcı simgesini seç",
        "Yenge Sender'ı üç yoldan her zaman yeniden açabilirsin:\n• Hızlı Ayarlar kutucuğu: \"Yenge Sender\" ekle\n• Ayarlar > Uygulamalar > Yenge Sender > Aç\n• KLWP/KWGT/KLCK açma yolu: com.yenge.gonder/.Main",
        "Uygula",
        "Vazgeç",
        "Açma yolunu kopyala",
        "Sistem ayarlarından Yenge Sender için Kullanım Erişimi iznini açıp geri dön."
    };

    static int current(Context c) {
        int i = c.getSharedPreferences("p", 0).getInt("lang", 0);
        return (i >= 0 && i < TEXT.length) ? i : 0;
    }
    static void set(Context c, int lang) { c.getSharedPreferences("p", 0).edit().putInt("lang", lang).apply(); }
    static String get(Context c, int id) {
        int cur = current(c);
        if (id >= 100) {
            int idx = id - 100;
            return (cur == 1 ? EXTRA_TR : EXTRA_EN)[idx];
        }
        return TEXT[cur][id];
    }
}
