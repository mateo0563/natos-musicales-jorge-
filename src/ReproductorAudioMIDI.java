import javax.sound.midi.MidiChannel;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Synthesizer;

public class ReproductorAudioMIDI {

    private static final int VELOCIDAD = 100;
    private static final int CANAL_PIANO = 0;


    private static final int[] NOTAS_MIDI = {
        60, // DO
        61, // DO_SOSTENIDO
        62, // RE
        63, // RE_SOSTENIDO
        64, // MI
        65, // FA
        66, // FA_SOSTENIDO
        67, // SOL
        68, // SOL_SOSTENIDO
        69, // LA
        70, // LA_SOSTENIDO
        71  // SI
    };

    
    private static final int DURACION_REDONDA = 2000;
    private static final int DURACION_BLANCA = 1000;
    private static final int DURACION_NEGRA = 500;
    private static final int DURACION_CORCHEA = 250;

    private static Synthesizer synth;
    private static MidiChannel piano;

    
    public static void iniciarMelodia() {
        try {
            synth = MidiSystem.getSynthesizer();
            synth.open();
            piano = synth.getChannels()[CANAL_PIANO];
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public static void reproducirNota(NotaMusical notaMusical) {
        try {
            int notaMidi =
                NOTAS_MIDI[notaMusical.getNota().ordinal()]
                + (notaMusical.getOctava() - 4) * 12;

            int duracion = obtenerDuracion(notaMusical.getFigura());

            piano.noteOn(notaMidi, VELOCIDAD);
            Thread.sleep(duracion);
            piano.noteOff(notaMidi);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Finalizar sintetizador
    public static void finalizarMelodia() {
        if (synth != null) {
            synth.close();
        }
    }

    private static int obtenerDuracion(Figura figura) {
        switch (figura) {
            case REDONDA:
                return DURACION_REDONDA;

            case BLANCA:
                return DURACION_BLANCA;

            case NEGRA:
                return DURACION_NEGRA;

            case CORCHEA:
                return DURACION_CORCHEA;

            default:
                return 500;
        }
    }
}