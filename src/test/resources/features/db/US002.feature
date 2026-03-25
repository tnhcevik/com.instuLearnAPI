@DB_US02
Senaryo Taslağı: reserve_meetings tablosundaki toplantıların durumlarına göre toplam sayı ve oranları listele

Given Rezerve edilen toplantılar tablosunda durumlara göre gruplama yapan sorgu hazırlanır
Then Durum "<status>" olmalıdır
And Toplam toplantı sayısı <total_meetings> olmalıdır
And Yüzdelik oran <percentage> olmalıdır

Examples:
| status   | total_meetings | percentage |
| open     | 1              | 0.9091     |
| pending  | 84             | 76.3636    |
| finished | 25             | 22.7273    |