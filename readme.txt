Kuantum Kaos Yönetimi — README

Bu proje, Nesneye Yönelik Programlama (OOP) ilkelerini kullanarak dört farklı programlama diliyle aynı oyunun geliştirilmesini içerir:

C#

Java

Python

JavaScript (Node.js)

Her bir dilde; soyut sınıflar, arayüzler, kalıtım, polimorfizm, özel hata yönetimi (Custom Exception) ve sürekli çalışan bir “Kontrol Paneli” içeren oyun döngüsü uygulanmıştır.

🎮 Oyun Senaryosu (Kısa Özet)

“Omega Sektörü”ndeki Kuantum Veri Ambarı’nın amirisiniz.
Göreviniz:

Yeni nesneler üretmek

Nesneleri analiz etmek

IKritik nesnelere acil soğutma uygulamak

Stabilitesi 0 olan bir nesne olursa Kuantum Çöküşü gerçekleşir ve oyun biter.

🧬 Temel Mimarî Gereksinimler

Tüm dillerde ortak olarak aşağıdaki kurallar uygulanmaktadır:

✔ Abstract Class → KuantumNesnesi

ID

Stabilite (0–100 arası / encapsulation)

Tehlike seviyesi

analizEt() → abstract

durumBilgisi() → nesnenin özetini verir

✔ Interface → IKritik

acilDurumSogutmasi() → stabilite +50

✔ Somut Sınıflar
Sınıf	Özellik
VeriPaketi	Tehlikesiz, analizde –5 stabilite
KaranlikMadde	IKritik, analizde –15
AntiMadde	IKritik, analizde –25, analizde özel uyarı
✔ Özel Hata

KuantumCokusuException (veya dillerdeki karşılığı)

Stabilite 0 veya altına düşünce fırlatılır

✔ Game Loop

Sonsuz döngü

Nesne ekle

Listele

Analiz et

Soğutma

Çıkış

📂 Proje Yapısı (Ortak Mantık)
/KuantumKaos/
│
├── CSharp/
│   └── Program.cs, KuantumNesnesi.cs, VeriPaketi.cs ...
│
├── Java/
│   └── Main.java, KuantumNesnesi.java, AntiMadde.java ...
│
├── Python/
│   └── main.py
│
└── JavaScript/
    └── app.js

⚙️ Kurulum ve Çalıştırma
🔵 C# — Çalıştırma Talimatı
Gereken:

.NET 6 veya üzeri

VS Code / Visual Studio

Çalıştırma:
dotnet new console
# C# kodlarını klasöre koy
dotnet run


Kod: /CSharp/ klasöründedir.

🟦 Java — Çalıştırma Talimatı
Gereken:

JDK 17+

VS Code veya IntelliJ

Çalıştırma:
javac Main.java
java Main


Kod: /Java/ klasöründedir.

🟩 Python — Çalıştırma Talimatı
Gereken:

Python 3.10+

Çalıştırma:
python main.py


Kod: /Python/main.py dosyasındadır.

🟨 JavaScript (Node.js) — Çalıştırma Talimatı
Gereken:

Node.js (node -v ile doğrula)

Çalıştırma:
node app.js


Kod: /JavaScript/app.js içindedir.

📄 Kullanılan Kavramlar (Özet Rapor)

Bu projede OOP’nin dört temel ayağı eksiksiz uygulanmıştır:

Encapsulation (Kapsülleme):
Stabilite değişkeni özel setter ile 0–100 arasında tutulmuştur.

Inheritance (Kalıtım):
Tüm nesneler KuantumNesnesi soyut sınıfından türetilmiştir.

Polymorphism (Çok Biçimlilik):
Listeleme ve analiz işlemleri soyut sınıf üzerinden polimorfik olarak yapılmıştır.

Interface Segregation:
Sadece tehlikeli nesnelerin IKritik arayüzünü kullanması sağlanmıştır.

Custom Exception:
Stabilite kritik seviyeye indiğinde oyun özel hata fırlatarak sonlandırılır.

Bu yapı; modüler, genişletilebilir ve gerçek OOP mimarisine uygun bir model sunar.