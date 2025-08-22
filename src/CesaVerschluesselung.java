public class CesaVerschluesselung {

    public static String encrypt(String text) {

        StringBuilder result = new StringBuilder();


        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);


            if (Character.isUpperCase(c)) {
                c = (char) ('A' + (c - 'A' + 13) % 26); // A wird als assci zeichen - gerechnet 26 ist der begrenzer für das alphabet
            } else if (Character.isLowerCase(c)) {

                c = (char) ('a' + (c - 'a' + 13) % 26);
            }

            result.append(c);

        }
        return result.toString();
    }

    public static void main(String[] args) {
        String originalText = "Jrvg uvagra, uvagre qra Jbegoretra, srea qre Yäaqre Ibxnyvra haq Xbafbanagvra yrora\n" +
                "qvr Oyvaqgrkgr. Notrfpuvrqra jbuara fvr va Ohpufgnounhfra na qre Xüfgr qrf Frznagvx,\n" +
                "rvarf tebßra Fcenpubmrnaf. Rva xyrvarf Oäpuyrva anzraf Qhqra syvrßg qhepu vuera Beg\n" +
                "haq irefbetg fvr zvg qra aögvtra Ertryvnyvra. Rf vfg rva cnenqvrfzngvfpurf Ynaq, va\n" +
                "qrz rvarz troengrar Fngmgrvyr va qra Zhaq syvrtra. Avpug rvazny iba qre nyyzäpugvtra\n" +
                "Vagrechaxgvba jreqra qvr Oyvaqgrkgr orureefpug – rva trenqrmh habegubtencuvfpurf\n" +
                "Yrora. Rvarf Gntrf nore orfpuybß rvar xyrvar Mrvyr Oyvaqgrkg, vue Anzr jne Yberz\n" +
                "Vcfhz, uvanhf mh trura va qvr jrvgr Tenzzngvx. Qre tebßr Bkzbk evrg vue qniba no, qn\n" +
                "rf qbeg jvzzryr iba oöfra Xbzzngn, jvyqra Sentrmrvpura haq uvagreuäygvtra Frzvxbyv,\n" +
                "qbpu qnf Oyvaqgrkgpura yvrß fvpu avpug orveera. Rf cnpxgr frvar fvrora Irefnyvra,\n" +
                "fpubo fvpu frva Vavgvny va qra Tüegry haq znpugr fvpu nhs qra Jrt. Nyf rf qvr refgra\n" +
                "Uütry qrf Xhefvitrovetrf rexybzzra unggr, jnes rf rvara yrgmgra Oyvpx mheüpx nhs qvr\n" +
                "Fxlyvar frvare Urvzngfgnqg Ohpufgnounhfra, qvr Urnqyvar iba Nycunorgqbes haq qvr\n" +
                "Fhoyvar frvare rvtrara Fgenßr, qre Mrvyratnffr. Jruzügvt yvrs vuz rvar eurgbevfpur\n" +
                "Sentr üore qvr Jnatr, qnaa frgmgr rf frvara Jrt sbeg. Hagrejrtf gens rf rvar Pbcl. Qvr\n" +
                "Pbcl jneagr qnf Oyvaqgrkgpura, qn, jb fvr urexäzr jäer fvr mvtzny hztrfpuevrora jbeqra\n" +
                "haq nyyrf, jnf iba vuerz Hefcehat abpu üoevt jäer, frv qnf Jbeg \"haq\" haq qnf\n" +
                "Oyvaqgrkgpura fbyyr hzxruera haq jvrqre va frva rvtrarf, fvpurerf Ynaq mheüpxxruera.\n" +
                "Qbpu nyyrf Thgmherqra xbaagr rf avpug üoremrhtra haq fb qnhregr rf avpug ynatr, ovf\n" +
                "vuz rva cnne urvzgüpxvfpur Jreorgrkgre nhsynhregra, rf zvg Ybatr haq Cnebyr orgehaxra\n" +
                "znpugra haq rf qnaa va vuer Ntraghe fpuyrccgra, jb fvr rf süe vuer Cebwrxgr jvrqre haq\n" +
                "jvrqre zvßoenhpugra. Haq jraa rf avpug hztrfpuevrora jheqr, qnaa orahgmra Fvr rf\n" +
                "vzzreabpu.";


        String encryptedText = encrypt(originalText);

        System.out.println("Entschlüsselt Text: " + encryptedText);


        String decryptedText = encrypt(encryptedText);

        System.out.println("Verschlüsselt Text: " + decryptedText);
    }
}
