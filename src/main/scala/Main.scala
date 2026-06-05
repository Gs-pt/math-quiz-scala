import javax.swing._
import java.awt._

object Hello extends App {
  // return tuple (prompt, correctAnswer)
  def question(num: Int): (String, Boolean) = num match {
    case 1 => ("Is 12^3 equal to 1798?", false) 
    case 2 => ("Is 13*9 equal to 117?", true)
    case 3 => ("Is (5*6)*12 equal to 360?", true)
    case 4 => ("Is 5*(5+9) equal to 34?", false)
    case 5 => ("Is 4*9+1 equal to 28?", false)
    case 6 => ("Is 234 a fibonacci number?", false)
    case _ => ("Unknown question", false)
  }

  // start with question 1
  var current = 1
  var (prompt, correct) = question(current)

  val frame = new JFrame("Game")
  val btnYes = new JButton("Yes")
  val btnNo = new JButton("No")
  val label = new JLabel(prompt, SwingConstants.CENTER)

  def showResult(userAnswer: Boolean): Unit = {
    if (userAnswer == correct)
     JOptionPane.showMessageDialog(frame, "Correct")
     current = if (current < 6) current + 1 else 1
      val q = question(current)
      label.setText(q._1)
      correct = q._2
    else JOptionPane.showMessageDialog(frame, "Wrong")
  }

  btnYes.addActionListener((_: java.awt.event.ActionEvent) => showResult(true))
  btnNo.addActionListener((_: java.awt.event.ActionEvent) => showResult(false))


  frame.setDefaultCloseOperation(3)

  val panelForLabel = new JPanel()
  panelForLabel.setPreferredSize(new Dimension(280, 80))
  panelForLabel.add(label)

  val panelForButtons = new JPanel()
  panelForButtons.setPreferredSize(new Dimension(280, 50))
  panelForButtons.add(btnYes)
  panelForButtons.add(btnNo)

  val mainPanel = new JPanel()
  mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS))
  mainPanel.add(panelForLabel)
  mainPanel.add(panelForButtons)

  frame.getContentPane.add(mainPanel)
  frame.setLocationRelativeTo(null)
  frame.setSize(320, 200)
  frame.setVisible(true)
}
