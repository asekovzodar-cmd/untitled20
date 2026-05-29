void main() {
    Anum oblast = Anum.NARYN;

    switch (oblast) {

        case CHUI:
            System.out.println("Чуй - борборго жакын, өнүккөн область.");
            break;

        case OSH:
            System.out.println("Ош - түштүктөгү ири шаар.");
            break;

        case JALAL_ABAD:
            System.out.println("Жалал-Абад - жаңгак токою менен белгилүү.");
            break;

        case YSYK_KOL:
            System.out.println("Ысык-Көл - кооз көлү менен белгилүү.");
            break;

        case NARYN:
            System.out.println("Нарын - тоолуу аймак.");
            break;

        case TALAS:
            System.out.println("Талас - Манастын жери.");
            break;

        case BATKEN:
            System.out.println("Баткен - өрүк бактары көп.");
            break;

        default:
            System.out.println("Мындай область жок.");
    }
}


