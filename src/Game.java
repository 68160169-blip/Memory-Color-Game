import java.util.List;
import java.util.Random;
import java.util.ArrayList;

public class Game {
    private List<Integer> sequence;
    private int currentStep;
    private Random random;

    public Game() {
        sequence = new ArrayList<>();
        random = new Random();
        currentStep = 0;
    }

    // สุ่มสีใหม่เพิ่มเข้าไปในลำดับ 1 สี (มี 4 สี คือ 0, 1, 2, 3)
    public void addNextColor() {
        sequence.add(random.nextInt(4));
    }

    public List<Integer> getSequence() {
        return sequence;
    }

    // เช็คว่าผู้เล่นกดปุ่มตรงกับลำดับที่จำไว้ไหม
    public boolean checkInput(int inputId) {
        if (sequence.get(currentStep) == inputId) {
            currentStep++; // ถ้าถูก ให้ขยับไปเช็คลำดับถัดไป
            return true;
        }
        return false; // ถ้าผิด คืนค่า false
    }

    // เช็คว่าผู้เล่นกดครบตามลำดับในรอบนั้นหรือยัง
    public boolean isRoundComplete() {
        return currentStep >= sequence.size();
    }

    public void resetStep() {
        currentStep = 0; // รีเซ็ตตัวนับการกดในแต่ละรอบ
    }

    public void resetGame() {
        sequence.clear();
        currentStep = 0;
    }
}