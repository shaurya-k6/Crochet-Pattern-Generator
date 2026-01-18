package Capstone;

public class Scarf {
	
	double gaugeLength;
	double gaugeWidth;
	double length;
	double width;
	double perCMLength;
	double perCMWidth;
	int stitch;
	
	
	Scarf(double gaugeWidth, double gaugeLength, double length, double width, int stitch){
		this.gaugeLength = gaugeLength;
		this.gaugeWidth = gaugeWidth;
		this.length = length;
		this.width = width;
		this.stitch = stitch;
		
	}
	
	int getChain() {
		perCMWidth = (gaugeWidth/10);
		return (int)((perCMWidth * width) + 1);
		
	}
	
	int getLength() {
		perCMLength = (gaugeLength/10);
		return (int)((perCMLength * length) + 1);
		
	}
	
	
	String pattern() {
		System.out.println("Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows");
		System.out.println("Length: " + length + "cm");
		System.out.println("Width: " + width + "cm \n");
		
		System.out.println("Chain " + (int)(getChain() + 1));
		System.out.println("Row 1: sc in the 2nd ch from hook and in each ch across (" + getChain() + " sts) ");
		System.out.println("Row 2 - Row " + getLength() + ": Ch 1, turn, sc across (" + getChain() + " sts) ");
		System.out.println("Fasten off");
		
		if (stitch == 1) {
			return "Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows \n" + "Length: " + length + "cm \n" + "Width: " + width + "cm \n\n"
					+ "Chain " + (int)(getChain() + 1) + " \n" + "Row 1: sc in the 2nd ch from hook and in each ch across (" + getChain() + " sts) \n"
					+ "Row 2 - Row " + getLength() + ": Ch 1, turn, sc across (" + getChain() + " sts) \n" + "Fasten off \n\n";
		} else if (stitch == 2) {
			return "Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows \n" + "Length: " + length + "cm \n" + "Width: " + width + "cm \n\n"
					+ "Chain " + (int)(getChain() + 2) + " \n" + "Row 1: hdc in the 3nd ch from hook and in each ch across (" + getChain() + " sts) \n"
					+ "Row 2 - Row " + getLength() + ": Ch 2, turn, hdc across (" + getChain() + " sts) \n" + "Fasten off \n\n";
		} else if (stitch == 3) {
			return "Gauge: " + gaugeWidth + "sts x " + gaugeLength + "rows \n" + "Length: " + length + "cm \n" + "Width: " + width + "cm \n\n"
					+ "Chain " + (int)(getChain() + 2) + " \n" + "Row 1: dc in the 2nd ch from hook and in each ch across (" + getChain() + " sts) \n"
					+ "Row 2 - Row " + getLength() + ": Ch 2, turn, dc across (" + getChain() + " sts) \n" + "Fasten off \n\n";
		} else {
			return "pattern";
		}
		

	}

}
