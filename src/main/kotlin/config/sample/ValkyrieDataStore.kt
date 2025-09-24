package com.training.config.sample

import com.training.data.model.response.data.BattleSuit
import com.training.data.model.response.data.BattleSuitType
import com.training.data.model.response.data.Element
import com.training.data.model.response.data.Valkyrie

object ValkyrieDataStore {
    val valkyries = mutableListOf(
        Valkyrie(
            id = 1,
            name = "Kiana Kaslana",
            bio = "Valkyrie ceria dari keluarga Kaslana yang menjadi harapan terakhir umat manusia.",
            description = "Seorang gadis yang energik dan optimis, terlahir dengan resistensi alami terhadap Honkai. Perjalanannya membawanya untuk menjadi Herrscher of the Void, Herrscher of Flamescion, dan akhirnya Herrscher of Finality, di mana ia berjuang mati-matian untuk melindungi semua orang yang dicintainya.",
            image = "https://example.com/images/kiana_kaslana.png",
            region = "Siberia / Far East",
            battlesuit = listOf(
                BattleSuit("White Comet", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Valkyrie Ranger", BattleSuitType.MECH, Element.PHYSICAL),
                BattleSuit("Divine Prayer", BattleSuitType.PSY, Element.PHYSICAL),
                BattleSuit("Knight Moonbeam", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Herrscher of the Void", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Herrscher of Flamescion", BattleSuitType.PSY, Element.FIRE),
                BattleSuit("Herrscher of Finality", BattleSuitType.IMG, Element.FIRE)
            )
        ),
        Valkyrie(
            id = 2,
            name = "Raiden Mei",
            bio = "Pewaris ME Corp yang anggun dan menjadi Herrscher of Thunder.",
            description = "Sahabat terdekat Kiana dan putri dari CEO ME Corp. Dia menjadi Herrscher of Thunder untuk melindungi Kiana. Sifatnya yang tenang dan dewasa sering menjadi penyeimbang bagi kepribadian Kiana yang impulsif. Perjalanannya membawanya bergabung dengan World Serpent untuk memahami kekuatan Herrscher sepenuhnya.",
            image = "https://example.com/images/raiden_mei.png",
            region = "Nagazora, Far East",
            battlesuit = listOf(
                BattleSuit("Crimson Impulse", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Valkyrie Bladestrike", BattleSuitType.MECH, Element.PHYSICAL),
                BattleSuit("Shadow Dash", BattleSuitType.MECH, Element.PHYSICAL),
                BattleSuit("Lightning Empress", BattleSuitType.PSY, Element.LIGHTNING),
                BattleSuit("Herrscher of Thunder", BattleSuitType.PSY, Element.LIGHTNING),
                BattleSuit("Herrscher of Origin", BattleSuitType.IMG, Element.LIGHTNING)
            )
        ),
        Valkyrie(
            id = 3,
            name = "Bronya Zaychik",
            bio = "Prajurit dari Siberia yang menjadi Herrscher of Reason dan Truth.",
            description = "Dibesarkan sebagai seorang prajurit di panti asuhan militer Siberia, Bronya awalnya adalah seorang gadis tanpa emosi. Setelah bertemu dengan Seele, Kiana, dan Mei, ia mulai membuka hatinya. Dia menjadi penerus Herrscher of Reason dan kemudian berevolusi menjadi Herrscher of Truth, menggunakan kekuatannya untuk melindungi teman-temannya.",
            image = "https://example.com/images/bronya_zaychik.png",
            region = "Siberia",
            battlesuit = listOf(
                BattleSuit("Valkyrie Chariot", BattleSuitType.PSY, Element.PHYSICAL),
                BattleSuit("Yamabuki Armor", BattleSuitType.PSY, Element.PHYSICAL),
                BattleSuit("Snowy Sniper", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Black Nucleus", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Haxxor Bunny", BattleSuitType.PSY, Element.ICE),
                BattleSuit("Herrscher of Reason", BattleSuitType.MECH, Element.ICE),
                BattleSuit("Silverwing: N-EX", BattleSuitType.BIO, Element.ICE),
                BattleSuit("Herrscher of Truth", BattleSuitType.IMG, Element.ICE)
            )
        ),
        Valkyrie(
            id = 4,
            name = "Murata Himeko",
            bio = "Guru dan mentor para Valkyrie di St. Freya, seorang pejuang yang berani.",
            description = "Seorang guru di St. Freya High dan Kapten dari skuad V. Himeko adalah sosok mentor yang kuat dan inspiratif bagi Kiana dan kawan-kawan. Dia rela mengorbankan segalanya demi masa depan murid-muridnya, puncaknya dalam pertarungan terakhirnya yang heroik.",
            image = "https://example.com/images/murata_himeko.png",
            region = "Far East",
            battlesuit = listOf(
                BattleSuit("Valkyrie Triumph", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Battle Storm", BattleSuitType.MECH, Element.PHYSICAL),
                BattleSuit("Scarlet Fusion", BattleSuitType.MECH, Element.FIRE),
                BattleSuit("Blood Rose", BattleSuitType.PSY, Element.FIRE),
                BattleSuit("Vermilion Knight: Eclipse", BattleSuitType.MECH, Element.FIRE)
            )
        ),
        Valkyrie(
            id = 5,
            name = "Theresa Apocalypse",
            bio = "Kepala sekolah St. Freya yang imut namun merupakan Valkyrie peringkat-S.",
            description = "Klon dari Kallen Kaslana yang dibuat oleh Otto Apocalypse. Meskipun penampilannya seperti anak kecil, usianya sudah lebih dari 40 tahun. Dia mendirikan St. Freya untuk melatih Valkyrie dengan caranya sendiri dan sangat peduli pada Kiana dan murid-muridnya.",
            image = "https://example.com/images/theresa_apocalypse.png",
            region = "Eropa",
            battlesuit = listOf(
                BattleSuit("Valkyrie Pledge", BattleSuitType.PSY, Element.LIGHTNING),
                BattleSuit("Sakuno Rondo", BattleSuitType.PSY, Element.FIRE),
                BattleSuit("Luna Kindred", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Celestial Hymn", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Twilight Paladin", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Starlit Astrologos", BattleSuitType.PSY, Element.PHYSICAL)
            )
        ),
        Valkyrie(
            id = 6,
            name = "Fu Hua",
            bio = "Penjaga peradaban manusia selama 50.000 tahun dengan kekuatan tak terhingga.",
            description = "Seorang MANTIS dari Era Sebelumnya yang hidup abadi. Dia dikenal sebagai 'The Sage' dan memiliki berbagai persona. Fu Hua telah mendedikasikan hidupnya yang panjang untuk membimbing umat manusia melawan Honkai, seringkali dari balik bayang-bayang.",
            image = "https://example.com/images/fu_hua.png",
            region = "Shenzhou",
            battlesuit = listOf(
                BattleSuit("Valkyrie Accipiter", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Night Squire", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Phoenix", BattleSuitType.PSY, Element.FIRE),
                BattleSuit("Shadow Knight", BattleSuitType.MECH, Element.LIGHTNING),
                BattleSuit("Azure Empyrea", BattleSuitType.PSY, Element.FIRE),
                BattleSuit("Herrscher of Sentience", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Fenghuang of Vicissitude", BattleSuitType.BIO, Element.FIRE)
            )
        ),
        Valkyrie(
            id = 7,
            name = "Seele Vollerei",
            bio = "Gadis pemalu dari panti asuhan Cocolia dengan kepribadian ganda.",
            description = "Seorang gadis baik hati yang tumbuh bersama Bronya. Di dalam tubuhnya bersemayam entitas lain, 'Veliona' atau 'Seele' Merah, yang lebih protektif dan agresif. Perjalanannya melibatkan pencarian jati diri dan menerima kedua sisinya, yang akhirnya membangkitkan kekuatan Herrscher of Rebirth.",
            image = "https://example.com/images/seele_vollerei.png",
            region = "Estonia",
            battlesuit = listOf(
                BattleSuit("Swallowtail Phantasm", BattleSuitType.QUA, Element.PHYSICAL),
                BattleSuit("Stygian Nymph", BattleSuitType.QUA, Element.PHYSICAL),
                BattleSuit("Starchasm Nyx", BattleSuitType.QUA, Element.ICE),
                BattleSuit("Herrscher of Rebirth", BattleSuitType.PSY, Element.PHYSICAL)
            )
        ),
        Valkyrie(
            id = 8,
            name = "Bianka Ataegina (Durandal)",
            bio = "Valkyrie terkuat Schicksal dengan rasa keadilan yang tak tergoyahkan.",
            description = "Dikenal dengan julukan Durandal, Bianka adalah Valkyrie peringkat-S terkuat di Schicksal. Dia memiliki dedikasi yang luar biasa pada tugasnya. Seiring berjalannya cerita, dia menemukan kebenaran tentang masa lalunya yang terhubung langsung dengan Kiana.",
            image = "https://example.com/images/durandal.png",
            region = "Eropa",
            battlesuit = listOf(
                BattleSuit("Valkyrie Gloria", BattleSuitType.QUA, Element.FIRE),
                BattleSuit("Bright Knight: Excelsis", BattleSuitType.MECH, Element.PHYSICAL),
                BattleSuit("Dea Anchora", BattleSuitType.BIO, Element.FIRE),
                BattleSuit("Palatinus Equinox", BattleSuitType.IMG, Element.PHYSICAL)
            )
        ),
        Valkyrie(
            id = 9,
            name = "Rita Rossweisse",
            bio = "Ajudan Otto Apocalypse yang anggun dan mematikan, wakil kapten Immortal Blades.",
            description = "Seorang pelayan yang sopan dan efisien, namun sangat mematikan di medan perang. Rita sangat setia kepada Durandal dan Otto Apocalypse. Dia sering menyembunyikan niat sebenarnya di balik senyum manisnya.",
            image = "https://example.com/images/rita_rossweisse.png",
            region = "Eropa",
            battlesuit = listOf(
                BattleSuit("Umbral Rose", BattleSuitType.PSY, Element.PHYSICAL),
                BattleSuit("Phantom Iron", BattleSuitType.MECH, Element.PHYSICAL),
                BattleSuit("Argent Knight: Artemis", BattleSuitType.BIO, Element.ICE),
                BattleSuit("Fallen Rosemary", BattleSuitType.QUA, Element.LIGHTNING),
                BattleSuit("Spina Astera", BattleSuitType.MECH, Element.FIRE)
            )
        ),
        Valkyrie(
            id = 10,
            name = "Elysia",
            bio = "Flame-Chaser ke-2, Herrscher of Human: Ego, yang mencintai semua keindahan.",
            description = "Salah satu pendiri Flame-Chasers dari Era Sebelumnya. Elysia adalah sosok yang penuh cinta dan keindahan. Dia adalah Herrscher yang memilih untuk berpihak pada umat manusia. Keberadaannya menjadi kunci utama dalam cerita Elysian Realm.",
            image = "https://example.com/images/elysia.png",
            region = "Era Sebelumnya",
            battlesuit = listOf(
                BattleSuit("Miss Pink Elf♪", BattleSuitType.PSY, Element.PHYSICAL),
                BattleSuit("Herrscher of Human: Ego", BattleSuitType.PSY, Element.ICE)
            )
        ),
        Valkyrie(
            id = 11,
            name = "Senadina",
            bio = "Gadis misterius dari Mars dengan ingatan yang hilang dan semangat yang tinggi.",
            description = "Protagonis utama dari Part 2 Honkai Impact 3rd. Senadina, yang dikenal dengan nama kode 'Deepspace Anchor', adalah seorang gadis ceria yang kehilangan ingatannya. Dia bergabung dengan tim untuk mencari mimpinya di Mars dan mengungkap misteri di sekitarnya.",
            image = "https://example.com/images/senadina.png",
            region = "Mars",
            battlesuit = listOf(
                BattleSuit("Deepspace Anchor: First Light", BattleSuitType.SD, Element.LIGHTNING)
            )
        ),
        Valkyrie(
            id = 12,
            name = "Helia",
            bio = "Pemimpin skuad yang andal dan kolektor barang antik dari Erdos.",
            description = "Helia adalah seorang pejuang berpengalaman dan pemimpin skuad yang sangat dihormati. Dia tenang, cerdas, dan memiliki hasrat untuk mengoleksi barang antik. Dia berperan sebagai mentor bagi anggota tim yang lebih muda di Mars.",
            image = "https://example.com/images/helia.png",
            region = "Erdos",
            battlesuit = listOf(
                BattleSuit("Valkyrie Boltstorm", BattleSuitType.MECH, Element.LIGHTNING)
            )
        ),
        Valkyrie(
            id = 13,
            name = "Coralie",
            bio = "Gadis jenius yang canggung namun memiliki keahlian mekanik luar biasa.",
            description = "Meskipun seringkali pesimis dan canggung secara sosial, Coralie adalah seorang mekanik jenius. Dia dapat memperbaiki dan memahami teknologi apapun. Dia menggunakan palu roket raksasa buatannya sendiri dalam pertarungan.",
            image = "https://example.com/images/coralie.png",
            region = "Ravenstupol",
            battlesuit = listOf(
                BattleSuit("Valkyrie Blastmetal", BattleSuitType.PSY, Element.FIRE)
            )
        ),
        Valkyrie(
            id = 14,
            name = "Yae Sakura",
            bio = "Miko dari Desa Yae yang tragis, terikat takdir dengan Kallen Kaslana.",
            description = "Seorang miko dari masa feodal Jepang yang desanya dilanda wabah Honkai. Tragedi pribadi membuatnya menyatu dengan Herrscher of Corruption. Kisahnya yang penuh penderitaan dan cintanya pada Kallen Kaslana menjadi salah satu cerita paling ikonik di dalam game, seringkali dieksplorasi melalui simulasi dan dunia ingatan.",
            image = "https://example.com/images/yae_sakura.png",
            region = "Yae Village, Far East",
            battlesuit = listOf(
                BattleSuit("Gyakushinn Miko", BattleSuitType.BIO, Element.PHYSICAL),
                BattleSuit("Flame Sakitama", BattleSuitType.BIO, Element.FIRE),
                BattleSuit("Goushinnso Memento", BattleSuitType.MECH, Element.ICE),
                BattleSuit("Darkbolt Jonin", BattleSuitType.BIO, Element.LIGHTNING)
            )
        ),
        Valkyrie(
            id = 15,
            name = "Kallen Kaslana",
            bio = "Valkyrie legendaris dari keluarga Kaslana 500 tahun yang lalu.",
            description = "Nenek moyang Kiana dan Valkyrie terhebat pada masanya. Kallen memiliki rasa keadilan yang kuat dan berjuang melawan Schicksal yang korup. Kisah cintanya dengan Yae Sakura dan takdir tragisnya menjadi fondasi penting dalam narasi Honkai Impact 3rd.",
            image = "https://example.com/images/kallen_kaslana.png",
            region = "Eropa",
            battlesuit = listOf(
                BattleSuit("Imayoh Ritual", BattleSuitType.MECH, Element.PHYSICAL),
                BattleSuit("Sündenjäger", BattleSuitType.PSY, Element.PHYSICAL),
                BattleSuit("Sixth Serenade", BattleSuitType.PSY, Element.ICE)
            )
        ),
        Valkyrie(
            id = 16,
            name = "Rozaliya Olenyeva",
            bio = "Saudari kembar Olenyeva yang ceria dan selalu bersemangat.",
            description = "Bersama saudari kembarnya Liliya, Rozaliya adalah subjek eksperimen di panti asuhan Cocolia. Dia sangat ceria, blak-blakan, dan menyayangi Liliya lebih dari apapun. Dia bertarung menggunakan greatsword yang dapat terbelah dua.",
            image = "https://example.com/images/rozaliya_olenyeva.png",
            region = "Siberia",
            battlesuit = listOf(
                BattleSuit("Molotov Cherry", BattleSuitType.PSY, Element.PHYSICAL),
                BattleSuit("Fervent Tempo Δ", BattleSuitType.PSY, Element.PHYSICAL)
            )
        ),
        Valkyrie(
            id = 17,
            name = "Liliya Olenyeva",
            bio = "Saudari kembar Olenyeva yang tenang dan lebih dewasa.",
            description = "Liliya adalah kembaran Rozaliya yang lebih tenang dan protektif. Meskipun terlihat mengantuk, dia sangat peduli dan akan melakukan apa saja untuk melindungi Rozaliya. Dia bertarung dengan greatsword raksasa yang juga berfungsi sebagai perisai.",
            image = "https://example.com/images/liliya_olenyeva.png",
            region = "Siberia",
            battlesuit = listOf(
                BattleSuit("Blueberry Blitz", BattleSuitType.MECH, Element.PHYSICAL)
            )
        ),
        Valkyrie(
            id = 18,
            name = "Natasha Cioara (Raven)",
            bio = "Anggota World Serpent yang efisien dan seorang tentara bayaran.",
            description = "Seorang tentara bayaran yang dibesarkan oleh Gray Serpent. Raven adalah sosok yang pragmatis dan awalnya sering berkonflik dengan para Valkyrie, namun dia memiliki sisi peduli, terutama kepada anak-anak yang ia selamatkan. Dia akhirnya menjadi sekutu yang dapat diandalkan.",
            image = "https://example.com/images/raven.png",
            region = "Siberia",
            battlesuit = listOf(
                BattleSuit("Midnight Absinthe", BattleSuitType.IMG, Element.FIRE)
            )
        ),
        Valkyrie(
            id = 19,
            name = "Carole Peppers",
            bio = "Valkyrie muda yang bersemangat dari Skuad 3 Schicksal.",
            description = "Seorang gadis yang sangat optimis dan kuat, Carole adalah bagian dari tim A Post-Honkai Odyssey. Dia mengagumi Raiden Mei dan bercita-cita menjadi Valkyrie yang hebat. Gaya bertarungnya sangat 'blak-blakan', menggunakan sarung tangan mekanik untuk melancarkan pukulan dahsyat.",
            image = "https://example.com/images/carole_peppers.png",
            region = "Eropa",
            battlesuit = listOf(
                BattleSuit("Sweet 'n' Spicy", BattleSuitType.MECH, Element.PHYSICAL)
            )
        ),
        Valkyrie(
            id = 20,
            name = "Mobius",
            bio = "Flame-Chaser ke-10, ilmuwan jenius yang terobsesi dengan evolusi.",
            description = "Seorang ilmuwan brilian dari Era Sebelumnya yang menciptakan MANTIS. Mobius melihat Honkai bukan sebagai musuh, melainkan sebagai pendorong evolusi. Sifatnya licik, manipulatif, dan tidak dapat diprediksi, seringkali memperlakukan orang lain sebagai subjek eksperimen dalam upayanya untuk mencapai keabadian.",
            image = "https://example.com/images/mobius.png",
            region = "Era Sebelumnya",
            battlesuit = listOf(
                BattleSuit("Infinite Ouroboros", BattleSuitType.MECH, Element.LIGHTNING)
            )
        ),
        Valkyrie(
            id = 21,
            name = "Aponia",
            bio = "Flame-Chaser ke-3, sosok religius yang dapat melihat 'takdir'.",
            description = "Aponia adalah seorang MANTIS dengan kemampuan prekognisi. Karena kekuatannya, dia memberlakukan 'Disiplin' pada dirinya dan orang lain untuk mencegah masa depan yang buruk. Dia berbicara dengan lembut dan tenang, namun auranya memancarkan kekuatan dan otoritas yang luar biasa.",
            image = "https://example.com/images/aponia.png",
            region = "Era Sebelumnya",
            battlesuit = listOf(
                BattleSuit("Disciplinary Perdition", BattleSuitType.BIO, Element.LIGHTNING)
            )
        ),
        Valkyrie(
            id = 22,
            name = "Eden",
            bio = "Flame-Chaser ke-4, seorang bintang besar dari Era Sebelumnya.",
            description = "Dikenal sebagai 'Gold', Eden adalah selebriti paling terkenal di Era Sebelumnya yang menggunakan kekayaannya untuk mendukung Fire Moth. Dia adalah sosok yang elegan, murah hati, dan menjadi teman dekat Elysia. Musik dan seninya memberikan harapan di tengah keputusasaan.",
            image = "https://example.com/images/eden.png",
            region = "Era Sebelumnya",
            battlesuit = listOf(
                BattleSuit("Golden Diva", BattleSuitType.IMG, Element.LIGHTNING)
            )
        ),
        Valkyrie(
            id = 23,
            name = "Griseo",
            bio = "Flame-Chaser ke-11, seorang gadis pelukis yang melihat dunia melalui warna.",
            description = "Anggota termuda dari Flame-Chasers, Griseo adalah seorang gadis pendiam yang berkomunikasi melalui lukisannya. Dia tidak bertarung secara langsung, melainkan menggunakan kuasnya untuk 'melukis' realitas dan mendukung rekan-rekannya. Dia dilindungi oleh Kosma.",
            image = "https://example.com/images/griseo.png",
            region = "Era Sebelumnya",
            battlesuit = listOf(
                BattleSuit("Starry Impression", BattleSuitType.PSY, Element.PHYSICAL),
                BattleSuit("Cosmic Expression", BattleSuitType.SD, Element.PHYSICAL)
            )
        ),
        Valkyrie(
            id = 24,
            name = "Pardofelis",
            bio = "Flame-Chaser ke-13, pencuri ulung dan pemilik toko 'Phyllis's Shop'.",
            description = "Pardofelis, atau 'Reverist Calico', adalah Flame-Chaser terakhir. Dia adalah gadis yang cerdik, oportunistik, namun pada dasarnya baik hati. Dia mengandalkan keberuntungan dan kelincahannya dalam bertarung, dibantu oleh rekan kucingnya, Can.",
            image = "https://example.com/images/pardofelis.png",
            region = "Era Sebelumnya",
            battlesuit = listOf(
                BattleSuit("Reverist Calico", BattleSuitType.IMG, Element.ICE)
            )
        ),
        Valkyrie(
            id = 25,
            name = "Vill-V",
            bio = "Flame-Chaser ke-5, seorang ahli teknik sihir dengan banyak kepribadian.",
            description = "Seorang insinyur jenius yang bertanggung jawab atas penciptaan Divine Keys. Vill-V memiliki delapan kepribadian yang berbeda, mulai dari 'The Expert' hingga 'The Conductor', yang semuanya berkontribusi pada kejeniusannya. Dia adalah sosok yang eksentrik dan dramatis.",
            image = "https://example.com/images/vill_v.png",
            region = "Era Sebelumnya",
            battlesuit = listOf(
                BattleSuit("Helical Contraption", BattleSuitType.QUA, Element.FIRE)
            )
        ),
        Valkyrie(
            id = 26,
            name = "Li Sushang",
            bio = "Murid Fu Hua dari 500 tahun lalu yang kini terbangun di era modern.",
            description = "Seorang pendekar pedang dari Shenzhou yang terjebak dalam es selama 500 tahun. Sushang sangat mengagumi tuannya, Fu Hua, dan memiliki kepribadian yang lugu dan antusias. Dia mencoba beradaptasi dengan dunia modern sambil tetap mempertahankan tradisi pendekarnya.",
            image = "https://example.com/images/li_sushang.png",
            region = "Shenzhou",
            battlesuit = listOf(
                BattleSuit("Jade Knight", BattleSuitType.PSY, Element.ICE)
            )
        ),
        Valkyrie(
            id = 27,
            name = "Misteln Schariac (Hare)",
            bio = "Entitas dari Stigma Kematian Seele yang menjadi 'Floor Host' di St. Fountain.",
            description = "Dikenal sebagai 'Hare', Misteln adalah eksistensi unik yang lahir dari Stigma. Dia memiliki pemahaman yang berbeda tentang kehidupan dan kematian. Sebagai salah satu antagonis utama dalam arc Part 1.5, dia adalah karakter yang kuat dan misterius dengan tujuannya sendiri.",
            image = "https://example.com/images/misteln_schariac.png",
            region = "Sea of Quanta",
            battlesuit = listOf(
                BattleSuit("Dreamweaver", BattleSuitType.MECH, Element.PHYSICAL)
            )
        ),
        Valkyrie(
            id = 28,
            name = "PROMETHEUS",
            bio = "AI dari Era Sebelumnya yang diciptakan oleh Dr. MEI.",
            description = "Salah satu AI yang paling kuat dari Era Sebelumnya, PROMETHEUS (Terminal ke-17) memiliki tugas untuk memastikan kelangsungan umat manusia, meskipun dengan cara yang dingin dan logis. Dia sering berinteraksi dengan Misteln dan memiliki tubuh fisik untuk bertarung.",
            image = "https://example.com/images/prometheus.png",
            region = "Era Sebelumnya",
            battlesuit = listOf(
                BattleSuit("Terminal Aide 0017", BattleSuitType.IMG, Element.PHYSICAL)
            )
        ),
        Valkyrie(
            id = 29,
            name = "Kira Shigure",
            bio = "Idol Schicksal yang juga seorang Valkyrie pendukung yang andal.",
            description = "Kira adalah seorang idol populer yang menggunakan ketenarannya untuk memberikan harapan, sambil diam-diam bekerja sebagai Valkyrie. Dia adalah anggota Skuad Snowwolf dan ahli dalam memberikan dukungan dari jarak jauh di medan perang.",
            image = "https://example.com/images/kira_shigure.png",
            region = "Eropa",
            battlesuit = listOf(
                BattleSuit("Sugary Starburst", BattleSuitType.MECH, Element.ICE)
            )
        ),
        Valkyrie(
            id = 30,
            name = "Thelema",
            bio = "Pemimpin 'Mad Pleasure' di Oksana, yang mencari kesenangan dalam segala hal.",
            description = "Seorang antagonis karismatik dari Part 2. Thelema adalah pemimpin dari faksi 'Mad Pleasure' di Mars. Dia memiliki kepribadian yang dominan dan anggun, selalu mencari 'kesenangan' dalam pertempuran dan kehidupan, membuatnya menjadi lawan yang berbahaya.",
            image = "https://example.com/images/thelema.png",
            region = "Mars",
            battlesuit = listOf(
                BattleSuit("Mad Pleasure: Shadowbringer", BattleSuitType.MECH, Element.ICE)
            )
        ),
        Valkyrie(
            id = 31,
            name = "Songque",
            bio = "Gadis pelupa yang bekerja di toko teh dan memiliki rahasia tersembunyi.",
            description = "Seorang gadis yang tampak biasa dan sedikit pelupa, Songque bekerja di sebuah toko teh di Oxia, Mars. Namun, dia memiliki hubungan misterius dengan 'Lantern', sebuah entitas atau kekuatan tersembunyi yang memberinya kemampuan bertarung yang luar biasa.",
            image = "https://example.com/images/songque.png",
            region = "Mars",
            battlesuit = listOf(
                BattleSuit("Lantern", BattleSuitType.SD, Element.FIRE)
            )
        )
    )

    private var nextId = 32

    fun getValkyrieById(id: Int): Valkyrie? = valkyries.find { it.id == id }

    fun createValkyrie(
        name: String,
        bio: String,
        description: String,
        image: String,
        region: String,
        battlesuit: List<BattleSuit>
    ): Valkyrie {
        val newValkyrie = Valkyrie(
            id = nextId++,
            name = name,
            bio = bio,
            description = description,
            image = image,
            region = region,
            battlesuit = battlesuit
        )
        valkyries.add(newValkyrie)
        return newValkyrie
    }

    fun updateValkyrie(id: Int, updatedValkyrie: Valkyrie): Valkyrie? {
        val index = valkyries.indexOfFirst { it.id == id }
        if (index == -1) return null

        val valkyrie = updatedValkyrie.copy(id = id)
        valkyries[index] = valkyrie
        return valkyrie
    }

    fun deleteValkyrie(id: Int): Boolean {
        return valkyries.removeIf { it.id == id }
    }
}