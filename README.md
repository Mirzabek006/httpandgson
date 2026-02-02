Http Client
Before jdk 11
Javada java.net.URL va java.net.URLConnection class'lari tarmoq reurslari,external serverlar ulanish 
va ular bilan ishlash uchun ishlatiladi.JDK 11 dan oldin bu class'lar tarmoq operatsiyalari uchun asosiy
vositalar bo'lib xizmat qilgan.
URL class'i Uniform Resource Locator (URL) ni ifodalash va u bilan ishlash uchun ishlatiladi. U tarmoq usulni
U tarmoq resurslariga murojat qilish uchun standartlashtirilgan usulni ta'minlaydi.URL manzilini tahlil (parse),uning qismlarini
olish resursga ulanish imkonini beradi.
Konstruktorlari:
URL(String spec) // To'liq user ma'lumotlarni oladi, masalan,"http://example.com"
URL(String protocol,String host,String file)//Protokol ,host va fayl yo'lini belgilaydi
URL(String protocol,String host, int port,String file)// Portni ham qo'shish imkonini beradi.
Asosiy metodlari:
getProtocol():Protokolni qaytaradi(masalan,"http","https","ftp").
getHost():Host nomini qaytaradi (masalan,"example.com").
getPort():Port raqamni qaytaradi
getPath():Resurs yo'lini qaytaradi
getQuery():So'rov parametrlarini qaytaradi(masalan,"id=123").
openConnection():URL bilan bog'lanish uchun URLConnection ob'ektini qaytaradi.
openStream():Resursdan oqim (InputStream) ochadi,masalan, veb sahifa ma'lumotlarni o'qish uchun.

URLConnection classi
URLConnection classi URL orqali resurs bilan haqiqiy aloqani boshqaradi.Bu class ma'lumotlarni o'qish (GET)
so'rovlari yoki yozish (POST so'rovlari) kabi operatsiyalarni amalga oshirish uchun ishlatiladi.U java,net paketida 
joylashgan va ko'pincha HTTP ,HTTPS kabi protokollar bilan ishlaydi.
Ish tartibi:
1.URL.openCoonection() orqali URLConnection ob'ekti olinadi.
2.So'rov sozlamalar (header,metod ,va h.k.) konfiguratsiya qilinadi.
3.Ma'lumotlar o'qiladi yoki yoziladi.
Asosiy methodlari
connect():Resursga ulanadi.
getInputStream():Resursdan ma'lumotlarni yozish uchun oqim qaytaradi.
setRequestProperty(String key,String value):So'rov headrelarni o'rnatadi(masalan,"User-Agent");
getHeaderField(String name):Javob headerlarni oladi.
setDoInput(boolean):Ma'lumot o'qish imkoniyatni yoqadi(default:true)
setDoOutput(boolean):Ma'lumot yozish imkonini yoqadi(default:falsae).
JDK 11 dan oldin HttpURLConnection(URRLConnection ning subclassi)HTTP protokoli bilan ishlash uchun eng 
ko'p ishlatiladigan class edi.U qo'shimcha specific metodlar va funksiyalarni ta'minlaydi.
Asosiy methodlari:
setRequestMethod(String methid):So'rov metodini belgilaydi("GET","POST","PUT", VA H,K.).
getResponseCode():HTTP javob kodini qaytaradi(masalan,200,400).
getResponseMessage():Javob xabarini qaytaradi.
setConnectTimeout(int timeout):Ulanish vaqtini belgilaydi.
setReadTimeout(int timeout):Ma'lumot o'qish vaqtini belgilaydi.
Javada HttpClient JDK 11 dan boshlab java.net.http paketida joriy etilgan zamonaviy API bo'lib ,
tarmoq orqali HTTP so'rovlarini (GET,POST,PUT DELETE va boshqalar) yuborish va javoblarini qabul qilishi
uchun ishlatiladi.U HttpURLConnection ga nisbatan ancha moslashuvchan ,samarali va zamonaviy alternative sifatida
ishlab chiqilgan
HttpClient -HTTP protokoli (HTTP/ VA HTTP/2) orqali so'rovlar yuborish va javoblarni qayta ishlash uchun mo'ljallangan
class.U sinxron va asinxron operatsiyalarni qo'llab quvatlaydi,shuningdek ,HTTP/ ning yangi xususiyatlardan
(masalan, server push va mutiplexing)foydalanish imkonini beradi
Asosiy xususiyatlari
Http /2 qo'llab quvatlash :HTTP/ VA HTTP/ protoklarini avtomatik boshqaradi.
Sinxron asinxron rejimlar:So'rovlar bloklaydigan (synchronous yoki bloklamaydigan (asynchronous) tarzda yuborilishi
mumkin .
Moslashuvchanli:So'rovlar va javoblar uchun ko'plab sozlamalar (header ,timeout, redirect,autentifikatsiya)
Realiktivlik .Asinxron operatsiyalar ComplatableFuture orqali boshqariladi.
WebSocket qo'llab quvatlash:Real vaqtda ikki  tomonlama aloqa uchun WebSocket API taqdim etadi.
Resurslarini samarali boshqarish :Ulanishlar pooling orqali optimallashtiriladi.
 Asosiy komponentlar
 1.HttpClient:
 So'rovlar yuborish uchun asosiy class:
 newBuilder() orqali yaratiladi va sozlanadi(timeout,proxy,autentifikatsiya).
 2.HttpRequest:
 HTTP so'rovini ifodalaydi (URL ,metod,headerlar, body va bsohqalar).
 HttpRequest.Builder orqali sozlanadi.
 3.HttpResponse:
 Sreverdan kelgan va javobni ifodalaydi(status kodi,headerlar ,body).
 BodyHandler va BodySubscriber orqali javob tanasi qayta ishlanadi.
 4.WebSocket(qisman):
 Real vaqt aloqasi uchun ishlatiladi,HttpClient orqali sozlanadi.
 HttpClient obe'ekti HttpClient ob'ekti HttClient.newBuilder() orqali yaratiladi va turli sozlamalar qo'llanilishi
 mumkin.
 version(HttpClient.Version):HTTP/1.1 yoki HTTP/2 ni tanlash(default:HTTP/2 ,agar seveer qo'llab quvatlash).
 connectTimeout(Duration):Serverga ulanish uchun maksimal vaqt.
 followRedirects(Redirect):Redirectlarni avtomatik kuzatish uchun (NEVER ,ALWAYS,NORMAL).
 proxy(ProxySelector):Proxy sozlamalari.
authenticator(Authenticator):Autentifikatsiya (masalan,BasicAuth).
executor(Executor): Asinxron so'rovlar uchun maxsus thread pool.
   HTTPREQUEST yaratish
   HttpRequest so'rovini (URL ,metod,headerlar , body) aniqlash uchun ishlatiladi.
   Asosiy metodlar:
   uri(URI):So'rov manzilini belgilaydi.
   GET(),POST(Body Publisher),PUT(BodyPublisher),DELETE():HTTP metodini tanlaydi.
   heare(String key,String value)So'rov headerlarini qo'shadi
   timeout(Duration):So'rovining javob vaqtini cheklaydi.
   BodyPublishers:Body ma'lumotlarini uzatish uchun.
   ofString(String):Oddit matn yoki JSon.
   ofByteArray(byte[]):Binary ma'lumotlar.
   ofFile(Path): Fayldan ma'lumot.
   noBody(): Body bo'lmagan so'rovlar uchun.
       HTTPRESPONSE qayta ishlash
       HttpResponse server javobini (status kodi,headerlar body) o'z ichiga oladi.Javob tanasi 
       BodyHandler orqali qayta ishlanadi.
       BodyHandlers
       ofString():Javobini String sifatida qaytaradi.
       ofByteArray():Javobini byte[] sifatida qaytaradi.
       ofFile(Path): Javonbini faylga saqlaydi
       ofInputStream():Javobini InputStream sifatida qaytaradi.
       discarding().Javob tanasini etiborsiz qoldiradi.
       ofLines():Javobni satrlar oqimi (Strean<String>) sifatida qaytaradi.
       HttResponse metodlari:
       statusCode(): HTTP status kodini qaytaradi(200,404 va h.k.).
       body():Javob tanasini qaytaradi;
       headers(): Javob heaaderlarini qaytaradi.
       uri():So'rov yuborilgan URI ni qaytaradi.
       version():Ishlatilgan HTTP versiyasini qaytaradi(HTTP/1.1 yoki HTTP/2).
         Gson(Google JSON) -Java obyektlari bilan JSON o'rtasida knverisyani amalga oshirish uchun mo'ljallangan
         kutubxona .U JSON ma'lumotlarni Java class'lari bilan bog'lash imkonini beradi va murakkab ma'lumot 
     tuzilmalarni(masalan,ichma -ich ro'yxatlar, massivlar ,umumiy tiplar )oson boshqarishga yordam beradi.
     Asosiy xususiyatlari:
     Oddiylik:Minimal kod yozish bilan JSON va Java obyektllari o'rtasida konversiya.
     Moslashuvchalik:Turli xil JSON tuzilmalarni qo'llab -quvvatlaydi.
     Tezlik:Yuqori samaradorlik va optimalashtirlgan ishlash.
     Annototsiyalar :JSON kalitlarini Java maydonlari bilan moslashtirish uchun maxsus annotatsiyalar.
     JSON
     JSON - bu ma'lumotlarni kalit-qiymati juftliklari shakilda ifodalovchi format. U JavaScript tilidan
     kelib chiqan bo'lsa-da ,hozirda ko'plab dasturlash tillari(Java, Python ,C## va boshqalar) tomonidan qo'llab
     quvatlanadi.JSON tuzilishi oddiy va ierarxik ma'lumotlarni (masalan,ro'yxatlar ,obyektlar) ifodalashga
     imkon beradi.
     USING Gson
     Maven projectdda Gsondan foydalanish
     <dependency>
     <groupId>com.google.code.gson</groupId>
     <artifactId>gson</artifactId>
     <version>2.10.1</version>
     Creating Gson Insantce 
     Eg oddiy usul -Gson classning konstruktorini chaqirish orqali instansiya yaratish .Bu usul ko'p hollarda 
     standard sozlamalar bilan ishlash ushun yetarli.
     Gson gson= new Gson();
     @Expose ;@Since(double)
     @SerializedName('full_name")
     Creating Gson Instance
     GsonBuilder - bu Gson obyketini sozlash uchun ishlatiladigan Builder dizayn patternga asoslangan class.
     U odddiy new Gson() konstruktoridan farqli o'laroq,maxsus sozlamalar qo'llash imkonini beradi.GsonBuilder
     yordamida sozlamalar qo'llaniladigan so'ng ,create () metodi orqali moslashtirilgan Gson obyektiniolish mumkin.
     Exclude/Ignore Fields
     Javada Gson kutubxonasida ma'lum maydonlarni (fields) JSON serializatsiya yoki deserializatsiya chiqarib tashlash 
     (exclude/ignore) uchun bir nechta usullar mavjud.Bu usullar orqali  qaysi maydonlar JSON'gs kitilmasligi  yoki undan
     o'qilmasligi aniq boshqarish mumkin.
     @Expose /exclideFieldsWithoutExposeAnnoatation()
     transient
     volatile

    excludeFieldsWithModifiers(Gson configuration)
    exludeFieldsWithModifiers(Modifier.VOLATILE)
    excludeFieldsWithModifiers(Modifier.STATIC,Modifier.TRANSIENT)
    Custom Serialization/Deserialization
    Serializatin:Java obyektini JSON formatiga aylnatirish jarayoni .Maxsus serializatsiya bilan obyektini JSONga
    aylantirish o'ziga xos qoidalar qo'llaniladi(masalan,maydon nomlarini o'zgartirish yoki maxsus formatlanishi)
    Deserialization JSON ma'lumotini Java obyektiga aylantirish jarayoni.Maxsus deserializatsiya bilan
    JSON dan obyekt yaratishda maxsus logika qo'llaniladi(masalan, maxsus formatdagi ma'lumotlarini tahlil qilish).
    Gsondan maxsus serializatsiya va deserializatsiya uchun quyidagi interfeyslar ishlatiladi:
    JsonSerializer<T>:Maxsus serializatsiya uchun.Java obyektini JSONGA aylantirish logikasini belgilaydi.
    JsonDeserialzier<T>:Maxsus deserializatsiya uchun. JSONdan Java obyektini  yaratish logikasini belgilaydi.
    TypeAdapter<T>: Serializatsiya va deserializatsiyani birgalikda boshqairsh uchun ishlatiladi(Ko'proq 
    moslashuvchan.lekin murakkabroq).
    Bu interfeyslar GsonBuilder ning registerTypeAdapter() metodi orqali ro'xatdan o'tkaziladi.

 
