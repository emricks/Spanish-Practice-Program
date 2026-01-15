import word.Verb;

import java.util.ArrayList;
import java.util.List;

public class verbLists {
    List<String> common20 = new ArrayList<>(List.of("ser","haber","estar","tener","hacer","poder","decir","ir","ver","dar","saber","querer","llegar","pasar","deber","poner","parecer","quedar","creer","hablar"));
    List<String> common40 = new ArrayList<>(List.of("llevar","dejar","seguir","encontrar","llamar","venir","pensar","salir","volver","tomar","conocer","vivir","sentir","tratar","mirar","contar","empezar","esperar","buscar","existir"));
    List<String> common60 = new ArrayList<>(List.of("entrar","trabajar","escribir","perder","producir","ocurrir","entender","pedir","recibir","recordar","terminar","permitir","aparecer","conseguir","comenzar","servir","sacar","necesitar","mantener","resultar"));
    List<String> common80 = new ArrayList<>(List.of("leer","caer","cambiar","presentar","crear","abrir","considerar","oír","acabar","convertir","ganar","formar","traer","partir","morir","aceptar","realizar","suponer","comprender","lograr"));
    List<String> common100 = new ArrayList<>(List.of("explicar","preguntar","tocar","reconocer","estudiar","alcanzar","nacer","dirigir","correr","utilizar","pagar","ayudar","gustar","jugar","escuchar","cumplir","ofrecer","descubrir","levantar","intentar"));
    List<String> commonIRRPresent =   new ArrayList<>(List.of("X",  "X",    "X",    "go/ie","1-hago", "ue", "go/i", "X","1-veo","X", "1-sé", "ie",    "",      "",     "",     "go",   "zco",    "",      "",     "",       "",      "",     "X",     "ue",       "",      "go/ie","ie",    "go",   "ue",    "",     "zco",    "",     "ie",    "",      "",     "ue",    "ie",     "",       "",      "",        "",      "",        "",        "ie",    "zco",     "",       "ie",      "i",    "",       "ue",      "",        "",        "zco",     "X",        "ie",      "i",     "",     "",         "go/ie",   "",         "",   "1-caigo","",     "",         "",     "",     "",          "X",  "",      "ie",       "",     "",      "go",   "",      "ue",   "",       "",        "go",     "",          "",       "",        "",         "",     "zco",      "",        "",        "zco",  "1-dirijo","",     "",        "",     "",      "",      "ue",   "",        "",       "zco",    "",         "",        ""));
    List<String> commonIRRPreterite = new ArrayList<>(List.of("X",  "hub",  "estuv","tuv",  "X",    "pud",  "dij",  "X", "A",   "X", "sup",  "quis",  "gar",   "",     "",     "pus",    "",       "",    "W",    "",       "",      "",     "I",     "",         "",      "vin",  "",      "",     "",      "",     "",       "",     "I",     "",      "",     "",      "zar",    "",       "car",   "",        "",      "",        "",        "",      "produj",  "",       "",        "I",    "",       "",        "",        "",        "",        "",         "zar",     "I",     "car",  "",         "mantuv",  "",         "W",   "W",   "",       "",         "",     "",     "",          "W",  "",      "I",        "",     "",      "traj", "",      "X",    "",       "zar",     "supus",  "",          "",       "car",     "",         "car",  "",         "",        "zar",     "",     "",       "",      "zar",     "gar",  "",      "",      "gar",  "",        "",       "",       "",         "",        ""));
    List<String> commonIRRFuture =    new ArrayList<>(List.of("",   "drop", "",     "replace","X",  "drop", "X",    "",  "",    "",  "drop", "drop",  "",      "",     "",     "replace","",     "",      "",     "",       "",      "",     "",      "",         "",      "replace","",    "replace","",    "",     "",       "",     "",      "",      "",     "",      "",       "",       "",      "",        "",      "",        "",        "",      "",        "",       "",        "",     "",       "",        "",        "",        "",        "",         "",        "",      "",     "",         "",        "",         "",    "",    "",       "",         "",     "",     "",          "",   "",      "",         "",     "",      "",     "",      "",     "",       "",        "",       "",          "",       "",        "",         "",     "",         "",        "",        "",     "",       "",      "",        "",     "",      "",      "",     "",        "",       "",       "",         "",        ""));
    List<String> imperfectIrregulars = new ArrayList<>(List.of("ser", "ir", "ver"));
    List<String> perfectIrregulars = new ArrayList<>(List.of("hacer", "decir", "ver", "poner", "creer", "volver", "escribir", "leer", "caer", "abrir", "oír", "traer", "morir", "suponer", "descubrir"));


    List<String> wordlist = new ArrayList<>();
    List<String> irrlist = new ArrayList<>();

    List<String> wordlistTemp = new ArrayList<>();
    List<String> irrlistTemp = new ArrayList<>();

    public verbLists(String listType, char tense) {
        switch (listType) {
            case "C20":
                wordlist.addAll(common20);
                assignIrregulars(tense);
                break;
            case "C40":
                wordlist.addAll(common20);
                wordlist.addAll(common40);
                assignIrregulars(tense);
                break;
            case "C60":
                wordlist.addAll(common20);
                wordlist.addAll(common40);
                wordlist.addAll(common60);
                assignIrregulars(tense);
                break;
            case "C80":
                wordlist.addAll(common20);
                wordlist.addAll(common40);
                wordlist.addAll(common60);
                wordlist.addAll(common80);
                assignIrregulars(tense);
                break;
            case "C100":
                wordlist.addAll(common20);
                wordlist.addAll(common40);
                wordlist.addAll(common60);
                wordlist.addAll(common80);
                wordlist.addAll(common100);
                assignIrregulars(tense);
                break;
            case "Irr":
                wordlist.addAll(common20);
                wordlist.addAll(common40);
                wordlist.addAll(common60);
                wordlist.addAll(common80);
                wordlist.addAll(common100);
                switch (tense) {
                    case 'P':
                        // Picks irregulars out of present tense verb list
                        for (int i = 0; i < 100; i++) {
                            if (!commonIRRPresent.get(i).isEmpty()) {
                                wordlistTemp.add(wordlist.get(i));
                                irrlistTemp.add(commonIRRPresent.get(i));
                            }
                        }
                        wordlist = wordlistTemp;
                        irrlist = irrlistTemp;
                        break;
                    case 'T':
                        // Picks irregulars out of preterite verb list
                        for (int i = 0; i < 100; i++) {
                            if (!commonIRRPreterite.get(i).isEmpty()) {
                                wordlistTemp.add(wordlist.get(i));
                                irrlistTemp.add(commonIRRPreterite.get(i));
                            }
                        }
                        wordlist = wordlistTemp;
                        irrlist = irrlistTemp;
                        break;
                    case 'I':
                        wordlist = imperfectIrregulars;
                        break;
                    case 'R':
                        wordlist = perfectIrregulars;
                        break;
                    case 'F':
                        // picks irregulars out of future verb list
                        for (int i = 0; i < 100; i++) {
                            if (!commonIRRFuture.get(i).isEmpty()) {
                                wordlistTemp.add(wordlist.get(i));
                                irrlistTemp.add(commonIRRFuture.get(i));
                            }
                        }
                        wordlist = wordlistTemp;
                        irrlist = irrlistTemp;
                        break;
                }
                break;
            case "Reg":
                wordlist.addAll(common20);
                wordlist.addAll(common40);
                wordlist.addAll(common60);
                wordlist.addAll(common80);
                wordlist.addAll(common100);
                switch (tense) {
                    case 'P':
                        // Picks regulars out of present tense verb list
                        for (int i = 0; i < 100; i++) {
                            if (commonIRRPresent.get(i).isEmpty()) {
                                wordlistTemp.add(wordlist.get(i));
                                irrlistTemp.add(commonIRRPresent.get(i));
                            }
                        }
                        wordlist = wordlistTemp;
                        irrlist = irrlistTemp;
                        break;
                    case 'T':
                        // Picks regulars out of preterite verb list
                        for (int i = 0; i < 100; i++) {
                            if (commonIRRPreterite.get(i).isEmpty()) {
                                wordlistTemp.add(wordlist.get(i));
                                irrlistTemp.add(commonIRRPreterite.get(i));
                            }
                        }
                        wordlist = wordlistTemp;
                        irrlist = irrlistTemp;
                        break;
                    case 'I':
                        for (int i = 0; i < 100; i++) {
                            if (imperfectIrregulars.contains(wordlist.get(i))) {
                                wordlistTemp.add(wordlist.get(i));
                            }
                        }
                        wordlist = wordlistTemp;
                        break;
                    case 'R':
                        for (int i = 0; i < 100; i++) {
                            if (perfectIrregulars.contains(wordlist.get(i))) {
                                wordlistTemp.add(wordlist.get(i));
                            }
                        }
                        wordlist = wordlistTemp;
                        break;
                    case 'F':
                        // picks regulars out of future verb list
                        for (int i = 0; i < 100; i++) {
                            if (commonIRRFuture.get(i).isEmpty()) {
                                wordlistTemp.add(wordlist.get(i));
                                irrlistTemp.add(commonIRRFuture.get(i));
                            }
                        }
                        wordlist = wordlistTemp;
                        irrlist = irrlistTemp;
                        break;
                }
                break;
        }
    }

    public void assignIrregulars(char tense) {
        // assigns a list of irregularities depending on the tense
        irrlist = switch (tense) {
            case 'P' -> commonIRRPresent;
            case 'T' -> commonIRRPreterite;
            case 'F' -> commonIRRFuture;
            default -> new ArrayList<>();
        };
    }

    public List<String> getWordlist() {
        return wordlist;
    }
    public List<String> getIrrlist() {
        return irrlist;
    }
}
