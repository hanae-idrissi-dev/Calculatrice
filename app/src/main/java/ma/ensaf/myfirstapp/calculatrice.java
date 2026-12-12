package ma.ensaf.myfirstapp;

public class calculatrice {

        private String expression;
        private int position;
        private double x;

        public calculatrice(String expression) {
            this.expression = expression.replace(" ", "");
            position = 0;
        }

        public double calculate(double x) {
            this.x = x;
            position = 0;

            double result = parseExpression();

            if (position != expression.length()) {
                throw new IllegalArgumentException("Erreur");
            }

            return result;
        }

        private double parseExpression() {
            double result = parseTerm();

            while (position < expression.length()) {
                char op = expression.charAt(position);

                if (op == '+') {
                    position++;
                    result += parseTerm();
                } else if (op == '-') {
                    position++;
                    result -= parseTerm();
                } else {
                    break;
                }
            }

            return result;
        }

        private double parseTerm() {
            double result = parseUnary();

            while (position < expression.length()) {
                char op = expression.charAt(position);

                if (op == '*') {
                    position++;
                    result *= parseUnary();
                } else if (op == '/') {
                    position++;
                    result /= parseUnary();
                } else {
                    break;
                }
            }

            return result;
        }

        private double parseUnary() {
            if (position < expression.length()) {
                char op = expression.charAt(position);

                if (op == '-') {
                    position++;
                    return -parseUnary();
                }

                if (op == '+') {
                    position++;
                    return parseUnary();
                }
            }

            return parsePower();
        }

        private double parsePower() {
            double base = parsePrimary();

            if (position < expression.length()
                    && expression.charAt(position) == '^') {
                position++;
                double exponent = parseUnary();
                base = Math.pow(base, exponent);
            }

            return base;
        }

        private double parsePrimary() {
            if (position >= expression.length()) {
                throw new IllegalArgumentException("Erreur");
            }

            char c = expression.charAt(position);

            if (c == '(') {
                position++;
                double result = parseExpression();

                if (position >= expression.length()
                        || expression.charAt(position) != ')') {
                    throw new IllegalArgumentException("Erreur");
                }

                position++;
                return result;
            }

            if (Character.isDigit(c) || c == '.') {
                return parseNumber();
            }

            if (Character.isLetter(c)) {
                String name = parseName();

                if (name.equals("x")) return x;
                if (name.equals("pi")) return Math.PI;
                if (name.equals("e")) return Math.E;

                if (position >= expression.length()
                        || expression.charAt(position) != '(') {
                    throw new IllegalArgumentException("Erreur");
                }

                position++;
                double value = parseExpression();

                if (position >= expression.length()
                        || expression.charAt(position) != ')') {
                    throw new IllegalArgumentException("Erreur");
                }

                position++;

                switch (name) {
                    case "sin": return Math.sin(value);
                    case "cos": return Math.cos(value);
                    case "tan": return Math.tan(value);
                    case "sqrt": return Math.sqrt(value);
                    case "ln": return Math.log(value);
                    case "log": return Math.log10(value);
                    case "abs": return Math.abs(value);
                    default: throw new IllegalArgumentException("Erreur");
                }
            }

            throw new IllegalArgumentException("Erreur");
        }

        private double parseNumber() {
            int start = position;

            while (position < expression.length()
                    && (Character.isDigit(expression.charAt(position))
                    || expression.charAt(position) == '.')) {
                position++;
            }

            return Double.parseDouble(
                    expression.substring(start, position));
        }

        private String parseName() {
            int start = position;

            while (position < expression.length()
                    && Character.isLetter(expression.charAt(position))) {
                position++;
            }

            return expression.substring(start, position);
        }
    }
















