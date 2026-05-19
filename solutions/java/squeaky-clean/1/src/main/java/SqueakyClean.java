import java.util.Map;

class SqueakyClean {
    static String clean(String identifier) {

        Map<Character, Character> leetspeakMap = Map.of(
            '4', 'a',
            '3', 'e',
            '0', 'o',
            '1', 'l',
            '7', 't'
        );
        
        StringBuilder result = new StringBuilder();
        char[] asArray = identifier.toCharArray();

        for (int i = 0; i < asArray.length; i++) {
            if (asArray[i] == ' ') {
                result.append('_');
            } else if (asArray[i] == '-') {
                if (asArray.length > i + 1) {
                    if (Character.isLetter(asArray[i + 1])) {
                        result.append(Character.toUpperCase(asArray[i + 1])); 
                    } else {
                        result.append(asArray[i + 1]);
                    }         
                }
                i += 1;
            } else if (Character.isDigit(asArray[i])) {
                result.append(leetspeakMap.getOrDefault(asArray[i], asArray[i]));
            } else if (Character.isLetter(asArray[i])){
                result.append(asArray[i]);
            }
        }
        return result.toString();
    }
}
