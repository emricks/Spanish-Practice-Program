public class Conjugations {
    public static String[] conjugatePresent(String word, String irr) {

        String[] conjugations;
        String stem = word.substring(0, word.length()-2);
        String end = word.substring(word.length()-2);
        boolean independent = false;

        if (irr.equals("go")) {
            // conjugates go verbs
            conjugations = switch (end) {
                case "ar" -> new String[]{"go", "as", "a", "amos", "áis", "an"};
                case "er" -> new String[]{"go", "es", "e", "emos", "éis", "en"};
                case "ir" -> new String[]{"go", "es", "e", "imos", "ís", "en"};
                default -> new String[]{"ERROR", "ERROR", "ERROR", "ERROR", "ERROR", "ERROR"};
            };

        } else if (irr.contains("go/")) {
            // conjugates go + stem changer verbs
            String change = irr.substring(3);
            int vIndex = findLastVowel(stem);
            String modifiedStem = stem.substring(0, vIndex) + change + stem.substring(vIndex+1);

            conjugations = switch (end) {
                case "ar" -> new String[]{"go", "as", "a", "amos", "áis", "an"};
                case "er" -> new String[]{"go", "es", "e", "emos", "éis", "en"};
                case "ir" -> new String[]{"go", "es", "e", "imos", "ís", "en"};
                default -> new String[]{"ERROR", "ERROR", "ERROR", "ERROR", "ERROR", "ERROR"};
            };
            for (int i=0;i<6;i++) {
                if (i==0||i==3||i==4) {
                    conjugations[i] = stem + conjugations[i];
                } else {
                    conjugations[i] = modifiedStem + conjugations[i];
                }
            }
            independent = true;

        } else if (irr.contains("-")) {
            // conjugates verbs with just one irregular spot
            int idx = irr.indexOf("-");
            String change = irr.substring(idx+1);
            conjugations = switch (end) {
                case "ar" -> new String[]{change, "as", "a", "amos", "áis", "an"};
                case "er" -> new String[]{change, "es", "e", "emos", "éis", "en"};
                case "ir" -> new String[]{change, "es", "e", "imos", "ís", "en"};
                default -> new String[]{"ERROR", "ERROR", "ERROR", "ERROR", "ERROR"};
            };

        } else if (irr.isEmpty()) {
            // conjugates verbs without an irregularity
            conjugations = switch (end) {
                case "ar" -> new String[]{"o", "as", "a", "amos", "áis", "an"};
                case "er" -> new String[]{"o", "es", "e", "emos", "éis", "en"};
                case "ir" -> new String[]{"o", "es", "e", "imos", "ís", "en"};
                default -> new String[]{"ERROR", "ERROR", "ERROR", "ERROR", "ERROR", "ERROR"};
            };

        } else if (irr.equals("zco")) {
            // conjugates verbs that have a form ending in zco
            conjugations = switch (end) {
                case "ar" -> new String[]{"o", "as", "a", "amos", "áis", "an"};
                case "er" -> new String[]{"o", "es", "e", "emos", "éis", "en"};
                case "ir" -> new String[]{"o", "es", "e", "imos", "ís", "en"};
                default -> new String[]{"ERROR", "ERROR", "ERROR", "ERROR", "ERROR", "ERROR"};
            };
            for (int i=0;i<6;i++) {
                if (i!=0) {
                    conjugations[i] = stem + conjugations[i];
                } else {
                    conjugations[i] = stem.substring(0, stem.length()-1) + "zco";
                }
            }
            independent = true;

        } else if (irr.equals("X")) {
            // ocnjugates verbs too irregular for other categories
            conjugations = switch (word) {
                case "ser" -> new String[]{"soy", "eres", "es", "somos", "sois", "son"};
                case "haber" -> new String[]{"he", "has", "ha", "hemos", "habéis", "han"};
                case "estar" -> new String[]{"estoy", "estás", "está", "estamos", "estáis", "están"};
                case "ir" -> new String[]{"voy", "vas", "va", "vamos", "vais", "van"};
                case "dar" -> new String[]{"doy", "das", "da", "damos", "dais", "dan"};
                case "seguir" -> new String[]{"sigo", "sigues", "sigue", "seguimos", "seguís", "siguen"};
                case "conseguir" -> new String[]{"consigo", "consigues", "consigue", "conseguimos", "conseguís", "consiguen"};
                case "oír" -> new String[]{"oigo", "oyes", "oye", "oímos", "oís", "oyen"};
                default -> new String[]{"ERROR", "ERROR", "ERROR", "ERROR", "ERROR"};
            };
            independent = true;

        } else {
            // conjugates simple stem changing verbs
            int vIndex = findLastVowel(stem);
            String modifiedStem = stem.substring(0, vIndex) + irr + stem.substring(vIndex+1);

            conjugations = switch (end) {
                case "ar" -> new String[]{"o", "as", "a", "amos", "áis", "an"};
                case "er" -> new String[]{"o", "es", "e", "emos", "éis", "en"};
                case "ir" -> new String[]{"o", "es", "e", "imos", "ís", "en"};
                default -> new String[]{"ERROR", "ERROR", "ERROR", "ERROR", "ERROR", "ERROR"};
            };
            for (int i=0;i<6;i++) {
                if (i==3||i==4) {
                    conjugations[i] = stem + conjugations[i];
                } else {
                    conjugations[i] = modifiedStem + conjugations[i];
                }
            }
            independent = true;
        }

        // add the stems if it didn't add the stems during conjugation already
        if (!independent) {
            for (int i=0;i<6;i++) {
                if (!(i==0 && irr.contains("-"))) {
                    conjugations[i] = stem + conjugations[i];
                }
            }
        }
        return conjugations;
    }

    private static int findLastVowel(String word) {
        for (int i=word.length()-1;i>0;i--) {
            if (word.charAt(i)=='a'||word.charAt(i)=='e'||word.charAt(i)=='i'||word.charAt(i)=='o'||word.charAt(i)=='u' ) {
                return i;
            }
        }
        return -1;
    }

    public static String[] conjugatePreterite(String word, String irr) {
        String[] conjugations;
        String stem = word.substring(0, word.length()-2);
        String end = word.substring(word.length()-2);
        boolean independent = false;

        switch (irr) {
            case "I" -> {
                // conjugates verbs that have an i in place of the first vowel
                int vIndex = findFirstVowel(stem);
                String modifiedStem = stem.substring(0, vIndex) + "i" + stem.substring(vIndex + 1);
                conjugations = switch (end) {
                    case "ar" -> new String[]{"é", "aste", "ó", "amos", "asteis", "aron"};
                    case "er", "ir" -> new String[]{"í", "iste", "ió", "imos", "isteis", "ieron"};
                    default -> new String[]{"ERROR", "ERROR", "ERROR", "ERROR", "I"};
                };
                for (int i = 0; i < 6; i++) {
                    if (i == 2 || i == 5) {
                        conjugations[i] = modifiedStem + conjugations[i];
                    } else {
                        conjugations[i] = stem + conjugations[i];
                    }
                }
                independent = true;

            }

            case "A" -> conjugations = switch (end) {
                // conjugates verbs without accents in their conjugations
                case "ar" -> new String[]{"e", "aste", "o", "amos", "asteis", "aron"};
                case "er", "ir" -> new String[]{"i", "iste", "io", "imos", "isteis", "ieron"};
                default -> new String[]{"ERROR", "ERROR", "ERROR", "ERROR", "A"};
            };

            case "car" -> {
                // conjugates verbs ending in car
                conjugations = new String[]{"é", "aste", "ó", "amos", "asteis", "aron"};
                for (int i = 0; i < 6; i++) {
                    if (i == 0) {
                        conjugations[i] = stem.substring(0, stem.length() - 1) + "qué";
                    } else {
                        conjugations[i] = stem + conjugations[i];
                    }
                }
                independent = true;

            }
            case "gar" -> {
                // conjugates verbs ending in gar
                conjugations = new String[]{"é", "aste", "ó", "amos", "asteis", "aron"};
                for (int i = 0; i < 6; i++) {
                    if (i == 0) {
                        conjugations[i] = stem.substring(0, stem.length()-1) + "gué";
                    } else {
                        conjugations[i] = stem + conjugations[i];
                    }
                }
                independent = true;

            }
            case "zar" -> {
                // conjugates verbs ending in zar
                conjugations = new String[]{"é", "aste", "ó", "amos", "asteis", "aron"};
                for (int i = 0; i < 6; i++) {
                    if (i == 0) {
                        conjugations[i] = stem.substring(0, stem.length() - 1) + "cé";
                    } else {
                        conjugations[i] = stem + conjugations[i];
                    }
                }
                independent = true;
            }

            case "" -> conjugations = switch (end) {
                // conjugates regular verbs
                case "ar" -> new String[]{"é", "aste", "ó", "amos", "asteis", "aron"};
                case "er", "ir" -> new String[]{"í", "iste", "ió", "imos", "isteis", "ieron"};
                default -> new String[]{"ERROR", "ERROR", "ERROR", "ERROR", " "};
            };

            case "X" -> {
                // conjugates verbs too irregular to fit in other categories
                conjugations = switch (word) {
                    case "ser", "ir" -> new String[]{"fui", "fuiste", "fue", "fuimos", "fuisteis", "fueron"};
                    case "hacer" -> new String[]{"hice", "hiciste", "hizo", "hicimos", "hicisteis", "hicieron"};
                    case "dar" -> new String[]{"di", "diste", "dio", "dimos", "disteis", "dieron"};
                    case "morir" -> new String[]{"morí", "moriste", "murió", "morimos", "moristeis", "murieron"};
                    default -> new String[]{"ERROR", "ERROR", "ERROR", "ERROR", "X"};
                };
                independent = true;

            }

            // conjugates verbs with lots of vowels
            case "W" -> conjugations = new String[]{"í", "íste", "yó", "ímos", "ísteis", "yeron"};

            default -> {
                // conjugates verbs with a different stem than usual
                conjugations = new String[]{"e", "iste", "o", "imos", "isteis", "ieron"};
                for (int i = 0; i < 6; i++) {
                    conjugations[i] = irr + conjugations[i];
                }
                independent = true;
            }
        }

        // if the conjugation didn't give it a stem, add the stem on
        if (!independent) {
            for (int i=0;i<6;i++) {
                conjugations[i] = stem + conjugations[i];
            }
        }
        return conjugations;
    }

    private static int findFirstVowel(String word) {
        for (int i=0;i<word.length();i++) {
            if (word.charAt(i)=='a'||word.charAt(i)=='e'||word.charAt(i)=='i'||word.charAt(i)=='o'||word.charAt(i)=='u' ) {
                return i;
            }
        }
        return -1;
    }

    public static String[] conjugateImperfect(String word) {
        String[] conjugations;
        String stem = word.substring(0, word.length() - 2);
        String end = word.substring(word.length() - 2);
        conjugations = switch (word) {
            case "ser" -> new String[]{"era", "eras", "era", "éramos", "erais", "eran"};
            case "ir" -> new String[]{"iba", "ibas", "iba", "íbamos", "ibais", "iban"};
            case "ver" -> new String[]{"veía", "veías", "veía", "veíamos", "veíais", "veían"};
            default -> (end.equals("ar") ? new String[]{"aba", "abas", "aba", "ábamos", "abais", "aban"} : new String[]{"ía", "ías", "ía", "íamos", "íais", "ían"});
        };
        if (!word.equals("ser")&&!word.equals("ir")&&!word.equals("ver")) {
            for (int i=0;i<conjugations.length;i++) {
                conjugations[i] = stem + conjugations[i];
            }
        }
        return conjugations;
    }

    public static String[] conjugatePresentPerfect(String word) {
        String[] conjugations = conjugatePresent("haber", "X");
        String participle = switch (word) {
            case "hacer" -> "hecho";
            case "decir" -> "dicho";
            case "ver" -> "visto";
            case "poner" -> "puesto";
            case "creer" -> "creído";
            case "volver" -> "vuelto";
            case "escribir" -> "escrito";
            case "leer" -> "leído";
            case "caer" -> "caído";
            case "abrir" -> "abierto";
            case "oír" -> "oído";
            case "traer" -> "traído";
            case "morir" -> "muerto";
            case "suponer" -> "supuesto";
            case "descubrir" -> "descubierto";
            default -> word.substring(0, word.length()-2) + (word.endsWith("ar") ? "ado" : "ido");
        };
        for (int i=0;i<conjugations.length;i++) {
            conjugations[i] = conjugations[i] + " " + participle;
        }
        return conjugations;
    }

    public static String[] conjugateFuture(String word, String irr) {
        String substring = word.substring(0, word.length() - 2);
        String modifiedStem = switch (irr) {
            case "drop" -> substring +word.charAt(word.length()-1);
            case "replace" -> substring +'d'+word.charAt(word.length()-1);
            case "" -> word;
            default -> switch (word) {case "hacer" -> "har"; case "decir" -> "dir";
                default -> throw new IllegalStateException("Unexpected value: " + word);
            };
        };
        return new String[]{modifiedStem+"é", modifiedStem+"ás", modifiedStem+"á", modifiedStem+"emos", modifiedStem+"éis", modifiedStem+"án"};
    }

}