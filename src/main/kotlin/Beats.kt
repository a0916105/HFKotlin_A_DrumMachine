//匯入2個Java程式庫
import java.io.File
import javax.sound.sampled.AudioSystem
//匯入coroutines程式庫
import kotlinx.coroutines.*

fun playBeats(beats: String, file: String) {    //beats:指定節拍模式, file:指定想要播放的聲音檔案
    val parts = beats.split("x")    //每一個"x"呼要一次playSound
    var count = 0
    for (part in parts) {
        count += part.length + 1
        if (part == "") {
            playSound(file)
        } else {
            Thread.sleep(100 * (part.length + 1L))  //暫停目前的執行，讓聲音檔有時間可以執行
            if (count < beats.length) {
                playSound(file)
            }
        }
    }
}

fun playSound(file: String) {   //播放指定的音訊檔案
    val clip = AudioSystem.getClip()
    val audioInputStream = AudioSystem.getAudioInputStream(
        File(
            file
        )
    )
    clip.open(audioInputStream)
    clip.start()
}

fun main() {
    //使用GlobalScope.launch在背景啟動協同程序
    GlobalScope.launch { playBeats("x-x-x-x-x-x-", "toms.aiff") }  //播放鼓聲
    playBeats("x-----x-----", "crash_cymbal.aiff")  //播放鈸聲
}