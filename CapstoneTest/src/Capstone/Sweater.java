package Capstone;

public class Sweater {
	
	double gaugeLength;
	double gaugeWidth;
	double bodyLength;
	double bodyWidth;
	double neckLength;
	double neckWidth;
	double sleeveLength;
	double sleeveWidth;
	double perCMLength;
	double perCMWidth;
	int stitch;
	
	
	Sweater(double gaugeWidth, double gaugeLength, double bodyLength, double bodyWidth, double neckLength, double neckWidth, double sleeveLength, double sleeveWidth, int stitch){
		this.gaugeLength = gaugeLength;
		this.gaugeWidth = gaugeWidth;
		this.bodyLength = bodyLength;
		this.bodyWidth = bodyWidth + 10;
		this.neckLength = neckLength + 5;
		this.neckWidth = neckWidth + 10;
		this.sleeveLength = sleeveLength - 5;
		this.sleeveWidth = sleeveWidth + 10;
		this.stitch = stitch;
		
	}
	
	int getChain() {
		perCMWidth = gaugeWidth/10;
		//return perCMWidth;
		return (int)((perCMWidth * bodyWidth) + 1);
	}
	
	int backPanel() {
		perCMLength = gaugeLength/10;
		return (int)((perCMLength * bodyLength) + 1);
	}
	
	int frontPanel() {
		perCMLength = gaugeLength/10;
		return (int)((perCMLength * (bodyLength - neckLength)) + 1);
	}
	
	int shoulderWidth() {
		return (int)((getChain()-neckWidth)/2);
	}
	
	int shoulderLength() {
		return (int)(perCMLength * neckLength);
	}
	
	int sleeveChain() {
		return (int)((perCMWidth * sleeveWidth) + 1);
	}
	
	int sleeve() {
		return (int)((perCMLength * sleeveLength) + 1);
	}
	
	String pattern() {
		System.out.println("Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows ");
		System.out.println("Sweater length: " + bodyLength + "cm ");
		System.out.println("Sweater width: " + bodyWidth + "cm ");
		System.out.println("Neckline depth: " + neckLength + "cm ");
		System.out.println("Neckline width: " + neckWidth + "cm ");
		System.out.println("Sleeve length: " + sleeveLength + "cm \n");
		
		System.out.println("Back panel:");
		System.out.println("Chain " + (int)(getChain() + 2));
		System.out.println("Row 1: dc in the 2nd ch from hook and in each ch across (" + getChain() + " sts) ");
		System.out.println("Row 2 - Row " + backPanel() + ": Ch 2, turn, dc across (" + getChain() + " sts) \n");
		
		System.out.println("Front panel:");
		System.out.println("Chain " + (int)(getChain() + 2));
		System.out.println("Row 1: dc in the 2nd ch from hook and in each ch across (" + getChain() + " sts) ");
		System.out.println("Row 2 - Row " + frontPanel() + ": Ch 2, turn, dc across (" + getChain() + " sts) \n");
		
		System.out.println("Shoulders:");
		System.out.println("Row 1: dc " + shoulderWidth() + " starting at the top right corner");
		System.out.println("Row 2 - Row " + shoulderLength() + ": Ch 2, turn, dc across (" + shoulderWidth() + " sts) ");
		System.out.println("repeat these steps for the other shoulder \n");
		
		System.out.println("Sleeves:");
		System.out.println("Chain " + (int)(sleeveChain() + 2));
		System.out.println("Row 1: dc in the 2nd ch from hook and in each ch across (" + sleeveChain() + " sts) ");
		System.out.println("Row 2 - Row " + sleeve() + ": Ch 2, turn, dc across (" + sleeveChain() + " sts) ");
		System.out.println("repeat these steps to make the other sleeve \n");
		
		if (stitch == 1) {
			return "Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows \n" + "Sweater length: " + bodyLength + "cm \n"
					+ "Sweater width: " + bodyWidth + "cm \n" + "Neckline depth: " + neckLength + "cm \n" 
					+ "Neckline width: " + neckWidth + "cm \n" + "Sleeve length: " + sleeveLength + "cm \n\n" + "Back panel: \n"
					+ "Chain " + (int)(getChain() + 1) + " \n" + "Row 1: sc in the 2nd ch from hook and in each ch across (" + getChain() + " sts) \n"
					+ "Row 2 - Row " + backPanel() + ": Ch 2, turn, dc across (" + getChain() + " sts) \n\n" + "Front panel: \n" + "Chain " + (int)(getChain() + 2) + " \n"
					+ "Row 1: sc in the 2nd ch from hook and in each ch across (" + getChain() + " sts) \n" + "Row 2 - Row " + frontPanel() + ": Ch 1, turn, sc across (" + getChain() + " sts) \n\n"
					+ "Shoulders: \n" + "Row 1: sc " + shoulderWidth() + " starting at the top right corner \n" + "Row 2 - Row " + shoulderLength() + ": Ch 1, turn, sc across (" + shoulderWidth() + " sts) \n"
					+ "repeat these steps for the other shoulder \n\n" + "Sleeves: \n" + "Chain " + (int)(sleeveChain() + 1) + " \n"
					+ "Row 1: sc in the 2nd ch from hook and in each ch across (" + sleeveChain() + " sts) \n" + "Row 2 - Row " + sleeve() + ": Ch 2, turn, sc across (" + sleeveChain() + " sts) \n"
					+ "repeat these steps to make the other sleeve \n";
		} else if (stitch == 2) {
			return "Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows \n" + "Sweater length: " + bodyLength + "cm \n"
					+ "Sweater width: " + bodyWidth + "cm \n" + "Neckline depth: " + neckLength + "cm \n" 
					+ "Neckline width: " + neckWidth + "cm \n" + "Sleeve length: " + sleeveLength + "cm \n\n" + "Back panel: \n"
					+ "Chain " + (int)(getChain() + 2) + " \n" + "Row 1: hdc in the 3nd ch from hook and in each ch across (" + getChain() + " sts) \n"
					+ "Row 2 - Row " + backPanel() + ": Ch 2, turn, dc across (" + getChain() + " sts) \n\n" + "Front panel: \n" + "Chain " + (int)(getChain() + 2) + " \n"
					+ "Row 1: hdc in the 3nd ch from hook and in each ch across (" + getChain() + " sts) \n" + "Row 2 - Row " + frontPanel() + ": Ch 2, turn, hdc across (" + getChain() + " sts) \n\n"
					+ "Shoulders: \n" + "Row 1: hdc " + shoulderWidth() + " starting at the top right corner \n" + "Row 2 - Row " + shoulderLength() + ": Ch 2, turn, hdc across (" + shoulderWidth() + " sts) \n"
					+ "repeat these steps for the other shoulder \n\n" + "Sleeves: \n" + "Chain " + (int)(sleeveChain() + 2) + " \n"
					+ "Row 1: hdc in the 3nd ch from hook and in each ch across (" + sleeveChain() + " sts) \n" + "Row 2 - Row " + sleeve() + ": Ch 2, turn, hdc across (" + sleeveChain() + " sts) \n"
					+ "repeat these steps to make the other sleeve \n";
		} else if (stitch == 3) {
			return "Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows \n" + "Sweater length: " + bodyLength + "cm \n"
					+ "Sweater width: " + bodyWidth + "cm \n" + "Neckline depth: " + neckLength + "cm \n" 
					+ "Neckline width: " + neckWidth + "cm \n" + "Sleeve length: " + sleeveLength + "cm \n\n" + "Back panel: \n"
					+ "Chain " + (int)(getChain() + 2) + " \n" + "Row 1: dc in the 3nd ch from hook and in each ch across (" + getChain() + " sts) \n"
					+ "Row 2 - Row " + backPanel() + ": Ch 2, turn, dc across (" + getChain() + " sts) \n\n" + "Front panel: \n" + "Chain " + (int)(getChain() + 2) + " \n"
					+ "Row 1: dc in the 2nd ch from hook and in each ch across (" + getChain() + " sts) \n" + "Row 2 - Row " + frontPanel() + ": Ch 2, turn, dc across (" + getChain() + " sts) \n\n"
					+ "Shoulders: \n" + "Row 1: dc " + shoulderWidth() + " starting at the top right corner \n" + "Row 2 - Row " + shoulderLength() + ": Ch 2, turn, dc across (" + shoulderWidth() + " sts) \n"
					+ "repeat these steps for the other shoulder \n\n" + "Sleeves: \n" + "Chain " + (int)(sleeveChain() + 2) + " \n"
					+ "Row 1: dc in the 3nd ch from hook and in each ch across (" + sleeveChain() + " sts) \n" + "Row 2 - Row " + sleeve() + ": Ch 2, turn, dc across (" + sleeveChain() + " sts) \n"
					+ "repeat these steps to make the other sleeve \n";
		} else {
			return "pattern";
		}
		
		
	}
	

}
