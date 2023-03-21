import java.awt.Component;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import javax.swing.JPanel;

public class ResizeListener extends ComponentAdapter{
	JPanel jpanel;
	int currentFrameHeight;
	int currentFrameWidth;
	
	public ResizeListener() {
	
	}
	@Override
	public void componentResized(ComponentEvent e) {
		currentFrameHeight=e.getComponent().getWidth();
		
	}


}