# Lemonade App

## 專案說明
本專案為 Android Kotlin 作業，使用 XML 介面完成 Lemonade App。  
主要功能如下：
- 點擊檸檬樹、檸檬、檸檬汁、空杯子進行四個步驟切換
- 檸檬需隨機點擊 2 到 4 次才可完成擠汁
- 擠檸檬過程中，圖片上方會顯示剩餘可擠次數
- 支援中文與英文語系

---

## 開發環境
- Android Studio
- Kotlin
- XML Layout
- Minimum SDK: 24

---

## 如何開啟專案
1. 開啟 Android Studio
2. 選擇 **Open**
3. 選取本專案資料夾
4. 等待 Gradle Sync 完成

---

## 如何 Compile
### 方法一：使用 Android Studio
1. 在上方選單點選 **Build**
2. 選擇 **Make Project**
3. 若沒有錯誤，表示編譯成功

### 方法二：使用指令列
在專案根目錄執行：

#### Windows
```bash
gradlew assembleDebuggit : The term 'git' is not recognized as the name of a cmdlet, function, script file, or operable program. Check the spelling of the name, or if a path was included, verify that 
the path is correct and try again.
At line:1 char:2
+  git remote add origin https://github.com/eeee905/LEMONADE-TREE_HW1.g ...
+  ~~~
    + CategoryInfo          : ObjectNotFound: (git:String) [], CommandNotFoundException
    + FullyQualifiedErrorId : CommandNotFoundException