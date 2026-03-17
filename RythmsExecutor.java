public class RythmsExecutor {
	public static void main(String[] args) {

		Rythms r1 = new Rythms();
		r1.studioId = 8001;
		r1.branchLocation = "Indiranagar";
		r1.studentCount = 120;
		MusicInstrument m1 = new MusicInstrument();
		m1.instrumentName = "Acoustic Guitar";
		m1.type = "String";
		m1.rentPricePerDay = 500.0;
		r1.musicInstrument = m1;
		r1.getRythmsDetails();

		Rythms r2 = new Rythms();
		r2.studioId = 8002;
		r2.branchLocation = "Koramangala";
		r2.studentCount = 85;
		MusicInstrument m2 = new MusicInstrument();
		m2.instrumentName = "Grand Piano";
		m2.type = "Percussion-String";
		m2.rentPricePerDay = 2500.0;
		r2.musicInstrument = m2;
		r2.getRythmsDetails();

		Rythms r3 = new Rythms();
		r3.studioId = 8003;
		r3.branchLocation = "Jayanagar";
		r3.studentCount = 150;
		MusicInstrument m3 = new MusicInstrument();
		m3.instrumentName = "Violin";
		m3.type = "String";
		m3.rentPricePerDay = 400.0;
		r3.musicInstrument = m3;
		r3.getRythmsDetails();

		Rythms r4 = new Rythms();
		r4.studioId = 8004;
		r4.branchLocation = "HSR Layout";
		r4.studentCount = 60;
		MusicInstrument m4 = new MusicInstrument();
		m4.instrumentName = "Drum Kit";
		m4.type = "Percussion";
		m4.rentPricePerDay = 1200.0;
		r4.musicInstrument = m4;
		r4.getRythmsDetails();

		Rythms r5 = new Rythms();
		r5.studioId = 8005;
		r5.branchLocation = "Whitefield";
		r5.studentCount = 200;
		MusicInstrument m5 = new MusicInstrument();
		m5.instrumentName = "Saxophone";
		m5.type = "Wind";
		m5.rentPricePerDay = 800.0;
		r5.musicInstrument = m5;
		r5.getRythmsDetails();

		Rythms r6 = new Rythms();
		r6.studioId = 8006;
		r6.branchLocation = "Electronic City";
		r6.studentCount = 45;
		MusicInstrument m6 = new MusicInstrument();
		m6.instrumentName = "Flute";
		m6.type = "Wind";
		m6.rentPricePerDay = 150.0;
		r6.musicInstrument = m6;
		r6.getRythmsDetails();

		Rythms r7 = new Rythms();
		r7.studioId = 8007;
		r7.branchLocation = "BTM Layout";
		r7.studentCount = 95;
		MusicInstrument m7 = new MusicInstrument();
		m7.instrumentName = "Cello";
		m7.type = "String";
		m7.rentPricePerDay = 900.0;
		r7.musicInstrument = m7;
		r7.getRythmsDetails();

		Rythms r8 = new Rythms();
		r8.studioId = 8008;
		r8.branchLocation = "Malleshwaram";
		r8.studentCount = 110;
		MusicInstrument m8 = new MusicInstrument();
		m8.instrumentName = "Tabla";
		m8.type = "Percussion";
		m8.rentPricePerDay = 300.0;
		r8.musicInstrument = m8;
		r8.getRythmsDetails();

		Rythms r9 = new Rythms();
		r9.studioId = 8009;
		r9.branchLocation = "Rajajinagar";
		r9.studentCount = 75;
		MusicInstrument m9 = new MusicInstrument();
		m9.instrumentName = "Electric Bass";
		m9.type = "String";
		m9.rentPricePerDay = 700.0;
		r9.musicInstrument = m9;
		r9.getRythmsDetails();

		Rythms r10 = new Rythms();
		r10.studioId = 8010;
		r10.branchLocation = "Hebbal";
		r10.studentCount = 55;
		MusicInstrument m10 = new MusicInstrument();
		m10.instrumentName = "Trumpet";
		m10.type = "Wind";
		m10.rentPricePerDay = 600.0;
		r10.musicInstrument = m10;
		r10.getRythmsDetails();

		Rythms r11 = new Rythms();
		r11.studioId = 8011;
		r11.branchLocation = "Banashankari";
		r11.studentCount = 130;
		MusicInstrument m11 = new MusicInstrument();
		m11.instrumentName = "Keyboard";
		m11.type = "Electronic";
		m11.rentPricePerDay = 1000.0;
		r11.musicInstrument = m11;
		r11.getRythmsDetails();

		Rythms r12 = new Rythms();
		r12.studioId = 8012;
		r12.branchLocation = "JP Nagar";
		r12.studentCount = 140;
		MusicInstrument m12 = new MusicInstrument();
		m12.instrumentName = "Sitar";
		m12.type = "String";
		m12.rentPricePerDay = 550.0;
		r12.musicInstrument = m12;
		r12.getRythmsDetails();

		Rythms r13 = new Rythms();
		r13.studioId = 8013;
		r13.branchLocation = "Sadashivanagar";
		r13.studentCount = 40;
		MusicInstrument m13 = new MusicInstrument();
		m13.instrumentName = "Harp";
		m13.type = "String";
		m13.rentPricePerDay = 3500.0;
		r13.musicInstrument = m13;
		r13.getRythmsDetails();

		Rythms r14 = new Rythms();
		r14.studioId = 8014;
		r14.branchLocation = "Kalyan Nagar";
		r14.studentCount = 88;
		MusicInstrument m14 = new MusicInstrument();
		m14.instrumentName = "Clarinet";
		m14.type = "Wind";
		m14.rentPricePerDay = 450.0;
		r14.musicInstrument = m14;
		r14.getRythmsDetails();

		Rythms r15 = new Rythms();
		r15.studioId = 8015;
		r15.branchLocation = "Vasanth Nagar";
		r15.studentCount = 30;
		MusicInstrument m15 = new MusicInstrument();
		m15.instrumentName = "Ukulele";
		m15.type = "String";
		m15.rentPricePerDay = 200.0;
		r15.musicInstrument = m15;
		r15.getRythmsDetails();

		Rythms r16 = new Rythms();
		r16.studioId = 8016;
		r16.branchLocation = "Kammanahalli";
		r16.studentCount = 92;
		MusicInstrument m16 = new MusicInstrument();
		m16.instrumentName = "Cajon";
		m16.type = "Percussion";
		m16.rentPricePerDay = 350.0;
		r16.musicInstrument = m16;
		r16.getRythmsDetails();

		Rythms r17 = new Rythms();
		r17.studioId = 8017;
		r17.branchLocation = "Richmond Town";
		r17.studentCount = 50;
		MusicInstrument m17 = new MusicInstrument();
		m17.instrumentName = "Synthesizer";
		m17.type = "Electronic";
		m17.rentPricePerDay = 1500.0;
		r17.musicInstrument = m17;
		r17.getRythmsDetails();

		Rythms r18 = new Rythms();
		r18.studioId = 8018;
		r18.branchLocation = "Frazer Town";
		r18.studentCount = 65;
		MusicInstrument m18 = new MusicInstrument();
		m18.instrumentName = "Mouth Organ";
		m18.type = "Wind";
		m18.rentPricePerDay = 100.0;
		r18.musicInstrument = m18;
		r18.getRythmsDetails();

		Rythms r19 = new Rythms();
		r19.studioId = 8019;
		r19.branchLocation = "Ulsoor";
		r19.studentCount = 105;
		MusicInstrument m19 = new MusicInstrument();
		m19.instrumentName = "Mandolin";
		m19.type = "String";
		m19.rentPricePerDay = 400.0;
		r19.musicInstrument = m19;
		r19.getRythmsDetails();

		Rythms r20 = new Rythms();
		r20.studioId = 8020;
		r20.branchLocation = "Basavanagudi";
		r20.studentCount = 180;
		MusicInstrument m20 = new MusicInstrument();
		m20.instrumentName = "Veena";
		m20.type = "String";
		m20.rentPricePerDay = 600.0;
		r20.musicInstrument = m20;
		r20.getRythmsDetails();
	}
}