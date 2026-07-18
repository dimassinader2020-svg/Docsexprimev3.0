package com.example.data.quiz

data class QuizModule(
    val id: String, // M1, M2, M3, M4, M5, M6
    val titles: Map<String, String>,
    val descriptions: Map<String, String>,
    val icon: String,
    val colorHex: String,
    val summaryPoints: List<SummaryPoint>,
    val questions: List<QuizQuestion>
)

data class SummaryPoint(
    val titles: Map<String, String>,
    val details: Map<String, String>
)

data class QuizQuestion(
    val code: String,
    val texts: Map<String, String>,
    val options: Map<String, List<String>>,
    val correctAnswerIndex: Int,
    val explanation: Map<String, String>,
    val source: String
)

object QuizData {
    val modules = listOf(
        // --- MODULE 1: ANATOMY & PHYSIOLOGY ---
        QuizModule(
            id = "M1",
            titles = mapOf(
                "fr" to "Anatomie & Physiologie",
                "ar" to "علم التشريح ووظائف الأعضاء",
                "en" to "Anatomy & Physiology"
            ),
            descriptions = mapOf(
                "fr" to "Comprendre son corps, le cycle menstruel, la fertilité et les hormones.",
                "ar" to "فهم جسدك، الدورة الشهرية، الخصوبة والهرمونات.",
                "en" to "Understand your body, the menstrual cycle, fertility, and hormones."
            ),
            icon = "🧬",
            colorHex = "#2563EB",
            summaryPoints = listOf(
                SummaryPoint(
                    titles = mapOf(
                        "fr" to "Le cycle menstruel",
                        "ar" to "الدورة الشهرية",
                        "en" to "The Menstrual Cycle"
                    ),
                    details = mapOf(
                        "fr" to "Le cycle dure en moyenne 28 jours, mais varie de 21 à 35 jours. L'ovulation a lieu environ 14 jours avant le début des règles suivantes.",
                        "ar" to "تستمر الدورة في المتوسط 28 يومًا، ولكنها تختلف من 21 إلى 35 يومًا. تحدث الإباضة حوالي 14 يومًا قبل بدء الدورة التالية.",
                        "en" to "The cycle lasts an average of 28 days, but ranges from 21 to 35 days. Ovulation occurs about 14 days before the start of the next period."
                    )
                ),
                SummaryPoint(
                    titles = mapOf(
                        "fr" to "Le clitoris",
                        "ar" to "البظر",
                        "en" to "The Clitoris"
                    ),
                    details = mapOf(
                        "fr" to "Le clitoris est un organe extrêmement sensible dont la seule fonction biologique connue chez l'être humain est de procurer du plaisir sexuel.",
                        "ar" to "البظر هو عضو حساس للغاية وظيفته البيولوجية الوحيدة المعروفة لدى البشر هي توفير الإشباع الجنسي.",
                        "en" to "The clitoris is an extremely sensitive organ whose only known biological function in humans is to provide sexual pleasure."
                    )
                )
            ),
            questions = listOf(
                QuizQuestion(
                    code = "M1-Q1",
                    texts = mapOf(
                        "fr" to "L'ovulation chez la femme a lieu en moyenne…",
                        "ar" to "يحدث الإباضة لدى المرأة عادةً…",
                        "en" to "Ovulation in women typically occurs…"
                    ),
                    options = mapOf(
                        "fr" to listOf(
                            "Au tout début du cycle menstruel",
                            "Environ 14 jours avant les règles suivantes",
                            "Exactement 28 jours après le début du cycle",
                            "Uniquement pendant les règles"
                        ),
                        "ar" to listOf(
                            "في بداية الدورة الشهرية مباشرة",
                            "قبل حوالي 14 يوماً من الدورة التالية",
                            "بعد 28 يوماً بالضبط من بداية الدورة",
                            "خلال الحيض فقط"
                        ),
                        "en" to listOf(
                            "At the very beginning of the menstrual cycle",
                            "About 14 days before the next period",
                            "Exactly 28 days after the start of the cycle",
                            "Only during the period"
                        )
                    ),
                    correctAnswerIndex = 1,
                    explanation = mapOf(
                        "fr" to "L'ovulation a lieu 14 jours avant les règles suivantes, quelle que soit la durée totale du cycle.",
                        "ar" to "تحدث الإباضة قبل 14 يومًا من الدورة التالية بغض النظر عن طول الدورة بالكامل.",
                        "en" to "Ovulation occurs 14 days before the next period, regardless of the total length of the cycle."
                    ),
                    source = "WHO Reproductive Health Guidelines"
                ),
                QuizQuestion(
                    code = "M1-Q2",
                    texts = mapOf(
                        "fr" to "Lors d'un rapport avec retrait, quelle est la principale limite contraceptive ?",
                        "ar" to "عند الجماع مع الانسحاب، ما هو العائق الرئيسي لمنع الحمل؟",
                        "en" to "With withdrawal method, what is the main contraceptive limitation?"
                    ),
                    options = mapOf(
                        "fr" to listOf(
                            "Il est 100% efficace si l'homme se retire à temps",
                            "Du sperme peut être présent dans le liquide pré-éjaculatoire",
                            "Il protège efficacement contre les IST",
                            "Il est recommandé comme méthode principale"
                        ),
                        "ar" to listOf(
                            "فعال بنسبة 100٪ إذا انسحب الرجل في الوقت المناسب",
                            "قد يتواجد الحيوان المنوي في السائل المذيل قبل القذف",
                            "يحمي بفعالية من الأمراض المنقولة جنسياً",
                            "يوصى به كوسيلة منع حمل رئيسية"
                        ),
                        "en" to listOf(
                            "It is 100% effective if the man withdraws in time",
                            "Sperm can be present in the pre-ejaculatory fluid",
                            "It effectively protects against STIs",
                            "It is recommended as a primary method"
                        )
                    ),
                    correctAnswerIndex = 1,
                    explanation = mapOf(
                        "fr" to "Le liquide pré-éjaculatoire peut contenir des spermatozoïdes actifs capables de féconder un ovule.",
                        "ar" to "يمكن أن يحتوي السائل قبل القذف على حيوانات منوية نشطة قادرة على تلقيح البويضة.",
                        "en" to "Pre-ejaculatory fluid can contain active sperm capable of fertilizing an egg."
                    ),
                    source = "WHO Contraceptive Eligibility Criteria"
                )
            )
        ),

        // --- MODULE 2: IDENTITY, GENDER, ORIENTATION ---
        QuizModule(
            id = "M2",
            titles = mapOf(
                "fr" to "Identité & Genre",
                "ar" to "الهوية والجندر",
                "en" to "Identity & Gender"
            ),
            descriptions = mapOf(
                "fr" to "Comprendre la différence entre sexe biologique, identité de genre et orientation.",
                "ar" to "فهم الفرق بين الجنس البيولوجي، الهوية الجندرية، والتوجه الجنسي.",
                "en" to "Understand the difference between biological sex, gender identity, and sexual orientation."
            ),
            icon = "🌈",
            colorHex = "#7C3AED",
            summaryPoints = listOf(
                SummaryPoint(
                    titles = mapOf(
                        "fr" to "Sexe vs Genre",
                        "ar" to "الجنس مقابل الجندر",
                        "en" to "Sex vs Gender"
                    ),
                    details = mapOf(
                        "fr" to "Le sexe biologique fait référence aux attributs physiques et chromosomiques. Le genre fait référence aux rôles, comportements et identités construits socialement.",
                        "ar" to "يشير الجنس البيولوجي إلى السمات الجسدية والكروموسومية. يشير الجندر إلى الأدوار والسلوكيات والهويات المبنية اجتماعياً.",
                        "en" to "Biological sex refers to physical and chromosomal attributes. Gender refers to socially constructed roles, behaviors, and identities."
                    )
                )
            ),
            questions = listOf(
                QuizQuestion(
                    code = "M2-Q1",
                    texts = mapOf(
                        "fr" to "L'identité de genre correspond à…",
                        "ar" to "الهوية الجندرية تعني…",
                        "en" to "Gender identity corresponds to…"
                    ),
                    options = mapOf(
                        "fr" to listOf(
                            "Le ressenti intérieur et profond de son propre genre",
                            "L'attirance amoureuse vers d'autres personnes",
                            "Les chromosomes sexuels reçus à la naissance",
                            "La façon de s'habiller uniquement"
                        ),
                        "ar" to listOf(
                            "الشعور الداخلي والعميق بجنس الشخص نفسه",
                            "الانجذاب العاطفي نحو أشخاص آخرين",
                            "الكروموسومات الجنسية المتلقاة عند الولادة",
                            "طريقة الملبس فقط"
                        ),
                        "en" to listOf(
                            "A person's deeply felt, internal sense of their gender",
                            "Romantic attraction towards other people",
                            "Sexual chromosomes received at birth",
                            "The way someone dresses only"
                        )
                    ),
                    correctAnswerIndex = 0,
                    explanation = mapOf(
                        "fr" to "L'identité de genre est l'expérience intime et personnelle de son genre, qui peut ou non correspondre au sexe assigné à la naissance.",
                        "ar" to "الهوية الجندرية هي التجربة الحميمة والشخصية لجنس الفرد، والتي قد تتطابق أو لا تتطابق مع الجنس المحدد عند الولادة.",
                        "en" to "Gender identity is a person's deeply felt, internal sense of their gender, which may or may not correspond to their sex assigned at birth."
                    ),
                    source = "UN Human Rights (Free & Equal)"
                )
            )
        ),

        // --- MODULE 3: CONSENT & RELATIONSHIPS ---
        QuizModule(
            id = "M3",
            titles = mapOf(
                "fr" to "Consentement & Relations",
                "ar" to "الموافقة والعلاقات",
                "en" to "Consent & Relationships"
            ),
            descriptions = mapOf(
                "fr" to "Le consentement enthousiaste, l'égalité dans le couple, et identifier la violence.",
                "ar" to "الموافقة المتحمسة، المساواة في العلاقة، وتحديد العنف.",
                "en" to "Enthusiastic consent, relationship equality, and identifying abuse."
            ),
            icon = "❤️",
            colorHex = "#DB2777",
            summaryPoints = listOf(
                SummaryPoint(
                    titles = mapOf(
                        "fr" to "Qu'est-ce que le consentement ?",
                        "ar" to "ما هي الموافقة؟",
                        "en" to "What is Consent?"
                    ),
                    details = mapOf(
                        "fr" to "Le consentement doit être libre, éclairé, révocable à tout moment, spécifique et enthousiaste. Le silence ne vaut pas consentement.",
                        "ar" to "يجب أن تكون الموافقة حرة، مستنيرة، قابلة للتراجع في أي وقت، محددة ومتحمسة. الصمت لا يعني الموافقة.",
                        "en" to "Consent must be freely given, informed, reversible at any time, specific, and enthusiastic. Silence is not consent."
                    )
                )
            ),
            questions = listOf(
                QuizQuestion(
                    code = "M3-Q1",
                    texts = mapOf(
                        "fr" to "Une personne dit 'oui' au début, mais change d'avis pendant le rapport. Que doit-on faire ?",
                        "ar" to "شخص يقول 'نعم' في البداية ولكنه يغير رأيه أثناء الجماع. ماذا نفعل؟",
                        "en" to "Someone says 'yes' at first, but changes their mind during intercourse. What must be done?"
                    ),
                    options = mapOf(
                        "fr" to listOf(
                            "Continuer car le consentement a été donné au début",
                            "S'arrêter immédiatement et respecter sa décision",
                            "Insister poliment pour finir",
                            "Se fâcher"
                        ),
                        "ar" to listOf(
                            "الاستمرار لأن الموافقة أعطيت في البداية",
                            "التوقف فوراً واحترام قرار الشخص",
                            "الإلحاح بأدب للإنهاء",
                            "الغضب"
                        ),
                        "en" to listOf(
                            "Continue because consent was given initially",
                            "Stop immediately and respect their decision",
                            "Politely insist on finishing",
                            "Get angry"
                        )
                    ),
                    correctAnswerIndex = 1,
                    explanation = mapOf(
                        "fr" to "Le consentement est révocable à tout moment. Si un partenaire veut s'arrêter, le rapport doit cesser immédiatement.",
                        "ar" to "الموافقة قابلة للتراجع في أي وقت. إذا أراد الشريك التوقف، يجب إنهاء الجماع فوراً.",
                        "en" to "Consent is reversible at any time. If a partner wants to stop, the activity must cease immediately."
                    ),
                    source = "International Standards on Sexual Education"
                )
            )
        ),

        // --- MODULE 4: CONTRACEPTION & FAMILY PLANNING ---
        QuizModule(
            id = "M4",
            titles = mapOf(
                "fr" to "Contraception",
                "ar" to "منع الحمل",
                "en" to "Contraception"
            ),
            descriptions = mapOf(
                "fr" to "Les méthodes contraceptives, la pilule d'urgence, et l'accès gratuit à l'ONFP en Tunisie.",
                "ar" to "وسائل منع الحمل، حبوب منع الحمل الطارئة، والخدمات المجانية للديوان الوطني للأسرة والعمران البشري بتونس.",
                "en" to "Contraceptive methods, emergency pills, and free access at ONFP in Tunisia."
            ),
            icon = "💊",
            colorHex = "#059669",
            summaryPoints = listOf(
                SummaryPoint(
                    titles = mapOf(
                        "fr" to "Accès gratuit à l'ONFP",
                        "ar" to "الوصول المجاني للديوان الوطني للأسرة",
                        "en" to "Free Access to ONFP"
                    ),
                    details = mapOf(
                        "fr" to "En Tunisie, le planning familial (ONFP) distribue gratuitement des contraceptifs aux jeunes de manière confidentielle.",
                        "ar" to "في تونس، يقوم الديوان الوطني للأسرة والعمران البشري بتوزيع وسائل منع الحمل مجاناً للشباب بشكل سري.",
                        "en" to "In Tunisia, the family planning office (ONFP) distributes contraceptives for free to youth confidentially."
                    )
                ),
                SummaryPoint(
                    titles = mapOf(
                        "fr" to "La double protection",
                        "ar" to "الحماية المزدوجة",
                        "en" to "Double Protection"
                    ),
                    details = mapOf(
                        "fr" to "Seul le préservatif (masculin ou féminin) protège à la fois d'une grossesse et des Infections Sexuellement Transmissibles (IST).",
                        "ar" to "الواقي الذكري (أو الأنثوي) هو الوسيلة الوحيدة التي تحمي من الحمل والأمراض المنقولة جنسياً في نفس الوقت.",
                        "en" to "Only condoms (male or female) protect against both pregnancy and Sexually Transmitted Infections (STIs)."
                    )
                )
            ),
            questions = listOf(
                QuizQuestion(
                    code = "M4-Q1",
                    texts = mapOf(
                        "fr" to "Quelle est la seule méthode qui protège à la fois d'une grossesse et des IST ?",
                        "ar" to "ما هي الوسيلة الوحيدة التي تحمي من الحمل والأمراض المنقولة جنسياً معاً؟",
                        "en" to "What is the only method that protects against both pregnancy and STIs?"
                    ),
                    options = mapOf(
                        "fr" to listOf(
                            "La pilule contraceptive",
                            "Le préservatif (masculin ou féminin)",
                            "Le stérilet (DIU)",
                            "L'implant"
                        ),
                        "ar" to listOf(
                            "حبوب منع الحمل",
                            "الواقي (الذكري أو الأنثوي)",
                            "اللولب",
                            "شريحة منع الحمل"
                        ),
                        "en" to listOf(
                            "The contraceptive pill",
                            "Condom (male or female)",
                            "IUD (intrauterine device)",
                            "Contraceptive implant"
                        )
                    ),
                    correctAnswerIndex = 1,
                    explanation = mapOf(
                        "fr" to "Seuls les préservatifs font barrière physique contre les virus et bactéries responsables des IST tout en bloquant le passage des spermatozoïdes.",
                        "ar" to "تعمل الواقيات فقط كحاجز فيزيائي ضد الفيروسات والبكتيريا المسببة للأمراض المنقولة جنسياً وتمنع مرور الحيوانات المنوية في نفس الوقت.",
                        "en" to "Only condoms provide a physical barrier against viruses and bacteria that cause STIs, while also blocking sperm passage."
                    ),
                    source = "Tunisian ONFP & WHO Guidelines"
                )
            )
        ),

        // --- MODULE 5: STIs / HIV ---
        QuizModule(
            id = "M5",
            titles = mapOf(
                "fr" to "IST / VIH / Dépistage",
                "ar" to "الأمراض المنقولة جنسياً والسيدا",
                "en" to "STIs / HIV / Testing"
            ),
            descriptions = mapOf(
                "fr" to "Prévention des IST, le VIH/Sida, l'indétectabilité (I=I) et l'importance du dépistage précoce.",
                "ar" to "الوقاية من الأمراض الجنسية، فيروس نقص المناعة البشرية، عدم الكشف (U=U) وأهمية الفحص المبكر.",
                "en" to "Prevention of STIs, HIV/AIDS, Undetectable=Untransmittable (U=U), and the importance of early testing."
            ),
            icon = "🔬",
            colorHex = "#EA580C",
            summaryPoints = listOf(
                SummaryPoint(
                    titles = mapOf(
                        "fr" to "I = I (Indétectable = Intransmissible)",
                        "ar" to "لا يمكن الكشف = لا يمكن نقل العدوى",
                        "en" to "U = U (Undetectable = Untransmittable)"
                    ),
                    details = mapOf(
                        "fr" to "Une personne vivant avec le VIH sous traitement efficace, dont la charge virale est indétectable, ne transmet plus le virus lors de rapports sexuels.",
                        "ar" to "الشخص المصاب بفيروس السيدا الذي يتناول علاجًا فعالًا، وتكون حمولته الفيروسية غير قابلة للكشف، لا ينقل الفيروس أثناء العلاقة الجنسية.",
                        "en" to "A person living with HIV on effective treatment, with an undetectable viral load, cannot transmit the virus during sexual intercourse."
                    )
                )
            ),
            questions = listOf(
                QuizQuestion(
                    code = "M5-Q1",
                    texts = mapOf(
                        "fr" to "Que signifie l'équation scientifique I=I pour le VIH ?",
                        "ar" to "ماذا تعني المعادلة العلمية (I=I) بخصوص فيروس السيدا؟",
                        "en" to "What does the scientific equation U=U mean for HIV?"
                    ),
                    options = mapOf(
                        "fr" to listOf(
                            "Impossible de guérir = Inévitable transmission",
                            "Indétectable = Intransmissible (le virus ne se transmet plus sous traitement)",
                            "Immunité forte = Infection évitée",
                            "Inconnu = Inquiétant"
                        ),
                        "ar" to listOf(
                            "مستحيل الشفاء = انتقال حتمي",
                            "غير قابل للكشف = غير قابل لنقل العدوى (لا ينتقل الفيروس أثناء العلاج الفعال)",
                            "مناعة قوية = تجنب العدوى",
                            "غير معروف = مقلق"
                        ),
                        "en" to listOf(
                            "Impossible to cure = Inevitable transmission",
                            "Undetectable = Untransmittable (the virus is not transmitted under effective treatment)",
                            "Strong immunity = Infection avoided",
                            "Unknown = Worrying"
                        )
                    ),
                    correctAnswerIndex = 1,
                    explanation = mapOf(
                        "fr" to "Le traitement ARV réduit la charge virale à un niveau si bas qu'il est indétectable, annulant tout risque de transmission.",
                        "ar" to "يقلل العلاج بمضادات الفيروسات القهقرية الحمولة الفيروسية إلى مستوى منخفض للغاية بحيث لا يمكن الكشف عنه، مما يلغي أي خطر لانتقال العدوى.",
                        "en" to "Antiretroviral treatment reduces viral load to such a low level that it is undetectable, eliminating any risk of transmission."
                    ),
                    source = "UNAIDS & WHO Consensus"
                )
            )
        ),

        // --- MODULE 6: MENTAL HEALTH & SEXUALITY ---
        QuizModule(
            id = "M6",
            titles = mapOf(
                "fr" to "Santé Mentale",
                "ar" to "الصحة النفسية",
                "en" to "Mental Health"
            ),
            descriptions = mapOf(
                "fr" to "Gérer l'anxiété, l'image corporelle, le respect de soi et surmonter les tabous.",
                "ar" to "التعامل مع القلق، صورة الجسد، احترام الذات وتجاوز المحرمات.",
                "en" to "Managing anxiety, body image, self-respect, and overcoming taboos."
            ),
            icon = "🧠",
            colorHex = "#4F46E5",
            summaryPoints = listOf(
                SummaryPoint(
                    titles = mapOf(
                        "fr" to "Lien corps-esprit",
                        "ar" to "العلاقة بين الجسد والعقل",
                        "en" to "Mind-Body Connection"
                    ),
                    details = mapOf(
                        "fr" to "L'anxiété, la dépression, le stress et les traumatismes influencent fortement la libido, la fonction sexuelle et l'épanouissement personnel.",
                        "ar" to "يؤثر القلق، والاكتئاب، والتوتر، والصدمات النفسية بشكل كبير على الرغبة الجنسية، والقدرة الوظيفية، والرفاه الشخصي.",
                        "en" to "Anxiety, depression, stress, and trauma strongly influence libido, sexual function, and personal fulfillment."
                    )
                )
            ),
            questions = listOf(
                QuizQuestion(
                    code = "M6-Q1",
                    texts = mapOf(
                        "fr" to "Quel facteur psychologique peut causer des troubles sexuels ou une perte de désir ?",
                        "ar" to "أي عامل نفسي يمكن أن يسبب اضطرابات جنسية أو فقدان الرغبة؟",
                        "en" to "Which psychological factor can cause sexual dysfunction or loss of desire?"
                    ),
                    options = mapOf(
                        "fr" to listOf(
                            "Le stress, l'anxiété de performance ou une mauvaise image corporelle",
                            "Une alimentation riche en fruits",
                            "Une activité sportive régulière",
                            "La lecture de livres"
                        ),
                        "ar" to listOf(
                            "التوتر، قلق الأداء أو صورة الجسد السيئة",
                            "اتباع نظام غذائي غني بالفواكه",
                            "ممارسة الرياضة بانتظام",
                            "قراءة الكتب"
                        ),
                        "en" to listOf(
                            "Stress, performance anxiety, or poor body image",
                            "A diet rich in fruits",
                            "Regular physical activity",
                            "Reading books"
                        )
                    ),
                    correctAnswerIndex = 0,
                    explanation = mapOf(
                        "fr" to "Le cerveau est le principal organe sexuel. Le stress libère du cortisol qui inhibe directement les hormones du désir.",
                        "ar" to "الدماغ هو العضو الجنسي الأساسي. يفرز التوتر الكورتيزول الذي يثبط بشكل مباشر هرمونات الرغبة.",
                        "en" to "The brain is the primary sexual organ. Stress releases cortisol, which directly inhibits desire hormones."
                    ),
                    source = "Association of Clinical Sexologists of Tunisia"
                )
            )
        )
    )
}
