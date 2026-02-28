//package com.byndr.blogbackend.config;
//
//import com.byndr.blogbackend.controller.request.DailyPlanRequest;
//import com.byndr.blogbackend.controller.request.TaskItemRequest;
//import com.byndr.blogbackend.enums.CampType;
//import com.byndr.blogbackend.enums.TaskIdentity;
//import com.byndr.blogbackend.service.DailyProgressService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Configuration
//@RequiredArgsConstructor
//public class DataInitializer implements CommandLineRunner {
//
//    private final DailyProgressService dailyProgressService;
//
//    @Override
//    public void run(String... args) throws Exception {
//        List<DailyPlanRequest> allCamps = new ArrayList<>();
//
//        allCamps.addAll(createOzFarkindalikCamp());
//        allCamps.addAll(createIlkAdimCamp());
//        allCamps.addAll(createZamanYonetimiCamp());
//        allCamps.addAll(createIradeKampiV2());
//
//        dailyProgressService.bulkAddDaily(allCamps);
//    }
//
//    private List<DailyPlanRequest> createOzFarkindalikCamp() {
//        List<DailyPlanRequest> camp = new ArrayList<>();
//        String[] themes = {
//                "Binlerce Kilometrelik Bir Yolculuk Bile Tek Bir Adımla Başlar",
//                "Bir Yılda Yapabileceğimiz Şeyleri Küçümsüyor, Bir Günde Yapabileceğimiz Şeyleri Abartıyoruz",
//                "Farkındalık, Kurtuluşun İlk Adımıdır",
//                "Kendini Bilmek, Tüm Bilgeliğin Başlangıcıdır",
//                "Zihnin Efendisi Olmak",
//                "Sona Bir Kala",
//                "Kampın Son Günü"
//        };
//        String[] questions = {
//                "Neverfap sürecinde başarılı olmak, kendini geliştirmek ve gerçekleştirmek için niçin öz farkındalık sahibi olmalısın?",
//                "Düşüncelerinin seni alıp götürmesini engellemek için neler yapabilirsin?",
//                "Hayatında seni zayıflatan hangi bilişsel çarpıtlamalara, düşünce tuzaklarına sahipsin?",
//                "Hangi duygularını yoğunluklu olarak yaşıyorsun, hangi duyguların seni bağımlılık krizlerine götürüyor?",
//                "Çevrende hayat kaliteni, kişiliğini negatif yönde etkileyen etmenler neler?",
//                "Seni pes ettiren düşünceler, duygula durumlar neler? Bunlara rağmen duygusal istikrarını nasıl sağlayabilirsin?",
//                "Kamp boyunca neler öğrendin, öz farkındalığa dair neleri geliştirdin?"
//        };
//        String[] achievements = {
//                "Bugün farkındalığın ne olduğunu, hayatımızda nasıl bir konumda yer aldığını öğreneceğiz ve düşüncelerin farkına varmak üzere duracağız.",
//                "Düşünce hataları, yanlış inançlarımız, tutumlarımız gelişimimizin önündeki en büyük engeller. Bugün düşünce hatalarını öğreneceğiz.",
//                "Bugün duygusal farkındalık üzerine yoğunlaşacağız.",
//                "Çevresel ve sosyal farkındalığımızı geliştireceğiz.",
//                "Bugün duygusal istikrarı ve anda kalmayı öğreniyoruz.",
//                "Bugün düşünceye yalnızca düşünce gibi bakmayı öğreneceğiz.",
//                "Bugün öz farkındalığı Neverfap çerçevesiyle inceleyip kendimizi nasıl onaracağımızı öğreneceğiz."
//        };
//        String[][] videos = {
//                { "https://youtu.be/GGK4penJIZ4", "https://youtu.be/DBMQkl_mTWU" },
//                { "https://youtu.be/sWpFf-DENpw", "https://youtu.be/ejy-wPSEuT8" },
//                { "https://youtu.be/6sv_W1bREwo", "https://youtu.be/Uq45962s95Q" },
//                { "https://youtu.be/Ea9yCt9PJfE", "https://youtu.be/dVnvCYsXdMg", "https://youtu.be/qDaHU1JR8-M" },
//                { "https://youtu.be/7ivDjmi_Qoc", "https://youtu.be/hGBcYcjMyvE" },
//                { "https://youtu.be/HDrtajN_-JU" },
//                { "https://youtu.be/R-VwzU6GMNQ", "https://youtu.be/dzv7nR7Fpus" }
//        };
//
//        for (int i = 1; i <= 7; i++) {
//            List<TaskItemRequest> tasks = new ArrayList<>();
//            tasks.add(createTask(TaskIdentity.DIS_FIRCALA_SABAH, "Dişini fırçala ve su iç"));
//            tasks.add(createTask(TaskIdentity.GUNAYDIN_MESAJI, "Günaydın mesajı gönder"));
//            tasks.add(createTask(TaskIdentity.YATAK_TOPLA, "Yatağını topla"));
//            tasks.add(createTask(TaskIdentity.CEVAPLA, questions[i - 1]));
//
//            if (i == 1)
//                tasks.add(createTask(TaskIdentity.RAPOR_DOLDUR,
//                        "Kamp boyunca karşılaşabileceğin içsel ve dışsal engelleri listele"));
//            if (i >= 2)
//                tasks.add(createTask(TaskIdentity.SABAH_SAYFASI, "1 paragraf sabah sayfası yaz"));
//            if (i >= 3)
//                tasks.add(createTask(TaskIdentity.DURMA_EGZERSIZI, String.valueOf(Math.min(i - 2, 5)),
//                        Math.min(i - 2, 5) + " dakika bir şey yapmadan dur"));
//            if (i >= 4)
//                tasks.add(createTask(TaskIdentity.GUNUN_OZETI, "Günün videosunu izle ve özetini çıkar"));
//
//            tasks.add(createTask(TaskIdentity.VERI_GIRISI, "Günün verilerini yaz"));
//            tasks.add(createTask(TaskIdentity.PLANLAMA, "Ertesi günü planla"));
//
//            camp.add(DailyPlanRequest.builder()
//                    .dayNumber(i)
//                    .campType(CampType.OZ_FARKINDALIK)
//                    .dailyTheme(themes[i - 1])
//                    .achievements(achievements[i - 1])
//                    .videoUrls(List.of(videos[i - 1]))
//                    .tasks(tasks)
//                    .build());
//        }
//        return camp;
//    }
//
//    private List<DailyPlanRequest> createIlkAdimCamp() {
//        List<DailyPlanRequest> camp = new ArrayList<>();
//        String[] themes = {
//                "Neverfap İlk Adım Kampı: 1. Gün",
//                "Bağımlılıkların Zincirlerini Kıracak Kişilerin 2. Günü",
//                "Neverfap’in Yıldızlarının 3. Günü",
//                "İlk Adım Kampının 4. Günü",
//                "Neverfap Yükseliş Kampının 5. Günü",
//                "İlk Adım - 6. Gün",
//                "7. Gün: Dinlenmemek Üzere Yola Çıkanlar",
//                "8. Gün: Yolun Yarısı",
//                "9. Gün: İnsan Rüzgarda Savrulan Bir Yaprak Değildir",
//                "10. Gün: İnsanın Kaderini Çevresi Belirler",
//                "11. Gün: İnsan Çevresini Şekillendirebilir",
//                "12. Gün: Sosyal Şartlarını Belirleyen Geleceğini Şekillendirir",
//                "13. Gün: Neverfap Sonu Olmayan Bir Gelişim Sürecidir",
//                "14. Gün: Bir Kilometre Taşının Daha Tamamlanması"
//        };
//        String[] questions = {
//                "Bağımlılıkların sana nasıl zarar veriyor? Neden onlardan kurtulmak istiyorsun?",
//                "Pornografi bağımlılığını bir karaktere benzetsen sana nasıl zararlar veriyor? (Gollum örneği)",
//                "Sosyal bağlarını nasıl güçlendirebilirsin? Bağımlılıkla sosyal bağlantıların ilişkisi ne?",
//                "Hayatındaki tüm kötü alışkanlıklardan nasıl kurtulabilirsin? Nasıl bir yol izlemelisin?",
//                "Şimdiye kadar Neverfap sürecinde hangi dersleri çıkardın?",
//                "Bağımlılıktan daha kolay kurtulmak için yaşamındaki hangi problemleri çözmen gerekir?",
//                "Pornografiden kurtulmayı zorlaştıran unsurlar neler?",
//                "Hangi düşünce tuzakları ve tavizler sürecini bozmana neden oldu?",
//                "Sende bir kriz nasıl geliyor, ilk neler hissediyorsun? Verdiğin tavizler neler?",
//                "Bağımlılıktan kurtulma motivasyonlarını; fiziksel, psikolojik, sosyal boyutlarıyla yaz.",
//                "Yoksunluk dönemini daha rahat atlatabilmek adına neler yapabilirsin?",
//                "Mevcut süreçte karşılaşacağın en kötü zorluklar neler ve nasıl aşabilirsin?",
//                "Bağımlılık krizlerini başarıyla atlatmak için neler yapabilirsin?",
//                "Neverfap felsefesini hayatına nasıl uygulayabilirsin?"
//        };
//        String[] achievements = {
//                "Kampımıza ilk olarak “bağımlılıklar” ile başlıyoruz. Bağımlılıkların nasıl bir yapısı olduğunu öğrenirken günün içerikleri kendi pornografi bağımlılığı sürecimizi düşünmemizi sağlayacak.",
//                "Bugün bağımlılıkların yapısından devam edeceğiz. Kampın ilk üç gününü bağımlılıkların yapısını anlayarak geçireceğiz. Bugünkü kazanımlarımız dopamin ve prefrontal korteks üzerine olacak.",
//                "Bugün bağımlılıklardan ve kötü alışkanlıklardan nasıl kurtulabileceğimizi, hangi yolları izleyebileceğimizi ve bu yollarda nelerle karşılaşacağımızı öğreneceğiz.",
//                "Bugün Neverfap’e ve pornografi bağımlılığından kurtulma sürecine giriş yapacağız.",
//                "Bugün sürecimizde karşımıza çıkacak engelleri ve bunlara karşı nasıl duracağımızı öğreniyoruz.",
//                "Bugün pornografinin etkilerini derli toplu bir şekilde öğreneceğiz. 5 video gözünüzü korkutmasın her biri 5-6 dakikalık videolar.",
//                "Bugün Neverfap sürecine dair sıkça yapılan hataları ve düşülen yanılgıları öğreneceğiz. Bizim gelişimimizi engelleyen bilmediklerimizden çok yanlış bildiklerimizdir.",
//                "Bugün yalnızca sıkça sorulan soruları tamamlanamanızı, aklınıza takılan büyüklü küçüklü tüm soruları yanıtlamanızı istiyoruz.",
//                "Bugün pornografinin temel zararları üzerine son kez durup zihnimizdeki kaldıysa olumlu algısını ortadan kaldıracağız.",
//                "Bugün pornografinin zararlarını artık bir kenara koyuyor ve Neverfap’in etkileri üzerine yoğunlaşıyoruz.",
//                "Bugün Neverfap sürecinde nelerin bizi zorlayacağını, başımıza nelerin geleceğini öğreneceğiz.",
//                "Bugün bağımlılık krizlerini, bizleri nelerin krize sokabileceğini ve bu krizlere karşı neler yapabileceğimizi öğreneceğiz.",
//                "Bugün relapse’ler hakkında bilgi düzeyimizi arttıracak, relapse’lere dair donanımlı ve hazırlıklı hale geleceğiz.",
//                "Bugün Neverfap felsefesi üzerine durup Neverfap’in bir tık ötesini öğreneceğiz."
//        };
//        String[][] videoUrls = {
//                { "https://youtu.be/Jf7KmmK2GY4", "https://youtu.be/n3-B9CU6jYE", "https://youtu.be/w4yzcFS9RMI" },
//                { "https://youtu.be/JC_Ixv5Ygvw", "https://youtu.be/F40cI_NHw9Y", "https://youtu.be/VDcnteWfgW0" },
//                { "https://youtu.be/Ky_aNuSAaSM", "https://youtu.be/e9SItsr6Hts" },
//                { "https://neverfapakademi.com/pornografi-bagimliligindan-kurtulmak/", "https://youtu.be/1CYUE3n0NhI" },
//                { "https://youtu.be/EPeAOAwMbCE",
//                        "https://neverfapakademi.com/surecinizde-karsilacaginiz-ilk-canavar-chaser/",
//                        "https://youtu.be/CkXI3OYv_vs" },
//                { "https://youtu.be/f-Fdw5uJ5DE", "https://youtu.be/GaGn6BW6cXQ", "https://youtu.be/-RrA4dwKKO4",
//                        "https://youtu.be/UexIuqblm-c", "https://youtu.be/WEPyLYvfads" },
//                { "https://youtu.be/oCA2DtudABE", "https://youtu.be/yN34tOc4sq8",
//                        "https://neverfapakademi.com/neverfap-ile-ilgili-5-yanlis-algi/" },
//                { "https://neverfapakademi.com/sikca-sorulan-sorular/" },
//                { "https://neverfapakademi.com/prefrontal-korteks-ve-amigdala/",
//                        "https://neverfapakademi.com/pornografi-ve-anksiyete/",
//                        "https://neverfapakademi.com/problemlerden-kacma-escapism/" },
//                { "https://neverfapakademi.com/32-kisiden-neverfap-etkileri",
//                        "https://neverfapakademi.com/neverfapin-bitmeyen-enerjisi-nereden-geliyor/",
//                        "https://youtu.be/ZKxBkN0_yMA" },
//                { "https://neverfapakademi.com/surecinizde-karsilacaginiz-ilk-canavar-chaser/",
//                        "https://neverfapakademi.com/neverfap-surecinizde-karsilasacaginiz-tuzaklar/",
//                        "https://youtu.be/0wKv1Yy_wv4" },
//                { "https://neverfapakademi.com/bagimlilik-krizlerini-nasil-atlatirsin/",
//                        "https://neverfapakademi.com/harekete-geciriciler-ve-pornografi-bagimliligi/",
//                        "https://youtu.be/N89ABiDVYYs" },
//                { "https://neverfapakademi.com/relapse-olduysan-ne-yapmalisin-relapse-karsi-tavsiyeler/",
//                        "https://youtu.be/j9I2UoeKlQM", "https://youtu.be/mPSPodMBx24" },
//                { "https://neverfapakademi.com/sisifos-gunlukleri-01-neverfapin-2-asamasi/",
//                        "https://youtu.be/yXqo8RvECd8",
//                        "https://neverfapakademi.com/neverfap-varolussal-bir-meseledir/" }
//        };
//
//        for (int i = 1; i <= 14; i++) {
//            List<TaskItemRequest> tasks = new ArrayList<>();
//            tasks.add(createTask(TaskIdentity.DIS_FIRCALA_SABAH, "Dişini fırçala ve su iç"));
//            tasks.add(createTask(TaskIdentity.GUNAYDIN_MESAJI, "Günaydın mesajı"));
//            tasks.add(createTask(TaskIdentity.CEVAPLA, questions[i - 1]));
//
//            if (i >= 2)
//                tasks.add(createTask(TaskIdentity.YATAK_TOPLA, "Yatağını topla ve fotoğrafını paylaş"));
//            if (i >= 3) {
//                int pages = (i < 5 ? 1 : i < 7 ? 3 : i < 10 ? 7 : 15);
//                tasks.add(createTask(TaskIdentity.KITAP_OKU, String.valueOf(pages),
//                        pages + " sayfa kitap oku (Pornodaki Beyin)"));
//            }
//            if (i >= 4)
//                tasks.add(createTask(TaskIdentity.SPOR, "Sabah esneme hareketleri yap"));
//            if (i >= 5)
//                tasks.add(createTask(TaskIdentity.GUNUN_OZETI, "İçeriklerde öğrendiklerini yaz"));
//            if (i >= 7)
//                tasks.add(createTask(TaskIdentity.NOT_OKUMA, "Son 3 günde aldığın notları oku"));
//            if (i >= 9)
//                tasks.add(createTask(TaskIdentity.KRIZ_HAYAL_ET, "Kriz anını hayal et"));
//            if (i >= 10)
//                tasks.add(createTask(TaskIdentity.GUNLUK_TUTMA, "1 cümle günlük tut"));
//            if (i >= 12)
//                tasks.add(createTask(TaskIdentity.SUKRAN_NOTU, "Müteşekkir olduğun bir şey yaz"));
//
//            tasks.add(createTask(TaskIdentity.RAPOR_DOLDUR, "Günün raporunu doldur"));
//
//            camp.add(DailyPlanRequest.builder()
//                    .dayNumber(i)
//                    .campType(CampType.ILK_ADIM)
//                    .dailyTheme(themes[i - 1])
//                    .achievements(achievements[i - 1])
//                    .videoUrls(List.of(videoUrls[i - 1]))
//                    .tasks(tasks)
//                    .build());
//        }
//        return camp;
//    }
//
//    private List<DailyPlanRequest> createZamanYonetimiCamp() {
//        List<DailyPlanRequest> camp = new ArrayList<>();
//        String[] themes = {
//                "Zamanını Yöneterek Bağımlılıklarından Kurtulacak Neverfaplilerin 1. Günü",
//                "Zaman Yönetimi - 2. Gün",
//                "Zaman Yönetim Kampı 3. Gün",
//                "Zaman Yönetimi Kampı 4. Günü",
//                "Zaman Yönetimi Kampı 5. Gün",
//                "Zaman Yönetimi Kampı 6. Gün",
//                "Zaman Yönetimi - 7. Gün",
//                "Zaman Yönetim Kampı 8. Günü",
//                "Zaman Yönetimi - 9. Gün",
//                "10. -SON 5- Gün",
//                "11. Gün -Son 4 Gün-",
//                "12. Gün -Son 3 Gün-",
//                "Zaman Yönetimi - 13. Gün",
//                "Zaman Yönetimi - 14. Gün"
//        };
//        String[] questions = {
//                "Zaman yönetimi kampından beklentilerin neler? 14 günü verimli geçirmek için ne yapmalısın?",
//                "Geçmişte yaptığın hatalar ve bu hatalardan aldığın dersler neler?",
//                "Gün içerisinde zamanını harcadığın tuzaklar neler? Boş zamanları nasıl değerlendirebilirsin?",
//                "Hangi durumlarda dışsal odaklı davranıyorsun? Odağını nasıl içeriye alabilirsin?",
//                "Kendini nasıl çok yönlü ve önceliklerine vakit ayırabilen birine dönüştürebilirsin?",
//                "Hayatındaki anlamlı amaçlar neler? Değerlerinle ne kadar örtüşüyor?",
//                "80/20 ilkesini ve zaman yönetimi tekniklerini hayatına nasıl adapte edersin?",
//                "Eisenhower matrisini 5 yaşında bir çocuğun anlayacağı basitlikte açıkla.",
//                "Akıllı telefonlar bir anda yok olsa artan vaktini nasıl değerlendirirdin?",
//                "Hayattaki hedeflerin, amaçların neler? Geleceğe dair neler içini şenlendiriyor?",
//                "Seni sabahın erken saatlerinde kaldıracak hangi amaçlara, tutkulara sahipsin?",
//                "Şimdiye kadar yaptığın planlarda düştüğün yanılgılar ve hatalar nelerdi?",
//                "Hayatında neleri erteliyor, nelerden kaçıyorsun? Erteleme kökeninde ne var?",
//                "Gün içerisinde verimini neler düşürüyor? Neler verimli çalışmanı engelliyor?"
//        };
//        String[] achievements = {
//                "Bugün zaman yönetimine giriş yapıyoruz ve günlük verilerimizi tutmaya başlıyoruz.",
//                "Bugün ilk olarak geçmişe dair bakış açımızın bizi nasıl etkilediğini, gelişim zihin yapısını ve engellerden kurtulmayı öğreneceğiz.",
//                "Bugün zaman yönetimini Kerem Köseoğlu’ndan kendi deneyimleri ve kullandığı teknikler ile öğreneceğiz.",
//                "Bugün zaman yönetimine nereden başlayacağımızı, önceliklerimiz için nasıl zaman oluşturacağımızı öğreneceğiz. SWOT analizi ve Johari penceresini de öğreneceğiz.",
//                "Bugün “anlam” üzerine yoğunlaşacak, anlama farklı perspektiflerden; ikigai, logoterapi’den bakacağız.",
//                "Bugün yaşantımızda “niçin” amaçlara ve hedeflere sahip olmamız gerektiğini ve iyi bir hedef belirlemek için nelere ihtiyacımız olduğunu öğreneceğiz.",
//                "Zaman yönetimi temel felsefesini pekiştiriyoruz.",
//                "Bugün, 9. günde gelecek dijital detoks görevinden önce “dopamin ve dijtal detoks” kavramlarını öğreneceğiz.",
//                "Bugün 9 gün boyunca elde ettiğimiz kazanımları zaman yönetimi ile ilgili hazırlanan kapsayıcı içeriklerle pekiştireceğiz.",
//                "Bugün zaman yönetiminin önemli unsurlarından uyku üzerinde duracak, kaliteli bir uyku için neler yapabileceğimizi öğreneceğiz.",
//                "Bugün plan yapmayı ve planlamanın inceliklerini öğreneceğiz.",
//                "Bugün erteleme hastalığına karşı neler yapabileceğimizi öğreneceğiz.",
//                "Bugün verimliliği, daha az zamanda daha çok sonuç almayı öğreneceğiz.",
//                "Bugün dengeyi bozacak mükemmeliyetçiliği ve neticesinde ortaya çıkan tükenmişliği öğreneceğiz."
//        };
//        String[][] videoUrls = {
//                { "https://youtu.be/5eVGjdVEfkI", "https://youtu.be/E9jrlvHf_vg" },
//                { "https://youtu.be/m4P3hqirGa0", "https://youtu.be/arg4vso1hSU", "https://youtu.be/KUWn_TJTrnU" },
//                { "https://youtu.be/pajWlIw-pFE" },
//                { "https://youtu.be/2MpkFGDlmwQ", "https://youtu.be/q-DDqoWUnyk", "https://youtu.be/8yqoe1QjEgs" },
//                { "https://youtu.be/FedzCzSVYtA", "https://youtu.be/nnT47a6K5Gk", "https://youtu.be/aJEGIFagMvM" },
//                { "https://youtu.be/jBmVW3Hy90g", "https://youtu.be/UEbrMTK4Ixc", "https://youtu.be/I30P-mFWdwg" },
//                { "https://youtu.be/5eVGjdVEfkI" },
//                { "https://youtu.be/nPeVAz5T9Ho", "https://youtu.be/mDAO_vHOjXs", "https://youtu.be/uf5thnhu0bs" },
//                { "https://youtu.be/m5Gte76TTNg", "https://youtu.be/JYH7gMhjKwg", "https://youtu.be/PQtCdGuv1pc" },
//                { "https://youtu.be/ax9AZ9s5Mbo", "https://youtu.be/i8g2K5hP8Wo", "https://youtu.be/MDSQ9CEZC1w" },
//                { "https://youtu.be/utono6ursgs", "https://youtu.be/r57RbcLmcEc", "https://youtu.be/DRMviWuYarE",
//                        "https://youtu.be/f5YPxYvEJCI" },
//                { "https://youtu.be/oN_8J6W8iJE", "https://youtu.be/_moe4-SX6cM", "https://youtu.be/Rd_M9vBp-Jg" },
//                { "https://youtu.be/JClap8zgC4E", "https://youtu.be/fpxGdBa4fSg", "https://youtu.be/QPPRgljWM6U" },
//                { "https://youtu.be/Qn-33CY3dlw", "https://youtu.be/GIwkQl8IGUc", "https://youtu.be/Fuv59BhKf_Q" }
//        };
//
//        for (int i = 1; i <= 14; i++) {
//            List<TaskItemRequest> tasks = new ArrayList<>();
//            tasks.add(createTask(TaskIdentity.DIS_FIRCALA_SABAH, "Dişini fırçala ve su iç"));
//            tasks.add(createTask(TaskIdentity.GUNAYDIN_MESAJI, "Günaydın mesajı"));
//            tasks.add(createTask(TaskIdentity.CEVAPLA, questions[i - 1]));
//
//            if (i >= 2)
//                tasks.add(createTask(TaskIdentity.SPOR, "Sabah esneme hareketleri yap"));
//            if (i >= 3)
//                tasks.add(createTask(TaskIdentity.MEDITASYON_SABAH, "Nefes egzersizi yap (4-8)"));
//            if (i >= 4) {
//                tasks.add(createTask(TaskIdentity.GUNUN_OZETI, "Grupta paylaşılan içeriklerin özetini çıkar"));
//                tasks.add(createTask(TaskIdentity.KAHVE_SINIRI, "21:00'den sonra kahve içme"));
//            }
//            if (i >= 5) {
//                tasks.add(createTask(TaskIdentity.NOT_OKUMA, "Önceki günün notlarını oku"));
//                tasks.add(createTask(TaskIdentity.SEKER_DETOKSU, "18:00'dan sonra şekerli içecekleri tüketme"));
//            }
//            if (i >= 6)
//                tasks.add(createTask(TaskIdentity.YATAK_TOPLA, "Yatağını topla"));
//            if (i >= 9)
//                tasks.add(createTask(TaskIdentity.KITAP_OKU, "2", "Minimum 2 sayfa kitap oku"));
//            if (i >= 10)
//                tasks.add(createTask(TaskIdentity.GUNLUK_TUTMA, "1 cümle günlük tut"));
//            if (i >= 11)
//                tasks.add(createTask(TaskIdentity.MEDITASYON_SABAH, "Minimum 2 dakika meditasyon yap"));
//
//            tasks.add(createTask(TaskIdentity.VERI_GIRISI, "Günün verilerini yaz"));
//            tasks.add(createTask(TaskIdentity.PLANLAMA, "Ertesi günü planla"));
//
//            camp.add(DailyPlanRequest.builder()
//                    .dayNumber(i)
//                    .campType(CampType.ZAMAN_YONETIMI)
//                    .dailyTheme(themes[i - 1])
//                    .achievements(achievements[i - 1])
//                    .videoUrls(List.of(videoUrls[i - 1]))
//                    .tasks(tasks)
//                    .build());
//        }
//        return camp;
//    }
//
//    private List<DailyPlanRequest> createIradeKampiV2() {
//        List<DailyPlanRequest> camp = new ArrayList<>();
//        String[] questions = {
//                "İrade Kampı V2'ye katılma motivasyonun neler? 28 günün sonunda nelerin değişmesini istiyorsun?",
//                "Günlerin ve haftaların nasıl geçiyor? Yaptıkların yapman gerekenlerle ne kadar örtüşüyor?",
//                "Niçin Neverfap sürecinde başarılı olmalısın? Bu başarıyı sürdürmek neden önemli?",
//                "Geçmişinde yaptığın ve ders çıkardığın hatalar nelerdi?",
//                "Hayattan doyum aldığın kaynaklar neler? Faydalı ve zararlı doyum kaynaklarını yaz.",
//                "Sence neler iradene zarar veriyor? Güçlü bir irade için hangi yüklerden kurtulman gerekli?",
//                "Gelecekteki hayallerin, amaçların ve hedeflerin neler?",
//                "Sabah erken kalkmak için sebeplerin neler? Niçin erken kalkmalısın?",
//                "Daha erken yatmak ve daha erken kalkmak için neler yapabilirsin?",
//                "Hayatından telefon bir anda çıksa, telefona ayırdığın vakit nelere dağıtabilirsin?",
//                "Dopamin sistemini dengesizleştiren, bilişsel performansını engelleyen neler var?",
//                "Çalışmalarını daha hızlı ve verimli gerçekleştirmeni engelleyen dikkat dağıtıcıların neler?",
//                "1 yıl sonra olmak istediğin sen hangi özelliklere sahip? Bir günün nasıl geçer?",
//                "Olmak istediğin sen ve hedeflerin için nasıl bir gün geçirmen gerekli?",
//                "İleride Neverfap sürecini bozacak olursan, bu hangi sebeplerden kaynaklanabilir?",
//                "Enerjini ve zamanını çalan zaman tuzakları, enerji vampirleri neler?",
//                "Neverfap'ten önceki sen ile şimdiki sen arasındaki farklar neler?",
//                "Gelecekte neler seni yolundan alıkoyabilir, bu engelleri nasıl aşabilirsin?",
//                "Seni neler niçin strese sokuyor? Bunlar için neler yapabilirsin?",
//                "Hayatında sana ilham veren idollerin kimler, bu kişilerden neler öğrendin?",
//                "21 gün boyunca sürdürdüğün alışkanlıkları sürdürme sebeplerin neler?",
//                "Bazen kendi yaptığımız olumlu şeyleri görmezden gelebiliyoruz. Başkası yapsa takdir edeceğin neleri yapıyorsun?",
//                "Sabah erken kalkmaya dair engellerin neler? Neler erken kalkmanı engelliyor?",
//                "19. günde cevapladığın seni nelerin strese soktuğuna dair neler yaptın? Atabileceğin en ufak adım nedir?",
//                "Şimdiye kadar kendine söylediğin yalanlar nelerdi?",
//                "Verimli çalışmanı engelleyen unsurlar neler? Daha verimli çalışabilmek adına neler yapabilirsin?",
//                "Özgüvenine zarar veren ve özgüvenini besleyen unsurlar neler?",
//                "Kampta elde ettiğin kazanımlar nelerdi ve bu kazanımları nasıl sürdürebilirsin?"
//        };
//        String[] achievements = {
//                "Bugün daha zorlu olan V2 kampına giriş yapıyoruz ve motivasyonlarımızı tazeliyoruz.",
//                "Bugün dopamin, prefrontal korteks ve bağımlılıkların beynimizdeki etkilerini derinlemesine öğreneceğiz.",
//                "Bugün kriz yönetimi ve anda kalma becerilerimizi geliştireceğiz.",
//                "Bugün planlama ve öz disiplin üzerine yoğunlaşuyoruz.",
//                "Bugün alışkanlıkların gücünü ve nasıl şekillendirebileceğimizi öğreneceğiz.",
//                "Bugün günlük tutmanın ve kendine hesap vermenin önemini kavrayacağız.",
//                "Bugün bir haftalık sürecimizi değerlendirip gelecekteki hedeflerimizi netleştireceğiz.",
//                "İkinci haftamıza erken kalkma ve sabah disiplini ile başlıyoruz.",
//                "Bugün dijital detoksun ikinci aşamasına geçerek telefon kullanımımızı daha da kontrol altına alıyoruz.",
//                "Bugün şeker detoksuyla vücudumuzu ve zihnimizi arındırmaya başlıyoruz.",
//                "Bugün meditasyonun bağımlılık tedavisindeki gücünü öğreneceğiz.",
//                "Bugün verimliliği ve dikkat dağıtıcılarla başa çıkma yollarını öğreneceğiz.",
//                "Bugün uyku kalitemizi arttırmak için beslenme düzenimizi optimize ediyoruz.",
//                "İkinci haftamızı tamamlarken nöroplastisite ve beynimizin iyileşme gücünü öğreneceğiz.",
//                "Bugün stres ve bağımlılık arasındaki ilişkiyi ve 'yaşamdaki anlam' konusunu öğreneceğiz.",
//                "Bugün zaman tuzaklarını ve enerjimizi sömüren unsurları fark edip onlara karşı stratejiler geliştireceğiz.",
//                "Bugün geçmişteki sen ile şimdiki sen arasındaki farkı gözlemleyip gelişimin sancılı ama gerekli olduğunu öğreneceğiz.",
//                "Bugün gelecekteki engelleri öngörüp, kriz anları için acil durum planı oluşturmayı öğreneceğiz.",
//                "Bugün stres kaynaklarımızı Stoacı bir bakış açısıyla değerlendirip tavrımızı belirleyeceğiz.",
//                "Bugün ilham veren figürlerin hayatlarından dersler çıkarıp karakterimizi güçlendirmeyi öğreneceğiz.",
//                "Üçüncü haftamızı tamamlarken edindiğimiz alışkanlıkların kalıcı hale gelmesi için 'neden'lerimize odaklanacağız.",
//                "Bugün Stoacılık disiplini ile kendimize dürüst olmayı ve başarılarımızı takdir etmeyi öğreneceğiz.",
//                "Bugün sabah disiplinimizi ve uyku düzenimizi optimize ederek güne nasıl daha dinç başlayabileceğimizi öğreneceğiz.",
//                "Stresle başa çıkma stratejilerimizi test edip, etkili adımları atmayı sürdüreceğiz.",
//                "Bugün kendimize söylediğimiz yalanlarla yüzleşip dürüstlüğün gücünü öğreneceğiz.",
//                "Bugün verimliliği engelleyen unsurları Stoacı bir disiplinle ele alıp odaklanma becerimizi arttıracağız.",
//                "Özgüvenimizi besleyen unsurları fark edip Neverfap sürecinin karakterimiz üzerindeki etkilerini pekiştireceğiz.",
//                "Kampı tamamlarken kazandığımız alışkanlıkları hayat boyu sürecek bir felsefeye dönüştürmeyi öğreneceğiz."
//        };
//        String[][] videoUrls = {
//                { "https://youtu.be/i8g2K5hP8Wo", "https://youtu.be/vdMmwevKEVg" },
//                { "https://youtu.be/s3ddILpSdF4", "https://youtu.be/LOo8dK8GLqc", "https://youtu.be/xswKyUcdAvM" },
//                { "https://youtu.be/KY7jpe7QBT8", "https://youtu.be/ybkhJMb1W9s", "https://youtu.be/wr_5h3LVzXg" },
//                { "https://youtu.be/TqHw5tneci8", "https://youtu.be/MDSQ9CEZC1w", "https://youtu.be/LyncP2WoE18" },
//                { "https://youtu.be/m4P3hqirGa0", "https://youtu.be/zo87FuBPyaY", "https://youtu.be/RcGyVTAoXEU" },
//                { "https://youtu.be/5KEC4iq_Puo", "https://youtu.be/atbo9kr7_2M" },
//                { "https://youtu.be/uf5thnhu0bs", "https://youtu.be/HucWulqVgkM", "https://youtu.be/hQRbZp5M0HQ" },
//                { "https://youtu.be/coMTLM_Mbs8", "https://youtu.be/dRkIZQK0Esk" },
//                { "https://youtu.be/hVNYoG93pS4", "https://youtu.be/T_iK_ijiTjQ", "https://youtu.be/vdB6Ap21uII" },
//                { "https://youtu.be/ash6c3I-_Ks", "https://youtu.be/rRFA1kM2GkY", "https://youtu.be/4tWmywk_S8A" },
//                { "https://youtu.be/hsbjDf_yxcY", "https://youtu.be/H9HaNUqoJcE", "https://youtu.be/_V6BEdqFEEU",
//                        "https://youtu.be/NnWjvm6lsNY", "https://youtu.be/BLV49-Aa-5Y",
//                        "https://neverfapakademi.com/gunluk-kararlarinizi-nasil-en-faydali-hale-getirirsiniz/" },
//                { "https://youtu.be/8cIo2Mg_roM", "https://youtu.be/GYZR0nEkqiA", "https://youtu.be/R-VwzU6GMNQ",
//                        "https://youtu.be/R-VwzU6GMNQ" },
//                { "https://youtu.be/s2p5Xg4cLYA", "https://youtu.be/eQa96jkPrNk", "https://youtu.be/Rbqlt3usyK8",
//                        "https://youtu.be/m9L4sU1G7mY" },
//                { "https://youtu.be/Fuv59BhKf_Q", "https://youtu.be/e9SItsr6Hts" },
//                { "https://youtu.be/OtfHOVNNtfY", "https://youtu.be/FedzCzSVYtA", "https://youtu.be/CzfZmQnHKJE",
//                        "https://youtu.be/CVqTmuFvB38", "https://neverfapakademi.com/nasil-daha-verimli-calisirsin/" },
//                { "https://youtu.be/8Hg73Y55U2A", "https://youtu.be/lxS20dBMl3k", "https://youtu.be/jjGrnsTYTjM",
//                        "https://youtu.be/9f387mHh-Cw" },
//                { "https://youtu.be/Dk-uk9IT1jA", "https://youtu.be/QL9uDt_or2c", "https://youtu.be/v43ECQyAkHQ",
//                        "https://youtu.be/_vzAUl1lA4U",
//                        "https://neverfapakademi.com/stresli-oldugunuzda-porno-izlemek-en-saglikli-cozum-mu/" },
//                { "https://youtu.be/2Qp4yiit3Vo", "https://youtu.be/jBmVW3Hy90g", "https://youtu.be/pa18bQJR3i0",
//                        "https://youtu.be/bku9QdrqZwM",
//                        "https://neverfapakademi.com/ereksiyon-probleminin-bitisi-hayata-ve-gerceklige-yeniden-donusum/" },
//                { "https://youtu.be/wtEAog2DPZk", "https://youtu.be/hj8emvtMCf8", "https://youtu.be/tJaW9U0FOoI",
//                        "https://youtu.be/oN42rd7Mo4I",
//                        "https://neverfapakademi.com/hayatimizi-sekillendiren-gorunmez-el/" },
//                { "https://youtu.be/BowrWHznwBo", "https://youtu.be/o6rfXuudvFM", "https://youtu.be/OxT6feP6zyU",
//                        "https://youtu.be/SezpyAh5AzU",
//                        "https://neverfapakademi.com/pornografi-tuketicilerine-nasil-zarar-veriyor/" },
//                { "https://youtu.be/6Bl0a-UBxUk", "https://youtu.be/eQj3q0c74t8", "https://youtu.be/GEoIQbVLfpg",
//                        "https://neverfapakademi.com/eger-ciddiyseniz-bu-kagidi-delmek-kadar-kolay/" },
//                { "https://youtu.be/myvvXXbfEoY", "https://youtu.be/jBvpBv1oGVA", "https://youtu.be/UmWX8hIlfbE",
//                        "https://neverfapakademi.com/kendine-yalan-soylemeyi-nasil-birakirsin/" },
//                { "https://youtu.be/3l1I_Hwll_Y", "https://youtu.be/gEBzz2oJnMI", "https://youtu.be/8DjhU4By3fQ",
//                        "https://youtu.be/SQRxiQ66aNQ",
//                        "https://neverfapakademi.com/pornografi-neden-bu-kadar-bagimlilik-yapici/" },
//                { "https://youtu.be/abWCh5G6g3U", "https://youtu.be/5G-KXl7BnU4", "https://youtu.be/5J6jAC6XxAI",
//                        "https://youtu.be/vYCLZVV6w38" },
//                { "https://youtu.be/HAoBrngQzIw", "https://youtu.be/8VtQdIs1zYQ", "https://youtu.be/iEoXxnE_H04",
//                        "https://youtu.be/JmfNyJVdRxU", "https://neverfapakademi.com/kadinlara-bakis-acisi/" },
//                { "https://youtu.be/QIoZNwT00eE", "https://youtu.be/j6wfWdPN9uA",
//                        "https://neverfapakademi.com/sisifos-gunlukleri-01-neverfapin-2-asamasi/" },
//                { "https://youtu.be/mztUGJX1C8I", "https://youtu.be/8OpQkeZHXCQ", "https://youtu.be/6_dtp1eXh_A",
//                        "https://neverfapakademi.com/neverfap-ile-ilgili-5-yanlis-algi/" },
//                { "https://youtu.be/I30P-mFWdwg", "https://youtu.be/VDQqmrxcsFc", "https://youtu.be/1b9bXRslmKM",
//                        "https://neverfapakademi.com/neverfap-surecinizde-karsilasacaginiz-tuzaklar/" }
//        };
//
//        for (int i = 1; i <= 28; i++) {
//            List<TaskItemRequest> tasks = new ArrayList<>();
//            tasks.add(createTask(TaskIdentity.GOKYUZU_FOTO, "Gökyüzünün fotoğrafını çekerek takımla paylaş"));
//            tasks.add(createTask(TaskIdentity.DIS_FIRCALA_SABAH, "Dişini fırçala ve su iç"));
//            tasks.add(createTask(TaskIdentity.YATAK_TOPLA, "Yatağını topla"));
//            tasks.add(
//                    createTask(TaskIdentity.KITAP_OKU, String.valueOf(i <= 7 ? 5 : (i <= 16 ? 10 : 15)), "Kitap oku"));
//
//            int qIdx = Math.min(i - 1, questions.length - 1);
//            tasks.add(createTask(TaskIdentity.CEVAPLA, questions[qIdx]));
//
//            if (i >= 2)
//                tasks.add(createTask(TaskIdentity.TELEFON_SINIRI, "Telefonu 4'te 1 daha az kullan"));
//            if (i >= 3) {
//                tasks.add(createTask(TaskIdentity.MEDITASYON_SABAH, "Nefes Egzersizi Yap (8-4-4)"));
//                tasks.add(createTask(TaskIdentity.NOT_OKUMA, "Önceki günlerde aldığın notları oku"));
//            }
//            if (i >= 6)
//                tasks.add(createTask(TaskIdentity.GUNLUK_TUTMA, "1 cümle günlük tut"));
//            if (i >= 8) {
//                tasks.add(createTask(TaskIdentity.ERKEN_KALK, "Erken uyan"));
//                tasks.add(createTask(TaskIdentity.SEKER_DETOKSU, "Şeker/Asitli içecek detoksu"));
//            }
//            if (i >= 15)
//                tasks.add(createTask(TaskIdentity.DIS_FIRCALA_AKSAM, "Yatmadan önce dişini fırçala"));
//            if (i >= 20)
//                tasks.add(createTask(TaskIdentity.SPOR, "Sabah spor programı (5x5x5)"));
//
//            tasks.add(createTask(TaskIdentity.GUNU_ALEVLE, "Gününü alevle!"));
//            tasks.add(createTask(TaskIdentity.VERI_GIRISI, "Günün verilerini tut"));
//            tasks.add(createTask(TaskIdentity.PLANLAMA, "Ertesi günü planla"));
//
//            int themeIdx = Math.min(i - 1, achievements.length - 1);
//            camp.add(DailyPlanRequest.builder()
//                    .dayNumber(i)
//                    .campType(CampType.IRADE_KAMPI_V2)
//                    .dailyTheme("V2 İrade Kampı - Gün " + i)
//                    .achievements(achievements[themeIdx])
//                    .videoUrls(List.of(videoUrls[themeIdx]))
//                    .tasks(tasks)
//                    .build());
//        }
//        return camp;
//    }
//
//    private TaskItemRequest createTask(TaskIdentity identity, String description) {
//        return createTask(identity, null, description);
//    }
//
//    private TaskItemRequest createTask(TaskIdentity identity, String target, String description) {
//        return TaskItemRequest.builder()
//                .identity(identity)
//                .dynamicTarget(target)
//                .description(description)
//                .build();
//    }
//}
