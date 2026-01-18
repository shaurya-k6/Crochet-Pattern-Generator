package Capstone;

public class Headband {
	
	double gaugeLength;
	double gaugeWidth;
	double circumference;
	double thickness;
	double perCMLength;
	double perCMWidth;
	int stitch;
	
	
	Headband(double gaugeWidth, double gaugeLength, double circumference, double thickness, int stitch){
		this.gaugeLength = gaugeLength;
		this.gaugeWidth = gaugeWidth;
		this.circumference = circumference;
		this.thickness = thickness;
		this.stitch = stitch;
		
	}
	
	int getChain() {
		perCMWidth = gaugeWidth/10;
		//return perCMWidth;
		return (int)((perCMWidth * thickness) + 1);
		
	}
	
	int getCircumference() {
		perCMLength = gaugeLength/10;
		return (int)((perCMLength * circumference) + 1);
		
	}
	
	
	String pattern() {
		System.out.println("Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows");
		System.out.println("Circumfrence: " + circumference + "cm");
		System.out.println("Thickness: " + thickness + "cm \n");
		
		System.out.println("Chain " + (int)(getChain() + 1));
		System.out.println("Row 1: sc in the 2nd ch from hook and in each ch across (" + getChain() + " sts) ");
		System.out.println("Row 2 - Row " + getCircumference() + ": Ch 1, turn, sc across (" + getChain() + " sts) ");
		System.out.println("Fasten off with a long tail, then sew both ends together");
		
		if (stitch == 1) {
			return "Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows \n" + "Circumfrence: " + circumference + "cm \n" + "Thickness: " + thickness + "cm \n\n"
					+ "Chain " + ((int)(getChain() + 1) + "\n" + "Row 1: sc in the 2nd ch from hook and in each ch across (" + getChain() + " sts) \n" 
					+ "Row 2 - Row " + getCircumference() + ": Ch 1, turn, sc across (" + getChain() + " sts) \n" + "Fasten off with a long tail, then sew both ends together");
		} else if (stitch == 2) {
			return "Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows \n" + "Circumfrence: " + circumference + "cm \n" + "Thickness: " + thickness + "cm \n\n"
					+ "Chain " + ((int)(getChain() + 2) + "\n" + "Row 1: hdc in the 3nd ch from hook and in each ch across (" + getChain() + " sts) \n" 
					+ "Row 2 - Row " + getCircumference() + ": Ch 2, turn, hdc across (" + getChain() + " sts) \n" + "Fasten off with a long tail, then sew both ends together");
		} else if (stitch == 3) {
			return "Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows \n" + "Circumfrence: " + circumference + "cm \n" + "Thickness: " + thickness + "cm \n\n"
					+ "Chain " + ((int)(getChain() + 2) + "\n" + "Row 1: dc in the 3nd ch from hook and in each ch across (" + getChain() + " sts) \n" 
					+ "Row 2 - Row " + getCircumference() + ": Ch 2, turn, dc across (" + getChain() + " sts) \n" + "Fasten off with a long tail, then sew both ends together");
		} else {
			return "pattern";
		}
		
		

	}
	

}
