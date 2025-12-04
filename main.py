import uuid
import random
import sys

class KuantumCokusuException(Exception):
    def __init__(self, id):
        super().__init__(f"Quantum Cokusu! Patlayan nesne ID: {id}")


class IKritik:
    def acil_durum_sogutmasi(self):
        raise NotImplementedError

class KuantumNesnesi:
    def __init__(self, id, baslangic_stabilite, tehlike):
        self.id = id
        if baslangic_stabilite < 0 or baslangic_stabilite > 100:
            raise ValueError("Stabilite 0-100 aralığında olmalı")
        self._stabilite = baslangic_stabilite
        self.tehlike_seviyesi = tehlike

    @property
    def stabilite(self):
        return self._stabilite

    def _azalt_stabilite(self, miktar):
        yeni = self._stabilite - miktar
        if yeni <= 0:
            raise KuantumCokusuException(self.id)
        self._stabilite = yeni

    def _arttir_stabilite(self, miktar):
        self._stabilite = min(100, self._stabilite + miktar)

    def analiz_et(self):
        raise NotImplementedError

    def durum_bilgisi(self):
        return f"ID: {self.id} | Stabilite: {self._stabilite:.1f}% | Tehlike: {self.tehlike_seviyesi}"

class VeriPaketi(KuantumNesnesi):
    def __init__(self, id): super().__init__(id, 100, 1)
    def analiz_et(self):
        self._azalt_stabilite(5)
        print("Veri içeriği okundu.")

class KaranlikMadde(KuantumNesnesi, IKritik):
    def __init__(self, id): super().__init__(id, 80, 7)
    def analiz_et(self):
        self._azalt_stabilite(15)
        print("Karanlık madde analiz edildi.")
    def acil_durum_sogutmasi(self):
        self._arttir_stabilite(50)
        print("Karanlık madde soğutuldu.")

class AntiMadde(KuantumNesnesi, IKritik):
    def __init__(self, id): super().__init__(id, 60, 10)
    def analiz_et(self):
        self._azalt_stabilite(25)
        print("Evrenin dokusu titriyor...")
    def acil_durum_sogutmasi(self):
        self._arttir_stabilite(50)
        print("Antimadde aşırı soğutuldu.")

envanter = []

def yeni_nesne_ekle():
    tip = random.randint(0,2)
    id = str(uuid.uuid4()).split('-')[0]
    if tip == 0:
        n = VeriPaketi(id)
    elif tip == 1:
        n = KaranlikMadde(id)
    else:
        n = AntiMadde(id)
    envanter.append(n)
    print("Yeni nesne eklendi:", n.durum_bilgisi())

def listele():
    print("\n--- ENVANTER ---")
    for n in envanter:
        print(n.durum_bilgisi())

def bul_by_id(id):
    for n in envanter:
        if n.id == id: return n
    return None

def analiz_istegi():
    id = input("Analiz edilecek nesne ID: ").strip()
    n = bul_by_id(id)
    if not n:
        print("Bulunamadı.")
        return
    n.analiz_et()
    print("Analiz tamamlandı. Yeni durum:", n.durum_bilgisi())

def sogutma_istegi():
    id = input("Soğutulacak nesne ID: ").strip()
    n = bul_by_id(id)
    if not n:
        print("Bulunamadı.")
        return
    if isinstance(n, IKritik):
        n.acil_durum_sogutmasi()
        print("Soğutma uygulandı. Yeni durum:", n.durum_bilgisi())
    else:
        print("Bu nesne soğutulamaz!")

def main():
    try:
        while True:
            print("\nKUANTUM AMBARI KONTROL PANELİ")
            print("1. Yeni Nesne Ekle")
            print("2. Tüm Envanteri Listele")
            print("3. Nesneyi Analiz Et (ID ile)")
            print("4. Acil Durum Soğutması Yap (ID ile)")
            print("5. Çıkış")
            secim = input("Seçiminiz: ").strip()
            if secim == "1":
                yeni_nesne_ekle()
            elif secim == "2":
                listele()
            elif secim == "3":
                analiz_istegi()
            elif secim == "4":
                sogutma_istegi()
            elif secim == "5":
                return
            else:
                print("Geçersiz seçim.")
    except KuantumCokusuException as e:
        print("\nSİSTEM ÇÖKTÜ! TAHLİYE BAŞLATILIYOR...")

if __name__ == "__main__":
    main()
