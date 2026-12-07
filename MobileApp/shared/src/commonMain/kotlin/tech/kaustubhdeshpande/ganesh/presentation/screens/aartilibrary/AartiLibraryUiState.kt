package tech.kaustubhdeshpande.ganesh.presentation.screens.aartilibrary

data class AartiItemUiState(
    val id: String,
    val title: String,
    val category: String,
    val text: String,
    val isFavorite: Boolean = false,
)

data class AartiLibraryUiState(
    val query: String = "",
    val items: List<AartiItemUiState> = listOf(
        AartiItemUiState(
            id = "ganpati-aarti",
            title = "Sukhkarta Dukhharta",
            category = "Aarti",
            text = "Sukhkarta Dukhharta Varta Vighnachi\n" +
                "Nuravi Puravi Prem Krupa Jayachi\n" +
                "Sarvangi Sundar Uti Shendurachi\n" +
                "Kanthi Jhalke Mal Mukataphalanchi\n\n" +
                "Jaidev Jaidev Jai Mangal Murti\n" +
                "Darshan Matre Man Kamana Purti\n\n" +
                "Ratnakhachit Phara Tujh Gaurikumra\n" +
                "Chandana Chi Uti Kumkum Keshara\n" +
                "Hire Jadit Mukut Shobhato Bara\n" +
                "Runjhunati Nupure Charani Ghagriya\n\n" +
                "Lambodar Pitambar Phanivar Bandhana\n" +
                "Saral Sond Vakratunda Trinayana\n" +
                "Das Ramacha Vat Pahe Sadana\n" +
                "Sankati Pavave Nirvani Rakshave Survar Vandana",
        ),
        AartiItemUiState(
            id = "shendur-lal-chadhayo",
            title = "Shendur Lal Chadhayo",
            category = "Aarti",
            text = "Shendur Lal Chadhayo Achha Gajmukh Ko\n" +
                "Dondil Lal Biraje Sut Gaurihar Ko\n" +
                "Hath Liye Gudladdu Sai Survarko\n" +
                "Mahima Kahe Na Jay Lagat Hu Pad Ko\n\n" +
                "Jai Jai Ji Ganraj Vidhyasukhdata\n" +
                "Dhanya Tumharo Darshan Mera Man Ramata\n\n" +
                "Ashto Siddhi Dasi Sankat Ko Bairi\n" +
                "Vighnaharan Mangal Moorat Adhikari\n" +
                "Koti Suraj Prakash Aisi Chhabi Teri\n" +
                "Gandasthal Madmastak Jhule Shashibihari\n\n" +
                "Bhavbhagat Se Koi Sharanagat Aave\n" +
                "Santat Sampat Sabhi Bharpoor Pave\n" +
                "Aise Tum Maharaj Moko Ati Bhave\n" +
                "Gosavinandan Nishidin Gun Gave",
        ),
        AartiItemUiState(
            id = "jai-ganesh-deva",
            title = "Jai Ganesh Deva",
            category = "Aarti",
            text = "Jai Ganesh Jai Ganesh Jai Ganesh Deva\n" +
                "Mata Jaki Parvati Pita Mahadeva\n\n" +
                "Ek Dant Dayavant Char Bhuja Dhari\n" +
                "Mathe Sindoor Sohe Muse Ki Savari\n" +
                "Andhan Ko Aankh Det Kodhin Ko Kaya\n" +
                "Banjhan Ko Putra Det Nirdhan Ko Maya\n\n" +
                "Pan Chadhe Phool Chadhe Aur Chadhe Meva\n" +
                "Ladduan Ka Bhog Lage Sant Kare Seva\n" +
                "Deenan Ki Laaj Rakho Shambhu Sutvari\n" +
                "Kamana Ko Poorna Karo Jag Balihari",
        ),
        AartiItemUiState(
            id = "ghalin-lotangan",
            title = "Ghalin Lotangan",
            category = "Prarthana",
            text = "Ghalin Lotangan Vandin Charan\n" +
                "Dolyani Pahin Roop Tujhe\n" +
                "Preme Alingin Anande Pujin\n" +
                "Bhave Ovalin Mhane Nama\n\n" +
                "Twameva Mata Cha Pita Twameva\n" +
                "Twameva Bandhushcha Sakha Twameva\n" +
                "Twameva Vidya Dravinam Twameva\n" +
                "Twameva Sarvam Mama Deva Deva\n\n" +
                "Kayena Vacha Manasendriyairva\n" +
                "Buddhyatmanava Prakriti Swabhavat\n" +
                "Karomi Yadyat Sakalam Parasmai\n" +
                "Narayanayeti Samarpayami\n\n" +
                "Achyutam Keshavam Ramanarayanam\n" +
                "Krishnadamodaram Vasudevam Harim\n" +
                "Shridharam Madhavam Gopikavallabham\n" +
                "Janakinayakam Ramachandram Bhaje\n\n" +
                "Hare Ram Hare Ram Ram Ram Hare Hare\n" +
                "Hare Krishna Hare Krishna Krishna Krishna Hare Hare",
        ),
        AartiItemUiState(
            id = "ganesh-mantra",
            title = "Ganesh Mool Mantra",
            category = "Mantra",
            text = "Om Gan Ganapataye Namah",
        ),
        AartiItemUiState(
            id = "vakratunda-mahakaya",
            title = "Vakratunda Mahakaya Shloka",
            category = "Mantra",
            text = "Vakratunda Mahakaya Suryakoti Samaprabha\n" +
                "Nirvighnam Kuru Me Deva Sarva-Karyeshu Sarvada",
        ),
        AartiItemUiState(
            id = "ganesh-gayatri-mantra",
            title = "Ganesh Gayatri Mantra",
            category = "Mantra",
            text = "Om Ekadantaya Vidmahe\n" +
                "Vakratundaya Dhimahi\n" +
                "Tanno Danti Prachodayat",
        ),
        AartiItemUiState(
            id = "sankatanashana-stotram",
            title = "Sankatanashana Ganesh Stotram",
            category = "Stotra",
            text = "Pranamya Shirasa Devam Gauriputram Vinayakam\n" +
                "Bhaktavasam Smarennityam Ayuh Kamartha Siddhaye\n\n" +
                "Prathamam Vakratundam Cha Ekadantam Dwitiyakam\n" +
                "Tritiyam Krishnapingaksham Gajavaktram Chaturthakam\n\n" +
                "Lambodaram Panchamam Cha Shashtham Vikatameva Cha\n" +
                "Saptamam Vighnarajendram Dhumravarnam Tathashtamam\n\n" +
                "Navamam Bhalachandram Cha Dashamam Tu Vinayakam\n" +
                "Ekadasham Ganapatim Dwadasham Tu Gajananam\n\n" +
                "Dwadashaitani Namani Trisandhyam Yah Pathennarah\n" +
                "Na Cha Vighnabhayam Tasya Sarvasiddhikaram Prabho",
        ),
        AartiItemUiState(
            id = "ganapati-atharvashirsha",
            title = "Shri Ganapati Atharvashirsha",
            category = "Stotra",
            text = "Om Bhadram Karnebhih Shrunuyama Devah\n" +
                "Bhadram Pashyemakshabhiryajatrah\n" +
                "Sthirairangaistushtuvamsastanubhih\n" +
                "Vyashema Devahitam Yadayuh\n" +
                "Swasti Na Indro Vriddhashravah\n" +
                "Swasti Nah Pusha Vishwavedah\n" +
                "Swasti Nastarkshyo Arishtanemih\n" +
                "Swasti No Brihaspatirdadhatu\n" +
                "Om Shantih Shantih Shantih\n\n" +
                "Om Namaste Ganapataye\n" +
                "Twameva Pratyaksham Tattvamasi\n" +
                "Twameva Kevalam Kartasi\n" +
                "Twameva Kevalam Dhartasi\n" +
                "Twameva Kevalam Hartasi\n" +
                "Twameva Sarvam Khalvidam Brahmasi\n" +
                "Twam Sakshadatmasi Nityam\n\n" +
                "Ritam Vachmi Satyam Vachmi\n\n" +
                "Ava Twam Mam\n" +
                "Ava Vaktaram\n" +
                "Ava Shrotaram\n" +
                "Ava Dataram\n" +
                "Ava Dhataram\n" +
                "Avanuchanamava Shishyam\n" +
                "Ava Purastat\n" +
                "Ava Dakshinatattat\n" +
                "Ava Pashchattat\n" +
                "Avottarattat\n" +
                "Ava Chordhwattat\n" +
                "Avadharattat\n" +
                "Sarvato Mam Pahi Pahi Samantat\n\n" +
                "Twam Vangmayastwam Chinmayah\n" +
                "Twam Anandmayastwam Brahmamayah\n" +
                "Twam Sachchidanandadvitiyosi\n" +
                "Twam Pratyaksham Brahmasi\n" +
                "Twam Jnanamayo Vijnanamayosi\n\n" +
                "Sarvam Jagadidam Twatto Jayate\n" +
                "Sarvam Jagadidam Twattastishthati\n" +
                "Sarvam Jagadidam Twayi Layameshyati\n" +
                "Sarvam Jagadidam Twayi Pratyeti\n" +
                "Twam Bhumirapo Analo Anilo Nabhah\n" +
                "Twam Chatvari Vakpadani\n\n" +
                "Twam Gunatrayatitah\n" +
                "Twam Avasthatrayatitah\n" +
                "Twam Dehatrayatitah\n" +
                "Twam Kalatrayatitah\n" +
                "Twam Muladharasthitosi Nityam\n" +
                "Twam Shaktitrayatmakah\n" +
                "Twam Yogino Dhyayanti Nityam\n" +
                "Twam Brahma Twam Vishnustwam Rudrastwam Indrastwam Agnistwam Vayustwam Suryastwam Chandramastwam Brahmabhurbhuvah Swar Om\n\n" +
                "Ganadim Purvamuchcharya Varnadimstadanantaram\n" +
                "Anuswarah Paratarah\n" +
                "Ardhendulasitam\n" +
                "Tarena Ruddham\n" +
                "Etattava Manuswarupam\n" +
                "Gakarah Purvarupam\n" +
                "Akaro Madhyamarupam\n" +
                "Anuswarashchantyarupam\n" +
                "Binduruttararupam\n" +
                "Nadah Sandhanam\n" +
                "Samhita Sandhih\n" +
                "Saisha Ganeshavidya\n" +
                "Ganakarishih\n" +
                "Nichridgayatri Chhandah\n" +
                "Ganapatirdevata\n" +
                "Om Gam Ganapataye Namah\n\n" +
                "Ekadantaya Vidmahe\n" +
                "Vakratundaya Dhimahi\n" +
                "Tanno Danti Prachodayat\n\n" +
                "Ekadantam Chaturhastam Pashamankushadharinam\n" +
                "Radam Cha Varadam Hastairbibhranam Mushakadhvajam\n" +
                "Raktam Lambodaram Shurpakarnakam Raktavasasam\n" +
                "Raktagandhanuliptangam Raktapushpaih Supujitam\n" +
                "Bhaktanukampinam Devam Jagatkaranamachyutam\n" +
                "Avirbhutam Cha Srishtyadao Prakriteh Purushatparam\n" +
                "Evam Dhyayati Yo Nityam Sa Yogi Yoginam Varah\n\n" +
                "Namo Vratapataye Namo Ganapataye Namah Pramathapataye Namaste Astu Lambodarayaikadantaya Vighnavinashine Shivasutaya Shri Varadamurtaye Namah\n\n" +
                "Etadatharvashirsham Yo Adhite\n" +
                "Sa Brahmabhuyaya Kalpate\n" +
                "Sa Sarvavighnairna Badhyate\n" +
                "Sa Sarvatra Sukhamedhate\n" +
                "Sa Panchamahapapat Pramuchyate\n" +
                "Sayamadhiano Divasakritam Papam Nashayati\n" +
                "Prataradhiano Ratrikritam Papam Nashayati\n" +
                "Sayampratah Prayunjano Apapo Bhavati\n" +
                "Sarvatradhiano Apavighno Bhavati\n" +
                "Dharmarthakamamoksham Cha Vindati\n" +
                "Idamatharvashirsham Ashishyaya Na Deyam\n" +
                "Yo Yadi Mohaddasyati Sa Papiyan Bhavati\n" +
                "Sahasravartanat Yam Yam Kamamadhite\n" +
                "Tam Tamanena Sadhayet\n\n" +
                "Anena Ganapatimabhishekati Sa Vagmi Bhavati\n" +
                "Chaturthyam Anashnan Japati Sa Vidyavan Bhavati\n" +
                "Ityatharvanavakyam\n" +
                "Brahmadyavaranam Vidyat\n" +
                "Na Bibheti Kadachaneti\n\n" +
                "Yo Durvankurairyajati Sa Vaishravanopamo Bhavati\n" +
                "Yo Lajairyajati Sa Yashovan Bhavati\n" +
                "Sa Medhavan Bhavati\n" +
                "Yo Modakasahasrena Yajati\n" +
                "Sa Vanchhitaphalamavapnoti\n" +
                "Yah Sajyasamidbhiryajati\n" +
                "Sa Sarvam Labhate Sa Sarvam Labhate\n\n" +
                "Ashtau Brahmanan Samyag Grahayitva Suryavarchasvi Bhavati\n" +
                "Suryagrahe Mahanadyam Pratimasannidhau Va Japtva Siddhamantro Bhavati\n" +
                "Mahavighnat Pramuchyate\n" +
                "Mahadoshat Pramuchyate\n" +
                "Mahapapat Pramuchyate\n" +
                "Sa Sarvavidbhavati Sa Sarvavidbhavati\n" +
                "Ya Evam Veda Ityupanishad\n\n" +
                "Om Bhadram Karnebhih Shrunuyama Devah\n" +
                "Bhadram Pashyemakshabhiryajatrah\n" +
                "Sthirairangaistushtuvamsastanubhih\n" +
                "Vyashema Devahitam Yadayuh\n" +
                "Swasti Na Indro Vriddhashravah\n" +
                "Swasti Nah Pusha Vishwavedah\n" +
                "Swasti Nastarkshyo Arishtanemih\n" +
                "Swasti No Brihaspatirdadhatu\n" +
                "Om Shantih Shantih Shantih",
        ),
    ),
) {
    val filteredItems: List<AartiItemUiState>
        get() = if (query.isBlank()) {
            items
        } else {
            items.filter {
                it.title.contains(query, ignoreCase = true) ||
                    it.category.contains(query, ignoreCase = true)
            }
        }
}

sealed interface AartiLibraryUiEvent {
    data class Search(val query: String) : AartiLibraryUiEvent
    data class ToggleFavorite(val id: String) : AartiLibraryUiEvent
}
